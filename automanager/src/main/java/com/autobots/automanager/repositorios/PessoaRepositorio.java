package com.autobots.automanager.repositorios;

import com.autobots.automanager.entitades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaRepositorio extends JpaRepository<Usuario, Long> {
}
