// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

public abstract class DescriptorRenderer
{
    @NotNull
    public static final Companion Companion;
    @JvmField
    @NotNull
    public static final DescriptorRenderer WITHOUT_MODIFIERS;
    @JvmField
    @NotNull
    public static final DescriptorRenderer COMPACT_WITH_MODIFIERS;
    @JvmField
    @NotNull
    public static final DescriptorRenderer COMPACT;
    @JvmField
    @NotNull
    public static final DescriptorRenderer COMPACT_WITHOUT_SUPERTYPES;
    @JvmField
    @NotNull
    public static final DescriptorRenderer COMPACT_WITH_SHORT_TYPES;
    @JvmField
    @NotNull
    public static final DescriptorRenderer ONLY_NAMES_WITH_SHORT_TYPES;
    @JvmField
    @NotNull
    public static final DescriptorRenderer FQ_NAMES_IN_TYPES;
    @JvmField
    @NotNull
    public static final DescriptorRenderer FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS;
    @JvmField
    @NotNull
    public static final DescriptorRenderer SHORT_NAMES_IN_TYPES;
    @JvmField
    @NotNull
    public static final DescriptorRenderer DEBUG_TEXT;
    @JvmField
    @NotNull
    public static final DescriptorRenderer HTML;
    
    @NotNull
    public final DescriptorRenderer withOptions(@NotNull final Function1<? super DescriptorRendererOptions, Unit> changeOptions) {
        Intrinsics.checkNotNullParameter(changeOptions, "changeOptions");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        final DescriptorRendererOptionsImpl options = ((DescriptorRendererImpl)this).getOptions().copy();
        changeOptions.invoke(options);
        options.lock();
        return new DescriptorRendererImpl(options);
    }
    
    @NotNull
    public abstract String renderType(@NotNull final KotlinType p0);
    
    @NotNull
    public abstract String renderFlexibleType(@NotNull final String p0, @NotNull final String p1, @NotNull final KotlinBuiltIns p2);
    
    @NotNull
    public abstract String renderTypeProjection(@NotNull final TypeProjection p0);
    
    @NotNull
    public abstract String renderAnnotation(@NotNull final AnnotationDescriptor p0, @Nullable final AnnotationUseSiteTarget p1);
    
    @NotNull
    public abstract String render(@NotNull final DeclarationDescriptor p0);
    
    @NotNull
    public abstract String renderName(@NotNull final Name p0, final boolean p1);
    
    @NotNull
    public abstract String renderFqName(@NotNull final FqNameUnsafe p0);
    
    private static final Unit WITHOUT_MODIFIERS$lambda$0(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setModifiers(SetsKt__SetsKt.emptySet());
        return Unit.INSTANCE;
    }
    
    private static final Unit COMPACT_WITH_MODIFIERS$lambda$1(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setWithDefinedIn(false);
        return Unit.INSTANCE;
    }
    
    private static final Unit COMPACT$lambda$2(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setWithDefinedIn(false);
        $this$withOptions.setModifiers(SetsKt__SetsKt.emptySet());
        return Unit.INSTANCE;
    }
    
    private static final Unit COMPACT_WITHOUT_SUPERTYPES$lambda$3(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setWithDefinedIn(false);
        $this$withOptions.setModifiers(SetsKt__SetsKt.emptySet());
        $this$withOptions.setWithoutSuperTypes(true);
        return Unit.INSTANCE;
    }
    
