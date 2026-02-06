package com.employeeapp.entities;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


//@Data
//@ToString(exclude = {"employees"})

@Entity
@Table(name = "dept_table")
public class Department {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int did;
	
	@Column(nullable = false)
	private String dname;

	@JsonIgnore
	@JsonManagedReference
//	@OneToMany(mappedBy = "department", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	
	@OneToMany(mappedBy = "department", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private List<Employee> employees = new ArrayList<Employee>();

	public Department(String dName) {
		this.dname = dName;
	}

	public Department() {
	}

	public Integer getDeptId() {
		return did;
	}

	public void setDeptId(Integer did) {
		this.did = did;
	}

	public String getDetpName() {
		return dname;
	}

	public void setDetpName(String dname) {
		this.dname = dname;
	}

	public List<Employee> getEmployees() {
		return employees;
	}

	public void setEmployees(List<Employee> employees) {
		this.employees = employees;
	}

	@Override
	public String toString() {
		return "Department [deptId=" + did + ", detpName=" + dname +"]";
	}

}
