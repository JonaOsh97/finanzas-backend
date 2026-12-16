package com.portafolio.finanzas_backend.repository;

import com.portafolio.finanzas_backend.model.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {
    // ¡Listo! Al heredar de JpaRepository ya tienes métodos como save(), findAll(), deleteById(), etc.
}
