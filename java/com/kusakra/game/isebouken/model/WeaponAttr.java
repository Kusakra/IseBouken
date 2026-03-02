package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author KUSA
 */
@Getter
@Setter
public class WeaponAttr extends EquipAttr {
    int atk;
    int acc;
    float cr;
    float cdr;

    public WeaponAttr(int exp, int atk, int acc, float cr, float cdr) {
        super(exp);
        this.atk = atk;
        this.acc = acc;
        this.cr = cr;
        this.cdr = cdr;
    }
}
