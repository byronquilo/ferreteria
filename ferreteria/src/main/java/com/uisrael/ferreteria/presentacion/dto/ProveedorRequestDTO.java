package com.uisrael.ferreteria.presentacion.dto;

import lombok.Data;

@Data
public class ProveedorRequestDTO {
	private int idProveedor;
	private String ruc;
	private String nombreEmpresa;
	private String contacto;
	private String telefono;
	private String correo;
	private String direccion;
	private boolean estado;

}
