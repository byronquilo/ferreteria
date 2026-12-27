package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;

import lombok.Data;
@Data
public class Detalle_CompraRequestDTO {
	private int id_detalle_compra;
	private int id_compra;
	private int id_producto;
	private int cantidad;
	private BigDecimal precio_unitario;
	private BigDecimal subtotal;

}
