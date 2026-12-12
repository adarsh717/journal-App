package com.adarsh.journal.controller;

import com.adarsh.journal.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public String sendEmail(@RequestParam ("to")String to, @RequestParam ("subject")String subject, @RequestParam ("body")String body){
        emailService.sendMail(to,subject,body);

        return "Email Send Successfully !";
    }

}
