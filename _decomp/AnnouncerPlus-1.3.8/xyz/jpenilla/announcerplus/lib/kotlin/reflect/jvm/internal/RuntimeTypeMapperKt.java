// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005" }, d2 = { "signature", "", "Ljava/lang/reflect/Method;", "getSignature", "(Ljava/lang/reflect/Method;)Ljava/lang/String;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
public final class RuntimeTypeMapperKt
{
    private static final String getSignature(final Method $this$signature) {
        final StringBuilder append = new StringBuilder().append($this$signature.getName());
        final Class<?>[] parameterTypes = $this$signature.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        final StringBuilder append2 = append.append(ArraysKt___ArraysKt.joinToString$default(parameterTypes, "", "(", ")", 0, null, RuntimeTypeMapperKt$$Lambda$0.INSTANCE, 24, null));
        final Class<?> returnType = $this$signature.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return append2.append(ReflectClassUtilKt.getDesc(returnType)).toString();
    }
    
    private static final CharSequence _get_signature_$lambda$0(final Class it) {
        Intrinsics.checkNotNull(it);
        return ReflectClassUtilKt.getDesc(it);
    }
}
