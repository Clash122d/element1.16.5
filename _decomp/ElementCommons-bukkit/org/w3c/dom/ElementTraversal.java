// 
// Decompiled by Procyon v0.6.0
// 

package org.w3c.dom;

public interface ElementTraversal
{
    Element getFirstElementChild();
    
    Element getLastElementChild();
    
    Element getPreviousElementSibling();
    
    Element getNextElementSibling();
    
    int getChildElementCount();
}
