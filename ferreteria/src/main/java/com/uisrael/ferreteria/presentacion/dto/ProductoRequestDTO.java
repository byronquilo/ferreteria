package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;

import lombok.Data;
@Data
public class ProductoRequestDTO {
	private int idProducto;
	private int idCategoria;
	private int idProveedor;
	private String codigo;
	private String nombre;
	private String marca;
	private String unidadMedida;
	private BigDecimal precioCompra;
	private BigDecimal precioVenta;
	private boolean estado;

}
