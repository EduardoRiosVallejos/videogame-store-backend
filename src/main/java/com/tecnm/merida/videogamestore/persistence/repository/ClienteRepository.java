
package com.tecnm.merida.videogamestore.persistence.repository;

import com.tecnm.merida.videogamestore.persistence.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
