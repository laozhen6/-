package com.laozhen.model;

import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.SequencedCollection;

public class Snake {
    @Getter
    public List<Point> body;
    public Direction direction;
    @Getter
    public boolean isAlive;
    public int score = 0;
    public Snake(){
        body = new ArrayList<>();
        body.add(new Point(10,10));
        direction = Direction.RIGHT;
        isAlive = true;
    }
    public void AddScore(){
        score++;
    }

}
