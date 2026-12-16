// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KMutableProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KCallable;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KMutableProperty0;

public abstract class MutablePropertyReference0 extends MutablePropertyReference implements KMutableProperty0
{
    public MutablePropertyReference0() {
    }
    
    @SinceKotlin(version = "1.1")
    public MutablePropertyReference0(final Object receiver) {
        super(receiver);
    }
    
    @SinceKotlin(version = "1.4")
    public MutablePropertyReference0(final Object receiver, final Class owner, final String name, final String signature, final int flags) {
        super(receiver, owner, name, signature, flags);
    }
    
    @Override
    protected KCallable computeReflected() {
        return Reflection.mutableProperty0(this);
    }
    
    @Override
    public Object invoke() {
        return this.get();
    }
    
    @Override
    public KProperty0.Getter getGetter() {
        return ((KMutableProperty0)this.getReflected()).getGetter();
    }
    
    @Override
    public KMutableProperty0.Setter getSetter() {
        return ((KMutableProperty0)this.getReflected()).getSetter();
    }
    
    @SinceKotlin(version = "1.1")
    @Override
    public Object getDelegate() {
        return ((KMutableProperty0)this.getReflected()).getDelegate();
    }
}
