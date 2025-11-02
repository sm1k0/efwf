package com.example.project2.controller;

import com.example.project2.model.Platform;
import com.example.project2.service.PlatformService;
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
@RequestMapping("/platforms")
@PreAuthorize("hasAnyRole('ADMIN', 'SELLER')")
public class PlatformController {

    @Autowired
    private PlatformService platformService;

    @GetMapping
    public String getAll(@RequestParam(defaultValue = "") String search,
                         @PageableDefault(size = 10) Pageable pageable, Model model) {
        model.addAttribute("platforms", platformService.search(search, pageable));
        model.addAttribute("platform", new Platform());
        model.addAttribute("search", search);
        return "platforms";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute Platform platform, BindingResult bindingResult,
                         @RequestParam(defaultValue = "") String search,
                         @PageableDefault(size = 10) Pageable pageable, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("platforms", platformService.search(search, pageable));
            model.addAttribute("search", search);
            return "platforms";
        }
        platformService.save(platform);
        return "redirect:/platforms";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Platform platform = platformService.findById(id).orElseThrow();
        model.addAttribute("platform", platform);
        return "editPlatform";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute Platform platform, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("platform", platform);
            return "editPlatform";
        }
        platformService.save(platform);
        return "redirect:/platforms";
    }

    @GetMapping("/delete/{id}")
    public String deletePhysically(@PathVariable Long id) {
        platformService.deletePhysically(id);
        return "redirect:/platforms";
    }

    @GetMapping("/softdelete/{id}")
    public String deleteLogically(@PathVariable Long id) {
        platformService.deleteLogically(id);
        return "redirect:/platforms";
    }
}