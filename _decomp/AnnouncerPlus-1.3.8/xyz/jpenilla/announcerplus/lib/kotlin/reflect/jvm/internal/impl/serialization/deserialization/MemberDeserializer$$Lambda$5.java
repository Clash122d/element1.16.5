// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class MemberDeserializer$$Lambda$5 implements Function0
{
    private final MemberDeserializer arg$0;
    private final ProtoContainer arg$1;
    private final MessageLite arg$2;
    private final AnnotatedCallableKind arg$3;
    private final int arg$4;
    private final ProtoBuf.ValueParameter arg$5;
    
    public MemberDeserializer$$Lambda$5(final MemberDeserializer arg$0, final ProtoContainer arg$2, final MessageLite arg$3, final AnnotatedCallableKind arg$4, final int arg$5, final ProtoBuf.ValueParameter arg$6) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
        this.arg$3 = arg$4;
        this.arg$4 = arg$5;
        this.arg$5 = arg$6;
    }
    
    @Override
    public Object invoke() {
        return valueParameters$lambda$18$lambda$16(this.arg$0, this.arg$1, this.arg$2, this.arg$3, this.arg$4, this.arg$5);
    }
}
