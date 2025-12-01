package com.example.logindemo.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String legalPerson;
    private String account;
    private String type; // 原始类型

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; // 关联用户

    // 新增字段：用户后续添加的 Product Type 列表
    @ElementCollection
    private List<String> newTypes = new ArrayList<>();

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLegalPerson() { return legalPerson; }
    public void setLegalPerson(String legalPerson) { this.legalPerson = legalPerson; }

    public String getAccount() { return account; }
    public void setAccount(String account) { this.account = account; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public List<String> getNewTypes() { return newTypes; } // 新增 getter
    public void setNewTypes(List<String> newTypes) { this.newTypes = newTypes; } // 新增 setter
}
