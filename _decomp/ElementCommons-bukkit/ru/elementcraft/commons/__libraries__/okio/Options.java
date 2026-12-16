// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0015B\u001f\b\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0011\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000eH\u0096\u0002R\u001e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Options;", "Lkotlin/collections/AbstractList;", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "byteStrings", "", "trie", "", "([Lokio/ByteString;[I)V", "getByteStrings$okio", "()[Lokio/ByteString;", "[Lru/elementcraft/commons/__libraries__/okio/ByteString;", "size", "", "getSize", "()I", "getTrie$okio", "()[I", "get", "index", "Companion", "ru.elementcraft.commons.__libraries__.okio" })
public final class Options extends AbstractList<ByteString> implements RandomAccess
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final ByteString[] byteStrings;
    @NotNull
    private final int[] trie;
    
    private Options(final ByteString[] byteStrings, final int[] trie) {
        this.byteStrings = byteStrings;
        this.trie = trie;
    }
    
    @NotNull
    public final ByteString[] getByteStrings$okio() {
        return this.byteStrings;
    }
    
    @NotNull
    public final int[] getTrie$okio() {
        return this.trie;
    }
    
    @Override
    public int getSize() {
        return this.byteStrings.length;
    }
    
    @NotNull
    @Override
    public ByteString get(final int index) {
        return this.byteStrings[index];
    }
    
    @JvmStatic
    @NotNull
    public static final Options of(@NotNull final ByteString... byteStrings) {
        return Options.Companion.of(byteStrings);
    }
    
    @Override
    public /* bridge */ boolean contains(final ByteString element) {
        return super.contains(element);
    }
    
    @Override
    public final /* bridge */ boolean contains(final Object element) {
        return element instanceof ByteString && this.contains((ByteString)element);
    }
    
    @Override
    public /* bridge */ int indexOf(final ByteString element) {
        return super.indexOf(element);
    }
    
    @Override
    public final /* bridge */ int indexOf(final Object element) {
        if (!(element instanceof ByteString)) {
            return -1;
        }
        return this.indexOf((ByteString)element);
    }
    
    @Override
    public /* bridge */ int lastIndexOf(final ByteString element) {
        return super.lastIndexOf(element);
    }
    
    @Override
    public final /* bridge */ int lastIndexOf(final Object element) {
        if (!(element instanceof ByteString)) {
            return -1;
        }
        return this.lastIndexOf((ByteString)element);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JT\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002J!\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0016\"\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0017R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Options$Companion;", "", "()V", "intCount", "", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "getIntCount", "(Lokio/Buffer;)J", "buildTrieRecursive", "", "nodeOffset", "node", "byteStringOffset", "", "byteStrings", "", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "fromIndex", "toIndex", "indexes", "of", "Lru/elementcraft/commons/__libraries__/okio/Options;", "", "([Lokio/ByteString;)Lokio/Options;", "ru.elementcraft.commons.__libraries__.okio" })
    @SourceDebugExtension({ "SMAP\nOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Options.kt\nokio/Options$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,236:1\n11065#2:237\n11400#2,3:238\n13374#2,3:243\n37#3,2:241\n1#4:246\n74#5:247\n74#5:248\n*S KotlinDebug\n*F\n+ 1 Options.kt\nokio/Options$Companion\n*L\n43#1:237\n43#1:238,3\n44#1:243,3\n43#1:241,2\n151#1:247\n208#1:248\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final Options of(@NotNull final ByteString... byteStrings) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "byteStrings"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_1         /* byteStrings */
            //     7: arraylength    
            //     8: ifne            15
            //    11: iconst_1       
            //    12: goto            16
            //    15: iconst_0       
            //    16: ifeq            45
            //    19: new             Lru/elementcraft/commons/__libraries__/okio/Options;
            //    22: dup            
            //    23: iconst_0       
            //    24: anewarray       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //    27: iconst_2       
            //    28: newarray        I
            //    30: astore_2       
            //    31: aload_2        
            //    32: iconst_0       
            //    33: iconst_0       
            //    34: iastore        
            //    35: aload_2        
            //    36: iconst_1       
            //    37: iconst_m1      
            //    38: iastore        
            //    39: aload_2        
            //    40: aconst_null    
            //    41: invokespecial   ru/elementcraft/commons/__libraries__/okio/Options.<init>:([Lru/elementcraft/commons/__libraries__/okio/ByteString;[ILkotlin/jvm/internal/DefaultConstructorMarker;)V
            //    44: areturn        
            //    45: aload_1         /* byteStrings */
            //    46: invokestatic    kotlin/collections/ArraysKt.toMutableList:([Ljava/lang/Object;)Ljava/util/List;
            //    49: astore_2        /* list */
            //    50: aload_2         /* list */
            //    51: invokestatic    kotlin/collections/CollectionsKt.sort:(Ljava/util/List;)V
            //    54: aload_1         /* byteStrings */
            //    55: astore          $this$map$iv
            //    57: iconst_0       
            //    58: istore          $i$f$map
            //    60: aload           $this$map$iv
            //    62: astore          7
            //    64: new             Ljava/util/ArrayList;
            //    67: dup            
            //    68: aload           $this$map$iv
            //    70: arraylength    
            //    71: invokespecial   java/util/ArrayList.<init>:(I)V
            //    74: checkcast       Ljava/util/Collection;
            //    77: astore          destination$iv$iv
            //    79: iconst_0       
            //    80: istore          $i$f$mapTo
            //    82: iconst_0       
            //    83: istore          10
            //    85: aload           $this$mapTo$iv$iv
            //    87: arraylength    
            //    88: istore          11
            //    90: iload           10
            //    92: iload           11
            //    94: if_icmpge       134
            //    97: aload           $this$mapTo$iv$iv
            //    99: iload           10
            //   101: aaload         
            //   102: astore          item$iv$iv
            //   104: aload           destination$iv$iv
            //   106: aload           item$iv$iv
            //   108: astore          13
            //   110: astore          15
            //   112: iconst_0       
            //   113: istore          $i$a$-map-Options$Companion$of$indexes$1
            //   115: iconst_m1      
            //   116: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //   119: aload           15
            //   121: swap           
            //   122: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   127: pop            
            //   128: iinc            10, 1
            //   131: goto            90
            //   134: aload           destination$iv$iv
            //   136: checkcast       Ljava/util/List;
            //   139: nop            
            //   140: checkcast       Ljava/util/Collection;
            //   143: astore          5
            //   145: nop            
            //   146: iconst_0       
            //   147: istore          $i$f$toTypedArray
            //   149: aload           $this$toTypedArray$iv
            //   151: astore          thisCollection$iv
            //   153: aload           thisCollection$iv
            //   155: iconst_0       
            //   156: anewarray       Ljava/lang/Integer;
            //   159: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
            //   164: checkcast       [Ljava/lang/Integer;
            //   167: astore          4
            //   169: aload           4
            //   171: aload           4
            //   173: arraylength    
            //   174: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
            //   177: invokestatic    kotlin/collections/CollectionsKt.mutableListOf:([Ljava/lang/Object;)Ljava/util/List;
            //   180: astore_3        /* indexes */
            //   181: aload_1         /* byteStrings */
            //   182: astore          $this$forEachIndexed$iv
            //   184: iconst_0       
            //   185: istore          $i$f$forEachIndexed
            //   187: iconst_0       
            //   188: istore          index$iv
            //   190: iconst_0       
            //   191: istore          7
            //   193: aload           $this$forEachIndexed$iv
            //   195: arraylength    
            //   196: istore          8
            //   198: iload           7
            //   200: iload           8
            //   202: if_icmpge       264
            //   205: aload           $this$forEachIndexed$iv
            //   207: iload           7
            //   209: aaload         
            //   210: astore          item$iv
            //   212: iload           index$iv
            //   214: iinc            index$iv, 1
            //   217: aload           item$iv
            //   219: astore          10
            //   221: istore          callerIndex
            //   223: iconst_0       
            //   224: istore          $i$a$-forEachIndexed-Options$Companion$of$1
            //   226: aload_2         /* list */
            //   227: aload           byteString
            //   229: checkcast       Ljava/lang/Comparable;
            //   232: iconst_0       
            //   233: iconst_0       
            //   234: bipush          6
            //   236: aconst_null    
            //   237: invokestatic    kotlin/collections/CollectionsKt.binarySearch$default:(Ljava/util/List;Ljava/lang/Comparable;IIILjava/lang/Object;)I
            //   240: istore          sortedIndex
            //   242: aload_3         /* indexes */
            //   243: iload           sortedIndex
            //   245: iload           callerIndex
            //   247: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //   250: invokeinterface java/util/List.set:(ILjava/lang/Object;)Ljava/lang/Object;
            //   255: pop            
            //   256: nop            
            //   257: nop            
            //   258: iinc            7, 1
            //   261: goto            198
            //   264: nop            
            //   265: aload_2         /* list */
            //   266: iconst_0       
            //   267: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   272: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   275: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
            //   278: ifle            285
            //   281: iconst_1       
            //   282: goto            286
            //   285: iconst_0       
            //   286: ifne            309
            //   289: iconst_0       
            //   290: istore          $i$a$-require-Options$Companion$of$2
            //   292: ldc             "the empty byte string is not a supported option"
            //   294: astore          null
            //   296: new             Ljava/lang/IllegalArgumentException;
            //   299: dup            
            //   300: aload           5
            //   302: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //   305: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
            //   308: athrow         
            //   309: iconst_0       
            //   310: istore          a
            //   312: iload           a
            //   314: aload_2         /* list */
            //   315: invokeinterface java/util/List.size:()I
            //   320: if_icmpge       499
            //   323: aload_2         /* list */
            //   324: iload           a
            //   326: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   331: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   334: astore          prefix
            //   336: iload           a
            //   338: iconst_1       
            //   339: iadd           
            //   340: istore          b
            //   342: iload           b
            //   344: aload_2         /* list */
            //   345: invokeinterface java/util/List.size:()I
            //   350: if_icmpge       493
            //   353: aload_2         /* list */
            //   354: iload           b
            //   356: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   361: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   364: astore          byteString
            //   366: aload           byteString
            //   368: aload           prefix
            //   370: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.startsWith:(Lru/elementcraft/commons/__libraries__/okio/ByteString;)Z
            //   373: ifeq            493
            //   376: aload           byteString
            //   378: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
            //   381: aload           prefix
            //   383: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
            //   386: if_icmpeq       393
            //   389: iconst_1       
            //   390: goto            394
            //   393: iconst_0       
            //   394: ifne            435
            //   397: iconst_0       
            //   398: istore          $i$a$-require-Options$Companion$of$3
            //   400: new             Ljava/lang/StringBuilder;
            //   403: dup            
            //   404: invokespecial   java/lang/StringBuilder.<init>:()V
            //   407: ldc             "duplicate option: "
            //   409: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   412: aload           byteString
            //   414: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
            //   417: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   420: astore          null
            //   422: new             Ljava/lang/IllegalArgumentException;
            //   425: dup            
            //   426: aload           9
            //   428: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //   431: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
            //   434: athrow         
            //   435: aload_3         /* indexes */
            //   436: iload           b
            //   438: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   443: checkcast       Ljava/lang/Number;
            //   446: invokevirtual   java/lang/Number.intValue:()I
            //   449: aload_3         /* indexes */
            //   450: iload           a
            //   452: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   457: checkcast       Ljava/lang/Number;
            //   460: invokevirtual   java/lang/Number.intValue:()I
            //   463: if_icmple       487
            //   466: aload_2         /* list */
            //   467: iload           b
            //   469: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
            //   474: pop            
            //   475: aload_3         /* indexes */
            //   476: iload           b
            //   478: invokeinterface java/util/List.remove:(I)Ljava/lang/Object;
            //   483: pop            
            //   484: goto            342
            //   487: iinc            b, 1
            //   490: goto            342
            //   493: iinc            a, 1
            //   496: goto            312
            //   499: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   502: dup            
            //   503: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
            //   506: astore          trieBytes
            //   508: aload_0         /* this */
            //   509: lconst_0       
            //   510: aload           trieBytes
            //   512: iconst_0       
            //   513: aload_2         /* list */
            //   514: iconst_0       
            //   515: iconst_0       
            //   516: aload_3         /* indexes */
            //   517: bipush          53
            //   519: aconst_null    
            //   520: invokestatic    ru/elementcraft/commons/__libraries__/okio/Options$Companion.buildTrieRecursive$default:(Lru/elementcraft/commons/__libraries__/okio/Options$Companion;JLru/elementcraft/commons/__libraries__/okio/Buffer;ILjava/util/List;IILjava/util/List;ILjava/lang/Object;)V
            //   523: aload_0         /* this */
            //   524: aload           trieBytes
            //   526: invokespecial   ru/elementcraft/commons/__libraries__/okio/Options$Companion.getIntCount:(Lru/elementcraft/commons/__libraries__/okio/Buffer;)J
            //   529: l2i            
            //   530: newarray        I
            //   532: astore          trie
            //   534: iconst_0       
            //   535: istore          i
            //   537: aload           trieBytes
            //   539: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.exhausted:()Z
            //   542: ifne            561
            //   545: aload           trie
            //   547: iload           i
            //   549: iinc            i, 1
            //   552: aload           trieBytes
            //   554: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readInt:()I
            //   557: iastore        
            //   558: goto            537
            //   561: new             Lru/elementcraft/commons/__libraries__/okio/Options;
            //   564: dup            
            //   565: aload_1         /* byteStrings */
            //   566: dup            
            //   567: arraylength    
            //   568: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
            //   571: dup            
            //   572: ldc             "copyOf(this, size)"
            //   574: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   577: checkcast       [Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   580: aload           trie
            //   582: aconst_null    
            //   583: invokespecial   ru/elementcraft/commons/__libraries__/okio/Options.<init>:([Lru/elementcraft/commons/__libraries__/okio/ByteString;[ILkotlin/jvm/internal/DefaultConstructorMarker;)V
            //   586: areturn        
            //    StackMapTable: 00 14 0F 40 01 1C FF 00 2C 00 0C 07 00 02 07 00 52 07 00 54 00 00 07 00 52 01 07 00 52 07 00 50 01 01 01 00 00 2B FF 00 3F 00 0C 07 00 02 07 00 52 07 00 54 07 00 54 07 00 52 01 01 01 01 00 00 01 00 00 FB 00 41 14 40 01 16 FF 00 02 00 0C 07 00 02 07 00 52 07 00 54 07 00 54 01 00 01 00 01 00 00 01 00 00 FF 00 1D 00 0C 07 00 02 07 00 52 07 00 54 07 00 54 01 07 00 3A 01 00 01 00 00 01 00 00 FF 00 32 00 0C 07 00 02 07 00 52 07 00 54 07 00 54 01 07 00 3A 01 07 00 3A 01 00 00 01 00 00 40 01 28 33 FF 00 05 00 0C 07 00 02 07 00 52 07 00 54 07 00 54 01 07 00 3A 01 00 01 00 00 01 00 00 FF 00 05 00 0C 07 00 02 07 00 52 07 00 54 07 00 54 01 00 01 00 01 00 00 01 00 00 FF 00 25 00 0C 07 00 02 07 00 52 07 00 54 07 00 54 01 07 00 A6 07 00 B0 01 01 00 00 01 00 00 17
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final void buildTrieRecursive(final long nodeOffset, final Buffer node, final int byteStringOffset, final List<? extends ByteString> byteStrings, final int fromIndex, final int toIndex, final List<Integer> indexes) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     2: iload           toIndex
            //     4: if_icmpge       11
            //     7: iconst_1       
            //     8: goto            12
            //    11: iconst_0       
            //    12: ifne            32
            //    15: ldc             "Failed requirement."
            //    17: astore          10
            //    19: new             Ljava/lang/IllegalArgumentException;
            //    22: dup            
            //    23: aload           10
            //    25: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //    28: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
            //    31: athrow         
            //    32: iload           fromIndex
            //    34: istore          i
            //    36: iload           i
            //    38: iload           toIndex
            //    40: if_icmpge       94
            //    43: aload           byteStrings
            //    45: iload           i
            //    47: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //    52: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //    55: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
            //    58: iload           byteStringOffset
            //    60: if_icmplt       67
            //    63: iconst_1       
            //    64: goto            68
            //    67: iconst_0       
            //    68: ifne            88
            //    71: ldc             "Failed requirement."
            //    73: astore          11
            //    75: new             Ljava/lang/IllegalArgumentException;
            //    78: dup            
            //    79: aload           11
            //    81: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //    84: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
            //    87: athrow         
            //    88: iinc            i, 1
            //    91: goto            36
            //    94: iload           fromIndex
            //    96: istore          fromIndex
            //    98: aload           byteStrings
            //   100: iload           fromIndex
            //   102: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   107: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   110: astore          from
            //   112: aload           byteStrings
            //   114: iload           toIndex
            //   116: iconst_1       
            //   117: isub           
            //   118: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   123: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   126: astore          to
            //   128: iconst_m1      
            //   129: istore          prefixIndex
            //   131: iload           byteStringOffset
            //   133: aload           from
            //   135: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
            //   138: if_icmpne       175
            //   141: aload           indexes
            //   143: iload           fromIndex
            //   145: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   150: checkcast       Ljava/lang/Number;
            //   153: invokevirtual   java/lang/Number.intValue:()I
            //   156: istore          prefixIndex
            //   158: iinc            fromIndex, 1
            //   161: aload           byteStrings
            //   163: iload           fromIndex
            //   165: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   170: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   173: astore          from
            //   175: aload           from
            //   177: iload           byteStringOffset
            //   179: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
            //   182: aload           to
            //   184: iload           byteStringOffset
            //   186: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
            //   189: if_icmpeq       579
            //   192: iconst_1       
            //   193: istore          selectChoiceCount
            //   195: iload           fromIndex
            //   197: iconst_1       
            //   198: iadd           
            //   199: istore          i
            //   201: iload           i
            //   203: iload           toIndex
            //   205: if_icmpge       256
            //   208: aload           byteStrings
            //   210: iload           i
            //   212: iconst_1       
            //   213: isub           
            //   214: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   219: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   222: iload           byteStringOffset
            //   224: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
            //   227: aload           byteStrings
            //   229: iload           i
            //   231: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   236: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   239: iload           byteStringOffset
            //   241: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
            //   244: if_icmpeq       250
            //   247: iinc            selectChoiceCount, 1
            //   250: iinc            i, 1
            //   253: goto            201
            //   256: lload_1         /* nodeOffset */
            //   257: aload_0         /* this */
            //   258: aload_3         /* node */
            //   259: invokespecial   ru/elementcraft/commons/__libraries__/okio/Options$Companion.getIntCount:(Lru/elementcraft/commons/__libraries__/okio/Buffer;)J
            //   262: ladd           
            //   263: iconst_2       
            //   264: i2l            
            //   265: ladd           
            //   266: iload           selectChoiceCount
            //   268: iconst_2       
            //   269: imul           
            //   270: i2l            
            //   271: ladd           
            //   272: lstore          childNodesOffset
            //   274: aload_3         /* node */
            //   275: iload           selectChoiceCount
            //   277: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeInt:(I)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   280: pop            
            //   281: aload_3         /* node */
            //   282: iload           prefixIndex
            //   284: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeInt:(I)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   287: pop            
            //   288: iload           fromIndex
            //   290: istore          i
            //   292: iload           i
            //   294: iload           toIndex
            //   296: if_icmpge       377
            //   299: aload           byteStrings
            //   301: iload           i
            //   303: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   308: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   311: iload           byteStringOffset
            //   313: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
            //   316: istore          rangeByte
            //   318: iload           i
            //   320: iload           fromIndex
            //   322: if_icmpeq       349
            //   325: iload           rangeByte
            //   327: aload           byteStrings
            //   329: iload           i
            //   331: iconst_1       
            //   332: isub           
            //   333: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   338: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   341: iload           byteStringOffset
            //   343: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
            //   346: if_icmpeq       371
            //   349: aload_3         /* node */
            //   350: iload           rangeByte
            //   352: istore          18
            //   354: sipush          255
            //   357: istore          other$iv
            //   359: iconst_0       
            //   360: istore          $i$f$and
            //   362: iload           $this$and$iv
            //   364: iload           other$iv
            //   366: iand           
            //   367: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeInt:(I)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   370: pop            
            //   371: iinc            i, 1
            //   374: goto            292
            //   377: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   380: dup            
            //   381: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
            //   384: astore          childNodes
            //   386: iload           fromIndex
            //   388: istore          rangeStart
            //   390: iload           rangeStart
            //   392: iload           toIndex
            //   394: if_icmpge       566
            //   397: aload           byteStrings
            //   399: iload           rangeStart
            //   401: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   406: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   409: iload           byteStringOffset
            //   411: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
            //   414: istore          rangeByte
            //   416: iload           toIndex
            //   418: istore          rangeEnd
            //   420: iload           rangeStart
            //   422: iconst_1       
            //   423: iadd           
            //   424: istore          i
            //   426: iload           i
            //   428: iload           toIndex
            //   430: if_icmpge       468
            //   433: iload           rangeByte
            //   435: aload           byteStrings
            //   437: iload           i
            //   439: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   444: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   447: iload           byteStringOffset
            //   449: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
            //   452: if_icmpeq       462
            //   455: iload           i
            //   457: istore          rangeEnd
            //   459: goto            468
            //   462: iinc            i, 1
            //   465: goto            426
            //   468: iload           rangeStart
            //   470: iconst_1       
            //   471: iadd           
            //   472: iload           rangeEnd
            //   474: if_icmpne       522
            //   477: iload           byteStringOffset
            //   479: iconst_1       
            //   480: iadd           
            //   481: aload           byteStrings
            //   483: iload           rangeStart
            //   485: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   490: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   493: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
            //   496: if_icmpne       522
            //   499: aload_3         /* node */
            //   500: aload           indexes
            //   502: iload           rangeStart
            //   504: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   509: checkcast       Ljava/lang/Number;
            //   512: invokevirtual   java/lang/Number.intValue:()I
            //   515: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeInt:(I)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   518: pop            
            //   519: goto            559
            //   522: aload_3         /* node */
            //   523: iconst_m1      
            //   524: lload           childNodesOffset
            //   526: aload_0         /* this */
            //   527: aload           childNodes
            //   529: invokespecial   ru/elementcraft/commons/__libraries__/okio/Options$Companion.getIntCount:(Lru/elementcraft/commons/__libraries__/okio/Buffer;)J
            //   532: ladd           
            //   533: l2i            
            //   534: imul           
            //   535: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeInt:(I)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   538: pop            
            //   539: aload_0         /* this */
            //   540: lload           childNodesOffset
            //   542: aload           childNodes
            //   544: iload           byteStringOffset
            //   546: iconst_1       
            //   547: iadd           
            //   548: aload           byteStrings
            //   550: iload           rangeStart
            //   552: iload           rangeEnd
            //   554: aload           indexes
            //   556: invokespecial   ru/elementcraft/commons/__libraries__/okio/Options$Companion.buildTrieRecursive:(JLru/elementcraft/commons/__libraries__/okio/Buffer;ILjava/util/List;IILjava/util/List;)V
            //   559: iload           rangeEnd
            //   561: istore          rangeStart
            //   563: goto            390
            //   566: aload_3         /* node */
            //   567: aload           childNodes
            //   569: checkcast       Lru/elementcraft/commons/__libraries__/okio/Source;
            //   572: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeAll:(Lru/elementcraft/commons/__libraries__/okio/Source;)J
            //   575: pop2           
            //   576: goto            861
            //   579: iconst_0       
            //   580: istore          scanByteCount
            //   582: iload           byteStringOffset
            //   584: istore          i
            //   586: aload           from
            //   588: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
            //   591: aload           to
            //   593: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
            //   596: invokestatic    java/lang/Math.min:(II)I
            //   599: istore          15
            //   601: iload           i
            //   603: iload           15
            //   605: if_icmpge       640
            //   608: aload           from
            //   610: iload           i
            //   612: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
            //   615: aload           to
            //   617: iload           i
            //   619: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
            //   622: if_icmpne       631
            //   625: iinc            scanByteCount, 1
            //   628: goto            634
            //   631: goto            640
            //   634: iinc            i, 1
            //   637: goto            601
            //   640: lload_1         /* nodeOffset */
            //   641: aload_0         /* this */
            //   642: aload_3         /* node */
            //   643: invokespecial   ru/elementcraft/commons/__libraries__/okio/Options$Companion.getIntCount:(Lru/elementcraft/commons/__libraries__/okio/Buffer;)J
            //   646: ladd           
            //   647: iconst_2       
            //   648: i2l            
            //   649: ladd           
            //   650: iload           scanByteCount
            //   652: i2l            
            //   653: ladd           
            //   654: lconst_1       
            //   655: ladd           
            //   656: lstore          childNodesOffset
            //   658: aload_3         /* node */
            //   659: iload           scanByteCount
            //   661: ineg           
            //   662: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeInt:(I)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   665: pop            
            //   666: aload_3         /* node */
            //   667: iload           prefixIndex
            //   669: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeInt:(I)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   672: pop            
            //   673: iload           byteStringOffset
            //   675: istore          i
            //   677: iload           byteStringOffset
            //   679: iload           scanByteCount
            //   681: iadd           
            //   682: istore          17
            //   684: iload           i
            //   686: iload           17
            //   688: if_icmpge       724
            //   691: aload_3         /* node */
            //   692: aload           from
            //   694: iload           i
            //   696: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
            //   699: istore          18
            //   701: sipush          255
            //   704: istore          other$iv
            //   706: iconst_0       
            //   707: istore          $i$f$and
            //   709: iload           $this$and$iv
            //   711: iload           other$iv
            //   713: iand           
            //   714: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeInt:(I)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   717: pop            
            //   718: iinc            i, 1
            //   721: goto            684
            //   724: iload           fromIndex
            //   726: iconst_1       
            //   727: iadd           
            //   728: iload           toIndex
            //   730: if_icmpne       804
            //   733: iload           byteStringOffset
            //   735: iload           scanByteCount
            //   737: iadd           
            //   738: aload           byteStrings
            //   740: iload           fromIndex
            //   742: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   747: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
            //   750: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
            //   753: if_icmpne       760
            //   756: iconst_1       
            //   757: goto            761
            //   760: iconst_0       
            //   761: ifne            781
            //   764: ldc             "Check failed."
            //   766: astore          17
            //   768: new             Ljava/lang/IllegalStateException;
            //   771: dup            
            //   772: aload           17
            //   774: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //   777: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
            //   780: athrow         
            //   781: aload_3         /* node */
            //   782: aload           indexes
            //   784: iload           fromIndex
            //   786: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
            //   791: checkcast       Ljava/lang/Number;
            //   794: invokevirtual   java/lang/Number.intValue:()I
            //   797: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeInt:(I)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   800: pop            
            //   801: goto            861
            //   804: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   807: dup            
            //   808: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
            //   811: astore          childNodes
            //   813: aload_3         /* node */
            //   814: iconst_m1      
            //   815: lload           childNodesOffset
            //   817: aload_0         /* this */
            //   818: aload           childNodes
            //   820: invokespecial   ru/elementcraft/commons/__libraries__/okio/Options$Companion.getIntCount:(Lru/elementcraft/commons/__libraries__/okio/Buffer;)J
            //   823: ladd           
            //   824: l2i            
            //   825: imul           
            //   826: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeInt:(I)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   829: pop            
            //   830: aload_0         /* this */
            //   831: lload           childNodesOffset
            //   833: aload           childNodes
            //   835: iload           byteStringOffset
            //   837: iload           scanByteCount
            //   839: iadd           
            //   840: aload           byteStrings
            //   842: iload           fromIndex
            //   844: iload           toIndex
            //   846: aload           indexes
            //   848: invokespecial   ru/elementcraft/commons/__libraries__/okio/Options$Companion.buildTrieRecursive:(JLru/elementcraft/commons/__libraries__/okio/Buffer;ILjava/util/List;IILjava/util/List;)V
            //   851: aload_3         /* node */
            //   852: aload           childNodes
            //   854: checkcast       Lru/elementcraft/commons/__libraries__/okio/Source;
            //   857: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeAll:(Lru/elementcraft/commons/__libraries__/okio/Source;)J
            //   860: pop2           
            //   861: return         
            //    Signature:
            //  (JLru/elementcraft/commons/__libraries__/okio/Buffer;ILjava/util/List<+Lru/elementcraft/commons/__libraries__/okio/ByteString;>;IILjava/util/List<Ljava/lang/Integer;>;)V
            //    StackMapTable: 00 23 0B 40 01 13 FC 00 03 01 1E 40 01 13 05 FE 00 50 07 00 3A 07 00 3A 01 FD 00 19 01 01 30 05 FF 00 23 00 0F 07 00 02 04 07 00 A6 01 07 00 54 01 01 07 00 54 01 07 00 3A 07 00 3A 01 01 04 01 00 00 FC 00 38 01 15 FA 00 05 FF 00 0C 00 10 07 00 02 04 07 00 A6 01 07 00 54 01 01 07 00 54 01 07 00 3A 07 00 3A 01 01 04 07 00 A6 01 00 00 FE 00 23 01 01 01 23 05 35 24 F8 00 06 FF 00 0C 00 0C 07 00 02 04 07 00 A6 01 07 00 54 01 01 07 00 54 01 07 00 3A 07 00 3A 01 00 00 FE 00 15 01 01 01 1D 02 05 FF 00 2B 00 10 07 00 02 04 07 00 A6 01 07 00 54 01 01 07 00 54 01 07 00 3A 07 00 3A 01 01 04 01 01 00 00 27 23 40 01 13 16 FF 00 38 00 10 07 00 02 04 07 00 A6 01 07 00 54 01 01 07 00 54 01 07 00 3A 07 00 3A 01 01 04 00 01 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final long getIntCount(final Buffer $this$intCount) {
            return $this$intCount.size() / 4;
        }
    }
}
