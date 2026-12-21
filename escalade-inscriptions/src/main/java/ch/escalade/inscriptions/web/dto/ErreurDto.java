package ch.escalade.inscriptions.web.dto;

import java.util.ArrayList;
import java.util.List;

public class ErreurDto {

    private int status;
    private String message;
    private List<String> details = new ArrayList<String>();

    public ErreurDto() {
    }

    public ErreurDto(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public List<String> getDetails() { return details; }
    public void setDetails(List<String> details) { this.details = details; }
}
