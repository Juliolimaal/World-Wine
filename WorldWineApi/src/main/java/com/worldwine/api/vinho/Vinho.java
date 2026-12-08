
package com.worldwine.api.vinho;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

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
@Table(name = "products")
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

    @Column(nullable = false, unique = true)
    @JsonView(Views.Resumo.class)
    private String name;

    @Column(nullable = false)
    @JsonView(Views.Resumo.class)
    private String subtitle = "";

    @Column(nullable = false, columnDefinition = "TEXT")
    @JsonView(Views.Resumo.class)
    private String description = "";

    @Column(precision = 10, scale = 2, nullable = false)
    @JsonView(Views.Resumo.class)
    private BigDecimal price;

    @Column(length = 50, nullable = false)
    @JsonView(Views.Resumo.class)
    private String category;

    @Column(nullable = false, columnDefinition = "TEXT")
    @JsonView(Views.Resumo.class)
    private String image = "";

    @Column(nullable = false)
    @JsonView(Views.Resumo.class)
    private String region = "";

    @Column(name = "created_at", nullable = false,
            insertable = false, updatable = false)
    @JsonView(Views.Resumo.class)
    private OffsetDateTime createdAt;
}
