// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.random;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Random;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\b\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/random/FallbackThreadLocalRandom;", "Lxyz/jpenilla/announcerplus/lib/kotlin/random/AbstractPlatformRandom;", "()V", "impl", "Ljava/util/Random;", "getImpl", "()Ljava/util/Random;", "implStorage", "xyz/jpenilla/announcerplus/lib/kotlin/random/FallbackThreadLocalRandom$implStorage$1", "Lxyz/jpenilla/announcerplus/lib/kotlin/random/FallbackThreadLocalRandom$implStorage$1;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public final class FallbackThreadLocalRandom extends AbstractPlatformRandom
{
    @NotNull
    private final FallbackThreadLocalRandom$implStorage.FallbackThreadLocalRandom$implStorage$1 implStorage;
    
    public FallbackThreadLocalRandom() {
        this.implStorage = new FallbackThreadLocalRandom$implStorage.FallbackThreadLocalRandom$implStorage$1();
    }
    
    @NotNull
    @Override
    public java.util.Random getImpl() {
        final Object value = this.implStorage.get();
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        return (java.util.Random)value;
    }
}
