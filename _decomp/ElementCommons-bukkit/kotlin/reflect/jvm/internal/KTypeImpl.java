// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1;
import java.lang.reflect.WildcardType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.GenericArrayType;
import kotlin.Lazy;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.NotImplementedError;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.jvm.KTypesJvm;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.KClassifier;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.KProperty;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.KTypeBase;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u001dH\u0000¢\u0006\u0002\b$J\u0013\u0010%\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010'H\u0096\u0002J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020+H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001a¨\u0006,²\u0006\u0010\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u0017X\u008a\u0084\u0002" }, d2 = { "Lkotlin/reflect/jvm/internal/KTypeImpl;", "Lkotlin/jvm/internal/KTypeBase;", "type", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "computeJavaType", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "<init>", "(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/jvm/functions/Function0;)V", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "javaType", "getJavaType", "()Ljava/lang/reflect/Type;", "classifier", "Lkotlin/reflect/KClassifier;", "getClassifier", "()Lkotlin/reflect/KClassifier;", "classifier$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "convert", "arguments", "", "Lkotlin/reflect/KTypeProjection;", "getArguments", "()Ljava/util/List;", "arguments$delegate", "isMarkedNullable", "", "()Z", "annotations", "", "getAnnotations", "makeNullableAsSpecified", "nullable", "makeNullableAsSpecified$kotlin_reflection", "equals", "other", "", "hashCode", "", "toString", "", "kotlin-reflection", "parameterizedTypeArguments" })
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
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_1         /* type */
        //    12: putfield        kotlin/reflect/jvm/internal/KTypeImpl.type:Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    15: aload_0         /* this */
        //    16: aload_2         /* computeJavaType */
        //    17: instanceof      Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    20: ifeq            30
        //    23: aload_2         /* computeJavaType */
        //    24: checkcast       Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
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
        //    48: invokestatic    kotlin/reflect/jvm/internal/ReflectProperties.lazySoft:(Lkotlin/jvm/functions/Function0;)Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    51: aload           5
        //    53: swap           
        //    54: goto            59
        //    57: pop            
        //    58: aconst_null    
        //    59: putfield        kotlin/reflect/jvm/internal/KTypeImpl.computeJavaType:Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    62: aload_0         /* this */
        //    63: aload_0         /* this */
        //    64: astore          6
        //    66: new             Lkotlin/reflect/jvm/internal/KTypeImpl$$Lambda$0;
        //    69: dup            
        //    70: aload           6
        //    72: invokespecial   kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$0.<init>:(Lkotlin/reflect/jvm/internal/KTypeImpl;)V
        //    75: invokestatic    kotlin/reflect/jvm/internal/ReflectProperties.lazySoft:(Lkotlin/jvm/functions/Function0;)Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    78: putfield        kotlin/reflect/jvm/internal/KTypeImpl.classifier$delegate:Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    81: aload_0         /* this */
        //    82: aload_0         /* this */
        //    83: aload_2         /* computeJavaType */
        //    84: astore          6
        //    86: astore          7
        //    88: new             Lkotlin/reflect/jvm/internal/KTypeImpl$$Lambda$1;
        //    91: dup            
        //    92: aload           7
        //    94: aload           6
        //    96: invokespecial   kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$1.<init>:(Lkotlin/reflect/jvm/internal/KTypeImpl;Lkotlin/jvm/functions/Function0;)V
        //    99: invokestatic    kotlin/reflect/jvm/internal/ReflectProperties.lazySoft:(Lkotlin/jvm/functions/Function0;)Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //   102: putfield        kotlin/reflect/jvm/internal/KTypeImpl.arguments$delegate:Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //   105: return         
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/jvm/functions/Function0<+Ljava/lang/reflect/Type;>;)V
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
        return this$0.convert(this$0.type);
    }
    
    private static final List arguments_delegate$lambda$5$lambda$1(final KTypeImpl this$0) {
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
        //     1: getfield        kotlin/reflect/jvm/internal/KTypeImpl.type:Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //     7: astore_2        /* typeArguments */
        //     8: aload_2         /* typeArguments */
        //     9: invokeinterface java/util/List.isEmpty:()Z
        //    14: ifeq            21
        //    17: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    20: areturn        
        //    21: getstatic       kotlin/LazyThreadSafetyMode.PUBLICATION:Lkotlin/LazyThreadSafetyMode;
        //    24: aload_0         /* this$0 */
        //    25: astore          18
        //    27: new             Lkotlin/reflect/jvm/internal/KTypeImpl$$Lambda$2;
        //    30: dup            
        //    31: aload           18
        //    33: invokespecial   kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$2.<init>:(Lkotlin/reflect/jvm/internal/KTypeImpl;)V
        //    36: invokestatic    kotlin/LazyKt.lazy:(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;
        //    39: astore_3        /* parameterizedTypeArguments$delegate */
        //    40: aload_2         /* typeArguments */
        //    41: checkcast       Ljava/lang/Iterable;
        //    44: astore          $this$mapIndexed$iv
        //    46: iconst_0       
        //    47: istore          $i$f$mapIndexed
        //    49: aload           $this$mapIndexed$iv
        //    51: astore          6
        //    53: new             Ljava/util/ArrayList;
        //    56: dup            
        //    57: aload           $this$mapIndexed$iv
        //    59: bipush          10
        //    61: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    64: invokespecial   java/util/ArrayList.<init>:(I)V
        //    67: checkcast       Ljava/util/Collection;
        //    70: astore          destination$iv$iv
        //    72: iconst_0       
        //    73: istore          $i$f$mapIndexedTo
        //    75: iconst_0       
        //    76: istore          index$iv$iv
        //    78: aload           $this$mapIndexedTo$iv$iv
        //    80: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    85: astore          10
        //    87: aload           10
        //    89: invokeinterface java/util/Iterator.hasNext:()Z
        //    94: ifeq            315
        //    97: aload           10
        //    99: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   104: astore          item$iv$iv
        //   106: aload           destination$iv$iv
        //   108: iload           index$iv$iv
        //   110: iinc            index$iv$iv, 1
        //   113: istore          12
        //   115: iload           12
        //   117: ifge            123
        //   120: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   123: iload           12
        //   125: aload           item$iv$iv
        //   127: checkcast       Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   130: astore          13
        //   132: istore          14
        //   134: astore          17
        //   136: iconst_0       
        //   137: istore          $i$a$-mapIndexed-KTypeImpl$arguments$2$1
        //   139: aload           typeProjection
        //   141: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //   146: ifeq            158
        //   149: getstatic       kotlin/reflect/KTypeProjection.Companion:Lkotlin/reflect/KTypeProjection$Companion;
        //   152: invokevirtual   kotlin/reflect/KTypeProjection$Companion.getSTAR:()Lkotlin/reflect/KTypeProjection;
        //   155: goto            302
        //   158: new             Lkotlin/reflect/jvm/internal/KTypeImpl;
        //   161: dup            
        //   162: aload           typeProjection
        //   164: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   169: dup            
        //   170: ldc_w           "getType(...)"
        //   173: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   176: aload_1         /* $computeJavaType */
        //   177: ifnonnull       184
        //   180: aconst_null    
        //   181: goto            207
        //   184: aload_0         /* this$0 */
        //   185: iload           i
        //   187: aload_3         /* parameterizedTypeArguments$delegate */
        //   188: astore          18
        //   190: istore          19
        //   192: astore          20
        //   194: new             Lkotlin/reflect/jvm/internal/KTypeImpl$$Lambda$3;
        //   197: dup            
        //   198: aload           20
        //   200: iload           19
        //   202: aload           18
        //   204: invokespecial   kotlin/reflect/jvm/internal/KTypeImpl$$Lambda$3.<init>:(Lkotlin/reflect/jvm/internal/KTypeImpl;ILkotlin/Lazy;)V
        //   207: invokespecial   kotlin/reflect/jvm/internal/KTypeImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/jvm/functions/Function0;)V
        //   210: astore          type
        //   212: aload           typeProjection
        //   214: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   219: getstatic       kotlin/reflect/jvm/internal/KTypeImpl$WhenMappings.$EnumSwitchMapping$0:[I
        //   222: swap           
        //   223: invokevirtual   kotlin/reflect/jvm/internal/impl/types/Variance.ordinal:()I
        //   226: iaload         
        //   227: tableswitch {
        //                2: 252
        //                3: 266
        //                4: 280
        //          default: 294
        //        }
        //   252: getstatic       kotlin/reflect/KTypeProjection.Companion:Lkotlin/reflect/KTypeProjection$Companion;
        //   255: aload           type
        //   257: checkcast       Lkotlin/reflect/KType;
        //   260: invokevirtual   kotlin/reflect/KTypeProjection$Companion.invariant:(Lkotlin/reflect/KType;)Lkotlin/reflect/KTypeProjection;
        //   263: goto            302
        //   266: getstatic       kotlin/reflect/KTypeProjection.Companion:Lkotlin/reflect/KTypeProjection$Companion;
        //   269: aload           type
        //   271: checkcast       Lkotlin/reflect/KType;
        //   274: invokevirtual   kotlin/reflect/KTypeProjection$Companion.contravariant:(Lkotlin/reflect/KType;)Lkotlin/reflect/KTypeProjection;
        //   277: goto            302
        //   280: getstatic       kotlin/reflect/KTypeProjection.Companion:Lkotlin/reflect/KTypeProjection$Companion;
        //   283: aload           type
        //   285: checkcast       Lkotlin/reflect/KType;
        //   288: invokevirtual   kotlin/reflect/KTypeProjection$Companion.covariant:(Lkotlin/reflect/KType;)Lkotlin/reflect/KTypeProjection;
        //   291: goto            302
        //   294: new             Lkotlin/NoWhenBranchMatchedException;
        //   297: dup            
        //   298: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   301: athrow         
        //   302: nop            
        //   303: aload           17
        //   305: swap           
        //   306: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   311: pop            
        //   312: goto            87
        //   315: aload           destination$iv$iv
        //   317: checkcast       Ljava/util/List;
        //   320: nop            
        //   321: areturn        
        //    StackMapTable: 00 0C FC 00 15 07 01 07 FF 00 41 00 0B 07 00 02 07 00 60 00 07 01 48 00 00 00 07 01 A2 00 01 07 01 A8 00 00 FF 00 23 00 0D 07 00 02 07 00 60 00 07 01 48 00 00 00 07 01 A2 00 01 07 01 A8 07 00 04 01 00 01 07 01 A2 FF 00 22 00 12 07 00 02 07 00 60 00 07 01 48 00 00 00 07 01 A2 00 01 07 01 A8 00 00 07 00 AF 01 00 00 07 01 A2 00 00 FF 00 19 00 12 07 00 02 07 00 60 00 07 01 48 00 00 00 07 01 A2 00 01 07 01 A8 00 00 07 00 AF 01 00 00 07 01 A2 00 03 08 00 9E 08 00 9E 07 00 8E FF 00 16 00 12 07 00 02 07 00 60 00 07 01 48 00 00 00 07 01 A2 00 01 07 01 A8 00 00 07 00 AF 00 00 00 07 01 A2 00 04 08 00 9E 08 00 9E 07 00 8E 07 01 BF FF 00 2C 00 12 07 00 02 07 00 60 00 07 01 48 00 00 00 07 01 A2 00 01 07 01 A8 00 00 00 00 00 07 00 02 07 01 A2 00 00 0D 0D FF 00 0D 00 00 00 00 FF 00 07 00 12 07 00 02 07 00 60 00 07 01 48 00 00 00 07 01 A2 00 01 07 01 A8 00 00 00 00 00 00 07 01 A2 00 01 07 00 41 FF 00 0C 00 08 00 00 00 00 00 00 00 07 01 A2 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(KTypeImpl.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0)), Reflection.property1(new PropertyReference1Impl(KTypeImpl.class, "arguments", "getArguments()Ljava/util/List;", 0)) };
    }
}
