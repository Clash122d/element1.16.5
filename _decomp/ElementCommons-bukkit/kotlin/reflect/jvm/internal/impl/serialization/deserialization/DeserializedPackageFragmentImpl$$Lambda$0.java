// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.jvm.functions.Function1;

class DeserializedPackageFragmentImpl$$Lambda$0 implements Function1
{
    private final DeserializedPackageFragmentImpl arg$0;
    
    public DeserializedPackageFragmentImpl$$Lambda$0(final DeserializedPackageFragmentImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return classDataFinder$lambda$0(this.arg$0, (ClassId)o);
    }
}
