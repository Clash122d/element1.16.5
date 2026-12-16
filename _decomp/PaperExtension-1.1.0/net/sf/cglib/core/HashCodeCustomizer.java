// 
// Decompiled by Procyon v0.6.0
// 

package net.sf.cglib.core;

import org.objectweb.asm.Type;

public interface HashCodeCustomizer extends KeyFactoryCustomizer
{
    boolean customize(final CodeEmitter p0, final Type p1);
}
