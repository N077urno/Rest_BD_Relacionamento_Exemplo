package br.nando.TesteDI2025.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.nando.TesteDI2025.model.Car;
import br.nando.TesteDI2025.repositories.CarRepository;
import br.nando.TesteDI2025.repositories.PersonRepository;
import br.nando.TesteDI2025.exceptions.ResourceNotFoundException;

@Service
public class CarServices {
	
	@Autowired
	private CarRepository carRepository;
	
	@Autowired
	private PersonRepository personRepository;
	
	public Car create(Car car) {
		return carRepository.save(car);
	}
	
	
	public void delete(Long id){
		var entity = carRepository.findById(id).orElseThrow(
				()-> new ResourceNotFoundException(
				"Não há registros para o ID desse carro. ID="+id));
		
		carRepository.delete(entity);
	}
	
	public Car update(Car car) {
		//busca a entidade no BD
		var entity = carRepository.findById(car.getId()).orElseThrow(
				()-> new ResourceNotFoundException(
				"Não há registros para o ID desse carro. ID="+car.getId()));
		
		//Atualiza os valores da entidade
		entity.setMarca(car.getMarca());
		entity.setModelo(car.getModelo());
		entity.setCor(car.getCor());
		entity.setChassis(car.getChassis());
		entity.setOwner(car.getOwner());
		
		//salva os valores atualizados
		return carRepository.save(entity);
			
	}
	
	public Car findById(long id) {
		
		return carRepository.findById(id).orElseThrow(
				()-> new ResourceNotFoundException(
				"Não há registros para o ID desse carro. ID="+id));
	}
	
	
	public List<Car> findAllCars(){
		
		return carRepository.findAll();
	}
	
	
	public List<Car> findCarsByPersonId(long personId){
		
		var entity = personRepository.findById(personId).orElseThrow(
				()-> new ResourceNotFoundException(
				"Não há registros para o ID desse carro. ID="+personId));
		
		return entity.getCars();
	}
	
	
	
	
	
	


}
