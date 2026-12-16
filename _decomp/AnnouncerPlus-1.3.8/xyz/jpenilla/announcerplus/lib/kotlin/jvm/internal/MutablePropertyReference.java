// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KMutableProperty;

public abstract class MutablePropertyReference extends PropertyReference implements KMutableProperty
{
    public MutablePropertyReference() {
    }
    
    @SinceKotlin(version = "1.1")
    public MutablePropertyReference(final Object receiver) {
        super(receiver);
    }
    
    @SinceKotlin(version = "1.4")
    public MutablePropertyReference(final Object receiver, final Class owner, final String name, final String signature, final int flags) {
        super(receiver, owner, name, signature, flags);
    }
}
