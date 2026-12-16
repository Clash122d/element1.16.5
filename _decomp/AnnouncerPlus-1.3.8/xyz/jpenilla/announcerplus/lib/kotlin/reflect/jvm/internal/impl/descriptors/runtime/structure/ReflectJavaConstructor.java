// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Member;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.lang.reflect.Modifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Constructor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;

@SourceDebugExtension({ "SMAP\nReflectJavaConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaConstructor.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaConstructor\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,51:1\n11102#2:52\n11437#2,3:53\n*S KotlinDebug\n*F\n+ 1 ReflectJavaConstructor.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaConstructor\n*L\n49#1:52\n49#1:53,3\n*E\n" })
public final class ReflectJavaConstructor extends ReflectJavaMember implements JavaConstructor
{
    @NotNull
    private final Constructor<?> member;
    
    public ReflectJavaConstructor(@NotNull final Constructor<?> member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.member = member;
    }
    
    @NotNull
    @Override
    public Constructor<?> getMember() {
        return this.member;
    }
    
    @NotNull
    @Override
    public List<JavaValueParameter> getValueParameters() {
        final Type[] types = this.getMember().getGenericParameterTypes();
        Intrinsics.checkNotNull(types);
        if (types.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        final Class klass = this.getMember().getDeclaringClass();
        final Type[] realTypes = (klass.getDeclaringClass() != null && !Modifier.isStatic(klass.getModifiers())) ? ArraysKt___ArraysJvmKt.copyOfRange(types, 1, types.length) : types;
        final Annotation[][] annotations = this.getMember().getParameterAnnotations();
        if (annotations.length < realTypes.length) {
            throw new IllegalStateException("Illegal generic signature: " + this.getMember());
        }
        Annotation[][] array;
        if (annotations.length > realTypes.length) {
            Intrinsics.checkNotNull(annotations);
            array = ArraysKt___ArraysJvmKt.copyOfRange(annotations, annotations.length - realTypes.length, annotations.length);
        }
        else {
            array = annotations;
        }
        final Annotation[][] realAnnotations = array;
        Intrinsics.checkNotNull(realTypes);
        final Type[] parameterTypes = realTypes;
        Intrinsics.checkNotNull(realAnnotations);
        return this.getValueParameters(parameterTypes, realAnnotations, this.getMember().isVarArgs());
    }
    
    @NotNull
    @Override
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaConstructor.getMember:()Ljava/lang/reflect/Constructor;
        //     4: invokevirtual   java/lang/reflect/Constructor.getTypeParameters:()[Ljava/lang/reflect/TypeVariable;
        //     7: dup            
        //     8: ldc             "getTypeParameters(...)"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: checkcast       [Ljava/lang/Object;
        //    16: astore_1        /* $this$map$iv */
        //    17: iconst_0       
        //    18: istore_2        /* $i$f$map */
        //    19: aload_1         /* $this$map$iv */
        //    20: astore_3       
        //    21: new             Ljava/util/ArrayList;
        //    24: dup            
        //    25: aload_1         /* $this$map$iv */
        //    26: arraylength    
        //    27: invokespecial   java/util/ArrayList.<init>:(I)V
        //    30: checkcast       Ljava/util/Collection;
        //    33: astore          destination$iv$iv
        //    35: iconst_0       
        //    36: istore          $i$f$mapTo
        //    38: iconst_0       
        //    39: istore          6
        //    41: aload_3         /* $this$mapTo$iv$iv */
        //    42: arraylength    
        //    43: istore          7
        //    45: iload           6
        //    47: iload           7
        //    49: if_icmpge       96
        //    52: aload_3         /* $this$mapTo$iv$iv */
        //    53: iload           6
        //    55: aaload         
        //    56: astore          item$iv$iv
        //    58: aload           destination$iv$iv
        //    60: aload           item$iv$iv
        //    62: checkcast       Ljava/lang/reflect/TypeVariable;
        //    65: astore          9
        //    67: astore          11
        //    69: iconst_0       
        //    70: istore          $i$a$-map-ReflectJavaConstructor$typeParameters$1
        //    72: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaTypeParameter;
        //    75: dup            
        //    76: aload           p0
        //    78: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaTypeParameter.<init>:(Ljava/lang/reflect/TypeVariable;)V
        //    81: aload           11
        //    83: swap           
        //    84: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    89: pop            
        //    90: iinc            6, 1
        //    93: goto            45
        //    96: aload           destination$iv$iv
        //    98: checkcast       Ljava/util/List;
        //   101: nop            
        //   102: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaTypeParameter;>;
        //    StackMapTable: 00 02 FF 00 2D 00 08 00 00 00 07 00 55 07 00 8A 00 01 01 00 00 FF 00 32 00 05 00 00 00 00 07 00 8A 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
