package com.uisrael.ferreteria.presentacion.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;
@Data
public class CompraRequestDTO {
	private int id_compra;
	private int id_proveedor;
	private int id_empleado;
	private String numero_compra;
	private Date fecha_venta;
	private BigDecimal total;
	private boolean estado;

}
