// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

class DeserializedMemberScope$NoReorderImplementation$$Lambda$4 implements Function0
{
    private final DeserializedMemberScope.NoReorderImplementation arg$0;
    
    public DeserializedMemberScope$NoReorderImplementation$$Lambda$4(final DeserializedMemberScope.NoReorderImplementation arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return allProperties_delegate$lambda$4(this.arg$0);
    }
}
