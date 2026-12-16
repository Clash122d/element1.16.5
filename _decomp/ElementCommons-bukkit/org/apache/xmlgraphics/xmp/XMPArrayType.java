// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

public final class XMPArrayType
{
    public static final XMPArrayType BAG;
    public static final XMPArrayType SEQ;
    public static final XMPArrayType ALT;
    private String name;
    
    private XMPArrayType(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    @Override
    public String toString() {
        return "rdf:" + this.name;
    }
    
    static {
        BAG = new XMPArrayType("Bag");
        SEQ = new XMPArrayType("Seq");
        ALT = new XMPArrayType("Alt");
    }
}
