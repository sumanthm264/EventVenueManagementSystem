package com.example.event.controller;

import com.example.event.model.User;
import com.example.event.model.Venue;
import com.example.event.service.VenueService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/venues")
public class VenueController {

    private final VenueService venueService;

    public VenueController(VenueService venueService) {
        this.venueService = venueService;
    }

    @GetMapping
    public String listVenues(Model model) {
        model.addAttribute("venues", venueService.getAvailableVenues());
        return "venues";
    }

    @GetMapping("/all")
    public String listAllVenues(Model model) {
        model.addAttribute("venues", venueService.getAllVenues());
        return "venues";
    }

    @GetMapping("/add")
    public String showAddForm(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || currentUser.getRole() == User.Role.CUSTOMER) {
            return "redirect:/login";
        }
        model.addAttribute("venue", new Venue());
        model.addAttribute("statuses", Venue.Status.values());
        return "venue-form";
    }

    @PostMapping("/add")
    public String addVenue(@ModelAttribute Venue venue, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || currentUser.getRole() == User.Role.CUSTOMER) {
            return "redirect:/login";
        }
        venueService.addVenue(venue);
        return "redirect:/venues/all";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || currentUser.getRole() == User.Role.CUSTOMER) {
            return "redirect:/login";
        }
        model.addAttribute("venue", venueService.getVenueDetails(id));
        model.addAttribute("statuses", Venue.Status.values());
        return "venue-form";
    }

    @PostMapping("/edit/{id}")
    public String editVenue(@PathVariable Long id, @ModelAttribute Venue venue, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || currentUser.getRole() == User.Role.CUSTOMER) {
            return "redirect:/login";
        }
        venueService.updateVenue(id, venue);
        return "redirect:/venues/all";
    }
}
