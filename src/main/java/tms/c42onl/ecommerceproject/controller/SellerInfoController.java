package tms.c42onl.ecommerceproject.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import tms.c42onl.ecommerceproject.service.SellerInfoService;

@Controller
@RequiredArgsConstructor
public class SellerInfoController {

    private final SellerInfoService sellerInfoService;
}