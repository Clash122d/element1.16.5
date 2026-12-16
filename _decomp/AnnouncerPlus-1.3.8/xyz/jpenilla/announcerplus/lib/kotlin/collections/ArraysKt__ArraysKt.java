// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.collections;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.ULongArray;
import xyz.jpenilla.announcerplus.lib.kotlin.UIntArray;
import xyz.jpenilla.announcerplus.lib.kotlin.UShortArray;
import xyz.jpenilla.announcerplus.lib.kotlin.UByteArray;
import java.util.Arrays;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000H\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\f\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0018\u00010\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0018\u00010\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\u0002*\f\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0018\u00010\u0003H\u0001¢\u0006\u0004\b\t\u0010\n\u001a?\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00032\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0015\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00030\u0003¢\u0006\u0002\u0010\u0016\u001aH\u0010\u0017\u001a\u0002H\u0018\"\u0010\b\u0000\u0010\u0019*\u0006\u0012\u0002\b\u00030\u0003*\u0002H\u0018\"\u0004\b\u0001\u0010\u0018*\u0002H\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001bH\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0002\u0010\u001c\u001a)\u0010\u001d\u001a\u00020\u0001*\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\u0087\b\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000¢\u0006\u0002\u0010\u001e\u001aG\u0010\u001f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00150 \"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0018*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00180 0\u0003¢\u0006\u0002\u0010!\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\"" }, d2 = { "contentDeepEqualsImpl", "", "T", "", "other", "contentDeepEquals", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", "contentDeepToStringImpl", "", "contentDeepToString", "([Ljava/lang/Object;)Ljava/lang/String;", "contentDeepToStringInternal", "", "result", "Ljava/lang/StringBuilder;", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/StringBuilder;", "processed", "", "contentDeepToStringInternal$ArraysKt__ArraysKt", "([Ljava/lang/Object;Ljava/lang/StringBuilder;Ljava/util/List;)V", "flatten", "", "([[Ljava/lang/Object;)Ljava/util/List;", "ifEmpty", "R", "C", "defaultValue", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isNullOrEmpty", "([Ljava/lang/Object;)Z", "unzip", "Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;", "([Lkotlin/Pair;)Lkotlin/Pair;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt")
@SourceDebugExtension({ "SMAP\nArrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrays.kt\nkotlin/collections/ArraysKt__ArraysKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n1#2:166\n*E\n" })
class ArraysKt__ArraysKt extends ArraysKt__ArraysJVMKt
{
    @NotNull
    public static final <T> List<T> flatten(@NotNull final T[][] $this$flatten) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$flatten */
        //     7: checkcast       [Ljava/lang/Object;
        //    10: astore_2       
        //    11: iconst_0       
        //    12: istore_3       
        //    13: iconst_0       
        //    14: istore          4
        //    16: aload_2        
        //    17: arraylength    
        //    18: istore          5
        //    20: iload           4
        //    22: iload           5
        //    24: if_icmpge       63
        //    27: aload_2        
        //    28: iload           4
        //    30: aaload         
        //    31: astore          6
        //    33: iload_3        
        //    34: aload           6
        //    36: checkcast       [Ljava/lang/Object;
        //    39: astore          7
        //    41: istore          9
        //    43: iconst_0       
        //    44: istore          $i$a$-sumOfInt-ArraysKt__ArraysKt$flatten$result$1
        //    46: aload           it
        //    48: arraylength    
        //    49: istore          10
        //    51: iload           9
        //    53: iload           10
        //    55: iadd           
        //    56: istore_3       
        //    57: iinc            4, 1
        //    60: goto            20
        //    63: iload_3        
        //    64: istore          11
        //    66: new             Ljava/util/ArrayList;
        //    69: dup            
        //    70: iload           11
        //    72: invokespecial   java/util/ArrayList.<init>:(I)V
        //    75: astore_1        /* result */
        //    76: iconst_0       
        //    77: istore_2       
        //    78: aload_0         /* $this$flatten */
        //    79: checkcast       [Ljava/lang/Object;
        //    82: arraylength    
        //    83: istore_3       
        //    84: iload_2        
        //    85: iload_3        
        //    86: if_icmpge       110
        //    89: aload_0         /* $this$flatten */
        //    90: iload_2        
        //    91: aaload         
        //    92: astore          element
        //    94: aload_1         /* result */
        //    95: checkcast       Ljava/util/Collection;
        //    98: aload           element
        //   100: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;[Ljava/lang/Object;)Z
        //   103: pop            
        //   104: iinc            2, 1
        //   107: goto            84
        //   110: aload_1         /* result */
        //   111: checkcast       Ljava/util/List;
        //   114: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>([[TT;)Ljava/util/List<TT;>;
        //    StackMapTable: 00 04 FF 00 14 00 06 07 00 42 00 07 00 40 01 01 01 00 00 2A FF 00 14 00 0C 07 00 42 07 00 44 01 01 00 01 00 00 00 00 00 01 00 00 19
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final <T, R> Pair<List<T>, List<R>> unzip(@NotNull final Pair<? extends T, ? extends R>[] $this$unzip) {
        Intrinsics.checkNotNullParameter($this$unzip, "<this>");
        final ArrayList listT = new ArrayList($this$unzip.length);
        final ArrayList listR = new ArrayList($this$unzip.length);
        for (int i = 0; i < $this$unzip.length; ++i) {
            final Pair pair = $this$unzip[i];
            listT.add(pair.getFirst());
            listR.add(pair.getSecond());
        }
        return (Pair<List<T>, List<R>>)TuplesKt.to(listT, listR);
    }
    
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final boolean isNullOrEmpty(final Object[] $this$isNullOrEmpty) {
        return $this$isNullOrEmpty == null || $this$isNullOrEmpty.length == 0;
    }
    
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <C extends Object[] & R, R> R ifEmpty(final C $this$ifEmpty, final Function0<? extends R> defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return ($this$ifEmpty.length == 0) ? defaultValue.invoke() : $this$ifEmpty;
    }
    
    @SinceKotlin(version = "1.3")
    @PublishedApi
    @JvmName(name = "contentDeepEquals")
    public static final <T> boolean contentDeepEquals(@Nullable final T[] $this$contentDeepEqualsImpl, @Nullable final T[] other) {
        if ($this$contentDeepEqualsImpl == other) {
            return true;
        }
        if ($this$contentDeepEqualsImpl == null || other == null || $this$contentDeepEqualsImpl.length != other.length) {
            return false;
        }
        for (int i = 0; i < $this$contentDeepEqualsImpl.length; ++i) {
            final Object v1 = $this$contentDeepEqualsImpl[i];
            final Object v2 = other[i];
            if (v1 != v2) {
                if (v1 == null || v2 == null) {
                    return false;
                }
                if (v1 instanceof Object[] && v2 instanceof Object[]) {
                    if (!contentDeepEquals((Object[])v1, (Object[])v2)) {
                        return false;
                    }
                }
                else if (v1 instanceof byte[] && v2 instanceof byte[]) {
                    if (!Arrays.equals((byte[])v1, (byte[])v2)) {
                        return false;
                    }
                }
                else if (v1 instanceof short[] && v2 instanceof short[]) {
                    if (!Arrays.equals((short[])v1, (short[])v2)) {
                        return false;
                    }
                }
                else if (v1 instanceof int[] && v2 instanceof int[]) {
                    if (!Arrays.equals((int[])v1, (int[])v2)) {
                        return false;
                    }
                }
                else if (v1 instanceof long[] && v2 instanceof long[]) {
                    if (!Arrays.equals((long[])v1, (long[])v2)) {
                        return false;
                    }
                }
                else if (v1 instanceof float[] && v2 instanceof float[]) {
                    if (!Arrays.equals((float[])v1, (float[])v2)) {
                        return false;
                    }
                }
                else if (v1 instanceof double[] && v2 instanceof double[]) {
                    if (!Arrays.equals((double[])v1, (double[])v2)) {
                        return false;
                    }
                }
                else if (v1 instanceof char[] && v2 instanceof char[]) {
                    if (!Arrays.equals((char[])v1, (char[])v2)) {
                        return false;
                    }
                }
                else if (v1 instanceof boolean[] && v2 instanceof boolean[]) {
                    if (!Arrays.equals((boolean[])v1, (boolean[])v2)) {
                        return false;
                    }
                }
                else if (v1 instanceof UByteArray && v2 instanceof UByteArray) {
                    if (!UArraysKt___UArraysKt.contentEquals-kV0jMPg(((UByteArray)v1).unbox-impl(), ((UByteArray)v2).unbox-impl())) {
                        return false;
                    }
                }
                else if (v1 instanceof UShortArray && v2 instanceof UShortArray) {
                    if (!UArraysKt___UArraysKt.contentEquals-FGO6Aew(((UShortArray)v1).unbox-impl(), ((UShortArray)v2).unbox-impl())) {
                        return false;
                    }
                }
                else if (v1 instanceof UIntArray && v2 instanceof UIntArray) {
                    if (!UArraysKt___UArraysKt.contentEquals-KJPZfPQ(((UIntArray)v1).unbox-impl(), ((UIntArray)v2).unbox-impl())) {
                        return false;
                    }
                }
                else if (v1 instanceof ULongArray && v2 instanceof ULongArray) {
                    if (!UArraysKt___UArraysKt.contentEquals-lec5QzE(((ULongArray)v1).unbox-impl(), ((ULongArray)v2).unbox-impl())) {
                        return false;
                    }
                }
                else if (!Intrinsics.areEqual(v1, v2)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @SinceKotlin(version = "1.3")
    @PublishedApi
    @JvmName(name = "contentDeepToString")
    @NotNull
    public static final <T> String contentDeepToString(@Nullable final T[] $this$contentDeepToStringImpl) {
        if ($this$contentDeepToStringImpl == null) {
            return "null";
        }
        final int length = RangesKt___RangesKt.coerceAtMost($this$contentDeepToStringImpl.length, 429496729) * 5 + 2;
        final StringBuilder $this$contentDeepToStringImpl_u24lambda_u243 = new StringBuilder(length);
        final int n = 0;
        contentDeepToStringInternal$ArraysKt__ArraysKt($this$contentDeepToStringImpl, $this$contentDeepToStringImpl_u24lambda_u243, new ArrayList<Object[]>());
        final String string = $this$contentDeepToStringImpl_u24lambda_u243.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    private static final <T> void contentDeepToStringInternal$ArraysKt__ArraysKt(final T[] $this$contentDeepToStringInternal, final StringBuilder result, final List<Object[]> processed) {
        if (processed.contains($this$contentDeepToStringInternal)) {
            result.append("[...]");
            return;
        }
        processed.add($this$contentDeepToStringInternal);
        result.append('[');
        for (int i = 0; i < $this$contentDeepToStringInternal.length; ++i) {
            if (i != 0) {
                result.append(", ");
            }
            final T t;
            final Object element = t = $this$contentDeepToStringInternal[i];
            if (t == null) {
                result.append("null");
            }
            else if (t instanceof Object[]) {
                contentDeepToStringInternal$ArraysKt__ArraysKt((Object[])element, result, processed);
            }
            else if (t instanceof byte[]) {
                final String string = Arrays.toString((byte[])element);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                result.append(string);
            }
            else if (t instanceof short[]) {
                final String string2 = Arrays.toString((short[])element);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                result.append(string2);
            }
            else if (t instanceof int[]) {
                final String string3 = Arrays.toString((int[])element);
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                result.append(string3);
            }
            else if (t instanceof long[]) {
                final String string4 = Arrays.toString((long[])element);
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                result.append(string4);
            }
            else if (t instanceof float[]) {
                final String string5 = Arrays.toString((float[])element);
                Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                result.append(string5);
            }
            else if (t instanceof double[]) {
                final String string6 = Arrays.toString((double[])element);
                Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                result.append(string6);
            }
            else if (t instanceof char[]) {
                final String string7 = Arrays.toString((char[])element);
                Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                result.append(string7);
            }
            else if (t instanceof boolean[]) {
                final String string8 = Arrays.toString((boolean[])element);
                Intrinsics.checkNotNullExpressionValue(string8, "toString(...)");
                result.append(string8);
            }
            else if (t instanceof UByteArray) {
                final UByteArray uByteArray = (UByteArray)element;
                result.append(UArraysKt___UArraysKt.contentToString-2csIQuQ((byte[])((uByteArray != null) ? uByteArray.unbox-impl() : null)));
            }
            else if (t instanceof UShortArray) {
                final UShortArray uShortArray = (UShortArray)element;
                result.append(UArraysKt___UArraysKt.contentToString-d-6D3K8((short[])((uShortArray != null) ? uShortArray.unbox-impl() : null)));
            }
            else if (t instanceof UIntArray) {
                final UIntArray uIntArray = (UIntArray)element;
                result.append(UArraysKt___UArraysKt.contentToString-XUkPCBk((int[])((uIntArray != null) ? uIntArray.unbox-impl() : null)));
            }
            else if (t instanceof ULongArray) {
                final ULongArray uLongArray = (ULongArray)element;
                result.append(UArraysKt___UArraysKt.contentToString-uLth9ew((long[])((uLongArray != null) ? uLongArray.unbox-impl() : null)));
            }
            else {
                result.append(element.toString());
            }
        }
        result.append(']');
        processed.remove(CollectionsKt__CollectionsKt.getLastIndex((List<?>)processed));
    }
    
    public ArraysKt__ArraysKt() {
    }
}
