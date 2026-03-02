package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author KUSA
 */
@Getter
@Setter
public class EquipAttr {
    int exp;
    EquipAttr(int exp) {
        this.exp = exp;
    }
}
