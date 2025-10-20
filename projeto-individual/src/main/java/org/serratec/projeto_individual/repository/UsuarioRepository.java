package org.serratec.projeto_individual.repository;

import org.serratec.projeto_individual.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

} 
