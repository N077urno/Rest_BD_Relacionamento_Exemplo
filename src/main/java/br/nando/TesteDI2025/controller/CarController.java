package br.nando.TesteDI2025.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.nando.TesteDI2025.model.Car;
import br.nando.TesteDI2025.services.CarServices;

@RestController
@RequestMapping("/cars")
public class CarController {
	
	@Autowired
	private CarServices carServices;
	
	@PostMapping
	public Car create(@RequestBody Car car) {
		
		return carServices.create(car);
	}
	
	@GetMapping
	public List<Car> findAll(){
		
		return carServices.findAllCars();
	}
	
	@GetMapping("/{id}")
	public Car findById(@PathVariable Long id) {
		return carServices.findById(id);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Car> update(@PathVariable Long id, @RequestBody Car car){
		car.setId(id);
		var entity = carServices.update(car);
		
		return ResponseEntity.ok(entity);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id){
		
		carServices.delete(id);
		
		return ResponseEntity.noContent().build();
	}
	
	
	public ResponseEntity<List<Car>> findByPersonId(@PathVariable Long id, @RequestBody Car car){
		
		List<Car> cars = carServices.findCarsByPersonId(id);
		return ResponseEntity.ok(cars);
	}
	
	
	
	
}
