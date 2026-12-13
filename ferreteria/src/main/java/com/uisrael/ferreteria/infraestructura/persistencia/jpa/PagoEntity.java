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
@Table(name="pago")
public class PagoEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id_pago;
	private int id_venta;
	@Column(length = 50)
	private String metodo_pago;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal monto;
	@CreationTimestamp
	@Column(name = "fecha_pago", updatable = false)
	private LocalDateTime fecha_pago;
}
