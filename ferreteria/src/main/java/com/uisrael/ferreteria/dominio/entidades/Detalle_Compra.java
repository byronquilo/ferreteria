package com.uisrael.ferreteria.dominio.entidades;

import java.math.BigDecimal;


public class Detalle_Compra {
	private int idDetalleCompra;
	private int idCompra;
	private int idProducto;
	private int cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;
	
	public Detalle_Compra() {
	}

	public int getIdDetalleCompra() {
		return idDetalleCompra;
	}

	public void setIdDetalleCompra(int idDetalleCompra) {
		this.idDetalleCompra = idDetalleCompra;
	}

	public int getIdCompra() {
		return idCompra;
	}

	public void setIdCompra(int idCompra) {
		this.idCompra = idCompra;
	}

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public BigDecimal getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(BigDecimal precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}

	@Override
	public String toString() {
		return "Detalle_Compra [idDetalleCompra=" + idDetalleCompra + ", idCompra=" + idCompra + ", idProducto="
				+ idProducto + ", cantidad=" + cantidad + ", precioUnitario=" + precioUnitario + ", subtotal="
				+ subtotal + "]";
	}
	

}
