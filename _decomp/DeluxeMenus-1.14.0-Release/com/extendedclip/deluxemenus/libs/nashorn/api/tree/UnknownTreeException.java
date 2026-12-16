// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public class UnknownTreeException extends RuntimeException
{
    private static final long serialVersionUID = 1L;
    private final transient Tree tree;
    private final transient Object parameter;
    
    public UnknownTreeException(final Tree t, final Object p) {
        super("Unknown tree: " + t);
        this.tree = t;
        this.parameter = p;
    }
    
    public Tree getUnknownTree() {
        return this.tree;
    }
    
    public Object getArgument() {
        return this.parameter;
    }
}
