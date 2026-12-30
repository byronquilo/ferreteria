package com.uisrael.ferreteria.infraestructura.persistencia.jpa;



import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name="venta")
public class VentaEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int idVenta;
	private int idCliente;
	private int idEmpleado;
	@Column(length = 30)
	private String numeroFactura;
	private Date fechaVenta;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal subTotal;
	@Column(precision = 10, scale = 2)//crea como decimal 
	private BigDecimal total;
	private boolean estado;

}
