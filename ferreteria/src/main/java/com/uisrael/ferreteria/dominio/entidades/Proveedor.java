package com.uisrael.ferreteria.dominio.entidades;



public class Proveedor {
	private int idProveedor;
	private String ruc;
	private String nombreEmpresa;
	private String contacto;
	private String telefono;
	private String correo;
	private String direccion;
	private boolean estado;
	
	public Proveedor() {
	}
	public int getIdProveedor() {
		return idProveedor;
	}
	public void setIdProveedor(int idProveedor) {
		this.idProveedor = idProveedor;
	}
	public String getRuc() {
		return ruc;
	}
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}
	public String getNombreEmpresa() {
		return nombreEmpresa;
	}
	public void setNombreEmpresa(String nombreEmpresa) {
		this.nombreEmpresa = nombreEmpresa;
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
		return "Proveedor [idProveedor=" + idProveedor + ", ruc=" + ruc + ", nombreEmpresa=" + nombreEmpresa
				+ ", contacto=" + contacto + ", telefono=" + telefono + ", correo=" + correo + ", direccion="
				+ direccion + ", estado=" + estado + "]";
	}
	
	
	

}
