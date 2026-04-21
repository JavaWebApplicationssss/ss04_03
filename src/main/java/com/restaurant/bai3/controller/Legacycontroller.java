package com.restaurant.bai3.controller;

import com.restaurant.bai3.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai3/menu")
public class Legacycontroller {
    private final OrderService orderService;
    @Autowired
    public Legacycontroller(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    @ResponseBody
    public String getAllOrrders(){
        return orderService.getAllOrders();
    }
//    Cách A: Dùng URL /bai3/orders/5 kết hợp với @PathVariable.
//    Cách B: Dùng URL /bai3/orders?id=5 kết hợp với @RequestParam.
//    Trong Cách A, số 5 nằm trong URI Path
//Trong Cách B, số 5 nằm trong Query String
//
// Để truy xuất một tài nguyên cụ thể theo ID,
//→ Cách A sử dụng @PathVariable là phù hợp hơn vì tuân theo chuẩn RESTful và URL rõ ràng hơn.
    @GetMapping("/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable Long id){
        return orderService.getOrderById(id);
    }

    @PostMapping
    @ResponseBody
    public String createOrder() {
        return "Them don hang moi thanh cong";
    }

    @GetMapping("/filter")
    @ResponseBody
    public String getMenu(
            @RequestParam(defaultValue = "chay") String category) {

        return "Thuc don: " + category;
    }
}
