package com.example.project2.controller;

import com.example.project2.model.*;
import com.example.project2.repository.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/games")
public class GameController {

    @Autowired private GameRepository gameRepository;
    @Autowired private DeveloperRepository developerRepository;
    @Autowired private GenreRepository genreRepository;
    @Autowired private PlatformRepository platformRepository;
    @Autowired private RatingRepository ratingRepository;

    // Список игр
    @GetMapping
    public String listGames(Model model) {
        model.addAttribute("games", gameRepository.findAll());
        return "games/list";
    }

    // Форма добавления
    @PreAuthorize("hasAnyRole('ADMIN', 'SELLER')")
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("game", new Game());
        model.addAttribute("developers", developerRepository.findAll());
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("platforms", platformRepository.findAll());
        model.addAttribute("ratings", ratingRepository.findAll());
        return "games/form";
    }

    // Сохранение
    @PreAuthorize("hasAnyRole('ADMIN', 'SELLER')")
    @PostMapping
    public String saveGame(@Valid @ModelAttribute("game") Game game,
                           BindingResult result,
                           @RequestParam(required = false) List<Long> genreIds,
                           @RequestParam(required = false) List<Long> platformIds,
                           Model model) {

        if (result.hasErrors()) {
            model.addAttribute("developers", developerRepository.findAll());
            model.addAttribute("genres", genreRepository.findAll());
            model.addAttribute("platforms", platformRepository.findAll());
            model.addAttribute("ratings", ratingRepository.findAll());
            return "games/form";
        }

        // Исправление: используем HashSet
        if (genreIds != null && !genreIds.isEmpty()) {
            Set<Genre> genres = new HashSet<>(genreRepository.findAllById(genreIds));
            game.setGenres(genres);
        } else {
            game.setGenres(new HashSet<>());
        }

        if (platformIds != null && !platformIds.isEmpty()) {
            Set<Platform> platforms = new HashSet<>(platformRepository.findAllById(platformIds));
            game.setPlatforms(platforms);
        } else {
            game.setPlatforms(new HashSet<>());
        }

        gameRepository.save(game);
        return "redirect:/games";
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/buy/{id}")
    public String buyGame(@PathVariable Long id) {
        return "redirect:/orders";
    }
}