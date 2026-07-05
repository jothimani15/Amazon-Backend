package com.example.amazon.Controller;

import com.example.amazon.Entity.Wishlist;
import com.example.amazon.Service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wishlist")
@CrossOrigin(origins = "http://localhost:3000")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    @PostMapping("/add")
    public Wishlist addToWishlist(
            @RequestParam Long userId,
            @RequestParam Long productId) {

        return wishlistService.addToWishlist(userId, productId);
    }

    @GetMapping("/{userId}")
    public List<Wishlist> getWishlist(@PathVariable Long userId) {
        return wishlistService.getWishlist(userId);
    }

    @DeleteMapping("/{wishlistId}")
    public String removeFromWishlist(@PathVariable Long wishlistId) {

        wishlistService.removeFromWishlist(wishlistId);

        return "Removed Successfully";
    }
}