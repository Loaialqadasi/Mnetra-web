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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mentra.model.LearningResource;
import com.mentra.service.CustomUserDetailsService;
import com.mentra.service.LearningResourceService;

@Controller
@RequestMapping("/learning")
public class LearningResourceController {
    
    @Autowired
    private LearningResourceService learningResourceService;
    
    /**
     * Show learning resources page
     */
    @GetMapping
    public String showLearningResources(Model model,
                                       @RequestParam(value = "category", required = false) String category,
                                       @RequestParam(value = "search", required = false) String search) {
        
        List<LearningResource> resources;
        
        if (search != null && !search.trim().isEmpty()) {
            resources = learningResourceService.searchResources(search);
            model.addAttribute("searchTerm", search);
        } else if (category != null && !category.trim().isEmpty()) {
            resources = learningResourceService.findByCategory(category);
            model.addAttribute("selectedCategory", category);
        } else {
            resources = learningResourceService.getAllResources();
        }
        
        model.addAttribute("resources", resources);
        model.addAttribute("categories", learningResourceService.getAllCategories());
        model.addAttribute("featuredResources", learningResourceService.getFeaturedResources());
        model.addAttribute("mostViewedResources", learningResourceService.getMostViewedResources(5));
        
        return "learning/resources";
    }
    
    /**
     * View a specific learning resource
     */
    @GetMapping("/{resourceId}")
    public String viewResource(@PathVariable Long resourceId, Model model) {
        LearningResource resource = learningResourceService.viewResource(resourceId);
        
        if (resource == null) {
            return "redirect:/learning?error=notfound";
        }
        
        model.addAttribute("resource", resource);
        model.addAttribute("relatedResources", 
            learningResourceService.findByCategory(resource.getCategory()));
        
        return "learning/resource-detail";
    }
    
    /**
     * Show featured resources
     */
    @GetMapping("/featured")
    public String showFeaturedResources(Model model) {
        model.addAttribute("resources", learningResourceService.getFeaturedResources());
        model.addAttribute("pageTitle", "Featured Resources");
        return "learning/resources";
    }
    
    /**
     * Show most viewed resources
     */
    @GetMapping("/popular")
    public String showPopularResources(Model model) {
        model.addAttribute("resources", learningResourceService.getMostViewedResources(20));
        model.addAttribute("pageTitle", "Most Popular Resources");
        return "learning/resources";
    }
    
    /**
     * Show recent resources
     */
    @GetMapping("/recent")
    public String showRecentResources(Model model) {
        model.addAttribute("resources", learningResourceService.getRecentResources(20));
        model.addAttribute("pageTitle", "Recent Resources");
        return "learning/resources";
    }
    
    /**
     * Show resources by category
     */
    @GetMapping("/category/{category}")
    public String showResourcesByCategory(@PathVariable String category, Model model) {
        model.addAttribute("resources", learningResourceService.findByCategory(category));
        model.addAttribute("selectedCategory", category);
        model.addAttribute("categories", learningResourceService.getAllCategories());
        model.addAttribute("pageTitle", "Resources in " + category);
        return "learning/resources";
    }
    
    // Admin-only methods for managing resources
    
    /**
     * Show admin resource management page
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String showAdminResources(Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            if (!userPrincipal.getRole().name().equals("ADMIN")) {
                return "redirect:/access-denied";
            }
            
            model.addAttribute("resources", learningResourceService.getAllResources());
            return "admin/resources";
        }
        return "redirect:/login";
    }
    
    /**
     * Show create resource form
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/create")
    public String showCreateResourceForm(Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            if (!userPrincipal.getRole().name().equals("ADMIN")) {
                return "redirect:/access-denied";
            }
            
            model.addAttribute("resource", new LearningResource());
            model.addAttribute("categories", learningResourceService.getAllCategories());
            return "admin/create-resource";
        }
        return "redirect:/login";
    }
    
    /**
     * Process create resource
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/create")
    public String createResource(@Valid @ModelAttribute("resource") LearningResource resource,
                                BindingResult bindingResult,
                                Authentication authentication,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", learningResourceService.getAllCategories());
            return "admin/create-resource";
        }
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            if (!userPrincipal.getRole().name().equals("ADMIN")) {
                return "redirect:/access-denied";
            }
            
            resource.setCreatedBy(userPrincipal.getUser());
            
            try {
                learningResourceService.createResource(resource);
                redirectAttributes.addFlashAttribute("message", "Resource created successfully!");
                return "redirect:/learning/admin";
            } catch (Exception e) {
                model.addAttribute("error", "Failed to create resource: " + e.getMessage());
                model.addAttribute("categories", learningResourceService.getAllCategories());
                return "admin/create-resource";
            }
        }
        
        return "redirect:/login";
    }
    
    /**
     * Show edit resource form
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/edit/{resourceId}")
    public String showEditResourceForm(@PathVariable Long resourceId, Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            if (!userPrincipal.getRole().name().equals("ADMIN")) {
                return "redirect:/access-denied";
            }
            
            LearningResource resource = learningResourceService.findById(resourceId);
            if (resource == null) {
                return "redirect:/learning/admin?error=notfound";
            }
            
            model.addAttribute("resource", resource);
            model.addAttribute("categories", learningResourceService.getAllCategories());
            return "admin/edit-resource";
        }
        return "redirect:/login";
    }
    
    /**
     * Process edit resource
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/edit/{resourceId}")
    public String updateResource(@PathVariable Long resourceId,
                                @Valid @ModelAttribute("resource") LearningResource resource,
                                BindingResult bindingResult,
                                Authentication authentication,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", learningResourceService.getAllCategories());
            return "admin/edit-resource";
        }
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            if (!userPrincipal.getRole().name().equals("ADMIN")) {
                return "redirect:/access-denied";
            }
            
            resource.setResourceId(resourceId);
            
            try {
                learningResourceService.updateResource(resource);
                redirectAttributes.addFlashAttribute("message", "Resource updated successfully!");
                return "redirect:/learning/admin";
            } catch (Exception e) {
                model.addAttribute("error", "Failed to update resource: " + e.getMessage());
                model.addAttribute("categories", learningResourceService.getAllCategories());
                return "admin/edit-resource";
            }
        }
        
        return "redirect:/login";
    }
    
    /**
     * Delete resource
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/delete/{resourceId}")
    public String deleteResource(@PathVariable Long resourceId,
                                Authentication authentication,
                                RedirectAttributes redirectAttributes) {
        
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();
            
            if (!userPrincipal.getRole().name().equals("ADMIN")) {
                return "redirect:/access-denied";
            }
            
            try {
                learningResourceService.deleteResource(resourceId);
                redirectAttributes.addFlashAttribute("message", "Resource deleted successfully!");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "Failed to delete resource: " + e.getMessage());
            }
        }
        
        return "redirect:/learning/admin";
    }
}