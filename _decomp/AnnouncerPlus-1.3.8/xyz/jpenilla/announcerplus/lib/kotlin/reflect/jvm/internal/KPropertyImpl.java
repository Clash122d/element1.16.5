// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KMutableProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KFunction;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.DescriptorsJvmAbiUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.Caller;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.full.IllegalPropertyDelegateAccessException;
import java.lang.reflect.Type;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.KCallablesJvm;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KCallable;
import java.lang.reflect.AccessibleObject;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import java.lang.reflect.Member;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.CallableReference;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.lang.reflect.Field;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\b \u0018\u0000 C*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0004@ABCB5\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eB+\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u0010B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0012J\n\u0010#\u001a\u0004\u0018\u00010$H\u0004J(\u0010%\u001a\u0004\u0018\u00010\f2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\fH\u0004J\u0013\u0010;\u001a\u00020\u001b2\b\u0010<\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020\u0007H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010 \u001a\u0004\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0018\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000*X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001c\u0010-\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\n0\n0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0018\u00102\u001a\u0006\u0012\u0002\b\u0003038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u001a\u00106\u001a\b\u0012\u0002\b\u0003\u0018\u0001038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00105R\u0014\u00108\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u001cR\u0014\u00109\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u001cR\u0014\u0010:\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u001c¨\u0006D" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPropertyImpl;", "V", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty;", "container", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "name", "", "signature", "descriptorInitialValue", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "rawBoundReceiver", "", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Ljava/lang/Object;)V", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "descriptor", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "getName", "()Ljava/lang/String;", "getSignature", "getBoundReceiver", "()Ljava/lang/Object;", "isBound", "", "()Z", "_javaField", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "Ljava/lang/reflect/Field;", "javaField", "getJavaField", "()Ljava/lang/reflect/Field;", "computeDelegateSource", "Ljava/lang/reflect/Member;", "getDelegateImpl", "fieldOrMethod", "receiver1", "receiver2", "getter", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPropertyImpl$Getter;", "getGetter", "()Lkotlin/reflect/jvm/internal/KPropertyImpl$Getter;", "_descriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "caller", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "defaultCaller", "getDefaultCaller", "isLateinit", "isConst", "isSuspend", "equals", "other", "hashCode", "", "toString", "Accessor", "Getter", "Setter", "Companion", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nKPropertyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPropertyImpl.kt\nkotlin/reflect/jvm/internal/KPropertyImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n" })
public abstract class KPropertyImpl<V> extends KCallableImpl<V> implements KProperty<V>
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final KDeclarationContainerImpl container;
    @NotNull
    private final String name;
    @NotNull
    private final String signature;
    @Nullable
    private final Object rawBoundReceiver;
    @NotNull
    private final Lazy<Field> _javaField;
    @NotNull
    private final ReflectProperties.LazySoftVal<PropertyDescriptor> _descriptor;
    @NotNull
    private static final Object EXTENSION_PROPERTY_DELEGATE;
    
    private KPropertyImpl(final KDeclarationContainerImpl container, final String name, final String signature, final PropertyDescriptor descriptorInitialValue, final Object rawBoundReceiver) {
        this.container = container;
        this.name = name;
        this.signature = signature;
        this.rawBoundReceiver = rawBoundReceiver;
        this._javaField = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<? extends Field>)new KPropertyImpl$$Lambda$0(this));
        final ReflectProperties.LazySoftVal<PropertyDescriptor> lazySoft = ReflectProperties.lazySoft(descriptorInitialValue, new KPropertyImpl$$Lambda$1(this));
        Intrinsics.checkNotNullExpressionValue(lazySoft, "lazySoft(...)");
        this._descriptor = lazySoft;
    }
    
    @NotNull
    @Override
    public KDeclarationContainerImpl getContainer() {
        return this.container;
    }
    
    @NotNull
    @Override
    public String getName() {
        return this.name;
    }
    
    @NotNull
    public final String getSignature() {
        return this.signature;
    }
    
    public KPropertyImpl(@NotNull final KDeclarationContainerImpl container, @NotNull final String name, @NotNull final String signature, @Nullable final Object boundReceiver) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this(container, name, signature, null, boundReceiver);
    }
    
    public KPropertyImpl(@NotNull final KDeclarationContainerImpl container, @NotNull final PropertyDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final String string = descriptor.getName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        this(container, string, RuntimeTypeMapper.INSTANCE.mapPropertySignature(descriptor).asString(), descriptor, CallableReference.NO_RECEIVER);
    }
    
    @Nullable
    public final Object getBoundReceiver() {
        return ValueClassAwareCallerKt.coerceToExpectedReceiverType(this.rawBoundReceiver, this.getDescriptor());
    }
    
    @Override
    public boolean isBound() {
        return this.rawBoundReceiver != CallableReference.NO_RECEIVER;
    }
    
    @Nullable
    public final Field getJavaField() {
        return this._javaField.getValue();
    }
    
    @Nullable
    protected final Member computeDelegateSource() {
        if (!this.getDescriptor().isDelegated()) {
            return null;
        }
        final JvmPropertySignature jvmSignature = RuntimeTypeMapper.INSTANCE.mapPropertySignature(this.getDescriptor());
        if (!(jvmSignature instanceof JvmPropertySignature.KotlinProperty) || !((JvmPropertySignature.KotlinProperty)jvmSignature).getSignature().hasDelegateMethod()) {
            return this.getJavaField();
        }
        final JvmProtoBuf.JvmMethodSignature method = ((JvmPropertySignature.KotlinProperty)jvmSignature).getSignature().getDelegateMethod();
        if (!method.hasName() || !method.hasDesc()) {
            return null;
        }
        final String name = ((JvmPropertySignature.KotlinProperty)jvmSignature).getNameResolver().getString(method.getName());
        final String desc = ((JvmPropertySignature.KotlinProperty)jvmSignature).getNameResolver().getString(method.getDesc());
        return this.getContainer().findMethodBySignature(name, desc);
    }
    
    @Nullable
    protected final Object getDelegateImpl(@Nullable final Member fieldOrMethod, @Nullable final Object receiver1, @Nullable final Object receiver2) {
        Object o2;
        try {
            if ((receiver1 == KPropertyImpl.EXTENSION_PROPERTY_DELEGATE || receiver2 == KPropertyImpl.EXTENSION_PROPERTY_DELEGATE) && this.getDescriptor().getExtensionReceiverParameter() == null) {
                throw new RuntimeException(new StringBuilder().append('\'').append(this).append("' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead").toString());
            }
            final Object it = this.isBound() ? this.getBoundReceiver() : receiver1;
            final int n = 0;
            final Object realReceiver1 = (it != KPropertyImpl.EXTENSION_PROPERTY_DELEGATE) ? it : null;
            final Object it2 = this.isBound() ? receiver1 : receiver2;
            final int n2 = 0;
            final Object realReceiver2 = (it2 != KPropertyImpl.EXTENSION_PROPERTY_DELEGATE) ? it2 : null;
            final AccessibleObject accessibleObject = (fieldOrMethod instanceof AccessibleObject) ? fieldOrMethod : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(KCallablesJvm.isAccessible(this));
            }
            Object o;
            if (fieldOrMethod == null) {
                o = null;
            }
            else if (fieldOrMethod instanceof Field) {
                o = ((Field)fieldOrMethod).get(realReceiver1);
            }
            else {
                if (!(fieldOrMethod instanceof Method)) {
                    throw new AssertionError((Object)("delegate field/method " + fieldOrMethod + " neither field nor method"));
                }
                o = switch (((Method)fieldOrMethod).getParameterTypes().length) {
                    case 0 -> ((Method)fieldOrMethod).invoke(null, new Object[0]);
                    case 1 -> {
                        final Method method = (Method)fieldOrMethod;
                        final Object obj = null;
                        final Object[] args = { null };
                        final int n3 = 0;
                        Object defaultPrimitiveValue;
                        if ((defaultPrimitiveValue = realReceiver1) == null) {
                            final Class<?> value = ((Method)fieldOrMethod).getParameterTypes()[0];
                            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
                            defaultPrimitiveValue = UtilKt.defaultPrimitiveValue(value);
                        }
                        args[n3] = defaultPrimitiveValue;
                        yield method.invoke(obj, args);
                    }
                    case 2 -> {
                        final Method method2 = (Method)fieldOrMethod;
                        final Object obj2 = null;
                        final Object[] args2 = { realReceiver1, null };
                        final int n4 = 1;
                        Object defaultPrimitiveValue2;
                        if ((defaultPrimitiveValue2 = realReceiver2) == null) {
                            final Class<?> value2 = ((Method)fieldOrMethod).getParameterTypes()[1];
                            Intrinsics.checkNotNullExpressionValue(value2, "get(...)");
                            defaultPrimitiveValue2 = UtilKt.defaultPrimitiveValue(value2);
                        }
                        args2[n4] = defaultPrimitiveValue2;
                        yield method2.invoke(obj2, args2);
                    }
                    default -> throw new AssertionError((Object)("delegate method " + fieldOrMethod + " should take 0, 1, or 2 parameters"));
                };
            }
            o2 = o;
        }
        catch (final IllegalAccessException e) {
            throw new IllegalPropertyDelegateAccessException(e);
        }
        return o2;
    }
    
    @NotNull
    @Override
    public abstract Getter<V> getGetter();
    
    @NotNull
    @Override
    public PropertyDescriptor getDescriptor() {
        final PropertyDescriptor invoke = this._descriptor.invoke();
        Intrinsics.checkNotNullExpressionValue(invoke, "invoke(...)");
        return invoke;
    }
    
    @NotNull
    @Override
    public Caller<?> getCaller() {
        return this.getGetter().getCaller();
    }
    
    @Nullable
    @Override
    public Caller<?> getDefaultCaller() {
        return this.getGetter().getDefaultCaller();
    }
    
    @Override
    public boolean isLateinit() {
        return this.getDescriptor().isLateInit();
    }
    
    @Override
    public boolean isConst() {
        return this.getDescriptor().isConst();
    }
    
    @Override
    public boolean isSuspend() {
        return false;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final KPropertyImpl<?> kPropertyImpl = UtilKt.asKPropertyImpl(other);
        if (kPropertyImpl == null) {
            return false;
        }
        final KPropertyImpl that = kPropertyImpl;
        return Intrinsics.areEqual(this.getContainer(), that.getContainer()) && Intrinsics.areEqual(this.getName(), that.getName()) && Intrinsics.areEqual(this.signature, that.signature) && Intrinsics.areEqual(this.rawBoundReceiver, that.rawBoundReceiver);
    }
    
    @Override
    public int hashCode() {
        return (this.getContainer().hashCode() * 31 + this.getName().hashCode()) * 31 + this.signature.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return ReflectionObjectRenderer.INSTANCE.renderProperty(this.getDescriptor());
    }
    
    private static final Field _javaField$lambda$2(final KPropertyImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final JvmPropertySignature jvmSignature = RuntimeTypeMapper.INSTANCE.mapPropertySignature(this$0.getDescriptor());
        Field field2;
        if (jvmSignature instanceof JvmPropertySignature.KotlinProperty) {
            final PropertyDescriptor descriptor = ((JvmPropertySignature.KotlinProperty)jvmSignature).getDescriptor();
            final JvmMemberSignature.Field jvmFieldSignature$default = JvmProtoBufUtil.getJvmFieldSignature$default(JvmProtoBufUtil.INSTANCE, ((JvmPropertySignature.KotlinProperty)jvmSignature).getProto(), ((JvmPropertySignature.KotlinProperty)jvmSignature).getNameResolver(), ((JvmPropertySignature.KotlinProperty)jvmSignature).getTypeTable(), false, 8, null);
            if (jvmFieldSignature$default != null) {
                final JvmMemberSignature.Field it = jvmFieldSignature$default;
                final int n = 0;
                Class<?> enclosingClass;
                if (DescriptorsJvmAbiUtil.isPropertyWithBackingFieldInOuterClass(descriptor) || JvmProtoBufUtil.isMovedFromInterfaceCompanion(((JvmPropertySignature.KotlinProperty)jvmSignature).getProto())) {
                    enclosingClass = this$0.getContainer().getJClass().getEnclosingClass();
                }
                else {
                    final DeclarationDescriptor containingDeclaration = descriptor.getContainingDeclaration();
                    final int n2 = 0;
                    enclosingClass = ((containingDeclaration instanceof ClassDescriptor) ? UtilKt.toJavaClass((ClassDescriptor)containingDeclaration) : this$0.getContainer().getJClass());
                }
                final Class owner = enclosingClass;
                Field field;
                try {
                    final Class clazz = owner;
                    field = ((clazz != null) ? clazz.getDeclaredField(it.getName()) : null);
                }
                catch (final NoSuchFieldException e) {
                    field = null;
                }
                field2 = field;
            }
            else {
                field2 = null;
            }
        }
        else if (jvmSignature instanceof JvmPropertySignature.JavaField) {
            field2 = ((JvmPropertySignature.JavaField)jvmSignature).getField();
        }
        else if (jvmSignature instanceof JvmPropertySignature.JavaMethodProperty) {
            field2 = null;
        }
        else {
            if (!(jvmSignature instanceof JvmPropertySignature.MappedKotlinProperty)) {
                throw new NoWhenBranchMatchedException();
            }
            field2 = null;
        }
        return field2;
    }
    
    private static final PropertyDescriptor _descriptor$lambda$5(final KPropertyImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.getContainer().findPropertyDescriptor(this$0.getName(), this$0.signature);
    }
    
    public static final /* synthetic */ Object access$getEXTENSION_PROPERTY_DELEGATE$cp() {
        return KPropertyImpl.EXTENSION_PROPERTY_DELEGATE;
    }
    
    static {
        Companion = new Companion(null);
        EXTENSION_PROPERTY_DELEGATE = new Object();
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u0001*\u0006\b\u0002\u0010\u0002 \u00012\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001a¨\u0006 " }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "PropertyType", "ReturnType", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty$Accessor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;", "<init>", "()V", "property", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPropertyImpl;", "getProperty", "()Lkotlin/reflect/jvm/internal/KPropertyImpl;", "descriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyAccessorDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyAccessorDescriptor;", "container", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "defaultCaller", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "getDefaultCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "isBound", "", "()Z", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public abstract static class Accessor<PropertyType, ReturnType> extends KCallableImpl<ReturnType> implements KFunction<ReturnType>, KProperty.Accessor<PropertyType>
    {
        @NotNull
        @Override
        public abstract KPropertyImpl<PropertyType> getProperty();
        
        @NotNull
        @Override
        public abstract PropertyAccessorDescriptor getDescriptor();
        
        @NotNull
        @Override
        public KDeclarationContainerImpl getContainer() {
            return this.getProperty().getContainer();
        }
        
        @Nullable
        @Override
        public Caller<?> getDefaultCaller() {
            return null;
        }
        
        @Override
        public boolean isBound() {
            return this.getProperty().isBound();
        }
        
        @Override
        public boolean isInline() {
            return this.getDescriptor().isInline();
        }
        
        @Override
        public boolean isExternal() {
            return this.getDescriptor().isExternal();
        }
        
        @Override
        public boolean isOperator() {
            return this.getDescriptor().isOperator();
        }
        
        @Override
        public boolean isInfix() {
            return this.getDescriptor().isInfix();
        }
        
        @Override
        public boolean isSuspend() {
            return this.getDescriptor().isSuspend();
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001f\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPropertyImpl$Getter;", "V", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty$Getter;", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "descriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyGetterDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", "descriptor$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "caller", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "toString", "equals", "", "other", "", "hashCode", "", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public abstract static class Getter<V> extends KPropertyImpl.Accessor<V, V> implements KProperty.Getter<V>
    {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
        @NotNull
        private final ReflectProperties.LazySoftVal descriptor$delegate;
        @NotNull
        private final Lazy caller$delegate;
        
        public Getter() {
            this.descriptor$delegate = ReflectProperties.lazySoft((Function0<Object>)new KPropertyImpl$Getter$$Lambda$0(this));
            this.caller$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new KPropertyImpl$Getter$$Lambda$1(this));
        }
        
        @NotNull
        @Override
        public String getName() {
            return "<get-" + this.getProperty().getName() + '>';
        }
        
        @NotNull
        @Override
        public PropertyGetterDescriptor getDescriptor() {
            final Object value = this.descriptor$delegate.getValue(this, Getter.$$delegatedProperties[0]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (PropertyGetterDescriptor)value;
        }
        
        @NotNull
        @Override
        public Caller<?> getCaller() {
            return this.caller$delegate.getValue();
        }
        
        @NotNull
        @Override
        public String toString() {
            return "getter of " + this.getProperty();
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return other instanceof Getter && Intrinsics.areEqual(this.getProperty(), ((Getter)other).getProperty());
        }
        
        @Override
        public int hashCode() {
            return this.getProperty().hashCode();
        }
        
        private static final PropertyGetterDescriptor descriptor_delegate$lambda$0(final Getter this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            PropertyGetterDescriptor getter;
            if ((getter = this$0.getProperty().getDescriptor().getGetter()) == null) {
                final PropertyGetterDescriptorImpl defaultGetter = DescriptorFactory.createDefaultGetter(this$0.getProperty().getDescriptor(), Annotations.Companion.getEMPTY());
                Intrinsics.checkNotNullExpressionValue(defaultGetter, "createDefaultGetter(...)");
                getter = defaultGetter;
            }
            return getter;
        }
        
        private static final Caller caller_delegate$lambda$1(final Getter this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return KPropertyImplKt.access$computeCallerForAccessor(this$0, true);
        }
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Getter.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;")) };
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0017\u001a\u00020\bH\u0016J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00128VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPropertyImpl$Setter;", "V", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KMutableProperty$Setter;", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "descriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertySetterDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", "descriptor$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "caller", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "toString", "equals", "", "other", "", "hashCode", "", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public abstract static class Setter<V> extends KPropertyImpl.Accessor<V, Unit> implements KMutableProperty.Setter<V>
    {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
        @NotNull
        private final ReflectProperties.LazySoftVal descriptor$delegate;
        @NotNull
        private final Lazy caller$delegate;
        
        public Setter() {
            this.descriptor$delegate = ReflectProperties.lazySoft((Function0<Object>)new KPropertyImpl$Setter$$Lambda$0(this));
            this.caller$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new KPropertyImpl$Setter$$Lambda$1(this));
        }
        
        @NotNull
        @Override
        public String getName() {
            return "<set-" + this.getProperty().getName() + '>';
        }
        
        @NotNull
        @Override
        public PropertySetterDescriptor getDescriptor() {
            final Object value = this.descriptor$delegate.getValue(this, Setter.$$delegatedProperties[0]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (PropertySetterDescriptor)value;
        }
        
        @NotNull
        @Override
        public Caller<?> getCaller() {
            return this.caller$delegate.getValue();
        }
        
        @NotNull
        @Override
        public String toString() {
            return "setter of " + this.getProperty();
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return other instanceof Setter && Intrinsics.areEqual(this.getProperty(), ((Setter)other).getProperty());
        }
        
        @Override
        public int hashCode() {
            return this.getProperty().hashCode();
        }
        
        private static final PropertySetterDescriptor descriptor_delegate$lambda$0(final Setter this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            PropertySetterDescriptor setter;
            if ((setter = this$0.getProperty().getDescriptor().getSetter()) == null) {
                final PropertySetterDescriptorImpl defaultSetter = DescriptorFactory.createDefaultSetter(this$0.getProperty().getDescriptor(), Annotations.Companion.getEMPTY(), Annotations.Companion.getEMPTY());
                Intrinsics.checkNotNullExpressionValue(defaultSetter, "createDefaultSetter(...)");
                setter = defaultSetter;
            }
            return setter;
        }
        
        private static final Caller caller_delegate$lambda$1(final Setter this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return KPropertyImplKt.access$computeCallerForAccessor(this$0, false);
        }
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Setter.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;")) };
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPropertyImpl$Companion;", "", "<init>", "()V", "EXTENSION_PROPERTY_DELEGATE", "getEXTENSION_PROPERTY_DELEGATE", "()Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Object getEXTENSION_PROPERTY_DELEGATE() {
            return KPropertyImpl.access$getEXTENSION_PROPERTY_DELEGATE$cp();
        }
    }
}
