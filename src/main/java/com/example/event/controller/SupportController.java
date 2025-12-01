package com.example.event.controller;

import com.example.event.model.SupportTicket;
import com.example.event.model.User;
import com.example.event.service.SupportService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/support")
public class SupportController {

    private final SupportService supportService;

    public SupportController(SupportService supportService) {
        this.supportService = supportService;
    }

    @GetMapping
    public String listTickets(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        if (currentUser.getRole() == User.Role.ADMIN ||
                currentUser.getRole() == User.Role.EVENT_MANAGER) {
            model.addAttribute("tickets", supportService.getAllTickets());
        } else {
            model.addAttribute("tickets", supportService.getTicketsForUser(currentUser));
        }
        model.addAttribute("ticket", new SupportTicket());
        return "support";
    }

    @PostMapping("/create")
    public String createTicket(@RequestParam String issueDescription,
                               HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        SupportTicket ticket = new SupportTicket();
        ticket.setCustomer(currentUser);
        ticket.setIssueDescription(issueDescription);
        supportService.createTicket(ticket);
        return "redirect:/support";
    }

    @PostMapping("/resolve/{id}")
    public String resolveTicket(@PathVariable Long id, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null ||
                (currentUser.getRole() == User.Role.CUSTOMER)) {
            return "redirect:/login";
        }
        supportService.resolveTicket(id);
        return "redirect:/support";
    }
}
