// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.CallerImpl;
import java.lang.reflect.Modifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.InternalUnderlyingValOfInlineClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.ThrowingCaller;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.Caller;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\f\u0010\t\u001a\u00020\b*\u00020\nH\u0002\"\"\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000b" }, d2 = { "boundReceiver", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "getBoundReceiver", "(Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;)Ljava/lang/Object;", "computeCallerForAccessor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "isGetter", "", "isJvmFieldPropertyInCompanionObject", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nKPropertyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPropertyImpl.kt\nkotlin/reflect/jvm/internal/KPropertyImplKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n" })
public final class KPropertyImplKt
{
    @Nullable
    public static final Object getBoundReceiver(@NotNull final KPropertyImpl.Accessor<?, ?> $this$boundReceiver) {
        Intrinsics.checkNotNullParameter($this$boundReceiver, "<this>");
        return $this$boundReceiver.getProperty().getBoundReceiver();
    }
    
    private static final Caller<?> computeCallerForAccessor(final KPropertyImpl.Accessor<?, ?> $this$computeCallerForAccessor, final boolean isGetter) {
        if (KDeclarationContainerImpl.Companion.getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection().matches($this$computeCallerForAccessor.getProperty().getSignature())) {
            return ThrowingCaller.INSTANCE;
        }
        final JvmPropertySignature mapPropertySignature;
        final JvmPropertySignature jvmSignature = mapPropertySignature = RuntimeTypeMapper.INSTANCE.mapPropertySignature($this$computeCallerForAccessor.getProperty().getDescriptor());
        Caller caller;
        if (mapPropertySignature instanceof JvmPropertySignature.KotlinProperty) {
            final JvmProtoBuf.JvmPropertySignature $this$computeCallerForAccessor_u24lambda_u240 = ((JvmPropertySignature.KotlinProperty)jvmSignature).getSignature();
            final int n = 0;
            final JvmProtoBuf.JvmMethodSignature jvmMethodSignature;
            final JvmProtoBuf.JvmMethodSignature accessorSignature = jvmMethodSignature = (isGetter ? ($this$computeCallerForAccessor_u24lambda_u240.hasGetter() ? $this$computeCallerForAccessor_u24lambda_u240.getGetter() : null) : ($this$computeCallerForAccessor_u24lambda_u240.hasSetter() ? $this$computeCallerForAccessor_u24lambda_u240.getSetter() : null));
            Method methodBySignature;
            if (jvmMethodSignature != null) {
                final JvmProtoBuf.JvmMethodSignature signature = jvmMethodSignature;
                final int n2 = 0;
                methodBySignature = $this$computeCallerForAccessor.getProperty().getContainer().findMethodBySignature(((JvmPropertySignature.KotlinProperty)jvmSignature).getNameResolver().getString(signature.getName()), ((JvmPropertySignature.KotlinProperty)jvmSignature).getNameResolver().getString(signature.getDesc()));
            }
            else {
                methodBySignature = null;
            }
            final Method accessor = methodBySignature;
            if (accessor == null) {
                if (InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass($this$computeCallerForAccessor.getProperty().getDescriptor()) && Intrinsics.areEqual($this$computeCallerForAccessor.getProperty().getDescriptor().getVisibility(), DescriptorVisibilities.INTERNAL)) {
                    final Class<?> inlineClass = ValueClassAwareCallerKt.toInlineClass($this$computeCallerForAccessor.getProperty().getDescriptor().getContainingDeclaration());
                    if (inlineClass != null) {
                        final Method inlineClassUnboxMethod = ValueClassAwareCallerKt.getInlineClassUnboxMethod(inlineClass, $this$computeCallerForAccessor.getProperty().getDescriptor());
                        if (inlineClassUnboxMethod != null) {
                            final Method unboxMethod = inlineClassUnboxMethod;
                            caller = ($this$computeCallerForAccessor.isBound() ? new InternalUnderlyingValOfInlineClass.Bound(unboxMethod, getBoundReceiver($this$computeCallerForAccessor)) : ((InternalUnderlyingValOfInlineClass)new InternalUnderlyingValOfInlineClass.Unbound(unboxMethod)));
                            return ValueClassAwareCallerKt.createValueClassAwareCallerIfNeeded$default(caller, $this$computeCallerForAccessor.getDescriptor(), false, 2, null);
                        }
                    }
                    throw new KotlinReflectionInternalError("Underlying property of inline class " + $this$computeCallerForAccessor.getProperty() + " should have a field");
                }
                final Field javaField2 = $this$computeCallerForAccessor.getProperty().getJavaField();
                if (javaField2 == null) {
                    throw new KotlinReflectionInternalError("No accessors or field is found for property " + $this$computeCallerForAccessor.getProperty());
                }
                final Field javaField = javaField2;
                caller = computeCallerForAccessor$computeFieldCaller($this$computeCallerForAccessor, isGetter, javaField);
            }
            else {
                caller = (Modifier.isStatic(accessor.getModifiers()) ? (computeCallerForAccessor$isJvmStaticProperty($this$computeCallerForAccessor) ? ($this$computeCallerForAccessor.isBound() ? new CallerImpl.Method.BoundJvmStaticInObject(accessor) : ((CallerImpl.Method)new CallerImpl.Method.JvmStaticInObject(accessor))) : ((Caller)($this$computeCallerForAccessor.isBound() ? new CallerImpl.Method.BoundStatic(accessor, getBoundReceiver($this$computeCallerForAccessor)) : ((CallerImpl.Method)new CallerImpl.Method.Static(accessor))))) : ($this$computeCallerForAccessor.isBound() ? new CallerImpl.Method.BoundInstance(accessor, getBoundReceiver($this$computeCallerForAccessor)) : ((CallerImpl.Method)new CallerImpl.Method.Instance(accessor))));
            }
        }
        else if (mapPropertySignature instanceof JvmPropertySignature.JavaField) {
            caller = computeCallerForAccessor$computeFieldCaller($this$computeCallerForAccessor, isGetter, ((JvmPropertySignature.JavaField)jvmSignature).getField());
        }
        else if (mapPropertySignature instanceof JvmPropertySignature.JavaMethodProperty) {
            Method method2;
            if (isGetter) {
                method2 = ((JvmPropertySignature.JavaMethodProperty)jvmSignature).getGetterMethod();
            }
            else if ((method2 = ((JvmPropertySignature.JavaMethodProperty)jvmSignature).getSetterMethod()) == null) {
                throw new KotlinReflectionInternalError("No source found for setter of Java method property: " + ((JvmPropertySignature.JavaMethodProperty)jvmSignature).getGetterMethod());
            }
            final Method method = method2;
            caller = ($this$computeCallerForAccessor.isBound() ? new CallerImpl.Method.BoundInstance(method, getBoundReceiver($this$computeCallerForAccessor)) : ((CallerImpl.Method)new CallerImpl.Method.Instance(method)));
        }
        else {
            if (!(mapPropertySignature instanceof JvmPropertySignature.MappedKotlinProperty)) {
                throw new NoWhenBranchMatchedException();
            }
            JvmFunctionSignature.KotlinFunction kotlinFunction;
            if (isGetter) {
                kotlinFunction = ((JvmPropertySignature.MappedKotlinProperty)jvmSignature).getGetterSignature();
            }
            else if ((kotlinFunction = ((JvmPropertySignature.MappedKotlinProperty)jvmSignature).getSetterSignature()) == null) {
                throw new KotlinReflectionInternalError("No setter found for property " + $this$computeCallerForAccessor.getProperty());
            }
            final JvmFunctionSignature.KotlinFunction signature2 = kotlinFunction;
            final Method methodBySignature2 = $this$computeCallerForAccessor.getProperty().getContainer().findMethodBySignature(signature2.getMethodName(), signature2.getMethodDesc());
            if (methodBySignature2 == null) {
                throw new KotlinReflectionInternalError("No accessor found for property " + $this$computeCallerForAccessor.getProperty());
            }
            final Method accessor = methodBySignature2;
            final boolean b = !Modifier.isStatic(accessor.getModifiers());
            if (_Assertions.ENABLED && !b) {
                final int n3 = 0;
                throw new AssertionError((Object)("Mapped property cannot have a static accessor: " + $this$computeCallerForAccessor.getProperty()));
            }
            return $this$computeCallerForAccessor.isBound() ? new CallerImpl.Method.BoundInstance(accessor, getBoundReceiver($this$computeCallerForAccessor)) : ((Caller)new CallerImpl.Method.Instance(accessor));
        }
        return ValueClassAwareCallerKt.createValueClassAwareCallerIfNeeded$default(caller, $this$computeCallerForAccessor.getDescriptor(), false, 2, null);
    }
    
