// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nUnsignedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnsignedType.kt\norg/jetbrains/kotlin/builtins/UnsignedTypes\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,122:1\n11102#2:123\n11437#2,3:124\n11102#2:127\n11437#2,3:128\n11437#2,3:131\n*S KotlinDebug\n*F\n+ 1 UnsignedType.kt\norg/jetbrains/kotlin/builtins/UnsignedTypes\n*L\n36#1:123\n36#1:124,3\n37#1:127\n37#1:128,3\n47#1:131,3\n*E\n" })
public final class UnsignedTypes
{
    @NotNull
    public static final UnsignedTypes INSTANCE;
    @NotNull
    private static final Set<Name> unsignedTypeNames;
    @NotNull
    private static final Set<Name> unsignedArrayTypeNames;
    @NotNull
    private static final HashMap<ClassId, ClassId> arrayClassIdToUnsignedClassId;
    @NotNull
    private static final HashMap<ClassId, ClassId> unsignedClassIdToArrayClassId;
    @NotNull
    private static final HashMap<UnsignedArrayType, Name> unsignedArrayTypeToArrayCall;
    @NotNull
    private static final Set<Name> arrayClassesShortNames;
    
    private UnsignedTypes() {
    }
    
    public final boolean isShortNameOfUnsignedArray(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return UnsignedTypes.arrayClassesShortNames.contains(name);
    }
    
    @Nullable
    public final ClassId getUnsignedClassIdByArrayClassId(@NotNull final ClassId arrayClassId) {
        Intrinsics.checkNotNullParameter(arrayClassId, "arrayClassId");
        return UnsignedTypes.arrayClassIdToUnsignedClassId.get(arrayClassId);
    }
    
