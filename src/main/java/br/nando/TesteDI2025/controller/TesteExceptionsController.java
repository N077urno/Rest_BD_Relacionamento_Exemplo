package br.nando.TesteDI2025.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.nando.TesteDI2025.exceptions.ForbidenServiceException;
import br.nando.TesteDI2025.exceptions.UnauthorizedServiceException;
import br.nando.TesteDI2025.exceptions.UnsupportedServiceException;

@RestController
public class TesteExceptionsController {

	@RequestMapping("/int/{v1}")
	public char InternalServerError(@PathVariable (value = "v1") char v1) throws Exception {
		
		if(v1=='e') 
            throw new Exception();	
	return v1;
	}
	
	@RequestMapping("/bad/{v1}")
	public char BadRequest(@PathVariable (value = "v1") char v1) throws Exception{
		if(v1=='e') 
            throw new UnsupportedServiceException("Menssagem: Bad Request");	
	return v1;
	}
	
	@RequestMapping("/nao/{v1}")
	public char Unauthorized(@PathVariable (value = "v1") char v1) throws Exception{
		if(v1=='e') 
            throw new UnauthorizedServiceException("Menssagem: Unauthorized Request");	
	return v1;
	}
	
	@RequestMapping("/for/{v1}")
	public char Forbiden(@PathVariable (value = "v1") char v1) throws Exception{
		if(v1=='e') 
            throw new ForbidenServiceException("Menssagem: Forbiden Request");
		
		return v1;
	}

}
