// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KCallable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.FunctionReference;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.NullValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import java.lang.annotation.Annotation;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import java.lang.reflect.Array;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeSourceElementFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinarySourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u00da\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005*\u00020\u0006H\u0000\u001a(\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0002\u001a.\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002\u001a\u0014\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0005*\u0006\u0012\u0002\b\u00030\u0005H\u0000\u001a\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u0014H\u0000\u001a\u0012\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u0018H\u0000\u001a\u0018\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002\u001a\u000e\u0010\u001a\u001a\u0004\u0018\u00010\u0017*\u00020\u001bH\u0002\u001a\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001d*\u0006\u0012\u0002\b\u00030\u001e2\u0006\u0010\b\u001a\u00020\tH\u0002\u001a\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001d*\u00020 2\u0006\u0010\b\u001a\u00020\tH\u0002\u001a%\u0010!\u001a\u0002H\"\"\u0004\b\u0000\u0010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H\"0$H\u0080\b\u00f8\u0001\u0000¢\u0006\u0002\u0010%\u001a\u0010\u0010&\u001a\u0004\u0018\u00010'*\u0004\u0018\u00010\u001dH\u0000\u001a\u0014\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010)*\u0004\u0018\u00010\u001dH\u0000\u001a\u0014\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010+*\u0004\u0018\u00010\u001dH\u0000\u001al\u00101\u001a\u0002H2\"\b\b\u0000\u00103*\u000204\"\b\b\u0001\u00102*\u00020.2\n\u00105\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u00106\u001a\u0002H32\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u001d\u0010=\u001a\u0019\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u0002H3\u0012\u0004\u0012\u0002H20>¢\u0006\u0002\b@H\u0000¢\u0006\u0002\u0010A\u001a\u0012\u0010H\u001a\u0004\u0018\u00010\u001d2\u0006\u0010I\u001a\u00020JH\u0000\u001a;\u0010K\u001a\u0004\u0018\u00010L*\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010M\u001a\u00020\u000f2\u001a\u0010N\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00050O\"\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0002\u0010P\u001a\u001a\u0010Q\u001a\u0004\u0018\u00010R*\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010M\u001a\u00020\u000fH\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u001a\u0010,\u001a\u0004\u0018\u00010-*\u00020.8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u00100\"\u0018\u0010B\u001a\u00020C*\u00020D8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bB\u0010E\"\u0018\u0010F\u001a\u00020C*\u00020D8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010E\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006S" }, d2 = { "JVM_STATIC", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;", "getJVM_STATIC", "()Lorg/jetbrains/kotlin/name/FqName;", "toJavaClass", "Ljava/lang/Class;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "loadClass", "classLoader", "Ljava/lang/ClassLoader;", "xyz.jpenilla.announcerplus.lib.kotlinClassId", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;", "arrayDimensions", "", "packageName", "", "className", "createArrayType", "toKVisibility", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KVisibility;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;", "computeAnnotations", "", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;", "unwrapRepeatableAnnotations", "toAnnotationInstance", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;", "toRuntimeValue", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;", "arrayToRuntimeValue", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;", "reflectionCall", "R", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "asKFunctionImpl", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl;", "asKPropertyImpl", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPropertyImpl;", "asKCallableImpl", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl;", "instanceReceiverParameter", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;", "getInstanceReceiverParameter", "(Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;)Lorg/jetbrains/kotlin/descriptors/ReceiverParameterDescriptor;", "deserializeToDescriptor", "D", "M", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;", "moduleAnchor", "proto", "nameResolver", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;", "typeTable", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;", "metadataVersion", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;", "createDescriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Ljava/lang/Class;Lorg/jetbrains/kotlin/protobuf/MessageLite;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;Lorg/jetbrains/kotlin/metadata/deserialization/BinaryVersion;Lkotlin/jvm/functions/Function2;)Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;", "isInlineClassType", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;", "(Lkotlin/reflect/KType;)Z", "needsMultiFieldValueClassFlattening", "getNeedsMultiFieldValueClassFlattening", "defaultPrimitiveValue", "type", "Ljava/lang/reflect/Type;", "getDeclaredMethodOrNull", "Ljava/lang/reflect/Method;", "name", "parameterTypes", "", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;", "getDeclaredFieldOrNull", "Ljava/lang/reflect/Field;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nutil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 util.kt\nkotlin/reflect/jvm/internal/UtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,330:1\n1611#2,9:331\n1863#2:340\n1864#2:342\n1620#2:343\n1755#2,3:344\n1368#2:347\n1454#2,5:348\n1611#2,9:353\n1863#2:362\n1864#2:365\n1620#2:366\n1557#2:367\n1628#2,3:368\n1#3:341\n1#3:363\n1#3:364\n1#3:371\n*S KotlinDebug\n*F\n+ 1 util.kt\nkotlin/reflect/jvm/internal/UtilKt\n*L\n134#1:331,9\n134#1:340\n134#1:342\n134#1:343\n143#1:344,3\n144#1:347\n144#1:348,5\n164#1:353,9\n164#1:362\n164#1:365\n164#1:366\n194#1:367\n194#1:368,3\n134#1:341\n164#1:364\n*E\n" })
public final class UtilKt
{
    @NotNull
    private static final FqName JVM_STATIC;
    
    @NotNull
    public static final FqName getJVM_STATIC() {
        return UtilKt.JVM_STATIC;
    }
    
