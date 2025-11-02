package com.example.project2.controller;

import com.example.project2.model.Developer;
import com.example.project2.service.DeveloperService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/developers")
@PreAuthorize("hasAnyRole('ADMIN', 'SELLER')")
public class DeveloperController {

    @Autowired
    private DeveloperService developerService;

    @GetMapping
    public String getAll(@RequestParam(defaultValue = "") String search,
                         @PageableDefault(size = 10) Pageable pageable, Model model) {
        model.addAttribute("developers", developerService.search(search, pageable));
        model.addAttribute("developer", new Developer());
        model.addAttribute("search", search);
        return "developers";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute Developer developer, BindingResult bindingResult,
                         @RequestParam(defaultValue = "") String search,
                         @PageableDefault(size = 10) Pageable pageable, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("developers", developerService.search(search, pageable));
            model.addAttribute("search", search);
            return "developers";
        }
        developerService.save(developer);
        return "redirect:/developers";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Developer developer = developerService.findById(id).orElseThrow();
        model.addAttribute("developer", developer);
        return "editDeveloper";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute Developer developer, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("developer", developer);
            return "editDeveloper";
        }
        developerService.save(developer);
        return "redirect:/developers";
    }

    @GetMapping("/delete/{id}")
    public String deletePhysically(@PathVariable Long id) {
        developerService.deletePhysically(id);
        return "redirect:/developers";
    }

    @GetMapping("/softdelete/{id}")
    public String deleteLogically(@PathVariable Long id) {
        developerService.deleteLogically(id);
        return "redirect:/developers";
    }
}