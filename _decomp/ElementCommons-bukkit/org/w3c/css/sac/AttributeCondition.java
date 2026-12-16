// 
// Decompiled by Procyon v0.6.0
// 

package org.w3c.css.sac;

public interface AttributeCondition extends Condition
{
    String getNamespaceURI();
    
    String getLocalName();
    
    boolean getSpecified();
    
    String getValue();
}
