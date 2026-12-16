// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.builtins;

import java.io.InputStream;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

public final class BuiltInsBinaryVersion extends BinaryVersion
{
    @NotNull
    public static final Companion Companion;
    @JvmField
    @NotNull
    public static final BuiltInsBinaryVersion INSTANCE;
    @JvmField
    @NotNull
    public static final BuiltInsBinaryVersion INVALID_VERSION;
    
    public BuiltInsBinaryVersion(@NotNull final int... numbers) {
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        super(Arrays.copyOf(numbers, numbers.length));
    }
    
    public boolean isCompatibleWithCurrentCompilerVersion() {
        return this.isCompatibleTo(BuiltInsBinaryVersion.INSTANCE);
    }
    
    static {
        Companion = new Companion(null);
        INSTANCE = new BuiltInsBinaryVersion(new int[] { 1, 0, 7 });
        INVALID_VERSION = new BuiltInsBinaryVersion(new int[0]);
    }
    
    @SourceDebugExtension({ "SMAP\nBuiltInsBinaryVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInsBinaryVersion.kt\norg/jetbrains/kotlin/metadata/builtins/BuiltInsBinaryVersion$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,40:1\n1557#2:41\n1628#2,3:42\n*S KotlinDebug\n*F\n+ 1 BuiltInsBinaryVersion.kt\norg/jetbrains/kotlin/metadata/builtins/BuiltInsBinaryVersion$Companion\n*L\n36#1:41\n36#1:42,3\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final BuiltInsBinaryVersion readFrom(@NotNull final InputStream stream) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "stream"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: new             Ljava/io/DataInputStream;
            //     9: dup            
            //    10: aload_1         /* stream */
            //    11: invokespecial   java/io/DataInputStream.<init>:(Ljava/io/InputStream;)V
            //    14: astore_2        /* dataInput */
            //    15: new             Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
            //    18: dup            
            //    19: iconst_1       
            //    20: aload_2         /* dataInput */
            //    21: invokevirtual   java/io/DataInputStream.readInt:()I
            //    24: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.<init>:(II)V
            //    27: checkcast       Ljava/lang/Iterable;
            //    30: astore          $this$map$iv
            //    32: iconst_0       
            //    33: istore          $i$f$map
            //    35: aload           $this$map$iv
            //    37: astore          6
            //    39: new             Ljava/util/ArrayList;
            //    42: dup            
            //    43: aload           $this$map$iv
            //    45: bipush          10
            //    47: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    50: invokespecial   java/util/ArrayList.<init>:(I)V
            //    53: checkcast       Ljava/util/Collection;
            //    56: astore          destination$iv$iv
            //    58: iconst_0       
            //    59: istore          $i$f$mapTo
            //    61: aload           $this$mapTo$iv$iv
            //    63: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    68: astore          9
            //    70: aload           9
            //    72: invokeinterface java/util/Iterator.hasNext:()Z
            //    77: ifeq            120
            //    80: aload           9
            //    82: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IntIterator;
            //    85: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IntIterator.nextInt:()I
            //    88: istore          item$iv$iv
            //    90: aload           destination$iv$iv
            //    92: iload           item$iv$iv
            //    94: istore          11
            //    96: astore          13
            //    98: iconst_0       
            //    99: istore          $i$a$-map-BuiltInsBinaryVersion$Companion$readFrom$1
            //   101: aload_2         /* dataInput */
            //   102: invokevirtual   java/io/DataInputStream.readInt:()I
            //   105: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //   108: aload           13
            //   110: swap           
            //   111: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   116: pop            
            //   117: goto            70
            //   120: aload           destination$iv$iv
            //   122: checkcast       Ljava/util/List;
            //   125: nop            
            //   126: checkcast       Ljava/util/Collection;
            //   129: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toIntArray:(Ljava/util/Collection;)[I
            //   132: astore_3       
            //   133: aload_3        
            //   134: aload_3        
            //   135: arraylength    
            //   136: invokestatic    java/util/Arrays.copyOf:([II)[I
            //   139: astore          14
            //   141: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion;
            //   144: dup            
            //   145: aload           14
            //   147: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion.<init>:([I)V
            //   150: areturn        
            //    StackMapTable: 00 02 FF 00 46 00 0A 00 00 07 00 1E 00 00 00 00 07 00 39 00 07 00 3F 00 00 FF 00 31 00 08 00 00 00 00 00 00 00 07 00 39 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
    }
}
