package com.talibansari0104.producer.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Order {
    private String id;
    private String name;
    private String email;
    private int price;
}
