// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

class DeserializedMemberScope$$Lambda$0 implements Function0
{
    private final Function0 arg$0;
    
    public DeserializedMemberScope$$Lambda$0(final Function0 arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return classNames_delegate$lambda$0(this.arg$0);
    }
}
