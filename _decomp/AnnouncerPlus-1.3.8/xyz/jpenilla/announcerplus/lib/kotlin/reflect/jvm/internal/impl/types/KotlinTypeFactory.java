// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptorKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nKotlinTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypeFactory.kt\norg/jetbrains/kotlin/types/KotlinTypeFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,276:1\n1#2:277\n*E\n" })
public final class KotlinTypeFactory
{
    @NotNull
    public static final KotlinTypeFactory INSTANCE;
    @NotNull
    private static final Function1<KotlinTypeRefiner, SimpleType> EMPTY_REFINED_TYPE_FACTORY;
    
    private KotlinTypeFactory() {
    }
    
    private final MemberScope computeMemberScope(final TypeConstructor constructor, final List<? extends TypeProjection> arguments, final KotlinTypeRefiner kotlinTypeRefiner) {
        final ClassifierDescriptor declarationDescriptor;
        final ClassifierDescriptor descriptor = declarationDescriptor = constructor.getDeclarationDescriptor();
        MemberScope memberScope;
        if (declarationDescriptor instanceof TypeParameterDescriptor) {
            memberScope = descriptor.getDefaultType().getMemberScope();
        }
        else if (declarationDescriptor instanceof ClassDescriptor) {
            KotlinTypeRefiner kotlinTypeRefiner2;
            if ((kotlinTypeRefiner2 = kotlinTypeRefiner) == null) {
                kotlinTypeRefiner2 = DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtilsKt.getModule(descriptor));
            }
            final KotlinTypeRefiner refinerToUse = kotlinTypeRefiner2;
            memberScope = (arguments.isEmpty() ? ModuleAwareClassDescriptorKt.getRefinedUnsubstitutedMemberScopeIfPossible((ClassDescriptor)descriptor, refinerToUse) : ModuleAwareClassDescriptorKt.getRefinedMemberScopeIfPossible((ClassDescriptor)descriptor, TypeConstructorSubstitution.Companion.create(constructor, arguments), refinerToUse));
        }
        else if (declarationDescriptor instanceof TypeAliasDescriptor) {
            memberScope = ErrorUtils.createErrorScope(ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE, true, descriptor.getName().toString());
        }
        else {
            if (constructor instanceof IntersectionTypeConstructor) {
                return ((IntersectionTypeConstructor)constructor).createScopeForKotlinType();
            }
            throw new IllegalStateException("Unsupported classifier: " + descriptor + " for constructor: " + constructor);
        }
        return memberScope;
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final SimpleType simpleType(@NotNull final TypeAttributes attributes, @NotNull final TypeConstructor constructor, @NotNull final List<? extends TypeProjection> arguments, final boolean nullable, @Nullable final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (attributes.isEmpty() && arguments.isEmpty() && !nullable && constructor.getDeclarationDescriptor() != null) {
            final ClassifierDescriptor declarationDescriptor = constructor.getDeclarationDescriptor();
            Intrinsics.checkNotNull(declarationDescriptor);
            final SimpleType defaultType = declarationDescriptor.getDefaultType();
            Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
            return defaultType;
        }
        final KotlinTypeFactory instance = KotlinTypeFactory.INSTANCE;
        return simpleTypeWithNonTrivialMemberScope(attributes, constructor, arguments, nullable, KotlinTypeFactory.INSTANCE.computeMemberScope(constructor, arguments, kotlinTypeRefiner), new KotlinTypeFactory$$Lambda$0(constructor, arguments, attributes, nullable));
    }
    
    public static /* synthetic */ SimpleType simpleType$default(final TypeAttributes attributes, final TypeConstructor constructor, final List arguments, final boolean nullable, KotlinTypeRefiner kotlinTypeRefiner, final int n, final Object o) {
        if ((n & 0x10) != 0x0) {
            kotlinTypeRefiner = null;
        }
        return simpleType(attributes, constructor, arguments, nullable, kotlinTypeRefiner);
    }
    
    @JvmStatic
    @NotNull
    public static final SimpleType computeExpandedType(@NotNull final TypeAliasDescriptor $this$computeExpandedType, @NotNull final List<? extends TypeProjection> arguments) {
        Intrinsics.checkNotNullParameter($this$computeExpandedType, "<this>");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return new TypeAliasExpander(TypeAliasExpansionReportStrategy.DO_NOTHING.INSTANCE, false).expand(TypeAliasExpansion.Companion.create(null, $this$computeExpandedType, arguments), TypeAttributes.Companion.getEmpty());
    }
    
