// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class TypeDeserializer$$Lambda$4 implements Function1
{
    public static final TypeDeserializer$$Lambda$4 INSTANCE;
    
    public TypeDeserializer$$Lambda$4() {
    }
    
    static {
        INSTANCE = new TypeDeserializer$$Lambda$4();
    }
    
    @Override
    public Object invoke(final Object o) {
        return typeConstructor$notFoundClass$lambda$9((ProtoBuf.Type)o);
    }
}
