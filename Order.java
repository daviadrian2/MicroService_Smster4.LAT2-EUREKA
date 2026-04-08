package com.example.order.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String pelangganId;
    
    private String produkId;
    
    private int jumlah;
    private double total;
    private LocalDateTime tanggalOrder;
    private String status;
    
    // Constructors
    public Order() {}
    
    public Order(String pelangganId, String produkId, int jumlah, double total) {
        this.pelangganId = pelangganId;
        this.produkId = produkId;
        this.jumlah = jumlah;
        this.total = total;
        this.tanggalOrder = LocalDateTime.now();
        this.status = "PENDING";
    }
    
    public Order(String pelangganId, String produkId, int jumlah, double total, String status) {
        this.pelangganId = pelangganId;
        this.produkId = produkId;
        this.jumlah = jumlah;
        this.total = total;
        this.tanggalOrder = LocalDateTime.now();
        this.status = status;
    }
    
    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getPelangganId() { return pelangganId; }
    public void setPelangganId(String pelangganId) { this.pelangganId = pelangganId; }
    
    public String getProdukId() { return produkId; }
    public void setProdukId(String produkId) { this.produkId = produkId; }
    
    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    
    public LocalDateTime getTanggalOrder() { return tanggalOrder; }
    public void setTanggalOrder(LocalDateTime tanggalOrder) { this.tanggalOrder = tanggalOrder; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
