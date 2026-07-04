/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.multithreadedchat;

/**
 *
 * @author USER
 */
import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClientChat {
    public static void main(String[] args){
        try{
            Socket socket = new Socket("localhost", 5000);
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream())); 
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
                       
            Scanner scan = new Scanner(System.in);
            
            System.out.println("Enter your name: ");
            String name = scan.nextLine();
            
            writer.println(name);
            
            //thread for recieving messages
            Thread recieved = new Thread(()->{
            String msg;
            
            try{
                
                while((msg = reader.readLine()) != null){
                    System.out.println(msg);
                }
            }
            catch(IOException e){
                System.out.println("Disconnected from server!");
            }
        });
            recieved.start();
            
            //thread for recieving messages
            while(true){
                String message = scan.nextLine();
                writer.println(message);
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}
