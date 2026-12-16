// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class ReflectJavaClass$$Lambda$2 implements Function1
{
    private final ReflectJavaClass arg$0;
    
    public ReflectJavaClass$$Lambda$2(final ReflectJavaClass arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return _get_methods_$lambda$7(this.arg$0, (Method)o);
    }
}
