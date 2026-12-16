// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nutil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 util.kt\norg/jetbrains/kotlin/load/java/descriptors/UtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1557#2:69\n1628#2,3:70\n*S KotlinDebug\n*F\n+ 1 util.kt\norg/jetbrains/kotlin/load/java/descriptors/UtilKt\n*L\n40#1:69\n40#1:70,3\n*E\n" })
public final class UtilKt
{
    @NotNull
    public static final List<ValueParameterDescriptor> copyValueParameters(@NotNull final Collection<? extends KotlinType> newValueParameterTypes, @NotNull final Collection<? extends ValueParameterDescriptor> oldValueParameters, @NotNull final CallableDescriptor newOwner) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "newValueParameterTypes"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* oldValueParameters */
        //     7: ldc             "oldValueParameters"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* newOwner */
        //    13: ldc             "newOwner"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* newValueParameterTypes */
        //    19: invokeinterface java/util/Collection.size:()I
        //    24: aload_1         /* oldValueParameters */
        //    25: invokeinterface java/util/Collection.size:()I
        //    30: if_icmpne       37
        //    33: iconst_1       
        //    34: goto            38
        //    37: iconst_0       
        //    38: istore_3       
        //    39: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //    42: ifeq            102
        //    45: iload_3        
        //    46: ifne            102
        //    49: iconst_0       
        //    50: istore          $i$a$-assert-UtilKt$copyValueParameters$1
        //    52: new             Ljava/lang/StringBuilder;
        //    55: dup            
        //    56: invokespecial   java/lang/StringBuilder.<init>:()V
        //    59: ldc             "Different value parameters sizes: Enhanced = "
        //    61: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    64: aload_0         /* newValueParameterTypes */
        //    65: invokeinterface java/util/Collection.size:()I
        //    70: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    73: ldc             ", Old = "
        //    75: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    78: aload_1         /* oldValueParameters */
        //    79: invokeinterface java/util/Collection.size:()I
        //    84: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    87: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    90: astore          null
        //    92: new             Ljava/lang/AssertionError;
        //    95: dup            
        //    96: aload           4
        //    98: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   101: athrow         
        //   102: aload_0         /* newValueParameterTypes */
        //   103: checkcast       Ljava/lang/Iterable;
        //   106: aload_1         /* oldValueParameters */
        //   107: checkcast       Ljava/lang/Iterable;
        //   110: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   113: checkcast       Ljava/lang/Iterable;
        //   116: astore_3        /* $this$map$iv */
        //   117: iconst_0       
        //   118: istore          $i$f$map
        //   120: aload_3         /* $this$map$iv */
        //   121: astore          5
        //   123: new             Ljava/util/ArrayList;
        //   126: dup            
        //   127: aload_3         /* $this$map$iv */
        //   128: bipush          10
        //   130: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   133: invokespecial   java/util/ArrayList.<init>:(I)V
        //   136: checkcast       Ljava/util/Collection;
        //   139: astore          destination$iv$iv
        //   141: iconst_0       
        //   142: istore          $i$f$mapTo
        //   144: aload           $this$mapTo$iv$iv
        //   146: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   151: astore          8
        //   153: aload           8
        //   155: invokeinterface java/util/Iterator.hasNext:()Z
        //   160: ifeq            322
        //   163: aload           8
        //   165: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   170: astore          item$iv$iv
        //   172: aload           destination$iv$iv
        //   174: aload           item$iv$iv
        //   176: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   179: astore          10
        //   181: astore          14
        //   183: iconst_0       
        //   184: istore          $i$a$-map-UtilKt$copyValueParameters$2
        //   186: aload           10
        //   188: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component1:()Ljava/lang/Object;
        //   191: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   194: astore          newParameterType
        //   196: aload           10
        //   198: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component2:()Ljava/lang/Object;
        //   201: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   204: astore          oldParameter
        //   206: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl;
        //   209: dup            
        //   210: aload_2         /* newOwner */
        //   211: aconst_null    
        //   212: aload           oldParameter
        //   214: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getIndex:()I
        //   219: aload           oldParameter
        //   221: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   226: aload           oldParameter
        //   228: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   233: dup            
        //   234: ldc             "getName(...)"
        //   236: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   239: aload           newParameterType
        //   241: aload           oldParameter
        //   243: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //   248: aload           oldParameter
        //   250: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.isCrossinline:()Z
        //   255: aload           oldParameter
        //   257: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.isNoinline:()Z
        //   262: aload           oldParameter
        //   264: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getVarargElementType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   269: ifnull          292
        //   272: aload_2         /* newOwner */
        //   273: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   276: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getModule:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //   279: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   284: aload           newParameterType
        //   286: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getArrayElementType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   289: goto            293
        //   292: aconst_null    
        //   293: aload           oldParameter
        //   295: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getSource:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   300: dup            
        //   301: ldc             "getSource(...)"
        //   303: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   306: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;ZZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   309: nop            
        //   310: aload           14
        //   312: swap           
        //   313: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   318: pop            
        //   319: goto            153
        //   322: aload           destination$iv$iv
        //   324: checkcast       Ljava/util/List;
        //   327: nop            
        //   328: areturn        
        //    Signature:
        //  (Ljava/util/Collection<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;Ljava/util/Collection<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;
        //    StackMapTable: 00 07 25 40 01 3F FF 00 32 00 09 00 00 07 00 55 00 00 00 07 00 1A 00 07 00 57 00 00 FF 00 8A 00 0F 00 00 07 00 55 00 00 00 07 00 1A 00 07 00 57 00 00 00 00 07 00 6B 07 00 1A 00 0B 08 00 CE 08 00 CE 07 00 55 05 01 07 00 A0 07 00 A2 07 00 66 01 01 01 FF 00 00 00 0F 00 00 07 00 55 00 00 00 07 00 1A 00 07 00 57 00 00 00 00 07 00 6B 07 00 1A 00 0C 08 00 CE 08 00 CE 07 00 55 05 01 07 00 A0 07 00 A2 07 00 66 01 01 01 07 00 66 FF 00 1C 00 07 00 00 00 00 00 00 07 00 1A 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public static final LazyJavaStaticClassScope getParentJavaStaticClassScope(@NotNull final ClassDescriptor $this$getParentJavaStaticClassScope) {
        Intrinsics.checkNotNullParameter($this$getParentJavaStaticClassScope, "<this>");
        final ClassDescriptor superClassNotAny = DescriptorUtilsKt.getSuperClassNotAny($this$getParentJavaStaticClassScope);
        if (superClassNotAny == null) {
            return null;
        }
        final ClassDescriptor superClassDescriptor = superClassNotAny;
        final MemberScope staticScope = superClassDescriptor.getStaticScope();
        LazyJavaStaticClassScope parentJavaStaticClassScope = (staticScope instanceof LazyJavaStaticClassScope) ? ((LazyJavaStaticClassScope)staticScope) : null;
        if (parentJavaStaticClassScope == null) {
            parentJavaStaticClassScope = getParentJavaStaticClassScope(superClassDescriptor);
        }
        return parentJavaStaticClassScope;
    }
}
