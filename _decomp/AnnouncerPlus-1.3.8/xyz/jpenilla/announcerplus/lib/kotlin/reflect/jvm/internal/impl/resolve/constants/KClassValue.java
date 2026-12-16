// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class KClassValue extends ConstantValue<Value>
{
    @NotNull
    public static final Companion Companion;
    
    public KClassValue(@NotNull final Value value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super(value);
    }
    
    public KClassValue(@NotNull final ClassLiteralValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this(new Value.NormalClass(value));
    }
    
    public KClassValue(@NotNull final ClassId classId, final int arrayDimensions) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        this(new ClassLiteralValue(classId, arrayDimensions));
    }
    
    @NotNull
    @Override
    public KotlinType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(module, "module");
        final TypeAttributes empty = TypeAttributes.Companion.getEmpty();
        final ClassDescriptor kClass = module.getBuiltIns().getKClass();
        Intrinsics.checkNotNullExpressionValue(kClass, "getKClass(...)");
        return KotlinTypeFactory.simpleNotNullType(empty, kClass, CollectionsKt__CollectionsJVMKt.listOf(new TypeProjectionImpl(this.getArgumentType(module))));
    }
    
    @NotNull
    public final KotlinType getArgumentType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(module, "module");
        final Value value = this.getValue();
        if (value instanceof Value.LocalClass) {
            return ((ConstantValue<Value.LocalClass>)this).getValue().getType();
        }
        if (!(value instanceof Value.NormalClass)) {
            throw new NoWhenBranchMatchedException();
        }
        final ClassLiteralValue value2 = ((ConstantValue<Value.NormalClass>)this).getValue().getValue();
        final ClassId classId = value2.component1();
        final int arrayDimensions = value2.component2();
        final ClassDescriptor classAcrossModuleDependencies = FindClassInModuleKt.findClassAcrossModuleDependencies(module, classId);
        if (classAcrossModuleDependencies == null) {
            return ErrorUtils.createErrorType(ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE, classId.toString(), String.valueOf(arrayDimensions));
        }
        final ClassDescriptor descriptor = classAcrossModuleDependencies;
        Object type = null;
        final SimpleType defaultType = descriptor.getDefaultType();
        Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
        type = TypeUtilsKt.replaceArgumentsWithStarProjections(defaultType);
        for (int i = 0; i < arrayDimensions; ++i) {
            final int it = i;
            final int n = 0;
            type = module.getBuiltIns().getArrayType(Variance.INVARIANT, (KotlinType)type);
        }
        return (KotlinType)type;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public abstract static class Value
    {
        private Value() {
        }
        
        public static final class NormalClass extends Value
        {
            @NotNull
            private final ClassLiteralValue value;
            
            public NormalClass(@NotNull final ClassLiteralValue value) {
                Intrinsics.checkNotNullParameter(value, "value");
                super(null);
                this.value = value;
            }
            
            @NotNull
            public final ClassLiteralValue getValue() {
                return this.value;
            }
            
            @NotNull
            public final ClassId getClassId() {
                return this.value.getClassId();
            }
            
            public final int getArrayDimensions() {
                return this.value.getArrayNestedness();
            }
            
            @NotNull
            @Override
            public String toString() {
                return "NormalClass(value=" + this.value + ')';
            }
            
            @Override
            public int hashCode() {
                return this.value.hashCode();
            }
            
            @Override
            public boolean equals(@Nullable final Object other) {
                return this == other || (other instanceof NormalClass && Intrinsics.areEqual(this.value, ((NormalClass)other).value));
            }
        }
        
        public static final class LocalClass extends Value
        {
            @NotNull
            private final KotlinType type;
            
            public LocalClass(@NotNull final KotlinType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                super(null);
                this.type = type;
            }
            
            @NotNull
            public final KotlinType getType() {
                return this.type;
            }
            
            @NotNull
            @Override
            public String toString() {
                return "LocalClass(type=" + this.type + ')';
            }
            
            @Override
            public int hashCode() {
                return this.type.hashCode();
            }
            
            @Override
            public boolean equals(@Nullable final Object other) {
                return this == other || (other instanceof LocalClass && Intrinsics.areEqual(this.type, ((LocalClass)other).type));
            }
        }
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @Nullable
        public final ConstantValue<?> create(@NotNull final KotlinType argumentType) {
            Intrinsics.checkNotNullParameter(argumentType, "argumentType");
            if (KotlinTypeKt.isError(argumentType)) {
                return null;
            }
            KotlinType type;
            int arrayDimensions;
            for (type = argumentType, arrayDimensions = 0; KotlinBuiltIns.isArray(type); type = CollectionsKt___CollectionsKt.single((List<? extends TypeProjection>)type.getArguments()).getType(), ++arrayDimensions) {}
            final ClassifierDescriptor descriptor = type.getConstructor().getDeclarationDescriptor();
            ConstantValue<?> constantValue;
            if (descriptor instanceof ClassDescriptor) {
                final ClassId classId2 = DescriptorUtilsKt.getClassId(descriptor);
                if (classId2 == null) {
                    return new KClassValue(new Value.LocalClass(argumentType));
                }
                final ClassId classId = classId2;
                constantValue = new KClassValue(classId, arrayDimensions);
            }
            else if (descriptor instanceof TypeParameterDescriptor) {
                final ClassId.Companion companion = ClassId.Companion;
                final FqName safe = StandardNames.FqNames.any.toSafe();
                Intrinsics.checkNotNullExpressionValue(safe, "toSafe(...)");
                constantValue = new KClassValue(companion.topLevel(safe), 0);
            }
            else {
                constantValue = null;
            }
            return constantValue;
        }
    }
}
