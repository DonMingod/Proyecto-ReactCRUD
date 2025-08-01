package com.huisa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table (name="clientes")
public class Cliente {

	     @Id
	     @GeneratedValue(strategy = GenerationType.IDENTITY)
	     private long id; 
	     
	     @Column(name="nombre")
	     private String nombre; 
	     
	     @Column(name="apellido")
	     private String apellido; 
	     
	     @Column(name="email")
	     private String email;
	     
	    
}
