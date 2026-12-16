// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.jvm.functions.Function1;

class AbstractTypeAliasDescriptor$$Lambda$1 implements Function1
{
    private final AbstractTypeAliasDescriptor arg$0;
    
    public AbstractTypeAliasDescriptor$$Lambda$1(final AbstractTypeAliasDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return isInner$lambda$2(this.arg$0, (UnwrappedType)o);
    }
}
