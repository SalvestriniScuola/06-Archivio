package dev.lieno;

import java.io.BufferedReader;
import java.io.IOException;

public class Request {
    BufferedReader reader;
    String request;

    public Request(BufferedReader reader) {
        this.reader = reader;
    }

    public void listen() throws IOException {
        if(request.isBlank()) {
            this.request = reader.readLine();
        
        }
    }
}
