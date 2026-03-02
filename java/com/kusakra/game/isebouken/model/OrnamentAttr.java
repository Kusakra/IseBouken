package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author KUSA
 */
@Getter
@Setter
public class OrnamentAttr extends EquipAttr {
    int hp;
    int eva;
    float cr;
    float cdr;

    public OrnamentAttr(int exp, int hp, int eva, float cr, float cdr) {
        super(exp);
        this.hp = hp;
        this.eva = eva;
        this.cr = cr;
        this.cdr = cdr;
    }
}
