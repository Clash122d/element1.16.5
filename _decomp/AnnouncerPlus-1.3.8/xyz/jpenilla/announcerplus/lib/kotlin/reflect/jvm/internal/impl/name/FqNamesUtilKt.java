// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name;

import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nFqNamesUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FqNamesUtil.kt\norg/jetbrains/kotlin/name/FqNamesUtilKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n535#2:87\n520#2,6:88\n1#3:94\n*S KotlinDebug\n*F\n+ 1 FqNamesUtil.kt\norg/jetbrains/kotlin/name/FqNamesUtilKt\n*L\n73#1:87\n73#1:88,6\n*E\n" })
public final class FqNamesUtilKt
{
    public static final boolean isSubpackageOf(@NotNull final FqName $this$isSubpackageOf, @NotNull final FqName packageName) {
        Intrinsics.checkNotNullParameter($this$isSubpackageOf, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        boolean subpackage;
        if (Intrinsics.areEqual($this$isSubpackageOf, packageName)) {
            subpackage = true;
        }
        else if (packageName.isRoot()) {
            subpackage = true;
        }
        else {
            final String string = $this$isSubpackageOf.asString();
            Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
            final String string2 = packageName.asString();
            Intrinsics.checkNotNullExpressionValue(string2, "asString(...)");
            subpackage = isSubpackageOf(string, string2);
        }
        return subpackage;
    }
    
    public static final boolean isChildOf(@NotNull final FqName $this$isChildOf, @NotNull final FqName packageName) {
        Intrinsics.checkNotNullParameter($this$isChildOf, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return Intrinsics.areEqual(parentOrNull($this$isChildOf), packageName);
    }
    
    private static final boolean isSubpackageOf(final String subpackageNameStr, final String packageNameStr) {
        return StringsKt__StringsJVMKt.startsWith$default(subpackageNameStr, packageNameStr, false, 2, null) && subpackageNameStr.charAt(packageNameStr.length()) == '.';
    }
    
    @NotNull
    public static final FqName tail(@NotNull final FqName $this$tail, @NotNull final FqName prefix) {
        Intrinsics.checkNotNullParameter($this$tail, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        FqName root;
        if (!isSubpackageOf($this$tail, prefix) || prefix.isRoot()) {
            root = $this$tail;
        }
        else if (Intrinsics.areEqual($this$tail, prefix)) {
            Intrinsics.checkNotNullExpressionValue(root = FqName.ROOT, "ROOT");
        }
        else {
            final String substring;
            root = new FqName(substring);
            final String string = $this$tail.asString();
            Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
            substring = string.substring(prefix.asString().length() + 1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        }
        return root;
    }
    
    @Nullable
    public static final FqName parentOrNull(@NotNull final FqName $this$parentOrNull) {
        Intrinsics.checkNotNullParameter($this$parentOrNull, "<this>");
        return $this$parentOrNull.isRoot() ? null : $this$parentOrNull.parent();
    }
    
    public static final boolean isValidJavaFqName(@Nullable final String qualifiedName) {
        if (qualifiedName == null) {
            return false;
        }
        State state = State.BEGINNING;
        for (int i = 0; i < qualifiedName.length(); ++i) {
            final char c = qualifiedName.charAt(i);
            switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                case 1:
                case 2: {
                    if (!Character.isJavaIdentifierStart(c)) {
                        return false;
                    }
                    state = State.MIDDLE;
                    break;
                }
                case 3: {
                    if (c == '.') {
                        state = State.AFTER_DOT;
                        break;
                    }
                    if (!Character.isJavaIdentifierPart(c)) {
                        return false;
                    }
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return state != State.AFTER_DOT;
    }
    
    @Nullable
    public static final <V> V findValueForMostSpecificFqname(@NotNull final FqName $this$findValueForMostSpecificFqname, @NotNull final Map<FqName, ? extends V> values) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* values */
        //     7: ldc             "values"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* values */
        //    13: astore_3        /* $this$filter$iv */
        //    14: iconst_0       
        //    15: istore          $i$f$filter
        //    17: aload_3         /* $this$filter$iv */
        //    18: astore          5
        //    20: new             Ljava/util/LinkedHashMap;
        //    23: dup            
        //    24: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    27: checkcast       Ljava/util/Map;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$filterTo
        //    35: aload           $this$filterTo$iv$iv
        //    37: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    42: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    47: astore          8
        //    49: aload           8
        //    51: invokeinterface java/util/Iterator.hasNext:()Z
        //    56: ifeq            141
        //    59: aload           8
        //    61: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    66: checkcast       Ljava/util/Map$Entry;
        //    69: astore          element$iv$iv
        //    71: aload           element$iv$iv
        //    73: astore          10
        //    75: iconst_0       
        //    76: istore          $i$a$-filter-FqNamesUtilKt$findValueForMostSpecificFqname$suitableItems$1
        //    78: aload           10
        //    80: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    85: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    88: astore          fqName
        //    90: aload_0         /* $this$findValueForMostSpecificFqname */
        //    91: aload           fqName
        //    93: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    96: ifne            108
        //    99: aload_0         /* $this$findValueForMostSpecificFqname */
        //   100: aload           fqName
        //   102: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.isChildOf:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Z
        //   105: ifeq            112
        //   108: iconst_1       
        //   109: goto            113
        //   112: iconst_0       
        //   113: ifeq            49
        //   116: aload           destination$iv$iv
        //   118: aload           element$iv$iv
        //   120: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   125: aload           element$iv$iv
        //   127: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   132: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   137: pop            
        //   138: goto            49
        //   141: aload           destination$iv$iv
        //   143: nop            
        //   144: astore_3        /* $this$filter$iv */
        //   145: aload_3        
        //   146: astore          it
        //   148: iconst_0       
        //   149: istore          $i$a$-takeIf-FqNamesUtilKt$findValueForMostSpecificFqname$suitableItems$2
        //   151: aload           it
        //   153: invokeinterface java/util/Map.isEmpty:()Z
        //   158: ifne            165
        //   161: iconst_1       
        //   162: goto            166
        //   165: iconst_0       
        //   166: nop            
        //   167: ifeq            174
        //   170: aload_3        
        //   171: goto            175
        //   174: aconst_null    
        //   175: dup            
        //   176: ifnonnull       182
        //   179: pop            
        //   180: aconst_null    
        //   181: areturn        
        //   182: astore_2        /* suitableItems */
        //   183: aload_2         /* suitableItems */
        //   184: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   189: checkcast       Ljava/lang/Iterable;
        //   192: astore          4
        //   194: aload           4
        //   196: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   201: astore          5
        //   203: aload           5
        //   205: invokeinterface java/util/Iterator.hasNext:()Z
        //   210: ifne            217
        //   213: aconst_null    
        //   214: goto            349
        //   217: aload           5
        //   219: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   224: astore          6
        //   226: aload           5
        //   228: invokeinterface java/util/Iterator.hasNext:()Z
        //   233: ifne            241
        //   236: aload           6
        //   238: goto            349
        //   241: aload           6
        //   243: checkcast       Ljava/util/Map$Entry;
        //   246: astore          7
        //   248: iconst_0       
        //   249: istore          $i$a$-minByOrNull-FqNamesUtilKt$findValueForMostSpecificFqname$1
        //   251: aload           7
        //   253: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   258: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   261: astore          fqName
        //   263: aload           fqName
        //   265: aload_0         /* $this$findValueForMostSpecificFqname */
        //   266: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   269: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //   272: invokevirtual   java/lang/String.length:()I
        //   275: istore          7
        //   277: aload           5
        //   279: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   284: astore          8
        //   286: aload           8
        //   288: checkcast       Ljava/util/Map$Entry;
        //   291: astore          9
        //   293: iconst_0       
        //   294: istore          $i$a$-minByOrNull-FqNamesUtilKt$findValueForMostSpecificFqname$1
        //   296: aload           9
        //   298: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   303: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   306: astore          fqName
        //   308: aload           fqName
        //   310: aload_0         /* $this$findValueForMostSpecificFqname */
        //   311: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   314: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //   317: invokevirtual   java/lang/String.length:()I
        //   320: istore          9
        //   322: iload           7
        //   324: iload           9
        //   326: if_icmple       337
        //   329: aload           8
        //   331: astore          6
        //   333: iload           9
        //   335: istore          7
        //   337: aload           5
        //   339: invokeinterface java/util/Iterator.hasNext:()Z
        //   344: ifne            277
        //   347: aload           6
        //   349: checkcast       Ljava/util/Map$Entry;
        //   352: dup            
        //   353: ifnull          364
        //   356: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   361: goto            366
        //   364: pop            
        //   365: aconst_null    
        //   366: areturn        
        //    Signature:
        //  <V:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Ljava/util/Map<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;+TV;>;)TV;
        //    StackMapTable: 00 11 FF 00 31 00 09 07 00 23 00 00 00 00 00 07 00 0C 00 07 00 A8 00 00 FC 00 3A 07 00 0A 03 40 01 F8 00 1B FF 00 17 00 04 07 00 23 00 00 07 00 0C 00 00 40 01 F8 00 07 40 07 00 0C 46 07 00 0C FF 00 22 00 06 07 00 23 00 00 00 00 07 00 A8 00 00 FC 00 17 07 00 04 FC 00 23 01 3B FF 00 0B 00 00 00 01 07 00 04 4E 07 00 0A 41 07 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
