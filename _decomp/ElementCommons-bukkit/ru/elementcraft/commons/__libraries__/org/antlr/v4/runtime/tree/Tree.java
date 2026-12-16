// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree;

public interface Tree
{
    Tree getParent();
    
    Object getPayload();
    
    Tree getChild(final int p0);
    
    int getChildCount();
    
    String toStringTree();
}
