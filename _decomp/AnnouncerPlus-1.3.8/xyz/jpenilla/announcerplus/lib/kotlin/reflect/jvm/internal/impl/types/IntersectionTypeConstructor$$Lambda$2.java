// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class IntersectionTypeConstructor$$Lambda$2 implements Function1
{
    private final IntersectionTypeConstructor arg$0;
    
    public IntersectionTypeConstructor$$Lambda$2(final IntersectionTypeConstructor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return createType$lambda$4(this.arg$0, (KotlinTypeRefiner)o);
    }
}
