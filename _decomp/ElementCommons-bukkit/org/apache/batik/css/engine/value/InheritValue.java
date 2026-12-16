// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.css.engine.value;

public class InheritValue extends AbstractValue
{
    public static final InheritValue INSTANCE;
    
    protected InheritValue() {
    }
    
    @Override
    public String getCssText() {
        return "inherit";
    }
    
    @Override
    public short getCssValueType() {
        return 0;
    }
    
    @Override
    public String toString() {
        return this.getCssText();
    }
    
    static {
        INSTANCE = new InheritValue();
    }
}
