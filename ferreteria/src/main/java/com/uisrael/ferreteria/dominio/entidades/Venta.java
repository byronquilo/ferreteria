package com.uisrael.ferreteria.dominio.entidades;

import java.math.BigDecimal;
import java.util.Date;


public class Venta {
	private int id_venta;
	private int id_cliente;
	private int id_empleado;
	private String numero_factura;
	private Date fecha_venta;
	private BigDecimal sub_total;
	private BigDecimal total;
	private boolean estado;
	public Venta() {
	}
	public int getId_venta() {
		return id_venta;
	}
	public void setId_venta(int id_venta) {
		this.id_venta = id_venta;
	}
	public int getId_cliente() {
		return id_cliente;
	}
	public void setId_cliente(int id_cliente) {
		this.id_cliente = id_cliente;
	}
	public int getId_empleado() {
		return id_empleado;
	}
	public void setId_empleado(int id_empleado) {
		this.id_empleado = id_empleado;
	}
	public String getNumero_factura() {
		return numero_factura;
	}
	public void setNumero_factura(String numero_factura) {
		this.numero_factura = numero_factura;
	}
	public Date getFecha_venta() {
		return fecha_venta;
	}
	public void setFecha_venta(Date fecha_venta) {
		this.fecha_venta = fecha_venta;
	}
	public BigDecimal getSub_total() {
		return sub_total;
	}
	public void setSub_total(BigDecimal sub_total) {
		this.sub_total = sub_total;
	}
	public BigDecimal getTotal() {
		return total;
	}
	public void setTotal(BigDecimal total) {
		this.total = total;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	@Override
	public String toString() {
		return "Venta [id_venta=" + id_venta + ", id_cliente=" + id_cliente + ", id_empleado=" + id_empleado
				+ ", numero_factura=" + numero_factura + ", fecha_venta=" + fecha_venta + ", sub_total=" + sub_total
				+ ", total=" + total + ", estado=" + estado + "]";
	}
	

}
