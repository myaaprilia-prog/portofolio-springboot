
package com.portofolio.controller;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.portofolio.service.PortofolioService;

@Controller
public class PageController {

    private final PortofolioService service;

    public PageController(PortofolioService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("profile", service.getProfile());
        model.addAttribute("skills", service.getSkills());
        model.addAttribute("projects", service.getProjects());

        model.addAttribute("education", List.of(
            Map.of(
                "school", "SDN UPT Hiyang Bana SP1",
                "year", "Elementary School",
                "description", "Completed Grades 1–3."
            ),
            Map.of(
                "school", "MI Islamiyah Keputon",
                "year", "Elementary School",
                "description", "Continued education in Grade 4."
            ),
            Map.of(
                "school", "SD Islam Miftahul Huda",
                "year", "Elementary School",
                "description", "Completed Grades 5–6."
            ),
            Map.of(
                "school", "MTs Assaid Blado",
                "year", "Junior High School",
                "description", "Completed junior high school education."
            ),
            Map.of(
                "school", "SMKS Tunas Harapan Rimbo Bujang",
                "year", "Senior High School",
                "description", "Studied Accounting and Finance."
            ),
            Map.of(
                "school", "Politeknik Kelapa Sawit Citra Widya Edukasi",
                "year", "Higher Education — Present",
                "description", "Currently pursuing a Diploma IV in Software Engineering (Teknologi Rekayasa Perangkat Lunak)."
            )
        ));

        return "index";
    }
}
