package com.example.logindemo.model;

import jakarta.persistence.*;

@Entity
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String company;   // 谁提交的意见
    private String product;   //
    private String content;    // 意见内容

    private String status = "Non Viewed"; // 新增字段，默认未查看

    public Feedback() {}

    public Feedback(String company, String product, String content) {
        this.company = company;
        this.product = product;
        this.content = content;
    }

    // Getter & Setter
    public Long getId() {
        return id;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    // ⭐ 新增 status 的 getter 和 setter
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
