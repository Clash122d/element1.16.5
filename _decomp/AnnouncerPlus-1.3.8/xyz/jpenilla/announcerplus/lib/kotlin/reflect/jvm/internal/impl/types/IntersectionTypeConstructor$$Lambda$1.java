// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class IntersectionTypeConstructor$$Lambda$1 implements Function1
{
    public static final IntersectionTypeConstructor$$Lambda$1 INSTANCE;
    
    public IntersectionTypeConstructor$$Lambda$1() {
    }
    
    static {
        INSTANCE = new IntersectionTypeConstructor$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return makeDebugNameForIntersectionType$lambda$1((KotlinType)o);
    }
}
