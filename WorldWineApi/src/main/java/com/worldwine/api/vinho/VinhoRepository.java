package com.worldwine.api.vinho;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositório JPA da entidade Vinho.
 */
public interface VinhoRepository extends JpaRepository<Vinho, Long> {
}
