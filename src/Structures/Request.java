/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Structures;

import Utils.ProblemType;
import Utils.Status;
import java.util.Date;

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
    private int priorityLevel;
    private Date regDate;
    private int status;
    
    public Request(){}
    
    public Request(int _folio, String _username, String _deparment, String _description, ProblemType _type, int _priority, Date _registry){
        this.folio = _folio;
        this.username = _username;
        this.department = _deparment;
        this.description = _description;
        this.problemType = _type;
        this.priorityLevel = _priority;
        this.regDate = _registry;
        this.status = 0;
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

    public void setPriorityLevel(int priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public void setRegDate(Date regDate) {
        this.regDate = regDate;
    }
    
    public void setStatus(int status){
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

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public Date getRegDate() {
        return regDate;
    }
    
    public String getStatus(){
        return Status.values()[status].name();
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
    
}
