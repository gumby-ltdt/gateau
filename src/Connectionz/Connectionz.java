/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Connectionz;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author gumby
 */
public class Connectionz {
    static Connection con;
    public static Connection getConnection(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gateau","gilles", "blast1234");
        }catch(Exception ex){
            System.out.println(""+ex);
        }
        return con;
    }
}
