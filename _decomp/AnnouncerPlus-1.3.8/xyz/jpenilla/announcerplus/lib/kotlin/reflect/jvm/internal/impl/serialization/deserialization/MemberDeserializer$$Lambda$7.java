// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class MemberDeserializer$$Lambda$7 implements Function0
{
    private final MemberDeserializer arg$0;
    private final ProtoBuf.Property arg$1;
    private final DeserializedPropertyDescriptor arg$2;
    
    public MemberDeserializer$$Lambda$7(final MemberDeserializer arg$0, final ProtoBuf.Property arg$2, final DeserializedPropertyDescriptor arg$3) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
    }
    
    @Override
    public Object invoke() {
        return loadProperty$lambda$5$lambda$4(this.arg$0, this.arg$1, this.arg$2);
    }
}
