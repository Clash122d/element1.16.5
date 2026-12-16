// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal;

import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import java.time.Instant;
import java.text.NumberFormat;
import java.text.DecimalFormat;
import java.io.File;
import java.util.TimerTask;
import java.util.Timer;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationSerializer;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationFormat;
import java.time.temporal.TemporalUnit;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.TimeUnit;
import kotlin.time.Duration;
import java.util.concurrent.ExecutorService;
import kotlin.text.Regex;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Cache;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { """
                                                   \u0000\u0080\u0001
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\u0019
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0006
                                                   \u0002\u0010\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0010$
                                                   \u0002\b\u0003\u001a<\u0010\u0000\u001a\u00020\u0001"\u0004\b\u0000\u0010\u0002"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u001a\u0019\u0010\r\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001c\u0010\u0013\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u001a\u0012\u0010\u0018\u001a\u00020\u0019*\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b\u001a$\u0010\u001c\u001a\u00020\u0001*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0014\u001a+\u0010\u001c\u001a\u00020\u0001*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010¢\u0006\u0004\b"\u0010#\u001a\u0012\u0010$\u001a\u00020%*\u00020%2\u0006\u0010&\u001a\u00020\u0019\u001a\u0012\u0010\u0018\u001a\u00020\u0019*\u00020'2\u0006\u0010\u0018\u001a\u00020\u0019\u001a
                                                   \u0010\u0018\u001a\u00020\u0019*\u00020(\u001a\u0014\u0010\u0018\u001a\u00020\u0019*\u00020)2\b\b\u0002\u0010*\u001a\u00020+\u001a\u0012\u0010,\u001a\u00020\u0014*\u00020)2\u0006\u0010-\u001a\u00020)\u001a
                                                   \u0010.\u001a\u00020\u0007*\u00020\u0014\u001aP\u00102\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H403"\u0004\b\u0000\u0010\u0002"\u0004\b\u0001\u0010\u0003"\u0004\b\u0002\u00104*\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u0003032\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H40\u0006"\u0015\u0010\b\u001a\u00020	*\u00020
                                                   8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f"\u0015\u0010/\u001a\u00020\u0007*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00066""" }, d2 = { "invalidateIf", "", "K", "V", "Lru/elementcraft/commons/__libraries__/com/github/benmanes/caffeine/cache/Cache;", "predicate", "Lkotlin/Function2;", "", "supportedChars", "", "Lkotlin/text/Regex;", "getSupportedChars", "(Lkotlin/text/Regex;)[C", "awaitTermination", "Ljava/util/concurrent/ExecutorService;", "duration", "Lkotlin/time/Duration;", "awaitTermination-HG0u8IE", "(Ljava/util/concurrent/ExecutorService;J)V", "truncate", "Ljava/time/Duration;", "unit", "Ljava/time/temporal/ChronoUnit;", "avoidZero", "format", "", "durationFormat", "Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/format/DurationFormat;", "schedule", "Ljava/util/Timer;", "task", "Ljava/util/TimerTask;", "delay", "period", "schedule-VTINZ0E", "(Ljava/util/Timer;Ljava/util/TimerTask;JJ)V", "child", "Ljava/io/File;", "childName", "", "", "Ljava/time/Instant;", "formatter", "Ljava/time/format/DateTimeFormatter;", "timeUntil", "otherInstant", "isPositive", "isZero", "isZero-LRDsOJo", "(J)Z", "mapNotNullValues", "", "R", "transform", "universal" })
@SourceDebugExtension({ """
                        SMAP
                        Extensions.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 Extensions.kt
                        ru/elementcraft/commons/universal/ExtensionsKt
                        + 2 ArraysJVM.kt
                        kotlin/collections/ArraysKt__ArraysJVMKt
                        + 3 Maps.kt
                        kotlin/collections/MapsKt__MapsKt
                        + 4 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,95:1
                        37#2:96
                        36#2,3:97
                        503#3,7:100
                        462#3:107
                        412#3:108
                        1246#4,4:109
                        *S KotlinDebug
                        *F
                        + 1 Extensions.kt
                        ru/elementcraft/commons/universal/ExtensionsKt
                        *L
                        32#1:96
                        32#1:97,3
                        90#1:100,7
                        91#1:107
                        91#1:108
                        91#1:109,4
                        *E
                        """ })
