package com.uisrael.ferreteria.presentacion.dto;

import java.util.Date;

import lombok.Data;
@Data
public class InventarioRequestDTO {
	private int id_inevtario;
	private int id_producto;
	private int stock_actual;
	private int stock_minimo;
	private String ubicacion_bodega;
	private Date fecha_actualizacion;

}
