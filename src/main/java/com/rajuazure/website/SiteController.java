package com.rajuazure.website;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class SiteController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "Learn Azure. Build Skills. Get Job-Ready.");
        return "index";
    }

    @GetMapping("/about")
    public String about() { return "about"; }

    @GetMapping("/services")
    public String services() { return "services"; }

    @GetMapping("/products")
    public String products() { return "products"; }

    @GetMapping("/payment")
    public String payment() { return "payment"; }

    @GetMapping("/resources")
    public String resources() { return "resources"; }

    @GetMapping("/testimonials")
    public String testimonials() { return "testimonials"; }

    @GetMapping("/contact")
    public String contact() { return "contact"; }

    @PostMapping("/contact")
    public String submitContact(@RequestParam String name,
                                @RequestParam String email,
                                @RequestParam String message,
                                RedirectAttributes redirectAttributes) {
        // Demo only: connect this endpoint to email/CRM/database before production use.
        redirectAttributes.addFlashAttribute("successMessage",
                "Thank you, " + name + ". Your message has been received in this demo.");
        return "redirect:/contact";
    }
}
