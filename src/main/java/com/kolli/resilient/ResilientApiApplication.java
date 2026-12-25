package com.kolli.resilient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
@SpringBootApplication @EnableFeignClients
public class ResilientApiApplication{ public static void main(String[] a){SpringApplication.run(ResilientApiApplication.class,a);} }
