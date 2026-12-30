package com.uisrael.ferreteria.dominio.entidades;

import java.math.BigDecimal;
import java.util.Date;



public class Venta {
	private int idVenta;
	private int idCliente;
	private int idEmpleado;
	private String numeroFactura;
	private Date fechaVenta;
	private BigDecimal subTotal;
	private BigDecimal total;
	private boolean estado;
	public Venta() {
	}

	public int getIdVenta() {
		return idVenta;
	}
	public void setIdVenta(int idVenta) {
		this.idVenta = idVenta;
	}
	public int getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}
	public int getIdEmpleado() {
		return idEmpleado;
	}
	public void setIdEmpleado(int idEmpleado) {
		this.idEmpleado = idEmpleado;
	}
	public String getNumeroFactura() {
		return numeroFactura;
	}
	public void setNumeroFactura(String numeroFactura) {
		this.numeroFactura = numeroFactura;
	}
	public Date getFechaVenta() {
		return fechaVenta;
	}
	public void setFechaVenta(Date fechaVenta) {
		this.fechaVenta = fechaVenta;
	}
	public BigDecimal getSubTotal() {
		return subTotal;
	}
	public void setSubTotal(BigDecimal subTotal) {
		this.subTotal = subTotal;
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
		return "Venta [idVenta=" + idVenta + ", idCliente=" + idCliente + ", idEmpleado=" + idEmpleado
				+ ", numeroFactura=" + numeroFactura + ", fechaVenta=" + fechaVenta + ", subTotal=" + subTotal
				+ ", total=" + total + ", estado=" + estado + "]";
	}
	
	

}
