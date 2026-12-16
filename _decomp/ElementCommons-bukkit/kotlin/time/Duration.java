// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.time;

import org.jetbrains.annotations.Nullable;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.ClosedRange;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.WasExperimental;
import kotlin.SinceKotlin;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

@JvmInline
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087@\u0018\u0000 \u0089\u00012\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0089\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u0018\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u0018\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b%\u0010&J\u0018\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020'H\u0086\u0002¢\u0006\u0004\b%\u0010(J\u0018\u0010)\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b*\u0010&J\u0018\u0010)\u001a\u00020\u00002\u0006\u0010$\u001a\u00020'H\u0086\u0002¢\u0006\u0004\b*\u0010(J\u0018\u0010)\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0013H\u0000¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\r¢\u0006\u0004\b2\u0010\u000fJ\r\u00103\u001a\u00020\r¢\u0006\u0004\b4\u0010\u000fJ\r\u00105\u001a\u00020\r¢\u0006\u0004\b6\u0010\u000fJ\r\u00107\u001a\u00020\r¢\u0006\u0004\b8\u0010\u000fJ\u0018\u0010;\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b<\u0010=J\u009d\u0001\u0010>\u001a\u0002H?\"\u0004\b\u0000\u0010?2u\u0010@\u001aq\u0012\u0013\u0012\u00110\u0003¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(D\u0012\u0013\u0012\u00110\t¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(E\u0012\u0013\u0012\u00110\t¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(F\u0012\u0013\u0012\u00110\t¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110\t¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(H\u0012\u0004\u0012\u0002H?0AH\u0086\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\bI\u0010JJ\u0088\u0001\u0010>\u001a\u0002H?\"\u0004\b\u0000\u0010?2`\u0010@\u001a\\\u0012\u0013\u0012\u00110\u0003¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(E\u0012\u0013\u0012\u00110\t¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(F\u0012\u0013\u0012\u00110\t¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110\t¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(H\u0012\u0004\u0012\u0002H?0KH\u0086\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\bI\u0010LJs\u0010>\u001a\u0002H?\"\u0004\b\u0000\u0010?2K\u0010@\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(F\u0012\u0013\u0012\u00110\t¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110\t¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(H\u0012\u0004\u0012\u0002H?0MH\u0086\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\bI\u0010NJ^\u0010>\u001a\u0002H?\"\u0004\b\u0000\u0010?26\u0010@\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110\t¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(H\u0012\u0004\u0012\u0002H?0OH\u0086\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\bI\u0010PJ\u0015\u0010^\u001a\u00020'2\u0006\u0010.\u001a\u00020\u0013¢\u0006\u0004\b_\u0010`J\u0015\u0010a\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0013¢\u0006\u0004\bb\u00100J\u0015\u0010c\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0013¢\u0006\u0004\bd\u0010eJ\u000f\u0010t\u001a\u00020uH\u0016¢\u0006\u0004\bv\u0010wJA\u0010x\u001a\u00020y*\u00060zj\u0002`{2\u0006\u0010|\u001a\u00020\t2\u0006\u0010}\u001a\u00020\t2\u0006\u0010~\u001a\u00020\t2\u0006\u0010.\u001a\u00020u2\u0006\u0010\u007f\u001a\u00020\rH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J!\u0010t\u001a\u00020u2\u0006\u0010.\u001a\u00020\u00132\t\b\u0002\u0010\u0082\u0001\u001a\u00020\t¢\u0006\u0005\bv\u0010\u0083\u0001J\u000f\u0010\u0084\u0001\u001a\u00020u¢\u0006\u0005\b\u0085\u0001\u0010wJ\u0015\u0010\u0086\u0001\u001a\u00020\r2\t\u0010\u0019\u001a\u0005\u0018\u00010\u0087\u0001H\u00d6\u0003J\n\u0010\u0088\u0001\u001a\u00020\tH\u00d6\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0015\u0010\b\u001a\u00020\t8\u00c2\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u00109\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b:\u0010\u0005R\u001a\u0010Q\u001a\u00020\t8@X\u0081\u0004¢\u0006\f\u0012\u0004\bR\u0010S\u001a\u0004\bT\u0010\u000bR\u001a\u0010U\u001a\u00020\t8@X\u0081\u0004¢\u0006\f\u0012\u0004\bV\u0010S\u001a\u0004\bW\u0010\u000bR\u001a\u0010X\u001a\u00020\t8@X\u0081\u0004¢\u0006\f\u0012\u0004\bY\u0010S\u001a\u0004\bZ\u0010\u000bR\u001a\u0010[\u001a\u00020\t8@X\u0081\u0004¢\u0006\f\u0012\u0004\b\\\u0010S\u001a\u0004\b]\u0010\u000bR\u0011\u0010f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bg\u0010\u0005R\u0011\u0010h\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bi\u0010\u0005R\u0011\u0010j\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bk\u0010\u0005R\u0011\u0010l\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bm\u0010\u0005R\u0011\u0010n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bo\u0010\u0005R\u0011\u0010p\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bq\u0010\u0005R\u0011\u0010r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bs\u0010\u0005\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u008a\u0001" }, d2 = { "Lkotlin/time/Duration;", "", "rawValue", "", "constructor-impl", "(J)J", "value", "getValue-impl", "unitDiscriminator", "", "getUnitDiscriminator-impl", "(J)I", "isInNanos", "", "isInNanos-impl", "(J)Z", "isInMillis", "isInMillis-impl", "storageUnit", "Lkotlin/time/DurationUnit;", "getStorageUnit-impl", "(J)Lkotlin/time/DurationUnit;", "unaryMinus", "unaryMinus-UwyO8pc", "plus", "other", "plus-LRDsOJo", "(JJ)J", "addValuesMixedRanges", "thisMillis", "otherNanos", "addValuesMixedRanges-UwyO8pc", "(JJJ)J", "minus", "minus-LRDsOJo", "times", "scale", "times-UwyO8pc", "(JI)J", "", "(JD)J", "div", "div-UwyO8pc", "div-LRDsOJo", "(JJ)D", "truncateTo", "unit", "truncateTo-UwyO8pc$kotlin_stdlib", "(JLkotlin/time/DurationUnit;)J", "isNegative", "isNegative-impl", "isPositive", "isPositive-impl", "isInfinite", "isInfinite-impl", "isFinite", "isFinite-impl", "absoluteValue", "getAbsoluteValue-UwyO8pc", "compareTo", "compareTo-LRDsOJo", "(JJ)I", "toComponents", "T", "action", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "days", "hours", "minutes", "seconds", "nanoseconds", "toComponents-impl", "(JLkotlin/jvm/functions/Function5;)Ljava/lang/Object;", "Lkotlin/Function4;", "(JLkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "Lkotlin/Function3;", "(JLkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "Lkotlin/Function2;", "(JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "hoursComponent", "getHoursComponent$annotations", "()V", "getHoursComponent-impl", "minutesComponent", "getMinutesComponent$annotations", "getMinutesComponent-impl", "secondsComponent", "getSecondsComponent$annotations", "getSecondsComponent-impl", "nanosecondsComponent", "getNanosecondsComponent$annotations", "getNanosecondsComponent-impl", "toDouble", "toDouble-impl", "(JLkotlin/time/DurationUnit;)D", "toLong", "toLong-impl", "toInt", "toInt-impl", "(JLkotlin/time/DurationUnit;)I", "inWholeDays", "getInWholeDays-impl", "inWholeHours", "getInWholeHours-impl", "inWholeMinutes", "getInWholeMinutes-impl", "inWholeSeconds", "getInWholeSeconds-impl", "inWholeMilliseconds", "getInWholeMilliseconds-impl", "inWholeMicroseconds", "getInWholeMicroseconds-impl", "inWholeNanoseconds", "getInWholeNanoseconds-impl", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "appendFractional", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", "appendFractional-impl", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "decimals", "(JLkotlin/time/DurationUnit;I)Ljava/lang/String;", "toIsoString", "toIsoString-impl", "equals", "", "hashCode", "Companion", "kotlin-stdlib" })
@SinceKotlin(version = "1.6")
@WasExperimental(markerClass = { ExperimentalTime.class })
@SourceDebugExtension({ "SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1059:1\n38#1:1060\n38#1:1061\n38#1:1062\n38#1:1063\n38#1:1064\n501#1:1065\n518#1:1073\n170#2,6:1066\n1#3:1072\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n*L\n39#1:1060\n40#1:1061\n275#1:1062\n295#1:1063\n479#1:1064\n728#1:1065\n819#1:1073\n770#1:1066,6\n*E\n" })
public final class Duration implements Comparable<Duration>
{
    @NotNull
    public static final Companion Companion;
    private final long rawValue = rawValue;
    private static final long ZERO;
    private static final long INFINITE;
    private static final long NEG_INFINITE;
    
