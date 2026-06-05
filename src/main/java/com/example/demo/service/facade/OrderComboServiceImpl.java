package com.example.demo.service.facade;

import com.example.demo.model.dto.Request.service_request.ComboOrderRequest;
import com.example.demo.model.dto.Response.order_response.ComboOrderResponse;
import com.example.demo.model.entity.ComboOrderEntity;
import com.example.demo.model.entity.User;
import com.example.demo.repository.OrderComboRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.inteface.service_interfaces.DiscountService;
import com.example.demo.service.inteface.service_interfaces.OrderComboService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;


// Facade class
@Service
public class OrderComboServiceImpl implements OrderComboService {

    private final UserRepository userRepository;
    private final OrderComboRepository orderRepository;
    private final OrderComboProvider provider;
    private final DiscountService discountService;

    public OrderComboServiceImpl(OrderComboRepository orderRepository,
                                 UserRepository userRepository,
                                 OrderComboProvider provider,
                                 DiscountService discountService){

        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.provider = provider;
        this.discountService = discountService;
    }

    @Override
    public ComboOrderResponse createOrder(ComboOrderRequest request){
        ComboOrder type = provider.createCombo(request.getComboType());
        BigDecimal basePrice = BigDecimal.valueOf(type.getPrice());

        BigDecimal discount = BigDecimal.ZERO;
        BigDecimal discountPrice = basePrice;

        if(discountService.isDiscountTime(LocalDate.now().getDayOfWeek())){
            discount = discountService.getDiscount();
            discountPrice = discountService.makeDiscount(basePrice).setScale(0, RoundingMode.FLOOR);
        }

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth == null){
            throw new RuntimeException("User is not authenticated");
        }

        String username = auth.getName();
        User user = userRepository.findUserByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ComboOrderEntity entity = ComboOrderEntity.builder()
                .user(user)
                .comboType(type.getComboDescription())
                .price(basePrice)
                .build();
        this.orderRepository.save(entity);

        return ComboOrderResponse.builder()
                .description(type.getComboDescription())
                .price(basePrice)
                .discount(discount)
                .discountPrice(discountPrice)
                .build();
    }

}


/*
*     public ComboOrderResponse createCombo(ComboOrderRequest request){
        OrderComboFactory creator = creators.get(request.getComboType());

        if (creator == null) {
            throw new IllegalArgumentException("[!] Error: Unknown coffee type: " + request.getComboType());
        }

        ComboOrder comboOrder = creator.create();

        return ComboOrderResponse.builder()
                .price(comboOrder.getPrice())
                .description(comboOrder.getComboDescription())
                .build();
    }
*
* */
