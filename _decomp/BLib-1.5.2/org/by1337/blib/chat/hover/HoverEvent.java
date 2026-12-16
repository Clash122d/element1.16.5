// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat.hover;

@Deprecated(since = "1.0.7", forRemoval = true)
public class HoverEvent
{
    private HoverEventContents contents;
    
    public HoverEvent(final HoverEventContents contents) {
        this.contents = contents;
    }
    
    @Override
    public String toString() {
        return "\"hoverEvent\":{\"action\":\"" + this.contents.getType().name().toLowerCase() + "\"," + String.valueOf(this.contents);
    }
    
    public String toSource() {
        return String.format(".hoverEvent(new HoverEvent(%s))", this.contents.toSource());
    }
    
    public HoverEvent setContents(final HoverEventContents contents) {
        this.contents = contents;
        return this;
    }
}
