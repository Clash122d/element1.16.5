// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Attributes;

public enum AttSlot
{
    Main_hand("mainhand"), 
    Off_hand("offhand"), 
    Head("head"), 
    Chest("chest"), 
    Legs("legs"), 
    Feet("feet");
    
    private String name;
    
    private AttSlot(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public static AttSlot get(final String code) {
        for (final AttSlot e : values()) {
            if (code.equalsIgnoreCase(e.name)) {
                return e;
            }
        }
        return null;
    }
}
