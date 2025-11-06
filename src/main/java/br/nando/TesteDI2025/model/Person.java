package br.nando.TesteDI2025.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "tb_pessoa")
public class Person implements Serializable {
    
	private static final long serialVersionUID = 1L;
	// MOCK
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long id;
	
	@Column(name = "first_name", nullable = false, length = 80)
	String firstName;
	
	@Column(name = "last_name", nullable = false, length = 80)
	String lastName;
	
	@Column(name = "address", length = 100)
	String address;
	
	@Column(name = "gender", nullable = false, length = 10)
	String gender;
	
	@OneToMany(mappedBy = "owner",cascade = CascadeType.ALL,orphanRemoval = true)
	@JsonManagedReference
	private List<Car> cars = new ArrayList<>();
	
	@OneToOne(mappedBy="person",cascade = CascadeType.ALL,
			orphanRemoval = true, fetch = FetchType.LAZY)
	@JsonManagedReference
	private DriveLicense driveLicense;
	
	
	
	public Person() {
		
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public List<Car> getCars() {
		return cars;
	}

	public void setCars(List<Car> cars) {
		this.cars = cars!=null?cars:new ArrayList<>();
	}
	
	
	public void addCar(Car car) {
		if(car == null) return;
		
		cars.add(car);
		car.setOwner(this);
	}
	
	public void removeCar(Car car) {
		if(car == null) return;
		
		cars.remove(car);
		car.setOwner(null);
	}	
	
	public void setDriveLicense(DriveLicense dl) {
		
		if(this.driveLicense != null)
			this.driveLicense.setPerson(null);
		
		this.driveLicense = dl;
	}
		

	public DriveLicense getDriveLicense() {
		return driveLicense;
	}
	
	public void removeDriveLicense() {
		if(this.driveLicense!=null)
			this.driveLicense.setPerson(null);
	}

	

	@Override
	public int hashCode() {
		return Objects.hash(address, cars, driveLicense, firstName, gender, id, lastName);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Person other = (Person) obj;
		return Objects.equals(address, other.address) && Objects.equals(cars, other.cars)
				&& Objects.equals(driveLicense, other.driveLicense) && Objects.equals(firstName, other.firstName)
				&& Objects.equals(gender, other.gender) && id == other.id && Objects.equals(lastName, other.lastName);
	}
}
