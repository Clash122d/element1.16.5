// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class IntersectionTypeConstructor$$Lambda$0 implements Function1
{
    private final Function1 arg$0;
    
    public IntersectionTypeConstructor$$Lambda$0(final Function1 arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return makeDebugNameForIntersectionType$lambda$3(this.arg$0, (KotlinType)o);
    }
}
