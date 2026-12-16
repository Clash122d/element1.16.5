// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class TypeDeserializer$$Lambda$2 implements Function0
{
    private final TypeDeserializer arg$0;
    private final ProtoBuf.Type arg$1;
    
    public TypeDeserializer$$Lambda$2(final TypeDeserializer arg$0, final ProtoBuf.Type arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return simpleType$lambda$3(this.arg$0, this.arg$1);
    }
}
