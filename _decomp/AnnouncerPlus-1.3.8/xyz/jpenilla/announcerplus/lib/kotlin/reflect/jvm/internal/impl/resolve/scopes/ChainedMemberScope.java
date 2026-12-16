// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.SmartList;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nChainedMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope\n+ 2 scopeUtils.kt\norg/jetbrains/kotlin/util/collectionUtils/ScopeUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,91:1\n92#2,14:92\n47#2,11:106\n47#2,11:117\n47#2,11:128\n10431#3,5:139\n10431#3,5:144\n13346#3,2:149\n*S KotlinDebug\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope\n*L\n35#1:92,14\n38#1:106,11\n41#1:117,11\n44#1:128,11\n46#1:139,5\n47#1:144,5\n51#1:149,2\n*E\n" })
public final class ChainedMemberScope implements MemberScope
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String debugName;
    @NotNull
    private final MemberScope[] scopes;
    
    private ChainedMemberScope(final String debugName, final MemberScope[] scopes) {
        this.debugName = debugName;
        this.scopes = scopes;
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        final Object[] scopes$iv = this.scopes;
        final int $i$f$getFirstClassifierDiscriminateHeaders = 0;
        ClassifierDescriptor result$iv = null;
        for (int i = 0; i < scopes$iv.length; ++i) {
            final MemberScope it;
            final Object scope$iv = it = (MemberScope)scopes$iv[i];
            final int n = 0;
            final ClassifierDescriptor newResult$iv = it.getContributedClassifier(name, location);
            if (newResult$iv != null) {
                if (!(newResult$iv instanceof ClassifierDescriptorWithTypeParameters) || !((MemberDescriptor)newResult$iv).isExpect()) {
                    return newResult$iv;
                }
                if (result$iv == null) {
                    result$iv = newResult$iv;
                }
            }
        }
        return result$iv;
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* location */
        //     7: ldc             "location"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.scopes:[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    16: astore_3        /* scopes$iv */
        //    17: iconst_0       
        //    18: istore          $i$f$getFromAllScopes
        //    20: aload_3         /* scopes$iv */
        //    21: arraylength    
        //    22: tableswitch {
        //                0: 44
        //                1: 53
        //          default: 73
        //        }
        //    44: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    47: checkcast       Ljava/util/Collection;
        //    50: goto            143
        //    53: aload_3         /* scopes$iv */
        //    54: iconst_0       
        //    55: aaload         
        //    56: astore          it
        //    58: iconst_0       
        //    59: istore          $i$a$-getFromAllScopes-ChainedMemberScope$getContributedVariables$1
        //    61: aload           it
        //    63: aload_1         /* name */
        //    64: aload_2         /* location */
        //    65: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedVariables:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    70: goto            143
        //    73: aconst_null    
        //    74: astore          result$iv
        //    76: iconst_0       
        //    77: istore          8
        //    79: aload_3         /* scopes$iv */
        //    80: arraylength    
        //    81: istore          5
        //    83: iload           8
        //    85: iload           5
        //    87: if_icmpge       130
        //    90: aload_3         /* scopes$iv */
        //    91: iload           8
        //    93: aaload         
        //    94: astore          scope$iv
        //    96: aload           result$iv
        //    98: aload           scope$iv
        //   100: astore          9
        //   102: astore          11
        //   104: iconst_0       
        //   105: istore          $i$a$-getFromAllScopes-ChainedMemberScope$getContributedVariables$1
        //   107: aload           it
        //   109: aload_1         /* name */
        //   110: aload_2         /* location */
        //   111: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedVariables:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //   116: aload           11
        //   118: swap           
        //   119: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //   122: astore          result$iv
        //   124: iinc            8, 1
        //   127: goto            83
        //   130: aload           result$iv
        //   132: dup            
        //   133: ifnonnull       143
        //   136: pop            
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   140: checkcast       Ljava/util/Collection;
        //   143: nop            
        //   144: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
        //    StackMapTable: 00 06 F8 00 2C FF 00 08 00 04 00 07 00 30 07 00 32 07 00 33 00 00 13 FF 00 09 00 09 00 07 00 30 07 00 32 07 00 33 00 01 00 07 00 5A 01 00 00 FF 00 2E 00 08 00 00 00 00 00 00 00 07 00 5A 00 00 FF 00 0C 00 00 00 01 07 00 5A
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
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* location */
        //     7: ldc             "location"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.scopes:[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    16: astore_3        /* scopes$iv */
        //    17: iconst_0       
        //    18: istore          $i$f$getFromAllScopes
        //    20: aload_3         /* scopes$iv */
        //    21: arraylength    
        //    22: tableswitch {
        //                0: 44
        //                1: 53
        //          default: 73
        //        }
        //    44: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    47: checkcast       Ljava/util/Collection;
        //    50: goto            143
        //    53: aload_3         /* scopes$iv */
        //    54: iconst_0       
        //    55: aaload         
        //    56: astore          it
        //    58: iconst_0       
        //    59: istore          $i$a$-getFromAllScopes-ChainedMemberScope$getContributedFunctions$1
        //    61: aload           it
        //    63: aload_1         /* name */
        //    64: aload_2         /* location */
        //    65: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedFunctions:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    70: goto            143
        //    73: aconst_null    
        //    74: astore          result$iv
        //    76: iconst_0       
        //    77: istore          8
        //    79: aload_3         /* scopes$iv */
        //    80: arraylength    
        //    81: istore          5
        //    83: iload           8
        //    85: iload           5
        //    87: if_icmpge       130
        //    90: aload_3         /* scopes$iv */
        //    91: iload           8
        //    93: aaload         
        //    94: astore          scope$iv
        //    96: aload           result$iv
        //    98: aload           scope$iv
        //   100: astore          9
        //   102: astore          11
        //   104: iconst_0       
        //   105: istore          $i$a$-getFromAllScopes-ChainedMemberScope$getContributedFunctions$1
        //   107: aload           it
        //   109: aload_1         /* name */
        //   110: aload_2         /* location */
        //   111: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedFunctions:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //   116: aload           11
        //   118: swap           
        //   119: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //   122: astore          result$iv
        //   124: iinc            8, 1
        //   127: goto            83
        //   130: aload           result$iv
        //   132: dup            
        //   133: ifnonnull       143
        //   136: pop            
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   140: checkcast       Ljava/util/Collection;
        //   143: nop            
        //   144: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 06 F8 00 2C FF 00 08 00 04 00 07 00 30 07 00 32 07 00 33 00 00 13 FF 00 09 00 09 00 07 00 30 07 00 32 07 00 33 00 01 00 07 00 5A 01 00 00 FF 00 2E 00 08 00 00 00 00 00 00 00 07 00 5A 00 00 FF 00 0C 00 00 00 01 07 00 5A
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
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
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
        //    12: aload_0         /* this */
        //    13: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.scopes:[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    16: astore_3        /* scopes$iv */
        //    17: iconst_0       
        //    18: istore          $i$f$getFromAllScopes
        //    20: aload_3         /* scopes$iv */
        //    21: arraylength    
        //    22: tableswitch {
        //                0: 44
        //                1: 53
        //          default: 76
        //        }
        //    44: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    47: checkcast       Ljava/util/Collection;
        //    50: goto            149
        //    53: aload_3         /* scopes$iv */
        //    54: iconst_0       
        //    55: aaload         
        //    56: astore          it
        //    58: iconst_0       
        //    59: istore          $i$a$-getFromAllScopes-ChainedMemberScope$getContributedDescriptors$1
        //    61: aload           it
        //    63: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;
        //    66: aload_1         /* kindFilter */
        //    67: aload_2         /* nameFilter */
        //    68: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope.getContributedDescriptors:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    73: goto            149
        //    76: aconst_null    
        //    77: astore          result$iv
        //    79: iconst_0       
        //    80: istore          8
        //    82: aload_3         /* scopes$iv */
        //    83: arraylength    
        //    84: istore          5
        //    86: iload           8
        //    88: iload           5
        //    90: if_icmpge       136
        //    93: aload_3         /* scopes$iv */
        //    94: iload           8
        //    96: aaload         
        //    97: astore          scope$iv
        //    99: aload           result$iv
        //   101: aload           scope$iv
        //   103: astore          9
        //   105: astore          11
        //   107: iconst_0       
        //   108: istore          $i$a$-getFromAllScopes-ChainedMemberScope$getContributedDescriptors$1
        //   110: aload           it
        //   112: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;
        //   115: aload_1         /* kindFilter */
        //   116: aload_2         /* nameFilter */
        //   117: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope.getContributedDescriptors:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //   122: aload           11
        //   124: swap           
        //   125: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //   128: astore          result$iv
        //   130: iinc            8, 1
        //   133: goto            86
        //   136: aload           result$iv
        //   138: dup            
        //   139: ifnonnull       149
        //   142: pop            
        //   143: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   146: checkcast       Ljava/util/Collection;
        //   149: nop            
        //   150: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;
        //    StackMapTable: 00 06 F8 00 2C FF 00 08 00 04 00 07 00 79 07 00 7B 07 00 33 00 00 16 FF 00 09 00 09 00 07 00 79 07 00 7B 07 00 33 00 01 00 07 00 5A 01 00 00 FF 00 31 00 08 00 00 00 00 00 00 00 07 00 5A 00 00 FF 00 0C 00 00 00 01 07 00 5A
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
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.scopes:[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //     4: astore_1       
        //     5: new             Ljava/util/LinkedHashSet;
        //     8: dup            
        //     9: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    12: checkcast       Ljava/util/Set;
        //    15: checkcast       Ljava/util/Collection;
        //    18: astore_2       
        //    19: nop            
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$flatMapTo */
        //    22: iconst_0       
        //    23: istore          4
        //    25: aload_1         /* $this$flatMapTo$iv */
        //    26: arraylength    
        //    27: istore          5
        //    29: iload           4
        //    31: iload           5
        //    33: if_icmpge       74
        //    36: aload_1         /* $this$flatMapTo$iv */
        //    37: iload           4
        //    39: aaload         
        //    40: astore          element$iv
        //    42: aload           element$iv
        //    44: astore          it
        //    46: iconst_0       
        //    47: istore          $i$a$-flatMapTo-ChainedMemberScope$getFunctionNames$1
        //    49: aload           it
        //    51: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getFunctionNames:()Ljava/util/Set;
        //    56: checkcast       Ljava/lang/Iterable;
        //    59: astore          list$iv
        //    61: aload_2         /* destination$iv */
        //    62: aload           list$iv
        //    64: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //    67: pop            
        //    68: iinc            4, 1
        //    71: goto            29
        //    74: aload_2         /* destination$iv */
        //    75: checkcast       Ljava/util/Set;
        //    78: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 1D 00 06 00 07 00 33 07 00 5A 00 01 01 00 00 FF 00 2C 00 03 00 00 07 00 5A 00 00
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
    public Set<Name> getVariableNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.scopes:[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //     4: astore_1       
        //     5: new             Ljava/util/LinkedHashSet;
        //     8: dup            
        //     9: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    12: checkcast       Ljava/util/Set;
        //    15: checkcast       Ljava/util/Collection;
        //    18: astore_2       
        //    19: nop            
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$flatMapTo */
        //    22: iconst_0       
        //    23: istore          4
        //    25: aload_1         /* $this$flatMapTo$iv */
        //    26: arraylength    
        //    27: istore          5
        //    29: iload           4
        //    31: iload           5
        //    33: if_icmpge       74
        //    36: aload_1         /* $this$flatMapTo$iv */
        //    37: iload           4
        //    39: aaload         
        //    40: astore          element$iv
        //    42: aload           element$iv
        //    44: astore          it
        //    46: iconst_0       
        //    47: istore          $i$a$-flatMapTo-ChainedMemberScope$getVariableNames$1
        //    49: aload           it
        //    51: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getVariableNames:()Ljava/util/Set;
        //    56: checkcast       Ljava/lang/Iterable;
        //    59: astore          list$iv
        //    61: aload_2         /* destination$iv */
        //    62: aload           list$iv
        //    64: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //    67: pop            
        //    68: iinc            4, 1
        //    71: goto            29
        //    74: aload_2         /* destination$iv */
        //    75: checkcast       Ljava/util/Set;
        //    78: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 1D 00 06 00 07 00 33 07 00 5A 00 01 01 00 00 FF 00 2C 00 03 00 00 07 00 5A 00 00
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
    
    @Nullable
    @Override
    public Set<Name> getClassifierNames() {
        return MemberScopeKt.flatMapClassifierNamesOrNull(ArraysKt___ArraysKt.asIterable(this.scopes));
    }
    
    @Override
    public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        final Object[] $this$forEach$iv = this.scopes;
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final MemberScope it;
            final Object element$iv = it = (MemberScope)$this$forEach$iv[i];
            final int n = 0;
            it.recordLookup(name, location);
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.debugName;
    }
    
    public static final /* synthetic */ MemberScope[] access$getScopes$p(final ChainedMemberScope $this) {
        return $this.scopes;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @SourceDebugExtension({ "SMAP\nChainedMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope$Companion\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,91:1\n37#2,2:92\n*S KotlinDebug\n*F\n+ 1 ChainedMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/ChainedMemberScope$Companion\n*L\n87#1:92,2\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final MemberScope create(@NotNull final String debugName, @NotNull final Iterable<? extends MemberScope> scopes) {
            Intrinsics.checkNotNullParameter(debugName, "debugName");
            Intrinsics.checkNotNullParameter(scopes, "scopes");
            final SmartList flattenedNonEmptyScopes = new SmartList();
            for (final MemberScope scope : scopes) {
                if (scope != Empty.INSTANCE) {
                    if (scope instanceof ChainedMemberScope) {
                        CollectionsKt__MutableCollectionsKt.addAll(flattenedNonEmptyScopes, ChainedMemberScope.access$getScopes$p((ChainedMemberScope)scope));
                    }
                    else {
                        flattenedNonEmptyScopes.add(scope);
                    }
                }
            }
            return this.createOrSingle$descriptors(debugName, flattenedNonEmptyScopes);
        }
        
        @NotNull
        public final MemberScope createOrSingle$descriptors(@NotNull final String debugName, @NotNull final List<? extends MemberScope> scopes) {
            Intrinsics.checkNotNullParameter(debugName, "debugName");
            Intrinsics.checkNotNullParameter(scopes, "scopes");
            return switch (scopes.size()) {
                case 0 -> Empty.INSTANCE;
                case 1 -> scopes.get(0);
                default -> {
                    final Collection $this$toTypedArray$iv = scopes;
                    final int $i$f$toTypedArray = 0;
                    final Collection thisCollection$iv = $this$toTypedArray$iv;
                    yield new ChainedMemberScope(debugName, thisCollection$iv.toArray(new MemberScope[0]), null);
                }
            };
        }
    }
}
