package com.example.demo.services;

import com.example.demo.dao.CartRepository;
import com.example.demo.dao.CustomerRepository;
import com.example.demo.entities.Cart;
import com.example.demo.entities.CartItem;
import com.example.demo.entities.Customer;
import com.example.demo.entities.StatusType;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private final CartRepository cartRepository;
    private final CustomerRepository customerRepository;

    @Autowired
    public CheckoutServiceImpl(CartRepository cartRepository, CustomerRepository customerRepository) {
        this.cartRepository = cartRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        Cart cart = purchase.getCart();
        Set<CartItem> cartItems = purchase.getCartItems();

        if (cart == null || cartItems == null || cartItems.isEmpty()) {
            return new PurchaseResponse("Cart cannot be empty");
        }
        else {
            cart.setId(null);
            String orderTrackingNumber = generateOrderTrackingNumber();
            cart.setOrderTrackingNumber(orderTrackingNumber);

            cartItems.forEach(item -> {
                item.setId(null);
                cart.add(item);
            });

            cart.setStatus(StatusType.ordered);

            Customer customer = purchase.getCustomer();
            if (customer != null && customer.getId() != null)
            {
                Customer existingCustomer = customerRepository.findById(customer.getId()).orElse(customer);
                cart.setCustomer(existingCustomer);
            }

            cartRepository.save(cart);

            return new PurchaseResponse(orderTrackingNumber);
        }
    }

    private String generateOrderTrackingNumber()
    {
        return UUID.randomUUID().toString();
    }
}
