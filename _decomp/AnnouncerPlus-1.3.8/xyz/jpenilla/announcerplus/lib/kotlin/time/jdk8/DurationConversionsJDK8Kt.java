// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.time.jdk8;

import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.time.ExperimentalTime;
import xyz.jpenilla.announcerplus.lib.kotlin.WasExperimental;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.time.DurationKt;
import xyz.jpenilla.announcerplus.lib.kotlin.time.DurationUnit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.time.Duration;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u00f8\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0002*\u00020\u0001H\u0087\b¢\u0006\u0002\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0007" }, d2 = { "toJavaDuration", "Ljava/time/Duration;", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/Duration;", "toJavaDuration-LRDsOJo", "(J)Ljava/time/Duration;", "toKotlinDuration", "(Ljava/time/Duration;)J", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib-jdk8" }, pn = "xyz.jpenilla.announcerplus.lib.kotlin.time")
@JvmName(name = "DurationConversionsJDK8Kt")
@SourceDebugExtension({ "SMAP\nDurationConversions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n+ 2 Duration.kt\nkotlin/time/Duration\n*L\n1#1,35:1\n731#2,2:36\n*S KotlinDebug\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n*L\n35#1:36,2\n*E\n" })
public final class DurationConversionsJDK8Kt
{
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    @InlineOnly
    private static final long toKotlinDuration(final Duration $this$toKotlinDuration) {
        Intrinsics.checkNotNullParameter($this$toKotlinDuration, "<this>");
        return xyz.jpenilla.announcerplus.lib.kotlin.time.Duration.plus-LRDsOJo(DurationKt.toDuration($this$toKotlinDuration.getSeconds(), DurationUnit.SECONDS), DurationKt.toDuration($this$toKotlinDuration.getNano(), DurationUnit.NANOSECONDS));
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    @InlineOnly
    private static final Duration toJavaDuration-LRDsOJo(final long $this$toJavaDuration_u2dLRDsOJo) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_2        /* $i$f$toComponents-impl */
        //     2: nop            
        //     3: lload_0         /* $this$toJavaDuration_u2dLRDsOJo */
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/time/Duration.getInWholeSeconds-impl:(J)J
        //     7: lload_0         /* $this$toJavaDuration_u2dLRDsOJo */
        //     8: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/time/Duration.getNanosecondsComponent-impl:(J)I
        //    11: istore_3       
        //    12: lstore          seconds
        //    14: iconst_0       
        //    15: istore          $i$a$-toComponents-impl-DurationConversionsJDK8Kt$toJavaDuration$1
        //    17: lload           seconds
        //    19: iload_3         /* nanoseconds */
        //    20: i2l            
        //    21: invokestatic    java/time/Duration.ofSeconds:(JJ)Ljava/time/Duration;
        //    24: nop            
        //    25: dup            
        //    26: ldc             "toComponents-impl(...)"
        //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    31: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
