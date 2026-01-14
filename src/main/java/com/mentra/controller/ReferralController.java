package com.mentra.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mentra.dao.CounselingReferralDAO;
import com.mentra.model.CounselingReferral;
import com.mentra.service.CustomUserDetailsService;

@Controller
@RequestMapping("/referral")
public class ReferralController {

    @Autowired
    private CounselingReferralDAO counselingReferralDAO;

    @GetMapping
    public String referralHome(Model model, Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal =
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();

            List<CounselingReferral> myReferrals = counselingReferralDAO.findByUserId(userPrincipal.getUserId());

            model.addAttribute("referral", new CounselingReferral());
            model.addAttribute("myReferrals", myReferrals);
            model.addAttribute("referralTypes", CounselingReferral.ReferralType.values());
            model.addAttribute("urgencyLevels", CounselingReferral.UrgencyLevel.values());
            model.addAttribute("contactMethods", CounselingReferral.ContactMethod.values());

            return "referral/index";
        }
        return "redirect:/login";
    }

    @PostMapping
    public String submitReferral(@Valid @ModelAttribute("referral") CounselingReferral referral,
                                BindingResult bindingResult,
                                Authentication authentication,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("referralTypes", CounselingReferral.ReferralType.values());
            model.addAttribute("urgencyLevels", CounselingReferral.UrgencyLevel.values());
            model.addAttribute("contactMethods", CounselingReferral.ContactMethod.values());
            return "referral/index";
        }

        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetailsService.CustomUserPrincipal) {
            CustomUserDetailsService.CustomUserPrincipal userPrincipal =
                (CustomUserDetailsService.CustomUserPrincipal) authentication.getPrincipal();

            referral.setUser(userPrincipal.getUser());
            if (referral.getReferralType() == null) {
                referral.setReferralType(CounselingReferral.ReferralType.ROUTINE);
            }
            if (referral.getUrgencyLevel() == null) {
                referral.setUrgencyLevel(CounselingReferral.UrgencyLevel.MEDIUM);
            }

            try {
                counselingReferralDAO.save(referral);
                redirectAttributes.addFlashAttribute("message", "Referral request submitted. We will contact you soon.");
                return "redirect:/referral";
            } catch (Exception e) {
                model.addAttribute("error", "Failed to submit referral: " + e.getMessage());
                model.addAttribute("referralTypes", CounselingReferral.ReferralType.values());
                model.addAttribute("urgencyLevels", CounselingReferral.UrgencyLevel.values());
                model.addAttribute("contactMethods", CounselingReferral.ContactMethod.values());
                return "referral/index";
            }
        }

        return "redirect:/login";
    }
}
