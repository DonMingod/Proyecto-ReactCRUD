package com.huisa.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.huisa.entity.Cliente;
import com.huisa.exception.ResourceNotFoundException;
import com.huisa.repository.EmpleadoRepository;



@RestController
@RequestMapping("/api/inicio")
@CrossOrigin(origins = "http://localhost:3000")
public class ClienteController {

	@Autowired
	private EmpleadoRepository empleadoRepository;
	
	@GetMapping("/listar")
	public List<Cliente> listarCliente(){
		return empleadoRepository.findAll(); 
	}
	
	@PostMapping("/clientes")
	public Cliente guardarCliente(@RequestBody Cliente cliente) {
		return empleadoRepository.save(cliente);
	}
	
	
	@GetMapping("/clientes/{id}")
	public ResponseEntity<Cliente>listarClientePorId(@PathVariable Long id){
		Cliente cliente = empleadoRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("El cliente con ese Id no existe:" + id));
	    return ResponseEntity.ok(cliente);
	}
	
	@PutMapping("/clientes/{id}")
	public ResponseEntity<Cliente> actualizarCliente(@PathVariable Long id, @RequestBody Cliente clienteRequest){
		Cliente cliente = empleadoRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("El cliente con ese Id no existe:" + id));
	    
		cliente.setNombre(clienteRequest.getNombre());
		cliente.setApellido(clienteRequest.getApellido());
		cliente.setEmail(clienteRequest.getEmail());
		
		Cliente clienteActualizado = empleadoRepository.save(cliente) ;
		return ResponseEntity.ok(clienteActualizado); 
		
	}
	
	@DeleteMapping("/cliente/{id}")
	public ResponseEntity<Map<String, Boolean>> eliminarCliente(@PathVariable Long id){
		Cliente cliente = empleadoRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("El cliente con ese Id no existe:" + id));
	    empleadoRepository.delete(cliente);
	    Map<String, Boolean> response = new HashMap<>();
	    response.put("deleted", Boolean.TRUE);
	    return ResponseEntity.ok(response);
	}
}
