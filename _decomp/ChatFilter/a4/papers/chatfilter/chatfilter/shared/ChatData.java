// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.shared;

public class ChatData
{
    private String string;
    private Long lo;
    
    public ChatData(final String string, final long lo) {
        this.string = string;
        this.lo = lo;
    }
    
    public String getString() {
        return this.string;
    }
    
    public long getLong() {
        return this.lo;
    }
}
