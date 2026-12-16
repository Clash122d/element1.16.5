// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.xml.stream;

public interface AttributeIterator
{
    Attribute next();
    
    boolean hasNext();
    
    Attribute peek();
    
    void skip();
}
