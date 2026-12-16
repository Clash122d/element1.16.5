// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;

class AbstractTypeAliasDescriptor$$Lambda$0 implements Function0
{
    private final AbstractTypeAliasDescriptor arg$0;
    
    public AbstractTypeAliasDescriptor$$Lambda$0(final AbstractTypeAliasDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return constructors_delegate$lambda$0(this.arg$0);
    }
}
