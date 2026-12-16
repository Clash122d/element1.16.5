// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.time.jdk8;

import kotlin.internal.InlineOnly;
import kotlin.time.ExperimentalTime;
import kotlin.WasExperimental;
import kotlin.SinceKotlin;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.jvm.internal.Intrinsics;
import java.time.Duration;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b¢\u0006\u0002\u0010\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0002*\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "toKotlinDuration", "Lkotlin/time/Duration;", "Ljava/time/Duration;", "(Ljava/time/Duration;)J", "toJavaDuration", "toJavaDuration-LRDsOJo", "(J)Ljava/time/Duration;", "kotlin-stdlib-jdk8" }, pn = "kotlin.time")
@JvmName(name = "DurationConversionsJDK8Kt")
@SourceDebugExtension({ "SMAP\nDurationConversions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n+ 2 Duration.kt\nkotlin/time/Duration\n*L\n1#1,35:1\n549#2:36\n*S KotlinDebug\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n*L\n35#1:36\n*E\n" })
public final class DurationConversionsJDK8Kt
{
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    @InlineOnly
    private static final long toKotlinDuration(final Duration $this$toKotlinDuration) {
        Intrinsics.checkNotNullParameter($this$toKotlinDuration, "<this>");
        return kotlin.time.Duration.plus-LRDsOJo(DurationKt.toDuration($this$toKotlinDuration.getSeconds(), DurationUnit.SECONDS), DurationKt.toDuration($this$toKotlinDuration.getNano(), DurationUnit.NANOSECONDS));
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
        //     2: lload_0         /* $this$toJavaDuration_u2dLRDsOJo */
        //     3: invokestatic    kotlin/time/Duration.getInWholeSeconds-impl:(J)J
        //     6: lload_0         /* $this$toJavaDuration_u2dLRDsOJo */
        //     7: invokestatic    kotlin/time/Duration.getNanosecondsComponent-impl:(J)I
        //    10: istore_3       
        //    11: lstore          seconds
        //    13: iconst_0       
        //    14: istore          $i$a$-toComponents-impl-DurationConversionsJDK8Kt$toJavaDuration$1
        //    16: lload           seconds
        //    18: iload_3         /* nanoseconds */
        //    19: i2l            
        //    20: invokestatic    java/time/Duration.ofSeconds:(JJ)Ljava/time/Duration;
        //    23: nop            
        //    24: dup            
        //    25: ldc             "toComponents-impl(...)"
        //    27: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    30: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