public final class ExtensionsKt
{
    public static final <K, V> void invalidateIf(@NotNull final Cache<K, V> $this$invalidateIf, @NotNull final Function2<? super K, ? super V, Boolean> predicate) {
        Intrinsics.checkNotNullParameter($this$invalidateIf, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        final ConcurrentMap<K, V> map = $this$invalidateIf.asMap();
        Intrinsics.checkNotNullExpressionValue(map, "asMap(...)");
        final Iterator iterator = map.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry entry = iterator.next();
            if (predicate.invoke(entry.getKey(), entry.getValue())) {
                iterator.remove();
            }
        }
    }
    
    @NotNull
    public static final char[] getSupportedChars(@NotNull final Regex $this$supportedChars) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Lkotlin/ranges/CharRange;
        //     9: dup            
        //    10: iconst_0       
        //    11: ldc             65535
        //    13: invokespecial   kotlin/ranges/CharRange.<init>:(CC)V
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    22: aload_0         /* $this$supportedChars */
        //    23: invokedynamic   BootstrapMethod #0, invoke:(Lkotlin/text/Regex;)Lkotlin/jvm/functions/Function1;
        //    28: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    31: invokestatic    kotlin/sequences/SequencesKt.toHashSet:(Lkotlin/sequences/Sequence;)Ljava/util/HashSet;
        //    34: checkcast       Ljava/util/Collection;
        //    37: astore_1       
        //    38: nop            
        //    39: iconst_0       
        //    40: istore_2        /* $i$f$toTypedArray */
        //    41: aload_1         /* $this$toTypedArray$iv */
        //    42: astore_3        /* thisCollection$iv */
        //    43: aload_3         /* thisCollection$iv */
        //    44: iconst_0       
        //    45: anewarray       Ljava/lang/Character;
        //    48: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    53: checkcast       [Ljava/lang/Character;
        //    56: invokestatic    kotlin/collections/ArraysKt.toCharArray:([Ljava/lang/Character;)[C
        //    59: areturn        
        //    MethodParameters:
        //  Name                  Flags  
        //  --------------------  -----
        //  $this$supportedChars  
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final void awaitTermination-HG0u8IE(@NotNull final ExecutorService $this$awaitTermination, final long duration) {
        Intrinsics.checkNotNullParameter($this$awaitTermination, "$this$awaitTermination");
        $this$awaitTermination.awaitTermination(Duration.getInWholeSeconds-impl(duration), TimeUnit.SECONDS);
    }
    
    @NotNull
    public static final java.time.Duration truncate(@NotNull final java.time.Duration $this$truncate, @NotNull final ChronoUnit unit, final boolean avoidZero) {
        Intrinsics.checkNotNullParameter($this$truncate, "<this>");
        Intrinsics.checkNotNullParameter(unit, "unit");
        final java.time.Duration duration = $this$truncate.truncatedTo(unit);
        if (avoidZero && duration.compareTo(unit.getDuration()) < 0) {
            final java.time.Duration plus = duration.plus(unit.getDuration());
            Intrinsics.checkNotNullExpressionValue(plus, "plus(...)");
            return plus;
        }
        Intrinsics.checkNotNull(duration);
        return duration;
    }
    
    @NotNull
    public static final String format(@NotNull final java.time.Duration $this$format, @NotNull final DurationFormat durationFormat) {
        Intrinsics.checkNotNullParameter($this$format, "<this>");
        Intrinsics.checkNotNullParameter(durationFormat, "durationFormat");
        final String serialize = DurationSerializer.serialize($this$format, durationFormat);
        Intrinsics.checkNotNullExpressionValue(serialize, "serialize(...)");
        return serialize;
    }
    
    public static final void schedule(@NotNull final Timer $this$schedule, @NotNull final TimerTask task, @NotNull final java.time.Duration delay, @NotNull final java.time.Duration period) {
        Intrinsics.checkNotNullParameter($this$schedule, "<this>");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(delay, "delay");
        Intrinsics.checkNotNullParameter(period, "period");
        $this$schedule.schedule(task, delay.toMillis(), period.toMillis());
    }
    
