package de.training;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//autowiren weil es keine state hat, Objekt das state hat, darf nicht geautowired werden.
@Repository
public interface TierRepository extends JpaRepository<TierEntity, Integer> {
}

