package com.uisrael.ferreteria.dominio.entidades;


public class Proveedor {
	private int id_proveedor;
	private String ruc;
	private String nombre_empresa;
	private String contacto;
	private String telefono;
	private String correo;
	private String direccion;
	private boolean estado;
	public Proveedor() {
	}
	public int getId_proveedor() {
		return id_proveedor;
	}
	public void setId_proveedor(int id_proveedor) {
		this.id_proveedor = id_proveedor;
	}
	public String getRuc() {
		return ruc;
	}
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}
	public String getNombre_empresa() {
		return nombre_empresa;
	}
	public void setNombre_empresa(String nombre_empresa) {
		this.nombre_empresa = nombre_empresa;
	}
	public String getContacto() {
		return contacto;
	}
	public void setContacto(String contacto) {
		this.contacto = contacto;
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
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	@Override
	public String toString() {
		return "Proveedor [id_proveedor=" + id_proveedor + ", ruc=" + ruc + ", nombre_empresa=" + nombre_empresa
				+ ", contacto=" + contacto + ", telefono=" + telefono + ", correo=" + correo + ", direccion="
				+ direccion + ", estado=" + estado + "]";
	}
	
	

}
