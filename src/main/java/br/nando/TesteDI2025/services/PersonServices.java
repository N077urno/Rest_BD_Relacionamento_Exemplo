package br.nando.TesteDI2025.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.nando.TesteDI2025.exceptions.ResourceNotFoundException;
import br.nando.TesteDI2025.model.Person;
import br.nando.TesteDI2025.repositories.PersonRepository;

@Service
public class PersonServices {

	@Autowired
	PersonRepository personRepository;
	
	//Mock
	//private final AtomicLong counter = new AtomicLong();
	
	//Exibir uma mensagem no log do Spring Boot
	//private Logger logger = Logger.getLogger(PersonServices.class.getName());
	
	
	//Implementar os Serviços
	
	public Person findById(Long id) {
		
		return personRepository.findById(id).orElseThrow(
				()->new ResourceNotFoundException(
				"Não há Registros para Esse ID"));
	}	
	
	public List<Person> findallPerson(){
		
		return personRepository.findAll();
	}
	
	
	public Person Create(Person person) {
		
		return personRepository.save(person);
	}
	
	public Person Update(Person person) {
		
		//Busca
		var entity = personRepository.findById(person.getId()).orElseThrow(
				()->new ResourceNotFoundException(
					"Não há registro para esse ID"));
		//Atualização
		entity.setFirstName(person.getFirstName());
		entity.setLastName(person.getLastName());
		entity.setAddress(person.getAddress());
		entity.setGender(person.getGender());
		
		//salva no BD
		return personRepository.save(entity);
		
	}
	
	public void delete(Long id) {
	
		//Encontrar no BD
		var entity = personRepository.findById(id).orElseThrow(
				()-> new ResourceNotFoundException(
						"Não há Registros para esse ID"));
		
		//Apaga registro no BD
		personRepository.delete(entity);
		
	}

	/*
	private Person mockPerson(int i) {
		Person person = new Person();
		
		person.setId(counter.incrementAndGet());
		person.setFirstName("First Mock"+i);
		person.setLastName("last Mock"+i);
		person.setAddress("Address Mock"+i);
		person.setGender("Gendler"+i);
		
		return person;
	}
	*/
}
