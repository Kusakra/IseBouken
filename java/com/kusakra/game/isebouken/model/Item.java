package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author KUSA
 */
@Getter
@Setter
public class Item {
    int coin;
    int diamond;
    int materialA;
    int materialB;
    int materialC;

    Item(){
        this(0, 0, 0, 0, 0);
    }

    Item(int coin, int diamond, int materialA, int materialB, int materialC) {
        this.coin = coin;
        this.diamond = diamond;
        this.materialA = materialA;
        this.materialB = materialB;
        this.materialC = materialC;
    }

    public void setItem(int coin, int diamond, int materialA, int materialB, int materialC) {
        this.coin = coin;
        this.diamond = diamond;
        this.materialA = materialA;
        this.materialB = materialB;
        this.materialC = materialC;
    }

    public boolean hasMat(int materialA, int materialB, int materialC) {
        return (this.materialA >= materialA && this.materialB >= materialB && this.materialC >= materialC);
    }
}
