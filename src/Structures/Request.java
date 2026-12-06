/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Structures;

import Utils.PriorityLevel;
import Utils.ProblemType;
import Utils.Status;
import java.time.LocalDate;

/**
 *
 * @author aguil
 */
public class Request {
    
    private int folio;
    private String username;
    private String department;
    private String description;
    private ProblemType problemType;
    private PriorityLevel priorityLevel;
    private LocalDate regDate;
    private Status status;
    
    public Request(){}
    
    public Request(int _folio, String _username, String _deparment, String _description, ProblemType _type, PriorityLevel _priority, LocalDate _registry){
        this.folio = _folio;
        this.username = _username;
        this.department = _deparment;
        this.description = _description;
        this.problemType = _type;
        this.priorityLevel = _priority;
        this.regDate = _registry;
        this.status = Status.PENDIENTE;
    }

    // Validar antes de insertar
    public void setFolio(int folio) {
        this.folio = folio;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setProblemType(ProblemType problemType) {
        this.problemType = problemType;
    }

    public void setPriorityLevel(PriorityLevel priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public void setRegDate(LocalDate regDate) {
        this.regDate = regDate;
    }
    
    public void setStatus(Status status){
        this.status = status;
    }

    public int getFolio() {
        return folio;
    }

    public String getUsername() {
        return username;
    }

    public String getDepartment() {
        return department;
    }

    public String getDescription() {
        return description;
    }

    public String getProblemType() {
        return problemType.name();
    }

    public PriorityLevel getPriorityLevel() {
        return priorityLevel;
    }

    public LocalDate getRegDate() {
        return regDate;
    }
    
    public Status getStatus(){
        return status;
    }
    
    @Override
    public String toString(){
        return "Solicitud con folio: " + folio + " del usuario: " + username 
                + " del departamento: " + department + " tipo de problema " + problemType.name()
                + "\nDescripcion: " + description + "\nFecha registro: " + regDate.toString()
                + " Nivel: " + priorityLevel + " Estatus: " + getStatus();
    }
    
    public boolean validFolio(String folio){
        return true;
    }
    
    public Object[] getRow(){
        return new Object[]{folio, username, department, problemType, priorityLevel, regDate};
    }
}
