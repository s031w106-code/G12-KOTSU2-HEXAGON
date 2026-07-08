package com.example.memberapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MemberappApplication {

	public static void main(String[] args) {
		SpringApplication.run(MemberappApplication.class, args);

	 // 起動後にブラウザを自動で開く
    try {
        String url = "http://localhost:8080/login.html";
        java.awt.Desktop.getDesktop().browse(new java.net.URI(url));
        } catch (Exception e) {
            e.printStackTrace();
		}
	}
}

