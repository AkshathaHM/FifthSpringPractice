package com.kodnest.fifthSpring;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Department {

	private int did;
	private String name;

	public Department(@Value("${dept.id}") int did, @Value("${dept.name}") String name) {

		this.did = did;
		this.name = name;
	}

	public int getDid() {
		return did;
	}

	public String getName() {
		return name;
	}

	@Override
	public int hashCode() {
		return Objects.hash(did, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Department other = (Department) obj;
		return did == other.did && Objects.equals(name, other.name);
	}

	@Override
	public String toString() {
		return "Department [did=" + did + ", name=" + name + "]";
	}
}
