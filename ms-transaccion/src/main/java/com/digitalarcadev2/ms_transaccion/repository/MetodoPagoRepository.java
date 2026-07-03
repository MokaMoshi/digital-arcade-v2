package com.digitalarcadev2.ms_transaccion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.digitalarcadev2.ms_transaccion.model.MetodoPago;

@Repository
public interface MetodoPagoRepository extends JpaRepository <MetodoPago, Integer>{
}
