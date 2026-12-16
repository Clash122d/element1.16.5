// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.aopalliance.intercept;

import java.lang.reflect.AccessibleObject;

public interface Joinpoint
{
    Object proceed() throws Throwable;
    
    Object getThis();
    
    AccessibleObject getStaticPart();
}
