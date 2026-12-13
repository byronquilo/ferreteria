package com.uisrael.ferreteria.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="detalle_compra")
public class Detalle_CompraEntity implements Serializable{
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id_detalle_compra;
	private int id_compra;
	private int id_producto;
	@Column(length = 11)
	private int cantidad;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal precio_unitario;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal subtotal;
}
