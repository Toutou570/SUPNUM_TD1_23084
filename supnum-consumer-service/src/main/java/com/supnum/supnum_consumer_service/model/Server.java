package com.supnum.supnum_consumer_service.model;

import lombok.Data;

@Data
public class Server {
    private Long id;
    private String name;
    private String ipAddress;
    private Boolean status;
}
