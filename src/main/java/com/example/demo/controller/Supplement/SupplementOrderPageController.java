package com.example.demo.controller.Supplement;

import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/private")
public class SupplementOrderPageController {

    @GetMapping("/supplement_order")
    public String getSupplementPage(){
        return "/private/supplement_order";
    }

    @GetMapping("/place_order")
    public String getPlaceOrder(){
        return "/private/place_order";
    }
}
