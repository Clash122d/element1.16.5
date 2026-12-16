// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class DeserializedMemberScope$NoReorderImplementation$$Lambda$6 implements Function0
{
    private final DeserializedMemberScope.NoReorderImplementation arg$0;
    
    public DeserializedMemberScope$NoReorderImplementation$$Lambda$6(final DeserializedMemberScope.NoReorderImplementation arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return functionsByName_delegate$lambda$8(this.arg$0);
    }
}
