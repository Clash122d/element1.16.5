// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class AbstractTypeConstructor$$Lambda$0 implements Function0
{
    private final AbstractTypeConstructor arg$0;
    
    public AbstractTypeConstructor$$Lambda$0(final AbstractTypeConstructor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return supertypes$lambda$0(this.arg$0);
    }
}