    public static final void schedule-VTINZ0E(@NotNull final Timer $this$schedule, @NotNull final TimerTask task, final long delay, final long period) {
        Intrinsics.checkNotNullParameter($this$schedule, "$this$schedule");
        Intrinsics.checkNotNullParameter(task, "task");
        final java.time.Duration ofSeconds = java.time.Duration.ofSeconds(Duration.getInWholeSeconds-impl(delay), Duration.getNanosecondsComponent-impl(delay));
        Intrinsics.checkNotNullExpressionValue(ofSeconds, "toComponents-impl(...)");
        final java.time.Duration ofSeconds2 = java.time.Duration.ofSeconds(Duration.getInWholeSeconds-impl(period), Duration.getNanosecondsComponent-impl(period));
        Intrinsics.checkNotNullExpressionValue(ofSeconds2, "toComponents-impl(...)");
        schedule($this$schedule, task, ofSeconds, ofSeconds2);
    }
    
    @NotNull
    public static final File child(@NotNull final File $this$child, @NotNull final String childName) {
        Intrinsics.checkNotNullParameter($this$child, "<this>");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return new File($this$child, childName);
    }
    
    @NotNull
    public static final String format(final double $this$format, @NotNull final String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        final String format2 = new DecimalFormat(format).format($this$format);
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        return StringsKt__StringsJVMKt.replace$default(format2, ",", ".", false, 4, null);
    }
    
