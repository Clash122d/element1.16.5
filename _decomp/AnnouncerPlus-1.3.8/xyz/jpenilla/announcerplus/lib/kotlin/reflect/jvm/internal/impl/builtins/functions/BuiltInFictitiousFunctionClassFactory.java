// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;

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
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* classId */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.isLocal:()Z
        //    10: ifne            20
        //    13: aload_1         /* classId */
        //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.isNestedClass:()Z
        //    17: ifeq            22
        //    20: aconst_null    
        //    21: areturn        
        //    22: aload_1         /* classId */
        //    23: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getRelativeClassName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    26: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //    29: dup            
        //    30: ldc             "asString(...)"
        //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    35: astore_2        /* className */
        //    36: aload_2         /* className */
        //    37: checkcast       Ljava/lang/CharSequence;
        //    40: ldc             "Function"
        //    42: checkcast       Ljava/lang/CharSequence;
        //    45: iconst_0       
        //    46: iconst_2       
        //    47: aconst_null    
        //    48: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
        //    51: ifne            56
        //    54: aconst_null    
        //    55: areturn        
        //    56: aload_1         /* classId */
        //    57: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    60: astore_3        /* packageFqName */
        //    61: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor$Companion;
        //    64: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor$Companion.getDefault:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor;
        //    67: aload_3         /* packageFqName */
        //    68: aload_2         /* className */
        //    69: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor.getFunctionalClassKindWithArity:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor$KindWithArity;
        //    72: dup            
        //    73: ifnonnull       79
        //    76: pop            
        //    77: aconst_null    
        //    78: areturn        
        //    79: astore          4
        //    81: aload           4
        //    83: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor$KindWithArity.component1:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;
        //    86: astore          kind
        //    88: aload           4
        //    90: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor$KindWithArity.component2:()I
        //    93: istore          arity
        //    95: aload_0         /* this */
        //    96: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory.module:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //    99: aload_3         /* packageFqName */
        //   100: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getPackage:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageViewDescriptor;
        //   105: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageViewDescriptor.getFragments:()Ljava/util/List;
        //   110: checkcast       Ljava/lang/Iterable;
        //   113: astore          $this$filterIsInstance$iv
        //   115: iconst_0       
        //   116: istore          $i$f$filterIsInstance
        //   118: aload           $this$filterIsInstance$iv
        //   120: astore          10
        //   122: new             Ljava/util/ArrayList;
        //   125: dup            
        //   126: invokespecial   java/util/ArrayList.<init>:()V
        //   129: checkcast       Ljava/util/Collection;
        //   132: astore          destination$iv$iv
        //   134: iconst_0       
        //   135: istore          $i$f$filterIsInstanceTo
        //   137: aload           $this$filterIsInstanceTo$iv$iv
        //   139: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   144: astore          13
        //   146: aload           13
        //   148: invokeinterface java/util/Iterator.hasNext:()Z
        //   153: ifeq            186
        //   156: aload           13
        //   158: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   163: astore          element$iv$iv
        //   165: aload           element$iv$iv
        //   167: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/BuiltInsPackageFragment;
        //   170: ifeq            146
        //   173: aload           destination$iv$iv
        //   175: aload           element$iv$iv
        //   177: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   182: pop            
        //   183: goto            146
        //   186: aload           destination$iv$iv
        //   188: checkcast       Ljava/util/List;
        //   191: nop            
        //   192: astore          builtInsFragments
        //   194: aload           builtInsFragments
        //   196: checkcast       Ljava/lang/Iterable;
        //   199: astore          $this$filterIsInstance$iv
        //   201: iconst_0       
        //   202: istore          $i$f$filterIsInstance
        //   204: aload           $this$filterIsInstance$iv
        //   206: astore          12
        //   208: new             Ljava/util/ArrayList;
        //   211: dup            
        //   212: invokespecial   java/util/ArrayList.<init>:()V
        //   215: checkcast       Ljava/util/Collection;
        //   218: astore          destination$iv$iv
        //   220: iconst_0       
        //   221: istore          $i$f$filterIsInstanceTo
        //   223: aload           $this$filterIsInstanceTo$iv$iv
        //   225: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   230: astore          15
        //   232: aload           15
        //   234: invokeinterface java/util/Iterator.hasNext:()Z
        //   239: ifeq            272
        //   242: aload           15
        //   244: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   249: astore          element$iv$iv
        //   251: aload           element$iv$iv
        //   253: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionInterfacePackageFragment;
        //   256: ifeq            232
        //   259: aload           destination$iv$iv
        //   261: aload           element$iv$iv
        //   263: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   268: pop            
        //   269: goto            232
        //   272: aload           destination$iv$iv
        //   274: checkcast       Ljava/util/List;
        //   277: nop            
        //   278: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.firstOrNull:(Ljava/util/List;)Ljava/lang/Object;
        //   281: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionInterfacePackageFragment;
        //   284: dup            
        //   285: ifnull          294
        //   288: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/BuiltInsPackageFragment;
        //   291: goto            303
        //   294: pop            
        //   295: aload           builtInsFragments
        //   297: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   300: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/BuiltInsPackageFragment;
        //   303: astore          containingPackageFragment
        //   305: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
        //   308: dup            
        //   309: aload_0         /* this */
        //   310: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory.storageManager:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   313: aload           containingPackageFragment
        //   315: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //   318: aload           kind
        //   320: iload           arity
        //   322: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;I)V
        //   325: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   328: areturn        
        //    StackMapTable: 00 0A F9 00 14 FD 00 01 07 00 02 07 00 63 FC 00 21 07 00 4D FF 00 16 00 04 07 00 02 00 00 07 00 4B 00 01 07 00 11 FF 00 42 00 0E 07 00 02 00 00 00 00 07 00 99 01 00 00 00 00 07 00 93 00 07 00 9B 00 00 F9 00 27 FF 00 2D 00 10 07 00 02 00 00 00 00 07 00 99 01 07 00 AA 00 00 00 00 00 07 00 93 00 07 00 9B 00 00 F9 00 27 FF 00 15 00 08 07 00 02 00 00 00 00 07 00 99 01 07 00 AA 00 01 07 00 AC FF 00 08 00 07 07 00 02 00 00 00 00 07 00 99 01 00 01 07 00 A4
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
