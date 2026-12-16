// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

import java.util.Map;
import java.util.Iterator;
import java.util.AbstractMap;
import java.util.ArrayList;

public class JSONObject extends JSONValue
{
    private final ArrayList<AbstractMap.SimpleImmutableEntry<String, JSONValue>> members;
    
    JSONObject() {
        this.members = new ArrayList<AbstractMap.SimpleImmutableEntry<String, JSONValue>>();
    }
    
    void addMember(final String key, final JSONValue value) {
        this.members.add(new AbstractMap.SimpleImmutableEntry<String, JSONValue>(key, value));
    }
    
    @Override
    public void addTo(final JSONTarget<?> jsonTarget) {
        jsonTarget.startObject();
        for (final AbstractMap.SimpleImmutableEntry simpleImmutableEntry : this.members) {
            jsonTarget.member((String)simpleImmutableEntry.getKey());
            ((JSONValue)simpleImmutableEntry.getValue()).addTo(jsonTarget);
        }
        jsonTarget.endObject();
    }
    
    public Map.Entry<String, JSONValue>[] getMembers() {
        return this.members.toArray(new Map.Entry[0]);
    }
    
    public JSONValue getFirst(final String s) {
        for (final AbstractMap.SimpleImmutableEntry simpleImmutableEntry : this.members) {
            if (s.equals(simpleImmutableEntry.getKey())) {
                return (JSONValue)simpleImmutableEntry.getValue();
            }
        }
        return null;
    }
}
