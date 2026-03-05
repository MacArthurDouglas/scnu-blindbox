package com.startech.controller;

import com.startech.util.CheckCodeUtil;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;


@RestController
public class CheckCodeController extends HttpServlet {
    @GetMapping("/getCheckCodeImg")
    public void getCheckCodeImg(HttpServletRequest request, HttpServletResponse response) throws IOException {
        ServletOutputStream os = response.getOutputStream();
        HttpSession session = request.getSession();
        String checkCode= CheckCodeUtil.outputVerifyImage(100,50,os,4);
        session.setAttribute("checkCode",checkCode);
    }
}
