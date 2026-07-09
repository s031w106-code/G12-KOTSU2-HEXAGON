package com.example.memberapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class MemberappApplication {

	
	public static void main(String[] args) {

    	System.out.println("実行フォルダ：" + System.getProperty("user.dir"));

    	SpringApplication.run(MemberappApplication.class, args);
}

}


