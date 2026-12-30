package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;

import lombok.Data;
@Data
public class Detalle_CompraRequestDTO {
	private int idDetalleCompra;
	private int idCompra;
	private int idProducto;
	private int cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;

}
