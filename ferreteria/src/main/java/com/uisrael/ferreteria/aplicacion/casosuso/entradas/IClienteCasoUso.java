package com.uisrael.ferreteria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.ferreteria.dominio.entidades.Cliente;

public interface IClienteCasoUso {
	Cliente guardar(Cliente cliente);
	Cliente buscarPorId(int idCliente);
	List<Cliente>listarCliente();
	void elminar (int idCliente);

}
