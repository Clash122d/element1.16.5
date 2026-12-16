// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.random.jdk8;

import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Random;
import kotlin.Metadata;
import kotlin.random.AbstractPlatformRandom;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\rH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010" }, d2 = { "Lkotlin/random/jdk8/PlatformThreadLocalRandom;", "Lkotlin/random/AbstractPlatformRandom;", "<init>", "()V", "impl", "Ljava/util/Random;", "getImpl", "()Ljava/util/Random;", "nextInt", "", "from", "until", "nextLong", "", "nextDouble", "", "kotlin-stdlib-jdk8" })
public final class PlatformThreadLocalRandom extends AbstractPlatformRandom
{
    @NotNull
    @Override
    public java.util.Random getImpl() {
        final ThreadLocalRandom current = ThreadLocalRandom.current();
        Intrinsics.checkNotNullExpressionValue(current, "current(...)");
        return current;
    }
    
    @Override
    public int nextInt(final int from, final int until) {
        return ThreadLocalRandom.current().nextInt(from, until);
    }
    
    @Override
    public long nextLong(final long until) {
        return ThreadLocalRandom.current().nextLong(until);
    }
    
    @Override
    public long nextLong(final long from, final long until) {
        return ThreadLocalRandom.current().nextLong(from, until);
    }
    
    @Override
    public double nextDouble(final double until) {
        return ThreadLocalRandom.current().nextDouble(until);
    }
}
