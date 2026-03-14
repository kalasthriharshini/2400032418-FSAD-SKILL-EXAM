package com.klef.fsad.exam.entity;

import jakarta.persistence.*;

@Entity
@Table(name="shipment")
public class Shipment {

    @Id
    private Long id;   // manually provided shipment id

    private String name;
    private String productname;
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}