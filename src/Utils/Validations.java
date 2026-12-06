/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

import Forms.Menu;
import java.util.Date;
import javax.swing.JComboBox;
import javax.swing.JTextField;

/**
 *
 * @author aguil
 */
public class Validations {
    public static boolean createRequest(int folio, String nombre, String departamento, String descripcion, String tipo, int prioridad, Date fecha){
        boolean isRequestCreated = false;
        
        return isRequestCreated;
    }
    
    public static boolean isValidTextFields(JTextField... camposTexto){
        for(JTextField campo : camposTexto){
            if(campo.getText() == null || campo.getText().equals("")){
                campo.requestFocus();
                return false;
            }
        }
        return true;
    }
    
    public static boolean isValidOptionField(JComboBox... camposOpcion){
        for(JComboBox campo : camposOpcion){
            if(campo.getSelectedIndex() == -1){
                campo.requestFocus();
                return false;
            }
        }
        return true;
    }
    
    public static boolean isValidFolio(int _folio){
        boolean isValid = true;
        for(int i = 0; i < Menu.requests.length; i++){
            if(Menu.requests[i] != null){ // Verificar que el elemento sobre el que se esta iterando no sea nulo
                if(Menu.requests[i].getFolio() == _folio){ // Verifcar que el folio ingresado actualmente no exista en los elementos del array
                    isValid = false; // en caso de que sea igual retornar false
                }
            }
        }
        return isValid; // retorna verdadero si no se encontro ningun folio igual, falso si ya esta el folio
    }
    
    public static int countRequest(){
        int requests = 0;
        while(Menu.requests[requests] != null){
            requests++;
        }
        return requests;
    }
}
