// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nPackagePartScopeCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackagePartScopeCache.kt\norg/jetbrains/kotlin/descriptors/runtime/components/PackagePartScopeCache\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,42:1\n72#2,2:43\n1611#3,9:45\n1863#3:54\n1864#3:56\n1620#3:57\n1611#3,9:58\n1863#3:67\n1864#3:69\n1620#3:70\n1#4:55\n1#4:68\n1#4:71\n*S KotlinDebug\n*F\n+ 1 PackagePartScopeCache.kt\norg/jetbrains/kotlin/descriptors/runtime/components/PackagePartScopeCache\n*L\n22#1:43,2\n27#1:45,9\n27#1:54\n27#1:56\n27#1:57\n35#1:58,9\n35#1:67\n35#1:69\n35#1:70\n27#1:55\n35#1:68\n22#1:71\n*E\n" })
public final class PackagePartScopeCache
{
    @NotNull
    private final DeserializedDescriptorResolver resolver;
    @NotNull
    private final ReflectKotlinClassFinder kotlinClassFinder;
    @NotNull
    private final ConcurrentHashMap<ClassId, MemberScope> cache;
    
    public PackagePartScopeCache(@NotNull final DeserializedDescriptorResolver resolver, @NotNull final ReflectKotlinClassFinder kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "xyz.jpenilla.announcerplus.lib.kotlinClassFinder");
        this.resolver = resolver;
        this.kotlinClassFinder = kotlinClassFinder;
        this.cache = new ConcurrentHashMap<ClassId, MemberScope>();
    }
    
    @NotNull
    public final MemberScope getPackagePartScope(@NotNull final ReflectKotlinClass fileClass) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "fileClass"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/PackagePartScopeCache.cache:Ljava/util/concurrent/ConcurrentHashMap;
        //    10: checkcast       Ljava/util/concurrent/ConcurrentMap;
        //    13: astore_2       
        //    14: aload_1         /* fileClass */
        //    15: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectKotlinClass.getClassId:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //    18: astore_3        /* key$iv */
        //    19: iconst_0       
        //    20: istore          $i$f$getOrPut
        //    22: aload_2         /* $this$getOrPut$iv */
        //    23: aload_3         /* key$iv */
        //    24: invokeinterface java/util/concurrent/ConcurrentMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    29: dup            
        //    30: ifnonnull       460
        //    33: pop            
        //    34: iconst_0       
        //    35: istore          $i$a$-getOrPut-PackagePartScopeCache$getPackagePartScope$1
        //    37: aload_1         /* fileClass */
        //    38: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectKotlinClass.getClassId:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //    41: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    44: astore          fqName
        //    46: aload_1         /* fileClass */
        //    47: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectKotlinClass.getClassHeader:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader;
        //    50: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
        //    53: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind.MULTIFILE_CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader$Kind;
        //    56: if_acmpne       229
        //    59: aload_1         /* fileClass */
        //    60: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectKotlinClass.getClassHeader:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader;
        //    63: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader.getMultifilePartNames:()Ljava/util/List;
        //    66: checkcast       Ljava/lang/Iterable;
        //    69: astore          $this$mapNotNull$iv
        //    71: iconst_0       
        //    72: istore          $i$f$mapNotNull
        //    74: aload           $this$mapNotNull$iv
        //    76: astore          9
        //    78: new             Ljava/util/ArrayList;
        //    81: dup            
        //    82: invokespecial   java/util/ArrayList.<init>:()V
        //    85: checkcast       Ljava/util/Collection;
        //    88: astore          destination$iv$iv
        //    90: iconst_0       
        //    91: istore          $i$f$mapNotNullTo
        //    93: aload           $this$mapNotNullTo$iv$iv
        //    95: astore          $this$forEach$iv$iv$iv
        //    97: iconst_0       
        //    98: istore          $i$f$forEach
        //   100: aload           $this$forEach$iv$iv$iv
        //   102: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   107: astore          14
        //   109: aload           14
        //   111: invokeinterface java/util/Iterator.hasNext:()Z
        //   116: ifeq            219
        //   119: aload           14
        //   121: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   126: astore          element$iv$iv$iv
        //   128: aload           element$iv$iv$iv
        //   130: astore          element$iv$iv
        //   132: iconst_0       
        //   133: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   135: aload           element$iv$iv
        //   137: checkcast       Ljava/lang/String;
        //   140: astore          partName
        //   142: iconst_0       
        //   143: istore          $i$a$-mapNotNull-PackagePartScopeCache$getPackagePartScope$1$parts$1
        //   145: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   148: aload           partName
        //   150: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName.byInternalName:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;
        //   153: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName.getFqNameForTopLevelClassMaybeWithDollars:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   156: dup            
        //   157: ldc             "getFqNameForTopLevelClassMaybeWithDollars(...)"
        //   159: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   162: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   165: astore          classId
        //   167: aload_0         /* this */
        //   168: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/PackagePartScopeCache.kotlinClassFinder:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectKotlinClassFinder;
        //   171: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinder;
        //   174: aload           classId
        //   176: aload_0         /* this */
        //   177: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/PackagePartScopeCache.resolver:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver;
        //   180: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   183: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getConfiguration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration;
        //   186: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/DeserializationHelpersKt.jvmMetadataVersionOrDefault:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;
        //   189: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinderKt.findKotlinClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinder;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;
        //   192: dup            
        //   193: ifnull          214
        //   196: astore          it$iv$iv
        //   198: iconst_0       
        //   199: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   201: aload           destination$iv$iv
        //   203: aload           it$iv$iv
        //   205: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   210: pop            
        //   211: goto            215
        //   214: pop            
        //   215: nop            
        //   216: goto            109
        //   219: nop            
        //   220: aload           destination$iv$iv
        //   222: checkcast       Ljava/util/List;
        //   225: nop            
        //   226: goto            233
        //   229: aload_1         /* fileClass */
        //   230: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   233: astore          parts
        //   235: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/EmptyPackageFragmentDescriptor;
        //   238: dup            
        //   239: aload_0         /* this */
        //   240: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/PackagePartScopeCache.resolver:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver;
        //   243: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   246: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getModuleDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //   249: aload           fqName
        //   251: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/EmptyPackageFragmentDescriptor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)V
        //   254: astore          packageFragment
        //   256: aload           parts
        //   258: checkcast       Ljava/lang/Iterable;
        //   261: astore          $this$mapNotNull$iv
        //   263: iconst_0       
        //   264: istore          $i$f$mapNotNull
        //   266: aload           $this$mapNotNull$iv
        //   268: astore          11
        //   270: new             Ljava/util/ArrayList;
        //   273: dup            
        //   274: invokespecial   java/util/ArrayList.<init>:()V
        //   277: checkcast       Ljava/util/Collection;
        //   280: astore          destination$iv$iv
        //   282: iconst_0       
        //   283: istore          $i$f$mapNotNullTo
        //   285: aload           $this$mapNotNullTo$iv$iv
        //   287: astore          $this$forEach$iv$iv$iv
        //   289: iconst_0       
        //   290: istore          $i$f$forEach
        //   292: aload           $this$forEach$iv$iv$iv
        //   294: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   299: astore          16
        //   301: aload           16
        //   303: invokeinterface java/util/Iterator.hasNext:()Z
        //   308: ifeq            378
        //   311: aload           16
        //   313: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   318: astore          element$iv$iv$iv
        //   320: aload           element$iv$iv$iv
        //   322: astore          element$iv$iv
        //   324: iconst_0       
        //   325: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   327: aload           element$iv$iv
        //   329: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;
        //   332: astore          part
        //   334: iconst_0       
        //   335: istore          $i$a$-mapNotNull-PackagePartScopeCache$getPackagePartScope$1$scopes$1
        //   337: aload_0         /* this */
        //   338: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/PackagePartScopeCache.resolver:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver;
        //   341: aload           packageFragment
        //   343: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //   346: aload           part
        //   348: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.createKotlinPackagePartScope:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   351: dup            
        //   352: ifnull          373
        //   355: astore          it$iv$iv
        //   357: iconst_0       
        //   358: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   360: aload           destination$iv$iv
        //   362: aload           it$iv$iv
        //   364: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   369: pop            
        //   370: goto            374
        //   373: pop            
        //   374: nop            
        //   375: goto            301
        //   378: nop            
        //   379: aload           destination$iv$iv
        //   381: checkcast       Ljava/util/List;
        //   384: nop            
        //   385: checkcast       Ljava/lang/Iterable;
        //   388: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   391: astore          scopes
        //   393: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope$Companion;
        //   396: new             Ljava/lang/StringBuilder;
        //   399: dup            
        //   400: invokespecial   java/lang/StringBuilder.<init>:()V
        //   403: ldc             "package "
        //   405: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   408: aload           fqName
        //   410: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   413: ldc             " ("
        //   415: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   418: aload_1         /* fileClass */
        //   419: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   422: bipush          41
        //   424: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   427: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   430: aload           scopes
        //   432: checkcast       Ljava/lang/Iterable;
        //   435: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope$Companion.create:(Ljava/lang/String;Ljava/lang/Iterable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   438: astore          default$iv
        //   440: iconst_0       
        //   441: istore          $i$a$-let-MapsKt__MapsJVMKt$getOrPut$1$iv
        //   443: aload_2         /* $this$getOrPut$iv */
        //   444: aload_3         /* key$iv */
        //   445: aload           default$iv
        //   447: invokeinterface java/util/concurrent/ConcurrentMap.putIfAbsent:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   452: dup            
        //   453: ifnonnull       459
        //   456: pop            
        //   457: aload           default$iv
        //   459: nop            
        //   460: nop            
        //   461: dup            
        //   462: ldc             "getOrPut(...)"
        //   464: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   467: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   470: areturn        
        //    StackMapTable: 00 0C FF 00 6D 00 0F 07 00 02 07 00 3F 07 00 3D 07 00 11 00 00 07 00 68 00 00 00 07 00 62 00 00 00 07 00 6A 00 00 F7 00 68 07 00 A9 00 FF 00 03 00 0B 07 00 02 07 00 3F 07 00 3D 07 00 11 00 00 07 00 68 00 00 00 07 00 62 00 00 FF 00 09 00 07 07 00 02 07 00 3F 07 00 3D 07 00 11 00 00 07 00 68 00 00 43 07 00 AB FF 00 43 00 11 07 00 02 07 00 3F 07 00 3D 07 00 11 00 00 07 00 68 07 00 B3 00 00 00 00 07 00 62 00 00 00 07 00 6A 00 00 F7 00 47 07 00 C2 00 FF 00 03 00 0D 00 07 00 3F 07 00 3D 07 00 11 00 00 07 00 68 00 00 00 00 00 07 00 62 00 00 FF 00 50 00 00 00 01 07 00 04 40 07 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
