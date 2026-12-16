// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

public class JSONNull extends JSONValue
{
    public static final JSONNull NULL;
    
    private JSONNull() {
    }
    
    @Override
    public void addTo(final JSONTarget<?> jsonTarget) {
        jsonTarget.valueNull();
    }
    
    static {
        NULL = new JSONNull();
    }
}
