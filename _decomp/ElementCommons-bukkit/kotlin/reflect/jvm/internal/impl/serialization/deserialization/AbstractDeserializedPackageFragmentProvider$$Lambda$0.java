// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.functions.Function1;

class AbstractDeserializedPackageFragmentProvider$$Lambda$0 implements Function1
{
    private final AbstractDeserializedPackageFragmentProvider arg$0;
    
    public AbstractDeserializedPackageFragmentProvider$$Lambda$0(final AbstractDeserializedPackageFragmentProvider arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return fragments$lambda$1(this.arg$0, (FqName)o);
    }
}
