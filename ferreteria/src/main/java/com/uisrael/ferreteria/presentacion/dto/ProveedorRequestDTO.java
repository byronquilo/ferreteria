package com.uisrael.ferreteria.presentacion.dto;

import lombok.Data;

@Data
public class ProveedorRequestDTO {
	private int id_proveedor;
	private String ruc;
	private String nombre_empresa;
	private String contacto;
	private String telefono;
	private String correo;
	private String direccion;
	private boolean estado;

}
