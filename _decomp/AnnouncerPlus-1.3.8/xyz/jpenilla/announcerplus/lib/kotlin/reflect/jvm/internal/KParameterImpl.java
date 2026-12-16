// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.Caller;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Arrays;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.ranges.IntRange;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.KotlinReflectionNotSupportedError;
import java.lang.reflect.Type;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.lang.annotation.Annotation;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KParameter;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u00014B1\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\"\u001a\u00020#2\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0%\"\u00020#H\u0002¢\u0006\u0002\u0010&J\u0013\u0010/\u001a\u00020,2\b\u00100\u001a\u0004\u0018\u000101H\u0096\u0002J\b\u00102\u001a\u00020\u0005H\u0016J\b\u00103\u001a\u00020\u001fH\u0016R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010'\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010-R\u0014\u0010.\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010-¨\u00065" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KParameterImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter;", "callable", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl;", "index", "", "kind", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KParameter$Kind;", "computeDescriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "<init>", "(Lkotlin/reflect/jvm/internal/KCallableImpl;ILkotlin/reflect/KParameter$Kind;Lkotlin/jvm/functions/Function0;)V", "getCallable", "()Lkotlin/reflect/jvm/internal/KCallableImpl;", "getIndex", "()I", "getKind", "()Lkotlin/reflect/KParameter$Kind;", "descriptor", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", "descriptor$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "annotations$delegate", "name", "", "getName", "()Ljava/lang/String;", "compoundType", "Ljava/lang/reflect/Type;", "types", "", "([Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;", "type", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;", "getType", "()Lkotlin/reflect/KType;", "isOptional", "", "()Z", "isVararg", "equals", "other", "", "hashCode", "toString", "CompoundTypeImpl", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nKParameterImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KParameterImpl.kt\nkotlin/reflect/jvm/internal/KParameterImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,113:1\n1#2:114\n37#3,2:115\n37#3,2:117\n*S KotlinDebug\n*F\n+ 1 KParameterImpl.kt\nkotlin/reflect/jvm/internal/KParameterImpl\n*L\n89#1:115,2\n92#1:117,2\n*E\n" })
public final class KParameterImpl implements KParameter
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final KCallableImpl<?> callable;
    private final int index;
    @NotNull
    private final Kind kind;
    @NotNull
    private final ReflectProperties.LazySoftVal descriptor$delegate;
    @NotNull
    private final ReflectProperties.LazySoftVal annotations$delegate;
    
    public KParameterImpl(@NotNull final KCallableImpl<?> callable, final int index, @NotNull final Kind kind, @NotNull final Function0<? extends ParameterDescriptor> computeDescriptor) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(computeDescriptor, "computeDescriptor");
        this.callable = callable;
        this.index = index;
        this.kind = kind;
        this.descriptor$delegate = ReflectProperties.lazySoft((Function0<Object>)computeDescriptor);
        this.annotations$delegate = ReflectProperties.lazySoft((Function0<Object>)new KParameterImpl$$Lambda$0(this));
    }
    
    @NotNull
    public final KCallableImpl<?> getCallable() {
        return this.callable;
    }
    
    @Override
    public int getIndex() {
        return this.index;
    }
    
    @NotNull
    @Override
    public Kind getKind() {
        return this.kind;
    }
    
    private final ParameterDescriptor getDescriptor() {
        final Object value = this.descriptor$delegate.getValue(this, KParameterImpl.$$delegatedProperties[0]);
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ParameterDescriptor)value;
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        final Object value = this.annotations$delegate.getValue(this, KParameterImpl.$$delegatedProperties[1]);
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (List<Annotation>)value;
    }
    
    @Nullable
    @Override
    public String getName() {
        final ParameterDescriptor descriptor = this.getDescriptor();
        final ValueParameterDescriptor valueParameterDescriptor = (descriptor instanceof ValueParameterDescriptor) ? ((ValueParameterDescriptor)descriptor) : null;
        if (valueParameterDescriptor == null) {
            return null;
        }
        final ValueParameterDescriptor valueParameter = valueParameterDescriptor;
        if (valueParameter.getContainingDeclaration().hasSynthesizedParameterNames()) {
            return null;
        }
        final Name name2 = valueParameter.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        final Name name = name2;
        return name.isSpecial() ? null : name.asString();
    }
    
    private final Type compoundType(final Type... types) {
        return switch (types.length) {
            case 0 -> throw new KotlinReflectionNotSupportedError("Expected at least 1 type for compound type");
            case 1 -> ArraysKt___ArraysKt.single(types);
            default -> new CompoundTypeImpl(types);
        };
    }
    
    @NotNull
    @Override
    public KType getType() {
        final KotlinType type = this.getDescriptor().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return new KTypeImpl(type, new KParameterImpl$$Lambda$1(this));
    }
    
    @Override
    public boolean isOptional() {
        final ParameterDescriptor descriptor = this.getDescriptor();
        final ValueParameterDescriptor $this$declaresOrInheritsDefaultValue = (descriptor instanceof ValueParameterDescriptor) ? ((ValueParameterDescriptor)descriptor) : null;
        return $this$declaresOrInheritsDefaultValue != null && DescriptorUtilsKt.declaresOrInheritsDefaultValue($this$declaresOrInheritsDefaultValue);
    }
    
    @Override
    public boolean isVararg() {
        final ParameterDescriptor it = this.getDescriptor();
        final int n = 0;
        return it instanceof ValueParameterDescriptor && ((ValueParameterDescriptor)it).getVarargElementType() != null;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof KParameterImpl && Intrinsics.areEqual(this.callable, ((KParameterImpl)other).callable) && this.getIndex() == ((KParameterImpl)other).getIndex();
    }
    
    @Override
    public int hashCode() {
        return this.callable.hashCode() * 31 + Integer.hashCode(this.getIndex());
    }
    
    @NotNull
    @Override
    public String toString() {
        return ReflectionObjectRenderer.INSTANCE.renderParameter(this);
    }
    
    private static final List annotations_delegate$lambda$0(final KParameterImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return UtilKt.computeAnnotations(this$0.getDescriptor());
    }
    
    private static final Type _get_type_$lambda$1(final KParameterImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final ParameterDescriptor descriptor = this$0.getDescriptor();
        Type type;
        if (descriptor instanceof ReceiverParameterDescriptor && Intrinsics.areEqual(UtilKt.getInstanceReceiverParameter(this$0.callable.getDescriptor()), descriptor) && this$0.callable.getDescriptor().getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            final DeclarationDescriptor containingDeclaration = this$0.callable.getDescriptor().getContainingDeclaration();
            Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            final Class<?> javaClass = UtilKt.toJavaClass((ClassDescriptor)containingDeclaration);
            if (javaClass == null) {
                throw new KotlinReflectionInternalError("Cannot determine receiver Java type of inherited declaration: " + descriptor);
            }
            type = javaClass;
        }
        else {
            final Caller caller = this$0.callable.getCaller();
            if (caller instanceof ValueClassAwareCaller) {
                List<Object> list;
                if (this$0.callable.isBound()) {
                    final IntRange slice = ((ValueClassAwareCaller)caller).getRealSlicesOfParameters(this$0.getIndex() + 1);
                    final int offset = ((ValueClassAwareCaller)caller).getRealSlicesOfParameters(0).getLast() + 1;
                    list = CollectionsKt___CollectionsKt.slice((List<?>)((ValueClassAwareCaller)caller).getParameterTypes(), new IntRange(slice.getFirst() - offset, slice.getLast() - offset));
                }
                else {
                    final IntRange slice = ((ValueClassAwareCaller)caller).getRealSlicesOfParameters(this$0.getIndex());
                    list = CollectionsKt___CollectionsKt.slice((List<?>)((ValueClassAwareCaller)caller).getParameterTypes(), slice);
                }
                final List parameterTypes = list;
                final Collection $this$toTypedArray$iv = parameterTypes;
                final int $i$f$toTypedArray = 0;
                final Collection thisCollection$iv = $this$toTypedArray$iv;
                final Type[] original = thisCollection$iv.toArray(new Type[0]);
                type = this$0.compoundType((Type[])Arrays.copyOf(original, original.length));
            }
            else if (caller instanceof ValueClassAwareCaller.MultiFieldValueClassPrimaryConstructorCaller) {
                final Collection $this$toTypedArray$iv2 = ((ValueClassAwareCaller.MultiFieldValueClassPrimaryConstructorCaller)caller).getOriginalParametersGroups().get(this$0.getIndex());
                final int $i$f$toTypedArray2 = 0;
                final Collection thisCollection$iv2 = $this$toTypedArray$iv2;
                final Class[] original2 = thisCollection$iv2.toArray(new Class[0]);
                type = this$0.compoundType((Type[])Arrays.copyOf(original2, original2.length));
            }
            else {
                type = (Type)caller.getParameterTypes().get(this$0.getIndex());
            }
        }
        return type;
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KParameterImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KParameterImpl.class), "annotations", "getAnnotations()Ljava/util/List;")) };
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016R\u001b\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KParameterImpl$CompoundTypeImpl;", "Ljava/lang/reflect/Type;", "types", "", "<init>", "([Ljava/lang/reflect/Type;)V", "getTypes", "()[Ljava/lang/reflect/Type;", "[Ljava/lang/reflect/Type;", "hashCode", "", "getTypeName", "", "equals", "", "other", "", "toString", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    private static final class CompoundTypeImpl implements Type
    {
        @NotNull
        private final Type[] types;
        private final int hashCode;
        
        public CompoundTypeImpl(@NotNull final Type[] types) {
            Intrinsics.checkNotNullParameter(types, "types");
            this.types = types;
            this.hashCode = Arrays.hashCode(this.types);
        }
        
        @NotNull
        @Override
        public String getTypeName() {
            return ArraysKt___ArraysKt.joinToString$default(this.types, ", ", "[", "]", 0, null, null, 56, null);
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return other instanceof CompoundTypeImpl && Arrays.equals(this.types, ((CompoundTypeImpl)other).types);
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
        
        @NotNull
        @Override
        public String toString() {
            return this.getTypeName();
        }
    }
}
