package com.example.logindemo.repository;

import com.example.logindemo.model.Company;
import com.example.logindemo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CompanyRepository extends JpaRepository<Company, Long> {

    // 模糊搜索（原有方法）
    List<Company> findByNameContainingIgnoreCase(String name);

    // 新增：根据公司名查找单个公司（用于防止重复登记）
    Company findByName(String name);

    // 新增：根据用户查找公司（用于显示当前用户注册的公司）
    List<Company> findByUser(User user);
}

