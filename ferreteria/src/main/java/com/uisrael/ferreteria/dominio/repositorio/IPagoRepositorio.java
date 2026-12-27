package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Pago;

public interface IPagoRepositorio {
	Pago guardar (Pago pago);
	Optional<Pago>buscarPorId (int id_pago);
	List<Pago>listarPago();
	void elminar (int id_pago);

}
