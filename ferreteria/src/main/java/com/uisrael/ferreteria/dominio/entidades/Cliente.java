package com.uisrael.ferreteria.dominio.entidades;

import java.util.Date;



public class Cliente {
	private int id_cliente;
	private String identificacion;
	private String nombre;
	private String telefono;
	private String correo;
	private String direccion;	
	private Date fecha_registro;
	
	
	public Cliente() {
	}
	public int getId_cliente() {
		return id_cliente;
	}
	public void setId_cliente(int id_cliente) {
		this.id_cliente = id_cliente;
	}
	public String getIdentificacion() {
		return identificacion;
	}
	public void setIdentificacion(String identificacion) {
		this.identificacion = identificacion;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public Date getFecha_registro() {
		return fecha_registro;
	}
	public void setFecha_registro(Date fecha_registro) {
		this.fecha_registro = fecha_registro;
	}
	@Override
	public String toString() {
		return "Cliente [id_cliente=" + id_cliente + ", identificacion=" + identificacion + ", nombre=" + nombre
				+ ", telefono=" + telefono + ", correo=" + correo + ", direccion=" + direccion + ", fecha_registro="
				+ fecha_registro + "]";
	}
	
	
	
}
