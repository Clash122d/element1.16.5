// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import java.util.List;
import java.lang.reflect.TypeVariable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;

@SourceDebugExtension({ "SMAP\nReflectJavaClassifierType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaClassifierType.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClassifierType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1#2:65\n1557#3:66\n1628#3,3:67\n*S KotlinDebug\n*F\n+ 1 ReflectJavaClassifierType.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClassifierType\n*L\n50#1:66\n50#1:67,3\n*E\n" })
public final class ReflectJavaClassifierType extends ReflectJavaType implements JavaClassifierType
{
    @NotNull
    private final Type reflectType;
    @NotNull
    private final JavaClassifier classifier;
    
    public ReflectJavaClassifierType(@NotNull final Type reflectType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "reflectType"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_1         /* reflectType */
        //    12: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType.reflectType:Ljava/lang/reflect/Type;
        //    15: aload_0         /* this */
        //    16: aload_0         /* this */
        //    17: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType;
        //    20: astore_2       
        //    21: astore          7
        //    23: iconst_0       
        //    24: istore_3        /* $i$a$-run-ReflectJavaClassifierType$classifier$1 */
        //    25: aload_2         /* $this$classifier_u24lambda_u240 */
        //    26: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType.getReflectType:()Ljava/lang/reflect/Type;
        //    29: astore          type
        //    31: aload           type
        //    33: astore          5
        //    35: aload           5
        //    37: instanceof      Ljava/lang/Class;
        //    40: ifeq            61
        //    43: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClass;
        //    46: dup            
        //    47: aload           type
        //    49: checkcast       Ljava/lang/Class;
        //    52: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClass.<init>:(Ljava/lang/Class;)V
        //    55: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifier;
        //    58: goto            168
        //    61: aload           5
        //    63: instanceof      Ljava/lang/reflect/TypeVariable;
        //    66: ifeq            87
        //    69: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaTypeParameter;
        //    72: dup            
        //    73: aload           type
        //    75: checkcast       Ljava/lang/reflect/TypeVariable;
        //    78: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaTypeParameter.<init>:(Ljava/lang/reflect/TypeVariable;)V
        //    81: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifier;
        //    84: goto            168
        //    87: aload           5
        //    89: instanceof      Ljava/lang/reflect/ParameterizedType;
        //    92: ifeq            127
        //    95: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClass;
        //    98: dup            
        //    99: aload           type
        //   101: checkcast       Ljava/lang/reflect/ParameterizedType;
        //   104: invokeinterface java/lang/reflect/ParameterizedType.getRawType:()Ljava/lang/reflect/Type;
        //   109: dup            
        //   110: ldc             "null cannot be cast to non-null type java.lang.Class<*>"
        //   112: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   115: checkcast       Ljava/lang/Class;
        //   118: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClass.<init>:(Ljava/lang/Class;)V
        //   121: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifier;
        //   124: goto            168
        //   127: new             Ljava/lang/IllegalStateException;
        //   130: dup            
        //   131: new             Ljava/lang/StringBuilder;
        //   134: dup            
        //   135: invokespecial   java/lang/StringBuilder.<init>:()V
        //   138: ldc             "Not a classifier type ("
        //   140: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   143: aload           type
        //   145: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   148: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   151: ldc             "): "
        //   153: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   156: aload           type
        //   158: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   161: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   164: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   167: athrow         
        //   168: astore          classifier
        //   170: aload           classifier
        //   172: aload           7
        //   174: swap           
        //   175: nop            
        //   176: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType.classifier:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifier;
        //   179: return         
        //    StackMapTable: 00 04 FF 00 3D 00 08 00 00 00 00 07 00 2F 07 00 2F 00 07 00 02 00 00 19 F8 00 27 FF 00 28 00 08 00 00 00 00 00 00 00 07 00 02 00 01 07 00 2D
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public Type getReflectType() {
        return this.reflectType;
    }
    
    @NotNull
    @Override
    public JavaClassifier getClassifier() {
        return this.classifier;
    }
    
    @NotNull
    @Override
    public String getClassifierQualifiedName() {
        throw new UnsupportedOperationException("Type not found: " + this.getReflectType());
    }
    
    @NotNull
    @Override
    public String getPresentableText() {
        return this.getReflectType().toString();
    }
    
    @Override
    public boolean isRaw() {
        final Type $this$_get_isRaw__u24lambda_u241 = this.getReflectType();
        final int n = 0;
        if ($this$_get_isRaw__u24lambda_u241 instanceof Class) {
            final TypeVariable[] typeParameters = ((Class)$this$_get_isRaw__u24lambda_u241).getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            if (typeParameters.length != 0) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    @Override
    public List<JavaType> getTypeArguments() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType.getReflectType:()Ljava/lang/reflect/Type;
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectClassUtilKt.getParameterizedTypeArguments:(Ljava/lang/reflect/Type;)Ljava/util/List;
        //     7: checkcast       Ljava/lang/Iterable;
        //    10: astore_1       
        //    11: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType.Factory:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType$Factory;
        //    14: astore_2       
        //    15: iconst_0       
        //    16: istore_3        /* $i$f$map */
        //    17: aload_1         /* $this$map$iv */
        //    18: astore          4
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: aload_1         /* $this$map$iv */
        //    25: bipush          10
        //    27: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    30: invokespecial   java/util/ArrayList.<init>:(I)V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$mapTo
        //    41: aload           $this$mapTo$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          7
        //    50: aload           7
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            101
        //    60: aload           7
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          item$iv$iv
        //    69: aload           destination$iv$iv
        //    71: aload           item$iv$iv
        //    73: checkcast       Ljava/lang/reflect/Type;
        //    76: astore          9
        //    78: astore          11
        //    80: iconst_0       
        //    81: istore          $i$a$-map-ReflectJavaClassifierType$typeArguments$1
        //    83: aload_2        
        //    84: aload           p0
        //    86: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType$Factory.create:(Ljava/lang/reflect/Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType;
        //    89: aload           11
        //    91: swap           
        //    92: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    97: pop            
        //    98: goto            50
        //   101: aload           destination$iv$iv
        //   103: checkcast       Ljava/util/List;
        //   106: nop            
        //   107: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;>;
        //    StackMapTable: 00 02 FF 00 32 00 08 00 00 07 00 0C 00 00 07 00 99 00 07 00 9F 00 00 FF 00 32 00 06 00 00 00 00 00 07 00 99 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Collection<JavaAnnotation> getAnnotations() {
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @Nullable
    @Override
    public JavaAnnotation findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return null;
    }
    
    @Override
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }
}
