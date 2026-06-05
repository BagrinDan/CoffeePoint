package com.example.demo.controller;


import com.example.demo.service.observer.Capuccino;
import com.example.demo.service.observer.PriceForm;
import com.example.demo.service.observer.PriceManager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;



@RequestMapping("/private")
@Controller
public class ChangeCostController {
    private final PriceManager priceManager;

    public ChangeCostController(PriceManager priceManager) {
        this.priceManager = priceManager;
    }

    @GetMapping("/change_cost")
    public String showForm(Model model) {
        PriceForm form = new PriceForm();
        form.setPrice(priceManager.getCurrentPrice());

        model.addAttribute("priceForm", form);
        model.addAttribute("currentPrice", priceManager.getCurrentPrice());
        // Передаем список всех наблюдателей
        model.addAttribute("observers", priceManager.getObservers());

        return "private/change_cost";
    }

    @PostMapping("/update_price")
    public String updatePrice(@ModelAttribute("priceForm") PriceForm priceForm) {
        priceManager.updatePrice(priceForm.getPrice());
        return "redirect:/";
    }

    // Метод для добавления нового наблюдателя (например, Капучино)
    @PostMapping("/add_observer")
    public String addObserver() {
        Capuccino newCoffee = new Capuccino(priceManager);
        priceManager.addObserver(newCoffee);
        return "redirect:/private/change_cost";
    }
}

