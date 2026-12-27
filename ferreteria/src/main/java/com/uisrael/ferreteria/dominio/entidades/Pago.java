package com.uisrael.ferreteria.dominio.entidades;

import java.math.BigDecimal;
import java.util.Date;



public class Pago {
	private int id_pago;
	private int id_venta;
	private String metodo_pago;
	private BigDecimal monto;
	private Date fecha_pago;
	
	public Pago() {
	}
	public int getId_pago() {
		return id_pago;
	}
	public void setId_pago(int id_pago) {
		this.id_pago = id_pago;
	}
	public int getId_venta() {
		return id_venta;
	}
	public void setId_venta(int id_venta) {
		this.id_venta = id_venta;
	}
	public String getMetodo_pago() {
		return metodo_pago;
	}
	public void setMetodo_pago(String metodo_pago) {
		this.metodo_pago = metodo_pago;
	}
	public BigDecimal getMonto() {
		return monto;
	}
	public void setMonto(BigDecimal monto) {
		this.monto = monto;
	}
	public Date getFecha_pago() {
		return fecha_pago;
	}
	public void setFecha_pago(Date fecha_pago) {
		this.fecha_pago = fecha_pago;
	}
	@Override
	public String toString() {
		return "Pago [id_pago=" + id_pago + ", id_venta=" + id_venta + ", metodo_pago=" + metodo_pago + ", monto="
				+ monto + ", fecha_pago=" + fecha_pago + "]";
	}
	
	
}
