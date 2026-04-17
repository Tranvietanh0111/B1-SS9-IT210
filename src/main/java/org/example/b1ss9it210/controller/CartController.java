package org.example.b1ss9it210.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session) {
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if (cart == null) {
            cart = new ArrayList<>();
        }
        cart.add(productId);
        session.setAttribute("myCart", cart);
        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {
        List<String> cart = (List<String>) session.getAttribute("myCart");

        String msg = (cart == null || cart.isEmpty())
                ? "Giỏ hàng của bạn đang trống!"
                : "Bạn có " + cart.size() + " sản phẩm trong giỏ hàng.";

        model.addAttribute("message", msg);
        return "checkout-page";
    }
}