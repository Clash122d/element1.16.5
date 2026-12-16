// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.shared;

public enum Types
{
    SWEAR("SWEAR"), 
    IP_DNS("IP_DNS"), 
    IP_SWEAR("IP_SWEAR"), 
    FONT("FONT"), 
    URL("URL"), 
    NOTYPE("NOTYPE");
    
    public String id;
    
    private Types(final String id) {
        this.id = id;
    }
}
