package org.example.app.controller;

import org.example.app.dto.ClientDtoRequest;
import org.example.app.entity.Client;
import org.example.app.service.client.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.List;

@Controller
public class ClientController {

    @Autowired
    private ClientService service;

    @GetMapping("/clients")
    public String fetchAllClients(Model model) {
        List<Client> clientList = service.fetchAll();
        model.addAttribute("title", "F1RST Clients");
        if (clientList.isEmpty()) {
            model.addAttribute("clientsInfo", "No clients yet! " +
                    "\nPlease add information about clients.");
        } else {
            model.addAttribute("clients", clientList);
        }
        model.addAttribute("fragmentName", "client-list");
        return "layout";
    }

    @RequestMapping("/create-client")
    public String createClient(Model model) {
        model.addAttribute("title", "Add Client");
        model.addAttribute("fragmentName", "client-add");
        return "layout";
    }

    @RequestMapping(value = "/add-client", method = RequestMethod.POST)
    public RedirectView addClient(@ModelAttribute ClientDtoRequest request) {
        RedirectView redirectView = new RedirectView("./clients");
        if (service.create(request))
            return redirectView;
        else return redirectView;
    }

    @RequestMapping("/update-client/{id}")
    public String updateClient(@PathVariable("id") Long id, Model model) {
        model.addAttribute("title", "Update Client");
        Client client = service.fetchById(id);
        model.addAttribute("client", client);
        model.addAttribute("fragmentName", "client-update");
        return "layout";
    }

    @RequestMapping(value = "/change-client", method = RequestMethod.POST)
    public RedirectView changeClient(@ModelAttribute ClientDtoRequest request) {
        RedirectView redirectView = new RedirectView("./clients");
        if (service.update(request.id(), request))
            return redirectView;
        else return redirectView;
    }

    @RequestMapping("/delete-client/{id}")
    public RedirectView deleteClient(@PathVariable("id") Long id) {
        RedirectView redirectView = new RedirectView("../clients");
        if (service.delete(id)) {
            return redirectView;
        } else return redirectView;
    }
}
