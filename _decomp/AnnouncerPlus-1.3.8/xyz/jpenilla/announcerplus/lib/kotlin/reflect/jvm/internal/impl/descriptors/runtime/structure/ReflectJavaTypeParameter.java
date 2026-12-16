// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.lang.annotation.Annotation;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.AnnotatedElement;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.TypeVariable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;

@SourceDebugExtension({ "SMAP\nReflectJavaTypeParameter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaTypeParameter.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaTypeParameter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,50:1\n11102#2:51\n11437#2,3:52\n*S KotlinDebug\n*F\n+ 1 ReflectJavaTypeParameter.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaTypeParameter\n*L\n29#1:51\n29#1:52,3\n*E\n" })
public final class ReflectJavaTypeParameter extends ReflectJavaElement implements ReflectJavaAnnotationOwner, JavaTypeParameter
{
    @NotNull
    private final TypeVariable<?> typeVariable;
    
    public ReflectJavaTypeParameter(@NotNull final TypeVariable<?> typeVariable) {
        Intrinsics.checkNotNullParameter(typeVariable, "typeVariable");
        this.typeVariable = typeVariable;
    }
    
    @NotNull
    @Override
    public List<ReflectJavaClassifierType> getUpperBounds() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaTypeParameter.typeVariable:Ljava/lang/reflect/TypeVariable;
        //     4: invokeinterface java/lang/reflect/TypeVariable.getBounds:()[Ljava/lang/reflect/Type;
        //     9: dup            
        //    10: ldc             "getBounds(...)"
        //    12: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: checkcast       [Ljava/lang/Object;
        //    18: astore_2        /* $this$map$iv */
        //    19: iconst_0       
        //    20: istore_3        /* $i$f$map */
        //    21: aload_2         /* $this$map$iv */
        //    22: astore          4
        //    24: new             Ljava/util/ArrayList;
        //    27: dup            
        //    28: aload_2         /* $this$map$iv */
        //    29: arraylength    
        //    30: invokespecial   java/util/ArrayList.<init>:(I)V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$mapTo
        //    41: iconst_0       
        //    42: istore          7
        //    44: aload           $this$mapTo$iv$iv
        //    46: arraylength    
        //    47: istore          8
        //    49: iload           7
        //    51: iload           8
        //    53: if_icmpge       101
        //    56: aload           $this$mapTo$iv$iv
        //    58: iload           7
        //    60: aaload         
        //    61: astore          item$iv$iv
        //    63: aload           destination$iv$iv
        //    65: aload           item$iv$iv
        //    67: checkcast       Ljava/lang/reflect/Type;
        //    70: astore          10
        //    72: astore          12
        //    74: iconst_0       
        //    75: istore          $i$a$-map-ReflectJavaTypeParameter$upperBounds$bounds$1
        //    77: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType;
        //    80: dup            
        //    81: aload           p0
        //    83: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType.<init>:(Ljava/lang/reflect/Type;)V
        //    86: aload           12
        //    88: swap           
        //    89: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    94: pop            
        //    95: iinc            7, 1
        //    98: goto            49
        //   101: aload           destination$iv$iv
        //   103: checkcast       Ljava/util/List;
        //   106: nop            
        //   107: astore_1        /* bounds */
        //   108: aload_1         /* bounds */
        //   109: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.singleOrNull:(Ljava/util/List;)Ljava/lang/Object;
        //   112: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType;
        //   115: dup            
        //   116: ifnull          125
        //   119: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType.getReflectType:()Ljava/lang/reflect/Type;
        //   122: goto            127
        //   125: pop            
        //   126: aconst_null    
        //   127: ldc             Ljava/lang/Object;.class
        //   129: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   132: ifeq            139
        //   135: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   138: areturn        
        //   139: aload_1         /* bounds */
        //   140: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType;>;
        //    StackMapTable: 00 05 FF 00 31 00 09 00 00 00 00 07 00 31 07 00 38 00 01 01 00 00 FF 00 33 00 06 00 00 00 00 00 07 00 38 00 00 FF 00 17 00 02 00 07 00 45 00 01 07 00 3C 41 07 00 3A 0B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    public AnnotatedElement getElement() {
        final TypeVariable<?> typeVariable = this.typeVariable;
        return (typeVariable instanceof AnnotatedElement) ? typeVariable : null;
    }
    
    @NotNull
    @Override
    public Name getName() {
        final Name identifier = Name.identifier(this.typeVariable.getName());
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return identifier;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ReflectJavaTypeParameter && Intrinsics.areEqual(this.typeVariable, ((ReflectJavaTypeParameter)other).typeVariable);
    }
    
    @Override
    public int hashCode() {
        return this.typeVariable.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.typeVariable;
    }
    
    @NotNull
    @Override
    public List<ReflectJavaAnnotation> getAnnotations() {
        final AnnotatedElement element = this.getElement();
        if (element != null) {
            final Annotation[] declaredAnnotations = element.getDeclaredAnnotations();
            final Object o;
            if (declaredAnnotations != null && (o = ReflectJavaAnnotationOwnerKt.getAnnotations(declaredAnnotations)) != null) {
                return (List<ReflectJavaAnnotation>)o;
            }
        }
        Object o = CollectionsKt__CollectionsKt.emptyList();
        return (List<ReflectJavaAnnotation>)o;
    }
    
    @Nullable
    @Override
    public ReflectJavaAnnotation findAnnotation(final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        final AnnotatedElement element = this.getElement();
        if (element != null) {
            final Annotation[] declaredAnnotations = element.getDeclaredAnnotations();
            if (declaredAnnotations != null) {
                return ReflectJavaAnnotationOwnerKt.findAnnotation(declaredAnnotations, fqName);
            }
        }
        return null;
    }
    
    @Override
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }
}
