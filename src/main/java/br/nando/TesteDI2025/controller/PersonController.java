package br.nando.TesteDI2025.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.nando.TesteDI2025.model.Person;
import br.nando.TesteDI2025.services.PersonServices;

@RestController
@RequestMapping("/person")
public class PersonController {
	
	@Autowired
	private PersonServices service;
	
	//private ValidaIdService valida;
	
	@GetMapping(value="/{id}",produces=MediaType.APPLICATION_JSON_VALUE)
	public Person findById(@PathVariable (value="id") String id) {
		
	/*	if(!valida.validaId(id)) {
			throw new UnsupportedServiceException("ID não é Valido");
		}*/
		
		Long idBD = Long.parseLong(id);
		
		return service.findById(idBD);
	}
	
	@GetMapping(produces=MediaType.APPLICATION_JSON_VALUE)
	public List<Person> findAllPerson(){
		
		return service.findallPerson();
	}
	
	@PostMapping(produces=MediaType.APPLICATION_JSON_VALUE,
			     consumes=MediaType.APPLICATION_JSON_VALUE)
	public Person create(@RequestBody Person person) {
		
		return service.Create(person);
	}
	
	@PutMapping(value="/{id}",
			        produces=MediaType.APPLICATION_JSON_VALUE,
	                consumes=MediaType.APPLICATION_JSON_VALUE)
	public Person update(@RequestBody Person person) {

		return service.Update(person);
	}
	
	@DeleteMapping(value="/{id}")        
	public ResponseEntity<?> delete(@PathVariable (value="id") String id) {

	/*	if(!valida.validaId(id)) {
			throw new UnsupportedServiceException("ID não é Valido");
		}*/
		
		Long idBD = Long.parseLong(id);
		service.delete(idBD);
		
		//Return para confirmar a exclusão do BD
		return ResponseEntity.noContent().build();
		
	}

}
