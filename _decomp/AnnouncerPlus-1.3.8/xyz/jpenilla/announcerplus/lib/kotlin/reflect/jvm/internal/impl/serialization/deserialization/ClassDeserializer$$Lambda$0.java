// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class ClassDeserializer$$Lambda$0 implements Function1
{
    private final ClassDeserializer arg$0;
    
    public ClassDeserializer$$Lambda$0(final ClassDeserializer arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return classes$lambda$0(this.arg$0, (ClassDeserializer.ClassKey)o);
    }
}
