package mino;

import java.awt.*;

public class Mino_L2 extends Mino {
    public Mino_L2(){
        create(Color.BLUE);           //calling from Mino.java
    }
    public void setXY(int x, int y){
        //   *              //b[1]
        //   *              //b[0]            //middle block
        // * *             //b[2] b[3]

        //4 blocks
        b[0].x = x;
        b[0].y = y;           //middle block

        b[1].x = b[0].x;
        b[1].y = b[0].y - Block.SIZE; //go up 1 block acc. middle block

        b[2].x = b[0].x;
        b[2].y = b[0].y + Block.SIZE; //go down 1 block

        b[3].x = b[0].x - Block.SIZE; //go right
        b[3].y = b[0].y + Block.SIZE; //same, down acc. to middle

    }
    public void getDirection1(){
        //   *
        //   *
        // * *
        //4 blocks
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;           //middle block

        tempB[1].x = b[0].x;
        tempB[1].y = b[0].y - Block.SIZE; //go up 1 block acc. middle block

        tempB[2].x = b[0].x;
        tempB[2].y = b[0].y + Block.SIZE; //go down 1 block

        tempB[3].x = b[0].x - Block.SIZE; //go right
        tempB[3].y = b[0].y + Block.SIZE; //same, down acc. to middle

        updateXY(1);
    }
    public void getDirection2(){
        // *
        // * "*" *
        //
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;           //middle block

        tempB[1].x = b[0].x + Block.SIZE;
        tempB[1].y = b[0].y;

        tempB[2].x = b[0].x - Block.SIZE;
        tempB[2].y = b[0].y;

        tempB[3].x = b[0].x - Block.SIZE;
        tempB[3].y = b[0].y - Block.SIZE;

        updateXY(2);
    }
    public void getDirection3(){
        //   * *
        //   *              //middle
        //   *
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;           //middle block

        tempB[1].x = b[0].x;
        tempB[1].y = b[0].y + Block.SIZE;

        tempB[2].x = b[0].x;
        tempB[2].y = b[0].y - Block.SIZE;

        tempB[3].x = b[0].x + Block.SIZE;
        tempB[3].y = b[0].y - Block.SIZE;

        updateXY(3);
    }
    public void getDirection4(){
        //
        // * "*" *             //middle
        //       *
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;           //middle block

        tempB[1].x = b[0].x - Block.SIZE;
        tempB[1].y = b[0].y;

        tempB[2].x = b[0].x + Block.SIZE;
        tempB[2].y = b[0].y;

        tempB[3].x = b[0].x + Block.SIZE;
        tempB[3].y = b[0].y + Block.SIZE;

        updateXY(4);
    }
}