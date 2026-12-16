// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class LazyJavaTypeParameterResolver$$Lambda$0 implements Function1
{
    private final LazyJavaTypeParameterResolver arg$0;
    
    public LazyJavaTypeParameterResolver$$Lambda$0(final LazyJavaTypeParameterResolver arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return resolve$lambda$1(this.arg$0, (JavaTypeParameter)o);
    }
}
