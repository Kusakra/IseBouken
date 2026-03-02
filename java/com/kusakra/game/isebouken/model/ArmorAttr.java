package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author KUSA
 */
@Getter
@Setter
public class ArmorAttr extends EquipAttr {
    int hp;
    int def;
    int pr;
    int mr;
    int fr;
    int eva;

    public ArmorAttr(int exp, int hp, int def, int pr, int mr, int fr, int eva) {
        super(exp);
        this.hp = hp;
        this.def = def;
        this.pr = pr;
        this.mr = mr;
        this.fr = fr;
        this.eva = eva;
    }
}
