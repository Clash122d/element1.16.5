// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;

@SourceDebugExtension({ "SMAP\nBuiltInFictitiousFunctionClassFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInFictitiousFunctionClassFactory.kt\norg/jetbrains/kotlin/builtins/functions/BuiltInFictitiousFunctionClassFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n808#2,11:71\n808#2,11:82\n*S KotlinDebug\n*F\n+ 1 BuiltInFictitiousFunctionClassFactory.kt\norg/jetbrains/kotlin/builtins/functions/BuiltInFictitiousFunctionClassFactory\n*L\n55#1:71,11\n59#1:82,11\n*E\n" })
public final class BuiltInFictitiousFunctionClassFactory implements ClassDescriptorFactory
{
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final ModuleDescriptor module;
    
    public BuiltInFictitiousFunctionClassFactory(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.storageManager = storageManager;
        this.module = module;
    }
    
    @Override
    public boolean shouldCreateClass(@NotNull final FqName packageFqName, @NotNull final Name name) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        final String string2 = name.asString();
        Intrinsics.checkNotNullExpressionValue(string2, "asString(...)");
        final String string = string2;
        return (StringsKt__StringsJVMKt.startsWith$default(string, "Function", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(string, "KFunction", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(string, "SuspendFunction", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(string, "KSuspendFunction", false, 2, null)) && FunctionTypeKindExtractor.Companion.getDefault().getFunctionalClassKindWithArity(packageFqName, string) != null;
    }
    
    @Nullable
    @Override
    public ClassDescriptor createClass(@NotNull final ClassId classId) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "classId"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* classId */
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.isLocal:()Z
        //    10: ifne            20
        //    13: aload_1         /* classId */
        //    14: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.isNestedClass:()Z
        //    17: ifeq            22
        //    20: aconst_null    
        //    21: areturn        
        //    22: aload_1         /* classId */
        //    23: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getRelativeClassName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    26: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //    29: astore_2        /* className */
        //    30: aload_2         /* className */
        //    31: checkcast       Ljava/lang/CharSequence;
        //    34: ldc             "Function"
        //    36: checkcast       Ljava/lang/CharSequence;
        //    39: iconst_0       
        //    40: iconst_2       
        //    41: aconst_null    
        //    42: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
        //    45: ifne            50
        //    48: aconst_null    
        //    49: areturn        
        //    50: aload_1         /* classId */
        //    51: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    54: astore_3        /* packageFqName */
        //    55: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor.Companion:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor$Companion;
        //    58: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor$Companion.getDefault:()Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor;
        //    61: aload_3         /* packageFqName */
        //    62: aload_2         /* className */
        //    63: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor.getFunctionalClassKindWithArity:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor$KindWithArity;
        //    66: dup            
        //    67: ifnonnull       73
        //    70: pop            
        //    71: aconst_null    
        //    72: areturn        
        //    73: astore          4
        //    75: aload           4
        //    77: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor$KindWithArity.component1:()Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;
        //    80: astore          kind
        //    82: aload           4
        //    84: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor$KindWithArity.component2:()I
        //    87: istore          arity
        //    89: aload_0         /* this */
        //    90: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory.module:Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //    93: aload_3         /* packageFqName */
        //    94: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getPackage:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/descriptors/PackageViewDescriptor;
        //    99: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PackageViewDescriptor.getFragments:()Ljava/util/List;
        //   104: checkcast       Ljava/lang/Iterable;
        //   107: astore          $this$filterIsInstance$iv
        //   109: iconst_0       
        //   110: istore          $i$f$filterIsInstance
        //   112: aload           $this$filterIsInstance$iv
        //   114: astore          10
        //   116: new             Ljava/util/ArrayList;
        //   119: dup            
        //   120: invokespecial   java/util/ArrayList.<init>:()V
        //   123: checkcast       Ljava/util/Collection;
        //   126: astore          destination$iv$iv
        //   128: iconst_0       
        //   129: istore          $i$f$filterIsInstanceTo
        //   131: aload           $this$filterIsInstanceTo$iv$iv
        //   133: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   138: astore          13
        //   140: aload           13
        //   142: invokeinterface java/util/Iterator.hasNext:()Z
        //   147: ifeq            180
        //   150: aload           13
        //   152: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   157: astore          element$iv$iv
        //   159: aload           element$iv$iv
        //   161: instanceof      Lkotlin/reflect/jvm/internal/impl/builtins/BuiltInsPackageFragment;
        //   164: ifeq            140
        //   167: aload           destination$iv$iv
        //   169: aload           element$iv$iv
        //   171: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   176: pop            
        //   177: goto            140
        //   180: aload           destination$iv$iv
        //   182: checkcast       Ljava/util/List;
        //   185: nop            
        //   186: astore          builtInsFragments
        //   188: aload           builtInsFragments
        //   190: checkcast       Ljava/lang/Iterable;
        //   193: astore          $this$filterIsInstance$iv
        //   195: iconst_0       
        //   196: istore          $i$f$filterIsInstance
        //   198: aload           $this$filterIsInstance$iv
        //   200: astore          12
        //   202: new             Ljava/util/ArrayList;
        //   205: dup            
        //   206: invokespecial   java/util/ArrayList.<init>:()V
        //   209: checkcast       Ljava/util/Collection;
        //   212: astore          destination$iv$iv
        //   214: iconst_0       
        //   215: istore          $i$f$filterIsInstanceTo
        //   217: aload           $this$filterIsInstanceTo$iv$iv
        //   219: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   224: astore          15
        //   226: aload           15
        //   228: invokeinterface java/util/Iterator.hasNext:()Z
        //   233: ifeq            266
        //   236: aload           15
        //   238: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   243: astore          element$iv$iv
        //   245: aload           element$iv$iv
        //   247: instanceof      Lkotlin/reflect/jvm/internal/impl/builtins/FunctionInterfacePackageFragment;
        //   250: ifeq            226
        //   253: aload           destination$iv$iv
        //   255: aload           element$iv$iv
        //   257: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   262: pop            
        //   263: goto            226
        //   266: aload           destination$iv$iv
        //   268: checkcast       Ljava/util/List;
        //   271: nop            
        //   272: invokestatic    kotlin/collections/CollectionsKt.firstOrNull:(Ljava/util/List;)Ljava/lang/Object;
        //   275: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/FunctionInterfacePackageFragment;
        //   278: dup            
        //   279: ifnull          288
        //   282: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/BuiltInsPackageFragment;
        //   285: goto            297
        //   288: pop            
        //   289: aload           builtInsFragments
        //   291: invokestatic    kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   294: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/BuiltInsPackageFragment;
        //   297: astore          containingPackageFragment
        //   299: new             Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
        //   302: dup            
        //   303: aload_0         /* this */
        //   304: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory.storageManager:Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   307: aload           containingPackageFragment
        //   309: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //   312: aload           kind
        //   314: iload           arity
        //   316: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;I)V
        //   319: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   322: areturn        
        //    StackMapTable: 00 0A F9 00 14 FD 00 01 07 00 02 07 00 63 FC 00 1B 07 00 4D FF 00 16 00 04 07 00 02 00 00 07 00 4B 00 01 07 00 11 FF 00 42 00 0E 07 00 02 00 00 00 00 07 00 99 01 00 00 00 00 07 00 93 00 07 00 9B 00 00 F9 00 27 FF 00 2D 00 10 07 00 02 00 00 00 00 07 00 99 01 07 00 AA 00 00 00 00 00 07 00 93 00 07 00 9B 00 00 F9 00 27 FF 00 15 00 08 07 00 02 00 00 00 00 07 00 99 01 07 00 AA 00 01 07 00 AC FF 00 08 00 07 07 00 02 00 00 00 00 07 00 99 01 00 01 07 00 A4
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getAllContributedClassesIfPossible(@NotNull final FqName packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return (Collection)SetsKt__SetsKt.emptySet();
    }
}
