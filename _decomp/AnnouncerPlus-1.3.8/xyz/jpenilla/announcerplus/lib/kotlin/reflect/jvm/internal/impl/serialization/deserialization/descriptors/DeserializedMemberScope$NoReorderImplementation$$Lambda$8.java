// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class DeserializedMemberScope$NoReorderImplementation$$Lambda$8 implements Function0
{
    private final DeserializedMemberScope.NoReorderImplementation arg$0;
    private final DeserializedMemberScope arg$1;
    
    public DeserializedMemberScope$NoReorderImplementation$$Lambda$8(final DeserializedMemberScope.NoReorderImplementation arg$0, final DeserializedMemberScope arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return functionNames_delegate$lambda$12(this.arg$0, this.arg$1);
    }
}
