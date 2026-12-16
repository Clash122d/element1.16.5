// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

import java.util.Iterator;
import java.util.ArrayList;

public class JSONArray extends JSONValue
{
    private final ArrayList<JSONValue> elements;
    
    JSONArray() {
        this.elements = new ArrayList<JSONValue>();
    }
    
    void addElement(final JSONValue e) {
        this.elements.add(e);
    }
    
    @Override
    public void addTo(final JSONTarget<?> jsonTarget) {
        jsonTarget.startArray();
        final Iterator<JSONValue> iterator = this.elements.iterator();
        while (iterator.hasNext()) {
            iterator.next().addTo(jsonTarget);
        }
        jsonTarget.endArray();
    }
    
    public JSONValue[] getArray() {
        return this.elements.toArray(new JSONValue[0]);
    }
}
