package com.uisrael.ferreteria.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.util.Date;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="inventario")
public class InventarioEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int idInventario;
	private int idProducto;
	@Column(length = 11)
	private int stockActual;
	@Column(length = 11)
	private int stockMinimo;
	@Column(length = 50)
	private String ubicacionBodega;
	private Date fechaActualizacion;

}
