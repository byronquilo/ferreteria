package com.uisrael.ferreteria.dominio.entidades;

import java.math.BigDecimal;
import java.util.Date;


public class Compra {
	private int id_compra;
	private int id_proveedor;
	private int id_empleado;
	private String numero_compra;
	private Date fecha_venta;
	private BigDecimal total;
	private boolean estado;
	
	
	public Compra() {
	}
	public int getId_compra() {
		return id_compra;
	}
	public void setId_compra(int id_compra) {
		this.id_compra = id_compra;
	}
	public int getId_proveedor() {
		return id_proveedor;
	}
	public void setId_proveedor(int id_proveedor) {
		this.id_proveedor = id_proveedor;
	}
	public int getId_empleado() {
		return id_empleado;
	}
	public void setId_empleado(int id_empleado) {
		this.id_empleado = id_empleado;
	}
	public String getNumero_compra() {
		return numero_compra;
	}
	public void setNumero_compra(String numero_compra) {
		this.numero_compra = numero_compra;
	}
	public Date getFecha_venta() {
		return fecha_venta;
	}
	public void setFecha_venta(Date fecha_venta) {
		this.fecha_venta = fecha_venta;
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
		return "Compra [id_compra=" + id_compra + ", id_proveedor=" + id_proveedor + ", id_empleado=" + id_empleado
				+ ", numero_compra=" + numero_compra + ", fecha_venta=" + fecha_venta + ", total=" + total + ", estado="
				+ estado + "]";
	}
	
	

}
