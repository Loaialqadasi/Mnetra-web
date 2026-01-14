package com.mentra.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mentra.dao.FeedbackDAO;
import com.mentra.model.Feedback;
import com.mentra.service.CustomUserDetailsService;

@Controller
@RequestMapping("/feedback")
public class FeedbackController {
    
    @Autowired
    private FeedbackDAO feedbackDAO;
    
    /**
     * Show feedback form
     */
    @GetMapping
    public String showFeedbackForm(Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            model.addAttribute("feedback", new Feedback());
            return "feedback/feedback-form";
        }
        return "redirect:/login";
    }
    
    /**
     * Submit feedback
     */
    @PostMapping
    public String submitFeedback(@Valid @ModelAttribute("feedback") Feedback feedback,
                                BindingResult bindingResult,
                                Authentication authentication,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        
        if (bindingResult.hasErrors()) {
            return "feedback/feedback-form";
        }
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            feedback.setUser(userPrincipal.getUser());
            
            try {
                feedbackDAO.save(feedback);
                redirectAttributes.addFlashAttribute("message", "Thank you for your feedback! We appreciate your input.");
                return "redirect:/feedback/success";
            } catch (Exception e) {
                model.addAttribute("error", "Failed to submit feedback: " + e.getMessage());
                return "feedback/feedback-form";
            }
        }
        
        return "redirect:/login";
    }
    
    /**
     * Show feedback success page
     */
    @GetMapping("/success")
    public String showFeedbackSuccess() {
        return "feedback/feedback-success";
    }
    
    /**
     * Show user's feedback history
     */
    @GetMapping("/my-feedback")
    public String showMyFeedback(Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            List<Feedback> userFeedback = feedbackDAO.findByUserId(userPrincipal.getUserId());
            model.addAttribute("feedbackList", userFeedback);
            return "feedback/my-feedback";
        }
        return "redirect:/login";
    }
    
    /**
     * Submit feedback for specific resource
     */
    @PostMapping("/resource/{resourceId}")
    public String submitResourceFeedback(@PathVariable Long resourceId,
                                        @RequestParam("rating") Integer rating,
                                        @RequestParam("message") String message,
                                        Authentication authentication,
                                        RedirectAttributes redirectAttributes) {
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            Feedback feedback = new Feedback();
            feedback.setUser(userPrincipal.getUser());
            feedback.setFeedbackType(Feedback.FeedbackType.RESOURCE);
            feedback.setRelatedId(resourceId);
            feedback.setRating(rating);
            feedback.setMessage(message);
            feedback.setSubject("Resource Feedback");
            
            try {
                feedbackDAO.save(feedback);
                redirectAttributes.addFlashAttribute("message", "Thank you for rating this resource!");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "Failed to submit feedback: " + e.getMessage());
            }
        }
        
        return "redirect:/learning/" + resourceId;
    }
    
    /**
     * Submit feedback for quiz
     */
    @PostMapping("/quiz/{quizId}")
    public String submitQuizFeedback(@PathVariable Long quizId,
                                    @RequestParam("rating") Integer rating,
                                    @RequestParam("message") String message,
                                    Authentication authentication,
                                    RedirectAttributes redirectAttributes) {
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            Feedback feedback = new Feedback();
            feedback.setUser(userPrincipal.getUser());
            feedback.setFeedbackType(Feedback.FeedbackType.QUIZ);
            feedback.setRelatedId(quizId);
            feedback.setRating(rating);
            feedback.setMessage(message);
            feedback.setSubject("Quiz Feedback");
            
            try {
                feedbackDAO.save(feedback);
                redirectAttributes.addFlashAttribute("message", "Thank you for your quiz feedback!");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "Failed to submit feedback: " + e.getMessage());
            }
        }
        
        return "redirect:/quiz/results";
    }
    
    /**
     * Submit feedback for chatbot
     */
    @PostMapping("/chatbot")
    @ResponseBody
    public String submitChatbotFeedback(@RequestParam("rating") Integer rating,
                                       @RequestParam("message") String message,
                                       Authentication authentication) {
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            Feedback feedback = new Feedback();
            feedback.setUser(userPrincipal.getUser());
            feedback.setFeedbackType(Feedback.FeedbackType.CHATBOT);
            feedback.setRating(rating);
            feedback.setMessage(message);
            feedback.setSubject("Chatbot Feedback");
            
            try {
                feedbackDAO.save(feedback);
                return "success";
            } catch (Exception e) {
                return "error";
            }
        }
        
        return "unauthorized";
    }
    
    // Admin methods for managing feedback
    
    /**
     * Show admin feedback management page
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String showAdminFeedback(Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            if (!userPrincipal.getRole().name().equals("ADMIN")) {
                return "redirect:/access-denied";
            }
            
            model.addAttribute("pendingFeedback", feedbackDAO.findPendingFeedback());
            model.addAttribute("allFeedback", feedbackDAO.findAll());
            model.addAttribute("feedbackStats", feedbackDAO.getFeedbackStatistics());
            return "admin/feedback-management";
        }
        return "redirect:/login";
    }
    
    /**
     * Respond to feedback
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/respond/{feedbackId}")
    public String respondToFeedback(@PathVariable Long feedbackId,
                                   @RequestParam("response") String response,
                                   Authentication authentication,
                                   RedirectAttributes redirectAttributes) {
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            if (!userPrincipal.getRole().name().equals("ADMIN")) {
                return "redirect:/access-denied";
            }
            
            Feedback feedback = feedbackDAO.findById(feedbackId);
            if (feedback != null) {
                feedback.setAdminResponse(response);
                feedback.setStatus(Feedback.Status.RESOLVED);
                feedback.setRespondedBy(userPrincipal.getUser());
                
                try {
                    feedbackDAO.update(feedback);
                    redirectAttributes.addFlashAttribute("message", "Response sent successfully!");
                } catch (Exception e) {
                    redirectAttributes.addFlashAttribute("error", "Failed to send response: " + e.getMessage());
                }
            }
        }
        
        return "redirect:/feedback/admin";
    }
    
    /**
     * Update feedback status
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/status/{feedbackId}")
    public String updateFeedbackStatus(@PathVariable Long feedbackId,
                                      @RequestParam("status") Feedback.Status status,
                                      Authentication authentication,
                                      RedirectAttributes redirectAttributes) {
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            if (!userPrincipal.getRole().name().equals("ADMIN")) {
                return "redirect:/access-denied";
            }
            
            Feedback feedback = feedbackDAO.findById(feedbackId);
            if (feedback != null) {
                feedback.setStatus(status);
                
                try {
                    feedbackDAO.update(feedback);
                    redirectAttributes.addFlashAttribute("message", "Feedback status updated successfully!");
                } catch (Exception e) {
                    redirectAttributes.addFlashAttribute("error", "Failed to update status: " + e.getMessage());
                }
            }
        }
        
        return "redirect:/feedback/admin";
    }
}