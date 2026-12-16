// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.Map;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public final class TypeAliasExpansion
{
    @NotNull
    public static final Companion Companion;
    @Nullable
    private final TypeAliasExpansion parent;
    @NotNull
    private final TypeAliasDescriptor descriptor;
    @NotNull
    private final List<TypeProjection> arguments;
    @NotNull
    private final Map<TypeParameterDescriptor, TypeProjection> mapping;
    
    private TypeAliasExpansion(final TypeAliasExpansion parent, final TypeAliasDescriptor descriptor, final List<? extends TypeProjection> arguments, final Map<TypeParameterDescriptor, ? extends TypeProjection> mapping) {
        this.parent = parent;
        this.descriptor = descriptor;
        this.arguments = (List<TypeProjection>)arguments;
        this.mapping = (Map<TypeParameterDescriptor, TypeProjection>)mapping;
    }
    
    @NotNull
    public final TypeAliasDescriptor getDescriptor() {
        return this.descriptor;
    }
    
    @NotNull
    public final List<TypeProjection> getArguments() {
        return this.arguments;
    }
    
    @Nullable
    public final TypeProjection getReplacement(@NotNull final TypeConstructor constructor) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        final ClassifierDescriptor descriptor = constructor.getDeclarationDescriptor();
        return (descriptor instanceof TypeParameterDescriptor) ? this.mapping.get(descriptor) : null;
    }
    
    public final boolean isRecursion(@NotNull final TypeAliasDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!Intrinsics.areEqual(this.descriptor, descriptor)) {
            final TypeAliasExpansion parent = this.parent;
            if (parent == null || !parent.isRecursion(descriptor)) {
                return false;
            }
        }
        return true;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @SourceDebugExtension({ "SMAP\nTypeAliasExpansion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasExpansion.kt\norg/jetbrains/kotlin/types/TypeAliasExpansion$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1557#2:44\n1628#2,3:45\n*S KotlinDebug\n*F\n+ 1 TypeAliasExpansion.kt\norg/jetbrains/kotlin/types/TypeAliasExpansion$Companion\n*L\n34#1:44\n34#1:45,3\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final TypeAliasExpansion create(@Nullable final TypeAliasExpansion parent, @NotNull final TypeAliasDescriptor typeAliasDescriptor, @NotNull final List<? extends TypeProjection> arguments) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "typeAliasDescriptor"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_3         /* arguments */
            //     7: ldc             "arguments"
            //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_2         /* typeAliasDescriptor */
            //    13: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //    18: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //    23: dup            
            //    24: ldc             "getParameters(...)"
            //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    29: checkcast       Ljava/lang/Iterable;
            //    32: astore          $this$map$iv
            //    34: iconst_0       
            //    35: istore          $i$f$map
            //    37: aload           $this$map$iv
            //    39: astore          7
            //    41: new             Ljava/util/ArrayList;
            //    44: dup            
            //    45: aload           $this$map$iv
            //    47: bipush          10
            //    49: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    52: invokespecial   java/util/ArrayList.<init>:(I)V
            //    55: checkcast       Ljava/util/Collection;
            //    58: astore          destination$iv$iv
            //    60: iconst_0       
            //    61: istore          $i$f$mapTo
            //    63: aload           $this$mapTo$iv$iv
            //    65: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    70: astore          10
            //    72: aload           10
            //    74: invokeinterface java/util/Iterator.hasNext:()Z
            //    79: ifeq            124
            //    82: aload           10
            //    84: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    89: astore          item$iv$iv
            //    91: aload           destination$iv$iv
            //    93: aload           item$iv$iv
            //    95: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //    98: astore          12
            //   100: astore          14
            //   102: iconst_0       
            //   103: istore          $i$a$-map-TypeAliasExpansion$Companion$create$typeParameters$1
            //   105: aload           it
            //   107: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getOriginal:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   112: aload           14
            //   114: swap           
            //   115: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   120: pop            
            //   121: goto            72
            //   124: aload           destination$iv$iv
            //   126: checkcast       Ljava/util/List;
            //   129: nop            
            //   130: astore          typeParameters
            //   132: aload           typeParameters
            //   134: checkcast       Ljava/lang/Iterable;
            //   137: aload_3         /* arguments */
            //   138: checkcast       Ljava/lang/Iterable;
            //   141: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
            //   144: checkcast       Ljava/lang/Iterable;
            //   147: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
            //   150: astore          mappedArguments
            //   152: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion;
            //   155: dup            
            //   156: aload_1         /* parent */
            //   157: aload_2         /* typeAliasDescriptor */
            //   158: aload_3         /* arguments */
            //   159: aload           mappedArguments
            //   161: aconst_null    
            //   162: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;Ljava/util/List;Ljava/util/Map;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
            //   165: areturn        
            //    Signature:
            //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion;
            //    StackMapTable: 00 02 FF 00 48 00 0B 00 07 00 0A 07 00 22 07 00 46 00 00 00 00 07 00 40 00 07 00 48 00 00 F9 00 33
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
    }
}
