// 
// Decompiled by Procyon v0.6.0
// 

package org.w3c.css.sac;

public interface SiblingSelector extends Selector
{
    public static final short ANY_NODE = 201;
    
    short getNodeType();
    
    Selector getSelector();
    
    SimpleSelector getSiblingSelector();
}