    private static final Unit COMPACT_WITH_SHORT_TYPES$lambda$4(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setModifiers(SetsKt__SetsKt.emptySet());
        $this$withOptions.setClassifierNamePolicy(ClassifierNamePolicy.SHORT.INSTANCE);
        $this$withOptions.setParameterNameRenderingPolicy(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
        return Unit.INSTANCE;
    }
    
    private static final Unit ONLY_NAMES_WITH_SHORT_TYPES$lambda$5(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setWithDefinedIn(false);
        $this$withOptions.setModifiers(SetsKt__SetsKt.emptySet());
        $this$withOptions.setClassifierNamePolicy(ClassifierNamePolicy.SHORT.INSTANCE);
        $this$withOptions.setWithoutTypeParameters(true);
        $this$withOptions.setParameterNameRenderingPolicy(ParameterNameRenderingPolicy.NONE);
        $this$withOptions.setReceiverAfterName(true);
        $this$withOptions.setRenderCompanionObjectName(true);
        $this$withOptions.setWithoutSuperTypes(true);
        $this$withOptions.setStartFromName(true);
        return Unit.INSTANCE;
    }
    
    private static final Unit FQ_NAMES_IN_TYPES$lambda$6(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setModifiers(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS);
        return Unit.INSTANCE;
    }
    
    private static final Unit FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS$lambda$7(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setModifiers(DescriptorRendererModifier.ALL);
        return Unit.INSTANCE;
    }
    
    private static final Unit SHORT_NAMES_IN_TYPES$lambda$8(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setClassifierNamePolicy(ClassifierNamePolicy.SHORT.INSTANCE);
        $this$withOptions.setParameterNameRenderingPolicy(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
        return Unit.INSTANCE;
    }
    
    private static final Unit DEBUG_TEXT$lambda$9(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setDebugMode(true);
        $this$withOptions.setClassifierNamePolicy(ClassifierNamePolicy.FULLY_QUALIFIED.INSTANCE);
        $this$withOptions.setModifiers(DescriptorRendererModifier.ALL);
        return Unit.INSTANCE;
    }
    
    private static final Unit HTML$lambda$10(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setTextFormat(RenderingFormat.HTML);
        $this$withOptions.setModifiers(DescriptorRendererModifier.ALL);
        return Unit.INSTANCE;
    }
    
    static {
        Companion = new Companion(null);
        WITHOUT_MODIFIERS = DescriptorRenderer.Companion.withOptions(DescriptorRenderer$$Lambda$0.INSTANCE);
        COMPACT_WITH_MODIFIERS = DescriptorRenderer.Companion.withOptions(DescriptorRenderer$$Lambda$1.INSTANCE);
        COMPACT = DescriptorRenderer.Companion.withOptions(DescriptorRenderer$$Lambda$2.INSTANCE);
        COMPACT_WITHOUT_SUPERTYPES = DescriptorRenderer.Companion.withOptions(DescriptorRenderer$$Lambda$3.INSTANCE);
        COMPACT_WITH_SHORT_TYPES = DescriptorRenderer.Companion.withOptions(DescriptorRenderer$$Lambda$4.INSTANCE);
        ONLY_NAMES_WITH_SHORT_TYPES = DescriptorRenderer.Companion.withOptions(DescriptorRenderer$$Lambda$5.INSTANCE);
        FQ_NAMES_IN_TYPES = DescriptorRenderer.Companion.withOptions(DescriptorRenderer$$Lambda$6.INSTANCE);
        FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS = DescriptorRenderer.Companion.withOptions(DescriptorRenderer$$Lambda$7.INSTANCE);
        SHORT_NAMES_IN_TYPES = DescriptorRenderer.Companion.withOptions(DescriptorRenderer$$Lambda$8.INSTANCE);
        DEBUG_TEXT = DescriptorRenderer.Companion.withOptions(DescriptorRenderer$$Lambda$9.INSTANCE);
        HTML = DescriptorRenderer.Companion.withOptions(DescriptorRenderer$$Lambda$10.INSTANCE);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final DescriptorRenderer withOptions(@NotNull final Function1<? super DescriptorRendererOptions, Unit> changeOptions) {
            Intrinsics.checkNotNullParameter(changeOptions, "changeOptions");
            final DescriptorRendererOptionsImpl options = new DescriptorRendererOptionsImpl();
            changeOptions.invoke(options);
            options.lock();
            return new DescriptorRendererImpl(options);
        }
        
        @NotNull
        public final String getClassifierKindPrefix(@NotNull final ClassifierDescriptorWithTypeParameters classifier) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            String s = null;
            if (classifier instanceof TypeAliasDescriptor) {
                s = "typealias";
            }
            else {
                if (!(classifier instanceof ClassDescriptor)) {
                    throw new AssertionError((Object)("Unexpected classifier: " + classifier));
                }
                if (((ClassDescriptor)classifier).isCompanionObject()) {
                    s = "companion object";
                }
                else {
                    s = switch (WhenMappings.$EnumSwitchMapping$0[((ClassDescriptor)classifier).getKind().ordinal()]) {
                        case 1 -> "class";
                        case 2 -> "interface";
                        case 3 -> "enum class";
                        case 4 -> "object";
                        case 5 -> "annotation class";
                        case 6 -> "enum entry";
                        default -> throw new NoWhenBranchMatchedException();
                    };
                }
            }
            return s;
        }
    }
    
    public interface ValueParametersHandler
    {
        void appendBeforeValueParameters(final int p0, @NotNull final StringBuilder p1);
        
        void appendAfterValueParameters(final int p0, @NotNull final StringBuilder p1);
        
        void appendBeforeValueParameter(@NotNull final ValueParameterDescriptor p0, final int p1, final int p2, @NotNull final StringBuilder p3);
        
        void appendAfterValueParameter(@NotNull final ValueParameterDescriptor p0, final int p1, final int p2, @NotNull final StringBuilder p3);
        
        public static final class DEFAULT implements ValueParametersHandler
        {
            @NotNull
            public static final DEFAULT INSTANCE;
            
            private DEFAULT() {
            }
            
            @Override
            public void appendBeforeValueParameters(final int parameterCount, @NotNull final StringBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.append("(");
            }
            
            @Override
            public void appendAfterValueParameters(final int parameterCount, @NotNull final StringBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.append(")");
            }
            
            @Override
            public void appendBeforeValueParameter(@NotNull final ValueParameterDescriptor parameter, final int parameterIndex, final int parameterCount, @NotNull final StringBuilder builder) {
                Intrinsics.checkNotNullParameter(parameter, "parameter");
                Intrinsics.checkNotNullParameter(builder, "builder");
            }
            
            @Override
            public void appendAfterValueParameter(@NotNull final ValueParameterDescriptor parameter, final int parameterIndex, final int parameterCount, @NotNull final StringBuilder builder) {
                Intrinsics.checkNotNullParameter(parameter, "parameter");
                Intrinsics.checkNotNullParameter(builder, "builder");
                if (parameterIndex != parameterCount - 1) {
                    builder.append(", ");
                }
            }
            
            static {
                INSTANCE = new DEFAULT();
            }
        }
    }
}
