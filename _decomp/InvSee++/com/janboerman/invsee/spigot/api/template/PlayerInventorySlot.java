// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.template;

public enum PlayerInventorySlot
{
    CONTAINER_00, 
    CONTAINER_01, 
    CONTAINER_02, 
    CONTAINER_03, 
    CONTAINER_04, 
    CONTAINER_05, 
    CONTAINER_06, 
    CONTAINER_07, 
    CONTAINER_08, 
    CONTAINER_09, 
    CONTAINER_10, 
    CONTAINER_11, 
    CONTAINER_12, 
    CONTAINER_13, 
    CONTAINER_14, 
    CONTAINER_15, 
    CONTAINER_16, 
    CONTAINER_17, 
    CONTAINER_18, 
    CONTAINER_19, 
    CONTAINER_20, 
    CONTAINER_21, 
    CONTAINER_22, 
    CONTAINER_23, 
    CONTAINER_24, 
    CONTAINER_25, 
    CONTAINER_26, 
    CONTAINER_27, 
    CONTAINER_28, 
    CONTAINER_29, 
    CONTAINER_30, 
    CONTAINER_31, 
    CONTAINER_32, 
    CONTAINER_33, 
    CONTAINER_34, 
    CONTAINER_35, 
    ARMOUR_BOOTS, 
    ARMOUR_LEGGINGS, 
    ARMOUR_CHESTPLATE, 
    ARMOUR_HELMET, 
    OFFHAND, 
    CURSOR, 
    PERSONAL_00, 
    PERSONAL_01, 
    PERSONAL_02, 
    PERSONAL_03, 
    PERSONAL_04, 
    PERSONAL_05, 
    PERSONAL_06, 
    PERSONAL_07, 
    PERSONAL_08;
    
    private static final PlayerInventorySlot[] VALUES;
    
    public boolean isContainer() {
        switch (this.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean isArmour() {
        switch (this.ordinal()) {
            case 36:
            case 37:
            case 38:
            case 39: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean isPersonal() {
        switch (this.ordinal()) {
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean isOffHand() {
        return this == PlayerInventorySlot.OFFHAND;
    }
    
    public boolean isCursor() {
        return this == PlayerInventorySlot.CURSOR;
    }
    
    public int defaultIndex() {
        if (this.isContainer()) {
            return 0 + this.ordinal() - PlayerInventorySlot.CONTAINER_00.ordinal();
        }
        if (this.isArmour()) {
            return 36 + this.ordinal() - PlayerInventorySlot.ARMOUR_BOOTS.ordinal();
        }
        if (this.isOffHand()) {
            return 40;
        }
        if (this.isCursor()) {
            return 41;
        }
        return 45 + this.ordinal() - PlayerInventorySlot.PERSONAL_00.ordinal();
    }
    
    public static PlayerInventorySlot byDefaultIndex(final int index) {
        if (0 <= index && index <= 41) {
            return PlayerInventorySlot.VALUES[index];
        }
        if (45 <= index && index < 54) {
            return PlayerInventorySlot.VALUES[index + PlayerInventorySlot.PERSONAL_00.ordinal() - 45];
        }
        return null;
    }
    
    static {
        VALUES = values();
    }
}
