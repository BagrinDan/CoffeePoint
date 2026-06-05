package com.example.demo.controller.Supplement;

import com.example.demo.model.dto.Request.service_request.SupplementOrderRequest;
import com.example.demo.model.enums.supplement_enums.ImplementorEnum;
import com.example.demo.service.bridge.BridgeDispatcher;
import com.example.demo.service.bridge.abstraction.SupplementService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RequestMapping("/private")
@Controller
public class SupplementOrderController {
    private final BridgeDispatcher dispatcher;

    public SupplementOrderController(BridgeDispatcher dispatcher){
        this.dispatcher = dispatcher;
    }

    // -- Methods --
    @PostMapping("/place_order")
    public String orderTea(@ModelAttribute SupplementOrderRequest request, RedirectAttributes redirectAttributes) {
        double finalPrice = this.dispatcher.dispatchOrder(request);

        redirectAttributes.addFlashAttribute("orderSuccess", true);
        redirectAttributes.addFlashAttribute("finalPrice", finalPrice);
        redirectAttributes.addFlashAttribute("productType", request.getType());
        redirectAttributes.addFlashAttribute("makerType", request.getImplementor());
        String duration;
        if(request.getImplementor() == ImplementorEnum.NEWBIE){
            duration = "4 seconds";
        } else if(request.getImplementor() == ImplementorEnum.REGULAR){
            duration = "2 seconds";
        } else{
            duration = "Instant";
        }

        redirectAttributes.addFlashAttribute("durationMessage", duration);

        return "redirect:/private/supplement_order";
    }
}
