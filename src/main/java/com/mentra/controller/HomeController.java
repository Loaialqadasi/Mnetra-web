package com.mentra.controller;

import com.mentra.service.LearningResourceService;
import com.mentra.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @Autowired
    private LearningResourceService learningResourceService;
    
    /**
     * Home page - redirects to dashboard if authenticated, otherwise shows landing page
     */
    @GetMapping("/")
    public String home() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !auth.getName().equals("anonymousUser")) {
            return "redirect:/dashboard";
        }
        return "index";
    }
    
    /**
     * Dashboard page for authenticated users
     */
    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            model.addAttribute("user", userPrincipal.getUser());
            model.addAttribute("fullName", userPrincipal.getFullName());
            model.addAttribute("role", userPrincipal.getRole());
            
            // Add dashboard data
            model.addAttribute("featuredResources", learningResourceService.getFeaturedResources());
            model.addAttribute("recentResources", learningResourceService.getRecentResources(5));
            
            // Check user role and redirect to appropriate dashboard
            if (userPrincipal.getRole().name().equals("ADMIN")) {
                return "admin/dashboard";
            } else {
                return "student/dashboard";
            }
        }
        
        return "redirect:/login";
    }
    
    /**
     * About page
     */
    @GetMapping("/about")
    public String about() {
        return "about";
    }
    
    /**
     * Contact page
     */
    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}