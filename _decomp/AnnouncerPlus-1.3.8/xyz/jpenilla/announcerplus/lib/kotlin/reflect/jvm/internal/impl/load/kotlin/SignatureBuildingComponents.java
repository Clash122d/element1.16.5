// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.List;
import java.util.Arrays;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nSignatureBuildingComponents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponents\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,39:1\n11102#2:40\n11437#2,3:41\n11437#2,3:46\n37#3,2:44\n*S KotlinDebug\n*F\n+ 1 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponents\n*L\n20#1:40\n20#1:41,3\n25#1:46,3\n20#1:44,2\n*E\n" })
public final class SignatureBuildingComponents
{
    @NotNull
    public static final SignatureBuildingComponents INSTANCE;
    
    private SignatureBuildingComponents() {
    }
    
    @NotNull
    public final String javaLang(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return "java/lang/" + name;
    }
    
    @NotNull
    public final String javaUtil(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return "java/util/" + name;
    }
    
    @NotNull
    public final String javaFunction(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return "java/util/function/" + name;
    }
    
    @NotNull
    public final String[] constructors(@NotNull final String... signatures) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "signatures"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* signatures */
        //     7: astore_2        /* $this$map$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$map */
        //    10: aload_2         /* $this$map$iv */
        //    11: astore          4
        //    13: new             Ljava/util/ArrayList;
        //    16: dup            
        //    17: aload_2         /* $this$map$iv */
        //    18: arraylength    
        //    19: invokespecial   java/util/ArrayList.<init>:(I)V
        //    22: checkcast       Ljava/util/Collection;
        //    25: astore          destination$iv$iv
        //    27: iconst_0       
        //    28: istore          $i$f$mapTo
        //    30: iconst_0       
        //    31: istore          7
        //    33: aload           $this$mapTo$iv$iv
        //    35: arraylength    
        //    36: istore          8
        //    38: iload           7
        //    40: iload           8
        //    42: if_icmpge       103
        //    45: aload           $this$mapTo$iv$iv
        //    47: iload           7
        //    49: aaload         
        //    50: astore          item$iv$iv
        //    52: aload           destination$iv$iv
        //    54: aload           item$iv$iv
        //    56: astore          10
        //    58: astore          12
        //    60: iconst_0       
        //    61: istore          $i$a$-map-SignatureBuildingComponents$constructors$1
        //    63: new             Ljava/lang/StringBuilder;
        //    66: dup            
        //    67: invokespecial   java/lang/StringBuilder.<init>:()V
        //    70: ldc             "<init>("
        //    72: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    75: aload           it
        //    77: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    80: ldc             ")V"
        //    82: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    85: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    88: aload           12
        //    90: swap           
        //    91: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    96: pop            
        //    97: iinc            7, 1
        //   100: goto            38
        //   103: aload           destination$iv$iv
        //   105: checkcast       Ljava/util/List;
        //   108: nop            
        //   109: checkcast       Ljava/util/Collection;
        //   112: astore_2       
        //   113: nop            
        //   114: iconst_0       
        //   115: istore_3        /* $i$f$toTypedArray */
        //   116: aload_2         /* $this$toTypedArray$iv */
        //   117: astore          thisCollection$iv
        //   119: aload           thisCollection$iv
        //   121: iconst_0       
        //   122: anewarray       Ljava/lang/String;
        //   125: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   130: checkcast       [Ljava/lang/String;
        //   133: areturn        
        //    StackMapTable: 00 02 FF 00 26 00 09 00 00 00 00 07 00 3B 07 00 39 00 01 01 00 00 FF 00 40 00 06 00 00 00 00 00 07 00 39 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final Set<String> inJavaLang(@NotNull final String name, @NotNull final String... signatures) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        return this.inClass(this.javaLang(name), (String[])Arrays.copyOf(signatures, signatures.length));
    }
    
    @NotNull
    public final Set<String> inJavaUtil(@NotNull final String name, @NotNull final String... signatures) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        return this.inClass(this.javaUtil(name), (String[])Arrays.copyOf(signatures, signatures.length));
    }
    
    @NotNull
    public final Set<String> inClass(@NotNull final String internalName, @NotNull final String... signatures) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "internalName"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* signatures */
        //     7: ldc             "signatures"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* signatures */
        //    13: astore_3       
        //    14: new             Ljava/util/LinkedHashSet;
        //    17: dup            
        //    18: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    21: checkcast       Ljava/util/Collection;
        //    24: astore          destination$iv
        //    26: iconst_0       
        //    27: istore          $i$f$mapTo
        //    29: iconst_0       
        //    30: istore          6
        //    32: aload_3         /* $this$mapTo$iv */
        //    33: arraylength    
        //    34: istore          7
        //    36: iload           6
        //    38: iload           7
        //    40: if_icmpge       99
        //    43: aload_3         /* $this$mapTo$iv */
        //    44: iload           6
        //    46: aaload         
        //    47: astore          item$iv
        //    49: aload           destination$iv
        //    51: aload           item$iv
        //    53: astore          9
        //    55: astore          11
        //    57: iconst_0       
        //    58: istore          $i$a$-mapTo-SignatureBuildingComponents$inClass$1
        //    60: new             Ljava/lang/StringBuilder;
        //    63: dup            
        //    64: invokespecial   java/lang/StringBuilder.<init>:()V
        //    67: aload_1         /* internalName */
        //    68: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    71: bipush          46
        //    73: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    76: aload           it
        //    78: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    81: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    84: aload           11
        //    86: swap           
        //    87: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    92: pop            
        //    93: iinc            6, 1
        //    96: goto            36
        //    99: aload           destination$iv
        //   101: checkcast       Ljava/util/Set;
        //   104: areturn        
        //    Signature:
        //  (Ljava/lang/String;[Ljava/lang/String;)Ljava/util/Set<Ljava/lang/String;>;
        //    StackMapTable: 00 02 FF 00 24 00 08 00 07 00 47 00 07 00 3B 07 00 39 00 01 01 00 00 FF 00 3E 00 05 00 00 00 00 07 00 39 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final String signature(@NotNull final String internalName, @NotNull final String jvmDescriptor) {
        Intrinsics.checkNotNullParameter(internalName, "internalName");
        Intrinsics.checkNotNullParameter(jvmDescriptor, "jvmDescriptor");
        return internalName + '.' + jvmDescriptor;
    }
    
    @NotNull
    public final String jvmDescriptor(@NotNull final String name, @NotNull final List<String> parameters, @NotNull final String ret) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(ret, "ret");
        return name + '(' + CollectionsKt___CollectionsKt.joinToString$default(parameters, "", null, null, 0, null, SignatureBuildingComponents$$Lambda$0.INSTANCE, 30, null) + ')' + this.escapeClassName(ret);
    }
    
    private final String escapeClassName(final String internalName) {
        return (internalName.length() > 1) ? ('L' + internalName + ';') : internalName;
    }
    
    private static final CharSequence jvmDescriptor$lambda$2(final String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SignatureBuildingComponents.INSTANCE.escapeClassName(it);
    }
    
    static {
        INSTANCE = new SignatureBuildingComponents();
    }
}
