// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat.hover;

import com.google.gson.internal.LinkedTreeMap;

@Deprecated(since = "1.0.7", forRemoval = true)
public class HoverEventContentsString implements HoverEventContents
{
    private String contents;
    
    public HoverEventContentsString(final String contents) {
        this.contents = contents;
    }
    
    public HoverEventContentsString setContents(final String contents) {
        this.contents = contents;
        return this;
    }
    
    @Override
    public String toString() {
        return String.format("\"contents\": \"%s\"", this.contents);
    }
    
    @Override
    public HoverEventType getType() {
        return HoverEventType.SHOW_TEXT;
    }
    
    @Override
    public String toSource() {
        return String.format("new HoverEventContentsString(\"%s\")", this.contents);
    }
    
    public static HoverEventContentsString parse(final LinkedTreeMap<Object, Object> linkedTreeMap) {
        return new HoverEventContentsString((String)linkedTreeMap.get((Object)"contents"));
    }
}
