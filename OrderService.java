package com.example.order.service;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.order.model.Order;
import com.example.order.repository.OrderRepository;
import com.example.order.vo.Produk;
import com.example.order.vo.ResponseTemplate;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private DiscoveryClient discoveryClient;

    @Autowired
    private RestTemplate restTemplate;
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }
    
    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }
    
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    public List<ResponseTemplate> getOrderWithProdukById(Long id) {
        List<ResponseTemplate> responseList = new ArrayList<>();
        Order order = getOrderById(id);
        if (Objects.isNull(order)) {
            return responseList;
        }

        List<ServiceInstance> instances = discoveryClient.getInstances("PRODUK");
        if (instances == null || instances.isEmpty()) {
            return responseList;
        }

        ServiceInstance serviceInstance = instances.get(0);
        Produk produk = restTemplate.getForObject(serviceInstance.getUri() + "/api/produk/" + order.getProdukId(), Produk.class);

        ResponseTemplate vo = new ResponseTemplate();
        vo.setOrder(order);
        vo.setProduk(produk);
        responseList.add(vo);

        return responseList;
    }

    public List<ResponseTemplate> getAllOrdersWithProduk() {
        List<ResponseTemplate> responseList = new ArrayList<>();
        List<Order> orders = getAllOrders();
        if (orders == null || orders.isEmpty()) {
            return responseList;
        }

        List<ServiceInstance> instances = discoveryClient.getInstances("PRODUK");
        if (instances == null || instances.isEmpty()) {
            return responseList;
        }

        ServiceInstance serviceInstance = instances.get(0);
        for (Order order : orders) {
            if (order == null || order.getProdukId() == null) {
                continue;
            }
            Produk produk;
            try {
                produk = restTemplate.getForObject(serviceInstance.getUri() + "/api/produk/" + order.getProdukId(), Produk.class);
            } catch (Exception ex) {
                produk = null;
            }

            ResponseTemplate vo = new ResponseTemplate();
            vo.setOrder(order);
            vo.setProduk(produk);
            responseList.add(vo);
        }

        return responseList;
    }
}