    private final ExpandedTypeOrRefinedConstructor refineConstructor(final TypeConstructor constructor, final KotlinTypeRefiner kotlinTypeRefiner, final List<? extends TypeProjection> arguments) {
        final ClassifierDescriptor declarationDescriptor;
        final ClassifierDescriptor basicDescriptor = declarationDescriptor = constructor.getDeclarationDescriptor();
        if (declarationDescriptor != null) {
            final ClassifierDescriptor it = declarationDescriptor;
            final int n = 0;
            final ClassifierDescriptor refineDescriptor = kotlinTypeRefiner.refineDescriptor(it);
            if (refineDescriptor != null) {
                final ClassifierDescriptor descriptor = refineDescriptor;
                if (descriptor instanceof TypeAliasDescriptor) {
                    return new ExpandedTypeOrRefinedConstructor(computeExpandedType((TypeAliasDescriptor)descriptor, arguments), null);
                }
                final TypeConstructor refine = descriptor.getTypeConstructor().refine(kotlinTypeRefiner);
                Intrinsics.checkNotNullExpressionValue(refine, "refine(...)");
                final TypeConstructor refinedConstructor = refine;
                return new ExpandedTypeOrRefinedConstructor(null, refinedConstructor);
            }
        }
        return null;
    }
    
    @JvmStatic
    @NotNull
    public static final SimpleType simpleTypeWithNonTrivialMemberScope(@NotNull final TypeAttributes attributes, @NotNull final TypeConstructor constructor, @NotNull final List<? extends TypeProjection> arguments, final boolean nullable, @NotNull final MemberScope memberScope) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        final SimpleTypeImpl it = new SimpleTypeImpl(constructor, arguments, nullable, memberScope, new KotlinTypeFactory$$Lambda$1(constructor, arguments, attributes, nullable, memberScope));
        final int n = 0;
        return attributes.isEmpty() ? it : ((SimpleType)new SimpleTypeWithAttributes(it, attributes));
    }
    
    @JvmStatic
    @NotNull
    public static final SimpleType simpleTypeWithNonTrivialMemberScope(@NotNull final TypeAttributes attributes, @NotNull final TypeConstructor constructor, @NotNull final List<? extends TypeProjection> arguments, final boolean nullable, @NotNull final MemberScope memberScope, @NotNull final Function1<? super KotlinTypeRefiner, ? extends SimpleType> refinedTypeFactory) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(refinedTypeFactory, "refinedTypeFactory");
        final SimpleTypeImpl it = new SimpleTypeImpl(constructor, arguments, nullable, memberScope, refinedTypeFactory);
        final int n = 0;
        return attributes.isEmpty() ? it : ((SimpleType)new SimpleTypeWithAttributes(it, attributes));
    }
    
    @JvmStatic
    @NotNull
    public static final SimpleType simpleNotNullType(@NotNull final TypeAttributes attributes, @NotNull final ClassDescriptor descriptor, @NotNull final List<? extends TypeProjection> arguments) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        final KotlinTypeFactory instance = KotlinTypeFactory.INSTANCE;
        final TypeConstructor typeConstructor = descriptor.getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(typeConstructor, "getTypeConstructor(...)");
        return simpleType$default(attributes, typeConstructor, arguments, false, null, 16, null);
    }
    
    @JvmStatic
    @NotNull
    public static final SimpleType simpleType(@NotNull final SimpleType baseType, @NotNull final TypeAttributes annotations, @NotNull final TypeConstructor constructor, @NotNull final List<? extends TypeProjection> arguments, final boolean nullable) {
        Intrinsics.checkNotNullParameter(baseType, "baseType");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        final KotlinTypeFactory instance = KotlinTypeFactory.INSTANCE;
        return simpleType$default(annotations, constructor, arguments, nullable, null, 16, null);
    }
    
    @JvmStatic
    @NotNull
    public static final UnwrappedType flexibleType(@NotNull final SimpleType lowerBound, @NotNull final SimpleType upperBound) {
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        if (Intrinsics.areEqual(lowerBound, upperBound)) {
            return lowerBound;
        }
        return new FlexibleTypeImpl(lowerBound, upperBound);
    }
    
    @JvmStatic
    @NotNull
    public static final SimpleType integerLiteralType(@NotNull final TypeAttributes attributes, @NotNull final IntegerLiteralTypeConstructor constructor, final boolean nullable) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        final KotlinTypeFactory instance = KotlinTypeFactory.INSTANCE;
        return simpleTypeWithNonTrivialMemberScope(attributes, constructor, CollectionsKt__CollectionsKt.emptyList(), nullable, ErrorUtils.createErrorScope(ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final SimpleType simpleType(@NotNull final TypeAttributes attributes, @NotNull final TypeConstructor constructor, @NotNull final List<? extends TypeProjection> arguments, final boolean nullable) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return simpleType$default(attributes, constructor, arguments, nullable, null, 16, null);
    }
    
    private static final SimpleType simpleType$lambda$1(final TypeConstructor $constructor, final List $arguments, final TypeAttributes $attributes, final boolean $nullable, final KotlinTypeRefiner refiner) {
        Intrinsics.checkNotNullParameter($constructor, "$constructor");
        Intrinsics.checkNotNullParameter($arguments, "$arguments");
        Intrinsics.checkNotNullParameter($attributes, "$attributes");
        Intrinsics.checkNotNullParameter(refiner, "refiner");
        final ExpandedTypeOrRefinedConstructor refineConstructor = KotlinTypeFactory.INSTANCE.refineConstructor($constructor, refiner, $arguments);
        if (refineConstructor == null) {
            return null;
        }
        final ExpandedTypeOrRefinedConstructor expandedTypeOrRefinedConstructor = refineConstructor;
        final SimpleType expandedType = expandedTypeOrRefinedConstructor.getExpandedType();
        if (expandedType != null) {
            final SimpleType it = expandedType;
            final int n = 0;
            return it;
        }
        final TypeConstructor refinedConstructor = expandedTypeOrRefinedConstructor.getRefinedConstructor();
        Intrinsics.checkNotNull(refinedConstructor);
        return simpleType($attributes, refinedConstructor, $arguments, $nullable, refiner);
    }
    
    private static final SimpleType simpleTypeWithNonTrivialMemberScope$lambda$4(final TypeConstructor $constructor, final List $arguments, final TypeAttributes $attributes, final boolean $nullable, final MemberScope $memberScope, final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter($constructor, "$constructor");
        Intrinsics.checkNotNullParameter($arguments, "$arguments");
        Intrinsics.checkNotNullParameter($attributes, "$attributes");
        Intrinsics.checkNotNullParameter($memberScope, "$memberScope");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        final ExpandedTypeOrRefinedConstructor refineConstructor = KotlinTypeFactory.INSTANCE.refineConstructor($constructor, kotlinTypeRefiner, $arguments);
        if (refineConstructor == null) {
            return null;
        }
        final ExpandedTypeOrRefinedConstructor expandedTypeOrRefinedConstructor = refineConstructor;
        final SimpleType expandedType = expandedTypeOrRefinedConstructor.getExpandedType();
        if (expandedType != null) {
            final SimpleType it = expandedType;
            final int n = 0;
            return it;
        }
        final TypeConstructor refinedConstructor = expandedTypeOrRefinedConstructor.getRefinedConstructor();
        Intrinsics.checkNotNull(refinedConstructor);
        return simpleTypeWithNonTrivialMemberScope($attributes, refinedConstructor, $arguments, $nullable, $memberScope);
    }
    
    static {
        INSTANCE = new KotlinTypeFactory();
        EMPTY_REFINED_TYPE_FACTORY = (Function1)KotlinTypeFactory$EMPTY_REFINED_TYPE_FACTORY.KotlinTypeFactory$EMPTY_REFINED_TYPE_FACTORY$1.INSTANCE;
    }
    
    private static final class ExpandedTypeOrRefinedConstructor
    {
        @Nullable
        private final SimpleType expandedType;
        @Nullable
        private final TypeConstructor refinedConstructor;
        
        public ExpandedTypeOrRefinedConstructor(@Nullable final SimpleType expandedType, @Nullable final TypeConstructor refinedConstructor) {
            this.expandedType = expandedType;
            this.refinedConstructor = refinedConstructor;
        }
        
        @Nullable
        public final SimpleType getExpandedType() {
            return this.expandedType;
        }
        
        @Nullable
        public final TypeConstructor getRefinedConstructor() {
            return this.refinedConstructor;
        }
    }
}
