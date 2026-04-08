package com.example.order.vo;

import com.example.order.model.Order;

public class ResponseTemplate {
    private Order order;
    private Produk produk;

    public Order getOrder() {
        return this.order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Produk getProduk() {
        return this.produk;
    }

    public void setProduk(Produk produk) {
        this.produk = produk;
    }
}
