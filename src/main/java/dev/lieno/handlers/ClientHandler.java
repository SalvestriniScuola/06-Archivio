package dev.lieno.handlers;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

import dev.lieno.Response;
import dev.lieno.StatusCode;

public class ClientHandler implements Runnable {

    private final Socket socket;
    private final FileHandler file_handler;

    public ClientHandler(Socket clientSocket, FileHandler file_handler) {
        this.socket = clientSocket;
        this.file_handler = file_handler;
    }

    @Override
    public void run() {
        try (
            Socket socket = this.socket;
            BufferedReader socketIn = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            PrintWriter socketOut = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
        ) {
            
            while (socket != null) {
                String input = socketIn.readLine();
                Response response = new Response();
                
                if(input == null)
                    continue;
                
                input.trim();

                if(input.split(" ").length < 2) {
                    if(input.equals("QUIT"))
                        socket.close();
                    else
                        response.setStatusCode(StatusCode.BAD_REQUEST);
                } else {

                    switch (input.split(" ")[0]) {
                        case "LEGGI":

                            String file = input.split(" ")[1];

                            if(file.contains(".")) {
                                response.setStatusCode(StatusCode.BAD_REQUEST, "Il file non deve contenere un estenzione.");
                                break;
                            }
                                                        
                            try {
                                response.setBody(file_handler.readFile(file));
                                response.setContentType(file_handler.getFileType(file));
                            } catch(FileNotFoundException e) {
                                response.setStatusCode(StatusCode.NOT_FOUND, "Il file \"" + file + "\" non esiste.");
                            }
                           
                            break;
                    
                        default:
                            response.setStatusCode(StatusCode.NOT_IMPLEMENTED);
                            break;
                    }
                }

                socketOut.println(response.generate());
            }


        } catch (IOException e ) {
            e.printStackTrace();
        }
    }
}