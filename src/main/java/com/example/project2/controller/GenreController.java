package com.example.project2.controller;

import com.example.project2.model.Genre;
import com.example.project2.service.GenreService;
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
@RequestMapping("/genres")
@PreAuthorize("hasAnyRole('ADMIN', 'SELLER')")
public class GenreController {

    @Autowired
    private GenreService genreService;

    @GetMapping
    public String getAll(@RequestParam(defaultValue = "") String search,
                         @PageableDefault(size = 10) Pageable pageable, Model model) {
        model.addAttribute("genres", genreService.search(search, pageable));
        model.addAttribute("genre", new Genre());
        model.addAttribute("search", search);
        return "genres";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute Genre genre, BindingResult bindingResult,
                         @RequestParam(defaultValue = "") String search,
                         @PageableDefault(size = 10) Pageable pageable, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("genres", genreService.search(search, pageable));
            model.addAttribute("search", search);
            return "genres";
        }
        genreService.save(genre);
        return "redirect:/genres";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Genre genre = genreService.findById(id).orElseThrow();
        model.addAttribute("genre", genre);
        return "editGenre";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute Genre genre, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("genre", genre);
            return "editGenre";
        }
        genreService.save(genre);
        return "redirect:/genres";
    }

    @GetMapping("/delete/{id}")
    public String deletePhysically(@PathVariable Long id) {
        genreService.deletePhysically(id);
        return "redirect:/genres";
    }

    @GetMapping("/softdelete/{id}")
    public String deleteLogically(@PathVariable Long id) {
        genreService.deleteLogically(id);
        return "redirect:/genres";
    }
}