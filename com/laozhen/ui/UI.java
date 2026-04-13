package com.laozhen.ui;

import com.laozhen.Service.EatFood;
import com.laozhen.Service.OverGame;
import com.laozhen.Service.SetFood;
import com.laozhen.Service.SnakeMove;
import com.laozhen.model.Direction;
import com.laozhen.model.Food;
import com.laozhen.model.Snake;
import com.laozhen.model.Point;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class UI extends JPanel implements KeyListener {
    private final int CELL_SIZE = 30;
    private final int MAP_SIZE = 20;

    private Snake snake;
    private Food food;
    private Direction currentDir;
    private Timer timer;

    public UI() {
        // 初始化蛇（绝对不会 null）
        snake = new Snake();
        // 初始化食物
        SetFood setFood = new SetFood(snake);
        food = setFood.food;
        // 初始方向
        currentDir = Direction.RIGHT;

        // 面板设置
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(MAP_SIZE * CELL_SIZE, MAP_SIZE * CELL_SIZE));
        setFocusable(true);
        addKeyListener(this);

        // 启动游戏循环
        startTimer();
    }

    private void startTimer() {
        timer = new Timer(160, e -> {
            // 移动
            SnakeMove Amove = new SnakeMove(snake, currentDir);
            Amove.move();

            // 碰撞检测
            OverGame over = new OverGame(snake);
            over.FirstStatus();
            over.elseStatus();

            // 吃食物
            EatFood eat = new EatFood(food, snake, currentDir);
            Food newfood =  eat.eatFood();
            if(newfood != null){
               food = newfood;
            }
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 画蛇
        g.setColor(Color.GREEN);
        for (Point p : snake.body) {
            g.fillRect(p.getX() * CELL_SIZE, p.getY() * CELL_SIZE, CELL_SIZE - 2, CELL_SIZE - 2);
        }

        // 画食物
        g.setColor(Color.RED);
        g.fillOval(food.point.getX() * CELL_SIZE, food.point.getY() * CELL_SIZE, CELL_SIZE - 4, CELL_SIZE - 4);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_UP && currentDir != Direction.DOWN) {
            currentDir = Direction.UP;
        } else if (key == KeyEvent.VK_DOWN && currentDir != Direction.UP) {
            currentDir = Direction.DOWN;
        } else if (key == KeyEvent.VK_LEFT && currentDir != Direction.RIGHT) {
            currentDir = Direction.LEFT;
        } else if (key == KeyEvent.VK_RIGHT && currentDir != Direction.LEFT) {
            currentDir = Direction.RIGHT;
        }
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}
}