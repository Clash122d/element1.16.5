// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

public interface Assignment<D extends Expression>
{
    D getAssignmentDest();
    
    Expression getAssignmentSource();
    
    Node setAssignmentDest(final D n);
}
