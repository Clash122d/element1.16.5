// 
// Decompiled by Procyon v0.6.0
// 

package net.sf.cglib.transform.impl;

import org.objectweb.asm.Type;

public interface InterceptFieldFilter
{
    boolean acceptRead(final Type p0, final String p1);
    
    boolean acceptWrite(final Type p0, final String p1);
}
