// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect;

import java.lang.annotation.Annotation;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.NotImplementedError;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.ExperimentalStdlibApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.TypeVariable;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J%\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\b\b\u0000\u0010\f*\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000f¢\u0006\u0002\u0010\u0010J\u0011\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012H\u0016¢\u0006\u0002\u0010\u0016J\u0011\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\u0002\u0010\u0013J\b\u0010\u0018\u001a\u00020\u0002H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001aH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/TypeVariableImpl;", "Ljava/lang/reflect/TypeVariable;", "Ljava/lang/reflect/GenericDeclaration;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/TypeImpl;", "typeParameter", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeParameter;", "(Lkotlin/reflect/KTypeParameter;)V", "equals", "", "other", "", "getAnnotation", "T", "", "annotationClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;", "getAnnotations", "", "()[Ljava/lang/annotation/Annotation;", "getBounds", "Ljava/lang/reflect/Type;", "()[Ljava/lang/reflect/Type;", "getDeclaredAnnotations", "getGenericDeclaration", "getName", "", "getTypeName", "hashCode", "", "toString", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@ExperimentalStdlibApi
@SourceDebugExtension({ "SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypeVariableImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,230:1\n1557#2:231\n1628#2,3:232\n37#3,2:235\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypeVariableImpl\n*L\n116#1:231\n116#1:232,3\n116#1:235,2\n*E\n" })
final class TypeVariableImpl implements TypeVariable<GenericDeclaration>, TypeImpl
{
    @NotNull
    private final KTypeParameter typeParameter;
    
    public TypeVariableImpl(@NotNull final KTypeParameter typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        this.typeParameter = typeParameter;
    }
    
    @NotNull
    @Override
    public String getName() {
        return this.typeParameter.getName();
    }
    
    @NotNull
    @Override
    public GenericDeclaration getGenericDeclaration() {
        throw new NotImplementedError("An operation is not implemented: " + ("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.typeParameter));
    }
    
    @NotNull
    @Override
    public Type[] getBounds() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/TypeVariableImpl.typeParameter:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeParameter;
        //     4: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeParameter.getUpperBounds:()Ljava/util/List;
        //     9: checkcast       Ljava/lang/Iterable;
        //    12: astore_1        /* $this$map$iv */
        //    13: iconst_0       
        //    14: istore_2        /* $i$f$map */
        //    15: aload_1         /* $this$map$iv */
        //    16: astore_3       
        //    17: new             Ljava/util/ArrayList;
        //    20: dup            
        //    21: aload_1         /* $this$map$iv */
        //    22: bipush          10
        //    24: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    27: invokespecial   java/util/ArrayList.<init>:(I)V
        //    30: checkcast       Ljava/util/Collection;
        //    33: astore          destination$iv$iv
        //    35: iconst_0       
        //    36: istore          $i$f$mapTo
        //    38: aload_3         /* $this$mapTo$iv$iv */
        //    39: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    44: astore          6
        //    46: aload           6
        //    48: invokeinterface java/util/Iterator.hasNext:()Z
        //    53: ifeq            97
        //    56: aload           6
        //    58: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    63: astore          item$iv$iv
        //    65: aload           destination$iv$iv
        //    67: aload           item$iv$iv
        //    69: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //    72: astore          8
        //    74: astore          10
        //    76: iconst_0       
        //    77: istore          $i$a$-map-TypeVariableImpl$getBounds$1
        //    79: aload           it
        //    81: iconst_1       
        //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/TypesJVMKt.access$computeJavaType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;Z)Ljava/lang/reflect/Type;
        //    85: aload           10
        //    87: swap           
        //    88: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    93: pop            
        //    94: goto            46
        //    97: aload           destination$iv$iv
        //    99: checkcast       Ljava/util/List;
        //   102: nop            
        //   103: checkcast       Ljava/util/Collection;
        //   106: astore_1       
        //   107: nop            
        //   108: iconst_0       
        //   109: istore_2        /* $i$f$toTypedArray */
        //   110: aload_1         /* $this$toTypedArray$iv */
        //   111: astore_3        /* thisCollection$iv */
        //   112: aload_3         /* thisCollection$iv */
        //   113: iconst_0       
        //   114: anewarray       Ljava/lang/reflect/Type;
        //   117: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   122: checkcast       [Ljava/lang/reflect/Type;
        //   125: areturn        
        //    StackMapTable: 00 02 FF 00 2E 00 07 07 00 02 07 00 65 01 07 00 65 07 00 72 01 07 00 78 00 00 32
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public String getTypeName() {
        return this.getName();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof TypeVariable && Intrinsics.areEqual(this.getName(), ((TypeVariable)other).getName()) && Intrinsics.areEqual(this.getGenericDeclaration(), ((TypeVariable)other).getGenericDeclaration());
    }
    
    @Override
    public int hashCode() {
        return this.getName().hashCode() ^ this.getGenericDeclaration().hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getTypeName();
    }
    
    @Nullable
    @Override
    public final <T extends Annotation> T getAnnotation(@NotNull final Class<T> annotationClass) {
        Intrinsics.checkNotNullParameter(annotationClass, "annotationClass");
        return null;
    }
    
    @NotNull
    @Override
    public final Annotation[] getAnnotations() {
        return new Annotation[0];
    }
    
    @NotNull
    @Override
    public final Annotation[] getDeclaredAnnotations() {
        return new Annotation[0];
    }
}