    @NotNull
    public static final String format(@NotNull final Number $this$format) {
        Intrinsics.checkNotNullParameter($this$format, "<this>");
        final String format = NumberFormat.getNumberInstance().format($this$format);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
    
    @NotNull
    public static final String format(@NotNull final Instant $this$format, @NotNull final DateTimeFormatter formatter) {
        Intrinsics.checkNotNullParameter($this$format, "<this>");
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        final String format = formatter.format($this$format);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
    
    @NotNull
    public static final java.time.Duration timeUntil(@NotNull final Instant $this$timeUntil, @NotNull final Instant otherInstant) {
        Intrinsics.checkNotNullParameter($this$timeUntil, "<this>");
        Intrinsics.checkNotNullParameter(otherInstant, "otherInstant");
        final java.time.Duration ofMillis = java.time.Duration.ofMillis(otherInstant.toEpochMilli() - $this$timeUntil.toEpochMilli());
        Intrinsics.checkNotNullExpressionValue(ofMillis, "ofMillis(...)");
        return ofMillis;
    }
    
    public static final boolean isPositive(@NotNull final java.time.Duration $this$isPositive) {
        Intrinsics.checkNotNullParameter($this$isPositive, "<this>");
        return !$this$isPositive.isZero() && !$this$isPositive.isNegative();
    }
    
    public static final boolean isZero-LRDsOJo(final long $this$isZero) {
        return Duration.getInWholeMilliseconds-impl($this$isZero) == 0L;
    }
    
    @NotNull
    public static final <K, V, R> Map<K, R> mapNotNullValues(@NotNull final Map<K, ? extends V> $this$mapNotNullValues, @NotNull final Function2<? super K, ? super V, ? extends R> transform) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* transform */
        //     7: ldc_w           "transform"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_0         /* $this$mapNotNullValues */
        //    14: astore_2       
        //    15: nop            
        //    16: iconst_0       
        //    17: istore_3        /* $i$f$filterValues */
        //    18: new             Ljava/util/LinkedHashMap;
        //    21: dup            
        //    22: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    25: astore          result$iv
        //    27: aload_2         /* $this$filterValues$iv */
        //    28: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    33: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    38: astore          5
        //    40: aload           5
        //    42: invokeinterface java/util/Iterator.hasNext:()Z
        //    47: ifeq            110
        //    50: aload           5
        //    52: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    57: checkcast       Ljava/util/Map$Entry;
        //    60: astore          entry$iv
        //    62: aload           entry$iv
        //    64: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //    69: astore          it
        //    71: iconst_0       
        //    72: istore          $i$a$-filterValues-ExtensionsKt$mapNotNullValues$1
        //    74: aload           it
        //    76: ifnull          83
        //    79: iconst_1       
        //    80: goto            84
        //    83: iconst_0       
        //    84: ifeq            40
        //    87: aload           result$iv
        //    89: aload           entry$iv
        //    91: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    96: aload           entry$iv
        //    98: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   103: invokevirtual   java/util/LinkedHashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   106: pop            
        //   107: goto            40
        //   110: aload           result$iv
        //   112: checkcast       Ljava/util/Map;
        //   115: astore_2        /* $this$filterValues$iv */
        //   116: nop            
        //   117: iconst_0       
        //   118: istore_3        /* $i$f$mapValues */
        //   119: aload_2         /* $this$mapValues$iv */
        //   120: astore          4
        //   122: new             Ljava/util/LinkedHashMap;
        //   125: dup            
        //   126: aload_2         /* $this$mapValues$iv */
        //   127: invokeinterface java/util/Map.size:()I
        //   132: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //   135: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   138: checkcast       Ljava/util/Map;
        //   141: astore          destination$iv$iv
        //   143: iconst_0       
        //   144: istore          $i$f$mapValuesTo
        //   146: aload           $this$mapValuesTo$iv$iv
        //   148: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   153: checkcast       Ljava/lang/Iterable;
        //   156: astore          $this$associateByTo$iv$iv$iv
        //   158: iconst_0       
        //   159: istore          $i$f$associateByTo
        //   161: aload           $this$associateByTo$iv$iv$iv
        //   163: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   168: astore          9
        //   170: aload           9
        //   172: invokeinterface java/util/Iterator.hasNext:()Z
        //   177: ifeq            268
        //   180: aload           9
        //   182: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   187: astore          element$iv$iv$iv
        //   189: aload           destination$iv$iv
        //   191: aload           element$iv$iv$iv
        //   193: checkcast       Ljava/util/Map$Entry;
        //   196: astore          11
        //   198: astore          12
        //   200: iconst_0       
        //   201: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv
        //   203: aload           it$iv$iv
        //   205: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   210: aload           12
        //   212: swap           
        //   213: aload           element$iv$iv$iv
        //   215: checkcast       Ljava/util/Map$Entry;
        //   218: astore          14
        //   220: astore          17
        //   222: astore          16
        //   224: iconst_0       
        //   225: istore          $i$a$-mapValues-ExtensionsKt$mapNotNullValues$2
        //   227: aload_1         /* transform */
        //   228: aload           it
        //   230: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   235: aload           it
        //   237: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   242: dup            
        //   243: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   246: invokeinterface kotlin/jvm/functions/Function2.invoke:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   251: astore          18
        //   253: aload           16
        //   255: aload           17
        //   257: aload           18
        //   259: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   264: pop            
        //   265: goto            170
        //   268: aload           destination$iv$iv
        //   270: nop            
        //   271: nop            
        //   272: areturn        
        //    Signature:
        //  <K:Ljava/lang/Object;V:Ljava/lang/Object;R:Ljava/lang/Object;>(Ljava/util/Map<TK;+TV;>;Lkotlin/jvm/functions/Function2<-TK;-TV;+TR;>;)Ljava/util/Map<TK;TR;>;
        //    MethodParameters:
        //  Name                    Flags  
        //  ----------------------  -----
        //  $this$mapNotNullValues  
        //  transform               
        //    StackMapTable: 00 06 FF 00 28 00 06 07 00 48 07 00 86 07 00 48 01 07 01 A3 07 00 76 00 00 FE 00 2A 07 00 46 07 00 04 01 40 01 F8 00 19 FF 00 3B 00 0A 07 00 48 07 00 86 07 00 48 01 07 00 48 07 00 48 01 07 00 A1 01 07 00 76 00 00 FB 00 61
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final boolean _get_supportedChars_$lambda$0(final Regex $this_supportedChars, final char it) {
        return $this_supportedChars.matches(String.valueOf(it));
    }
}
