package com.example.amazon.Repository;

import com.example.amazon.Entity.Cart;
import com.example.amazon.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Long> {

    List<Cart> findByUser(User user);

    void deleteByUser(User user);
}