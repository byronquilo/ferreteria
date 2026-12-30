package com.uisrael.ferreteria.dominio.entidades;

import java.math.BigDecimal;
import java.util.Date;




public class Pago {
	private int idPago;
	private int idVenta;
	private String metodoPago;
	private BigDecimal monto;
	private Date fechaPago;
	public Pago() {
	}
	public int getIdPago() {
		return idPago;
	}
	public void setIdPago(int idPago) {
		this.idPago = idPago;
	}
	public int getIdVenta() {
		return idVenta;
	}
	public void setIdVenta(int idVenta) {
		this.idVenta = idVenta;
	}
	public String getMetodoPago() {
		return metodoPago;
	}
	public void setMetodoPago(String metodoPago) {
		this.metodoPago = metodoPago;
	}
	public BigDecimal getMonto() {
		return monto;
	}
	public void setMonto(BigDecimal monto) {
		this.monto = monto;
	}
	public Date getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}
	@Override
	public String toString() {
		return "Pago [idPago=" + idPago + ", idVenta=" + idVenta + ", metodoPago=" + metodoPago + ", monto=" + monto
				+ ", fechaPago=" + fechaPago + "]";
	}
	
	
}
