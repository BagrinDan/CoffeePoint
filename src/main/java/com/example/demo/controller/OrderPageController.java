package com.example.demo.controller;

import com.example.demo.model.composite.CoffeeComposite;
import com.example.demo.model.composite.SnackComposite;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/private")
@AllArgsConstructor
public class OrderPageController {
    private final CoffeeComposite coffeeComposite;
    private final SnackComposite snackComposite;

    // Coffee
    @GetMapping("/coffee_order")
    public String coffeeOrderPage() {
        return "private/coffee_order";
    }

    @GetMapping("/coffee_order_success")
    public String coffeeOrderSuccessPage() {
        return "private/coffee_order_success";
    }

    // Snack
    @GetMapping("/snack_order")
    public String snackOrderPage() {
        return "private/snack_order";
    }

    @GetMapping("/snack_order_success")
    public String snackOrderSuccessPage(){
        return "private/snack_order_success";
    }

    @GetMapping("/order_bundle")
    public String showBundlePage(Model model) {
        model.addAttribute("coffeeItems", coffeeComposite.getItems());

        model.addAttribute("snackItems", snackComposite.getItems());

        double grandTotal = coffeeComposite.getPrice() + snackComposite.getPrice();
        model.addAttribute("total", grandTotal);

        return "private/order_bundle";
    }

    @PostMapping("/order_bundle/purchase")
    public String purchaseBundle() {

        return "redirect:/private/order_bundle_success";
    }

    @GetMapping("/order_bundle_success")
    public String showBundleSuccessPage(Model model) {
        double grandTotal = coffeeComposite.getPrice() + snackComposite.getPrice();
        model.addAttribute("total", grandTotal);
        model.addAttribute("bundleName", "Morning Energy Combo");

        coffeeComposite.clear();
        snackComposite.clear();

        return "private/order_bundle_success";
    }
}
