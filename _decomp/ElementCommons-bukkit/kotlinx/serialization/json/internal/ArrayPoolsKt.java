// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Result;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002" }, d2 = { "MAX_CHARS_IN_POOL", "", "kotlinx-serialization-json" })
public final class ArrayPoolsKt
{
    private static final int MAX_CHARS_IN_POOL;
    
    static {
        Object o;
        try {
            final Result.Companion companion = Result.Companion;
            final int n = 0;
            final String property = System.getProperty("kotlinx.serialization.json.pool.size");
            Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
            o = Result.constructor-impl(StringsKt__StringNumberConversionsKt.toIntOrNull(property));
        }
        catch (final Throwable exception) {
            final Result.Companion companion2 = Result.Companion;
            o = Result.constructor-impl(ResultKt.createFailure(exception));
        }
        final Object arg0 = o;
        final Integer n2 = (Integer)(Result.isFailure-impl(arg0) ? null : arg0);
        MAX_CHARS_IN_POOL = ((n2 != null) ? n2 : 2097152);
    }
}
