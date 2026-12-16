// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nDescriptorRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorRenderer.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererModifier\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,325:1\n3829#2:326\n4344#2,2:327\n*S KotlinDebug\n*F\n+ 1 DescriptorRenderer.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererModifier\n*L\n319#1:326\n319#1:327,2\n*E\n" })
public enum DescriptorRendererModifier
{
    @NotNull
    public static final Companion Companion;
    private final boolean includeByDefault;
    @JvmField
    @NotNull
    public static final Set<DescriptorRendererModifier> ALL_EXCEPT_ANNOTATIONS;
    @JvmField
    @NotNull
    public static final Set<DescriptorRendererModifier> ALL;
    public static final enum DescriptorRendererModifier VISIBILITY;
    public static final enum DescriptorRendererModifier MODALITY;
    public static final enum DescriptorRendererModifier OVERRIDE;
    public static final enum DescriptorRendererModifier ANNOTATIONS;
    public static final enum DescriptorRendererModifier INNER;
    public static final enum DescriptorRendererModifier MEMBER_KIND;
    public static final enum DescriptorRendererModifier DATA;
    public static final enum DescriptorRendererModifier INLINE;
    public static final enum DescriptorRendererModifier EXPECT;
    public static final enum DescriptorRendererModifier ACTUAL;
    public static final enum DescriptorRendererModifier CONST;
    public static final enum DescriptorRendererModifier LATEINIT;
    public static final enum DescriptorRendererModifier FUN;
    public static final enum DescriptorRendererModifier VALUE;
    
    private DescriptorRendererModifier(final boolean includeByDefault) {
        this.includeByDefault = includeByDefault;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: ldc             "VISIBILITY"
        //     6: iconst_0       
        //     7: iconst_1       
        //     8: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    11: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.VISIBILITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    14: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    17: dup            
        //    18: ldc             "MODALITY"
        //    20: iconst_1       
        //    21: iconst_1       
        //    22: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    25: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.MODALITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    28: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    31: dup            
        //    32: ldc             "OVERRIDE"
        //    34: iconst_2       
        //    35: iconst_1       
        //    36: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    39: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.OVERRIDE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    42: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    45: dup            
        //    46: ldc             "ANNOTATIONS"
        //    48: iconst_3       
        //    49: iconst_0       
        //    50: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    53: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.ANNOTATIONS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    56: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    59: dup            
        //    60: ldc             "INNER"
        //    62: iconst_4       
        //    63: iconst_1       
        //    64: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    67: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.INNER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    70: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    73: dup            
        //    74: ldc             "MEMBER_KIND"
        //    76: iconst_5       
        //    77: iconst_1       
        //    78: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    81: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.MEMBER_KIND:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    84: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    87: dup            
        //    88: ldc             "DATA"
        //    90: bipush          6
        //    92: iconst_1       
        //    93: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //    96: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.DATA:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //    99: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   102: dup            
        //   103: ldc             "INLINE"
        //   105: bipush          7
        //   107: iconst_1       
        //   108: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   111: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.INLINE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   114: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   117: dup            
        //   118: ldc             "EXPECT"
        //   120: bipush          8
        //   122: iconst_1       
        //   123: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   126: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.EXPECT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   129: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   132: dup            
        //   133: ldc             "ACTUAL"
        //   135: bipush          9
        //   137: iconst_1       
        //   138: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   141: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.ACTUAL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   144: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   147: dup            
        //   148: ldc             "CONST"
        //   150: bipush          10
        //   152: iconst_1       
        //   153: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   156: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.CONST:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   159: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   162: dup            
        //   163: ldc             "LATEINIT"
        //   165: bipush          11
        //   167: iconst_1       
        //   168: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   171: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.LATEINIT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   174: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   177: dup            
        //   178: ldc             "FUN"
        //   180: bipush          12
        //   182: iconst_1       
        //   183: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   186: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.FUN:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   189: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   192: dup            
        //   193: ldc             "VALUE"
        //   195: bipush          13
        //   197: iconst_1       
        //   198: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.<init>:(Ljava/lang/String;IZ)V
        //   201: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.VALUE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   204: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.$values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   207: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.$VALUES:[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   210: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.$VALUES:[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   213: checkcast       [Ljava/lang/Enum;
        //   216: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntriesKt.enumEntries:([Ljava/lang/Enum;)Lxyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntries;
        //   219: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.$ENTRIES:Lxyz/jpenilla/announcerplus/lib/kotlin/enums/EnumEntries;
        //   222: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier$Companion;
        //   225: dup            
        //   226: aconst_null    
        //   227: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier$Companion.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   230: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier$Companion;
        //   233: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   236: astore_0        /* $this$filter$iv */
        //   237: iconst_0       
        //   238: istore_1        /* $i$f$filter */
        //   239: aload_0         /* $this$filter$iv */
        //   240: astore_2       
        //   241: new             Ljava/util/ArrayList;
        //   244: dup            
        //   245: invokespecial   java/util/ArrayList.<init>:()V
        //   248: checkcast       Ljava/util/Collection;
        //   251: astore_3        /* destination$iv$iv */
        //   252: iconst_0       
        //   253: istore          $i$f$filterTo
        //   255: iconst_0       
        //   256: istore          5
        //   258: aload_2         /* $this$filterTo$iv$iv */
        //   259: arraylength    
        //   260: istore          6
        //   262: iload           5
        //   264: iload           6
        //   266: if_icmpge       305
        //   269: aload_2         /* $this$filterTo$iv$iv */
        //   270: iload           5
        //   272: aaload         
        //   273: astore          element$iv$iv
        //   275: aload           element$iv$iv
        //   277: astore          it
        //   279: iconst_0       
        //   280: istore          $i$a$-filter-DescriptorRendererModifier$Companion$ALL_EXCEPT_ANNOTATIONS$1
        //   282: aload           it
        //   284: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.includeByDefault:Z
        //   287: ifeq            299
        //   290: aload_3         /* destination$iv$iv */
        //   291: aload           element$iv$iv
        //   293: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   298: pop            
        //   299: iinc            5, 1
        //   302: goto            262
        //   305: aload_3         /* destination$iv$iv */
        //   306: checkcast       Ljava/util/List;
        //   309: nop            
        //   310: checkcast       Ljava/lang/Iterable;
        //   313: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   316: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS:Ljava/util/Set;
        //   319: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier;
        //   322: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.toSet:([Ljava/lang/Object;)Ljava/util/Set;
        //   325: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererModifier.ALL:Ljava/util/Set;
        //   328: return         
        //    StackMapTable: 00 03 FF 01 06 00 07 00 00 07 00 40 07 00 8D 00 01 01 00 00 24 FF 00 05 00 04 00 00 00 07 00 8D 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
