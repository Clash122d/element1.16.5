// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

class DeserializedMemberScope$OptimizedImplementation$$Lambda$3 implements Function0
{
    private final DeserializedMemberScope.OptimizedImplementation arg$0;
    private final DeserializedMemberScope arg$1;
    
    public DeserializedMemberScope$OptimizedImplementation$$Lambda$3(final DeserializedMemberScope.OptimizedImplementation arg$0, final DeserializedMemberScope arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return functionNames_delegate$lambda$8(this.arg$0, this.arg$1);
    }
}
