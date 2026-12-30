package com.uisrael.ferreteria.dominio.entidades;

import java.math.BigDecimal;
import java.util.Date;


public class Empleado {
	private int idEmpleado;
	private int idRol;
	private String cedula;
	private String nombre;
	private String telefono;
	private String correo;
	private BigDecimal sueldo;
	private Date fechaIngreso;
	private boolean estado;
	
	public Empleado() {
	}

	public int getIdEmpleado() {
		return idEmpleado;
	}

	public void setIdEmpleado(int idEmpleado) {
		this.idEmpleado = idEmpleado;
	}

	public int getIdRol() {
		return idRol;
	}

	public void setIdRol(int idRol) {
		this.idRol = idRol;
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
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

	public BigDecimal getSueldo() {
		return sueldo;
	}

	public void setSueldo(BigDecimal sueldo) {
		this.sueldo = sueldo;
	}

	public Date getFechaIngreso() {
		return fechaIngreso;
	}

	public void setFechaIngreso(Date fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}

	public boolean isEstado() {
		return estado;
	}

	public void setEstado(boolean estado) {
		this.estado = estado;
	}

	@Override
	public String toString() {
		return "Empleado [idEmpleado=" + idEmpleado + ", idRol=" + idRol + ", cedula=" + cedula + ", nombre=" + nombre
				+ ", telefono=" + telefono + ", correo=" + correo + ", sueldo=" + sueldo + ", fechaIngreso="
				+ fechaIngreso + ", estado=" + estado + "]";
	}
	
	

}
