package com.supnum.supnum_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Server {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private boolean status; // true = démarré, false = arrêté
}
