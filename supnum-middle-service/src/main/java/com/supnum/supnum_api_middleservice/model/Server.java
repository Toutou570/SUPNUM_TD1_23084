package com.supnum.supnum_api_middleservice.model;

import lombok.Data;

@Data
public class Server {
    private Long id;
    private String name;
    private String ipAddress;
    private Boolean status;
}
