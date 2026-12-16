// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;

public final class ReflectJavaArrayType extends ReflectJavaType implements JavaArrayType
{
    @NotNull
    private final Type reflectType;
    @NotNull
    private final ReflectJavaType componentType;
    @NotNull
    private final Collection<JavaAnnotation> annotations;
    private final boolean isDeprecatedInJavaDoc;
    
    public ReflectJavaArrayType(@NotNull final Type reflectType) {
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
        //    12: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaArrayType.reflectType:Ljava/lang/reflect/Type;
        //    15: aload_0         /* this */
        //    16: aload_0         /* this */
        //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaArrayType.getReflectType:()Ljava/lang/reflect/Type;
        //    20: astore_2       
        //    21: astore          4
        //    23: iconst_0       
        //    24: istore_3        /* $i$a$-with-ReflectJavaArrayType$componentType$1 */
        //    25: nop            
        //    26: aload_2         /* $this$componentType_u24lambda_u240 */
        //    27: instanceof      Ljava/lang/reflect/GenericArrayType;
        //    30: ifeq            57
        //    33: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType.Factory:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType$Factory;
        //    36: aload_2         /* $this$componentType_u24lambda_u240 */
        //    37: checkcast       Ljava/lang/reflect/GenericArrayType;
        //    40: invokeinterface java/lang/reflect/GenericArrayType.getGenericComponentType:()Ljava/lang/reflect/Type;
        //    45: dup            
        //    46: ldc             "getGenericComponentType(...)"
        //    48: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    51: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType$Factory.create:(Ljava/lang/reflect/Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType;
        //    54: goto            144
        //    57: aload_2         /* $this$componentType_u24lambda_u240 */
        //    58: instanceof      Ljava/lang/Class;
        //    61: ifeq            99
        //    64: aload_2         /* $this$componentType_u24lambda_u240 */
        //    65: checkcast       Ljava/lang/Class;
        //    68: invokevirtual   java/lang/Class.isArray:()Z
        //    71: ifeq            99
        //    74: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType.Factory:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType$Factory;
        //    77: aload_2         /* $this$componentType_u24lambda_u240 */
        //    78: checkcast       Ljava/lang/Class;
        //    81: invokevirtual   java/lang/Class.getComponentType:()Ljava/lang/Class;
        //    84: dup            
        //    85: ldc             "getComponentType(...)"
        //    87: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    90: checkcast       Ljava/lang/reflect/Type;
        //    93: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType$Factory.create:(Ljava/lang/reflect/Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType;
        //    96: goto            144
        //    99: new             Ljava/lang/IllegalArgumentException;
        //   102: dup            
        //   103: new             Ljava/lang/StringBuilder;
        //   106: dup            
        //   107: invokespecial   java/lang/StringBuilder.<init>:()V
        //   110: ldc             "Not an array type ("
        //   112: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   115: aload_0         /* this */
        //   116: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaArrayType.getReflectType:()Ljava/lang/reflect/Type;
        //   119: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   122: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   125: ldc             "): "
        //   127: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   130: aload_0         /* this */
        //   131: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaArrayType.getReflectType:()Ljava/lang/reflect/Type;
        //   134: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   137: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   140: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   143: athrow         
        //   144: nop            
        //   145: aload           4
        //   147: swap           
        //   148: nop            
        //   149: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaArrayType.componentType:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaType;
        //   152: aload_0         /* this */
        //   153: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   156: checkcast       Ljava/util/Collection;
        //   159: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaArrayType.annotations:Ljava/util/Collection;
        //   162: return         
        //    StackMapTable: 00 03 FF 00 39 00 05 07 00 02 00 07 00 39 00 07 00 02 00 00 FF 00 29 00 01 07 00 02 00 00 FF 00 2C 00 05 07 00 02 00 00 00 07 00 02 00 01 07 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    protected Type getReflectType() {
        return this.reflectType;
    }
    
    @NotNull
    @Override
    public ReflectJavaType getComponentType() {
        return this.componentType;
    }
    
    @NotNull
    @Override
    public Collection<JavaAnnotation> getAnnotations() {
        return this.annotations;
    }
    
    @Override
    public boolean isDeprecatedInJavaDoc() {
        return this.isDeprecatedInJavaDoc;
    }
}
