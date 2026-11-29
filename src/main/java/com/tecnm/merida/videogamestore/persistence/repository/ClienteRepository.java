
package com.tecnm.merida.videogamestore.persistence.repository;

import com.tecnm.merida.videogamestore.persistence.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByCorreo(String correo);

    boolean existsByCorreoAndIdClienteNot(String correo, Long idCliente);

    Optional<Cliente> findByCorreo(String correo);
}
