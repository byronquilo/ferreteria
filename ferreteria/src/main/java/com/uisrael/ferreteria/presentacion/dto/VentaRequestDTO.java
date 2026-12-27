package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;
@Data
public class VentaRequestDTO {
	private int id_venta;
	private int id_cliente;
	private int id_empleado;
	private String numero_factura;
	private Date fecha_venta;
	private BigDecimal sub_total;
	private BigDecimal total;
	private boolean estado;

}
