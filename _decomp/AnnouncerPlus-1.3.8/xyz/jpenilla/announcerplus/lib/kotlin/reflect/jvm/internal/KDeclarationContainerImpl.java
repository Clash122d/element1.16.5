// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import java.util.ArrayList;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Arrays;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.ArrayIteratorKt;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.ClassBasedDeclarationContainer;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u0000 B2\u00020\u0001:\u0004?@ABB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H&J\"\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\t2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0004J\u0016\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dJ\u0016\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dJE\u0010 \u001a\u0004\u0018\u00010!*\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u000f\u001a\u00020\u001d2\u0010\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050#2\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010%\u001a\u00020&H\u0002¢\u0006\u0002\u0010'J=\u0010(\u001a\u0004\u0018\u00010!*\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u000f\u001a\u00020\u001d2\u0010\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050#2\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0002\u0010)J(\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010+*\u0006\u0012\u0002\b\u00030\u00052\u0010\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050,H\u0002J\u0018\u0010-\u001a\u0004\u0018\u00010!2\u0006\u0010\u000f\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u001dJ \u0010/\u001a\u0004\u0018\u00010!2\u0006\u0010\u000f\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u001d2\u0006\u00100\u001a\u00020&J\u0014\u00101\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\u0006\u0010.\u001a\u00020\u001dJ\u0014\u00102\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\u0006\u0010.\u001a\u00020\u001dJ4\u00103\u001a\u0002042\u0010\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005062\u0010\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050,2\u0006\u00108\u001a\u00020&H\u0002J\u0018\u00109\u001a\u00020:2\u0006\u0010.\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020&H\u0002J$\u0010<\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010.\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u0015H\u0002R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006C" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassBasedDeclarationContainer;", "<init>", "()V", "methodOwner", "Ljava/lang/Class;", "getMethodOwner", "()Ljava/lang/Class;", "constructorDescriptors", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "()Ljava/util/Collection;", "getProperties", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "name", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;", "getFunctions", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "getLocalProperty", "index", "", "getMembers", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl;", "scope", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "belonginess", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "findPropertyDescriptor", "", "signature", "findFunctionDescriptor", "lookupMethod", "Ljava/lang/reflect/Method;", "parameterTypes", "", "returnType", "isStaticDefault", "", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", "tryGetMethod", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "tryGetConstructor", "Ljava/lang/reflect/Constructor;", "", "findMethodBySignature", "desc", "findDefaultMethod", "isMember", "findConstructorBySignature", "findDefaultConstructor", "addParametersAndMasks", "", "result", "", "valueParameters", "isConstructor", "parseJvmDescriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$FunctionJvmDescriptor;", "parseReturnType", "parseType", "begin", "end", "Data", "MemberBelonginess", "FunctionJvmDescriptor", "Companion", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nKDeclarationContainerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KDeclarationContainerImpl.kt\nkotlin/reflect/jvm/internal/KDeclarationContainerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,316:1\n1611#2,9:317\n1863#2:326\n1864#2:328\n1620#2:329\n774#2:330\n865#2,2:331\n1485#2:333\n1510#2,3:334\n1513#2,3:344\n774#2:347\n865#2,2:348\n774#2:350\n865#2,2:351\n1#3:327\n1#3:353\n381#4,7:337\n1310#5,2:354\n37#6,2:356\n37#6,2:358\n37#6,2:360\n*S KotlinDebug\n*F\n+ 1 KDeclarationContainerImpl.kt\nkotlin/reflect/jvm/internal/KDeclarationContainerImpl\n*L\n58#1:317,9\n58#1:326\n58#1:328\n58#1:329\n83#1:330\n83#1:331,2\n103#1:333\n103#1:334,3\n103#1:344,3\n128#1:347\n128#1:348,2\n142#1:350\n142#1:351,2\n58#1:327\n103#1:337,7\n197#1:354,2\n207#1:356,2\n216#1:358,2\n241#1:360,2\n*E\n" })
public abstract class KDeclarationContainerImpl implements ClassBasedDeclarationContainer
{
    @NotNull
    public static final Companion Companion;
    private static final Class<?> DEFAULT_CONSTRUCTOR_MARKER;
    @NotNull
    private static final Regex LOCAL_PROPERTY_SIGNATURE;
    
    @NotNull
    protected Class<?> getMethodOwner() {
        Class<?> clazz;
        if ((clazz = ReflectClassUtilKt.getWrapperByPrimitive(this.getJClass())) == null) {
            clazz = this.getJClass();
        }
        return clazz;
    }
    
    @NotNull
    public abstract Collection<ConstructorDescriptor> getConstructorDescriptors();
    
    @NotNull
    public abstract Collection<PropertyDescriptor> getProperties(@NotNull final Name p0);
    
    @NotNull
    public abstract Collection<FunctionDescriptor> getFunctions(@NotNull final Name p0);
    
    @Nullable
    public abstract PropertyDescriptor getLocalProperty(final int p0);
    
