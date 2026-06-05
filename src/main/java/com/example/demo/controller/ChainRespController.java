package com.example.demo.controller;


import com.example.demo.service.chain_of_resp.CoffeeChainService;
import com.example.demo.service.chain_of_resp.CoffeeOrder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/private")
@Controller
@AllArgsConstructor
public class ChainRespController {
    private final CoffeeChainService coffeeOrderService;

    @GetMapping("/chain")
    public String getPage(){
        return "/private/chain";
    }

    @PostMapping("/get_chain")
    public String getChain(CoffeeOrder order){
        this.coffeeOrderService.processOrder(order);
        return "redirect:/";
    }

}
