package com.rv.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "city_tbl")
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cityId;
    private String cityName;

    @ManyToOne
    @JoinColumn(name = "state_id")
    private State state;
}
