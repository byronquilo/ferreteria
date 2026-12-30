package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;
@Data
public class PagoRequestDTO {
	private int idPago;
	private int idVenta;
	private String metodoPago;
	private BigDecimal monto;
	private Date fechaPago;

}
