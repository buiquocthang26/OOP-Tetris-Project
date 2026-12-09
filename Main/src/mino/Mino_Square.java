package mino;

import java.awt.*;

public class Mino_Square extends Mino {
    public Mino_Square(){
        create(Color.MAGENTA);           //calling from Mino.java
    }
    public void setXY(int x, int y){
        // *              //b[1]
        // *              //b[0]            //middle block
        // * *            //b[2] b[3]

        //4 blocks
        b[0].x = x;
        b[0].y = y;           //middle block

        b[1].x = b[0].x + Block.SIZE;
        b[1].y = b[0].y; //go up 1 block acc. middle block

        b[2].x = b[0].x;
        b[2].y = b[0].y + Block.SIZE; //go down 1 block

        b[3].x = b[0].x + Block.SIZE; //go right
        b[3].y = b[0].y + Block.SIZE; //same, down acc. to middle

    }
}