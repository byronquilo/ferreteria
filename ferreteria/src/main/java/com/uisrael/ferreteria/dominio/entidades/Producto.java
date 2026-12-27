package com.uisrael.ferreteria.dominio.entidades;

import java.math.BigDecimal;



public class Producto {
	private int id_producto;
	private int id_categoria;
	private int id_proveedor;
	private String codigo;
	private String nombre;
	private String marca;
	private String unidad_medida;
	private BigDecimal precio_compra;
	private BigDecimal precioventa;
	private boolean estado;
	
	public Producto() {
	}
	public int getId_producto() {
		return id_producto;
	}
	public void setId_producto(int id_producto) {
		this.id_producto = id_producto;
	}
	public int getId_categoria() {
		return id_categoria;
	}
	public void setId_categoria(int id_categoria) {
		this.id_categoria = id_categoria;
	}
	public int getId_proveedor() {
		return id_proveedor;
	}
	public void setId_proveedor(int id_proveedor) {
		this.id_proveedor = id_proveedor;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getUnidad_medida() {
		return unidad_medida;
	}
	public void setUnidad_medida(String unidad_medida) {
		this.unidad_medida = unidad_medida;
	}
	public BigDecimal getPrecio_compra() {
		return precio_compra;
	}
	public void setPrecio_compra(BigDecimal precio_compra) {
		this.precio_compra = precio_compra;
	}
	public BigDecimal getPrecioventa() {
		return precioventa;
	}
	public void setPrecioventa(BigDecimal precioventa) {
		this.precioventa = precioventa;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	@Override
	public String toString() {
		return "Producto [id_producto=" + id_producto + ", id_categoria=" + id_categoria + ", id_proveedor="
				+ id_proveedor + ", codigo=" + codigo + ", nombre=" + nombre + ", marca=" + marca + ", unidad_medida="
				+ unidad_medida + ", precio_compra=" + precio_compra + ", precioventa=" + precioventa + ", estado="
				+ estado + "]";
	}
	

}
