package com.uisrael.ferreteria.dominio.entidades;

import java.math.BigDecimal;
import java.util.Date;


public class Empleado {
	private int id_empleado;
	private int id_rol;
	private String cedula;
	private String nombre;
	private String telefono;
	private String correo;
	private BigDecimal sueldo;
	private Date fecha_ingreso;
	private boolean estado;
	
	public Empleado() {
	}
	public int getId_empleado() {
		return id_empleado;
	}
	public void setId_empleado(int id_empleado) {
		this.id_empleado = id_empleado;
	}
	public int getId_rol() {
		return id_rol;
	}
	public void setId_rol(int id_rol) {
		this.id_rol = id_rol;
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
	public Date getFecha_ingreso() {
		return fecha_ingreso;
	}
	public void setFecha_ingreso(Date fecha_ingreso) {
		this.fecha_ingreso = fecha_ingreso;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	@Override
	public String toString() {
		return "Empleado [id_empleado=" + id_empleado + ", id_rol=" + id_rol + ", cedula=" + cedula + ", nombre="
				+ nombre + ", telefono=" + telefono + ", correo=" + correo + ", sueldo=" + sueldo + ", fecha_ingreso="
				+ fecha_ingreso + ", estado=" + estado + "]";
	}
	

}
