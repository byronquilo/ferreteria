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
@Table(name="venta")
public class VentaEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id_venta;
	private int id_cliente;
	private int id_empleado;
	@Column(length = 30)
	private String numero_factura;
	@CreationTimestamp
	@Column(name = "fecha_venta", updatable = false)
	private LocalDateTime fecha_venta;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal sub_total;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal total;
	@Column(name = "estado")// se le asigna al esto activo o inactivo 
	private boolean estado = true;// por defecto queda activo

}
