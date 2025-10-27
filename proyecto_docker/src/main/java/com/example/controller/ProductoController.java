package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Producto;
import com.example.repository.IProductoRepository;

@RestController
@RequestMapping("/productos")
public class ProductoController {
	
	@Autowired
	private IProductoRepository repo;
	
	@GetMapping
	public List<Producto> listar(){
		return repo.findAll();
	}
	
	@PostMapping("/crear")
	public Producto nuevo(@RequestBody Producto producto) {
		return repo.save(producto);
	}

}
