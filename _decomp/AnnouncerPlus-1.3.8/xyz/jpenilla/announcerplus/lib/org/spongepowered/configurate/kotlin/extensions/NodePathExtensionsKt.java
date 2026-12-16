// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.kotlin.extensions;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.ReplaceWith;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.NodePath;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0087\u0002¨\u0006\u0005" }, d2 = { "plus", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/NodePath;", "child", "", "other", "extra-kotlin" })
public final class NodePathExtensionsKt
{
    @Deprecated(message = "This method has been added directly to NodePath", replaceWith = @ReplaceWith(imports = {}, expression = "this.plus(other)"))
    @NotNull
    @java.lang.Deprecated
    public static final NodePath plus(@NotNull final NodePath $this$plus, @NotNull final NodePath other) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$plus"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* other */
        //     7: ldc             "other"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$plus */
        //    13: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/NodePath.size:()I
        //    18: aload_1         /* other */
        //    19: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/NodePath.size:()I
        //    24: iadd           
        //    25: istore_2       
        //    26: iload_2        
        //    27: anewarray       Ljava/lang/Object;
        //    30: astore_3       
        //    31: iconst_0       
        //    32: istore          4
        //    34: iload           4
        //    36: iload_2        
        //    37: if_icmpge       106
        //    40: aload_3        
        //    41: iload           4
        //    43: iload           4
        //    45: istore          5
        //    47: istore          8
        //    49: astore          7
        //    51: iconst_0       
        //    52: istore          $i$a$-<init>-NodePathExtensionsKt$plus$1
        //    54: iload           it
        //    56: aload_0         /* $this$plus */
        //    57: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/NodePath.size:()I
        //    62: if_icmpge       76
        //    65: aload_0         /* $this$plus */
        //    66: iload           it
        //    68: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/NodePath.get:(I)Ljava/lang/Object;
        //    73: goto            91
        //    76: aload_1         /* other */
        //    77: iload           it
        //    79: aload_0         /* $this$plus */
        //    80: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/NodePath.size:()I
        //    85: isub           
        //    86: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/NodePath.get:(I)Ljava/lang/Object;
        //    91: astore          9
        //    93: aload           7
        //    95: iload           8
        //    97: aload           9
        //    99: aastore        
        //   100: iinc            4, 1
        //   103: goto            34
        //   106: aload_3        
        //   107: invokestatic    xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/NodePath.of:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/NodePath;
        //   110: dup            
        //   111: ldc             "NodePath.of(\n        Arr\u2026        }\n        }\n    )"
        //   113: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   116: areturn        
        //    StackMapTable: 00 04 FE 00 22 01 07 00 32 01 FF 00 29 00 09 07 00 2C 07 00 2C 01 07 00 32 01 01 01 07 00 32 01 00 00 4E 07 00 04 FF 00 0E 00 05 07 00 2C 07 00 2C 01 07 00 32 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final NodePath plus(@NotNull final NodePath $this$plus, @NotNull final Object child) {
        Intrinsics.checkNotNullParameter($this$plus, "$this$plus");
        Intrinsics.checkNotNullParameter(child, "child");
        final NodePath withAppendedChild = $this$plus.withAppendedChild(child);
        Intrinsics.checkNotNullExpressionValue(withAppendedChild, "withAppendedChild(child)");
        return withAppendedChild;
    }
}