    private static final boolean isJvmFieldPropertyInCompanionObject(final PropertyDescriptor $this$isJvmFieldPropertyInCompanionObject) {
        final DeclarationDescriptor containingDeclaration = $this$isJvmFieldPropertyInCompanionObject.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
        final DeclarationDescriptor container = containingDeclaration;
        if (!DescriptorUtils.isCompanionObject(container)) {
            return false;
        }
        final DeclarationDescriptor outerClass = container.getContainingDeclaration();
        return (!DescriptorUtils.isInterface(outerClass) && !DescriptorUtils.isAnnotationClass(outerClass)) || ($this$isJvmFieldPropertyInCompanionObject instanceof DeserializedPropertyDescriptor && JvmProtoBufUtil.isMovedFromInterfaceCompanion(((DeserializedPropertyDescriptor)$this$isJvmFieldPropertyInCompanionObject).getProto()));
    }
    
    private static final boolean computeCallerForAccessor$isJvmStaticProperty(final KPropertyImpl.Accessor<?, ?> $this_computeCallerForAccessor) {
        return $this_computeCallerForAccessor.getProperty().getDescriptor().getAnnotations().hasAnnotation(UtilKt.getJVM_STATIC());
    }
    
    private static final boolean computeCallerForAccessor$isNotNullProperty(final KPropertyImpl.Accessor<?, ?> $this_computeCallerForAccessor) {
        return !TypeUtils.isNullableType($this_computeCallerForAccessor.getProperty().getDescriptor().getType());
    }
    
