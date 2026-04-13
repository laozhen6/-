package com.laozhen.Service;

import com.laozhen.model.Direction;
import com.laozhen.model.Point;
import com.laozhen.model.Snake;
public class SnakeMove {
    Snake snake;
    Direction direction;
    Point head;
    Point newhead = null;
    public SnakeMove(Snake snake, Direction direction) {
        this.snake = snake;
        this.direction = direction;
        head = snake.body.getFirst();
    }
    public void move(){
        switch(direction){
            case UP:
                newhead=new Point((head.getX()),head.getY()-1);
                break;
            case DOWN:
                newhead=new Point((head.getX()),head.getY()+1);
                break;
            case LEFT:
                newhead=new Point((head.getX()-1),head.getY());
                break;
            case RIGHT:
                newhead=new Point((head.getX()+1),head.getY());
                break;
        }
        snake.body.addFirst(newhead);
        snake.body.removeLast();
    }
}
