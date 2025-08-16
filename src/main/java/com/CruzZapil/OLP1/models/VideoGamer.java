package com.CruzZapil.OLP1.models;

import java.util.UUID;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(of = "id")



public class VideoGamer  {

    private final UUID id;
    private String title;
    private int hoursPlayed;
    private boolean completed;


    public VideoGamer(String title, int hoursPlayed, boolean completed) {

        this.id = UUID.randomUUID();
        this.title = title;
        this.hoursPlayed = hoursPlayed;
        this.completed = completed;
    
    }
    
    @Override
    public String toString() {
        return this.title +  " " + this.id + " " + this.completed;
    }




    
}
