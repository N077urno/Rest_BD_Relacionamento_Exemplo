package br.nando.TesteDI2025.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="tb_carteira_motorista")
public class DriveLicense implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name = "numero", nullable = false, unique = true, length = 30)
	private String numero;
	
	@Column(name = "data_de_emissao", nullable = false)
	private LocalDate dataDeEmissao;
	
	@Column(name = "data_de_validade", nullable = false)
	private LocalDate dataDeValidade;
	
	@OneToOne
	@JoinColumn(name = "person_id", nullable = false, unique=true)
	@JsonBackReference
	private Person person;

	public DriveLicense() {
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public LocalDate getDataDeEmissao() {
		return dataDeEmissao;
	}

	public void setDataDeEmissao(LocalDate dataDeEmissao) {
		this.dataDeEmissao = dataDeEmissao;
	}

	public LocalDate getDataDeValidade() {
		return dataDeValidade;
	}

	public void setDataDeValidade(LocalDate dataDeValidade) {
		this.dataDeValidade = dataDeValidade;
	}

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
		
		if((person != null)&&(person.getDriveLicense()!=this))
			person.setDriveLicense(this);
			
	}
	
	

	@Override
	public int hashCode() {
		return Objects.hash(dataDeEmissao, dataDeValidade, id, numero, person);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DriveLicense other = (DriveLicense) obj;
		return Objects.equals(dataDeEmissao, other.dataDeEmissao)
				&& Objects.equals(dataDeValidade, other.dataDeValidade) && id == other.id
				&& Objects.equals(numero, other.numero) && Objects.equals(person, other.person);
	}
	
	

}
