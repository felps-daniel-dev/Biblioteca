package br.com.labirintoliterario.repository;

import br.com.labirintoliterario.entity.RolesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolesRepository extends JpaRepository<RolesEntity, Long> {
}
