package com.example.logindemo.controller;

import com.example.logindemo.model.Feedback;
import com.example.logindemo.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ConsumerController {

    @Autowired
    private FeedbackRepository feedbackRepository;

    // 消费者功能页面
    @GetMapping("/consumer")
    public String consumerPage() {
        return "consumer";
    }

    // 打开反馈页面
    @GetMapping("/feedback")
    public String feedbackPage() {
        return "feedback";
    }

    // 接收提交的意见并存入数据库
    @PostMapping("/feedback")
    public String submitFeedback(
            @RequestParam String company,
            @RequestParam String product,
            @RequestParam String content,
            Model model) {

        Feedback feedback = new Feedback(company, product, content);
        feedbackRepository.save(feedback);

        model.addAttribute("message", "Thank you for your feedback!");
        return "feedback-success";   // 这个页面你已经有
    }

    // ⭐新增：查看反馈列表，可以按状态筛选
    @GetMapping("/feedback/list")
    public String listFeedback(@RequestParam(value = "status", required = false) String status,
                               Model model) {

        List<Feedback> feedbacks;

        if (status != null && !status.isEmpty()) {
            feedbacks = feedbackRepository.findByStatus(status);
            model.addAttribute("status", status);
        } else {
            feedbacks = feedbackRepository.findAll();
        }

        model.addAttribute("feedbacks", feedbacks);
        return "feedback-list";  // 你将创建这个页面
    }
}
