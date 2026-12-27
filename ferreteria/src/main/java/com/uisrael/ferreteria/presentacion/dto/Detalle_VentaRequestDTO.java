package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;

import lombok.Data;
@Data
public class Detalle_VentaRequestDTO {
	private int id_detalle_venta;
	private int id_venta;
	private int id_producto;
	private int cantidad;
	private BigDecimal precio_unitario;
	private BigDecimal subtotal;

}
