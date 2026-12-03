package br.com.labirintoliterario.repository;

import br.com.labirintoliterario.entity.RolesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolesRepository extends JpaRepository<RolesEntity, Long> {

    Optional<RolesEntity> findByNome(String role);
}
