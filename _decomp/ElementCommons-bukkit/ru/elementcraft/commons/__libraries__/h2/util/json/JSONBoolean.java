// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

public class JSONBoolean extends JSONValue
{
    public static final JSONBoolean FALSE;
    public static final JSONBoolean TRUE;
    private final boolean value;
    
    private JSONBoolean(final boolean value) {
        this.value = value;
    }
    
    @Override
    public void addTo(final JSONTarget<?> jsonTarget) {
        if (this.value) {
            jsonTarget.valueTrue();
        }
        else {
            jsonTarget.valueFalse();
        }
    }
    
    public boolean getBoolean() {
        return this.value;
    }
    
    static {
        FALSE = new JSONBoolean(false);
        TRUE = new JSONBoolean(true);
    }
}
