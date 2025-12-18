package com.kodnest.fifthSpring;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {

	private int id;
	private String name;
	private int salary;
	private Department dept;

	public Employee(@Value("${emp.id}") int id, @Value("${emp.name}") String name, @Value("${emp.salary}") int salary,
			Department dept) {

		System.out.println("Constructor Executed");

		this.id = id;
		this.name = name;
		this.salary = salary;
		this.dept = dept;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getSalary() {
		return salary;
	}

	public Department getDept() {
		return dept;
	}

	@Override
	public int hashCode() {
		return Objects.hash(dept, id, name, salary);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Employee other = (Employee) obj;
		return id == other.id && salary == other.salary && Objects.equals(name, other.name)
				&& Objects.equals(dept, other.dept);
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", dept=" + dept + "]";
	}
}
