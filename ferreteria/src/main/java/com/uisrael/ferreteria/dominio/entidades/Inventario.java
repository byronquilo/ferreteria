package com.uisrael.ferreteria.dominio.entidades;

import java.util.Date;


public class Inventario {
	private int id_inevtario;
	private int id_producto;
	private int stock_actual;
	private int stock_minimo;
	private String ubicacion_bodega;
	private Date fecha_actualizacion;
	
	
	public Inventario() {
	}
	public int getId_inevtario() {
		return id_inevtario;
	}
	public void setId_inevtario(int id_inevtario) {
		this.id_inevtario = id_inevtario;
	}
	public int getId_producto() {
		return id_producto;
	}
	public void setId_producto(int id_producto) {
		this.id_producto = id_producto;
	}
	public int getStock_actual() {
		return stock_actual;
	}
	public void setStock_actual(int stock_actual) {
		this.stock_actual = stock_actual;
	}
	public int getStock_minimo() {
		return stock_minimo;
	}
	public void setStock_minimo(int stock_minimo) {
		this.stock_minimo = stock_minimo;
	}
	public String getUbicacion_bodega() {
		return ubicacion_bodega;
	}
	public void setUbicacion_bodega(String ubicacion_bodega) {
		this.ubicacion_bodega = ubicacion_bodega;
	}
	public Date getFecha_actualizacion() {
		return fecha_actualizacion;
	}
	public void setFecha_actualizacion(Date fecha_actualizacion) {
		this.fecha_actualizacion = fecha_actualizacion;
	}
	@Override
	public String toString() {
		return "Inventario [id_inevtario=" + id_inevtario + ", id_producto=" + id_producto + ", stock_actual="
				+ stock_actual + ", stock_minimo=" + stock_minimo + ", ubicacion_bodega=" + ubicacion_bodega
				+ ", fecha_actualizacion=" + fecha_actualizacion + "]";
	}
	
}
