// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;

public class MutablePropertyReference1Impl extends MutablePropertyReference1
{
    public MutablePropertyReference1Impl(final KDeclarationContainer owner, final String name, final String signature) {
        super(MutablePropertyReference1Impl.NO_RECEIVER, ((ClassBasedDeclarationContainer)owner).getJClass(), name, signature, (owner instanceof KClass) ? 0 : 1);
    }
    
    @SinceKotlin(version = "1.4")
    public MutablePropertyReference1Impl(final Class owner, final String name, final String signature, final int flags) {
        super(MutablePropertyReference1Impl.NO_RECEIVER, owner, name, signature, flags);
    }
    
    @SinceKotlin(version = "1.4")
    public MutablePropertyReference1Impl(final Object receiver, final Class owner, final String name, final String signature, final int flags) {
        super(receiver, owner, name, signature, flags);
    }
    
    @Override
    public Object get(final Object receiver) {
        return this.getGetter().call(receiver);
    }
    
    @Override
    public void set(final Object receiver, final Object value) {
        this.getSetter().call(receiver, value);
    }
}
