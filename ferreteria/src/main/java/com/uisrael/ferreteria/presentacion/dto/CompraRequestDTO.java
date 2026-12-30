package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;
@Data
public class CompraRequestDTO {
	private int idCompra;
	private int idProveedor;
	private int idEmpleado;
	private String numeroCompra;
	private Date fechaVenta;
	private BigDecimal total;
	private boolean estado;

}
