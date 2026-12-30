package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;
@Data
public class VentaRequestDTO {
	private int idVenta;
	private int idCliente;
	private int idEmpleado;
	private String numeroFactura;
	private Date fechaVenta;
	private BigDecimal subTotal;
	private BigDecimal total;
	private boolean estado;

}
