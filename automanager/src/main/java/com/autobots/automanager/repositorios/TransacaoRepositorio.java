package com.autobots.automanager.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.autobots.automanager.entitades.Usuario;
import com.autobots.automanager.entitades.Venda;

public interface TransacaoRepositorio extends JpaRepository<Venda, Long> {
    List<Venda> findByCliente(Usuario cliente);
}
