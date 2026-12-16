// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Set;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nInnerClassesScopeWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerClassesScopeWrapper.kt\norg/jetbrains/kotlin/resolve/scopes/InnerClassesScopeWrapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n808#2,11:56\n*S KotlinDebug\n*F\n+ 1 InnerClassesScopeWrapper.kt\norg/jetbrains/kotlin/resolve/scopes/InnerClassesScopeWrapper\n*L\n35#1:56,11\n*E\n" })
public final class InnerClassesScopeWrapper extends MemberScopeImpl
{
    @NotNull
    private final MemberScope workerScope;
    
    public InnerClassesScopeWrapper(@NotNull final MemberScope workerScope) {
        Intrinsics.checkNotNullParameter(workerScope, "workerScope");
        this.workerScope = workerScope;
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        final ClassifierDescriptor contributedClassifier = this.workerScope.getContributedClassifier(name, location);
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters;
        if (contributedClassifier != null) {
            final ClassifierDescriptor it = contributedClassifier;
            final int n = 0;
            final ClassDescriptor classDescriptor = (it instanceof ClassDescriptor) ? ((ClassDescriptor)it) : null;
            classifierDescriptorWithTypeParameters = ((classDescriptor != null) ? classDescriptor : ((ClassifierDescriptorWithTypeParameters)((it instanceof TypeAliasDescriptor) ? ((TypeAliasDescriptor)it) : null)));
        }
        else {
            classifierDescriptorWithTypeParameters = null;
        }
        return classifierDescriptorWithTypeParameters;
    }
    
    @NotNull
    @Override
    public List<ClassifierDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "kindFilter"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameFilter */
        //     7: ldc             "nameFilter"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* kindFilter */
        //    13: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.getCLASSIFIERS_MASK:()I
        //    19: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.restrictedToKindsOrNull:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //    22: dup            
        //    23: ifnonnull       31
        //    26: pop            
        //    27: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    30: areturn        
        //    31: astore_3        /* restrictedFilter */
        //    32: aload_0         /* this */
        //    33: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/InnerClassesScopeWrapper.workerScope:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    36: aload_3         /* restrictedFilter */
        //    37: aload_2         /* nameFilter */
        //    38: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedDescriptors:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    43: checkcast       Ljava/lang/Iterable;
        //    46: astore          $this$filterIsInstance$iv
        //    48: iconst_0       
        //    49: istore          $i$f$filterIsInstance
        //    51: aload           $this$filterIsInstance$iv
        //    53: astore          6
        //    55: new             Ljava/util/ArrayList;
        //    58: dup            
        //    59: invokespecial   java/util/ArrayList.<init>:()V
        //    62: checkcast       Ljava/util/Collection;
        //    65: astore          destination$iv$iv
        //    67: iconst_0       
        //    68: istore          $i$f$filterIsInstanceTo
        //    70: aload           $this$filterIsInstanceTo$iv$iv
        //    72: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    77: astore          9
        //    79: aload           9
        //    81: invokeinterface java/util/Iterator.hasNext:()Z
        //    86: ifeq            119
        //    89: aload           9
        //    91: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    96: astore          element$iv$iv
        //    98: aload           element$iv$iv
        //   100: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
        //   103: ifeq            79
        //   106: aload           destination$iv$iv
        //   108: aload           element$iv$iv
        //   110: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   115: pop            
        //   116: goto            79
        //   119: aload           destination$iv$iv
        //   121: checkcast       Ljava/util/List;
        //   124: nop            
        //   125: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;>;
        //    StackMapTable: 00 03 FF 00 1F 00 03 07 00 02 00 07 00 53 00 01 07 00 0C FF 00 2F 00 0A 00 00 00 00 00 00 00 07 00 5D 00 07 00 63 00 00 F9 00 27
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        return this.workerScope.getFunctionNames();
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        return this.workerScope.getVariableNames();
    }
    
    @Nullable
    @Override
    public Set<Name> getClassifierNames() {
        return this.workerScope.getClassifierNames();
    }
    
    @Override
    public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        this.workerScope.recordLookup(name, location);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Classes from " + this.workerScope;
    }
}