    @NotNull
    protected final Collection<KCallableImpl<?>> getMembers(@NotNull final MemberScope scope, @NotNull final MemberBelonginess belonginess) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "scope"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* belonginess */
        //     7: ldc             "belonginess"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$getMembers$visitor$1;
        //    15: dup            
        //    16: aload_0         /* this */
        //    17: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$getMembers$visitor$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V
        //    20: astore_3        /* visitor */
        //    21: aload_1         /* scope */
        //    22: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;
        //    25: aconst_null    
        //    26: aconst_null    
        //    27: iconst_3       
        //    28: aconst_null    
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope$DefaultImpls.getContributedDescriptors$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/util/Collection;
        //    32: checkcast       Ljava/lang/Iterable;
        //    35: astore          $this$mapNotNull$iv
        //    37: iconst_0       
        //    38: istore          $i$f$mapNotNull
        //    40: aload           $this$mapNotNull$iv
        //    42: astore          6
        //    44: new             Ljava/util/ArrayList;
        //    47: dup            
        //    48: invokespecial   java/util/ArrayList.<init>:()V
        //    51: checkcast       Ljava/util/Collection;
        //    54: astore          destination$iv$iv
        //    56: iconst_0       
        //    57: istore          $i$f$mapNotNullTo
        //    59: aload           $this$mapNotNullTo$iv$iv
        //    61: astore          $this$forEach$iv$iv$iv
        //    63: iconst_0       
        //    64: istore          $i$f$forEach
        //    66: aload           $this$forEach$iv$iv$iv
        //    68: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    73: astore          11
        //    75: aload           11
        //    77: invokeinterface java/util/Iterator.hasNext:()Z
        //    82: ifeq            198
        //    85: aload           11
        //    87: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    92: astore          element$iv$iv$iv
        //    94: aload           element$iv$iv$iv
        //    96: astore          element$iv$iv
        //    98: iconst_0       
        //    99: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   101: aload           element$iv$iv
        //   103: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   106: astore          descriptor
        //   108: iconst_0       
        //   109: istore          $i$a$-mapNotNull-KDeclarationContainerImpl$getMembers$1
        //   111: aload           descriptor
        //   113: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   116: ifeq            170
        //   119: aload           descriptor
        //   121: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   124: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getVisibility:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   129: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities.INVISIBLE_FAKE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   132: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   135: ifne            170
        //   138: aload_2         /* belonginess */
        //   139: aload           descriptor
        //   141: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   144: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess.accept:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z
        //   147: ifeq            170
        //   150: aload           descriptor
        //   152: aload_3         /* visitor */
        //   153: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptorVisitor;
        //   156: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   159: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor.accept:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptorVisitor;Ljava/lang/Object;)Ljava/lang/Object;
        //   164: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl;
        //   167: goto            171
        //   170: aconst_null    
        //   171: dup            
        //   172: ifnull          193
        //   175: astore          it$iv$iv
        //   177: iconst_0       
        //   178: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   180: aload           destination$iv$iv
        //   182: aload           it$iv$iv
        //   184: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   189: pop            
        //   190: goto            194
        //   193: pop            
        //   194: nop            
        //   195: goto            75
        //   198: nop            
        //   199: aload           destination$iv$iv
        //   201: checkcast       Ljava/util/List;
        //   204: nop            
        //   205: checkcast       Ljava/lang/Iterable;
        //   208: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   211: checkcast       Ljava/util/Collection;
        //   214: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl<*>;>;
        //    StackMapTable: 00 06 FF 00 4B 00 0C 00 00 07 00 5A 07 00 5C 00 00 00 07 00 99 00 00 00 07 00 9F 00 00 FB 00 5E 40 07 00 CA 55 07 00 CA 00 FF 00 03 00 08 00 00 00 00 00 00 00 07 00 99 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final PropertyDescriptor findPropertyDescriptor(@NotNull final String name, @NotNull final String signature) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* signature */
        //     7: ldc             "signature"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.LOCAL_PROPERTY_SIGNATURE:Lxyz/jpenilla/announcerplus/lib/kotlin/text/Regex;
        //    15: aload_2         /* signature */
        //    16: checkcast       Ljava/lang/CharSequence;
        //    19: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/text/Regex.matchEntire:(Ljava/lang/CharSequence;)Lxyz/jpenilla/announcerplus/lib/kotlin/text/MatchResult;
        //    22: astore_3        /* match */
        //    23: aload_3         /* match */
        //    24: ifnull          109
        //    27: aload_3         /* match */
        //    28: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/text/MatchResult.getDestructured:()Lxyz/jpenilla/announcerplus/lib/kotlin/text/MatchResult$Destructured;
        //    33: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/text/MatchResult$Destructured.getMatch:()Lxyz/jpenilla/announcerplus/lib/kotlin/text/MatchResult;
        //    36: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/text/MatchResult.getGroupValues:()Ljava/util/List;
        //    41: iconst_1       
        //    42: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    47: checkcast       Ljava/lang/String;
        //    50: astore          number
        //    52: aload_0         /* this */
        //    53: aload           number
        //    55: invokestatic    java/lang/Integer.parseInt:(Ljava/lang/String;)I
        //    58: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getLocalProperty:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //    61: dup            
        //    62: ifnonnull       108
        //    65: pop            
        //    66: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //    69: dup            
        //    70: new             Ljava/lang/StringBuilder;
        //    73: dup            
        //    74: invokespecial   java/lang/StringBuilder.<init>:()V
        //    77: ldc_w           "Local property #"
        //    80: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    83: aload           number
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: ldc_w           " not found in "
        //    91: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    94: aload_0         /* this */
        //    95: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
        //    98: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   101: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   104: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   107: athrow         
        //   108: areturn        
        //   109: aload_0         /* this */
        //   110: aload_1         /* name */
        //   111: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   114: dup            
        //   115: ldc_w           "identifier(...)"
        //   118: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   121: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getProperties:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;
        //   124: checkcast       Ljava/lang/Iterable;
        //   127: astore          5
        //   129: nop            
        //   130: iconst_0       
        //   131: istore          $i$f$filter
        //   133: aload           $this$filter$iv
        //   135: astore          7
        //   137: new             Ljava/util/ArrayList;
        //   140: dup            
        //   141: invokespecial   java/util/ArrayList.<init>:()V
        //   144: checkcast       Ljava/util/Collection;
        //   147: astore          destination$iv$iv
        //   149: iconst_0       
        //   150: istore          $i$f$filterTo
        //   152: aload           $this$filterTo$iv$iv
        //   154: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   159: astore          10
        //   161: aload           10
        //   163: invokeinterface java/util/Iterator.hasNext:()Z
        //   168: ifeq            221
        //   171: aload           10
        //   173: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   178: astore          element$iv$iv
        //   180: aload           element$iv$iv
        //   182: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   185: astore          descriptor
        //   187: iconst_0       
        //   188: istore          $i$a$-filter-KDeclarationContainerImpl$findPropertyDescriptor$properties$1
        //   190: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper;
        //   193: aload           descriptor
        //   195: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapPropertySignature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature;
        //   198: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature.asString:()Ljava/lang/String;
        //   201: aload_2         /* signature */
        //   202: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   205: ifeq            161
        //   208: aload           destination$iv$iv
        //   210: aload           element$iv$iv
        //   212: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   217: pop            
        //   218: goto            161
        //   221: aload           destination$iv$iv
        //   223: checkcast       Ljava/util/List;
        //   226: nop            
        //   227: astore          properties
        //   229: aload           properties
        //   231: invokeinterface java/util/List.isEmpty:()Z
        //   236: ifeq            287
        //   239: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   242: dup            
        //   243: new             Ljava/lang/StringBuilder;
        //   246: dup            
        //   247: invokespecial   java/lang/StringBuilder.<init>:()V
        //   250: ldc_w           "Property '"
        //   253: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   256: aload_1         /* name */
        //   257: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   260: ldc_w           "' (JVM signature: "
        //   263: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   266: aload_2         /* signature */
        //   267: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   270: ldc_w           ") not resolved in "
        //   273: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   276: aload_0         /* this */
        //   277: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   280: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   283: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   286: athrow         
        //   287: aload           properties
        //   289: invokeinterface java/util/List.size:()I
        //   294: iconst_1       
        //   295: if_icmpeq       666
        //   298: aload           properties
        //   300: checkcast       Ljava/lang/Iterable;
        //   303: astore          7
        //   305: nop            
        //   306: iconst_0       
        //   307: istore          $i$f$groupBy
        //   309: aload           $this$groupBy$iv
        //   311: astore          9
        //   313: new             Ljava/util/LinkedHashMap;
        //   316: dup            
        //   317: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   320: checkcast       Ljava/util/Map;
        //   323: astore          destination$iv$iv
        //   325: iconst_0       
        //   326: istore          $i$f$groupByTo
        //   328: aload           $this$groupByTo$iv$iv
        //   330: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   335: astore          12
        //   337: aload           12
        //   339: invokeinterface java/util/Iterator.hasNext:()Z
        //   344: ifeq            451
        //   347: aload           12
        //   349: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   354: astore          element$iv$iv
        //   356: aload           element$iv$iv
        //   358: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   361: astore          it
        //   363: iconst_0       
        //   364: istore          $i$a$-groupBy-KDeclarationContainerImpl$findPropertyDescriptor$mostVisibleProperties$1
        //   366: aload           it
        //   368: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getVisibility:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   373: astore          key$iv$iv
        //   375: aload           destination$iv$iv
        //   377: astore          $this$getOrPut$iv$iv$iv
        //   379: iconst_0       
        //   380: istore          $i$f$getOrPut
        //   382: aload           $this$getOrPut$iv$iv$iv
        //   384: aload           key$iv$iv
        //   386: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   391: astore          value$iv$iv$iv
        //   393: aload           value$iv$iv$iv
        //   395: ifnonnull       430
        //   398: iconst_0       
        //   399: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
        //   401: new             Ljava/util/ArrayList;
        //   404: dup            
        //   405: invokespecial   java/util/ArrayList.<init>:()V
        //   408: checkcast       Ljava/util/List;
        //   411: astore          answer$iv$iv$iv
        //   413: aload           $this$getOrPut$iv$iv$iv
        //   415: aload           key$iv$iv
        //   417: aload           answer$iv$iv$iv
        //   419: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   424: pop            
        //   425: aload           answer$iv$iv$iv
        //   427: goto            432
        //   430: aload           value$iv$iv$iv
        //   432: nop            
        //   433: checkcast       Ljava/util/List;
        //   436: astore          list$iv$iv
        //   438: aload           list$iv$iv
        //   440: aload           element$iv$iv
        //   442: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   447: pop            
        //   448: goto            337
        //   451: aload           destination$iv$iv
        //   453: nop            
        //   454: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$$Lambda$0.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$$Lambda$0;
        //   457: astore          21
        //   459: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$$Lambda$1;
        //   462: dup            
        //   463: aload           21
        //   465: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$$Lambda$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;)V
        //   468: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toSortedMap:(Ljava/util/Map;Ljava/util/Comparator;)Ljava/util/SortedMap;
        //   471: invokeinterface java/util/SortedMap.values:()Ljava/util/Collection;
        //   476: astore          6
        //   478: aload           6
        //   480: ldc_w           "<get-values>(...)"
        //   483: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   486: aload           6
        //   488: checkcast       Ljava/lang/Iterable;
        //   491: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.last:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //   494: checkcast       Ljava/util/List;
        //   497: astore          mostVisibleProperties
        //   499: aload           mostVisibleProperties
        //   501: invokeinterface java/util/List.size:()I
        //   506: iconst_1       
        //   507: if_icmpne       524
        //   510: aload           mostVisibleProperties
        //   512: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   515: aload           mostVisibleProperties
        //   517: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   520: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   523: areturn        
        //   524: aload_0         /* this */
        //   525: aload_1         /* name */
        //   526: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   529: dup            
        //   530: ldc_w           "identifier(...)"
        //   533: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   536: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getProperties:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;
        //   539: checkcast       Ljava/lang/Iterable;
        //   542: ldc_w           "\n"
        //   545: checkcast       Ljava/lang/CharSequence;
        //   548: aconst_null    
        //   549: aconst_null    
        //   550: iconst_0       
        //   551: aconst_null    
        //   552: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$$Lambda$2.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$$Lambda$2;
        //   555: bipush          30
        //   557: aconst_null    
        //   558: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   561: astore          allMembers
        //   563: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   566: dup            
        //   567: new             Ljava/lang/StringBuilder;
        //   570: dup            
        //   571: invokespecial   java/lang/StringBuilder.<init>:()V
        //   574: ldc_w           "Property '"
        //   577: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   580: aload_1         /* name */
        //   581: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   584: ldc_w           "' (JVM signature: "
        //   587: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   590: aload_2         /* signature */
        //   591: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   594: ldc_w           ") not resolved in "
        //   597: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   600: aload_0         /* this */
        //   601: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   604: bipush          58
        //   606: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   609: aload           allMembers
        //   611: checkcast       Ljava/lang/CharSequence;
        //   614: invokeinterface java/lang/CharSequence.length:()I
        //   619: ifne            626
        //   622: iconst_1       
        //   623: goto            627
        //   626: iconst_0       
        //   627: ifeq            636
        //   630: ldc_w           " no members found"
        //   633: goto            656
        //   636: new             Ljava/lang/StringBuilder;
        //   639: dup            
        //   640: invokespecial   java/lang/StringBuilder.<init>:()V
        //   643: bipush          10
        //   645: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   648: aload           allMembers
        //   650: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   653: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   656: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   659: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   662: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   665: athrow         
        //   666: aload           properties
        //   668: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
        //   671: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   674: areturn        
        //    StackMapTable: 00 0F FF 00 6C 00 00 00 01 07 01 2B FE 00 00 07 00 02 07 01 0A 07 01 0A FF 00 33 00 0B 07 00 02 07 01 0A 07 01 0A 00 00 00 00 00 07 00 99 00 07 00 9F 00 00 F9 00 3B FF 00 41 00 05 07 00 02 07 01 0A 07 01 0A 00 07 00 D0 00 00 FF 00 31 00 0D 07 00 02 07 01 0A 07 01 0A 00 00 00 00 00 00 00 07 01 58 00 07 00 9F 00 00 FF 00 5C 00 14 07 00 02 07 01 0A 07 01 0A 00 00 00 00 00 00 00 07 01 58 00 07 00 9F 07 00 04 00 00 00 00 00 07 00 04 00 00 FF 00 01 00 0E 07 00 02 07 01 0A 07 01 0A 00 00 00 00 00 00 00 07 01 58 00 07 00 9F 07 00 04 00 01 07 00 04 F8 00 12 FF 00 48 00 03 07 00 02 07 01 0A 07 01 0A 00 00 FF 00 65 00 07 00 00 00 00 00 00 07 01 0A 00 03 08 02 33 08 02 33 07 01 16 FF 00 00 00 07 00 00 00 00 00 00 07 01 0A 00 04 08 02 33 08 02 33 07 01 16 01 FF 00 08 00 07 00 00 00 00 00 00 07 01 0A 00 03 08 02 33 08 02 33 07 01 16 FF 00 13 00 00 00 04 08 02 33 08 02 33 07 01 16 07 01 0A FF 00 09 00 05 00 00 00 00 07 00 D0 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final FunctionDescriptor findFunctionDescriptor(@NotNull final String name, @NotNull final String signature) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* signature */
        //     7: ldc             "signature"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aconst_null    
        //    13: astore_3        /* members */
        //    14: aconst_null    
        //    15: astore          functions
        //    17: aload_1         /* name */
        //    18: ldc_w           "<init>"
        //    21: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    24: ifeq            341
        //    27: aload_0         /* this */
        //    28: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getConstructorDescriptors:()Ljava/util/Collection;
        //    31: checkcast       Ljava/lang/Iterable;
        //    34: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //    37: checkcast       Ljava/util/Collection;
        //    40: astore_3        /* members */
        //    41: aload_3         /* members */
        //    42: checkcast       Ljava/lang/Iterable;
        //    45: astore          $this$filter$iv
        //    47: iconst_0       
        //    48: istore          $i$f$filter
        //    50: aload           $this$filter$iv
        //    52: astore          7
        //    54: new             Ljava/util/ArrayList;
        //    57: dup            
        //    58: invokespecial   java/util/ArrayList.<init>:()V
        //    61: checkcast       Ljava/util/Collection;
        //    64: astore          destination$iv$iv
        //    66: iconst_0       
        //    67: istore          $i$f$filterTo
        //    69: aload           $this$filterTo$iv$iv
        //    71: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    76: astore          10
        //    78: aload           10
        //    80: invokeinterface java/util/Iterator.hasNext:()Z
        //    85: ifeq            330
        //    88: aload           10
        //    90: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    95: astore          element$iv$iv
        //    97: aload           element$iv$iv
        //    99: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   102: astore          descriptor
        //   104: iconst_0       
        //   105: istore          $i$a$-filter-KDeclarationContainerImpl$findFunctionDescriptor$1
        //   107: aload           descriptor
        //   109: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.isPrimary:()Z
        //   114: ifeq            292
        //   117: aload           descriptor
        //   119: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
        //   124: dup            
        //   125: ldc_w           "getContainingDeclaration(...)"
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   131: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   134: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.isMultiFieldValueClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   137: ifeq            292
        //   140: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper;
        //   143: aload           descriptor
        //   145: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   148: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapSignature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;
        //   151: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature.asString:()Ljava/lang/String;
        //   154: astore          initial
        //   156: aload           initial
        //   158: ldc_w           "constructor-impl"
        //   161: iconst_0       
        //   162: iconst_2       
        //   163: aconst_null    
        //   164: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.startsWith$default:(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
        //   167: ifeq            188
        //   170: aload           initial
        //   172: ldc_w           ")V"
        //   175: iconst_0       
        //   176: iconst_2       
        //   177: aconst_null    
        //   178: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.endsWith$default:(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
        //   181: ifeq            188
        //   184: iconst_1       
        //   185: goto            189
        //   188: iconst_0       
        //   189: ifne            242
        //   192: iconst_0       
        //   193: istore          $i$a$-require-KDeclarationContainerImpl$findFunctionDescriptor$1$descriptorSignature$1
        //   195: new             Ljava/lang/StringBuilder;
        //   198: dup            
        //   199: invokespecial   java/lang/StringBuilder.<init>:()V
        //   202: ldc_w           "Invalid signature of "
        //   205: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   208: aload           descriptor
        //   210: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   213: ldc_w           ": "
        //   216: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   219: aload           initial
        //   221: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   224: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   227: astore          null
        //   229: new             Ljava/lang/IllegalArgumentException;
        //   232: dup            
        //   233: aload           15
        //   235: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   238: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   241: athrow         
        //   242: new             Ljava/lang/StringBuilder;
        //   245: dup            
        //   246: invokespecial   java/lang/StringBuilder.<init>:()V
        //   249: aload           initial
        //   251: ldc_w           "V"
        //   254: checkcast       Ljava/lang/CharSequence;
        //   257: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.removeSuffix:(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
        //   260: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   263: aload           descriptor
        //   265: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
        //   270: dup            
        //   271: ldc_w           "getContainingDeclaration(...)"
        //   274: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   277: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   280: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.toJvmDescriptor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;)Ljava/lang/String;
        //   283: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   286: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   289: goto            306
        //   292: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper;
        //   295: aload           descriptor
        //   297: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   300: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapSignature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;
        //   303: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature.asString:()Ljava/lang/String;
        //   306: astore          descriptorSignature
        //   308: aload           descriptorSignature
        //   310: aload_2         /* signature */
        //   311: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   314: ifeq            78
        //   317: aload           destination$iv$iv
        //   319: aload           element$iv$iv
        //   321: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   326: pop            
        //   327: goto            78
        //   330: aload           destination$iv$iv
        //   332: checkcast       Ljava/util/List;
        //   335: nop            
        //   336: astore          functions
        //   338: goto            462
        //   341: aload_0         /* this */
        //   342: aload_1         /* name */
        //   343: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   346: dup            
        //   347: ldc_w           "identifier(...)"
        //   350: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   353: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getFunctions:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;
        //   356: astore_3        /* members */
        //   357: aload_3         /* members */
        //   358: checkcast       Ljava/lang/Iterable;
        //   361: astore          $this$filter$iv
        //   363: iconst_0       
        //   364: istore          $i$f$filter
        //   366: aload           $this$filter$iv
        //   368: astore          7
        //   370: new             Ljava/util/ArrayList;
        //   373: dup            
        //   374: invokespecial   java/util/ArrayList.<init>:()V
        //   377: checkcast       Ljava/util/Collection;
        //   380: astore          destination$iv$iv
        //   382: iconst_0       
        //   383: istore          $i$f$filterTo
        //   385: aload           $this$filterTo$iv$iv
        //   387: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   392: astore          10
        //   394: aload           10
        //   396: invokeinterface java/util/Iterator.hasNext:()Z
        //   401: ifeq            454
        //   404: aload           10
        //   406: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   411: astore          element$iv$iv
        //   413: aload           element$iv$iv
        //   415: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   418: astore          descriptor
        //   420: iconst_0       
        //   421: istore          $i$a$-filter-KDeclarationContainerImpl$findFunctionDescriptor$2
        //   423: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper;
        //   426: aload           descriptor
        //   428: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapSignature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;
        //   431: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature.asString:()Ljava/lang/String;
        //   434: aload_2         /* signature */
        //   435: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   438: ifeq            394
        //   441: aload           destination$iv$iv
        //   443: aload           element$iv$iv
        //   445: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   450: pop            
        //   451: goto            394
        //   454: aload           destination$iv$iv
        //   456: checkcast       Ljava/util/List;
        //   459: nop            
        //   460: astore          functions
        //   462: aload           functions
        //   464: invokeinterface java/util/List.size:()I
        //   469: iconst_1       
        //   470: if_icmpeq       601
        //   473: aload_3         /* members */
        //   474: checkcast       Ljava/lang/Iterable;
        //   477: ldc_w           "\n"
        //   480: checkcast       Ljava/lang/CharSequence;
        //   483: aconst_null    
        //   484: aconst_null    
        //   485: iconst_0       
        //   486: aconst_null    
        //   487: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$$Lambda$3.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$$Lambda$3;
        //   490: bipush          30
        //   492: aconst_null    
        //   493: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   496: astore          allMembers
        //   498: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   501: dup            
        //   502: new             Ljava/lang/StringBuilder;
        //   505: dup            
        //   506: invokespecial   java/lang/StringBuilder.<init>:()V
        //   509: ldc_w           "Function '"
        //   512: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   515: aload_1         /* name */
        //   516: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   519: ldc_w           "' (JVM signature: "
        //   522: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   525: aload_2         /* signature */
        //   526: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   529: ldc_w           ") not resolved in "
        //   532: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   535: aload_0         /* this */
        //   536: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   539: bipush          58
        //   541: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   544: aload           allMembers
        //   546: checkcast       Ljava/lang/CharSequence;
        //   549: invokeinterface java/lang/CharSequence.length:()I
        //   554: ifne            561
        //   557: iconst_1       
        //   558: goto            562
        //   561: iconst_0       
        //   562: ifeq            571
        //   565: ldc_w           " no members found"
        //   568: goto            591
        //   571: new             Ljava/lang/StringBuilder;
        //   574: dup            
        //   575: invokespecial   java/lang/StringBuilder.<init>:()V
        //   578: bipush          10
        //   580: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   583: aload           allMembers
        //   585: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   588: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   591: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   594: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   597: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   600: athrow         
        //   601: aload           functions
        //   603: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
        //   606: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   609: areturn        
        //    StackMapTable: 00 10 FF 00 4E 00 0B 07 00 02 07 01 0A 07 01 0A 07 00 99 00 00 00 00 07 00 99 00 07 00 9F 00 00 FF 00 6D 00 0F 07 00 02 07 01 0A 07 01 0A 07 00 99 00 00 00 00 07 00 99 00 07 00 9F 07 00 04 07 01 BB 00 07 01 0A 00 00 40 01 34 F9 00 31 FF 00 0D 00 0C 07 00 02 07 01 0A 07 01 0A 07 00 99 00 00 00 00 07 00 99 00 07 00 9F 07 00 04 00 01 07 01 0A F8 00 17 FF 00 0A 00 03 07 00 02 07 01 0A 07 01 0A 00 00 FF 00 34 00 0B 07 00 02 07 01 0A 07 01 0A 07 00 99 00 00 00 00 07 00 99 00 07 00 9F 00 00 F9 00 3B FF 00 07 00 05 07 00 02 07 01 0A 07 01 0A 07 00 99 07 00 D0 00 00 FF 00 62 00 06 00 00 00 00 00 07 01 0A 00 03 08 01 F2 08 01 F2 07 01 16 FF 00 00 00 06 00 00 00 00 00 07 01 0A 00 04 08 01 F2 08 01 F2 07 01 16 01 FF 00 08 00 06 00 00 00 00 00 07 01 0A 00 03 08 01 F2 08 01 F2 07 01 16 FF 00 13 00 00 00 04 08 01 F2 08 01 F2 07 01 16 07 01 0A FF 00 09 00 05 00 00 00 00 07 00 D0 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Method lookupMethod(final Class<?> $this$lookupMethod, final String name, final Class<?>[] parameterTypes, final Class<?> returnType, final boolean isStaticDefault) {
        if (isStaticDefault) {
            parameterTypes[0] = $this$lookupMethod;
        }
        final Method tryGetMethod = this.tryGetMethod($this$lookupMethod, name, parameterTypes, returnType);
        if (tryGetMethod != null) {
            final Method it = tryGetMethod;
            final int n = 0;
            return it;
        }
        final Class<?> superclass = $this$lookupMethod.getSuperclass();
        if (superclass != null) {
            final Method lookupMethod = this.lookupMethod(superclass, name, parameterTypes, returnType, isStaticDefault);
            if (lookupMethod != null) {
                final Method it2 = lookupMethod;
                final int n2 = 0;
                return it2;
            }
        }
        final Iterator<Class<?>> iterator = (Iterator<Class<?>>)ArrayIteratorKt.iterator($this$lookupMethod.getInterfaces());
        while (iterator.hasNext()) {
            final Class superInterface = iterator.next();
            Intrinsics.checkNotNull(superInterface);
            final Method lookupMethod2 = this.lookupMethod(superInterface, name, parameterTypes, returnType, isStaticDefault);
            if (lookupMethod2 != null) {
                final Method it3 = lookupMethod2;
                final int n3 = 0;
                return it3;
            }
            if (!isStaticDefault) {
                continue;
            }
            final Class defaultImpls = ReflectJavaClassFinderKt.tryLoadClass(ReflectClassUtilKt.getSafeClassLoader(superInterface), superInterface.getName() + "$DefaultImpls");
            if (defaultImpls == null) {
                continue;
            }
            parameterTypes[0] = superInterface;
            final Method tryGetMethod2 = this.tryGetMethod(defaultImpls, name, parameterTypes, returnType);
            if (tryGetMethod2 != null) {
                final Method it4 = tryGetMethod2;
                final int n4 = 0;
                return it4;
            }
        }
        return null;
    }
    
    private final Method tryGetMethod(final Class<?> $this$tryGetMethod, final String name, final Class<?>[] parameterTypes, final Class<?> returnType) {
        Method method3;
        try {
            final Method result = $this$tryGetMethod.getDeclaredMethod(name, (Class[])Arrays.copyOf(parameterTypes, parameterTypes.length));
            Method method2 = null;
            Label_0146: {
                if (!Intrinsics.areEqual(result.getReturnType(), returnType)) {
                    final Method[] declaredMethods = $this$tryGetMethod.getDeclaredMethods();
                    Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                    final Object[] $this$firstOrNull$iv = declaredMethods;
                    final int $i$f$firstOrNull = 0;
                    while (true) {
                        for (int i = 0; i < $this$firstOrNull$iv.length; ++i) {
                            final Object element$iv = $this$firstOrNull$iv[i];
                            final Method method = (Method)element$iv;
                            final int n = 0;
                            if (Intrinsics.areEqual(method.getName(), name) && Intrinsics.areEqual(method.getReturnType(), returnType) && Arrays.equals(method.getParameterTypes(), parameterTypes)) {
                                final Object o = element$iv;
                                method2 = (Method)o;
                                break Label_0146;
                            }
                        }
                        final Object o = null;
                        continue;
                    }
                }
                method2 = result;
            }
            method3 = method2;
        }
        catch (final NoSuchMethodException e) {
            method3 = null;
        }
        return method3;
    }
    
    private final Constructor<?> tryGetConstructor(final Class<?> $this$tryGetConstructor, final List<? extends Class<?>> parameterTypes) {
        Constructor<?> declaredConstructor;
        try {
            final Collection $this$toTypedArray$iv = parameterTypes;
            final int $i$f$toTypedArray = 0;
            final Collection thisCollection$iv = $this$toTypedArray$iv;
            final Class[] original = thisCollection$iv.toArray(new Class[0]);
            declaredConstructor = $this$tryGetConstructor.getDeclaredConstructor((Class<?>[])Arrays.copyOf(original, original.length));
        }
        catch (final NoSuchMethodException e) {
            declaredConstructor = null;
        }
        return declaredConstructor;
    }
    
    @Nullable
    public final Method findMethodBySignature(@NotNull final String name, @NotNull final String desc) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.areEqual(name, "<init>")) {
            return null;
        }
        final FunctionJvmDescriptor functionJvmDescriptor = this.parseJvmDescriptor(desc, true);
        final Collection $this$toTypedArray$iv = functionJvmDescriptor.getParameters();
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        final Class[] parameterTypes = thisCollection$iv.toArray(new Class[0]);
        final Class<?> returnType2 = functionJvmDescriptor.getReturnType();
        Intrinsics.checkNotNull(returnType2);
        final Class returnType = returnType2;
        final Method lookupMethod = this.lookupMethod(this.getMethodOwner(), name, parameterTypes, returnType, false);
        if (lookupMethod != null) {
            final Method it = lookupMethod;
            final int n = 0;
            return it;
        }
        if (this.getMethodOwner().isInterface()) {
            final Method lookupMethod2 = this.lookupMethod(Object.class, name, parameterTypes, returnType, false);
            if (lookupMethod2 != null) {
                final Method it = lookupMethod2;
                final int n2 = 0;
                return it;
            }
        }
        return null;
    }
    
    @Nullable
    public final Method findDefaultMethod(@NotNull final String name, @NotNull final String desc, final boolean isMember) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.areEqual(name, "<init>")) {
            return null;
        }
        final ArrayList parameterTypes = new ArrayList();
        if (isMember) {
            parameterTypes.add(this.getJClass());
        }
        final FunctionJvmDescriptor jvmDescriptor = this.parseJvmDescriptor(desc, true);
        this.addParametersAndMasks(parameterTypes, jvmDescriptor.getParameters(), false);
        final Class<?> methodOwner = this.getMethodOwner();
        final String string = name + "$default";
        final Collection $this$toTypedArray$iv = parameterTypes;
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        final Class[] parameterTypes2 = thisCollection$iv.toArray(new Class[0]);
        final Class<?> returnType = jvmDescriptor.getReturnType();
        Intrinsics.checkNotNull(returnType);
        return this.lookupMethod(methodOwner, string, parameterTypes2, returnType, isMember);
    }
    
    @Nullable
    public final Constructor<?> findConstructorBySignature(@NotNull final String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return this.tryGetConstructor(this.getJClass(), this.parseJvmDescriptor(desc, false).getParameters());
    }
    
    @Nullable
    public final Constructor<?> findDefaultConstructor(@NotNull final String desc) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "desc"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: aload_0         /* this */
        //     9: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: invokespecial   java/util/ArrayList.<init>:()V
        //    19: astore_2       
        //    20: aload_2        
        //    21: astore_3       
        //    22: astore          7
        //    24: astore          6
        //    26: iconst_0       
        //    27: istore          $i$a$-also-KDeclarationContainerImpl$findDefaultConstructor$1
        //    29: aload_0         /* this */
        //    30: aload_1         /* desc */
        //    31: iconst_0       
        //    32: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.parseJvmDescriptor:(Ljava/lang/String;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$FunctionJvmDescriptor;
        //    35: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$FunctionJvmDescriptor.getParameters:()Ljava/util/List;
        //    38: astore          parsedParameters
        //    40: aload_0         /* this */
        //    41: aload_3         /* parameterTypes */
        //    42: checkcast       Ljava/util/List;
        //    45: aload           parsedParameters
        //    47: iconst_1       
        //    48: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.addParametersAndMasks:(Ljava/util/List;Ljava/util/List;Z)V
        //    51: nop            
        //    52: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //    55: astore          8
        //    57: aload           6
        //    59: aload           7
        //    61: aload_2        
        //    62: checkcast       Ljava/util/List;
        //    65: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl.tryGetConstructor:(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;
        //    68: areturn        
        //    Signature:
        //  (Ljava/lang/String;)Ljava/lang/reflect/Constructor<*>;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void addParametersAndMasks(final List<Class<?>> result, final List<? extends Class<?>> valueParameters, final boolean isConstructor) {
        final List withoutMarker = Intrinsics.areEqual(CollectionsKt___CollectionsKt.lastOrNull((List<?>)valueParameters), KDeclarationContainerImpl.DEFAULT_CONSTRUCTOR_MARKER) ? valueParameters.subList(0, valueParameters.size() - 1) : valueParameters;
        result.addAll(withoutMarker);
        for (int n = (withoutMarker.size() + 32 - 1) / 32, i = 0; i < n; ++i) {
            final int it = i;
            final int n2 = 0;
            final Class<Integer> type = Integer.TYPE;
            Intrinsics.checkNotNullExpressionValue(type, "TYPE");
            result.add(type);
        }
        final Class<?> object = isConstructor ? KDeclarationContainerImpl.DEFAULT_CONSTRUCTOR_MARKER : Object.class;
        Intrinsics.checkNotNull(object);
        result.add(object);
    }
    
    private final FunctionJvmDescriptor parseJvmDescriptor(final String desc, final boolean parseReturnType) {
        final ArrayList result = new ArrayList();
        int begin;
        int end;
        for (begin = 1; desc.charAt(begin) != ')'; begin = end) {
            for (end = begin; desc.charAt(end) == '['; ++end) {}
            final char char1 = desc.charAt(end);
            if (StringsKt__StringsKt.contains$default("VZCBSIFJD", char1, false, 2, null)) {
                ++end;
            }
            else {
                if (char1 != 'L') {
                    throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
                }
                end = StringsKt__StringsKt.indexOf$default(desc, ';', begin, false, 4, null) + 1;
            }
            result.add(this.parseType(desc, begin, end));
        }
        final Class returnType = parseReturnType ? this.parseType(desc, begin + 1, desc.length()) : null;
        return new FunctionJvmDescriptor(result, returnType);
    }
    
    private final Class<?> parseType(final String desc, final int begin, final int end) {
        final char char1 = desc.charAt(begin);
        Class<?> clazz;
        if (char1 == 'L') {
            final ClassLoader safeClassLoader = ReflectClassUtilKt.getSafeClassLoader(this.getJClass());
            final String substring = desc.substring(begin + 1, end - 1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            Intrinsics.checkNotNullExpressionValue(clazz = safeClassLoader.loadClass(StringsKt__StringsJVMKt.replace$default(substring, '/', '.', false, 4, null)), "loadClass(...)");
        }
        else if (char1 == '[') {
            clazz = UtilKt.createArrayType(this.parseType(desc, begin + 1, end));
        }
        else if (char1 == 'V') {
            Intrinsics.checkNotNullExpressionValue(clazz = Void.TYPE, "TYPE");
        }
        else if (char1 == 'Z') {
            clazz = Boolean.TYPE;
        }
        else if (char1 == 'C') {
            clazz = Character.TYPE;
        }
        else if (char1 == 'B') {
            clazz = Byte.TYPE;
        }
        else if (char1 == 'S') {
            clazz = Short.TYPE;
        }
        else if (char1 == 'I') {
            clazz = Integer.TYPE;
        }
        else if (char1 == 'F') {
            clazz = Float.TYPE;
        }
        else if (char1 == 'J') {
            clazz = Long.TYPE;
        }
        else {
            if (char1 != 'D') {
                throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
            }
            clazz = Double.TYPE;
        }
        return clazz;
    }
    
    private static final int findPropertyDescriptor$lambda$3(final DescriptorVisibility first, final DescriptorVisibility second) {
        final Integer compare = DescriptorVisibilities.compare(first, second);
        return (compare != null) ? compare : 0;
    }
    
    private static final int findPropertyDescriptor$lambda$4(final Function2 $tmp0, final Object p0, final Object p1) {
        Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
        return $tmp0.invoke(p0, p1).intValue();
    }
    
    private static final CharSequence findPropertyDescriptor$lambda$5(final PropertyDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return DescriptorRenderer.DEBUG_TEXT.render(descriptor) + " | " + RuntimeTypeMapper.INSTANCE.mapPropertySignature(descriptor).asString();
    }
    
    private static final CharSequence findFunctionDescriptor$lambda$9(final FunctionDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return DescriptorRenderer.DEBUG_TEXT.render(descriptor) + " | " + RuntimeTypeMapper.INSTANCE.mapSignature(descriptor).asString();
    }
    
    public static final /* synthetic */ Regex access$getLOCAL_PROPERTY_SIGNATURE$cp() {
        return KDeclarationContainerImpl.LOCAL_PROPERTY_SIGNATURE;
    }
    
    static {
        Companion = new Companion(null);
        DEFAULT_CONSTRUCTOR_MARKER = Class.forName("xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker");
        LOCAL_PROPERTY_SIGNATURE = new Regex("<v#(\\d+)>");
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b¦\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V", "moduleData", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "getModuleData", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", "moduleData$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public abstract class Data
    {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
        @NotNull
        private final ReflectProperties.LazySoftVal moduleData$delegate;
        
        public Data() {
            this.moduleData$delegate = ReflectProperties.lazySoft((Function0<Object>)new KDeclarationContainerImpl$Data$$Lambda$0(KDeclarationContainerImpl.this));
        }
        
        @NotNull
        public final RuntimeModuleData getModuleData() {
            final Object value = this.moduleData$delegate.getValue(this, Data.$$delegatedProperties[0]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (RuntimeModuleData)value;
        }
        
        private static final RuntimeModuleData moduleData_delegate$lambda$0(final KDeclarationContainerImpl this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return ModuleByClassLoaderKt.getOrCreateModule(this$0.getJClass());
        }
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;")) };
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "", "<init>", "(Ljava/lang/String;I)V", "DECLARED", "INHERITED", "accept", "", "member", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    protected enum MemberBelonginess
    {
        DECLARED, 
        INHERITED;
        
        private static final /* synthetic */ MemberBelonginess[] $VALUES;
        
        public final boolean accept(@NotNull final CallableMemberDescriptor member) {
            Intrinsics.checkNotNullParameter(member, "member");
            return member.getKind().isReal() == (this == MemberBelonginess.DECLARED);
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])MemberBelonginess.$VALUES);
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$FunctionJvmDescriptor;", "", "parameters", "", "Ljava/lang/Class;", "returnType", "<init>", "(Ljava/util/List;Ljava/lang/Class;)V", "getParameters", "()Ljava/util/List;", "getReturnType", "()Ljava/lang/Class;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    private static final class FunctionJvmDescriptor
    {
        @NotNull
        private final List<Class<?>> parameters;
        @Nullable
        private final Class<?> returnType;
        
        public FunctionJvmDescriptor(@NotNull final List<? extends Class<?>> parameters, @Nullable final Class<?> returnType) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.parameters = (List<Class<?>>)parameters;
            this.returnType = returnType;
        }
        
        @NotNull
        public final List<Class<?>> getParameters() {
            return this.parameters;
        }
        
        @Nullable
        public final Class<?> getReturnType() {
            return this.returnType;
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$Companion;", "", "<init>", "()V", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "Ljava/lang/Class;", "LOCAL_PROPERTY_SIGNATURE", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/Regex;", "getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection", "()Lkotlin/text/Regex;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Regex getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection() {
            return KDeclarationContainerImpl.access$getLOCAL_PROPERTY_SIGNATURE$cp();
        }
    }
}
