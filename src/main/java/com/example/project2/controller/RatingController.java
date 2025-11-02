package com.example.project2.controller;

import com.example.project2.model.Rating;
import com.example.project2.service.RatingService;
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
@RequestMapping("/ratings")
@PreAuthorize("hasAnyRole('ADMIN', 'SELLER')")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @GetMapping
    public String getAll(@RequestParam(defaultValue = "") String search,
                         @PageableDefault(size = 10) Pageable pageable, Model model) {
        model.addAttribute("ratings", ratingService.search(search, pageable));
        model.addAttribute("rating", new Rating());
        model.addAttribute("search", search);
        return "ratings";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute Rating rating, BindingResult bindingResult,
                         @RequestParam(defaultValue = "") String search,
                         @PageableDefault(size = 10) Pageable pageable, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("ratings", ratingService.search(search, pageable));
            model.addAttribute("search", search);
            return "ratings";
        }
        ratingService.save(rating);
        return "redirect:/ratings";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Rating rating = ratingService.findById(id).orElseThrow();
        model.addAttribute("rating", rating);
        return "editRating";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute Rating rating, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("rating", rating);
            return "editRating";
        }
        ratingService.save(rating);
        return "redirect:/ratings";
    }

    @GetMapping("/delete/{id}")
    public String deletePhysically(@PathVariable Long id) {
        ratingService.deletePhysically(id);
        return "redirect:/ratings";
    }

    @GetMapping("/softdelete/{id}")
    public String deleteLogically(@PathVariable Long id) {
        ratingService.deleteLogically(id);
        return "redirect:/ratings";
    }
}