package com.laozhen.Service;

import com.laozhen.model.Snake;

public class OverGame {
    private Snake snake;
    public OverGame(Snake snake) {
        this.snake = snake;
    }
    public void overGame(){
        System.out.println("游戏结束");
        System.out.println(snake.score);
        System.exit(0);
    }
    public void FirstStatus(){
        if(snake.body.getFirst().getX()>20||snake.body.getFirst().getY()>20
        ||snake.body.getFirst().getX()<0||snake.body.getFirst().getY()<0){
            snake.isAlive=false;
            overGame();
        }
    }

    public void elseStatus(){
        for(int i=1;i<snake.body.size();i++){
            if(snake.body.getFirst().equals(snake.body.get(i))){
                snake.isAlive=false;
                overGame();
            }
        }
    }
}
