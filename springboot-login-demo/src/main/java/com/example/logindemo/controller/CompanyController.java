package com.example.logindemo.controller;

import com.example.logindemo.model.Company;
import com.example.logindemo.model.User;
import com.example.logindemo.repository.CompanyRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import java.util.List;


@Controller
public class CompanyController {

    @Autowired
    private CompanyRepository companyRepository;

    /** 打开公司登记页面 */
    @GetMapping("/company")
    public String showCompanyForm(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "login"; // 未登录跳回登录页面
        }
        return "company";
    }


    /** 提交表单保存公司信息 */
    @PostMapping("/company")
    public String registerCompany(
            @RequestParam String name,
            @RequestParam String legalPerson,
            @RequestParam String account,
            @RequestParam String type,
            HttpSession session,
            Model model) {

        User currentUser = (User) session.getAttribute("user");
        if (currentUser == null) {
            model.addAttribute("message", "Please login first!");
            return "login";
        }

        if (companyRepository.findByName(name) != null) {
            model.addAttribute("message", "Company name already exists!");
            return "company";
        }

        Company company = new Company();
        company.setName(name);
        company.setLegalPerson(legalPerson);
        company.setAccount(account);
        company.setType(type);
        company.setUser(currentUser); // 关联当前用户

        companyRepository.save(company);
        model.addAttribute("message", "Success!");
        return "company-success";
    }


    /** 成功页面 */
    @GetMapping("/company-success")
    public String companySuccess() {
        return "company-success";
    }

    /** 公司列表页面 + 搜索功能 */
    @GetMapping("/company/list")
    public String listCompanies(
            @RequestParam(value = "keyword", required = false) String keyword,
            Model model) {

        List<Company> companies;

        if (keyword != null && !keyword.isEmpty()) {
            // 仅按公司名称搜索
            companies = companyRepository.findByNameContainingIgnoreCase(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            companies = companyRepository.findAll();
        }

        model.addAttribute("companies", companies);
        return "company-list";
    }

    @GetMapping("/company/my")
    public String listMyCompanies(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("user");
        if (currentUser == null) {
            model.addAttribute("message", "Please login first!");
            return "login";
        }

        List<Company> myCompanies = companyRepository.findByUser(currentUser);
        model.addAttribute("companies", myCompanies);
        return "company-my"; // 新的模板显示用户自己的公司
    }

    @PostMapping("/company/add-type")
    public String addProductType(@RequestParam Long companyId,
                                 @RequestParam String newType) {
        Company company = companyRepository.findById(companyId).orElse(null);
        if (company != null) {
            company.getNewTypes().add(newType); // 保留原类型，新增到列表
            companyRepository.save(company);
        }
        return "redirect:/company/my";
    }



}
