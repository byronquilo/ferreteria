package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;

import lombok.Data;
@Data
public class ProductoRequestDTO {
	private int id_producto;
	private int id_categoria;
	private int id_proveedor;
	private String codigo;
	private String nombre;
	private String marca;
	private String unidad_medida;
	private BigDecimal precio_compra;
	private BigDecimal precioventa;
	private boolean estado;

}
