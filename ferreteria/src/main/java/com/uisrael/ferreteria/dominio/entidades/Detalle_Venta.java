package com.uisrael.ferreteria.dominio.entidades;

import java.math.BigDecimal;


public class Detalle_Venta {
	private int id_detalle_venta;
	private int id_venta;
	private int id_producto;
	private int cantidad;
	private BigDecimal precio_unitario;
	private BigDecimal subtotal;
	
	
	public Detalle_Venta() {
	}
	public int getId_detalle_venta() {
		return id_detalle_venta;
	}
	public void setId_detalle_venta(int id_detalle_venta) {
		this.id_detalle_venta = id_detalle_venta;
	}
	public int getId_venta() {
		return id_venta;
	}
	public void setId_venta(int id_venta) {
		this.id_venta = id_venta;
	}
	public int getId_producto() {
		return id_producto;
	}
	public void setId_producto(int id_producto) {
		this.id_producto = id_producto;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public BigDecimal getPrecio_unitario() {
		return precio_unitario;
	}
	public void setPrecio_unitario(BigDecimal precio_unitario) {
		this.precio_unitario = precio_unitario;
	}
	public BigDecimal getSubtotal() {
		return subtotal;
	}
	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}
	@Override
	public String toString() {
		return "Detalle_Venta [id_detalle_venta=" + id_detalle_venta + ", id_venta=" + id_venta + ", id_producto="
				+ id_producto + ", cantidad=" + cantidad + ", precio_unitario=" + precio_unitario + ", subtotal="
				+ subtotal + "]";
	}

}
