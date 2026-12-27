package com.uisrael.ferreteria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.ferreteria.dominio.entidades.Cliente;

public interface IClienteRepositorio {
	Cliente guardar(Cliente cliente);
	Optional<Cliente> buscarPorId(int id_cliente);
	List<Cliente>listarCliente();
	void elminar (int id_cliente);

}
