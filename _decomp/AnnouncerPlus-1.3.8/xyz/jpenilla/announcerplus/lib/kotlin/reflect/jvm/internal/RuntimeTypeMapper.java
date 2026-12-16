// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.CloneableClassScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMethod;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\tH\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00052\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u0006\u0012\u0002\b\u00030\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper;", "", "<init>", "()V", "JAVA_LANG_VOID", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;", "mapSignature", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature;", "possiblySubstitutedFunction", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "mapPropertySignature", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature;", "possiblyOverriddenProperty", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "isKnownBuiltInFunction", "", "descriptor", "mapJvmFunctionSignature", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "mapName", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "mapJvmClassToKotlinClassId", "klass", "Ljava/lang/Class;", "primitiveType", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nRuntimeTypeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/RuntimeTypeMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n" })
public final class RuntimeTypeMapper
{
    @NotNull
    public static final RuntimeTypeMapper INSTANCE;
    @NotNull
    private static final ClassId JAVA_LANG_VOID;
    
    private RuntimeTypeMapper() {
    }
    
    @NotNull
    public final JvmFunctionSignature mapSignature(@NotNull final FunctionDescriptor possiblySubstitutedFunction) {
        Intrinsics.checkNotNullParameter(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        final FunctionDescriptor original = DescriptorUtils.unwrapFakeOverride(possiblySubstitutedFunction).getOriginal();
        Intrinsics.checkNotNullExpressionValue(original, "getOriginal(...)");
        final FunctionDescriptor functionDescriptor;
        final FunctionDescriptor function = functionDescriptor = original;
        if (functionDescriptor instanceof DeserializedCallableMemberDescriptor) {
            final MessageLite proto = ((DeserializedMemberDescriptor)function).getProto();
            if (proto instanceof ProtoBuf.Function) {
                final JvmMemberSignature.Method jvmMethodSignature = JvmProtoBufUtil.INSTANCE.getJvmMethodSignature((ProtoBuf.Function)proto, ((DeserializedMemberDescriptor)function).getNameResolver(), ((DeserializedMemberDescriptor)function).getTypeTable());
                if (jvmMethodSignature != null) {
                    final JvmMemberSignature.Method signature = jvmMethodSignature;
                    final int n = 0;
                    return new JvmFunctionSignature.KotlinFunction(signature);
                }
            }
            if (proto instanceof ProtoBuf.Constructor) {
                final JvmMemberSignature.Method jvmConstructorSignature = JvmProtoBufUtil.INSTANCE.getJvmConstructorSignature((ProtoBuf.Constructor)proto, ((DeserializedMemberDescriptor)function).getNameResolver(), ((DeserializedMemberDescriptor)function).getTypeTable());
                if (jvmConstructorSignature != null) {
                    final JvmMemberSignature.Method signature = jvmConstructorSignature;
                    final int n2 = 0;
                    final DeclarationDescriptor containingDeclaration = possiblySubstitutedFunction.getContainingDeclaration();
                    Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
                    JvmFunctionSignature jvmFunctionSignature;
                    if (InlineClassesUtilsKt.isInlineClass(containingDeclaration)) {
                        jvmFunctionSignature = new JvmFunctionSignature.KotlinFunction(signature);
                    }
                    else {
                        final DeclarationDescriptor containingDeclaration2 = possiblySubstitutedFunction.getContainingDeclaration();
                        Intrinsics.checkNotNullExpressionValue(containingDeclaration2, "getContainingDeclaration(...)");
                        if (InlineClassesUtilsKt.isMultiFieldValueClass(containingDeclaration2)) {
                            JvmMemberSignature.Method copy$default;
                            if (((ConstructorDescriptor)possiblySubstitutedFunction).isPrimary()) {
                                if (!Intrinsics.areEqual(signature.getName(), "constructor-impl") || !StringsKt__StringsJVMKt.endsWith$default(signature.getDesc(), ")V", false, 2, null)) {
                                    final int n3 = 0;
                                    throw new IllegalArgumentException(("Invalid signature: " + signature).toString());
                                }
                                copy$default = signature;
                            }
                            else {
                                if (!Intrinsics.areEqual(signature.getName(), "constructor-impl")) {
                                    final int n4 = 0;
                                    throw new IllegalArgumentException(("Invalid signature: " + signature).toString());
                                }
                                final ClassDescriptor constructedClass2 = ((ConstructorDescriptor)possiblySubstitutedFunction).getConstructedClass();
                                Intrinsics.checkNotNullExpressionValue(constructedClass2, "getConstructedClass(...)");
                                final String constructedClass = ValueClassAwareCallerKt.toJvmDescriptor(constructedClass2);
                                if (StringsKt__StringsJVMKt.endsWith$default(signature.getDesc(), ")V", false, 2, null)) {
                                    copy$default = JvmMemberSignature.Method.copy$default(signature, null, StringsKt__StringsKt.removeSuffix(signature.getDesc(), "V") + constructedClass, 1, null);
                                }
                                else {
                                    if (!StringsKt__StringsJVMKt.endsWith$default(signature.getDesc(), constructedClass, false, 2, null)) {
                                        final int n5 = 0;
                                        throw new IllegalArgumentException(("Invalid signature: " + signature).toString());
                                    }
                                    copy$default = signature;
                                }
                            }
                            final JvmMemberSignature.Method realSignature = copy$default;
                            jvmFunctionSignature = new JvmFunctionSignature.KotlinFunction(realSignature);
                        }
                        else {
                            jvmFunctionSignature = new JvmFunctionSignature.KotlinConstructor(signature);
                        }
                    }
                    return jvmFunctionSignature;
                }
            }
            return this.mapJvmFunctionSignature(function);
        }
        if (functionDescriptor instanceof JavaMethodDescriptor) {
            final SourceElement source = ((JavaMethodDescriptor)function).getSource();
            final JavaSourceElement javaSourceElement = (source instanceof JavaSourceElement) ? ((JavaSourceElement)source) : null;
            final JavaElement javaElement = (javaSourceElement != null) ? javaSourceElement.getJavaElement() : null;
            final ReflectJavaMethod reflectJavaMethod = (javaElement instanceof ReflectJavaMethod) ? ((ReflectJavaMethod)javaElement) : null;
            if (reflectJavaMethod != null) {
                final Method member = reflectJavaMethod.getMember();
                if (member != null) {
                    final Method method = member;
                    return new JvmFunctionSignature.JavaMethod(method);
                }
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java method " + function);
        }
        if (functionDescriptor instanceof JavaClassConstructorDescriptor) {
            final SourceElement source2 = ((JavaClassConstructorDescriptor)function).getSource();
            final JavaSourceElement javaSourceElement2 = (source2 instanceof JavaSourceElement) ? ((JavaSourceElement)source2) : null;
            final JavaElement element = (javaSourceElement2 != null) ? javaSourceElement2.getJavaElement() : null;
            JvmFunctionSignature jvmFunctionSignature2;
            if (element instanceof ReflectJavaConstructor) {
                jvmFunctionSignature2 = new JvmFunctionSignature.JavaConstructor(((ReflectJavaConstructor)element).getMember());
            }
            else {
                if (!(element instanceof ReflectJavaClass) || !((ReflectJavaClass)element).isAnnotationType()) {
                    throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java constructor " + function + " (" + element + ')');
                }
                jvmFunctionSignature2 = new JvmFunctionSignature.FakeJavaAnnotationConstructor(((ReflectJavaClass)element).getElement());
            }
            return jvmFunctionSignature2;
        }
        if (this.isKnownBuiltInFunction(function)) {
            return this.mapJvmFunctionSignature(function);
        }
        throw new KotlinReflectionInternalError("Unknown origin of " + function + " (" + function.getClass() + ')');
    }
    
    @NotNull
    public final JvmPropertySignature mapPropertySignature(@NotNull final PropertyDescriptor possiblyOverriddenProperty) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "possiblyOverriddenProperty"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* possiblyOverriddenProperty */
        //     8: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils.unwrapFakeOverride:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    14: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //    17: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getOriginal:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //    22: dup            
        //    23: ldc             "getOriginal(...)"
        //    25: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    28: astore_2        /* property */
        //    29: aload_2         /* property */
        //    30: astore_3       
        //    31: aload_3        
        //    32: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor;
        //    35: ifeq            105
        //    38: aload_2         /* property */
        //    39: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor;
        //    42: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor.getProto:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //    45: astore          proto
        //    47: aload           proto
        //    49: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;
        //    52: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf.propertySignature:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    55: dup            
        //    56: ldc_w           "propertySignature"
        //    59: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    62: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoBufUtilKt.getExtensionOrNull:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    65: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature;
        //    68: astore          signature
        //    70: aload           signature
        //    72: ifnull          342
        //    75: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty;
        //    78: dup            
        //    79: aload_2         /* property */
        //    80: aload           proto
        //    82: aload           signature
        //    84: aload_2         /* property */
        //    85: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor;
        //    88: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //    91: aload_2         /* property */
        //    92: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor;
        //    95: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPropertyDescriptor.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //    98: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)V
        //   101: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature;
        //   104: areturn        
        //   105: aload_3        
        //   106: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor;
        //   109: ifeq            342
        //   112: aload_2         /* property */
        //   113: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor;
        //   116: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor.getSource:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   119: astore          6
        //   121: aload           6
        //   123: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //   126: ifeq            137
        //   129: aload           6
        //   131: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //   134: goto            138
        //   137: aconst_null    
        //   138: dup            
        //   139: ifnull          150
        //   142: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement.getJavaElement:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //   147: goto            152
        //   150: pop            
        //   151: aconst_null    
        //   152: astore          element
        //   154: aload           element
        //   156: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaField;
        //   159: ifeq            183
        //   162: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature$JavaField;
        //   165: dup            
        //   166: aload           element
        //   168: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaField;
        //   171: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaField.getMember:()Ljava/lang/reflect/Field;
        //   174: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature$JavaField.<init>:(Ljava/lang/reflect/Field;)V
        //   177: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature;
        //   180: goto            341
        //   183: aload           element
        //   185: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaMethod;
        //   188: ifeq            297
        //   191: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature$JavaMethodProperty;
        //   194: dup            
        //   195: aload           element
        //   197: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaMethod;
        //   200: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaMethod.getMember:()Ljava/lang/reflect/Method;
        //   203: aload_2         /* property */
        //   204: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor;
        //   207: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor.getSetter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertySetterDescriptor;
        //   210: dup            
        //   211: ifnull          222
        //   214: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertySetterDescriptor.getSource:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   219: goto            224
        //   222: pop            
        //   223: aconst_null    
        //   224: astore          7
        //   226: aload           7
        //   228: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //   231: ifeq            242
        //   234: aload           7
        //   236: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //   239: goto            243
        //   242: aconst_null    
        //   243: dup            
        //   244: ifnull          255
        //   247: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement.getJavaElement:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //   252: goto            257
        //   255: pop            
        //   256: aconst_null    
        //   257: astore          6
        //   259: aload           6
        //   261: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaMethod;
        //   264: ifeq            275
        //   267: aload           6
        //   269: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaMethod;
        //   272: goto            276
        //   275: aconst_null    
        //   276: dup            
        //   277: ifnull          286
        //   280: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaMethod.getMember:()Ljava/lang/reflect/Method;
        //   283: goto            288
        //   286: pop            
        //   287: aconst_null    
        //   288: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature$JavaMethodProperty.<init>:(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V
        //   291: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature;
        //   294: goto            341
        //   297: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   300: dup            
        //   301: new             Ljava/lang/StringBuilder;
        //   304: dup            
        //   305: invokespecial   java/lang/StringBuilder.<init>:()V
        //   308: ldc_w           "Incorrect resolution sequence for Java field "
        //   311: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   314: aload_2         /* property */
        //   315: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   318: ldc_w           " (source = "
        //   321: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   324: aload           element
        //   326: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   329: bipush          41
        //   331: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   334: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   337: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   340: athrow         
        //   341: areturn        
        //   342: aload_2         /* property */
        //   343: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getGetter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyGetterDescriptor;
        //   348: dup            
        //   349: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   352: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   355: astore          p0
        //   357: iconst_0       
        //   358: istore          $i$a$-let-RuntimeTypeMapper$mapPropertySignature$1
        //   360: aload_0         /* this */
        //   361: aload           p0
        //   363: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapJvmFunctionSignature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   366: nop            
        //   367: aload_2         /* property */
        //   368: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getSetter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertySetterDescriptor;
        //   373: dup            
        //   374: ifnull          399
        //   377: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   380: astore          5
        //   382: astore          8
        //   384: iconst_0       
        //   385: istore          $i$a$-let-RuntimeTypeMapper$mapPropertySignature$2
        //   387: aload_0         /* this */
        //   388: aload           p0
        //   390: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapJvmFunctionSignature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;
        //   393: aload           8
        //   395: swap           
        //   396: goto            401
        //   399: pop            
        //   400: aconst_null    
        //   401: astore          9
        //   403: astore          10
        //   405: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature$MappedKotlinProperty;
        //   408: dup            
        //   409: aload           10
        //   411: aload           9
        //   413: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature$MappedKotlinProperty.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;)V
        //   416: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/JvmPropertySignature;
        //   419: areturn        
        //    StackMapTable: 00 15 FF 00 69 00 04 07 00 02 00 07 01 74 07 01 74 00 00 FF 00 1F 00 03 00 00 07 01 74 00 00 40 07 01 22 4B 07 01 22 41 07 01 28 FD 00 1E 00 07 01 28 FF 00 26 00 00 00 04 08 00 BF 08 00 BF 07 01 35 07 01 9D FF 00 01 00 00 00 04 08 00 BF 08 00 BF 07 01 35 07 01 A0 FF 00 11 00 00 00 03 08 00 BF 08 00 BF 07 01 35 FF 00 00 00 00 00 04 08 00 BF 08 00 BF 07 01 35 07 01 22 FF 00 0B 00 00 00 04 08 00 BF 08 00 BF 07 01 35 07 01 22 FF 00 01 00 00 00 04 08 00 BF 08 00 BF 07 01 35 07 01 28 FF 00 11 00 00 00 03 08 00 BF 08 00 BF 07 01 35 FF 00 00 00 00 00 04 08 00 BF 08 00 BF 07 01 35 07 01 2A FF 00 09 00 00 00 04 08 00 BF 08 00 BF 07 01 35 07 01 2A FF 00 01 00 00 00 04 08 00 BF 08 00 BF 07 01 35 07 01 35 FF 00 08 00 05 00 00 07 01 74 00 07 01 28 00 00 FF 00 2B 00 00 00 01 07 00 44 FE 00 00 07 00 02 00 07 01 74 FF 00 38 00 00 00 02 07 00 3F 07 01 9D FF 00 01 00 00 00 02 07 00 3F 07 00 3F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean isKnownBuiltInFunction(final FunctionDescriptor descriptor) {
        return DescriptorFactory.isEnumValueOfMethod(descriptor) || DescriptorFactory.isEnumValuesMethod(descriptor) || (Intrinsics.areEqual(descriptor.getName(), CloneableClassScope.Companion.getCLONE_NAME()) && descriptor.getValueParameters().isEmpty());
    }
    
    private final JvmFunctionSignature.KotlinFunction mapJvmFunctionSignature(final FunctionDescriptor descriptor) {
        return new JvmFunctionSignature.KotlinFunction(new JvmMemberSignature.Method(this.mapName(descriptor), MethodSignatureMappingKt.computeJvmDescriptor$default(descriptor, false, false, 1, null)));
    }
    
    private final String mapName(final CallableMemberDescriptor descriptor) {
        String s;
        if ((s = SpecialBuiltinMembers.getJvmMethodNameIfSpecial(descriptor)) == null) {
            if (descriptor instanceof PropertyGetterDescriptor) {
                final String string = DescriptorUtilsKt.getPropertyIfAccessor(descriptor).getName().asString();
                Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
                s = JvmAbi.getterName(string);
            }
            else if (descriptor instanceof PropertySetterDescriptor) {
                final String string2 = DescriptorUtilsKt.getPropertyIfAccessor(descriptor).getName().asString();
                Intrinsics.checkNotNullExpressionValue(string2, "asString(...)");
                s = JvmAbi.setterName(string2);
            }
            else {
                Intrinsics.checkNotNullExpressionValue(s = descriptor.getName().asString(), "asString(...)");
            }
        }
        return s;
    }
    
    @NotNull
    public final ClassId mapJvmClassToKotlinClassId(@NotNull final Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        if (klass.isArray()) {
            final Class componentType = klass.getComponentType();
            Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
            final PrimitiveType primitiveType = this.getPrimitiveType(componentType);
            if (primitiveType != null) {
                final PrimitiveType it = primitiveType;
                final int n = 0;
                return new ClassId(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, it.getArrayTypeName());
            }
            final ClassId.Companion companion = ClassId.Companion;
            final FqName safe = StandardNames.FqNames.array.toSafe();
            Intrinsics.checkNotNullExpressionValue(safe, "toSafe(...)");
            return companion.topLevel(safe);
        }
        else {
            if (Intrinsics.areEqual(klass, Void.TYPE)) {
                return RuntimeTypeMapper.JAVA_LANG_VOID;
            }
            final PrimitiveType primitiveType2 = this.getPrimitiveType(klass);
            if (primitiveType2 != null) {
                final PrimitiveType it = primitiveType2;
                final int n2 = 0;
                return new ClassId(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, it.getTypeName());
            }
            final ClassId classId = ReflectClassUtilKt.getClassId(klass);
            if (!classId.isLocal()) {
                final ClassId mapJavaToKotlin = JavaToKotlinClassMap.INSTANCE.mapJavaToKotlin(classId.asSingleFqName());
                if (mapJavaToKotlin != null) {
                    final ClassId it2 = mapJavaToKotlin;
                    final int n3 = 0;
                    return it2;
                }
            }
            return classId;
        }
    }
    
    private final PrimitiveType getPrimitiveType(final Class<?> $this$primitiveType) {
        return $this$primitiveType.isPrimitive() ? JvmPrimitiveType.get($this$primitiveType.getSimpleName()).getPrimitiveType() : null;
    }
    
    static {
        INSTANCE = new RuntimeTypeMapper();
        JAVA_LANG_VOID = ClassId.Companion.topLevel(new FqName("java.lang.Void"));
    }
}
