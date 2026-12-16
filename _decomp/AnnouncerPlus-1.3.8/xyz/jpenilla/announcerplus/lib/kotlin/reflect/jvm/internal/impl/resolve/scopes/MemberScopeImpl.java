// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nMemberScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberScopeImpl.kt\norg/jetbrains/kotlin/resolve/scopes/MemberScopeImpl\n+ 2 CollectionUtil.kt\norg/jetbrains/kotlin/utils/CollectionUtilKt\n*L\n1#1,56:1\n18#2,6:57\n18#2,6:63\n*S KotlinDebug\n*F\n+ 1 MemberScopeImpl.kt\norg/jetbrains/kotlin/resolve/scopes/MemberScopeImpl\n*L\n44#1:57,6\n49#1:63,6\n*E\n" })
public abstract class MemberScopeImpl implements MemberScope
{
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }
    
    @NotNull
    @Override
    public Collection<? extends PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.FUNCTIONS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/FunctionsKt.alwaysTrue:()Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScopeImpl.getContributedDescriptors:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_1       
        //    14: new             Ljava/util/LinkedHashSet;
        //    17: dup            
        //    18: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    21: checkcast       Ljava/util/Set;
        //    24: checkcast       Ljava/util/Collection;
        //    27: astore_2       
        //    28: nop            
        //    29: iconst_0       
        //    30: istore_3        /* $i$f$filterIsInstanceMapTo */
        //    31: aload_1         /* $this$filterIsInstanceMapTo$iv */
        //    32: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    37: astore          4
        //    39: aload           4
        //    41: invokeinterface java/util/Iterator.hasNext:()Z
        //    46: ifeq            104
        //    49: aload           4
        //    51: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    56: astore          element$iv
        //    58: aload           element$iv
        //    60: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    63: ifeq            39
        //    66: aload_2         /* destination$iv */
        //    67: aload           element$iv
        //    69: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    72: astore          6
        //    74: astore          8
        //    76: iconst_0       
        //    77: istore          $i$a$-filterIsInstanceMapTo-MemberScopeImpl$getFunctionNames$1
        //    79: aload           it
        //    81: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    86: dup            
        //    87: ldc             "getName(...)"
        //    89: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    92: aload           8
        //    94: swap           
        //    95: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   100: pop            
        //   101: goto            39
        //   104: aload_2         /* destination$iv */
        //   105: checkcast       Ljava/util/Set;
        //   108: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 27 00 05 00 00 07 00 2E 00 07 00 56 00 00 F9 00 40
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.VARIABLES:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/FunctionsKt.alwaysTrue:()Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScopeImpl.getContributedDescriptors:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_1       
        //    14: new             Ljava/util/LinkedHashSet;
        //    17: dup            
        //    18: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    21: checkcast       Ljava/util/Set;
        //    24: checkcast       Ljava/util/Collection;
        //    27: astore_2       
        //    28: nop            
        //    29: iconst_0       
        //    30: istore_3        /* $i$f$filterIsInstanceMapTo */
        //    31: aload_1         /* $this$filterIsInstanceMapTo$iv */
        //    32: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    37: astore          4
        //    39: aload           4
        //    41: invokeinterface java/util/Iterator.hasNext:()Z
        //    46: ifeq            104
        //    49: aload           4
        //    51: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    56: astore          element$iv
        //    58: aload           element$iv
        //    60: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    63: ifeq            39
        //    66: aload_2         /* destination$iv */
        //    67: aload           element$iv
        //    69: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    72: astore          6
        //    74: astore          8
        //    76: iconst_0       
        //    77: istore          $i$a$-filterIsInstanceMapTo-MemberScopeImpl$getVariableNames$1
        //    79: aload           it
        //    81: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    86: dup            
        //    87: ldc             "getName(...)"
        //    89: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    92: aload           8
        //    94: swap           
        //    95: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   100: pop            
        //   101: goto            39
        //   104: aload_2         /* destination$iv */
        //   105: checkcast       Ljava/util/Set;
        //   108: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 27 00 05 00 00 07 00 2E 00 07 00 56 00 00 F9 00 40
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    public Set<Name> getClassifierNames() {
        return null;
    }
    
    @Override
    public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
        DefaultImpls.recordLookup(this, name, location);
    }
}
