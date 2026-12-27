package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;
@Data
public class PagoRequestDTO {
	private int id_pago;
	private int id_venta;
	private String metodo_pago;
	private BigDecimal monto;
	private Date fecha_pago;

}
