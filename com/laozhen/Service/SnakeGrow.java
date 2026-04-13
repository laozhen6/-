package com.laozhen.Service;

import com.laozhen.model.Direction;
import com.laozhen.model.Point;
import com.laozhen.model.Snake;

public class SnakeGrow {
    private Snake snake;
    Direction direction;
    public SnakeGrow(Snake snake, Direction direction) {
        this.snake = snake;
        this.direction = direction;
    }
    public void grow(){
        Point head = snake.body.getFirst();
        Point newHead = null;
        switch(direction){
            case UP:
                newHead=new Point((head.getX()),head.getY()-1);
                break;
            case DOWN:
                newHead=new Point((head.getX()),head.getY()+1);
                break;
            case LEFT:
                newHead=new Point((head.getX()-1),head.getY());
                break;
            case RIGHT:
                newHead=new Point((head.getX()+1),head.getY());
                break;
        }
        snake.body.addFirst(newHead);

    }
}
