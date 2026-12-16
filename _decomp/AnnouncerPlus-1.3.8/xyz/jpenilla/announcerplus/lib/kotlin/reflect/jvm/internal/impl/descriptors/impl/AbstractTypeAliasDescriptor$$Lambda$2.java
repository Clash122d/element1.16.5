// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class AbstractTypeAliasDescriptor$$Lambda$2 implements Function1
{
    private final AbstractTypeAliasDescriptor arg$0;
    
    public AbstractTypeAliasDescriptor$$Lambda$2(final AbstractTypeAliasDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return computeDefaultType$lambda$4(this.arg$0, (KotlinTypeRefiner)o);
    }
}
