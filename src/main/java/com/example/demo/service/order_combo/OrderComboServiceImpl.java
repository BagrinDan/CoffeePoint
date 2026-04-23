package com.example.demo.service.order_combo;

import com.example.demo.model.dto.Request.service_request.ComboOrderRequest;
import com.example.demo.model.dto.Response.order_response.ComboOrderResponse;
import com.example.demo.model.entity.ComboOrderEntity;
import com.example.demo.model.entity.User;
import com.example.demo.model.enums.combo_enums.ComboEnum;
import com.example.demo.repository.OrderComboRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtCore;
import com.example.demo.service.inteface.service_interfaces.DiscountService;
import com.example.demo.service.inteface.service_interfaces.OrderComboService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;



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
        ComboOrderResponse order = new ComboOrderResponse();

        // CreateOrder
        ComboOrder type = provider.createCombo(request.getComboType());

        // Discount
        if(discountService.isDiscountTime(LocalDate.now().getDayOfWeek())){
            BigDecimal priceWithDiscount = discountService.makeDiscount(BigDecimal.valueOf(type.getPrice()));
            order.setDiscountPrice(priceWithDiscount.setScale(0, RoundingMode.FLOOR));
            order.setDiscount(discountService.getDiscount());
        }

        // BD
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
                .price(BigDecimal.valueOf(type.getPrice()))
                .build();
        this.orderRepository.save(entity);

        // Packing order
        return ComboOrderResponse.builder()
                .description(type.getComboDescription())
                .price(BigDecimal.valueOf(type.getPrice()))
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
