package dev.lieno;

import java.util.HashMap;

public class Response {

    private StatusCode status_code;
    private HashMap<String,String> header;
    private String body;

    public Response() {
        header.put("Content-Type", null);
        header.put("Content-Length", null);
        body = "";
    }

    public void setStatusCode(StatusCode s) {
        status_code = s;
    }

    public void setStatusCode(StatusCode s, String b) {
        status_code = s;
        body = b;
    }

    public void setBody(String b) {
        body = b;
    }

    public void setContentType(String h) {
        header.put("Content-Type", Main.getAllowedExtentions().get(h));
    }

    public String generate() {
        header.put("Content-Length", Integer.toString(body.getBytes().length));
        
        return 
            status_code.getCode() + "\n" +
            "Content-Type" + header.get("Content-Type") + "\n" +
            "Content-Length" + header.get("Content-Length") + "\n" + 
            body;
    }
}
