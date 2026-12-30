package com.uisrael.ferreteria.presentacion.dto;

import java.util.Date;

import lombok.Data;
@Data
public class InventarioRequestDTO {
	private int idInventario;
	private int idProducto;
	private int stockActual;
	private int stockMinimo;
	private String ubicacionBodega;
	private Date fechaActualizacion;

}
