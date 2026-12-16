// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.lang.annotation.Annotation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;

@SourceDebugExtension({ "SMAP\nReflectJavaAnnotation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaAnnotation.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaAnnotation\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,43:1\n11102#2:44\n11437#2,3:45\n*S KotlinDebug\n*F\n+ 1 ReflectJavaAnnotation.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaAnnotation\n*L\n26#1:44\n26#1:45,3\n*E\n" })
public final class ReflectJavaAnnotation extends ReflectJavaElement implements JavaAnnotation
{
    @NotNull
    private final Annotation annotation;
    
    public ReflectJavaAnnotation(@NotNull final Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.annotation = annotation;
    }
    
    @NotNull
    public final Annotation getAnnotation() {
        return this.annotation;
    }
    
    @NotNull
    @Override
    public Collection<JavaAnnotationArgument> getArguments() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotation.annotation:Ljava/lang/annotation/Annotation;
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getAnnotationClass:(Ljava/lang/annotation/Annotation;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //     7: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;)Ljava/lang/Class;
        //    10: invokevirtual   java/lang/Class.getDeclaredMethods:()[Ljava/lang/reflect/Method;
        //    13: dup            
        //    14: ldc             "getDeclaredMethods(...)"
        //    16: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    19: checkcast       [Ljava/lang/Object;
        //    22: astore_1        /* $this$map$iv */
        //    23: iconst_0       
        //    24: istore_2        /* $i$f$map */
        //    25: aload_1         /* $this$map$iv */
        //    26: astore_3       
        //    27: new             Ljava/util/ArrayList;
        //    30: dup            
        //    31: aload_1         /* $this$map$iv */
        //    32: arraylength    
        //    33: invokespecial   java/util/ArrayList.<init>:(I)V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapTo
        //    44: iconst_0       
        //    45: istore          6
        //    47: aload_3         /* $this$mapTo$iv$iv */
        //    48: arraylength    
        //    49: istore          7
        //    51: iload           6
        //    53: iload           7
        //    55: if_icmpge       126
        //    58: aload_3         /* $this$mapTo$iv$iv */
        //    59: iload           6
        //    61: aaload         
        //    62: astore          item$iv$iv
        //    64: aload           destination$iv$iv
        //    66: aload           item$iv$iv
        //    68: checkcast       Ljava/lang/reflect/Method;
        //    71: astore          9
        //    73: astore          11
        //    75: iconst_0       
        //    76: istore          $i$a$-map-ReflectJavaAnnotation$arguments$1
        //    78: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotationArgument.Factory:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotationArgument$Factory;
        //    81: aload           method
        //    83: aload_0         /* this */
        //    84: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotation.annotation:Ljava/lang/annotation/Annotation;
        //    87: iconst_0       
        //    88: anewarray       Ljava/lang/Object;
        //    91: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //    94: dup            
        //    95: ldc             "invoke(...)"
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   100: aload           method
        //   102: invokevirtual   java/lang/reflect/Method.getName:()Ljava/lang/String;
        //   105: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   108: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotationArgument$Factory.create:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotationArgument;
        //   111: aload           11
        //   113: swap           
        //   114: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   119: pop            
        //   120: iinc            6, 1
        //   123: goto            51
        //   126: aload           destination$iv$iv
        //   128: checkcast       Ljava/util/List;
        //   131: nop            
        //   132: checkcast       Ljava/util/Collection;
        //   135: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;>;
        //    StackMapTable: 00 02 FF 00 33 00 08 07 00 02 00 00 07 00 3E 07 00 45 00 01 01 00 00 FF 00 4A 00 05 00 00 00 00 07 00 45 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public ClassId getClassId() {
        return ReflectClassUtilKt.getClassId(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(this.annotation)));
    }
    
    @NotNull
    @Override
    public ReflectJavaClass resolve() {
        return new ReflectJavaClass(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(this.annotation)));
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ReflectJavaAnnotation && this.annotation == ((ReflectJavaAnnotation)other).annotation;
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.annotation);
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.annotation;
    }
    
    @Override
    public boolean isIdeExternalAnnotation() {
        return false;
    }
    
    @Override
    public boolean isFreshlySupportedTypeUseAnnotation() {
        return false;
    }
}
