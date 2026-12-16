// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types.Type;

public interface Optimistic
{
    int getProgramPoint();
    
    Optimistic setProgramPoint(final int programPoint);
    
    boolean canBeOptimistic();
    
    Type getMostOptimisticType();
    
    Type getMostPessimisticType();
    
    Optimistic setType(final Type type);
}
