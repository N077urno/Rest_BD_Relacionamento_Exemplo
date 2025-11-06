package br.nando.TesteDI2025.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.nando.TesteDI2025.model.DriveLicense;
import br.nando.TesteDI2025.services.DriveLicenseServices;
import br.nando.TesteDI2025.services.PersonServices;

@RestController
@RequestMapping("/dl")
public class DriveLicenseController {
	
	@Autowired
	DriveLicenseServices dlServices;
	@Autowired
	PersonServices personServices;
	
	@PostMapping
	public ResponseEntity<DriveLicense> create(@RequestBody DriveLicense dl){
		
		var entity = dlServices.create(dl);
	
		return ResponseEntity.status(HttpStatus.CREATED).body(entity);
	 }
	
	@GetMapping
	public ResponseEntity<List<DriveLicense>> findAll(){
	
		List<DriveLicense> dl = dlServices.findAllDriveLicense();
	
		return ResponseEntity.ok(dl);
	}

	@GetMapping("/{id}")
	public ResponseEntity<DriveLicense> findById(@PathVariable Long id){
	
		var entity = dlServices.findById(id);
	
		return ResponseEntity.ok(entity);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<DriveLicense> update(@PathVariable Long id, @RequestBody DriveLicense dl){
	
		dl.setId(id); // garante update do registro correto
	 
		var entity = dlServices.update(dl);
	 
		return ResponseEntity.ok(entity);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(	@PathVariable Long id){
	
		dlServices.delete(id);
	
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/person/{id}")
	public ResponseEntity<DriveLicense> findByPersonId(@PathVariable Long id){
	
		var entity = dlServices.findPersonById(id);
	
		return ResponseEntity.ok(entity);
	}
	
	
	
	
	
	
	

}
