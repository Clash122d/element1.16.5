// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "ANDROID_DETECTED", "", "getANDROID_DETECTED", "()Z", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class FastServiceLoaderKt
{
    private static final boolean ANDROID_DETECTED;
    
    public static final boolean getANDROID_DETECTED() {
        return FastServiceLoaderKt.ANDROID_DETECTED;
    }
    
    static {
        Object arg0;
        try {
            final Result.Companion companion = Result.Companion;
            final int n = 0;
            arg0 = Result.constructor-impl(Class.forName("android.os.Build"));
        }
        catch (final Throwable exception) {
            final Result.Companion companion2 = Result.Companion;
            arg0 = Result.constructor-impl(ResultKt.createFailure(exception));
        }
        ANDROID_DETECTED = Result.isSuccess-impl(arg0);
    }
}
