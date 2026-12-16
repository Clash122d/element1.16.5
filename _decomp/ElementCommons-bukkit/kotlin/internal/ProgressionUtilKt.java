// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.internal;

import kotlin.PublishedApi;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a \u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002\u001a \u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002\u001a \u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0001\u001a \u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0001¨\u0006\u000b" }, d2 = { "mod", "", "a", "b", "", "differenceModulo", "c", "getProgressionLastElement", "start", "end", "step", "kotlin-stdlib" })
public final class ProgressionUtilKt
{
    private static final int mod(final int a, final int b) {
        final int mod = a % b;
        return (mod >= 0) ? mod : (mod + b);
    }
    
    private static final long mod(final long a, final long b) {
        final long mod = a % b;
        return (mod >= 0L) ? mod : (mod + b);
    }
    
    private static final int differenceModulo(final int a, final int b, final int c) {
        return mod(mod(a, c) - mod(b, c), c);
    }
    
    private static final long differenceModulo(final long a, final long b, final long c) {
        return mod(mod(a, c) - mod(b, c), c);
    }
    
    @PublishedApi
    public static final int getProgressionLastElement(final int start, final int end, final int step) {
        int n;
        if (step > 0) {
            n = ((start >= end) ? end : (end - differenceModulo(end, start, step)));
        }
        else {
            if (step >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            n = ((start <= end) ? end : (end + differenceModulo(start, end, -step)));
        }
        return n;
    }
    
    @PublishedApi
    public static final long getProgressionLastElement(final long start, final long end, final long step) {
        long n;
        if (step > 0L) {
            n = ((start >= end) ? end : (end - differenceModulo(end, start, step)));
        }
        else {
            if (step >= 0L) {
                throw new IllegalArgumentException("Step is zero.");
            }
            n = ((start <= end) ? end : (end + differenceModulo(start, end, -step)));
        }
        return n;
    }
}
