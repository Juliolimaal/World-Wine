package com.worldwine.api.vinho;

import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonView;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Entidade JPA: cada instância corresponde a uma linha da tabela "wines".
 */
@Entity
@Table(name = "wines")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Vinho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView(Views.Resumo.class)
    private Long id;

    @Column(length = 100, nullable = false)
    @JsonView(Views.Resumo.class)
    private String name;

    @Column(length = 150)
    @JsonView(Views.Resumo.class)
    private String subtitle;

    @Column(length = 600)
    @JsonView(Views.Resumo.class)
    private String description;

    @Column(precision = 10, scale = 2, nullable = false)
    @JsonView(Views.Resumo.class)
    private BigDecimal price;

    @Column(length = 20, nullable = false)
    @JsonView(Views.Resumo.class)
    private String category; // "red", "white" ou "rose"

    @Column(length = 300)
    @JsonView(Views.Resumo.class)
    private String image;

    @Column(length = 80)
    @JsonView(Views.Resumo.class)
    private String region;
}
