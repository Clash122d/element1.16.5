// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

class DeserializedMemberScope$NoReorderImplementation$$Lambda$7 implements Function0
{
    private final DeserializedMemberScope.NoReorderImplementation arg$0;
    
    public DeserializedMemberScope$NoReorderImplementation$$Lambda$7(final DeserializedMemberScope.NoReorderImplementation arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return propertiesByName_delegate$lambda$10(this.arg$0);
    }
}
