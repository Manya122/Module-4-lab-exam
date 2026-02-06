package com.employeeapp.dto;

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@ToString

public class DeptEmpResponse {

    private String ename;
    private double salary;
    private String dname;

    public DeptEmpResponse() {
    }

    public DeptEmpResponse(String ename, double salary, String dname) {
        this.ename = ename;
        this.salary = salary;
        this.dname = dname;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    @Override
    public String toString() {
        return "DeptEmpResponse{" +
                "ename='" + ename + '\'' +
                ", salary=" + salary +
                ", dname='" + dname + '\'' +
                '}';
    }
}
