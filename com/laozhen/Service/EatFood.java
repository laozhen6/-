package com.laozhen.Service;

import com.laozhen.model.Direction;
import com.laozhen.model.Food;
import com.laozhen.model.Point;
import com.laozhen.model.Snake;

public class EatFood {
    private Food food;
    private Snake snake;
    private Direction direction;

    public EatFood(Food food, Snake snake, Direction direction) {
        this.food = food;
        this.snake = snake;
        this.direction = direction;
    }

    public Food eatFood() {
        Point head = snake.body.getFirst();
        if (head.getX() == food.point.getX() && head.getY() == food.point.getY()) {
            SnakeGrow snakeGrow = new SnakeGrow(snake, direction);
            SetFood setFood = new SetFood(snake);
            food = setFood.generateFood();
            snakeGrow.grow();
            snake.AddScore();
            return food;
        }
        return null;
    }
}
