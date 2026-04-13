package com.laozhen.Service;

import com.laozhen.model.Food;
import com.laozhen.model.Point;
import com.laozhen.model.Snake;

public class SetFood {
    private Point point =new Point((int) (Math.random() * 20), (int) (Math.random() * 20));
    public Food food = new Food(point);
    private Snake snake;

    public SetFood(Snake snake) {
        this.snake = snake;
    }

    public Food generateFood() {
        int maxTry = 200;
        while (maxTry > 0) {
            maxTry--;
            point = new Point((int) (Math.random() * 20), (int) (Math.random() * 20));
            if (!snake.body.contains(point)) {
                food = new Food(point);
                return food;
            }
        }
        food = new Food(new Point(0, 0));
        return food;
    }
}