package com.kolli.resilient.dto;
public class Product{ private Long id; private String name; private Double price; private String source;
 public Product(){} public Product(Long i,String n,Double p,String s){id=i;name=n;price=p;source=s;}
 public Long getId(){return id;} public void setId(Long i){id=i;}
 public String getName(){return name;} public void setName(String n){name=n;}
 public Double getPrice(){return price;} public void setPrice(Double p){price=p;}
 public String getSource(){return source;} public void setSource(String s){source=s;} }
