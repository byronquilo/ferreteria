package com.uisrael.ferreteria.infraestructura.persistencia.jpa;

import java.io.Serializable;




import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import lombok.Data;
@Data
@Entity
@Table(name="proveedor")
public class ProveedorEntity implements Serializable  {
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id_proveedor;
	@Column(length = 80)
	private String ruc;
	@Column(length = 80)
	private String nombre_empresa;
	@Column(length = 80)
	private String contacto;
	@Column(length = 13)
	private String telefono;
	@Email(message = "Ingrese un correo válido")//obliga que tenga un @
	@Column(length = 80, unique = true, nullable = false)//no deja repetir nullabe nopuede quedar vacio
	private String correo;
	@Column(length = 80)
	private String direccion;
	@Column(name = "estado")// se le asigna al esto activo o inactivo 
	private boolean estado = true;// por defecto queda activo

}
