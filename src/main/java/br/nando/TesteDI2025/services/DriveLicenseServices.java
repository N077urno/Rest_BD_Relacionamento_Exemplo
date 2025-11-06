package br.nando.TesteDI2025.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.nando.TesteDI2025.exceptions.ResourceNotFoundException;
import br.nando.TesteDI2025.model.DriveLicense;
import br.nando.TesteDI2025.repositories.DriveLicenseRepository;
import br.nando.TesteDI2025.repositories.PersonRepository;

@Service
public class DriveLicenseServices {

	@Autowired
	private DriveLicenseRepository dlRepository;
	
	@Autowired
	private PersonRepository personRepository;
	
	
	public DriveLicense create(DriveLicense dl) {
		
		return dlRepository.save(dl);
	}
	
	public void delete(Long id) {
		
		var entity = dlRepository.findById(id).orElseThrow(
				()-> new ResourceNotFoundException(
				"Não há registros para o ID dessa carteira. ID=" + id));
		
		dlRepository.delete(entity);
	}
	
	public DriveLicense update(DriveLicense dl) {
		
		var entity = dlRepository.findById(dl.getId()).orElseThrow(
				()-> new ResourceNotFoundException(
				"Não há registros para o ID dessa carteira. ID=" + dl.getId()));
		
		entity.setNumero(dl.getNumero());
		entity.setDataDeEmissao(dl.getDataDeEmissao());
		entity.setDataDeValidade(dl.getDataDeValidade());
		entity.setPerson(dl.getPerson());
		
		return dlRepository.save(entity);
		
	}
	
	public DriveLicense findById(Long id) {
		
		return dlRepository.findById(id).orElseThrow(
				()-> new ResourceNotFoundException(
				"Não há registros para o ID dessa carteira. ID=" + id));
	}
	
	public List<DriveLicense> findAllDriveLicense(){
		
		return dlRepository.findAll();
	}
	
	public DriveLicense findPersonById(Long id) {
		
		var entity = personRepository.findById(id).orElseThrow(
				()-> new ResourceNotFoundException(
				"Não há registros para o ID dessa carteira. ID=" + id));
		
		if(entity.getDriveLicense()==null)
			throw new ResourceNotFoundException(
					"Pessoa não possui carteira de motorista. Person ID=" +id);
		
		return entity.getDriveLicense();
	}
	
	
	
	
	
	
	
	

}
