package com.example.demo.controller.menu;


import com.example.demo.model.dto.Request.service_request.ComboOrderRequest;
import com.example.demo.model.dto.Response.order_response.ComboOrderResponse;
import com.example.demo.service.inteface.service_interfaces.OrderComboService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/private")
@AllArgsConstructor
public class MenuApiController {
    private final OrderComboService orderService;

    @PostMapping("/combo_order")
    public String comboOrder(@ModelAttribute ComboOrderRequest request, Model model){
        ComboOrderResponse response = orderService.createOrder(request);

        model.addAttribute("price", response.getPrice());
        model.addAttribute("order", response.getDescription());
        model.addAttribute("discount", response.getDiscount());
        model.addAttribute("discount_price", response.getDiscountPrice());

        return "private/coffee_order_success";
    }


}