    @JvmStatic
    public static final boolean isUnsignedType(@NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (TypeUtils.noExpectedType(type)) {
            return false;
        }
        final ClassifierDescriptor declarationDescriptor = type.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor == null) {
            return false;
        }
        final ClassifierDescriptor descriptor = declarationDescriptor;
        return UnsignedTypes.INSTANCE.isUnsignedClass(descriptor);
    }
    
    public final boolean isUnsignedClass(@NotNull final DeclarationDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final DeclarationDescriptor container = descriptor.getContainingDeclaration();
        return container instanceof PackageFragmentDescriptor && Intrinsics.areEqual(((PackageFragmentDescriptor)container).getFqName(), StandardNames.BUILT_INS_PACKAGE_FQ_NAME) && UnsignedTypes.unsignedTypeNames.contains(descriptor.getName());
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.<init>:()V
        //     7: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes;
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType;
        //    13: astore_0        /* $this$map$iv */
        //    14: iconst_0       
        //    15: istore_1        /* $i$f$map */
        //    16: aload_0         /* $this$map$iv */
        //    17: astore_2       
        //    18: new             Ljava/util/ArrayList;
        //    21: dup            
        //    22: aload_0         /* $this$map$iv */
        //    23: arraylength    
        //    24: invokespecial   java/util/ArrayList.<init>:(I)V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore_3        /* destination$iv$iv */
        //    31: iconst_0       
        //    32: istore          $i$f$mapTo
        //    34: iconst_0       
        //    35: istore          5
        //    37: aload_2         /* $this$mapTo$iv$iv */
        //    38: arraylength    
        //    39: istore          6
        //    41: iload           5
        //    43: iload           6
        //    45: if_icmpge       84
        //    48: aload_2         /* $this$mapTo$iv$iv */
        //    49: iload           5
        //    51: aaload         
        //    52: astore          item$iv$iv
        //    54: aload_3         /* destination$iv$iv */
        //    55: aload           item$iv$iv
        //    57: astore          8
        //    59: astore          10
        //    61: iconst_0       
        //    62: istore          $i$a$-map-UnsignedTypes$unsignedTypeNames$1
        //    64: aload           it
        //    66: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getTypeName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    69: aload           10
        //    71: swap           
        //    72: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    77: pop            
        //    78: iinc            5, 1
        //    81: goto            41
        //    84: aload_3         /* destination$iv$iv */
        //    85: checkcast       Ljava/util/List;
        //    88: nop            
        //    89: checkcast       Ljava/lang/Iterable;
        //    92: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //    95: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.unsignedTypeNames:Ljava/util/Set;
        //    98: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedArrayType.values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedArrayType;
        //   101: astore_0        /* $this$map$iv */
        //   102: iconst_0       
        //   103: istore_1        /* $i$f$map */
        //   104: aload_0         /* $this$map$iv */
        //   105: astore_2       
        //   106: new             Ljava/util/ArrayList;
        //   109: dup            
        //   110: aload_0         /* $this$map$iv */
        //   111: arraylength    
        //   112: invokespecial   java/util/ArrayList.<init>:(I)V
        //   115: checkcast       Ljava/util/Collection;
        //   118: astore_3        /* destination$iv$iv */
        //   119: iconst_0       
        //   120: istore          $i$f$mapTo
        //   122: iconst_0       
        //   123: istore          5
        //   125: aload_2         /* $this$mapTo$iv$iv */
        //   126: arraylength    
        //   127: istore          6
        //   129: iload           5
        //   131: iload           6
        //   133: if_icmpge       172
        //   136: aload_2         /* $this$mapTo$iv$iv */
        //   137: iload           5
        //   139: aaload         
        //   140: astore          item$iv$iv
        //   142: aload_3         /* destination$iv$iv */
        //   143: aload           item$iv$iv
        //   145: astore          8
        //   147: astore          10
        //   149: iconst_0       
        //   150: istore          $i$a$-map-UnsignedTypes$unsignedArrayTypeNames$1
        //   152: aload           it
        //   154: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedArrayType.getTypeName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   157: aload           10
        //   159: swap           
        //   160: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   165: pop            
        //   166: iinc            5, 1
        //   169: goto            129
        //   172: aload_3         /* destination$iv$iv */
        //   173: checkcast       Ljava/util/List;
        //   176: nop            
        //   177: checkcast       Ljava/lang/Iterable;
        //   180: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   183: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.unsignedArrayTypeNames:Ljava/util/Set;
        //   186: new             Ljava/util/HashMap;
        //   189: dup            
        //   190: invokespecial   java/util/HashMap.<init>:()V
        //   193: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.arrayClassIdToUnsignedClassId:Ljava/util/HashMap;
        //   196: new             Ljava/util/HashMap;
        //   199: dup            
        //   200: invokespecial   java/util/HashMap.<init>:()V
        //   203: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.unsignedClassIdToArrayClassId:Ljava/util/HashMap;
        //   206: iconst_4       
        //   207: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   210: astore_0       
        //   211: aload_0        
        //   212: iconst_0       
        //   213: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedArrayType.UBYTEARRAY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedArrayType;
        //   216: ldc             "ubyteArrayOf"
        //   218: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   221: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   224: aastore        
        //   225: aload_0        
        //   226: iconst_1       
        //   227: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedArrayType.USHORTARRAY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedArrayType;
        //   230: ldc             "ushortArrayOf"
        //   232: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   235: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   238: aastore        
        //   239: aload_0        
        //   240: iconst_2       
        //   241: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedArrayType.UINTARRAY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedArrayType;
        //   244: ldc             "uintArrayOf"
        //   246: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   249: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   252: aastore        
        //   253: aload_0        
        //   254: iconst_3       
        //   255: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedArrayType.ULONGARRAY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedArrayType;
        //   258: ldc             "ulongArrayOf"
        //   260: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   263: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   266: aastore        
        //   267: aload_0        
        //   268: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.hashMapOf:([Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;)Ljava/util/HashMap;
        //   271: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.unsignedArrayTypeToArrayCall:Ljava/util/HashMap;
        //   274: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType;
        //   277: astore_0       
        //   278: new             Ljava/util/LinkedHashSet;
        //   281: dup            
        //   282: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   285: checkcast       Ljava/util/Set;
        //   288: checkcast       Ljava/util/Collection;
        //   291: astore_1       
        //   292: nop            
        //   293: iconst_0       
        //   294: istore_2        /* $i$f$mapTo */
        //   295: iconst_0       
        //   296: istore_3       
        //   297: aload_0         /* $this$mapTo$iv */
        //   298: arraylength    
        //   299: istore          4
        //   301: iload_3        
        //   302: iload           4
        //   304: if_icmpge       345
        //   307: aload_0         /* $this$mapTo$iv */
        //   308: iload_3        
        //   309: aaload         
        //   310: astore          item$iv
        //   312: aload_1         /* destination$iv */
        //   313: aload           item$iv
        //   315: astore          6
        //   317: astore          10
        //   319: iconst_0       
        //   320: istore          $i$a$-mapTo-UnsignedTypes$arrayClassesShortNames$1
        //   322: aload           it
        //   324: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getArrayClassId:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   327: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   330: aload           10
        //   332: swap           
        //   333: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   338: pop            
        //   339: iinc            3, 1
        //   342: goto            301
        //   345: aload_1         /* destination$iv */
        //   346: checkcast       Ljava/util/Set;
        //   349: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.arrayClassesShortNames:Ljava/util/Set;
        //   352: nop            
        //   353: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType;
        //   356: astore_0       
        //   357: iconst_0       
        //   358: istore_1       
        //   359: aload_0        
        //   360: arraylength    
        //   361: istore_2       
        //   362: iload_1        
        //   363: iload_2        
        //   364: if_icmpge       417
        //   367: aload_0        
        //   368: iload_1        
        //   369: aaload         
        //   370: astore_3        /* unsignedType */
        //   371: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.arrayClassIdToUnsignedClassId:Ljava/util/HashMap;
        //   374: checkcast       Ljava/util/Map;
        //   377: aload_3         /* unsignedType */
        //   378: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getArrayClassId:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   381: aload_3         /* unsignedType */
        //   382: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getClassId:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   385: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   390: pop            
        //   391: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.unsignedClassIdToArrayClassId:Ljava/util/HashMap;
        //   394: checkcast       Ljava/util/Map;
        //   397: aload_3         /* unsignedType */
        //   398: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getClassId:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   401: aload_3         /* unsignedType */
        //   402: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getArrayClassId:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   405: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   410: pop            
        //   411: iinc            1, 1
        //   414: goto            362
        //   417: return         
        //    StackMapTable: 00 08 FF 00 29 00 07 00 00 07 00 8F 07 00 8D 00 01 01 00 00 FF 00 2A 00 04 00 00 00 07 00 8D 00 00 FF 00 2C 00 07 00 00 07 00 A6 07 00 8D 00 01 01 00 00 FF 00 2A 00 04 00 00 00 07 00 8D 00 00 FF 00 80 00 05 07 00 8F 07 00 8D 00 01 01 00 00 FF 00 2B 00 02 00 07 00 8D 00 00 FF 00 10 00 03 07 00 8F 01 01 00 00 F8 00 36
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
