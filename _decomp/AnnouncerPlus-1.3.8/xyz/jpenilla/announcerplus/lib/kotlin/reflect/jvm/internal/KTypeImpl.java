// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import java.lang.reflect.WildcardType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.GenericArrayType;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import java.lang.annotation.Annotation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KTypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.NotImplementedError;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.KTypesJvm;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClassifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.KTypeBase;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u001dH\u0000¢\u0006\u0002\b$J\u0013\u0010%\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010'H\u0096\u0002J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020+H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001a¨\u0006,²\u0006\u0010\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u0017X\u008a\u0084\u0002" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/KTypeBase;", "type", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;", "computeJavaType", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "Ljava/lang/reflect/Type;", "<init>", "(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/jvm/functions/Function0;)V", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "javaType", "getJavaType", "()Ljava/lang/reflect/Type;", "classifier", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClassifier;", "getClassifier", "()Lkotlin/reflect/KClassifier;", "classifier$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "convert", "arguments", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection;", "getArguments", "()Ljava/util/List;", "arguments$delegate", "isMarkedNullable", "", "()Z", "annotations", "", "getAnnotations", "makeNullableAsSpecified", "nullable", "makeNullableAsSpecified$kotlin_reflection", "equals", "other", "", "hashCode", "", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlin-reflection", "parameterizedTypeArguments" })
@SourceDebugExtension({ "SMAP\nKTypeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTypeImpl.kt\nkotlin/reflect/jvm/internal/KTypeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n1#2:137\n1567#3:138\n1598#3,4:139\n*S KotlinDebug\n*F\n+ 1 KTypeImpl.kt\nkotlin/reflect/jvm/internal/KTypeImpl\n*L\n81#1:138\n81#1:139,4\n*E\n" })
public final class KTypeImpl implements KTypeBase
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final KotlinType type;
    @Nullable
    private final ReflectProperties.LazySoftVal<Type> computeJavaType;
    @NotNull
    private final ReflectProperties.LazySoftVal classifier$delegate;
    @NotNull
    private final ReflectProperties.LazySoftVal arguments$delegate;
    
    public KTypeImpl(@NotNull final KotlinType type, @Nullable final Function0<? extends Type> computeJavaType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "type"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_1         /* type */
        //    12: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl.type:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    15: aload_0         /* this */
        //    16: aload_2         /* computeJavaType */
        //    17: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    20: ifeq            30
        //    23: aload_2         /* computeJavaType */
        //    24: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    27: goto            31
        //    30: aconst_null    
        //    31: dup            
        //    32: ifnonnull       59
        //    35: pop            
        //    36: aload_2         /* computeJavaType */
        //    37: dup            
        //    38: ifnull          57
        //    41: astore_3       
        //    42: astore          5
        //    44: iconst_0       
        //    45: istore          $i$a$-let-KTypeImpl$computeJavaType$1
        //    47: aload_3         /* p0 */
        //    48: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties.lazySoft:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    51: aload           5
        //    53: swap           
        //    54: goto            59
        //    57: pop            
        //    58: aconst_null    
        //    59: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl.computeJavaType:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    62: aload_0         /* this */
        //    63: aload_0         /* this */
        //    64: astore          6
        //    66: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$0;
        //    69: dup            
        //    70: aload           6
        //    72: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$0.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl;)V
        //    75: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties.lazySoft:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    78: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl.classifier$delegate:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    81: aload_0         /* this */
        //    82: aload_0         /* this */
        //    83: aload_2         /* computeJavaType */
        //    84: astore          6
        //    86: astore          7
        //    88: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$1;
        //    91: dup            
        //    92: aload           7
        //    94: aload           6
        //    96: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)V
        //    99: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties.lazySoft:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //   102: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl.arguments$delegate:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //   105: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0<+Ljava/lang/reflect/Type;>;)V
        //    StackMapTable: 00 04 FF 00 1E 00 03 07 00 02 00 07 00 60 00 01 07 00 02 FF 00 00 00 03 07 00 02 00 07 00 60 00 02 07 00 02 07 00 47 FF 00 19 00 03 07 00 02 00 07 00 60 00 02 07 00 02 07 00 60 FF 00 01 00 03 07 00 02 00 07 00 60 00 02 07 00 02 07 00 47
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final KotlinType getType() {
        return this.type;
    }
    
    @Nullable
    @Override
    public Type getJavaType() {
        final ReflectProperties.LazySoftVal<Type> computeJavaType = this.computeJavaType;
        return (computeJavaType != null) ? computeJavaType.invoke() : null;
    }
    
    @Nullable
    @Override
    public KClassifier getClassifier() {
        return (KClassifier)this.classifier$delegate.getValue(this, KTypeImpl.$$delegatedProperties[0]);
    }
    
    private final KClassifier convert(final KotlinType type) {
        final ClassifierDescriptor descriptor = type.getConstructor().getDeclarationDescriptor();
        if (descriptor instanceof ClassDescriptor) {
            final Class<?> javaClass = UtilKt.toJavaClass((ClassDescriptor)descriptor);
            if (javaClass == null) {
                return null;
            }
            final Class jClass = javaClass;
            if (jClass.isArray()) {
                final TypeProjection typeProjection = CollectionsKt___CollectionsKt.singleOrNull((List<? extends TypeProjection>)type.getArguments());
                if (typeProjection != null) {
                    final KotlinType type2 = typeProjection.getType();
                    if (type2 != null) {
                        final KotlinType argument = type2;
                        final KClassifier convert = this.convert(argument);
                        if (convert == null) {
                            throw new KotlinReflectionInternalError("Cannot determine classifier for array element type: " + this);
                        }
                        final KClassifier elementClassifier = convert;
                        return new KClassImpl<Object>(UtilKt.createArrayType(JvmClassMappingKt.getJavaClass(KTypesJvm.getJvmErasure(elementClassifier))));
                    }
                }
                return new KClassImpl<Object>(jClass);
            }
            if (!TypeUtils.isNullableType(type)) {
                Class<?> primitiveByWrapper;
                if ((primitiveByWrapper = ReflectClassUtilKt.getPrimitiveByWrapper(jClass)) == null) {
                    primitiveByWrapper = jClass;
                }
                return new KClassImpl<Object>((Class<Object>)primitiveByWrapper);
            }
            return new KClassImpl<Object>(jClass);
        }
        else {
            if (descriptor instanceof TypeParameterDescriptor) {
                return new KTypeParameterImpl(null, (TypeParameterDescriptor)descriptor);
            }
            if (descriptor instanceof TypeAliasDescriptor) {
                throw new NotImplementedError("An operation is not implemented: " + "Type alias classifiers are not yet supported");
            }
            return null;
        }
    }
    
    @NotNull
    @Override
    public List<KTypeProjection> getArguments() {
        final Object value = this.arguments$delegate.getValue(this, KTypeImpl.$$delegatedProperties[1]);
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (List<KTypeProjection>)value;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return this.type.isMarkedNullable();
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        return UtilKt.computeAnnotations(this.type);
    }
    
    @NotNull
    public final KTypeImpl makeNullableAsSpecified$kotlin_reflection(final boolean nullable) {
        if (!FlexibleTypesKt.isFlexible(this.type) && this.isMarkedNullable() == nullable) {
            return this;
        }
        final KotlinType nullableAsSpecified = TypeUtils.makeNullableAsSpecified(this.type, nullable);
        Intrinsics.checkNotNullExpressionValue(nullableAsSpecified, "makeNullableAsSpecified(...)");
        return new KTypeImpl(nullableAsSpecified, this.computeJavaType);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof KTypeImpl && Intrinsics.areEqual(this.type, ((KTypeImpl)other).type) && Intrinsics.areEqual(this.getClassifier(), ((KTypeImpl)other).getClassifier()) && Intrinsics.areEqual(this.getArguments(), ((KTypeImpl)other).getArguments());
    }
    
    @Override
    public int hashCode() {
        final int n = 31;
        final int n2 = 31 * this.type.hashCode();
        final KClassifier classifier = this.getClassifier();
        return n * (n2 + ((classifier != null) ? classifier.hashCode() : 0)) + this.getArguments().hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return ReflectionObjectRenderer.INSTANCE.renderType(this.type);
    }
    
    private static final KClassifier classifier_delegate$lambda$0(final KTypeImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.convert(this$0.type);
    }
    
    private static final List arguments_delegate$lambda$5$lambda$1(final KTypeImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final Type javaType = this$0.getJavaType();
        Intrinsics.checkNotNull(javaType);
        return ReflectClassUtilKt.getParameterizedTypeArguments(javaType);
    }
    
    private static final List<Type> arguments_delegate$lambda$5$lambda$2(final Lazy<? extends List<? extends Type>> $parameterizedTypeArguments$delegate) {
        return (List)$parameterizedTypeArguments$delegate.getValue();
    }
    
    private static final Type arguments_delegate$lambda$5$lambda$4$lambda$3(final KTypeImpl this$0, final int $i, final Lazy<? extends List<? extends Type>> parameterizedTypeArguments$delegate) {
        final Type javaType = this$0.getJavaType();
        Type type;
        if (javaType instanceof Class) {
            final Class<Object> object = ((Class)javaType).isArray() ? ((Class)javaType).getComponentType() : Object.class;
            Intrinsics.checkNotNull(object);
            type = object;
        }
        else if (javaType instanceof GenericArrayType) {
            if ($i != 0) {
                throw new KotlinReflectionInternalError("Array type has been queried for a non-0th argument: " + this$0);
            }
            final Type genericComponentType = ((GenericArrayType)javaType).getGenericComponentType();
            Intrinsics.checkNotNull(genericComponentType);
            type = genericComponentType;
        }
        else {
            if (!(javaType instanceof ParameterizedType)) {
                throw new KotlinReflectionInternalError("Non-generic type has been queried for arguments: " + this$0);
            }
            final Type argument = arguments_delegate$lambda$5$lambda$2(parameterizedTypeArguments$delegate).get($i);
            if (!(argument instanceof WildcardType)) {
                type = argument;
            }
            else {
                final Type[] lowerBounds = ((WildcardType)argument).getLowerBounds();
                Intrinsics.checkNotNullExpressionValue(lowerBounds, "getLowerBounds(...)");
                Type type2;
                if ((type2 = ArraysKt___ArraysKt.firstOrNull(lowerBounds)) == null) {
                    final Type[] upperBounds = ((WildcardType)argument).getUpperBounds();
                    Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                    type2 = ArraysKt___ArraysKt.first(upperBounds);
                }
                final Type object2 = type2;
                Intrinsics.checkNotNull(object2);
                type = object2;
            }
        }
        return type;
    }
    
    private static final List arguments_delegate$lambda$5(final KTypeImpl this$0, final Function0 $computeJavaType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this$0 */
        //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl.type:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //    14: astore_2        /* typeArguments */
        //    15: aload_2         /* typeArguments */
        //    16: invokeinterface java/util/List.isEmpty:()Z
        //    21: ifeq            28
        //    24: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    27: areturn        
        //    28: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/LazyThreadSafetyMode.PUBLICATION:Lxyz/jpenilla/announcerplus/lib/kotlin/LazyThreadSafetyMode;
        //    31: aload_0         /* this$0 */
        //    32: astore          18
        //    34: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$2;
        //    37: dup            
        //    38: aload           18
        //    40: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$2.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl;)V
        //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/LazyKt.lazy:(Lxyz/jpenilla/announcerplus/lib/kotlin/LazyThreadSafetyMode;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;
        //    46: astore_3        /* parameterizedTypeArguments$delegate */
        //    47: aload_2         /* typeArguments */
        //    48: checkcast       Ljava/lang/Iterable;
        //    51: astore          $this$mapIndexed$iv
        //    53: iconst_0       
        //    54: istore          $i$f$mapIndexed
        //    56: aload           $this$mapIndexed$iv
        //    58: astore          6
        //    60: new             Ljava/util/ArrayList;
        //    63: dup            
        //    64: aload           $this$mapIndexed$iv
        //    66: bipush          10
        //    68: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    71: invokespecial   java/util/ArrayList.<init>:(I)V
        //    74: checkcast       Ljava/util/Collection;
        //    77: astore          destination$iv$iv
        //    79: iconst_0       
        //    80: istore          $i$f$mapIndexedTo
        //    82: iconst_0       
        //    83: istore          index$iv$iv
        //    85: aload           $this$mapIndexedTo$iv$iv
        //    87: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    92: astore          10
        //    94: aload           10
        //    96: invokeinterface java/util/Iterator.hasNext:()Z
        //   101: ifeq            323
        //   104: aload           10
        //   106: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   111: astore          item$iv$iv
        //   113: aload           destination$iv$iv
        //   115: iload           index$iv$iv
        //   117: iinc            index$iv$iv, 1
        //   120: istore          12
        //   122: iload           12
        //   124: ifge            130
        //   127: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   130: iload           12
        //   132: aload           item$iv$iv
        //   134: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   137: astore          13
        //   139: istore          14
        //   141: astore          17
        //   143: iconst_0       
        //   144: istore          $i$a$-mapIndexed-KTypeImpl$arguments$2$1
        //   146: aload           typeProjection
        //   148: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //   153: ifeq            165
        //   156: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection$Companion;
        //   159: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection$Companion.getSTAR:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection;
        //   162: goto            310
        //   165: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl;
        //   168: dup            
        //   169: aload           typeProjection
        //   171: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   176: dup            
        //   177: ldc_w           "getType(...)"
        //   180: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   183: aload_1         /* $computeJavaType */
        //   184: ifnonnull       191
        //   187: aconst_null    
        //   188: goto            214
        //   191: aload_0         /* this$0 */
        //   192: iload           i
        //   194: aload_3         /* parameterizedTypeArguments$delegate */
        //   195: astore          18
        //   197: istore          19
        //   199: astore          20
        //   201: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$3;
        //   204: dup            
        //   205: aload           20
        //   207: iload           19
        //   209: aload           18
        //   211: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$3.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl;ILxyz/jpenilla/announcerplus/lib/kotlin/Lazy;)V
        //   214: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)V
        //   217: astore          type
        //   219: aload           typeProjection
        //   221: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   226: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl$WhenMappings.$EnumSwitchMapping$0:[I
        //   229: swap           
        //   230: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.ordinal:()I
        //   233: iaload         
        //   234: tableswitch {
        //                2: 260
        //                3: 274
        //                4: 288
        //          default: 302
        //        }
        //   260: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection$Companion;
        //   263: aload           type
        //   265: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //   268: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection$Companion.invariant:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection;
        //   271: goto            310
        //   274: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection$Companion;
        //   277: aload           type
        //   279: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //   282: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection$Companion.contravariant:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection;
        //   285: goto            310
        //   288: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection$Companion;
        //   291: aload           type
        //   293: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //   296: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection$Companion.covariant:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection;
        //   299: goto            310
        //   302: new             Lxyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException;
        //   305: dup            
        //   306: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException.<init>:()V
        //   309: athrow         
        //   310: nop            
        //   311: aload           17
        //   313: swap           
        //   314: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   319: pop            
        //   320: goto            94
        //   323: aload           destination$iv$iv
        //   325: checkcast       Ljava/util/List;
        //   328: nop            
        //   329: areturn        
        //    StackMapTable: 00 0C FC 00 1C 07 01 08 FF 00 41 00 0B 07 00 02 07 00 60 00 07 01 4A 00 00 00 07 01 A4 00 01 07 01 AA 00 00 FF 00 23 00 0D 07 00 02 07 00 60 00 07 01 4A 00 00 00 07 01 A4 00 01 07 01 AA 07 00 04 01 00 01 07 01 A4 FF 00 22 00 12 07 00 02 07 00 60 00 07 01 4A 00 00 00 07 01 A4 00 01 07 01 AA 00 00 07 00 B0 01 00 00 07 01 A4 00 00 FF 00 19 00 12 07 00 02 07 00 60 00 07 01 4A 00 00 00 07 01 A4 00 01 07 01 AA 00 00 07 00 B0 01 00 00 07 01 A4 00 03 08 00 A5 08 00 A5 07 00 8F FF 00 16 00 12 07 00 02 07 00 60 00 07 01 4A 00 00 00 07 01 A4 00 01 07 01 AA 00 00 07 00 B0 00 00 00 07 01 A4 00 04 08 00 A5 08 00 A5 07 00 8F 07 01 C1 FF 00 2D 00 12 07 00 02 07 00 60 00 07 01 4A 00 00 00 07 01 A4 00 01 07 01 AA 00 00 00 00 00 07 00 02 07 01 A4 00 00 0D 0D FF 00 0D 00 00 00 00 FF 00 07 00 12 07 00 02 07 00 60 00 07 01 4A 00 00 00 07 01 A4 00 01 07 01 AA 00 00 00 00 00 00 07 01 A4 00 01 07 00 41 FF 00 0C 00 08 00 00 00 00 00 00 00 07 01 A4 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KTypeImpl.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KTypeImpl.class), "arguments", "getArguments()Ljava/util/List;")) };
    }
}