    private static final long getValue-impl(final long arg0) {
        return arg0 >> 1;
    }
    
    private static final int getUnitDiscriminator-impl(final long arg0) {
        final int n = 0;
        return (int)arg0 & 0x1;
    }
    
    private static final boolean isInNanos-impl(final long arg0) {
        final int n = 0;
        return ((int)arg0 & 0x1) == 0x0;
    }
    
    private static final boolean isInMillis-impl(final long arg0) {
        final int n = 0;
        return ((int)arg0 & 0x1) == 0x1;
    }
    
    private static final DurationUnit getStorageUnit-impl(final long arg0) {
        return isInNanos-impl(arg0) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }
    
    public static final long unaryMinus-UwyO8pc(final long arg0) {
        final long normalValue = -getValue-impl(arg0);
        final int n = 0;
        return DurationKt.access$durationOf(normalValue, (int)arg0 & 0x1);
    }
    
    public static final long plus-LRDsOJo(final long arg0, final long other) {
        if (isInfinite-impl(arg0)) {
            if (isFinite-impl(other) || (arg0 ^ other) >= 0L) {
                return arg0;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        else {
            if (isInfinite-impl(other)) {
                return other;
            }
            int n = 0;
            final int n2 = (int)arg0 & 0x1;
            n = 0;
            long n3;
            if (n2 == ((int)other & 0x1)) {
                final long result = getValue-impl(arg0) + getValue-impl(other);
                n3 = (isInNanos-impl(arg0) ? DurationKt.access$durationOfNanosNormalized(result) : DurationKt.access$durationOfMillisNormalized(result));
            }
            else {
                n3 = (isInMillis-impl(arg0) ? addValuesMixedRanges-UwyO8pc(arg0, getValue-impl(arg0), getValue-impl(other)) : addValuesMixedRanges-UwyO8pc(arg0, getValue-impl(other), getValue-impl(arg0)));
            }
            return n3;
        }
    }
    
    private static final long addValuesMixedRanges-UwyO8pc(final long arg0, final long thisMillis, final long otherNanos) {
        final long otherMillis = DurationKt.access$nanosToMillis(otherNanos);
        final long resultMillis = thisMillis + otherMillis;
        long n;
        if (-4611686018426L <= resultMillis && resultMillis < 4611686018427L) {
            final long otherNanoRemainder = otherNanos - DurationKt.access$millisToNanos(otherMillis);
            n = DurationKt.access$durationOfNanos(DurationKt.access$millisToNanos(resultMillis) + otherNanoRemainder);
        }
        else {
            n = DurationKt.access$durationOfMillis(RangesKt___RangesKt.coerceIn(resultMillis, -4611686018427387903L, 4611686018427387903L));
        }
        return n;
    }
    
    public static final long minus-LRDsOJo(final long arg0, final long other) {
        return plus-LRDsOJo(arg0, unaryMinus-UwyO8pc(other));
    }
    
    public static final long times-UwyO8pc(final long arg0, final int scale) {
        if (isInfinite-impl(arg0)) {
            if (scale == 0) {
                throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
            }
            return (scale > 0) ? arg0 : unaryMinus-UwyO8pc(arg0);
        }
        else {
            if (scale == 0) {
                return Duration.ZERO;
            }
            final long value = getValue-impl(arg0);
            final long result = value * scale;
            long n;
            if (isInNanos-impl(arg0)) {
                if (-2147483647L <= value && value < 2147483648L) {
                    n = DurationKt.access$durationOfNanos(result);
                }
                else if (result / scale == value) {
                    n = DurationKt.access$durationOfNanosNormalized(result);
                }
                else {
                    final long millis = DurationKt.access$nanosToMillis(value);
                    final long remNanos = value - DurationKt.access$millisToNanos(millis);
                    final long resultMillis = millis * scale;
                    final long totalMillis = resultMillis + DurationKt.access$nanosToMillis(remNanos * scale);
                    n = ((resultMillis / scale == millis && (totalMillis ^ resultMillis) >= 0L) ? DurationKt.access$durationOfMillis(RangesKt___RangesKt.coerceIn(totalMillis, new LongRange(-4611686018427387903L, 4611686018427387903L))) : ((MathKt__MathJVMKt.getSign(value) * MathKt__MathJVMKt.getSign(scale) > 0) ? Duration.INFINITE : Duration.NEG_INFINITE));
                }
            }
            else {
                n = ((result / scale == value) ? DurationKt.access$durationOfMillis(RangesKt___RangesKt.coerceIn(result, new LongRange(-4611686018427387903L, 4611686018427387903L))) : ((MathKt__MathJVMKt.getSign(value) * MathKt__MathJVMKt.getSign(scale) > 0) ? Duration.INFINITE : Duration.NEG_INFINITE));
            }
            return n;
        }
    }
    
    public static final long times-UwyO8pc(final long arg0, final double scale) {
        final int intScale = MathKt__MathJVMKt.roundToInt(scale);
        if (intScale == scale) {
            return times-UwyO8pc(arg0, intScale);
        }
        final DurationUnit unit = getStorageUnit-impl(arg0);
        final double result = toDouble-impl(arg0, unit) * scale;
        return DurationKt.toDuration(result, unit);
    }
    
    public static final long div-UwyO8pc(final long arg0, final int scale) {
        if (scale == 0) {
            long n;
            if (isPositive-impl(arg0)) {
                n = Duration.INFINITE;
            }
            else {
                if (!isNegative-impl(arg0)) {
                    throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
                }
                n = Duration.NEG_INFINITE;
            }
            return n;
        }
        if (isInNanos-impl(arg0)) {
            return DurationKt.access$durationOfNanos(getValue-impl(arg0) / scale);
        }
        if (isInfinite-impl(arg0)) {
            return times-UwyO8pc(arg0, MathKt__MathJVMKt.getSign(scale));
        }
        final long result = getValue-impl(arg0) / scale;
        if (-4611686018426L <= result && result < 4611686018427L) {
            final long rem = DurationKt.access$millisToNanos(getValue-impl(arg0) - result * scale) / scale;
            return DurationKt.access$durationOfNanos(DurationKt.access$millisToNanos(result) + rem);
        }
        return DurationKt.access$durationOfMillis(result);
    }
    
    public static final long div-UwyO8pc(final long arg0, final double scale) {
        final int intScale = MathKt__MathJVMKt.roundToInt(scale);
        if (intScale == scale && intScale != 0) {
            return div-UwyO8pc(arg0, intScale);
        }
        final DurationUnit unit = getStorageUnit-impl(arg0);
        final double result = toDouble-impl(arg0, unit) / scale;
        return DurationKt.toDuration(result, unit);
    }
    
    public static final double div-LRDsOJo(final long arg0, final long other) {
        final DurationUnit coarserUnit = ComparisonsKt___ComparisonsJvmKt.maxOf(getStorageUnit-impl(arg0), getStorageUnit-impl(other));
        return toDouble-impl(arg0, coarserUnit) / toDouble-impl(other, coarserUnit);
    }
    
    public static final long truncateTo-UwyO8pc$kotlin_stdlib(final long arg0, @NotNull final DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        final DurationUnit storageUnit = getStorageUnit-impl(arg0);
        if (unit.compareTo((DurationUnit)storageUnit) <= 0 || isInfinite-impl(arg0)) {
            return arg0;
        }
        final long scale = DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(1L, unit, storageUnit);
        final long result = getValue-impl(arg0) - getValue-impl(arg0) % scale;
        return DurationKt.toDuration(result, storageUnit);
    }
    
    public static final boolean isNegative-impl(final long arg0) {
        return arg0 < 0L;
    }
    
    public static final boolean isPositive-impl(final long arg0) {
        return arg0 > 0L;
    }
    
    public static final boolean isInfinite-impl(final long arg0) {
        return arg0 == Duration.INFINITE || arg0 == Duration.NEG_INFINITE;
    }
    
    public static final boolean isFinite-impl(final long arg0) {
        return !isInfinite-impl(arg0);
    }
    
    public static final long getAbsoluteValue-UwyO8pc(final long arg0) {
        return isNegative-impl(arg0) ? unaryMinus-UwyO8pc(arg0) : arg0;
    }
    
    public static int compareTo-LRDsOJo(final long arg0, final long other) {
        final long compareBits = arg0 ^ other;
        if (compareBits < 0L || ((int)compareBits & 0x1) == 0x0) {
            return Intrinsics.compare(arg0, other);
        }
        int n = 0;
        final int n2 = (int)arg0 & 0x1;
        n = 0;
        final int r = n2 - ((int)other & 0x1);
        return isNegative-impl(arg0) ? (-r) : r;
    }
    
    public int compareTo-LRDsOJo(final long other) {
        return compareTo-LRDsOJo(this.rawValue, other);
    }
    
    public static final <T> T toComponents-impl(final long arg0, @NotNull final Function5<? super Long, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        final int n = 0;
        return (T)action.invoke(getInWholeDays-impl(arg0), getHoursComponent-impl(arg0), getMinutesComponent-impl(arg0), getSecondsComponent-impl(arg0), getNanosecondsComponent-impl(arg0));
    }
    
    public static final <T> T toComponents-impl(final long arg0, @NotNull final Function4<? super Long, ? super Integer, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        final int n = 0;
        return (T)action.invoke(getInWholeHours-impl(arg0), getMinutesComponent-impl(arg0), getSecondsComponent-impl(arg0), getNanosecondsComponent-impl(arg0));
    }
    
    public static final <T> T toComponents-impl(final long arg0, @NotNull final Function3<? super Long, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        final int n = 0;
        return (T)action.invoke(getInWholeMinutes-impl(arg0), getSecondsComponent-impl(arg0), getNanosecondsComponent-impl(arg0));
    }
    
    public static final <T> T toComponents-impl(final long arg0, @NotNull final Function2<? super Long, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        final int n = 0;
        return (T)action.invoke(getInWholeSeconds-impl(arg0), getNanosecondsComponent-impl(arg0));
    }
    
    public static final int getHoursComponent-impl(final long arg0) {
        return isInfinite-impl(arg0) ? 0 : ((int)(getInWholeHours-impl(arg0) % 24));
    }
    
    public static final int getMinutesComponent-impl(final long arg0) {
        return isInfinite-impl(arg0) ? 0 : ((int)(getInWholeMinutes-impl(arg0) % 60));
    }
    
    public static final int getSecondsComponent-impl(final long arg0) {
        return isInfinite-impl(arg0) ? 0 : ((int)(getInWholeSeconds-impl(arg0) % 60));
    }
    
    public static final int getNanosecondsComponent-impl(final long arg0) {
        return isInfinite-impl(arg0) ? 0 : (isInMillis-impl(arg0) ? ((int)DurationKt.access$millisToNanos(getValue-impl(arg0) % 1000)) : ((int)(getValue-impl(arg0) % 1000000000)));
    }
    
    public static final double toDouble-impl(final long arg0, @NotNull final DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (arg0 == Duration.INFINITE) ? Double.POSITIVE_INFINITY : ((arg0 == Duration.NEG_INFINITE) ? Double.NEGATIVE_INFINITY : DurationUnitKt__DurationUnitJvmKt.convertDurationUnit((double)getValue-impl(arg0), getStorageUnit-impl(arg0), unit));
    }
    
    public static final long toLong-impl(final long arg0, @NotNull final DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (arg0 == Duration.INFINITE) ? Long.MAX_VALUE : ((arg0 == Duration.NEG_INFINITE) ? Long.MIN_VALUE : DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(getValue-impl(arg0), getStorageUnit-impl(arg0), unit));
    }
    
    public static final int toInt-impl(final long arg0, @NotNull final DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (int)RangesKt___RangesKt.coerceIn(toLong-impl(arg0, unit), -2147483648L, 2147483647L);
    }
    
    public static final long getInWholeDays-impl(final long arg0) {
        return toLong-impl(arg0, DurationUnit.DAYS);
    }
    
    public static final long getInWholeHours-impl(final long arg0) {
        return toLong-impl(arg0, DurationUnit.HOURS);
    }
    
    public static final long getInWholeMinutes-impl(final long arg0) {
        return toLong-impl(arg0, DurationUnit.MINUTES);
    }
    
    public static final long getInWholeSeconds-impl(final long arg0) {
        return toLong-impl(arg0, DurationUnit.SECONDS);
    }
    
    public static final long getInWholeMilliseconds-impl(final long arg0) {
        return (isInMillis-impl(arg0) && isFinite-impl(arg0)) ? getValue-impl(arg0) : toLong-impl(arg0, DurationUnit.MILLISECONDS);
    }
    
    public static final long getInWholeMicroseconds-impl(final long arg0) {
        return toLong-impl(arg0, DurationUnit.MICROSECONDS);
    }
    
    public static final long getInWholeNanoseconds-impl(final long arg0) {
        final long value = getValue-impl(arg0);
        return isInNanos-impl(arg0) ? value : ((value > 9223372036854L) ? Long.MAX_VALUE : ((value < -9223372036854L) ? Long.MIN_VALUE : DurationKt.access$millisToNanos(value)));
    }
    
    @NotNull
    public static String toString-impl(final long arg0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: lstore_2       
        //     2: lload_2        
        //     3: lconst_0       
        //     4: lcmp           
        //     5: ifne            14
        //     8: ldc_w           "0s"
        //    11: goto            478
        //    14: lload_2        
        //    15: getstatic       kotlin/time/Duration.INFINITE:J
        //    18: lcmp           
        //    19: ifne            28
        //    22: ldc_w           "Infinity"
        //    25: goto            478
        //    28: lload_2        
        //    29: getstatic       kotlin/time/Duration.NEG_INFINITE:J
        //    32: lcmp           
        //    33: ifne            42
        //    36: ldc_w           "-Infinity"
        //    39: goto            478
        //    42: lload_0         /* arg0 */
        //    43: invokestatic    kotlin/time/Duration.isNegative-impl:(J)Z
        //    46: istore          isNegative
        //    48: new             Ljava/lang/StringBuilder;
        //    51: dup            
        //    52: invokespecial   java/lang/StringBuilder.<init>:()V
        //    55: astore          5
        //    57: aload           5
        //    59: astore          $this$toString_impl_u24lambda_u241
        //    61: iconst_0       
        //    62: istore          $i$a$-buildString-Duration$toString$1
        //    64: iload           isNegative
        //    66: ifeq            77
        //    69: aload           $this$toString_impl_u24lambda_u241
        //    71: bipush          45
        //    73: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    76: pop            
        //    77: lload_0         /* arg0 */
        //    78: invokestatic    kotlin/time/Duration.getAbsoluteValue-UwyO8pc:(J)J
        //    81: lstore          arg0$iv
        //    83: iconst_0       
        //    84: istore          $i$f$toComponents-impl
        //    86: lload           arg0$iv
        //    88: invokestatic    kotlin/time/Duration.getInWholeDays-impl:(J)J
        //    91: lload           arg0$iv
        //    93: invokestatic    kotlin/time/Duration.getHoursComponent-impl:(J)I
        //    96: lload           arg0$iv
        //    98: invokestatic    kotlin/time/Duration.getMinutesComponent-impl:(J)I
        //   101: lload           arg0$iv
        //   103: invokestatic    kotlin/time/Duration.getSecondsComponent-impl:(J)I
        //   106: lload           arg0$iv
        //   108: invokestatic    kotlin/time/Duration.getNanosecondsComponent-impl:(J)I
        //   111: istore          11
        //   113: istore          12
        //   115: istore          13
        //   117: istore          14
        //   119: lstore          days
        //   121: iconst_0       
        //   122: istore          $i$a$-toComponents-impl-Duration$toString$1$1
        //   124: lload           days
        //   126: lconst_0       
        //   127: lcmp           
        //   128: ifeq            135
        //   131: iconst_1       
        //   132: goto            136
        //   135: iconst_0       
        //   136: istore          hasDays
        //   138: iload           hours
        //   140: ifeq            147
        //   143: iconst_1       
        //   144: goto            148
        //   147: iconst_0       
        //   148: istore          hasHours
        //   150: iload           minutes
        //   152: ifeq            159
        //   155: iconst_1       
        //   156: goto            160
        //   159: iconst_0       
        //   160: istore          hasMinutes
        //   162: iload           seconds
        //   164: ifne            172
        //   167: iload           nanoseconds
        //   169: ifeq            176
        //   172: iconst_1       
        //   173: goto            177
        //   176: iconst_0       
        //   177: istore          hasSeconds
        //   179: iconst_0       
        //   180: istore          components
        //   182: iload           hasDays
        //   184: ifeq            203
        //   187: aload           $this$toString_impl_u24lambda_u241
        //   189: lload           days
        //   191: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   194: bipush          100
        //   196: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   199: pop            
        //   200: iinc            components, 1
        //   203: iload           hasHours
        //   205: ifne            223
        //   208: iload           hasDays
        //   210: ifeq            252
        //   213: iload           hasMinutes
        //   215: ifne            223
        //   218: iload           hasSeconds
        //   220: ifeq            252
        //   223: iload           components
        //   225: iinc            components, 1
        //   228: ifle            239
        //   231: aload           $this$toString_impl_u24lambda_u241
        //   233: bipush          32
        //   235: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   238: pop            
        //   239: aload           $this$toString_impl_u24lambda_u241
        //   241: iload           hours
        //   243: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   246: bipush          104
        //   248: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   251: pop            
        //   252: iload           hasMinutes
        //   254: ifne            272
        //   257: iload           hasSeconds
        //   259: ifeq            301
        //   262: iload           hasHours
        //   264: ifne            272
        //   267: iload           hasDays
        //   269: ifeq            301
        //   272: iload           components
        //   274: iinc            components, 1
        //   277: ifle            288
        //   280: aload           $this$toString_impl_u24lambda_u241
        //   282: bipush          32
        //   284: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   287: pop            
        //   288: aload           $this$toString_impl_u24lambda_u241
        //   290: iload           minutes
        //   292: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   295: bipush          109
        //   297: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   300: pop            
        //   301: iload           hasSeconds
        //   303: ifeq            445
        //   306: iload           components
        //   308: iinc            components, 1
        //   311: ifle            322
        //   314: aload           $this$toString_impl_u24lambda_u241
        //   316: bipush          32
        //   318: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   321: pop            
        //   322: nop            
        //   323: iload           seconds
        //   325: ifne            343
        //   328: iload           hasDays
        //   330: ifne            343
        //   333: iload           hasHours
        //   335: ifne            343
        //   338: iload           hasMinutes
        //   340: ifeq            362
        //   343: lload_0         /* arg0 */
        //   344: aload           $this$toString_impl_u24lambda_u241
        //   346: iload           seconds
        //   348: iload           nanoseconds
        //   350: bipush          9
        //   352: ldc_w           "s"
        //   355: iconst_0       
        //   356: invokestatic    kotlin/time/Duration.appendFractional-impl:(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V
        //   359: goto            445
        //   362: iload           nanoseconds
        //   364: ldc_w           1000000
        //   367: if_icmplt       397
        //   370: lload_0         /* arg0 */
        //   371: aload           $this$toString_impl_u24lambda_u241
        //   373: iload           nanoseconds
        //   375: ldc_w           1000000
        //   378: idiv           
        //   379: iload           nanoseconds
        //   381: ldc_w           1000000
        //   384: irem           
        //   385: bipush          6
        //   387: ldc_w           "ms"
        //   390: iconst_0       
        //   391: invokestatic    kotlin/time/Duration.appendFractional-impl:(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V
        //   394: goto            445
        //   397: iload           nanoseconds
        //   399: sipush          1000
        //   402: if_icmplt       431
        //   405: lload_0         /* arg0 */
        //   406: aload           $this$toString_impl_u24lambda_u241
        //   408: iload           nanoseconds
        //   410: sipush          1000
        //   413: idiv           
        //   414: iload           nanoseconds
        //   416: sipush          1000
        //   419: irem           
        //   420: iconst_3       
        //   421: ldc_w           "us"
        //   424: iconst_0       
        //   425: invokestatic    kotlin/time/Duration.appendFractional-impl:(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V
        //   428: goto            445
        //   431: aload           $this$toString_impl_u24lambda_u241
        //   433: iload           nanoseconds
        //   435: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   438: ldc_w           "ns"
        //   441: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   444: pop            
        //   445: iload           isNegative
        //   447: ifeq            470
        //   450: iload           components
        //   452: iconst_1       
        //   453: if_icmple       470
        //   456: aload           $this$toString_impl_u24lambda_u241
        //   458: iconst_1       
        //   459: bipush          40
        //   461: invokevirtual   java/lang/StringBuilder.insert:(IC)Ljava/lang/StringBuilder;
        //   464: bipush          41
        //   466: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   469: pop            
        //   470: nop            
        //   471: nop            
        //   472: nop            
        //   473: aload           5
        //   475: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   478: areturn        
        //    StackMapTable: 00 1C FC 00 0E 04 0D 0D FF 00 22 00 06 04 04 01 07 01 BA 07 01 BA 01 00 00 FF 00 39 00 0E 04 04 01 07 01 BA 07 01 BA 01 04 01 01 01 01 01 04 01 00 00 40 01 FC 00 0A 01 40 01 FC 00 0A 01 40 01 FC 00 0B 01 03 40 01 FD 00 19 01 01 13 0F 0C 13 0F 0C 14 14 12 22 21 0D 18 FF 00 07 00 02 04 04 00 01 07 01 DF
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public String toString() {
        return toString-impl(this.rawValue);
    }
    
    private static final void appendFractional-impl(final long arg0, final StringBuilder $this$appendFractional, final int whole, final int fractional, final int fractionalSize, final String unit, final boolean isoZeroes) {
        $this$appendFractional.append(whole);
        if (fractional != 0) {
            $this$appendFractional.append('.');
            final String fracString = StringsKt__StringsKt.padStart(String.valueOf(fractional), fractionalSize, '0');
            final CharSequence $this$indexOfLast$iv = fracString;
            final int $i$f$indexOfLast = 0;
            int n = $this$indexOfLast$iv.length() - 1;
            int n3 = 0;
            Label_0107: {
                if (0 <= n) {
                    do {
                        final int index$iv = n;
                        --n;
                        final char it = $this$indexOfLast$iv.charAt(index$iv);
                        final int n2 = 0;
                        if (it != '0') {
                            n3 = index$iv;
                            break Label_0107;
                        }
                    } while (0 <= n);
                }
                n3 = -1;
            }
            final int nonZeroDigits = n3 + 1;
            if (!isoZeroes && nonZeroDigits < 3) {
                Intrinsics.checkNotNullExpressionValue($this$appendFractional.append(fracString, 0, nonZeroDigits), "append(...)");
            }
            else {
                Intrinsics.checkNotNullExpressionValue($this$appendFractional.append(fracString, 0, (nonZeroDigits + 2) / 3 * 3), "append(...)");
            }
        }
        $this$appendFractional.append(unit);
    }
    
    @NotNull
    public static final String toString-impl(final long arg0, @NotNull final DurationUnit unit, final int decimals) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (decimals < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("decimals must be not negative, but was " + decimals).toString());
        }
        final double number = toDouble-impl(arg0, unit);
        if (Double.isInfinite(number)) {
            return String.valueOf(number);
        }
        return DurationJvmKt.formatToExactDecimals(number, RangesKt___RangesKt.coerceAtMost(decimals, 12)) + DurationUnitKt__DurationUnitKt.shortName(unit);
    }
    
    @NotNull
    public static final String toIsoString-impl(final long arg0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/lang/StringBuilder.<init>:()V
        //     7: astore_2       
        //     8: aload_2        
        //     9: astore_3        /* $this$toIsoString_impl_u24lambda_u245 */
        //    10: iconst_0       
        //    11: istore          $i$a$-buildString-Duration$toIsoString$1
        //    13: lload_0         /* arg0 */
        //    14: invokestatic    kotlin/time/Duration.isNegative-impl:(J)Z
        //    17: ifeq            27
        //    20: aload_3         /* $this$toIsoString_impl_u24lambda_u245 */
        //    21: bipush          45
        //    23: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    26: pop            
        //    27: aload_3         /* $this$toIsoString_impl_u24lambda_u245 */
        //    28: ldc_w           "PT"
        //    31: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    34: pop            
        //    35: lload_0         /* arg0 */
        //    36: invokestatic    kotlin/time/Duration.getAbsoluteValue-UwyO8pc:(J)J
        //    39: lstore          arg0$iv
        //    41: iconst_0       
        //    42: istore          $i$f$toComponents-impl
        //    44: lload           arg0$iv
        //    46: invokestatic    kotlin/time/Duration.getInWholeHours-impl:(J)J
        //    49: lload           arg0$iv
        //    51: invokestatic    kotlin/time/Duration.getMinutesComponent-impl:(J)I
        //    54: lload           arg0$iv
        //    56: invokestatic    kotlin/time/Duration.getSecondsComponent-impl:(J)I
        //    59: lload           arg0$iv
        //    61: invokestatic    kotlin/time/Duration.getNanosecondsComponent-impl:(J)I
        //    64: istore          8
        //    66: istore          9
        //    68: istore          10
        //    70: lstore          hours
        //    72: iconst_0       
        //    73: istore          $i$a$-toComponents-impl-Duration$toIsoString$1$1
        //    75: lload           hours
        //    77: lstore          hours
        //    79: lload_0         /* arg0 */
        //    80: invokestatic    kotlin/time/Duration.isInfinite-impl:(J)Z
        //    83: ifeq            91
        //    86: ldc2_w          9999999999999
        //    89: lstore          hours
        //    91: lload           hours
        //    93: lconst_0       
        //    94: lcmp           
        //    95: ifeq            102
        //    98: iconst_1       
        //    99: goto            103
        //   102: iconst_0       
        //   103: istore          hasHours
        //   105: iload           seconds
        //   107: ifne            115
        //   110: iload           nanoseconds
        //   112: ifeq            119
        //   115: iconst_1       
        //   116: goto            120
        //   119: iconst_0       
        //   120: istore          hasSeconds
        //   122: iload           minutes
        //   124: ifne            137
        //   127: iload           hasSeconds
        //   129: ifeq            141
        //   132: iload           hasHours
        //   134: ifeq            141
        //   137: iconst_1       
        //   138: goto            142
        //   141: iconst_0       
        //   142: istore          hasMinutes
        //   144: iload           hasHours
        //   146: ifeq            161
        //   149: aload_3         /* $this$toIsoString_impl_u24lambda_u245 */
        //   150: lload           hours
        //   152: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   155: bipush          72
        //   157: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   160: pop            
        //   161: iload           hasMinutes
        //   163: ifeq            178
        //   166: aload_3         /* $this$toIsoString_impl_u24lambda_u245 */
        //   167: iload           minutes
        //   169: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   172: bipush          77
        //   174: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   177: pop            
        //   178: iload           hasSeconds
        //   180: ifne            193
        //   183: iload           hasHours
        //   185: ifne            208
        //   188: iload           hasMinutes
        //   190: ifne            208
        //   193: lload_0         /* arg0 */
        //   194: aload_3         /* $this$toIsoString_impl_u24lambda_u245 */
        //   195: iload           seconds
        //   197: iload           nanoseconds
        //   199: bipush          9
        //   201: ldc_w           "S"
        //   204: iconst_1       
        //   205: invokestatic    kotlin/time/Duration.appendFractional-impl:(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V
        //   208: nop            
        //   209: nop            
        //   210: nop            
        //   211: aload_2        
        //   212: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   215: areturn        
        //    StackMapTable: 00 0E FE 00 1B 07 01 BA 07 01 BA 01 FF 00 3F 00 0C 04 07 01 BA 07 01 BA 01 04 01 01 01 01 04 01 04 00 00 0A 40 01 FC 00 0B 01 03 40 01 FC 00 10 01 03 40 01 FC 00 12 01 10 0E 0E
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static int hashCode-impl(final long arg0) {
        return Long.hashCode(arg0);
    }
    
    @Override
    public int hashCode() {
        return hashCode-impl(this.rawValue);
    }
    
    public static boolean equals-impl(final long arg0, final Object other) {
        return other instanceof Duration && arg0 == ((Duration)other).unbox-impl();
    }
    
    @Override
    public boolean equals(final Object other) {
        return equals-impl(this.rawValue, other);
    }
    
    public static long constructor-impl(final long rawValue) {
        if (DurationJvmKt.getDurationAssertionsEnabled()) {
            if (isInNanos-impl(rawValue)) {
                final long value-impl = getValue-impl(rawValue);
                if (-4611686018426999999L > value-impl || value-impl >= 4611686018427000000L) {
                    throw new AssertionError((Object)(getValue-impl(rawValue) + " ns is out of nanoseconds range"));
                }
            }
            else {
                final long value-impl2 = getValue-impl(rawValue);
                if (-4611686018427387903L > value-impl2 || value-impl2 >= 4611686018427387904L) {
                    throw new AssertionError((Object)(getValue-impl(rawValue) + " ms is out of milliseconds range"));
                }
                final long value-impl3 = getValue-impl(rawValue);
                if (-4611686018426L <= value-impl3 && value-impl3 < 4611686018427L) {
                    throw new AssertionError((Object)(getValue-impl(rawValue) + " ms is denormalized"));
                }
            }
        }
        return rawValue;
    }
    
    public static final /* synthetic */ Duration box-impl(final long v) {
        return new Duration(v);
    }
    
    public final /* synthetic */ long unbox-impl() {
        return this.rawValue;
    }
    
    public static final boolean equals-impl0(final long p1, final long p2) {
        return p1 == p2;
    }
    
    public static final /* synthetic */ long access$getZERO$cp() {
        return Duration.ZERO;
    }
    
    public static final /* synthetic */ long access$getINFINITE$cp() {
        return Duration.INFINITE;
    }
    
    public static final /* synthetic */ long access$getNEG_INFINITE$cp() {
        return Duration.NEG_INFINITE;
    }
    
    static {
        Companion = new Companion(null);
        ZERO = constructor-impl(0L);
        INFINITE = DurationKt.access$durationOfMillis(4611686018427387903L);
        NEG_INFINITE = DurationKt.access$durationOfMillis(-4611686018427387903L);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0007J\u0015\u00100\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u000201¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u000201¢\u0006\u0004\b5\u00103J\u0015\u00106\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u000201¢\u0006\u0002\b7J\u0015\u00108\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u000201¢\u0006\u0002\b9R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u001f\u0010\u0013\u001a\u00020\u0005*\u00020\u00148\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0013\u001a\u00020\u0005*\u00020\u00198\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u001f\u0010\u0013\u001a\u00020\u0005*\u00020\u000e8\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u001f\u0010\u001e\u001a\u00020\u0005*\u00020\u00148\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u0018R\u001f\u0010\u001e\u001a\u00020\u0005*\u00020\u00198\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001bR\u001f\u0010\u001e\u001a\u00020\u0005*\u00020\u000e8\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001dR\u001f\u0010!\u001a\u00020\u0005*\u00020\u00148\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\u0018R\u001f\u0010!\u001a\u00020\u0005*\u00020\u00198\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001bR\u001f\u0010!\u001a\u00020\u0005*\u00020\u000e8\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001dR\u001f\u0010$\u001a\u00020\u0005*\u00020\u00148\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010\u0018R\u001f\u0010$\u001a\u00020\u0005*\u00020\u00198\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u001bR\u001f\u0010$\u001a\u00020\u0005*\u00020\u000e8\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001dR\u001f\u0010'\u001a\u00020\u0005*\u00020\u00148\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010\u0018R\u001f\u0010'\u001a\u00020\u0005*\u00020\u00198\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010\u001bR\u001f\u0010'\u001a\u00020\u0005*\u00020\u000e8\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010\u001dR\u001f\u0010*\u001a\u00020\u0005*\u00020\u00148\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010\u0016\u001a\u0004\b,\u0010\u0018R\u001f\u0010*\u001a\u00020\u0005*\u00020\u00198\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010\u001a\u001a\u0004\b,\u0010\u001bR\u001f\u0010*\u001a\u00020\u0005*\u00020\u000e8\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010\u001c\u001a\u0004\b,\u0010\u001dR\u001f\u0010-\u001a\u00020\u0005*\u00020\u00148\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b.\u0010\u0016\u001a\u0004\b/\u0010\u0018R\u001f\u0010-\u001a\u00020\u0005*\u00020\u00198\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b.\u0010\u001a\u001a\u0004\b/\u0010\u001bR\u001f\u0010-\u001a\u00020\u0005*\u00020\u000e8\u00c6\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b.\u0010\u001c\u001a\u0004\b/\u0010\u001d¨\u0006:" }, d2 = { "Lkotlin/time/Duration$Companion;", "", "<init>", "()V", "ZERO", "Lkotlin/time/Duration;", "getZERO-UwyO8pc", "()J", "J", "INFINITE", "getINFINITE-UwyO8pc", "NEG_INFINITE", "getNEG_INFINITE-UwyO8pc$kotlin_stdlib", "convert", "", "value", "sourceUnit", "Lkotlin/time/DurationUnit;", "targetUnit", "nanoseconds", "", "getNanoseconds-UwyO8pc$annotations", "(I)V", "getNanoseconds-UwyO8pc", "(I)J", "", "(J)V", "(J)J", "(D)V", "(D)J", "microseconds", "getMicroseconds-UwyO8pc$annotations", "getMicroseconds-UwyO8pc", "milliseconds", "getMilliseconds-UwyO8pc$annotations", "getMilliseconds-UwyO8pc", "seconds", "getSeconds-UwyO8pc$annotations", "getSeconds-UwyO8pc", "minutes", "getMinutes-UwyO8pc$annotations", "getMinutes-UwyO8pc", "hours", "getHours-UwyO8pc$annotations", "getHours-UwyO8pc", "days", "getDays-UwyO8pc$annotations", "getDays-UwyO8pc", "parse", "", "parse-UwyO8pc", "(Ljava/lang/String;)J", "parseIsoString", "parseIsoString-UwyO8pc", "parseOrNull", "parseOrNull-FghU774", "parseIsoStringOrNull", "parseIsoStringOrNull-FghU774", "kotlin-stdlib" })
    public static final class Companion
    {
        private Companion() {
        }
        
        public final long getZERO-UwyO8pc() {
            return Duration.access$getZERO$cp();
        }
        
        public final long getINFINITE-UwyO8pc() {
            return Duration.access$getINFINITE$cp();
        }
        
        public final long getNEG_INFINITE-UwyO8pc$kotlin_stdlib() {
            return Duration.access$getNEG_INFINITE$cp();
        }
        
        @ExperimentalTime
        public final double convert(final double value, @NotNull final DurationUnit sourceUnit, @NotNull final DurationUnit targetUnit) {
            Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
            Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
            return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(value, sourceUnit, targetUnit);
        }
        
        private final long getNanoseconds-UwyO8pc(final int $this$nanoseconds) {
            return DurationKt.toDuration($this$nanoseconds, DurationUnit.NANOSECONDS);
        }
        
        private final long getNanoseconds-UwyO8pc(final long $this$nanoseconds) {
            return DurationKt.toDuration($this$nanoseconds, DurationUnit.NANOSECONDS);
        }
        
        private final long getNanoseconds-UwyO8pc(final double $this$nanoseconds) {
            return DurationKt.toDuration($this$nanoseconds, DurationUnit.NANOSECONDS);
        }
        
        private final long getMicroseconds-UwyO8pc(final int $this$microseconds) {
            return DurationKt.toDuration($this$microseconds, DurationUnit.MICROSECONDS);
        }
        
        private final long getMicroseconds-UwyO8pc(final long $this$microseconds) {
            return DurationKt.toDuration($this$microseconds, DurationUnit.MICROSECONDS);
        }
        
        private final long getMicroseconds-UwyO8pc(final double $this$microseconds) {
            return DurationKt.toDuration($this$microseconds, DurationUnit.MICROSECONDS);
        }
        
        private final long getMilliseconds-UwyO8pc(final int $this$milliseconds) {
            return DurationKt.toDuration($this$milliseconds, DurationUnit.MILLISECONDS);
        }
        
        private final long getMilliseconds-UwyO8pc(final long $this$milliseconds) {
            return DurationKt.toDuration($this$milliseconds, DurationUnit.MILLISECONDS);
        }
        
        private final long getMilliseconds-UwyO8pc(final double $this$milliseconds) {
            return DurationKt.toDuration($this$milliseconds, DurationUnit.MILLISECONDS);
        }
        
        private final long getSeconds-UwyO8pc(final int $this$seconds) {
            return DurationKt.toDuration($this$seconds, DurationUnit.SECONDS);
        }
        
        private final long getSeconds-UwyO8pc(final long $this$seconds) {
            return DurationKt.toDuration($this$seconds, DurationUnit.SECONDS);
        }
        
        private final long getSeconds-UwyO8pc(final double $this$seconds) {
            return DurationKt.toDuration($this$seconds, DurationUnit.SECONDS);
        }
        
        private final long getMinutes-UwyO8pc(final int $this$minutes) {
            return DurationKt.toDuration($this$minutes, DurationUnit.MINUTES);
        }
        
        private final long getMinutes-UwyO8pc(final long $this$minutes) {
            return DurationKt.toDuration($this$minutes, DurationUnit.MINUTES);
        }
        
        private final long getMinutes-UwyO8pc(final double $this$minutes) {
            return DurationKt.toDuration($this$minutes, DurationUnit.MINUTES);
        }
        
        private final long getHours-UwyO8pc(final int $this$hours) {
            return DurationKt.toDuration($this$hours, DurationUnit.HOURS);
        }
        
        private final long getHours-UwyO8pc(final long $this$hours) {
            return DurationKt.toDuration($this$hours, DurationUnit.HOURS);
        }
        
        private final long getHours-UwyO8pc(final double $this$hours) {
            return DurationKt.toDuration($this$hours, DurationUnit.HOURS);
        }
        
        private final long getDays-UwyO8pc(final int $this$days) {
            return DurationKt.toDuration($this$days, DurationUnit.DAYS);
        }
        
        private final long getDays-UwyO8pc(final long $this$days) {
            return DurationKt.toDuration($this$days, DurationUnit.DAYS);
        }
        
        private final long getDays-UwyO8pc(final double $this$days) {
            return DurationKt.toDuration($this$days, DurationUnit.DAYS);
        }
        
        public final long parse-UwyO8pc(@NotNull final String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            long access$parseDuration;
            try {
                access$parseDuration = DurationKt.access$parseDuration(value, false);
            }
            catch (final IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid duration string format: '" + value + "'.", e);
            }
            return access$parseDuration;
        }
        
        public final long parseIsoString-UwyO8pc(@NotNull final String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            long access$parseDuration;
            try {
                access$parseDuration = DurationKt.access$parseDuration(value, true);
            }
            catch (final IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e);
            }
            return access$parseDuration;
        }
        
        @Nullable
        public final Duration parseOrNull-FghU774(@NotNull final String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Duration box-impl;
            try {
                box-impl = Duration.box-impl(DurationKt.access$parseDuration(value, false));
            }
            catch (final IllegalArgumentException e) {
                box-impl = null;
            }
            return box-impl;
        }
        
        @Nullable
        public final Duration parseIsoStringOrNull-FghU774(@NotNull final String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Duration box-impl;
            try {
                box-impl = Duration.box-impl(DurationKt.access$parseDuration(value, true));
            }
            catch (final IllegalArgumentException e) {
                box-impl = null;
            }
            return box-impl;
        }
    }
}
