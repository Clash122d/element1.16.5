// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public final class TypeDeserializerKt
{
    @NotNull
    private static final FqName EXPERIMENTAL_CONTINUATION_FQ_NAME;
    
    static {
        EXPERIMENTAL_CONTINUATION_FQ_NAME = new FqName("xyz.jpenilla.announcerplus.lib.kotlin.coroutines.experimental.Continuation");
    }
}
