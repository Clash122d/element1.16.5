// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class CompositeAnnotations$$Lambda$1 implements Function1
{
    public static final CompositeAnnotations$$Lambda$1 INSTANCE;
    
    public CompositeAnnotations$$Lambda$1() {
    }
    
    static {
        INSTANCE = new CompositeAnnotations$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return iterator$lambda$4((Annotations)o);
    }
}
