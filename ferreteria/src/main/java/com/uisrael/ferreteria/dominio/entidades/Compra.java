package com.uisrael.ferreteria.dominio.entidades;

import java.math.BigDecimal;
import java.util.Date;


public class Compra {
	private int idCompra;
	private int idProveedor;
	private int idEmpleado;
	private String numeroCompra;
	private Date fechaVenta;
	private BigDecimal total;
	private boolean estado;
	
	
	public Compra() {
	}


	public int getIdCompra() {
		return idCompra;
	}


	public void setIdCompra(int idCompra) {
		this.idCompra = idCompra;
	}


	public int getIdProveedor() {
		return idProveedor;
	}


	public void setIdProveedor(int idProveedor) {
		this.idProveedor = idProveedor;
	}


	public int getIdEmpleado() {
		return idEmpleado;
	}


	public void setIdEmpleado(int idEmpleado) {
		this.idEmpleado = idEmpleado;
	}


	public String getNumeroCompra() {
		return numeroCompra;
	}


	public void setNumeroCompra(String numeroCompra) {
		this.numeroCompra = numeroCompra;
	}


	public Date getFechaVenta() {
		return fechaVenta;
	}


	public void setFechaVenta(Date fechaVenta) {
		this.fechaVenta = fechaVenta;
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
		return "Compra [idCompra=" + idCompra + ", idProveedor=" + idProveedor + ", idEmpleado=" + idEmpleado
				+ ", numeroCompra=" + numeroCompra + ", fechaVenta=" + fechaVenta + ", total=" + total + ", estado="
				+ estado + "]";
	}
	
	
	

}
