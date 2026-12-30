package com.uisrael.ferreteria.presentacion.dto;

import java.util.Date;

public class InventarioResponseDTO {
	private int idInventario;
	private int idProducto;
	private int stockActual;
	private int stockMinimo;
	private String ubicacionBodega;
	private Date fechaActualizacion;
	public int getIdInventario() {
		return idInventario;
	}
	public void setIdInventario(int idInventario) {
		this.idInventario = idInventario;
	}
	public int getIdProducto() {
		return idProducto;
	}
	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}
	public int getStockActual() {
		return stockActual;
	}
	public void setStockActual(int stockActual) {
		this.stockActual = stockActual;
	}
	public int getStockMinimo() {
		return stockMinimo;
	}
	public void setStockMinimo(int stockMinimo) {
		this.stockMinimo = stockMinimo;
	}
	public String getUbicacionBodega() {
		return ubicacionBodega;
	}
	public void setUbicacionBodega(String ubicacionBodega) {
		this.ubicacionBodega = ubicacionBodega;
	}
	public Date getFechaActualizacion() {
		return fechaActualizacion;
	}
	public void setFechaActualizacion(Date fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}
	

}
