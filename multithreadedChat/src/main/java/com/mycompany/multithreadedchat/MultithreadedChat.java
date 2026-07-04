/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.multithreadedchat;

/**
 *
 * @author USER
 */
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class MultithreadedChat {

    public static final int PORT = 5000;
    
    public static void main(String[] args) {
        System.out.println("SERVER VERSION 2");
        try(ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Server started...");
            System.out.println("Waiting for clients to join.");
            
            while(true){
                Socket soc = server.accept();
                
                System.out.println("New server connected!!");
                
                ClientHandler clientThread = new ClientHandler(soc);
                clientThread.start();
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}
