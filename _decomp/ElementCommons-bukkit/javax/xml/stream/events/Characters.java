// 
// Decompiled by Procyon v0.6.0
// 

package javax.xml.stream.events;

public interface Characters extends XMLEvent
{
    String getData();
    
    boolean isCData();
    
    boolean isIgnorableWhiteSpace();
    
    boolean isWhiteSpace();
}
