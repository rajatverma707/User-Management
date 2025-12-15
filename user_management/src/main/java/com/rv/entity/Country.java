package com.rv.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "country_tbl")
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer countryId;
    private String countryName;

    @OneToMany(mappedBy = "country",cascade = CascadeType.ALL)
    private List<State> states;
}
