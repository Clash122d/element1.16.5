// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat;

import com.google.gson.internal.LinkedTreeMap;

@Deprecated(since = "1.0.7", forRemoval = true)
public class ClickEvent
{
    private ClickEventType type;
    private String value;
    
    public ClickEvent(final ClickEventType type, final String value) {
        this.type = type;
        this.value = value;
    }
    
    @Override
    public String toString() {
        return "\"clickEvent\":{\"action\":\"" + this.type.name().toLowerCase() + "\",\"value\":\"" + this.value + "\"}";
    }
    
    public ClickEvent setType(final ClickEventType type) {
        this.type = type;
        return this;
    }
    
    public ClickEvent setValue(final String value) {
        this.value = value;
        return this;
    }
    
    public String toSource() {
        return String.format(".clickEvent(new ClickEvent(ClickEventType.%s, \"%s\"))", this.type.name().toUpperCase(), this.value);
    }
    
    public static ClickEvent parse(final LinkedTreeMap<?, ?> linkedTreeMap) {
        return new ClickEvent(ClickEventType.valueOf(((String)linkedTreeMap.get((Object)"action")).toUpperCase()), (String)linkedTreeMap.get((Object)"value"));
    }
}
