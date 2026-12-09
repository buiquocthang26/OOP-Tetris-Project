package mino;

import java.awt.*;

public class Mino_Bar extends Mino{

    public Mino_Bar(){
        create(Color.GRAY);           //calling from Mino.java
    }
    public void setXY(int x, int y){
        // *
        // *                        //middle block
        // *
        // *

        //4 blocks
        b[0].x = x;
        b[0].y = y;           //middle block

        b[1].x = b[0].x;
        b[1].y = b[0].y - Block.SIZE;

        b[2].x = b[0].x;
        b[2].y = b[0].y + Block.SIZE;

        b[3].x = b[0].x;
        b[3].y = b[0].y + (2*Block.SIZE);

    }
    public void getDirection1(){
        // *
        // *
        // "*"
        // *


        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;

        tempB[1].x = b[0].x;
        tempB[1].y = b[0].y - Block.SIZE;

        tempB[2].x = b[0].x;
        tempB[2].y = b[0].y + Block.SIZE;

        tempB[3].x = b[0].x;
        tempB[3].y = b[0].y -  (2*Block.SIZE);

        updateXY(1);
    }
    public void getDirection2(){
        //
        // * "*" * *
        //
        //
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;           //middle block

        tempB[1].x = b[0].x - Block.SIZE;
        tempB[1].y = b[0].y;

        tempB[2].x = b[0].x + Block.SIZE;
        tempB[2].y = b[0].y;

        tempB[3].x = b[0].x + 2*Block.SIZE;
        tempB[3].y = b[0].y;

        updateXY(2);
    }
    public void getDirection3(){

        // *
        // * center
        // *
        // *
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;

        tempB[1].x = b[0].x;
        tempB[1].y = b[0].y - Block.SIZE;

        tempB[2].x = b[0].x;
        tempB[2].y = b[0].y + Block.SIZE;

        tempB[3].x = b[0].x;
        tempB[3].y = b[0].y +  (2*Block.SIZE);

        updateXY(3);
    }
    public void getDirection4(){
        // * * "*" *

        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;           //middle block

        tempB[1].x = b[0].x + Block.SIZE;
        tempB[1].y = b[0].y;

        tempB[2].x = b[0].x - Block.SIZE;
        tempB[2].y = b[0].y;

        tempB[3].x = b[0].x - 2*Block.SIZE;
        tempB[3].y = b[0].y;

        updateXY(4);
    }
}