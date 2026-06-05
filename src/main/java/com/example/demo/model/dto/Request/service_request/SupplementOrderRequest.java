package com.example.demo.model.dto.Request.service_request;

import com.example.demo.model.enums.supplement_enums.ImplementorEnum;
import com.example.demo.model.enums.supplement_enums.ServiceEnum;
import lombok.Data;

@Data
public class SupplementOrderRequest {
    ServiceEnum type;
    ImplementorEnum implementor;
}
