// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

public abstract class JSONValue
{
    JSONValue() {
    }
    
    public abstract void addTo(final JSONTarget<?> p0);
    
    @Override
    public final String toString() {
        final JSONStringTarget jsonStringTarget = new JSONStringTarget();
        this.addTo(jsonStringTarget);
        return jsonStringTarget.getResult();
    }
}
