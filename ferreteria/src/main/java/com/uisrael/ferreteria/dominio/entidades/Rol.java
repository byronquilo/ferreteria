package com.uisrael.ferreteria.dominio.entidades;



public class Rol {
	private int idRol;
	private String nombre;
	private String descripcion;
	public Rol() {
	}
	public int getIdRol() {
		return idRol;
	}
	public void setId_rol(int idRol) {
		this.idRol = idRol;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	@Override
	public String toString() {
		return "Rol [id_rol=" + idRol + ", nombre=" + nombre + ", descripcion=" + descripcion + "]";
	}
	
	

}
