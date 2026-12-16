// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

public class JSONString extends JSONValue
{
    private final String value;
    
    JSONString(final String value) {
        this.value = value;
    }
    
    @Override
    public void addTo(final JSONTarget<?> jsonTarget) {
        jsonTarget.valueString(this.value);
    }
    
    public String getString() {
        return this.value;
    }
}
