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

import com.mentra.dao.QuizDAO;
import com.mentra.model.Quiz;
import com.mentra.model.QuizAnswerOption;
import com.mentra.model.QuizQuestion;

@Controller
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizDAO quizDAO;

    @GetMapping("/results")
    public String results(@RequestParam(value = "score", required = false) Integer score,
                          @RequestParam(value = "total", required = false) Integer total,
                          Model model) {
        model.addAttribute("score", score == null ? 5 : score);
        model.addAttribute("total", total == null ? 5 : total);
        return "quiz/results";
    }

    @GetMapping("/{quizId}")
    public String take(@PathVariable Long quizId,
                       @RequestParam(value = "q", required = false, defaultValue = "0") int questionIndex,
                       Model model,
                       RedirectAttributes redirectAttributes) {

        Quiz quiz = quizDAO.findWithQuestions(quizId);
        if (quiz == null) {
            redirectAttributes.addFlashAttribute("error", "Quiz not found.");
            return "redirect:/learning";
        }

        List<QuizQuestion> questions = quiz.getQuestions();
        if (questions == null || questions.isEmpty()) {
            model.addAttribute("quiz", quiz);
            model.addAttribute("question", null);
            model.addAttribute("options", Collections.emptyList());
            model.addAttribute("questionNumber", 0);
            model.addAttribute("totalQuestions", 0);
            return "quiz/take";
        }

        questions.sort(Comparator.comparing(QuizQuestion::getQuestionOrder));

        int safeIndex = Math.max(0, Math.min(questionIndex, questions.size() - 1));
        QuizQuestion question = questions.get(safeIndex);

        List<QuizAnswerOption> options = question.getAnswerOptions();
        if (options != null) {
            options.sort(Comparator.comparing(QuizAnswerOption::getOptionOrder));
        }

        model.addAttribute("quiz", quiz);
        model.addAttribute("question", question);
        model.addAttribute("options", options == null ? Collections.emptyList() : options);
        model.addAttribute("questionNumber", safeIndex + 1);
        model.addAttribute("totalQuestions", questions.size());

        model.addAttribute("hasPrev", safeIndex > 0);
        model.addAttribute("hasNext", safeIndex < questions.size() - 1);
        model.addAttribute("prevIndex", Math.max(0, safeIndex - 1));
        model.addAttribute("nextIndex", Math.min(questions.size() - 1, safeIndex + 1));

        return "quiz/take";
    }

    @PostMapping("/{quizId}")
    public String submit(@PathVariable Long quizId,
                         @RequestParam(value = "q", required = false, defaultValue = "0") int questionIndex,
                         @RequestParam(value = "selectedOption", required = false) Long selectedOption,
                         @RequestParam(value = "action", required = false, defaultValue = "next") String action) {

        int next = questionIndex;
        if ("prev".equalsIgnoreCase(action)) {
            next = Math.max(0, questionIndex - 1);
            return "redirect:/quiz/" + quizId + "?q=" + next;
        }

        // UI-only flow: we accept the selection but don't persist scoring yet.
        // If selection is missing, keep user on same question.
        if (selectedOption == null) {
            return "redirect:/quiz/" + quizId + "?q=" + questionIndex + "&missing=true";
        }

        // Optimistic move forward; if we reach end, show completion modal.
        Quiz quiz = quizDAO.findWithQuestions(quizId);
        if (quiz == null || quiz.getQuestions() == null || quiz.getQuestions().isEmpty()) {
            return "redirect:/learning";
        }

        int total = quiz.getQuestions().size();
        if (questionIndex + 1 >= total) {
            return "redirect:/quiz/results?score=5&total=" + total;
        }

        next = questionIndex + 1;
        return "redirect:/quiz/" + quizId + "?q=" + next;
    }
}
