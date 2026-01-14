package com.mentra.controller;

import com.mentra.model.User;
import com.mentra.model.UserPreference;
import com.mentra.service.UserService;
import com.mentra.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;

@Controller
@RequestMapping("/profile")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    /**
     * Show user profile page
     */
    @GetMapping
    public String showProfile(Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            User user = userService.findById(userPrincipal.getUserId());
            model.addAttribute("user", user);
            return "user/profile";
        }
        return "redirect:/login";
    }
    
    /**
     * Show edit profile page
     */
    @GetMapping("/edit")
    public String showEditProfile(Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            User user = userService.findById(userPrincipal.getUserId());
            model.addAttribute("user", user);
            return "user/edit-profile";
        }
        return "redirect:/login";
    }
    
    /**
     * Process profile update
     */
    @PostMapping("/edit")
    public String updateProfile(@Valid @ModelAttribute("user") User user,
                               BindingResult bindingResult,
                               Authentication authentication,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        
        if (bindingResult.hasErrors()) {
            return "user/edit-profile";
        }
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            // Set the user ID to ensure we're updating the correct user
            user.setUserId(userPrincipal.getUserId());
            
            try {
                userService.updateUser(user);
                redirectAttributes.addFlashAttribute("message", "Profile updated successfully!");
                return "redirect:/profile";
            } catch (Exception e) {
                model.addAttribute("error", "Failed to update profile: " + e.getMessage());
                return "user/edit-profile";
            }
        }
        
        return "redirect:/login";
    }
    
    /**
     * Show change password page
     */
    @GetMapping("/change-password")
    public String showChangePassword() {
        return "user/change-password";
    }
    
    /**
     * Process password change
     */
    @PostMapping("/change-password")
    public String changePassword(@RequestParam("currentPassword") String currentPassword,
                                @RequestParam("newPassword") String newPassword,
                                @RequestParam("confirmPassword") String confirmPassword,
                                Authentication authentication,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        
        // Validate new password confirmation
        if (!newPassword.equals(confirmPassword)) {
            model.addAttribute("error", "New passwords do not match!");
            return "user/change-password";
        }
        
        // Validate password length
        if (newPassword.length() < 6) {
            model.addAttribute("error", "New password must be at least 6 characters long!");
            return "user/change-password";
        }
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            boolean success = userService.changePassword(userPrincipal.getUserId(), currentPassword, newPassword);
            
            if (success) {
                redirectAttributes.addFlashAttribute("message", "Password changed successfully!");
                return "redirect:/profile";
            } else {
                model.addAttribute("error", "Current password is incorrect!");
                return "user/change-password";
            }
        }
        
        return "redirect:/login";
    }
    
    /**
     * Show user preferences/settings page
     */
    @GetMapping("/settings")
    public String showSettings(Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            User user = userService.findById(userPrincipal.getUserId());
            model.addAttribute("user", user);
            model.addAttribute("preferences", user.getUserPreference());
            return "user/settings";
        }
        return "redirect:/login";
    }
    
    /**
     * Update user preferences/settings
     */
    @PostMapping("/settings")
    public String updateSettings(@ModelAttribute("preferences") UserPreference preferences,
                                Authentication authentication,
                                RedirectAttributes redirectAttributes) {
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            User user = userService.findById(userPrincipal.getUserId());
            
            // Update user preferences
            UserPreference userPrefs = user.getUserPreference();
            if (userPrefs == null) {
                userPrefs = new UserPreference(user);
                user.setUserPreference(userPrefs);
            }
            
            userPrefs.setTheme(preferences.getTheme());
            userPrefs.setFontSize(preferences.getFontSize());
            userPrefs.setLanguage(preferences.getLanguage());
            userPrefs.setNotificationsEnabled(preferences.getNotificationsEnabled());
            userPrefs.setTextToSpeechEnabled(preferences.getTextToSpeechEnabled());
            userPrefs.setHighContrastMode(preferences.getHighContrastMode());
            
            try {
                userService.updateUser(user);
                redirectAttributes.addFlashAttribute("message", "Settings updated successfully!");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "Failed to update settings: " + e.getMessage());
            }
        }
        
        return "redirect:/profile/settings";
    }
    
    /**
     * Show user badges and achievements
     */
    @GetMapping("/badges")
    public String showBadges(Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            User user = userService.findById(userPrincipal.getUserId());
            model.addAttribute("user", user);
            model.addAttribute("badges", user.getBadges());
            return "user/badges";
        }
        return "redirect:/login";
    }
}