    private static final CallerImpl<Field> computeCallerForAccessor$computeFieldCaller(final KPropertyImpl.Accessor<?, ?> $this_computeCallerForAccessor, final boolean $isGetter, final Field field) {
        return (isJvmFieldPropertyInCompanionObject($this_computeCallerForAccessor.getProperty().getDescriptor()) || !Modifier.isStatic(field.getModifiers())) ? ($isGetter ? ($this_computeCallerForAccessor.isBound() ? new CallerImpl.FieldGetter.BoundInstance(field, getBoundReceiver($this_computeCallerForAccessor)) : ((CallerImpl.FieldGetter)new CallerImpl.FieldGetter.Instance(field))) : ($this_computeCallerForAccessor.isBound() ? new CallerImpl.FieldSetter.BoundInstance(field, computeCallerForAccessor$isNotNullProperty($this_computeCallerForAccessor), getBoundReceiver($this_computeCallerForAccessor)) : ((CallerImpl)new CallerImpl.FieldSetter.Instance(field, computeCallerForAccessor$isNotNullProperty($this_computeCallerForAccessor))))) : (computeCallerForAccessor$isJvmStaticProperty($this_computeCallerForAccessor) ? ($isGetter ? ($this_computeCallerForAccessor.isBound() ? new CallerImpl.FieldGetter.BoundJvmStaticInObject(field) : ((CallerImpl.FieldGetter)new CallerImpl.FieldGetter.JvmStaticInObject(field))) : ($this_computeCallerForAccessor.isBound() ? new CallerImpl.FieldSetter.BoundJvmStaticInObject(field, computeCallerForAccessor$isNotNullProperty($this_computeCallerForAccessor)) : ((CallerImpl)new CallerImpl.FieldSetter.JvmStaticInObject(field, computeCallerForAccessor$isNotNullProperty($this_computeCallerForAccessor))))) : ($isGetter ? new CallerImpl.FieldGetter.Static(field) : ((CallerImpl)new CallerImpl.FieldSetter.Static(field, computeCallerForAccessor$isNotNullProperty($this_computeCallerForAccessor)))));
    }
}
