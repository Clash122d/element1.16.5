// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.aopalliance.intercept;

import java.lang.reflect.AccessibleObject;

public interface Joinpoint
{
    Object proceed() throws Throwable;
    
    Object getThis();
    
    AccessibleObject getStaticPart();
}
