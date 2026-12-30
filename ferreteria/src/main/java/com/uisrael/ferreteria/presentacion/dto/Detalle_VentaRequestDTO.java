package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;

import lombok.Data;
@Data
public class Detalle_VentaRequestDTO {
	private int idDetalleVenta;
	private int idVenta;
	private int idProducto;
	private int cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;

}
