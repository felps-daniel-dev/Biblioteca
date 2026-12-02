package br.com.labirintoliterario.repository;

import br.com.labirintoliterario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
