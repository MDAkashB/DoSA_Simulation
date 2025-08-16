package cse.dosasimulation;

import java.io.Serializable;
import java.time.LocalDate;

public class acceptedClub implements Serializable {
    String clubname;
    String to;
    LocalDate date;
    String clubdetails;

    public acceptedClub(String clubname, String to, LocalDate date, String clubdetails) {
        this.clubname = clubname;
        this.to = to;
        this.date = date;
        this.clubdetails = clubdetails;
    }


    public String getClubname() {
        return clubname;
    }

    public void setClubname(String clubname) {
        this.clubname = clubname;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getClubdetails() {
        return clubdetails;
    }

    public void setClubdetails(String clubdetails) {
        this.clubdetails = clubdetails;
    }

    @Override
    public String toString() {
        return "acceptedClub{" +
                "clubname='" + clubname + '\'' +
                ", to='" + to + '\'' +
                ", date=" + date +
                ", clubdetails='" + clubdetails + '\'' +
                '}';
    }
}
