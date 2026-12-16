// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.itemsadder.Main;
import org.bukkit.inventory.EquipmentSlot;

public enum eQ
{
    HEAD("head", 1), 
    CHEST("chest", 2), 
    LEGS("legs", 3), 
    FEET("feet", 4), 
    MAINHAND("mainhand", 5), 
    OFFHAND("offhand", 6);
    
    private final String name;
    private final int numVal;
    
    private eQ(final String name2, final int numVal) {
        this.name = name2;
        this.numVal = numVal;
    }
    
    public int gZ() {
        return this.numVal;
    }
    
    public static eQ bf(final String s) {
        final String lowerCase = s.toLowerCase();
        switch (lowerCase) {
            case "head": {
                return eQ.HEAD;
            }
            case "chest": {
                return eQ.CHEST;
            }
            case "legs": {
                return eQ.LEGS;
            }
            case "feet": {
                return eQ.FEET;
            }
            case "mainhand": {
                return eQ.MAINHAND;
            }
            case "offhand": {
                return eQ.OFFHAND;
            }
            default: {
                return null;
            }
        }
    }
    
    public static EquipmentSlot bg(final String s) {
        final String lowerCase = s.toLowerCase();
        switch (lowerCase) {
            case "head": {
                return EquipmentSlot.HEAD;
            }
            case "chest": {
                return EquipmentSlot.CHEST;
            }
            case "legs": {
                return EquipmentSlot.LEGS;
            }
            case "feet": {
                return EquipmentSlot.FEET;
            }
            case "mainhand": {
                return EquipmentSlot.HAND;
            }
            case "offhand": {
                return EquipmentSlot.OFF_HAND;
            }
            default: {
                return null;
            }
        }
    }
    
    public String ha() {
        return this.name;
    }
    
    public String hb() {
        switch (eM.va[this.ordinal()]) {
            case 1: {
                return Main.Ax.dR("attribute-when-on-head");
            }
            case 2: {
                return Main.Ax.dR("attribute-when-on-body");
            }
            case 3: {
                return Main.Ax.dR("attribute-when-on-legs");
            }
            case 4: {
                return Main.Ax.dR("attribute-when-on-feet");
            }
            case 5: {
                return Main.Ax.dR("attribute-when-in-main-hand");
            }
            case 6: {
                return Main.Ax.dR("attribute-when-in-off-hand");
            }
            default: {
                return null;
            }
        }
    }
}
