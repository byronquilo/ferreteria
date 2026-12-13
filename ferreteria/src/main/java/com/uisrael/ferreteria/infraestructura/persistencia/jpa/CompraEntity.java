package com.uisrael.ferreteria.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="compra")
public class CompraEntity implements Serializable{
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id_compra;
	private int id_proveedor;
	private int id_empleado;
	@Column(length = 30)
	private String numero_compra;
	@CreationTimestamp
	@Column(name = "fecha_compra", updatable = false)
	private LocalDateTime fecha_venta;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal total;
	@Column(name = "estado")// se le asigna al esto activo o inactivo 
	private boolean estado = true;// por defecto queda activo

}
