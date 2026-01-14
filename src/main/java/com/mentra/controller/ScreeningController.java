package com.mentra.controller;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mentra.dao.ScreeningAssessmentDAO;
import com.mentra.model.ScreeningAssessment;
import com.mentra.model.ScreeningQuestion;
import com.mentra.model.ScreeningScaleOption;

@Controller
@RequestMapping("/screening")
public class ScreeningController {

    @Autowired
    private ScreeningAssessmentDAO screeningAssessmentDAO;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("assessments", screeningAssessmentDAO.findActiveAssessments());
        return "screening/index";
    }

    @GetMapping("/{assessmentId}")
    public String take(@PathVariable Long assessmentId,
                       @RequestParam(value = "q", required = false, defaultValue = "0") int questionIndex,
                       Model model,
                       RedirectAttributes redirectAttributes) {

        ScreeningAssessment assessment = screeningAssessmentDAO.findWithQuestions(assessmentId);
        if (assessment == null) {
            redirectAttributes.addFlashAttribute("error", "Assessment not found.");
            return "redirect:/screening";
        }

        List<ScreeningQuestion> questions = assessment.getQuestions();
        if (questions == null || questions.isEmpty()) {
            model.addAttribute("assessment", assessment);
            model.addAttribute("question", null);
            model.addAttribute("options", Collections.emptyList());
            model.addAttribute("questionNumber", 0);
            model.addAttribute("totalQuestions", 0);
            return "screening/take";
        }

        questions.sort(Comparator.comparing(ScreeningQuestion::getQuestionOrder));

        int safeIndex = Math.max(0, Math.min(questionIndex, questions.size() - 1));
        ScreeningQuestion question = questions.get(safeIndex);

        List<ScreeningScaleOption> options = question.getScaleOptions();
        if (options != null) {
            options.sort(Comparator.comparing(ScreeningScaleOption::getOptionOrder));
        }

        model.addAttribute("assessment", assessment);
        model.addAttribute("question", question);
        model.addAttribute("options", options == null ? Collections.emptyList() : options);
        model.addAttribute("questionNumber", safeIndex + 1);
        model.addAttribute("totalQuestions", questions.size());

        model.addAttribute("hasPrev", safeIndex > 0);
        model.addAttribute("hasNext", safeIndex < questions.size() - 1);
        model.addAttribute("prevIndex", Math.max(0, safeIndex - 1));
        model.addAttribute("nextIndex", Math.min(questions.size() - 1, safeIndex + 1));

        return "screening/take";
    }

    @PostMapping("/{assessmentId}")
    public String submit(@PathVariable Long assessmentId,
                         @RequestParam(value = "q", required = false, defaultValue = "0") int questionIndex,
                         @RequestParam(value = "selectedOption", required = false) Integer selectedOption,
                         @RequestParam(value = "action", required = false, defaultValue = "next") String action) {

        int next = questionIndex;
        if ("prev".equalsIgnoreCase(action)) {
            next = Math.max(0, questionIndex - 1);
            return "redirect:/screening/" + assessmentId + "?q=" + next;
        }

        if (selectedOption == null) {
            return "redirect:/screening/" + assessmentId + "?q=" + questionIndex + "&missing=true";
        }

        ScreeningAssessment assessment = screeningAssessmentDAO.findWithQuestions(assessmentId);
        if (assessment == null || assessment.getQuestions() == null || assessment.getQuestions().isEmpty()) {
            return "redirect:/screening";
        }

        int total = assessment.getQuestions().size();
        if (questionIndex + 1 >= total) {
            // For now, return to dashboard after completion.
            return "redirect:/dashboard?screeningComplete=true";
        }

        next = questionIndex + 1;
        return "redirect:/screening/" + assessmentId + "?q=" + next;
    }
}
