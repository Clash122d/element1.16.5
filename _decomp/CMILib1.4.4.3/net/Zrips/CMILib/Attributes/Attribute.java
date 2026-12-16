// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Attributes;

public class Attribute
{
    private AttributeType type;
    private AttSlot slot;
    private double mod;
    private int operation;
    
    @Deprecated
    public Attribute(final AttributeType type, final AttSlot slot, final double mod) {
        this(type, slot, mod, 0);
    }
    
    public Attribute(final AttributeType type, final AttSlot slot, final double mod, final int operation) {
        this.slot = null;
        this.type = type;
        this.slot = slot;
        this.mod = mod;
        this.operation = operation;
    }
    
    public AttributeType getType() {
        return this.type;
    }
    
    public void setType(final AttributeType type) {
        this.type = type;
    }
    
    public AttSlot getSlot() {
        return this.slot;
    }
    
    public void setSlot(final AttSlot slot) {
        this.slot = slot;
    }
    
    public double getMod() {
        return this.mod;
    }
    
    public void setMod(final double mod) {
        this.mod = mod;
    }
    
    public int getOperation() {
        return this.operation;
    }
    
    public void setOperation(final int operation) {
        this.operation = operation;
    }
}
