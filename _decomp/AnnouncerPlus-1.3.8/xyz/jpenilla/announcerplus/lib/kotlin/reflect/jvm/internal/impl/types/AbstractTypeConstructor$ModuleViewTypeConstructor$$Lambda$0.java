// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class AbstractTypeConstructor$ModuleViewTypeConstructor$$Lambda$0 implements Function0
{
    private final AbstractTypeConstructor.ModuleViewTypeConstructor arg$0;
    private final AbstractTypeConstructor arg$1;
    
    public AbstractTypeConstructor$ModuleViewTypeConstructor$$Lambda$0(final AbstractTypeConstructor.ModuleViewTypeConstructor arg$0, final AbstractTypeConstructor arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return refinedSupertypes_delegate$lambda$0(this.arg$0, this.arg$1);
    }
}
