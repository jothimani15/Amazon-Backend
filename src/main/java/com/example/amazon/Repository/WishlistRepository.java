package com.example.amazon.Repository;

import com.example.amazon.Entity.User;
import com.example.amazon.Entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    List<Wishlist> findByUser(User user);

}