    @Nullable
    public static final Class<?> toJavaClass(@NotNull final ClassDescriptor $this$toJavaClass) {
        Intrinsics.checkNotNullParameter($this$toJavaClass, "<this>");
        final SourceElement source2 = $this$toJavaClass.getSource();
        Intrinsics.checkNotNullExpressionValue(source2, "getSource(...)");
        final SourceElement source = source2;
        Class<?> clazz;
        if (source instanceof KotlinJvmBinarySourceElement) {
            final KotlinJvmBinaryClass binaryClass = ((KotlinJvmBinarySourceElement)source).getBinaryClass();
            Intrinsics.checkNotNull(binaryClass, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            clazz = ((ReflectKotlinClass)binaryClass).getKlass();
        }
        else if (source instanceof RuntimeSourceElementFactory.RuntimeSourceElement) {
            final ReflectJavaElement javaElement = ((RuntimeSourceElementFactory.RuntimeSourceElement)source).getJavaElement();
            Intrinsics.checkNotNull(javaElement, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            clazz = ((ReflectJavaClass)javaElement).getElement();
        }
        else {
            final ClassId classId2 = DescriptorUtilsKt.getClassId($this$toJavaClass);
            if (classId2 == null) {
                return null;
            }
            final ClassId classId = classId2;
            clazz = loadClass(ReflectClassUtilKt.getSafeClassLoader($this$toJavaClass.getClass()), classId, 0);
        }
        return clazz;
    }
    
    private static final Class<?> loadClass(final ClassLoader classLoader, final ClassId kotlinClassId, final int arrayDimensions) {
        final JavaToKotlinClassMap instance = JavaToKotlinClassMap.INSTANCE;
        final FqNameUnsafe unsafe = kotlinClassId.asSingleFqName().toUnsafe();
        Intrinsics.checkNotNullExpressionValue(unsafe, "toUnsafe(...)");
        ClassId mapKotlinToJava;
        if ((mapKotlinToJava = instance.mapKotlinToJava(unsafe)) == null) {
            mapKotlinToJava = kotlinClassId;
        }
        final ClassId javaClassId = mapKotlinToJava;
        final String string = javaClassId.getPackageFqName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        final String string2 = javaClassId.getRelativeClassName().asString();
        Intrinsics.checkNotNullExpressionValue(string2, "asString(...)");
        return loadClass(classLoader, string, string2, arrayDimensions);
    }
    
    static /* synthetic */ Class loadClass$default(final ClassLoader classLoader, final ClassId kotlinClassId, int arrayDimensions, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            arrayDimensions = 0;
        }
        return loadClass(classLoader, kotlinClassId, arrayDimensions);
    }
    
    private static final Class<?> loadClass(final ClassLoader classLoader, final String packageName, final String className, final int arrayDimensions) {
        if (Intrinsics.areEqual(packageName, "xyz.jpenilla.announcerplus.lib.kotlin")) {
            switch (className) {
                case "Array": {
                    return Object[].class;
                }
                case "LongArray": {
                    return long[].class;
                }
                case "CharArray": {
                    return char[].class;
                }
                case "FloatArray": {
                    return float[].class;
                }
                case "IntArray": {
                    return int[].class;
                }
                case "ByteArray": {
                    return byte[].class;
                }
                case "ShortArray": {
                    return short[].class;
                }
                case "DoubleArray": {
                    return double[].class;
                }
                case "BooleanArray": {
                    return boolean[].class;
                }
                default:
                    break;
            }
        }
        final StringBuilder $this$loadClass_u24lambda_u241;
        final StringBuilder sb = $this$loadClass_u24lambda_u241 = new StringBuilder();
        final int n = 0;
        if (arrayDimensions > 0) {
            for (int i = 0; i < arrayDimensions; ++i) {
                final int it = i;
                final int n2 = 0;
                $this$loadClass_u24lambda_u241.append("[");
            }
            $this$loadClass_u24lambda_u241.append("L");
        }
        if (packageName.length() > 0) {
            $this$loadClass_u24lambda_u241.append(packageName + '.');
        }
        $this$loadClass_u24lambda_u241.append(StringsKt__StringsJVMKt.replace$default(className, '.', '$', false, 4, null));
        if (arrayDimensions > 0) {
            $this$loadClass_u24lambda_u241.append(";");
        }
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final String fqName = string;
        return ReflectJavaClassFinderKt.tryLoadClass(classLoader, fqName);
    }
    
    @NotNull
    public static final Class<?> createArrayType(@NotNull final Class<?> $this$createArrayType) {
        Intrinsics.checkNotNullParameter($this$createArrayType, "<this>");
        return Array.newInstance($this$createArrayType, 0).getClass();
    }
    
    @Nullable
    public static final KVisibility toKVisibility(@NotNull final DescriptorVisibility $this$toKVisibility) {
        Intrinsics.checkNotNullParameter($this$toKVisibility, "<this>");
        return Intrinsics.areEqual($this$toKVisibility, DescriptorVisibilities.PUBLIC) ? KVisibility.PUBLIC : (Intrinsics.areEqual($this$toKVisibility, DescriptorVisibilities.PROTECTED) ? KVisibility.PROTECTED : (Intrinsics.areEqual($this$toKVisibility, DescriptorVisibilities.INTERNAL) ? KVisibility.INTERNAL : ((Intrinsics.areEqual($this$toKVisibility, DescriptorVisibilities.PRIVATE) || Intrinsics.areEqual($this$toKVisibility, DescriptorVisibilities.PRIVATE_TO_THIS)) ? KVisibility.PRIVATE : null)));
    }
    
    @NotNull
    public static final List<Annotation> computeAnnotations(@NotNull final Annotated $this$computeAnnotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$computeAnnotations */
        //     7: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    12: checkcast       Ljava/lang/Iterable;
        //    15: astore_1        /* $this$mapNotNull$iv */
        //    16: iconst_0       
        //    17: istore_2        /* $i$f$mapNotNull */
        //    18: aload_1         /* $this$mapNotNull$iv */
        //    19: astore_3       
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: invokespecial   java/util/ArrayList.<init>:()V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapNotNullTo
        //    35: aload_3         /* $this$mapNotNullTo$iv$iv */
        //    36: astore          $this$forEach$iv$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$forEach
        //    41: aload           $this$forEach$iv$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          8
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            197
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv$iv
        //    69: aload           element$iv$iv$iv
        //    71: astore          element$iv$iv
        //    73: iconst_0       
        //    74: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    76: aload           element$iv$iv
        //    78: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    81: astore          it
        //    83: iconst_0       
        //    84: istore          $i$a$-mapNotNull-UtilKt$computeAnnotations$1
        //    86: aload           it
        //    88: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor.getSource:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    93: astore          source
        //    95: aload           source
        //    97: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectAnnotationSource;
        //   100: ifeq            114
        //   103: aload           source
        //   105: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectAnnotationSource;
        //   108: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectAnnotationSource.getAnnotation:()Ljava/lang/annotation/Annotation;
        //   111: goto            169
        //   114: aload           source
        //   116: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeSourceElementFactory$RuntimeSourceElement;
        //   119: ifeq            164
        //   122: aload           source
        //   124: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeSourceElementFactory$RuntimeSourceElement;
        //   127: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeSourceElementFactory$RuntimeSourceElement.getJavaElement:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaElement;
        //   130: astore          15
        //   132: aload           15
        //   134: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotation;
        //   137: ifeq            148
        //   140: aload           15
        //   142: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotation;
        //   145: goto            149
        //   148: aconst_null    
        //   149: dup            
        //   150: ifnull          159
        //   153: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotation.getAnnotation:()Ljava/lang/annotation/Annotation;
        //   156: goto            169
        //   159: pop            
        //   160: aconst_null    
        //   161: goto            169
        //   164: aload           it
        //   166: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.toAnnotationInstance:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Ljava/lang/annotation/Annotation;
        //   169: nop            
        //   170: dup            
        //   171: ifnull          192
        //   174: astore          it$iv$iv
        //   176: iconst_0       
        //   177: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   179: aload           destination$iv$iv
        //   181: aload           it$iv$iv
        //   183: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   188: pop            
        //   189: goto            193
        //   192: pop            
        //   193: nop            
        //   194: goto            50
        //   197: nop            
        //   198: aload           destination$iv$iv
        //   200: checkcast       Ljava/util/List;
        //   203: nop            
        //   204: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.unwrapRepeatableAnnotations:(Ljava/util/List;)Ljava/util/List;
        //   207: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;)Ljava/util/List<Ljava/lang/annotation/Annotation;>;
        //    StackMapTable: 00 0A FF 00 32 00 09 00 00 00 00 07 01 A1 00 00 00 07 01 A7 00 00 FF 00 3F 00 0F 00 00 00 00 07 01 A1 00 00 00 07 01 A7 00 00 00 07 01 B1 00 07 00 B2 00 00 FF 00 21 00 09 00 00 00 00 07 01 A1 00 00 00 07 01 A7 00 00 40 07 01 BA 49 07 01 BA FF 00 04 00 0D 00 00 00 00 07 01 A1 00 00 00 07 01 A7 00 00 00 07 01 B1 00 00 FF 00 04 00 09 00 00 00 00 07 01 A1 00 00 00 07 01 A7 00 01 07 01 C0 56 07 01 C0 00 FF 00 03 00 05 00 00 00 00 07 01 A1 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final List<Annotation> unwrapRepeatableAnnotations(final List<? extends Annotation> $this$unwrapRepeatableAnnotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: astore_1        /* $this$any$iv */
        //     5: iconst_0       
        //     6: istore_2        /* $i$f$any */
        //     7: aload_1         /* $this$any$iv */
        //     8: instanceof      Ljava/util/Collection;
        //    11: ifeq            30
        //    14: aload_1         /* $this$any$iv */
        //    15: checkcast       Ljava/util/Collection;
        //    18: invokeinterface java/util/Collection.isEmpty:()Z
        //    23: ifeq            30
        //    26: iconst_0       
        //    27: goto            89
        //    30: aload_1         /* $this$any$iv */
        //    31: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    36: astore_3       
        //    37: aload_3        
        //    38: invokeinterface java/util/Iterator.hasNext:()Z
        //    43: ifeq            88
        //    46: aload_3        
        //    47: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    52: astore          element$iv
        //    54: aload           element$iv
        //    56: checkcast       Ljava/lang/annotation/Annotation;
        //    59: astore          it
        //    61: iconst_0       
        //    62: istore          $i$a$-any-UtilKt$unwrapRepeatableAnnotations$1
        //    64: aload           it
        //    66: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getAnnotationClass:(Ljava/lang/annotation/Annotation;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    69: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;)Ljava/lang/Class;
        //    72: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //    75: ldc_w           "Container"
        //    78: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    81: ifeq            37
        //    84: iconst_1       
        //    85: goto            89
        //    88: iconst_0       
        //    89: ifeq            255
        //    92: aload_0         /* $this$unwrapRepeatableAnnotations */
        //    93: checkcast       Ljava/lang/Iterable;
        //    96: astore_1        /* $this$flatMap$iv */
        //    97: iconst_0       
        //    98: istore_2        /* $i$f$flatMap */
        //    99: aload_1         /* $this$flatMap$iv */
        //   100: astore_3       
        //   101: new             Ljava/util/ArrayList;
        //   104: dup            
        //   105: invokespecial   java/util/ArrayList.<init>:()V
        //   108: checkcast       Ljava/util/Collection;
        //   111: astore          destination$iv$iv
        //   113: iconst_0       
        //   114: istore          $i$f$flatMapTo
        //   116: aload_3         /* $this$flatMapTo$iv$iv */
        //   117: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   122: astore          6
        //   124: aload           6
        //   126: invokeinterface java/util/Iterator.hasNext:()Z
        //   131: ifeq            246
        //   134: aload           6
        //   136: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   141: astore          element$iv$iv
        //   143: aload           element$iv$iv
        //   145: checkcast       Ljava/lang/annotation/Annotation;
        //   148: astore          it
        //   150: iconst_0       
        //   151: istore          $i$a$-flatMap-UtilKt$unwrapRepeatableAnnotations$2
        //   153: aload           it
        //   155: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getAnnotationClass:(Ljava/lang/annotation/Annotation;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   158: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;)Ljava/lang/Class;
        //   161: astore          klass
        //   163: aload           klass
        //   165: invokevirtual   java/lang/Class.getSimpleName:()Ljava/lang/String;
        //   168: ldc_w           "Container"
        //   171: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   174: ifeq            225
        //   177: aload           klass
        //   179: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/RepeatableContainer;.class
        //   182: invokevirtual   java/lang/Class.getAnnotation:(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
        //   185: ifnull          225
        //   188: aload           klass
        //   190: ldc_w           "value"
        //   193: iconst_0       
        //   194: anewarray       Ljava/lang/Class;
        //   197: invokevirtual   java/lang/Class.getDeclaredMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //   200: aload           it
        //   202: iconst_0       
        //   203: anewarray       Ljava/lang/Object;
        //   206: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   209: dup            
        //   210: ldc_w           "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>"
        //   213: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   216: checkcast       [Ljava/lang/annotation/Annotation;
        //   219: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.asList:([Ljava/lang/Object;)Ljava/util/List;
        //   222: goto            230
        //   225: aload           it
        //   227: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   230: checkcast       Ljava/lang/Iterable;
        //   233: astore          list$iv$iv
        //   235: aload           destination$iv$iv
        //   237: aload           list$iv$iv
        //   239: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   242: pop            
        //   243: goto            124
        //   246: aload           destination$iv$iv
        //   248: checkcast       Ljava/util/List;
        //   251: nop            
        //   252: goto            256
        //   255: aload_0         /* $this$unwrapRepeatableAnnotations */
        //   256: areturn        
        //    Signature:
        //  (Ljava/util/List<+Ljava/lang/annotation/Annotation;>;)Ljava/util/List<Ljava/lang/annotation/Annotation;>;
        //    StackMapTable: 00 0A FC 00 1E 07 01 9C FF 00 06 00 04 07 01 C5 00 00 07 01 A7 00 00 F8 00 32 40 01 FF 00 22 00 07 00 00 00 00 07 01 A1 00 07 01 A7 00 00 FD 00 64 00 07 01 C0 FF 00 04 00 07 00 00 00 00 07 01 A1 00 07 01 A7 00 01 07 01 C5 F9 00 0F FF 00 08 00 01 07 01 C5 00 00 FF 00 00 00 00 00 01 07 01 C5
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Annotation toAnnotationInstance(final AnnotationDescriptor $this$toAnnotationInstance) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getAnnotationClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //     4: dup            
        //     5: ifnull          14
        //     8: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.toJavaClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;
        //    11: goto            16
        //    14: pop            
        //    15: aconst_null    
        //    16: astore_3       
        //    17: aload_3        
        //    18: instanceof      Ljava/lang/Class;
        //    21: ifeq            28
        //    24: aload_3        
        //    25: goto            29
        //    28: aconst_null    
        //    29: dup            
        //    30: ifnonnull       36
        //    33: pop            
        //    34: aconst_null    
        //    35: areturn        
        //    36: astore_1        /* annotationClass */
        //    37: aload_1         /* annotationClass */
        //    38: aload_0         /* $this$toAnnotationInstance */
        //    39: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor.getAllValueArguments:()Ljava/util/Map;
        //    44: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    49: checkcast       Ljava/lang/Iterable;
        //    52: astore_2       
        //    53: astore          23
        //    55: iconst_0       
        //    56: istore_3        /* $i$f$mapNotNull */
        //    57: aload_2         /* $this$mapNotNull$iv */
        //    58: astore          4
        //    60: new             Ljava/util/ArrayList;
        //    63: dup            
        //    64: invokespecial   java/util/ArrayList.<init>:()V
        //    67: checkcast       Ljava/util/Collection;
        //    70: astore          destination$iv$iv
        //    72: iconst_0       
        //    73: istore          $i$f$mapNotNullTo
        //    75: aload           $this$mapNotNullTo$iv$iv
        //    77: astore          $this$forEach$iv$iv$iv
        //    79: iconst_0       
        //    80: istore          $i$f$forEach
        //    82: aload           $this$forEach$iv$iv$iv
        //    84: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    89: astore          9
        //    91: aload           9
        //    93: invokeinterface java/util/Iterator.hasNext:()Z
        //    98: ifeq            226
        //   101: aload           9
        //   103: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   108: astore          element$iv$iv$iv
        //   110: aload           element$iv$iv$iv
        //   112: astore          element$iv$iv
        //   114: iconst_0       
        //   115: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   117: aload           element$iv$iv
        //   119: checkcast       Ljava/util/Map$Entry;
        //   122: astore          13
        //   124: iconst_0       
        //   125: istore          $i$a$-mapNotNull-UtilKt$toAnnotationInstance$1
        //   127: aload           13
        //   129: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   134: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   137: astore          name
        //   139: aload           13
        //   141: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   146: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   149: astore          value
        //   151: aload           value
        //   153: aload_1         /* annotationClass */
        //   154: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
        //   157: dup            
        //   158: ldc_w           "getClassLoader(...)"
        //   161: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   164: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.toRuntimeValue:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;Ljava/lang/ClassLoader;)Ljava/lang/Object;
        //   167: dup            
        //   168: ifnull          197
        //   171: astore          17
        //   173: aload           name
        //   175: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   178: astore          18
        //   180: aload           17
        //   182: astore          p0
        //   184: iconst_0       
        //   185: istore          $i$a$-let-UtilKt$toAnnotationInstance$1$1
        //   187: aload           18
        //   189: aload           p0
        //   191: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   194: goto            199
        //   197: pop            
        //   198: aconst_null    
        //   199: dup            
        //   200: ifnull          221
        //   203: astore          it$iv$iv
        //   205: iconst_0       
        //   206: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   208: aload           destination$iv$iv
        //   210: aload           it$iv$iv
        //   212: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   217: pop            
        //   218: goto            222
        //   221: pop            
        //   222: nop            
        //   223: goto            91
        //   226: nop            
        //   227: aload           destination$iv$iv
        //   229: checkcast       Ljava/util/List;
        //   232: nop            
        //   233: aload           23
        //   235: swap           
        //   236: checkcast       Ljava/lang/Iterable;
        //   239: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   242: aconst_null    
        //   243: iconst_4       
        //   244: aconst_null    
        //   245: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt.createAnnotationInstance$default:(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;ILjava/lang/Object;)Ljava/lang/Object;
        //   248: checkcast       Ljava/lang/annotation/Annotation;
        //   251: areturn        
        //    StackMapTable: 00 0B 4E 07 00 96 41 07 00 D5 0B 40 07 00 D5 46 07 00 D5 FF 00 36 00 18 00 07 00 D5 00 00 00 07 01 A1 00 00 00 07 01 A7 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 D5 00 00 F7 00 69 07 00 04 41 07 02 47 55 07 02 47 00 FF 00 03 00 18 00 00 00 00 00 07 01 A1 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 D5 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Object toRuntimeValue(final ConstantValue<?> $this$toRuntimeValue, final ClassLoader classLoader) {
        Object o;
        if ($this$toRuntimeValue instanceof AnnotationValue) {
            o = toAnnotationInstance(((AnnotationValue)$this$toRuntimeValue).getValue());
        }
        else if ($this$toRuntimeValue instanceof ArrayValue) {
            o = arrayToRuntimeValue((ArrayValue)$this$toRuntimeValue, classLoader);
        }
        else if ($this$toRuntimeValue instanceof EnumValue) {
            final Pair pair = ((ConstantValue<Pair>)$this$toRuntimeValue).getValue();
            final ClassId enumClassId = (ClassId)pair.component1();
            final Name entryName = (Name)pair.component2();
            final Class loadClass$default = loadClass$default(classLoader, enumClassId, 0, 4, null);
            if (loadClass$default != null) {
                final Class enumClass = loadClass$default;
                final int n = 0;
                o = Util.getEnumConstantByName(enumClass, entryName.asString());
            }
            else {
                o = null;
            }
        }
        else if ($this$toRuntimeValue instanceof KClassValue) {
            final KClassValue.Value classValue = ((KClassValue)$this$toRuntimeValue).getValue();
            if (classValue instanceof KClassValue.Value.NormalClass) {
                o = loadClass(classLoader, ((KClassValue.Value.NormalClass)classValue).getClassId(), ((KClassValue.Value.NormalClass)classValue).getArrayDimensions());
            }
            else {
                if (!(classValue instanceof KClassValue.Value.LocalClass)) {
                    throw new NoWhenBranchMatchedException();
                }
                final ClassifierDescriptor declarationDescriptor = ((KClassValue.Value.LocalClass)classValue).getType().getConstructor().getDeclarationDescriptor();
                final ClassDescriptor $this$toJavaClass = (declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null;
                o = (($this$toJavaClass != null) ? toJavaClass($this$toJavaClass) : null);
            }
        }
        else {
            o = (($this$toRuntimeValue instanceof ErrorValue || $this$toRuntimeValue instanceof NullValue) ? null : $this$toRuntimeValue.getValue());
        }
        return o;
    }
    
    private static final Object arrayToRuntimeValue(final ArrayValue $this$arrayToRuntimeValue, final ClassLoader classLoader) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/TypedArrayValue;
        //     4: ifeq            14
        //     7: aload_0         /* $this$arrayToRuntimeValue */
        //     8: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/TypedArrayValue;
        //    11: goto            15
        //    14: aconst_null    
        //    15: dup            
        //    16: ifnull          26
        //    19: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/TypedArrayValue.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    22: dup            
        //    23: ifnonnull       29
        //    26: pop            
        //    27: aconst_null    
        //    28: areturn        
        //    29: astore_2        /* type */
        //    30: aload_0         /* $this$arrayToRuntimeValue */
        //    31: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //    34: checkcast       Ljava/lang/Iterable;
        //    37: astore          $this$map$iv
        //    39: iconst_0       
        //    40: istore          $i$f$map
        //    42: aload           $this$map$iv
        //    44: astore          6
        //    46: new             Ljava/util/ArrayList;
        //    49: dup            
        //    50: aload           $this$map$iv
        //    52: bipush          10
        //    54: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    57: invokespecial   java/util/ArrayList.<init>:(I)V
        //    60: checkcast       Ljava/util/Collection;
        //    63: astore          destination$iv$iv
        //    65: iconst_0       
        //    66: istore          $i$f$mapTo
        //    68: aload           $this$mapTo$iv$iv
        //    70: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    75: astore          9
        //    77: aload           9
        //    79: invokeinterface java/util/Iterator.hasNext:()Z
        //    84: ifeq            128
        //    87: aload           9
        //    89: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    94: astore          item$iv$iv
        //    96: aload           destination$iv$iv
        //    98: aload           item$iv$iv
        //   100: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   103: astore          11
        //   105: astore          14
        //   107: iconst_0       
        //   108: istore          $i$a$-map-UtilKt$arrayToRuntimeValue$values$1
        //   110: aload           it
        //   112: aload_1         /* classLoader */
        //   113: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.toRuntimeValue:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;Ljava/lang/ClassLoader;)Ljava/lang/Object;
        //   116: aload           14
        //   118: swap           
        //   119: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   124: pop            
        //   125: goto            77
        //   128: aload           destination$iv$iv
        //   130: checkcast       Ljava/util/List;
        //   133: nop            
        //   134: astore_3        /* values */
        //   135: aload_2         /* type */
        //   136: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getPrimitiveArrayElementType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
        //   139: dup            
        //   140: ifnonnull       148
        //   143: pop            
        //   144: iconst_m1      
        //   145: goto            156
        //   148: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt$WhenMappings.$EnumSwitchMapping$0:[I
        //   151: swap           
        //   152: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.ordinal:()I
        //   155: iaload         
        //   156: tableswitch {
        //               -2: 780
        //               -1: 1180
        //                0: 212
        //                1: 283
        //                2: 354
        //                3: 425
        //                4: 496
        //                5: 567
        //                6: 638
        //                7: 709
        //          default: 1180
        //        }
        //   212: iconst_0       
        //   213: istore          6
        //   215: aload_0         /* $this$arrayToRuntimeValue */
        //   216: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //   219: checkcast       Ljava/util/List;
        //   222: invokeinterface java/util/List.size:()I
        //   227: istore          7
        //   229: iload           7
        //   231: newarray        Z
        //   233: astore          8
        //   235: iload           6
        //   237: iload           7
        //   239: if_icmpge       278
        //   242: iload           6
        //   244: istore          9
        //   246: aload           8
        //   248: iload           9
        //   250: aload_3         /* values */
        //   251: iload           9
        //   253: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   258: dup            
        //   259: ldc_w           "null cannot be cast to non-null type kotlin.Boolean"
        //   262: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   265: checkcast       Ljava/lang/Boolean;
        //   268: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   271: bastore        
        //   272: iinc            6, 1
        //   275: goto            235
        //   278: aload           8
        //   280: goto            1188
        //   283: iconst_0       
        //   284: istore          6
        //   286: aload_0         /* $this$arrayToRuntimeValue */
        //   287: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //   290: checkcast       Ljava/util/List;
        //   293: invokeinterface java/util/List.size:()I
        //   298: istore          7
        //   300: iload           7
        //   302: newarray        C
        //   304: astore          8
        //   306: iload           6
        //   308: iload           7
        //   310: if_icmpge       349
        //   313: iload           6
        //   315: istore          9
        //   317: aload           8
        //   319: iload           9
        //   321: aload_3         /* values */
        //   322: iload           9
        //   324: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   329: dup            
        //   330: ldc_w           "null cannot be cast to non-null type kotlin.Char"
        //   333: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   336: checkcast       Ljava/lang/Character;
        //   339: invokevirtual   java/lang/Character.charValue:()C
        //   342: castore        
        //   343: iinc            6, 1
        //   346: goto            306
        //   349: aload           8
        //   351: goto            1188
        //   354: iconst_0       
        //   355: istore          6
        //   357: aload_0         /* $this$arrayToRuntimeValue */
        //   358: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //   361: checkcast       Ljava/util/List;
        //   364: invokeinterface java/util/List.size:()I
        //   369: istore          7
        //   371: iload           7
        //   373: newarray        B
        //   375: astore          8
        //   377: iload           6
        //   379: iload           7
        //   381: if_icmpge       420
        //   384: iload           6
        //   386: istore          9
        //   388: aload           8
        //   390: iload           9
        //   392: aload_3         /* values */
        //   393: iload           9
        //   395: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   400: dup            
        //   401: ldc_w           "null cannot be cast to non-null type kotlin.Byte"
        //   404: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   407: checkcast       Ljava/lang/Byte;
        //   410: invokevirtual   java/lang/Byte.byteValue:()B
        //   413: bastore        
        //   414: iinc            6, 1
        //   417: goto            377
        //   420: aload           8
        //   422: goto            1188
        //   425: iconst_0       
        //   426: istore          6
        //   428: aload_0         /* $this$arrayToRuntimeValue */
        //   429: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //   432: checkcast       Ljava/util/List;
        //   435: invokeinterface java/util/List.size:()I
        //   440: istore          7
        //   442: iload           7
        //   444: newarray        S
        //   446: astore          8
        //   448: iload           6
        //   450: iload           7
        //   452: if_icmpge       491
        //   455: iload           6
        //   457: istore          9
        //   459: aload           8
        //   461: iload           9
        //   463: aload_3         /* values */
        //   464: iload           9
        //   466: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   471: dup            
        //   472: ldc_w           "null cannot be cast to non-null type kotlin.Short"
        //   475: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   478: checkcast       Ljava/lang/Short;
        //   481: invokevirtual   java/lang/Short.shortValue:()S
        //   484: sastore        
        //   485: iinc            6, 1
        //   488: goto            448
        //   491: aload           8
        //   493: goto            1188
        //   496: iconst_0       
        //   497: istore          6
        //   499: aload_0         /* $this$arrayToRuntimeValue */
        //   500: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //   503: checkcast       Ljava/util/List;
        //   506: invokeinterface java/util/List.size:()I
        //   511: istore          7
        //   513: iload           7
        //   515: newarray        I
        //   517: astore          8
        //   519: iload           6
        //   521: iload           7
        //   523: if_icmpge       562
        //   526: iload           6
        //   528: istore          9
        //   530: aload           8
        //   532: iload           9
        //   534: aload_3         /* values */
        //   535: iload           9
        //   537: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   542: dup            
        //   543: ldc_w           "null cannot be cast to non-null type kotlin.Int"
        //   546: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   549: checkcast       Ljava/lang/Integer;
        //   552: invokevirtual   java/lang/Integer.intValue:()I
        //   555: iastore        
        //   556: iinc            6, 1
        //   559: goto            519
        //   562: aload           8
        //   564: goto            1188
        //   567: iconst_0       
        //   568: istore          6
        //   570: aload_0         /* $this$arrayToRuntimeValue */
        //   571: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //   574: checkcast       Ljava/util/List;
        //   577: invokeinterface java/util/List.size:()I
        //   582: istore          7
        //   584: iload           7
        //   586: newarray        F
        //   588: astore          8
        //   590: iload           6
        //   592: iload           7
        //   594: if_icmpge       633
        //   597: iload           6
        //   599: istore          9
        //   601: aload           8
        //   603: iload           9
        //   605: aload_3         /* values */
        //   606: iload           9
        //   608: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   613: dup            
        //   614: ldc_w           "null cannot be cast to non-null type kotlin.Float"
        //   617: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   620: checkcast       Ljava/lang/Float;
        //   623: invokevirtual   java/lang/Float.floatValue:()F
        //   626: fastore        
        //   627: iinc            6, 1
        //   630: goto            590
        //   633: aload           8
        //   635: goto            1188
        //   638: iconst_0       
        //   639: istore          6
        //   641: aload_0         /* $this$arrayToRuntimeValue */
        //   642: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //   645: checkcast       Ljava/util/List;
        //   648: invokeinterface java/util/List.size:()I
        //   653: istore          7
        //   655: iload           7
        //   657: newarray        J
        //   659: astore          8
        //   661: iload           6
        //   663: iload           7
        //   665: if_icmpge       704
        //   668: iload           6
        //   670: istore          9
        //   672: aload           8
        //   674: iload           9
        //   676: aload_3         /* values */
        //   677: iload           9
        //   679: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   684: dup            
        //   685: ldc_w           "null cannot be cast to non-null type kotlin.Long"
        //   688: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   691: checkcast       Ljava/lang/Long;
        //   694: invokevirtual   java/lang/Long.longValue:()J
        //   697: lastore        
        //   698: iinc            6, 1
        //   701: goto            661
        //   704: aload           8
        //   706: goto            1188
        //   709: iconst_0       
        //   710: istore          6
        //   712: aload_0         /* $this$arrayToRuntimeValue */
        //   713: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //   716: checkcast       Ljava/util/List;
        //   719: invokeinterface java/util/List.size:()I
        //   724: istore          7
        //   726: iload           7
        //   728: newarray        D
        //   730: astore          8
        //   732: iload           6
        //   734: iload           7
        //   736: if_icmpge       775
        //   739: iload           6
        //   741: istore          9
        //   743: aload           8
        //   745: iload           9
        //   747: aload_3         /* values */
        //   748: iload           9
        //   750: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   755: dup            
        //   756: ldc_w           "null cannot be cast to non-null type kotlin.Double"
        //   759: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   762: checkcast       Ljava/lang/Double;
        //   765: invokevirtual   java/lang/Double.doubleValue:()D
        //   768: dastore        
        //   769: iinc            6, 1
        //   772: goto            732
        //   775: aload           8
        //   777: goto            1188
        //   780: aload_2         /* type */
        //   781: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isArray:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   784: ifne            825
        //   787: iconst_0       
        //   788: istore          $i$a$-check-UtilKt$arrayToRuntimeValue$9
        //   790: new             Ljava/lang/StringBuilder;
        //   793: dup            
        //   794: invokespecial   java/lang/StringBuilder.<init>:()V
        //   797: ldc_w           "Not an array type: "
        //   800: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   803: aload_2         /* type */
        //   804: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   807: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   810: astore          null
        //   812: new             Ljava/lang/IllegalStateException;
        //   815: dup            
        //   816: aload           7
        //   818: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   821: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   824: athrow         
        //   825: aload_2         /* type */
        //   826: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //   829: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
        //   832: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   835: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   840: dup            
        //   841: ldc_w           "getType(...)"
        //   844: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   847: astore          argType
        //   849: aload           argType
        //   851: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   854: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   859: astore          9
        //   861: aload           9
        //   863: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   866: ifeq            877
        //   869: aload           9
        //   871: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   874: goto            878
        //   877: aconst_null    
        //   878: dup            
        //   879: ifnonnull       915
        //   882: pop            
        //   883: new             Ljava/lang/IllegalStateException;
        //   886: dup            
        //   887: new             Ljava/lang/StringBuilder;
        //   890: dup            
        //   891: invokespecial   java/lang/StringBuilder.<init>:()V
        //   894: ldc_w           "Not a class type: "
        //   897: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   900: aload           argType
        //   902: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   905: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   908: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   911: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   914: athrow         
        //   915: astore          classifier
        //   917: nop            
        //   918: aload           argType
        //   920: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isString:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   923: ifeq            992
        //   926: iconst_0       
        //   927: istore          8
        //   929: aload_0         /* $this$arrayToRuntimeValue */
        //   930: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //   933: checkcast       Ljava/util/List;
        //   936: invokeinterface java/util/List.size:()I
        //   941: istore          9
        //   943: iload           9
        //   945: anewarray       Ljava/lang/String;
        //   948: astore          10
        //   950: iload           8
        //   952: iload           9
        //   954: if_icmpge       987
        //   957: iload           8
        //   959: istore          11
        //   961: aload           10
        //   963: iload           11
        //   965: aload_3         /* values */
        //   966: iload           11
        //   968: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   973: dup            
        //   974: ldc_w           "null cannot be cast to non-null type kotlin.String"
        //   977: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   980: aastore        
        //   981: iinc            8, 1
        //   984: goto            950
        //   987: aload           10
        //   989: goto            1188
        //   992: aload           classifier
        //   994: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isKClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Z
        //   997: ifeq            1066
        //  1000: iconst_0       
        //  1001: istore          8
        //  1003: aload_0         /* $this$arrayToRuntimeValue */
        //  1004: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //  1007: checkcast       Ljava/util/List;
        //  1010: invokeinterface java/util/List.size:()I
        //  1015: istore          9
        //  1017: iload           9
        //  1019: anewarray       Ljava/lang/Class;
        //  1022: astore          10
        //  1024: iload           8
        //  1026: iload           9
        //  1028: if_icmpge       1061
        //  1031: iload           8
        //  1033: istore          11
        //  1035: aload           10
        //  1037: iload           11
        //  1039: aload_3         /* values */
        //  1040: iload           11
        //  1042: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //  1047: dup            
        //  1048: ldc_w           "null cannot be cast to non-null type java.lang.Class<*>"
        //  1051: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1054: aastore        
        //  1055: iinc            8, 1
        //  1058: goto            1024
        //  1061: aload           10
        //  1063: goto            1188
        //  1066: aload           classifier
        //  1068: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //  1071: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1074: dup            
        //  1075: ifnull          1097
        //  1078: astore          it
        //  1080: iconst_0       
        //  1081: istore          $i$a$-let-UtilKt$arrayToRuntimeValue$argClass$1
        //  1083: aload_1         /* classLoader */
        //  1084: aload           it
        //  1086: iconst_0       
        //  1087: iconst_4       
        //  1088: aconst_null    
        //  1089: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.loadClass$default:(Ljava/lang/ClassLoader;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;IILjava/lang/Object;)Ljava/lang/Class;
        //  1092: nop            
        //  1093: dup            
        //  1094: ifnonnull       1100
        //  1097: pop            
        //  1098: aconst_null    
        //  1099: areturn        
        //  1100: astore          argClass
        //  1102: aload           argClass
        //  1104: aload_0         /* $this$arrayToRuntimeValue */
        //  1105: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //  1108: checkcast       Ljava/util/List;
        //  1111: invokeinterface java/util/List.size:()I
        //  1116: invokestatic    java/lang/reflect/Array.newInstance:(Ljava/lang/Class;I)Ljava/lang/Object;
        //  1119: dup            
        //  1120: ldc_w           "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>"
        //  1123: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1126: checkcast       [Ljava/lang/Object;
        //  1129: astore          array
        //  1131: aload_3         /* values */
        //  1132: invokeinterface java/util/List.size:()I
        //  1137: istore          10
        //  1139: iconst_0       
        //  1140: istore          11
        //  1142: iload           11
        //  1144: iload           10
        //  1146: if_icmpge       1175
        //  1149: iload           11
        //  1151: istore          it
        //  1153: iconst_0       
        //  1154: istore          $i$a$-repeat-UtilKt$arrayToRuntimeValue$12
        //  1156: aload           array
        //  1158: iload           it
        //  1160: aload_3         /* values */
        //  1161: iload           it
        //  1163: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //  1168: aastore        
        //  1169: iinc            11, 1
        //  1172: goto            1142
        //  1175: aload           array
        //  1177: goto            1188
        //  1180: new             Lxyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException;
        //  1183: dup            
        //  1184: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException.<init>:()V
        //  1187: athrow         
        //  1188: areturn        
        //    StackMapTable: 00 31 0E 40 07 02 9B FF 00 0A 00 00 00 01 07 00 04 FF 00 02 00 02 07 02 5F 07 00 F1 00 01 07 02 80 FF 00 2F 00 0A 07 02 5F 07 00 F1 07 02 80 00 00 00 00 07 01 A1 00 07 01 A7 00 00 F9 00 32 FF 00 13 00 04 07 02 5F 07 00 F1 07 02 80 07 01 C5 00 01 07 02 AC 47 01 FF 00 37 00 04 07 02 5F 00 00 07 01 C5 00 00 FF 00 16 00 09 00 00 00 07 01 C5 00 00 01 01 07 01 2C 00 00 FF 00 2A 00 09 00 00 00 00 00 00 00 00 07 01 2C 00 00 FF 00 04 00 04 07 02 5F 00 00 07 01 C5 00 00 FF 00 16 00 09 00 00 00 07 01 C5 00 00 01 01 07 01 30 00 00 FF 00 2A 00 09 00 00 00 00 00 00 00 00 07 01 30 00 00 FF 00 04 00 04 07 02 5F 00 00 07 01 C5 00 00 FF 00 16 00 09 00 00 00 07 01 C5 00 00 01 01 07 01 2E 00 00 FF 00 2A 00 09 00 00 00 00 00 00 00 00 07 01 2E 00 00 FF 00 04 00 04 07 02 5F 00 00 07 01 C5 00 00 FF 00 16 00 09 00 00 00 07 01 C5 00 00 01 01 07 01 3A 00 00 FF 00 2A 00 09 00 00 00 00 00 00 00 00 07 01 3A 00 00 FF 00 04 00 04 07 02 5F 00 00 07 01 C5 00 00 FF 00 16 00 09 00 00 00 07 01 C5 00 00 01 01 07 01 36 00 00 FF 00 2A 00 09 00 00 00 00 00 00 00 00 07 01 36 00 00 FF 00 04 00 04 07 02 5F 00 00 07 01 C5 00 00 FF 00 16 00 09 00 00 00 07 01 C5 00 00 01 01 07 01 34 00 00 FF 00 2A 00 09 00 00 00 00 00 00 00 00 07 01 34 00 00 FF 00 04 00 04 07 02 5F 00 00 07 01 C5 00 00 FF 00 16 00 09 00 00 00 07 01 C5 00 00 01 01 07 01 38 00 00 FF 00 2A 00 09 00 00 00 00 00 00 00 00 07 01 38 00 00 FF 00 04 00 04 07 02 5F 00 00 07 01 C5 00 00 FF 00 16 00 09 00 00 00 07 01 C5 00 00 01 01 07 01 32 00 00 FF 00 2A 00 09 00 00 00 00 00 00 00 00 07 01 32 00 00 FF 00 04 00 04 07 02 5F 07 00 F1 07 02 80 07 01 C5 00 00 2C FF 00 33 00 07 07 02 5F 07 00 F1 00 07 01 C5 00 00 07 02 80 00 00 40 07 00 96 64 07 00 96 FF 00 22 00 0B 00 00 00 07 01 C5 00 00 00 00 01 01 07 03 1A 00 00 FF 00 24 00 0B 00 00 00 00 00 00 00 00 00 00 07 03 1A 00 00 FF 00 04 00 08 07 02 5F 07 00 F1 00 07 01 C5 00 00 00 07 00 96 00 00 FF 00 1F 00 0B 00 00 00 07 01 C5 00 00 00 00 01 01 07 03 22 00 00 FF 00 24 00 0B 00 00 00 00 00 00 00 00 00 00 07 03 22 00 00 FF 00 04 00 08 07 02 5F 07 00 F1 00 07 01 C5 00 00 00 07 00 96 00 00 FF 00 1E 00 00 00 01 07 00 04 FF 00 02 00 04 07 02 5F 00 00 07 01 C5 00 01 07 00 D5 FF 00 29 00 0C 00 00 00 07 01 C5 00 00 00 00 00 07 01 2A 01 01 00 00 FF 00 20 00 0A 00 00 00 00 00 00 00 00 00 07 01 2A 00 00 FF 00 04 00 00 00 00 47 07 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public static final KFunctionImpl asKFunctionImpl(@Nullable final Object $this$asKFunctionImpl) {
        KFunctionImpl kFunctionImpl = ($this$asKFunctionImpl instanceof KFunctionImpl) ? ((KFunctionImpl)$this$asKFunctionImpl) : null;
        if (kFunctionImpl == null) {
            final FunctionReference functionReference = ($this$asKFunctionImpl instanceof FunctionReference) ? ((FunctionReference)$this$asKFunctionImpl) : null;
            final KCallable kCallable = (functionReference != null) ? functionReference.compute() : null;
            kFunctionImpl = ((kCallable instanceof KFunctionImpl) ? ((KFunctionImpl)kCallable) : null);
        }
        return kFunctionImpl;
    }
    
    @Nullable
    public static final KPropertyImpl<?> asKPropertyImpl(@Nullable final Object $this$asKPropertyImpl) {
        KPropertyImpl kPropertyImpl = ($this$asKPropertyImpl instanceof KPropertyImpl) ? ((KPropertyImpl)$this$asKPropertyImpl) : null;
        if (kPropertyImpl == null) {
            final PropertyReference propertyReference = ($this$asKPropertyImpl instanceof PropertyReference) ? ((PropertyReference)$this$asKPropertyImpl) : null;
            final KCallable kCallable = (propertyReference != null) ? propertyReference.compute() : null;
            kPropertyImpl = ((kCallable instanceof KPropertyImpl) ? ((KPropertyImpl)kCallable) : null);
        }
        return kPropertyImpl;
    }
    
    @Nullable
    public static final KCallableImpl<?> asKCallableImpl(@Nullable final Object $this$asKCallableImpl) {
        KCallableImpl kCallableImpl = ($this$asKCallableImpl instanceof KCallableImpl) ? ((KCallableImpl)$this$asKCallableImpl) : null;
        if (kCallableImpl == null) {
            final KFunctionImpl kFunctionImpl = asKFunctionImpl($this$asKCallableImpl);
            kCallableImpl = ((kFunctionImpl != null) ? kFunctionImpl : ((KCallableImpl)asKPropertyImpl($this$asKCallableImpl)));
        }
        return kCallableImpl;
    }
    
    @Nullable
    public static final ReceiverParameterDescriptor getInstanceReceiverParameter(@NotNull final CallableDescriptor $this$instanceReceiverParameter) {
        Intrinsics.checkNotNullParameter($this$instanceReceiverParameter, "<this>");
        ReceiverParameterDescriptor thisAsReceiverParameter;
        if ($this$instanceReceiverParameter.getDispatchReceiverParameter() != null) {
            final DeclarationDescriptor containingDeclaration = $this$instanceReceiverParameter.getContainingDeclaration();
            Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            thisAsReceiverParameter = ((ClassDescriptor)containingDeclaration).getThisAsReceiverParameter();
        }
        else {
            thisAsReceiverParameter = null;
        }
        return thisAsReceiverParameter;
    }
    
    @NotNull
    public static final <M extends MessageLite, D extends CallableDescriptor> D deserializeToDescriptor(@NotNull final Class<?> moduleAnchor, @NotNull final M proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @NotNull final BinaryVersion metadataVersion, @NotNull final Function2<? super MemberDeserializer, ? super M, ? extends D> createDescriptor) {
        Intrinsics.checkNotNullParameter(moduleAnchor, "moduleAnchor");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(createDescriptor, "createDescriptor");
        final RuntimeModuleData moduleData = ModuleByClassLoaderKt.getOrCreateModule(moduleAnchor);
        List<ProtoBuf.TypeParameter> list;
        if (proto instanceof ProtoBuf.Function) {
            list = ((ProtoBuf.Function)proto).getTypeParameterList();
        }
        else {
            if (!(proto instanceof ProtoBuf.Property)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            list = ((ProtoBuf.Property)proto).getTypeParameterList();
        }
        final List typeParameters = list;
        final DeserializationComponents deserialization = moduleData.getDeserialization();
        final DeclarationDescriptor containingDeclaration = moduleData.getModule();
        final VersionRequirementTable empty = VersionRequirementTable.Companion.getEMPTY();
        final DeserializedContainerSource containerSource = null;
        final TypeDeserializer parentTypeDeserializer = null;
        Intrinsics.checkNotNull(typeParameters);
        final DeserializationContext context = new DeserializationContext(deserialization, nameResolver, containingDeclaration, typeTable, empty, metadataVersion, containerSource, parentTypeDeserializer, typeParameters);
        return (D)createDescriptor.invoke(new MemberDeserializer(context), proto);
    }
    
    public static final boolean isInlineClassType(@NotNull final KType $this$isInlineClassType) {
        Intrinsics.checkNotNullParameter($this$isInlineClassType, "<this>");
        final KTypeImpl kTypeImpl = ($this$isInlineClassType instanceof KTypeImpl) ? ((KTypeImpl)$this$isInlineClassType) : null;
        if (kTypeImpl != null) {
            final KotlinType type = kTypeImpl.getType();
            if (type != null) {
                return InlineClassesUtilsKt.isInlineClassType(type);
            }
        }
        return false;
    }
    
    public static final boolean getNeedsMultiFieldValueClassFlattening(@NotNull final KType $this$needsMultiFieldValueClassFlattening) {
        Intrinsics.checkNotNullParameter($this$needsMultiFieldValueClassFlattening, "<this>");
        final KTypeImpl kTypeImpl = ($this$needsMultiFieldValueClassFlattening instanceof KTypeImpl) ? ((KTypeImpl)$this$needsMultiFieldValueClassFlattening) : null;
        if (kTypeImpl != null) {
            final KotlinType type = kTypeImpl.getType();
            if (type != null) {
                return InlineClassesUtilsKt.needsMfvcFlattening(type);
            }
        }
        return false;
    }
    
    @Nullable
    public static final Object defaultPrimitiveValue(@NotNull final Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Object o;
        if (type instanceof Class && ((Class)type).isPrimitive()) {
            final Class first = (Class)type;
            if (Intrinsics.areEqual(first, Boolean.TYPE)) {
                o = false;
            }
            else if (Intrinsics.areEqual(first, Character.TYPE)) {
                o = '\0';
            }
            else if (Intrinsics.areEqual(first, Byte.TYPE)) {
                o = 0;
            }
            else if (Intrinsics.areEqual(first, Short.TYPE)) {
                o = 0;
            }
            else if (Intrinsics.areEqual(first, Integer.TYPE)) {
                o = 0;
            }
            else if (Intrinsics.areEqual(first, Float.TYPE)) {
                o = 0.0f;
            }
            else if (Intrinsics.areEqual(first, Long.TYPE)) {
                o = 0L;
            }
            else if (Intrinsics.areEqual(first, Double.TYPE)) {
                o = 0.0;
            }
            else {
                if (Intrinsics.areEqual(first, Void.TYPE)) {
                    throw new IllegalStateException("Parameter with void type is illegal");
                }
                throw new UnsupportedOperationException("Unknown primitive: " + type);
            }
        }
        else {
            o = null;
        }
        return o;
    }
    
    @Nullable
    public static final Method getDeclaredMethodOrNull(@NotNull final Class<?> $this$getDeclaredMethodOrNull, @NotNull final String name, @NotNull final Class<?>... parameterTypes) {
        Intrinsics.checkNotNullParameter($this$getDeclaredMethodOrNull, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Method declaredMethod;
        try {
            declaredMethod = $this$getDeclaredMethodOrNull.getDeclaredMethod(name, (Class[])Arrays.copyOf(parameterTypes, parameterTypes.length));
        }
        catch (final NoSuchMethodException e) {
            declaredMethod = null;
        }
        return declaredMethod;
    }
    
    @Nullable
    public static final Field getDeclaredFieldOrNull(@NotNull final Class<?> $this$getDeclaredFieldOrNull, @NotNull final String name) {
        Intrinsics.checkNotNullParameter($this$getDeclaredFieldOrNull, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Field declaredField;
        try {
            declaredField = $this$getDeclaredFieldOrNull.getDeclaredField(name);
        }
        catch (final NoSuchFieldException e) {
            declaredField = null;
        }
        return declaredField;
    }
    
    static {
        JVM_STATIC = new FqName("xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic");
    }
}
