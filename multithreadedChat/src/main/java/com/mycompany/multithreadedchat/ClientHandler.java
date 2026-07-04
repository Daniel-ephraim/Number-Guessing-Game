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
import java.util.ArrayList;

public class ClientHandler extends Thread {
    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;
    
    private String clientName;
    
    private static ArrayList<ClientHandler> clients = new ArrayList<>();
    
    public ClientHandler(Socket socket){
        this.socket = socket;
        
        try{
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);
            
            clientName = reader.readLine();
            
            synchronized(clients){
            clients.add(this);
        }
            broadcast(clientName + " joined the chat");
        }
        catch(IOException e){
            e.printStackTrace();
        }
        
        }
    @Override
    public void run() {
        String message;
        
        try{
        while((message = reader.readLine()) != null ){
            broadcast(clientName + ": " + message);
        }
        
        }
        catch(IOException e){
            System.out.println(clientName + " disconnected");
        }
        finally {
            removeClient();
        }
    }

    private void broadcast(String message) {
        System.out.println("Server broadcasting: " + message);
        synchronized(clients){
            for(ClientHandler client : clients){
                client.writer.println(message);
            }
        }
    }

    private void removeClient() {
        try{
        synchronized(clients){
            clients.remove(this);                
        }
        broadcast(clientName + " has left the chat.");
        socket.close();
    }
    catch(IOException e){
        e.printStackTrace();
    }
        
    }
}

