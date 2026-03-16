package com.example.blooddonor.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.blooddonor.model.Donor;
import com.example.blooddonor.service.DonorService;

@Controller
public class DonorController {

    @Autowired
    private DonorService service;

    @GetMapping("/")
    public String viewHomePage(Model model,
                               @RequestParam(required = false) String keyword){

        model.addAttribute("donors", service.searchDonors(keyword));
        model.addAttribute("keyword", keyword);

        return "index";
    }

    @GetMapping("/add")
    public String showAddForm(){
        return "add-donor";
    }

    @PostMapping("/save")
    public String saveDonor(Donor donor){

        service.saveDonor(donor);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteDonor(@PathVariable Long id){

        service.deleteDonor(id);

        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model){

        Donor donor = service.getDonorById(id);
        model.addAttribute("donor", donor);

        return "edit-donor";
    }

    @PostMapping("/update")
    public String updateDonor(Donor donor){

        service.saveDonor(donor);

        return "redirect:/";
    }

    // Dashboard Page
    @GetMapping("/dashboard")
    public String dashboard(Model model){

        model.addAttribute("stats", service.bloodGroupStats());

        return "dashboard";
    }

}