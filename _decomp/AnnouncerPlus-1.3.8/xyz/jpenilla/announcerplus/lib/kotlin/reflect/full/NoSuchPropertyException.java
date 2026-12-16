// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.full;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00060\u0002j\u0002`\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/NoSuchPropertyException;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Exception;", "Ljava/lang/Exception;", "cause", "<init>", "(Ljava/lang/Exception;)V", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SinceKotlin(version = "1.1")
public final class NoSuchPropertyException extends Exception
{
    public NoSuchPropertyException(@Nullable final Exception cause) {
        super(cause);
    }
    
    public NoSuchPropertyException() {
        this(null, 1, null);
    }
}
