// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PossiblyInnerType;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.Unit;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.WrappedType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.AbbreviatedType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nDescriptorRendererImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorRendererImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1225:1\n152#1,10:1226\n152#1,10:1236\n2632#2,3:1246\n774#2:1249\n865#2,2:1250\n1557#2:1252\n1628#2,3:1253\n774#2:1256\n865#2,2:1257\n1557#2:1259\n1628#2,3:1260\n1557#2:1263\n1628#2,3:1264\n1611#2,9:1268\n1863#2:1277\n1864#2:1279\n1620#2:1280\n2632#2,3:1281\n2632#2,3:1284\n774#2:1287\n865#2,2:1288\n1628#2,3:1290\n1#3:1267\n1#3:1278\n*S KotlinDebug\n*F\n+ 1 DescriptorRendererImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererImpl\n*L\n138#1:1226,10\n145#1:1236,10\n200#1:1246,3\n501#1:1249\n501#1:1250,2\n502#1:1252\n502#1:1253,3\n504#1:1256\n504#1:1257,2\n504#1:1259\n504#1:1260,3\n506#1:1263\n506#1:1264,3\n515#1:1268,9\n515#1:1277\n515#1:1279\n515#1:1280\n606#1:1281,3\n608#1:1284,3\n824#1:1287\n824#1:1288,2\n847#1:1290,3\n515#1:1278\n*E\n" })
public final class DescriptorRendererImpl extends DescriptorRenderer implements DescriptorRendererOptions
{
    @NotNull
    private final DescriptorRendererOptionsImpl options;
    @NotNull
    private final Lazy functionTypeAnnotationsRenderer$delegate;
    
    public DescriptorRendererImpl(@NotNull final DescriptorRendererOptionsImpl options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        final boolean locked = this.options.isLocked();
        if (_Assertions.ENABLED && !locked) {
            throw new AssertionError((Object)"Assertion failed");
        }
        this.functionTypeAnnotationsRenderer$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new DescriptorRendererImpl$$Lambda$0(this));
    }
    
    @NotNull
    public final DescriptorRendererOptionsImpl getOptions() {
        return this.options;
    }
    
    private final DescriptorRendererImpl getFunctionTypeAnnotationsRenderer() {
        return this.functionTypeAnnotationsRenderer$delegate.getValue();
    }
    
    private final String renderKeyword(final String keyword) {
        return switch (WhenMappings.$EnumSwitchMapping$0[this.getTextFormat().ordinal()]) {
            case 1 -> keyword;
            case 2 -> this.getBoldOnlyForNamesInHtml() ? keyword : ("<b>" + keyword + "</b>");
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    private final String renderError(final String keyword) {
        return switch (WhenMappings.$EnumSwitchMapping$0[this.getTextFormat().ordinal()]) {
            case 1 -> keyword;
            case 2 -> new StringBuilder().append("<font color=red><b>").append(keyword).append("</b></font>").toString();
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    private final String escape(final String string) {
        return this.getTextFormat().escape(string);
    }
    
    private final String lt() {
        return this.escape("<");
    }
    
    private final String gt() {
        return this.escape(">");
    }
    
    private final String arrow() {
        return switch (WhenMappings.$EnumSwitchMapping$0[this.getTextFormat().ordinal()]) {
            case 1 -> this.escape("->");
            case 2 -> "&rarr;";
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @NotNull
    public String renderMessage(@NotNull final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return switch (WhenMappings.$EnumSwitchMapping$0[this.getTextFormat().ordinal()]) {
            case 1 -> message;
            case 2 -> new StringBuilder().append("<i>").append(message).append("</i>").toString();
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @NotNull
    @Override
    public String renderName(@NotNull final Name name, final boolean rootRenderedElement) {
        Intrinsics.checkNotNullParameter(name, "name");
        final String escaped = this.escape(RenderingUtilsKt.render(name));
        return (this.getBoldOnlyForNamesInHtml() && this.getTextFormat() == RenderingFormat.HTML && rootRenderedElement) ? ("<b>" + escaped + "</b>") : escaped;
    }
    
    private final void renderName(final DeclarationDescriptor descriptor, final StringBuilder builder, final boolean rootRenderedElement) {
        final Name name = descriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        builder.append(this.renderName(name, rootRenderedElement));
    }
    
    private final void renderCompanionObjectName(final DeclarationDescriptor descriptor, final StringBuilder builder) {
        if (this.getRenderCompanionObjectName()) {
            if (this.getStartFromName()) {
                builder.append("companion object");
            }
            this.renderSpaceIfNeeded(builder);
            final DeclarationDescriptor containingDeclaration = descriptor.getContainingDeclaration();
            if (containingDeclaration != null) {
                builder.append("of ");
                final Name name = containingDeclaration.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                builder.append(this.renderName(name, false));
            }
        }
        if (this.getVerbose() || !Intrinsics.areEqual(descriptor.getName(), SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT)) {
            if (!this.getStartFromName()) {
                this.renderSpaceIfNeeded(builder);
            }
            final Name name2 = descriptor.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            builder.append(this.renderName(name2, true));
        }
    }
    
    @NotNull
    @Override
    public String renderFqName(@NotNull final FqNameUnsafe fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this.renderFqName(fqName.pathSegments());
    }
    
    private final String renderFqName(final List<Name> pathSegments) {
        return this.escape(RenderingUtilsKt.renderFqName(pathSegments));
    }
    
    @NotNull
    public String renderClassifierName(@NotNull final ClassifierDescriptor klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        return ErrorUtils.isError(klass) ? klass.getTypeConstructor().toString() : this.getClassifierNamePolicy().renderClassifier(klass, this);
    }
    
    @NotNull
    @Override
    public String renderType(@NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        final StringBuilder $this$renderType_u24lambda_u242 = new StringBuilder();
        final int n = 0;
        this.renderNormalizedType($this$renderType_u24lambda_u242, this.getTypeNormalizer().invoke(type));
        return $this$renderType_u24lambda_u242.toString();
    }
    
    private final void renderNormalizedType(final StringBuilder $this$renderNormalizedType, final KotlinType type) {
        final UnwrappedType unwrap = type.unwrap();
        final AbbreviatedType abbreviated = (unwrap instanceof AbbreviatedType) ? ((AbbreviatedType)unwrap) : null;
        if (abbreviated != null) {
            if (this.getRenderTypeExpansions()) {
                this.renderNormalizedTypeAsIs($this$renderNormalizedType, abbreviated.getExpandedType());
                if (this.getRenderAbbreviatedTypeComments()) {
                    this.renderAbbreviatedTypeComment($this$renderNormalizedType, abbreviated);
                }
            }
            else {
                this.renderNormalizedTypeAsIs($this$renderNormalizedType, abbreviated.getAbbreviation());
                if (this.getRenderUnabbreviatedType()) {
                    this.renderExpandedTypeComment($this$renderNormalizedType, abbreviated);
                }
            }
            return;
        }
        this.renderNormalizedTypeAsIs($this$renderNormalizedType, type);
    }
    
    private final void renderAbbreviatedTypeComment(final StringBuilder $this$renderAbbreviatedTypeComment, final AbbreviatedType abbreviated) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3       
        //     2: aload_1         /* $this$renderAbbreviatedTypeComment */
        //     3: astore          $this$renderInBlockComment$iv
        //     5: iconst_0       
        //     6: istore          $i$f$renderInBlockComment
        //     8: aload_3         /* this_$iv */
        //     9: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getTextFormat:()Lkotlin/reflect/jvm/internal/impl/renderer/RenderingFormat;
        //    12: getstatic       kotlin/reflect/jvm/internal/impl/renderer/RenderingFormat.HTML:Lkotlin/reflect/jvm/internal/impl/renderer/RenderingFormat;
        //    15: if_acmpne       27
        //    18: aload           $this$renderInBlockComment$iv
        //    20: ldc_w           "<font color=\"808080\"><i>"
        //    23: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    26: pop            
        //    27: aload           $this$renderInBlockComment$iv
        //    29: ldc_w           " /* "
        //    32: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    35: pop            
        //    36: iconst_0       
        //    37: istore          $i$a$-renderInBlockComment-DescriptorRendererImpl$renderAbbreviatedTypeComment$1
        //    39: aload_1         /* $this$renderAbbreviatedTypeComment */
        //    40: ldc_w           "from: "
        //    43: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    46: pop            
        //    47: aload_0         /* this */
        //    48: aload_1         /* $this$renderAbbreviatedTypeComment */
        //    49: aload_2         /* abbreviated */
        //    50: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbbreviatedType.getAbbreviation:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    53: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    56: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderNormalizedTypeAsIs:(Ljava/lang/StringBuilder;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //    59: nop            
        //    60: nop            
        //    61: aload           $this$renderInBlockComment$iv
        //    63: ldc_w           " */"
        //    66: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    69: pop            
        //    70: aload_3         /* this_$iv */
        //    71: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getTextFormat:()Lkotlin/reflect/jvm/internal/impl/renderer/RenderingFormat;
        //    74: getstatic       kotlin/reflect/jvm/internal/impl/renderer/RenderingFormat.HTML:Lkotlin/reflect/jvm/internal/impl/renderer/RenderingFormat;
        //    77: if_acmpne       89
        //    80: aload           $this$renderInBlockComment$iv
        //    82: ldc_w           "</i></font>"
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: pop            
        //    89: nop            
        //    90: return         
        //    StackMapTable: 00 02 FD 00 1B 07 00 02 07 00 8B FF 00 3D 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void renderExpandedTypeComment(final StringBuilder $this$renderExpandedTypeComment, final AbbreviatedType abbreviated) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3       
        //     2: aload_1         /* $this$renderExpandedTypeComment */
        //     3: astore          $this$renderInBlockComment$iv
        //     5: iconst_0       
        //     6: istore          $i$f$renderInBlockComment
        //     8: aload_3         /* this_$iv */
        //     9: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getTextFormat:()Lkotlin/reflect/jvm/internal/impl/renderer/RenderingFormat;
        //    12: getstatic       kotlin/reflect/jvm/internal/impl/renderer/RenderingFormat.HTML:Lkotlin/reflect/jvm/internal/impl/renderer/RenderingFormat;
        //    15: if_acmpne       27
        //    18: aload           $this$renderInBlockComment$iv
        //    20: ldc_w           "<font color=\"808080\"><i>"
        //    23: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    26: pop            
        //    27: aload           $this$renderInBlockComment$iv
        //    29: ldc_w           " /* "
        //    32: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    35: pop            
        //    36: iconst_0       
        //    37: istore          $i$a$-renderInBlockComment-DescriptorRendererImpl$renderExpandedTypeComment$1
        //    39: aload_1         /* $this$renderExpandedTypeComment */
        //    40: ldc_w           "= "
        //    43: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    46: pop            
        //    47: aload_0         /* this */
        //    48: aload_1         /* $this$renderExpandedTypeComment */
        //    49: aload_2         /* abbreviated */
        //    50: invokevirtual   kotlin/reflect/jvm/internal/impl/types/AbbreviatedType.getExpandedType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    53: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    56: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderNormalizedTypeAsIs:(Ljava/lang/StringBuilder;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //    59: nop            
        //    60: nop            
        //    61: aload           $this$renderInBlockComment$iv
        //    63: ldc_w           " */"
        //    66: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    69: pop            
        //    70: aload_3         /* this_$iv */
        //    71: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getTextFormat:()Lkotlin/reflect/jvm/internal/impl/renderer/RenderingFormat;
        //    74: getstatic       kotlin/reflect/jvm/internal/impl/renderer/RenderingFormat.HTML:Lkotlin/reflect/jvm/internal/impl/renderer/RenderingFormat;
        //    77: if_acmpne       89
        //    80: aload           $this$renderInBlockComment$iv
        //    82: ldc_w           "</i></font>"
        //    85: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    88: pop            
        //    89: nop            
        //    90: return         
        //    StackMapTable: 00 02 FD 00 1B 07 00 02 07 00 8B FF 00 3D 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void renderNormalizedTypeAsIs(final StringBuilder $this$renderNormalizedTypeAsIs, final KotlinType type) {
        if (type instanceof WrappedType && this.getDebugMode() && !((WrappedType)type).isComputed()) {
            $this$renderNormalizedTypeAsIs.append("<Not computed yet>");
            return;
        }
        final UnwrappedType unwrappedType = type.unwrap();
        if (unwrappedType instanceof FlexibleType) {
            $this$renderNormalizedTypeAsIs.append(((FlexibleType)unwrappedType).render(this, this));
        }
        else {
            if (!(unwrappedType instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            this.renderSimpleType($this$renderNormalizedTypeAsIs, (SimpleType)unwrappedType);
        }
    }
    
    private final void renderSimpleType(final StringBuilder $this$renderSimpleType, final SimpleType type) {
        if (Intrinsics.areEqual(type, TypeUtils.CANNOT_INFER_FUNCTION_PARAM_TYPE) || TypeUtils.isDontCarePlaceholder(type)) {
            $this$renderSimpleType.append("???");
            return;
        }
        if (ErrorUtils.isUninferredTypeVariable(type)) {
            if (this.getUninferredTypeParameterAsName()) {
                final TypeConstructor constructor = type.getConstructor();
                Intrinsics.checkNotNull(constructor, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                $this$renderSimpleType.append(this.renderError(((ErrorTypeConstructor)constructor).getParam(0)));
            }
            else {
                $this$renderSimpleType.append("???");
            }
            return;
        }
        if (KotlinTypeKt.isError(type)) {
            this.renderDefaultType($this$renderSimpleType, type);
            return;
        }
        if (this.shouldRenderAsPrettyFunctionType(type)) {
            this.renderFunctionType($this$renderSimpleType, type);
        }
        else {
            this.renderDefaultType($this$renderSimpleType, type);
        }
    }
    
    private final boolean shouldRenderAsPrettyFunctionType(final KotlinType type) {
        if (FunctionTypesKt.isBuiltinFunctionalType(type)) {
            final Iterable $this$none$iv = type.getArguments();
            final int $i$f$none = 0;
            boolean b = false;
            Label_0092: {
                if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                    b = true;
                }
                else {
                    for (final Object element$iv : $this$none$iv) {
                        final TypeProjection it = (TypeProjection)element$iv;
                        final int n = 0;
                        if (it.isStarProjection()) {
                            b = false;
                            break Label_0092;
                        }
                    }
                    b = true;
                }
            }
            if (b) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    @Override
    public String renderFlexibleType(@NotNull final String lowerRendered, @NotNull final String upperRendered, @NotNull final KotlinBuiltIns builtIns) {
        Intrinsics.checkNotNullParameter(lowerRendered, "lowerRendered");
        Intrinsics.checkNotNullParameter(upperRendered, "upperRendered");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        if (RenderingUtilsKt.typeStringsDifferOnlyInNullability(lowerRendered, upperRendered)) {
            if (StringsKt__StringsJVMKt.startsWith$default(upperRendered, "(", false, 2, null)) {
                return '(' + lowerRendered + ")!";
            }
            return lowerRendered + '!';
        }
        else {
            final ClassifierNamePolicy classifierNamePolicy = this.getClassifierNamePolicy();
            final ClassDescriptor collection = builtIns.getCollection();
            Intrinsics.checkNotNullExpressionValue(collection, "getCollection(...)");
            final String kotlinCollectionsPrefix = StringsKt__StringsKt.substringBefore$default(classifierNamePolicy.renderClassifier(collection, this), "Collection", null, 2, null);
            final String mutablePrefix = "Mutable";
            final String replacePrefixesInTypeRepresentations;
            final String simpleCollection = replacePrefixesInTypeRepresentations = RenderingUtilsKt.replacePrefixesInTypeRepresentations(lowerRendered, kotlinCollectionsPrefix + mutablePrefix, upperRendered, kotlinCollectionsPrefix, kotlinCollectionsPrefix + '(' + mutablePrefix + ')');
            if (replacePrefixesInTypeRepresentations != null) {
                return replacePrefixesInTypeRepresentations;
            }
            final String replacePrefixesInTypeRepresentations2;
            final String mutableEntry = replacePrefixesInTypeRepresentations2 = RenderingUtilsKt.replacePrefixesInTypeRepresentations(lowerRendered, kotlinCollectionsPrefix + "MutableMap.MutableEntry", upperRendered, kotlinCollectionsPrefix + "Map.Entry", kotlinCollectionsPrefix + "(Mutable)Map.(Mutable)Entry");
            if (replacePrefixesInTypeRepresentations2 != null) {
                return replacePrefixesInTypeRepresentations2;
            }
            final ClassifierNamePolicy classifierNamePolicy2 = this.getClassifierNamePolicy();
            final ClassDescriptor array2 = builtIns.getArray();
            Intrinsics.checkNotNullExpressionValue(array2, "getArray(...)");
            final String kotlinPrefix = StringsKt__StringsKt.substringBefore$default(classifierNamePolicy2.renderClassifier(array2, this), "Array", null, 2, null);
            final String replacePrefixesInTypeRepresentations3;
            final String array = replacePrefixesInTypeRepresentations3 = RenderingUtilsKt.replacePrefixesInTypeRepresentations(lowerRendered, kotlinPrefix + this.escape("Array<"), upperRendered, kotlinPrefix + this.escape("Array<out "), kotlinPrefix + this.escape("Array<(out) "));
            if (replacePrefixesInTypeRepresentations3 != null) {
                return replacePrefixesInTypeRepresentations3;
            }
            return '(' + lowerRendered + ".." + upperRendered + ')';
        }
    }
    
    @NotNull
    public String renderTypeArguments(@NotNull final List<? extends TypeProjection> typeArguments) {
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        String string;
        if (typeArguments.isEmpty()) {
            string = "";
        }
        else {
            final StringBuilder $this$renderTypeArguments_u24lambda_u246;
            final StringBuilder sb = $this$renderTypeArguments_u24lambda_u246 = new StringBuilder();
            final int n = 0;
            $this$renderTypeArguments_u24lambda_u246.append(this.lt());
            this.appendTypeProjections($this$renderTypeArguments_u24lambda_u246, typeArguments);
            $this$renderTypeArguments_u24lambda_u246.append(this.gt());
            string = sb.toString();
        }
        return string;
    }
    
    private final void renderDefaultType(final StringBuilder $this$renderDefaultType, final KotlinType type) {
        renderAnnotations$default(this, $this$renderDefaultType, type, null, 2, null);
        final DefinitelyNotNullType definitelyNotNullType = (type instanceof DefinitelyNotNullType) ? ((DefinitelyNotNullType)type) : null;
        final SimpleType originalTypeOfDefNotNullType = (definitelyNotNullType != null) ? definitelyNotNullType.getOriginal() : null;
        if (KotlinTypeKt.isError(type)) {
            if (TypeUtilsKt.isUnresolvedType(type) && this.getPresentableUnresolvedTypes()) {
                $this$renderDefaultType.append(this.renderError(ErrorUtils.INSTANCE.unresolvedTypeAsItIs(type)));
            }
            else {
                if (type instanceof ErrorType && !this.getInformativeErrorType()) {
                    $this$renderDefaultType.append(((ErrorType)type).getDebugMessage());
                }
                else {
                    $this$renderDefaultType.append(type.getConstructor().toString());
                }
                $this$renderDefaultType.append(this.renderTypeArguments(type.getArguments()));
            }
        }
        else if (type instanceof StubTypeForBuilderInference) {
            $this$renderDefaultType.append(((StubTypeForBuilderInference)type).getOriginalTypeVariable().toString());
        }
        else if (originalTypeOfDefNotNullType instanceof StubTypeForBuilderInference) {
            $this$renderDefaultType.append(((StubTypeForBuilderInference)originalTypeOfDefNotNullType).getOriginalTypeVariable().toString());
        }
        else {
            renderTypeConstructorAndArguments$default(this, $this$renderDefaultType, type, null, 2, null);
            final Unit instance = Unit.INSTANCE;
        }
        if (type.isMarkedNullable()) {
            $this$renderDefaultType.append("?");
        }
        if (SpecialTypesKt.isDefinitelyNotNullType(type)) {
            $this$renderDefaultType.append(" & Any");
        }
    }
    
    private final void renderTypeConstructorAndArguments(final StringBuilder $this$renderTypeConstructorAndArguments, final KotlinType type, final TypeConstructor typeConstructor) {
        final PossiblyInnerType possiblyInnerType = TypeParameterUtilsKt.buildPossiblyInnerType(type);
        if (possiblyInnerType == null) {
            $this$renderTypeConstructorAndArguments.append(this.renderTypeConstructor(typeConstructor));
            $this$renderTypeConstructorAndArguments.append(this.renderTypeArguments(type.getArguments()));
            return;
        }
        this.renderPossiblyInnerType($this$renderTypeConstructorAndArguments, possiblyInnerType);
    }
    
    static /* synthetic */ void renderTypeConstructorAndArguments$default(final DescriptorRendererImpl descriptorRendererImpl, final StringBuilder $this$renderTypeConstructorAndArguments, final KotlinType type, TypeConstructor constructor, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            constructor = type.getConstructor();
        }
        descriptorRendererImpl.renderTypeConstructorAndArguments($this$renderTypeConstructorAndArguments, type, constructor);
    }
    
    private final void renderPossiblyInnerType(final StringBuilder $this$renderPossiblyInnerType, final PossiblyInnerType possiblyInnerType) {
        final PossiblyInnerType outerType = possiblyInnerType.getOuterType();
        Label_0079: {
            if (outerType != null) {
                final PossiblyInnerType it = outerType;
                final int n = 0;
                this.renderPossiblyInnerType($this$renderPossiblyInnerType, it);
                $this$renderPossiblyInnerType.append('.');
                final Name name = possiblyInnerType.getClassifierDescriptor().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if ($this$renderPossiblyInnerType.append(this.renderName(name, false)) != null) {
                    break Label_0079;
                }
            }
            final TypeConstructor typeConstructor = possiblyInnerType.getClassifierDescriptor().getTypeConstructor();
            Intrinsics.checkNotNullExpressionValue(typeConstructor, "getTypeConstructor(...)");
            $this$renderPossiblyInnerType.append(this.renderTypeConstructor(typeConstructor));
        }
        $this$renderPossiblyInnerType.append(this.renderTypeArguments(possiblyInnerType.getArguments()));
    }
    
    @NotNull
    public String renderTypeConstructor(@NotNull final TypeConstructor typeConstructor) {
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        final ClassifierDescriptor cd = typeConstructor.getDeclarationDescriptor();
        String renderClassifierName;
        if (cd instanceof TypeParameterDescriptor || cd instanceof ClassDescriptor || cd instanceof TypeAliasDescriptor) {
            renderClassifierName = this.renderClassifierName(cd);
        }
        else {
            if (cd != null) {
                throw new IllegalStateException(("Unexpected classifier: " + cd.getClass()).toString());
            }
            renderClassifierName = ((typeConstructor instanceof IntersectionTypeConstructor) ? ((IntersectionTypeConstructor)typeConstructor).makeDebugNameForIntersectionType(DescriptorRendererImpl$$Lambda$1.INSTANCE) : typeConstructor.toString());
        }
        return renderClassifierName;
    }
    
    @NotNull
    @Override
    public String renderTypeProjection(@NotNull final TypeProjection typeProjection) {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        final StringBuilder $this$renderTypeProjection_u24lambda_u249 = new StringBuilder();
        final int n = 0;
        this.appendTypeProjections($this$renderTypeProjection_u24lambda_u249, CollectionsKt__CollectionsJVMKt.listOf(typeProjection));
        return $this$renderTypeProjection_u24lambda_u249.toString();
    }
    
    private final void appendTypeProjections(final StringBuilder $this$appendTypeProjections, final List<? extends TypeProjection> typeProjections) {
        CollectionsKt___CollectionsKt.joinTo$default(typeProjections, $this$appendTypeProjections, ", ", null, null, 0, null, new DescriptorRendererImpl$$Lambda$2(this), 60, null);
    }
    
    private final void renderFunctionType(final StringBuilder $this$renderFunctionType, final KotlinType type) {
        final int lengthBefore = $this$renderFunctionType.length();
        final DescriptorRendererImpl $this$renderFunctionType_u24lambda_u2411 = this.getFunctionTypeAnnotationsRenderer();
        final int n = 0;
        renderAnnotations$default($this$renderFunctionType_u24lambda_u2411, $this$renderFunctionType, type, null, 2, null);
        final boolean hasAnnotations = $this$renderFunctionType.length() != lengthBefore;
        final KotlinType receiverType = FunctionTypesKt.getReceiverTypeFromFunctionType(type);
        final List contextReceiversTypes = FunctionTypesKt.getContextReceiverTypesFromFunctionType(type);
        final boolean isSuspend = FunctionTypesKt.isSuspendFunctionType(type);
        final boolean isNullable = type.isMarkedNullable();
        final boolean needParenthesis = isNullable || (hasAnnotations && receiverType != null);
        if (needParenthesis) {
            if (isSuspend) {
                $this$renderFunctionType.insert(lengthBefore, '(');
            }
            else {
                if (hasAnnotations) {
                    final boolean whitespace = CharsKt__CharJVMKt.isWhitespace(StringsKt___StringsKt.last($this$renderFunctionType));
                    if (_Assertions.ENABLED && !whitespace) {
                        throw new AssertionError((Object)"Assertion failed");
                    }
                    if ($this$renderFunctionType.charAt() != ')') {
                        $this$renderFunctionType.insert(StringsKt__StringsKt.getLastIndex($this$renderFunctionType), "()");
                    }
                }
                $this$renderFunctionType.append("(");
            }
        }
        if (!contextReceiversTypes.isEmpty()) {
            $this$renderFunctionType.append("context(");
            final List withoutLast = contextReceiversTypes.subList(0, CollectionsKt__CollectionsKt.getLastIndex((List<?>)contextReceiversTypes));
            for (final KotlinType contextReceiverType : withoutLast) {
                this.renderNormalizedType($this$renderFunctionType, contextReceiverType);
                $this$renderFunctionType.append(", ");
            }
            this.renderNormalizedType($this$renderFunctionType, CollectionsKt___CollectionsKt.last((List<? extends KotlinType>)contextReceiversTypes));
            $this$renderFunctionType.append(") ");
        }
        this.renderModifier($this$renderFunctionType, isSuspend, "suspend");
        if (receiverType != null) {
            final boolean surroundReceiver = (this.shouldRenderAsPrettyFunctionType(receiverType) && !receiverType.isMarkedNullable()) || this.hasModifiersOrAnnotations(receiverType) || receiverType instanceof DefinitelyNotNullType;
            if (surroundReceiver) {
                $this$renderFunctionType.append("(");
            }
            this.renderNormalizedType($this$renderFunctionType, receiverType);
            if (surroundReceiver) {
                $this$renderFunctionType.append(")");
            }
            $this$renderFunctionType.append(".");
        }
        $this$renderFunctionType.append("(");
        if (FunctionTypesKt.isBuiltinExtensionFunctionalType(type) && type.getArguments().size() <= 1) {
            $this$renderFunctionType.append("???");
        }
        else {
            final List parameterTypes = FunctionTypesKt.getValueParameterTypesFromFunctionType(type);
            final Iterator iterator2 = parameterTypes.iterator();
            int n2 = 0;
            while (iterator2.hasNext()) {
                final int index = n2;
                ++n2;
                final TypeProjection typeProjection = (TypeProjection)iterator2.next();
                if (index > 0) {
                    $this$renderFunctionType.append(", ");
                }
                Name parameterNameFromFunctionTypeArgument;
                if (this.getParameterNamesInFunctionalTypes()) {
                    final KotlinType type2 = typeProjection.getType();
                    Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                    parameterNameFromFunctionTypeArgument = FunctionTypesKt.extractParameterNameFromFunctionTypeArgument(type2);
                }
                else {
                    parameterNameFromFunctionTypeArgument = null;
                }
                final Name name = parameterNameFromFunctionTypeArgument;
                if (name != null) {
                    $this$renderFunctionType.append(this.renderName(name, false));
                    $this$renderFunctionType.append(": ");
                }
                $this$renderFunctionType.append(this.renderTypeProjection(typeProjection));
            }
        }
        $this$renderFunctionType.append(") ").append(this.arrow()).append(" ");
        this.renderNormalizedType($this$renderFunctionType, FunctionTypesKt.getReturnTypeFromFunctionType(type));
        if (needParenthesis) {
            $this$renderFunctionType.append(")");
        }
        if (isNullable) {
            $this$renderFunctionType.append("?");
        }
    }
    
    private final boolean hasModifiersOrAnnotations(final KotlinType $this$hasModifiersOrAnnotations) {
        return FunctionTypesKt.isSuspendFunctionType($this$hasModifiersOrAnnotations) || !$this$hasModifiersOrAnnotations.getAnnotations().isEmpty();
    }
    
    private final void appendDefinedIn(final StringBuilder $this$appendDefinedIn, final DeclarationDescriptor descriptor) {
        if (descriptor instanceof PackageFragmentDescriptor || descriptor instanceof PackageViewDescriptor) {
            return;
        }
        final DeclarationDescriptor containingDeclaration = descriptor.getContainingDeclaration();
        if (containingDeclaration != null && !(containingDeclaration instanceof ModuleDescriptor)) {
            $this$appendDefinedIn.append(" ").append(this.renderMessage("defined in")).append(" ");
            final FqNameUnsafe fqName2 = DescriptorUtils.getFqName(containingDeclaration);
            Intrinsics.checkNotNullExpressionValue(fqName2, "getFqName(...)");
            final FqNameUnsafe fqName = fqName2;
            $this$appendDefinedIn.append(fqName.isRoot() ? "root package" : this.renderFqName(fqName));
            if (this.getWithSourceFileForTopLevel() && containingDeclaration instanceof PackageFragmentDescriptor && descriptor instanceof DeclarationDescriptorWithSource) {
                final String name = ((DeclarationDescriptorWithSource)descriptor).getSource().getContainingFile().getName();
                if (name != null) {
                    final String sourceFileName = name;
                    final int n = 0;
                    $this$appendDefinedIn.append(" ").append(this.renderMessage("in file")).append(" ").append(sourceFileName);
                }
            }
        }
    }
    
    private final void renderAnnotations(final StringBuilder $this$renderAnnotations, final Annotated annotated, final AnnotationUseSiteTarget target) {
        if (!this.getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            return;
        }
        final Set excluded = (annotated instanceof KotlinType) ? this.getExcludedTypeAnnotationClasses() : this.getExcludedAnnotationClasses();
        final Function1 annotationFilter = this.getAnnotationFilter();
        for (final AnnotationDescriptor annotation : annotated.getAnnotations()) {
            if (!CollectionsKt___CollectionsKt.contains(excluded, annotation.getFqName()) && !this.isParameterName(annotation) && (annotationFilter == null || annotationFilter.invoke(annotation))) {
                $this$renderAnnotations.append(this.renderAnnotation(annotation, target));
                if (this.getEachAnnotationOnNewLine()) {
                    $this$renderAnnotations.append('\n');
                }
                else {
                    $this$renderAnnotations.append(" ");
                }
            }
        }
    }
    
    static /* synthetic */ void renderAnnotations$default(final DescriptorRendererImpl descriptorRendererImpl, final StringBuilder $this$renderAnnotations, final Annotated annotated, AnnotationUseSiteTarget target, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            target = null;
        }
        descriptorRendererImpl.renderAnnotations($this$renderAnnotations, annotated, target);
    }
    
    private final boolean isParameterName(final AnnotationDescriptor $this$isParameterName) {
        return Intrinsics.areEqual($this$isParameterName.getFqName(), StandardNames.FqNames.parameterName);
    }
    
    @NotNull
    @Override
    public String renderAnnotation(@NotNull final AnnotationDescriptor annotation, @Nullable final AnnotationUseSiteTarget target) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        final StringBuilder $this$renderAnnotation_u24lambda_u2413;
        final StringBuilder sb = $this$renderAnnotation_u24lambda_u2413 = new StringBuilder();
        final int n = 0;
        $this$renderAnnotation_u24lambda_u2413.append('@');
        if (target != null) {
            $this$renderAnnotation_u24lambda_u2413.append(target.getRenderName() + ':');
        }
        final KotlinType annotationType = annotation.getType();
        $this$renderAnnotation_u24lambda_u2413.append(this.renderType(annotationType));
        if (this.getIncludeAnnotationArguments()) {
            final List arguments = this.renderAndSortAnnotationArguments(annotation);
            if (this.getIncludeEmptyAnnotationArguments() || !arguments.isEmpty()) {
                CollectionsKt___CollectionsKt.joinTo$default(arguments, $this$renderAnnotation_u24lambda_u2413, ", ", "(", ")", 0, null, null, 112, null);
            }
        }
        if (this.getVerbose() && (KotlinTypeKt.isError(annotationType) || annotationType.getConstructor().getDeclarationDescriptor() instanceof NotFoundClasses.MockClassDescriptor)) {
            $this$renderAnnotation_u24lambda_u2413.append(" /* annotation class not found */");
        }
        return sb.toString();
    }
    
    private final List<String> renderAndSortAnnotationArguments(final AnnotationDescriptor descriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor.getAllValueArguments:()Ljava/util/Map;
        //     6: astore_2        /* allValueArguments */
        //     7: aload_0         /* this */
        //     8: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getRenderDefaultAnnotationArguments:()Z
        //    11: ifeq            21
        //    14: aload_1         /* descriptor */
        //    15: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getAnnotationClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    18: goto            22
        //    21: aconst_null    
        //    22: astore_3        /* classDescriptor */
        //    23: aload_3         /* classDescriptor */
        //    24: ifnull          256
        //    27: aload_3         /* classDescriptor */
        //    28: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getUnsubstitutedPrimaryConstructor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //    33: astore          5
        //    35: aload           5
        //    37: ifnull          256
        //    40: aload           5
        //    42: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getValueParameters:()Ljava/util/List;
        //    47: astore          6
        //    49: aload           6
        //    51: ifnull          256
        //    54: aload           6
        //    56: checkcast       Ljava/lang/Iterable;
        //    59: astore          8
        //    61: nop            
        //    62: iconst_0       
        //    63: istore          $i$f$filter
        //    65: aload           $this$filter$iv
        //    67: astore          10
        //    69: new             Ljava/util/ArrayList;
        //    72: dup            
        //    73: invokespecial   java/util/ArrayList.<init>:()V
        //    76: checkcast       Ljava/util/Collection;
        //    79: astore          destination$iv$iv
        //    81: iconst_0       
        //    82: istore          $i$f$filterTo
        //    84: aload           $this$filterTo$iv$iv
        //    86: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    91: astore          13
        //    93: aload           13
        //    95: invokeinterface java/util/Iterator.hasNext:()Z
        //   100: ifeq            145
        //   103: aload           13
        //   105: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   110: astore          element$iv$iv
        //   112: aload           element$iv$iv
        //   114: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   117: astore          it
        //   119: iconst_0       
        //   120: istore          $i$a$-filter-DescriptorRendererImpl$renderAndSortAnnotationArguments$parameterDescriptorsWithDefaultValue$1
        //   122: aload           it
        //   124: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //   129: ifeq            93
        //   132: aload           destination$iv$iv
        //   134: aload           element$iv$iv
        //   136: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   141: pop            
        //   142: goto            93
        //   145: aload           destination$iv$iv
        //   147: checkcast       Ljava/util/List;
        //   150: nop            
        //   151: checkcast       Ljava/lang/Iterable;
        //   154: astore          8
        //   156: nop            
        //   157: iconst_0       
        //   158: istore          $i$f$map
        //   160: aload           $this$map$iv
        //   162: astore          10
        //   164: new             Ljava/util/ArrayList;
        //   167: dup            
        //   168: aload           $this$map$iv
        //   170: bipush          10
        //   172: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   175: invokespecial   java/util/ArrayList.<init>:(I)V
        //   178: checkcast       Ljava/util/Collection;
        //   181: astore          destination$iv$iv
        //   183: iconst_0       
        //   184: istore          $i$f$mapTo
        //   186: aload           $this$mapTo$iv$iv
        //   188: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   193: astore          13
        //   195: aload           13
        //   197: invokeinterface java/util/Iterator.hasNext:()Z
        //   202: ifeq            247
        //   205: aload           13
        //   207: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   212: astore          item$iv$iv
        //   214: aload           destination$iv$iv
        //   216: aload           item$iv$iv
        //   218: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   221: astore          15
        //   223: astore          18
        //   225: iconst_0       
        //   226: istore          $i$a$-map-DescriptorRendererImpl$renderAndSortAnnotationArguments$parameterDescriptorsWithDefaultValue$2
        //   228: aload           it
        //   230: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   235: aload           18
        //   237: swap           
        //   238: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   243: pop            
        //   244: goto            195
        //   247: aload           destination$iv$iv
        //   249: checkcast       Ljava/util/List;
        //   252: nop            
        //   253: goto            257
        //   256: aconst_null    
        //   257: dup            
        //   258: ifnonnull       265
        //   261: pop            
        //   262: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   265: astore          parameterDescriptorsWithDefaultValue
        //   267: aload           parameterDescriptorsWithDefaultValue
        //   269: checkcast       Ljava/lang/Iterable;
        //   272: astore          $this$filter$iv
        //   274: iconst_0       
        //   275: istore          $i$f$filter
        //   277: aload           $this$filter$iv
        //   279: astore          8
        //   281: new             Ljava/util/ArrayList;
        //   284: dup            
        //   285: invokespecial   java/util/ArrayList.<init>:()V
        //   288: checkcast       Ljava/util/Collection;
        //   291: astore          destination$iv$iv
        //   293: iconst_0       
        //   294: istore          $i$f$filterTo
        //   296: aload           $this$filterTo$iv$iv
        //   298: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   303: astore          11
        //   305: aload           11
        //   307: invokeinterface java/util/Iterator.hasNext:()Z
        //   312: ifeq            366
        //   315: aload           11
        //   317: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   322: astore          element$iv$iv
        //   324: aload           element$iv$iv
        //   326: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   329: astore          it
        //   331: iconst_0       
        //   332: istore          $i$a$-filter-DescriptorRendererImpl$renderAndSortAnnotationArguments$defaultList$1
        //   334: aload_2         /* allValueArguments */
        //   335: aload           it
        //   337: invokeinterface java/util/Map.containsKey:(Ljava/lang/Object;)Z
        //   342: ifne            349
        //   345: iconst_1       
        //   346: goto            350
        //   349: iconst_0       
        //   350: ifeq            305
        //   353: aload           destination$iv$iv
        //   355: aload           element$iv$iv
        //   357: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   362: pop            
        //   363: goto            305
        //   366: aload           destination$iv$iv
        //   368: checkcast       Ljava/util/List;
        //   371: nop            
        //   372: checkcast       Ljava/lang/Iterable;
        //   375: astore          6
        //   377: nop            
        //   378: iconst_0       
        //   379: istore          $i$f$map
        //   381: aload           $this$map$iv
        //   383: astore          8
        //   385: new             Ljava/util/ArrayList;
        //   388: dup            
        //   389: aload           $this$map$iv
        //   391: bipush          10
        //   393: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   396: invokespecial   java/util/ArrayList.<init>:(I)V
        //   399: checkcast       Ljava/util/Collection;
        //   402: astore          destination$iv$iv
        //   404: iconst_0       
        //   405: istore          $i$f$mapTo
        //   407: aload           $this$mapTo$iv$iv
        //   409: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   414: astore          11
        //   416: aload           11
        //   418: invokeinterface java/util/Iterator.hasNext:()Z
        //   423: ifeq            485
        //   426: aload           11
        //   428: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   433: astore          item$iv$iv
        //   435: aload           destination$iv$iv
        //   437: aload           item$iv$iv
        //   439: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   442: astore          13
        //   444: astore          18
        //   446: iconst_0       
        //   447: istore          $i$a$-map-DescriptorRendererImpl$renderAndSortAnnotationArguments$defaultList$2
        //   449: new             Ljava/lang/StringBuilder;
        //   452: dup            
        //   453: invokespecial   java/lang/StringBuilder.<init>:()V
        //   456: aload           it
        //   458: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   461: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   464: ldc_w           " = ..."
        //   467: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   470: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   473: aload           18
        //   475: swap           
        //   476: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   481: pop            
        //   482: goto            416
        //   485: aload           destination$iv$iv
        //   487: checkcast       Ljava/util/List;
        //   490: nop            
        //   491: astore          defaultList
        //   493: aload_2         /* allValueArguments */
        //   494: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   499: checkcast       Ljava/lang/Iterable;
        //   502: astore          7
        //   504: nop            
        //   505: iconst_0       
        //   506: istore          $i$f$map
        //   508: aload           $this$map$iv
        //   510: astore          9
        //   512: new             Ljava/util/ArrayList;
        //   515: dup            
        //   516: aload           $this$map$iv
        //   518: bipush          10
        //   520: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   523: invokespecial   java/util/ArrayList.<init>:(I)V
        //   526: checkcast       Ljava/util/Collection;
        //   529: astore          destination$iv$iv
        //   531: iconst_0       
        //   532: istore          $i$f$mapTo
        //   534: aload           $this$mapTo$iv$iv
        //   536: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   541: astore          12
        //   543: aload           12
        //   545: invokeinterface java/util/Iterator.hasNext:()Z
        //   550: ifeq            663
        //   553: aload           12
        //   555: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   560: astore          item$iv$iv
        //   562: aload           destination$iv$iv
        //   564: aload           item$iv$iv
        //   566: checkcast       Ljava/util/Map$Entry;
        //   569: astore          14
        //   571: astore          18
        //   573: iconst_0       
        //   574: istore          $i$a$-map-DescriptorRendererImpl$renderAndSortAnnotationArguments$argumentList$1
        //   576: aload           14
        //   578: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   583: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   586: astore          name
        //   588: aload           14
        //   590: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   595: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   598: astore          value
        //   600: new             Ljava/lang/StringBuilder;
        //   603: dup            
        //   604: invokespecial   java/lang/StringBuilder.<init>:()V
        //   607: aload           name
        //   609: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   612: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   615: ldc_w           " = "
        //   618: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   621: aload           parameterDescriptorsWithDefaultValue
        //   623: aload           name
        //   625: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //   630: ifne            642
        //   633: aload_0         /* this */
        //   634: aload           value
        //   636: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderConstant:(Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;)Ljava/lang/String;
        //   639: goto            645
        //   642: ldc_w           "..."
        //   645: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   648: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   651: aload           18
        //   653: swap           
        //   654: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   659: pop            
        //   660: goto            543
        //   663: aload           destination$iv$iv
        //   665: checkcast       Ljava/util/List;
        //   668: nop            
        //   669: astore          argumentList
        //   671: aload           defaultList
        //   673: checkcast       Ljava/util/Collection;
        //   676: aload           argumentList
        //   678: checkcast       Ljava/lang/Iterable;
        //   681: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   684: checkcast       Ljava/lang/Iterable;
        //   687: invokestatic    kotlin/collections/CollectionsKt.sorted:(Ljava/lang/Iterable;)Ljava/util/List;
        //   690: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 13 FF 00 15 00 03 07 00 02 00 07 00 0E 00 00 40 07 02 BF FF 00 46 00 0E 07 00 02 00 07 00 0E 00 00 00 00 00 00 00 00 07 01 D0 00 07 01 D9 00 00 F9 00 33 FD 00 31 00 07 01 D9 F9 00 33 FF 00 08 00 03 07 00 02 00 07 00 0E 00 00 40 07 02 3B 47 07 02 3B FF 00 27 00 0C 07 00 02 00 07 00 0E 00 07 02 3B 00 00 00 00 07 01 D0 00 07 01 D9 00 00 FC 00 2B 07 01 20 40 01 F8 00 0F FD 00 31 00 07 01 D9 F9 00 44 FF 00 39 00 0D 07 00 02 00 00 00 07 02 3B 07 02 3B 00 00 00 00 07 01 D0 00 07 01 D9 00 00 FF 00 62 00 13 07 00 02 00 00 00 07 02 3B 07 02 3B 00 00 00 00 07 01 D0 00 07 01 D9 00 00 00 00 00 07 01 D0 00 01 07 00 8B FF 00 02 00 13 07 00 02 00 00 00 07 02 3B 07 02 3B 00 00 00 00 07 01 D0 00 07 01 D9 00 00 00 00 00 07 01 D0 00 02 07 00 8B 07 00 86 FF 00 11 00 0B 00 00 00 00 00 07 02 3B 00 00 00 00 07 01 D0 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final String renderConstant(final ConstantValue<?> value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.options:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererOptionsImpl;
        //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererOptionsImpl.getPropertyConstantRenderer:()Lkotlin/jvm/functions/Function1;
        //     7: astore_2       
        //     8: aload_2        
        //     9: ifnull          30
        //    12: aload_2        
        //    13: astore          it
        //    15: iconst_0       
        //    16: istore          $i$a$-let-DescriptorRendererImpl$renderConstant$1
        //    18: aload           it
        //    20: aload_1         /* value */
        //    21: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    26: checkcast       Ljava/lang/String;
        //    29: areturn        
        //    30: aload_1         /* value */
        //    31: astore_2       
        //    32: aload_2        
        //    33: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //    36: ifeq            196
        //    39: aload_1         /* value */
        //    40: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //    43: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //    46: checkcast       Ljava/lang/Iterable;
        //    49: astore_3        /* $this$mapNotNull$iv */
        //    50: iconst_0       
        //    51: istore          $i$f$mapNotNull
        //    53: aload_3         /* $this$mapNotNull$iv */
        //    54: astore          5
        //    56: new             Ljava/util/ArrayList;
        //    59: dup            
        //    60: invokespecial   java/util/ArrayList.<init>:()V
        //    63: checkcast       Ljava/util/Collection;
        //    66: astore          destination$iv$iv
        //    68: iconst_0       
        //    69: istore          $i$f$mapNotNullTo
        //    71: aload           $this$mapNotNullTo$iv$iv
        //    73: astore          $this$forEach$iv$iv$iv
        //    75: iconst_0       
        //    76: istore          $i$f$forEach
        //    78: aload           $this$forEach$iv$iv$iv
        //    80: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    85: astore          10
        //    87: aload           10
        //    89: invokeinterface java/util/Iterator.hasNext:()Z
        //    94: ifeq            156
        //    97: aload           10
        //    99: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   104: astore          element$iv$iv$iv
        //   106: aload           element$iv$iv$iv
        //   108: astore          element$iv$iv
        //   110: iconst_0       
        //   111: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   113: aload           element$iv$iv
        //   115: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   118: astore          it
        //   120: iconst_0       
        //   121: istore          $i$a$-mapNotNull-DescriptorRendererImpl$renderConstant$2
        //   123: aload_0         /* this */
        //   124: aload           it
        //   126: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderConstant:(Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;)Ljava/lang/String;
        //   129: dup            
        //   130: ifnull          151
        //   133: astore          it$iv$iv
        //   135: iconst_0       
        //   136: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   138: aload           destination$iv$iv
        //   140: aload           it$iv$iv
        //   142: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   147: pop            
        //   148: goto            152
        //   151: pop            
        //   152: nop            
        //   153: goto            87
        //   156: nop            
        //   157: aload           destination$iv$iv
        //   159: checkcast       Ljava/util/List;
        //   162: nop            
        //   163: checkcast       Ljava/lang/Iterable;
        //   166: ldc_w           ", "
        //   169: checkcast       Ljava/lang/CharSequence;
        //   172: ldc_w           "{"
        //   175: checkcast       Ljava/lang/CharSequence;
        //   178: ldc_w           "}"
        //   181: checkcast       Ljava/lang/CharSequence;
        //   184: iconst_0       
        //   185: aconst_null    
        //   186: aconst_null    
        //   187: bipush          56
        //   189: aconst_null    
        //   190: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   193: goto            410
        //   196: aload_2        
        //   197: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/AnnotationValue;
        //   200: ifeq            235
        //   203: aload_0         /* this */
        //   204: checkcast       Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;
        //   207: aload_1         /* value */
        //   208: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/AnnotationValue;
        //   211: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/AnnotationValue.getValue:()Ljava/lang/Object;
        //   214: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   217: aconst_null    
        //   218: iconst_2       
        //   219: aconst_null    
        //   220: invokestatic    kotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer.renderAnnotation$default:(Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;ILjava/lang/Object;)Ljava/lang/String;
        //   223: ldc_w           "@"
        //   226: checkcast       Ljava/lang/CharSequence;
        //   229: invokestatic    kotlin/text/StringsKt.removePrefix:(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
        //   232: goto            410
        //   235: aload_2        
        //   236: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue;
        //   239: ifeq            406
        //   242: aload_1         /* value */
        //   243: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue;
        //   246: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue.getValue:()Ljava/lang/Object;
        //   249: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value;
        //   252: astore_3        /* classValue */
        //   253: aload_3         /* classValue */
        //   254: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$LocalClass;
        //   257: ifeq            289
        //   260: new             Ljava/lang/StringBuilder;
        //   263: dup            
        //   264: invokespecial   java/lang/StringBuilder.<init>:()V
        //   267: aload_3         /* classValue */
        //   268: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$LocalClass;
        //   271: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$LocalClass.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   274: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   277: ldc_w           "::class"
        //   280: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   283: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   286: goto            410
        //   289: aload_3         /* classValue */
        //   290: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass;
        //   293: ifeq            398
        //   296: aconst_null    
        //   297: astore          type
        //   299: aload_3         /* classValue */
        //   300: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass;
        //   303: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass.getClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   306: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   309: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //   312: astore          type
        //   314: aload_3         /* classValue */
        //   315: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass;
        //   318: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass.getArrayDimensions:()I
        //   321: istore          5
        //   323: iconst_0       
        //   324: istore          6
        //   326: iload           6
        //   328: iload           5
        //   330: if_icmpge       374
        //   333: iload           6
        //   335: istore          it
        //   337: iconst_0       
        //   338: istore          $i$a$-repeat-DescriptorRendererImpl$renderConstant$3
        //   340: new             Ljava/lang/StringBuilder;
        //   343: dup            
        //   344: invokespecial   java/lang/StringBuilder.<init>:()V
        //   347: ldc_w           "kotlin.Array<"
        //   350: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   353: aload           type
        //   355: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   358: bipush          62
        //   360: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   363: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   366: astore          type
        //   368: iinc            6, 1
        //   371: goto            326
        //   374: new             Ljava/lang/StringBuilder;
        //   377: dup            
        //   378: invokespecial   java/lang/StringBuilder.<init>:()V
        //   381: aload           type
        //   383: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   386: ldc_w           "::class"
        //   389: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   392: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   395: goto            410
        //   398: new             Lkotlin/NoWhenBranchMatchedException;
        //   401: dup            
        //   402: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   405: athrow         
        //   406: aload_1         /* value */
        //   407: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue.toString:()Ljava/lang/String;
        //   410: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue<*>;)Ljava/lang/String;
        //    StackMapTable: 00 0D 1E FF 00 38 00 0B 07 00 02 00 00 00 00 00 07 01 D0 00 00 00 07 01 D9 00 00 F7 00 3F 07 00 86 00 FF 00 03 00 07 00 00 00 00 00 00 07 01 D0 00 00 FF 00 27 00 03 07 00 02 07 04 4E 07 04 4E 00 00 FF 00 26 00 03 00 07 04 4E 07 04 4E 00 00 FF 00 35 00 04 00 00 00 07 00 2C 00 00 FF 00 24 00 07 00 00 00 00 07 00 86 01 01 00 00 F9 00 2F FF 00 17 00 00 00 00 FD 00 07 00 07 04 4E FF 00 03 00 00 00 01 07 00 86
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean renderVisibility(final DescriptorVisibility visibility, final StringBuilder builder) {
        DescriptorVisibility visibility2 = visibility;
        if (!this.getModifiers().contains(DescriptorRendererModifier.VISIBILITY)) {
            return false;
        }
        if (this.getNormalizedVisibilities()) {
            visibility2 = visibility2.normalize();
        }
        if (!this.getRenderDefaultVisibility() && Intrinsics.areEqual(visibility2, DescriptorVisibilities.DEFAULT_VISIBILITY)) {
            return false;
        }
        builder.append(this.renderKeyword(visibility2.getInternalDisplayName())).append(" ");
        return true;
    }
    
    private final void renderModality(final Modality modality, final StringBuilder builder, final Modality defaultModality) {
        if (!this.getRenderDefaultModality() && modality == defaultModality) {
            return;
        }
        this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.MODALITY), CapitalizeDecapitalizeKt.toLowerCaseAsciiOnly(modality.name()));
    }
    
    private final Modality implicitModalityWithoutExtensions(final MemberDescriptor $this$implicitModalityWithoutExtensions) {
        if ($this$implicitModalityWithoutExtensions instanceof ClassDescriptor) {
            return (((ClassDescriptor)$this$implicitModalityWithoutExtensions).getKind() == ClassKind.INTERFACE) ? Modality.ABSTRACT : Modality.FINAL;
        }
        final DeclarationDescriptor containingDeclaration = $this$implicitModalityWithoutExtensions.getContainingDeclaration();
        final ClassDescriptor classDescriptor = (containingDeclaration instanceof ClassDescriptor) ? ((ClassDescriptor)containingDeclaration) : null;
        if (classDescriptor == null) {
            return Modality.FINAL;
        }
        final ClassDescriptor containingClassDescriptor = classDescriptor;
        if (!($this$implicitModalityWithoutExtensions instanceof CallableMemberDescriptor)) {
            return Modality.FINAL;
        }
        final Collection<? extends CallableMemberDescriptor> overriddenDescriptors = ((CallableMemberDescriptor)$this$implicitModalityWithoutExtensions).getOverriddenDescriptors();
        Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "getOverriddenDescriptors(...)");
        if (!overriddenDescriptors.isEmpty() && containingClassDescriptor.getModality() != Modality.FINAL) {
            return Modality.OPEN;
        }
        return (containingClassDescriptor.getKind() == ClassKind.INTERFACE && !Intrinsics.areEqual($this$implicitModalityWithoutExtensions.getVisibility(), DescriptorVisibilities.PRIVATE)) ? (($this$implicitModalityWithoutExtensions.getModality() == Modality.ABSTRACT) ? Modality.ABSTRACT : Modality.OPEN) : Modality.FINAL;
    }
    
    private final void renderModalityForCallable(final CallableMemberDescriptor callable, final StringBuilder builder) {
        if (!DescriptorUtils.isTopLevelDeclaration(callable) || callable.getModality() != Modality.FINAL) {
            if (this.getOverrideRenderingPolicy() == OverrideRenderingPolicy.RENDER_OVERRIDE && callable.getModality() == Modality.OPEN && this.overridesSomething(callable)) {
                return;
            }
            final Modality modality = callable.getModality();
            Intrinsics.checkNotNullExpressionValue(modality, "getModality(...)");
            this.renderModality(modality, builder, this.implicitModalityWithoutExtensions(callable));
        }
    }
    
    private final void renderOverride(final CallableMemberDescriptor callableMember, final StringBuilder builder) {
        if (!this.getModifiers().contains(DescriptorRendererModifier.OVERRIDE)) {
            return;
        }
        if (this.overridesSomething(callableMember) && this.getOverrideRenderingPolicy() != OverrideRenderingPolicy.RENDER_OPEN) {
            this.renderModifier(builder, true, "override");
            if (this.getVerbose()) {
                builder.append("/*").append(callableMember.getOverriddenDescriptors().size()).append("*/ ");
            }
        }
    }
    
    private final void renderMemberKind(final CallableMemberDescriptor callableMember, final StringBuilder builder) {
        if (!this.getModifiers().contains(DescriptorRendererModifier.MEMBER_KIND)) {
            return;
        }
        if (this.getVerbose() && callableMember.getKind() != CallableMemberDescriptor.Kind.DECLARATION) {
            builder.append("/*").append(CapitalizeDecapitalizeKt.toLowerCaseAsciiOnly(callableMember.getKind().name())).append("*/ ");
        }
    }
    
    private final void renderModifier(final StringBuilder builder, final boolean value, final String modifier) {
        if (value) {
            builder.append(this.renderKeyword(modifier));
            builder.append(" ");
        }
    }
    
    private final void renderMemberModifiers(final MemberDescriptor descriptor, final StringBuilder builder) {
        this.renderModifier(builder, descriptor.isExternal(), "external");
        this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.EXPECT) && descriptor.isExpect(), "expect");
        this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.ACTUAL) && descriptor.isActual(), "actual");
    }
    
    private final void renderAdditionalModifiers(final FunctionDescriptor functionDescriptor, final StringBuilder builder) {
        boolean b2 = false;
        Label_0115: {
            if (functionDescriptor.isOperator()) {
                final Collection<? extends FunctionDescriptor> overriddenDescriptors = functionDescriptor.getOverriddenDescriptors();
                Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "getOverriddenDescriptors(...)");
                final Iterable $this$none$iv = overriddenDescriptors;
                final int $i$f$none = 0;
                boolean b = false;
                Label_0100: {
                    if (((Collection)$this$none$iv).isEmpty()) {
                        b = true;
                    }
                    else {
                        for (final Object element$iv : $this$none$iv) {
                            final FunctionDescriptor it = (FunctionDescriptor)element$iv;
                            final int n = 0;
                            if (it.isOperator()) {
                                b = false;
                                break Label_0100;
                            }
                        }
                        b = true;
                    }
                }
                if (b || this.getAlwaysRenderModifiers()) {
                    b2 = true;
                    break Label_0115;
                }
            }
            b2 = false;
        }
        final boolean isOperator = b2;
        boolean b4 = false;
        Label_0231: {
            if (functionDescriptor.isInfix()) {
                final Collection<? extends FunctionDescriptor> overriddenDescriptors2 = functionDescriptor.getOverriddenDescriptors();
                Intrinsics.checkNotNullExpressionValue(overriddenDescriptors2, "getOverriddenDescriptors(...)");
                final Iterable $this$none$iv2 = overriddenDescriptors2;
                final int $i$f$none2 = 0;
                boolean b3 = false;
                Label_0216: {
                    if (((Collection)$this$none$iv2).isEmpty()) {
                        b3 = true;
                    }
                    else {
                        for (final Object element$iv2 : $this$none$iv2) {
                            final FunctionDescriptor it2 = (FunctionDescriptor)element$iv2;
                            final int n2 = 0;
                            if (it2.isInfix()) {
                                b3 = false;
                                break Label_0216;
                            }
                        }
                        b3 = true;
                    }
                }
                if (b3 || this.getAlwaysRenderModifiers()) {
                    b4 = true;
                    break Label_0231;
                }
            }
            b4 = false;
        }
        final boolean isInfix = b4;
        this.renderModifier(builder, functionDescriptor.isTailrec(), "tailrec");
        this.renderSuspendModifier(functionDescriptor, builder);
        this.renderModifier(builder, functionDescriptor.isInline(), "inline");
        this.renderModifier(builder, isInfix, "infix");
        this.renderModifier(builder, isOperator, "operator");
    }
    
    private final void renderSuspendModifier(final FunctionDescriptor functionDescriptor, final StringBuilder builder) {
        this.renderModifier(builder, functionDescriptor.isSuspend(), "suspend");
    }
    
    @NotNull
    @Override
    public String render(@NotNull final DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        final StringBuilder $this$render_u24lambda_u2424;
        final StringBuilder sb = $this$render_u24lambda_u2424 = new StringBuilder();
        final int n = 0;
        declarationDescriptor.accept((DeclarationDescriptorVisitor<Object, StringBuilder>)new RenderDeclarationDescriptorVisitor(), $this$render_u24lambda_u2424);
        if (this.getWithDefinedIn()) {
            this.appendDefinedIn($this$render_u24lambda_u2424, declarationDescriptor);
        }
        return sb.toString();
    }
    
    private final void renderTypeParameter(final TypeParameterDescriptor typeParameter, final StringBuilder builder, final boolean topLevel) {
        if (topLevel) {
            builder.append(this.lt());
        }
        if (this.getVerbose()) {
            builder.append("/*").append(typeParameter.getIndex()).append("*/ ");
        }
        this.renderModifier(builder, typeParameter.isReified(), "reified");
        final String variance = typeParameter.getVariance().getLabel();
        this.renderModifier(builder, variance.length() > 0, variance);
        renderAnnotations$default(this, builder, typeParameter, null, 2, null);
        this.renderName(typeParameter, builder, topLevel);
        final int upperBoundsCount = typeParameter.getUpperBounds().size();
        if ((upperBoundsCount > 1 && !topLevel) || upperBoundsCount == 1) {
            final KotlinType upperBound = typeParameter.getUpperBounds().iterator().next();
            if (!KotlinBuiltIns.isDefaultBound(upperBound)) {
                final StringBuilder append = builder.append(" : ");
                Intrinsics.checkNotNull(upperBound);
                append.append(this.renderType(upperBound));
            }
        }
        else if (topLevel) {
            boolean first = true;
            for (final KotlinType upperBound2 : typeParameter.getUpperBounds()) {
                if (KotlinBuiltIns.isDefaultBound(upperBound2)) {
                    continue;
                }
                if (first) {
                    builder.append(" : ");
                }
                else {
                    builder.append(" & ");
                }
                Intrinsics.checkNotNull(upperBound2);
                builder.append(this.renderType(upperBound2));
                first = false;
            }
        }
        if (topLevel) {
            builder.append(this.gt());
        }
    }
    
    private final void renderTypeParameters(final List<? extends TypeParameterDescriptor> typeParameters, final StringBuilder builder, final boolean withSpace) {
        if (this.getWithoutTypeParameters()) {
            return;
        }
        if (!typeParameters.isEmpty()) {
            builder.append(this.lt());
            this.renderTypeParameterList(builder, typeParameters);
            builder.append(this.gt());
            if (withSpace) {
                builder.append(" ");
            }
        }
    }
    
    private final void renderTypeParameterList(final StringBuilder builder, final List<? extends TypeParameterDescriptor> typeParameters) {
        final Iterator iterator = typeParameters.iterator();
        while (iterator.hasNext()) {
            final TypeParameterDescriptor typeParameterDescriptor = iterator.next();
            this.renderTypeParameter(typeParameterDescriptor, builder, false);
            if (iterator.hasNext()) {
                builder.append(", ");
            }
        }
    }
    
    private final void renderFunction(final FunctionDescriptor function, final StringBuilder builder) {
        if (!this.getStartFromName()) {
            if (!this.getStartFromDeclarationKeyword()) {
                final List<ReceiverParameterDescriptor> contextReceiverParameters = function.getContextReceiverParameters();
                Intrinsics.checkNotNullExpressionValue(contextReceiverParameters, "getContextReceiverParameters(...)");
                this.renderContextReceivers(contextReceiverParameters, builder);
                renderAnnotations$default(this, builder, function, null, 2, null);
                final DescriptorVisibility visibility = function.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                this.renderVisibility(visibility, builder);
                this.renderModalityForCallable(function, builder);
                if (this.getIncludeAdditionalModifiers()) {
                    this.renderMemberModifiers(function, builder);
                }
                this.renderOverride(function, builder);
                if (this.getIncludeAdditionalModifiers()) {
                    this.renderAdditionalModifiers(function, builder);
                }
                else {
                    this.renderSuspendModifier(function, builder);
                }
                this.renderMemberKind(function, builder);
                if (this.getVerbose()) {
                    if (function.isHiddenToOvercomeSignatureClash()) {
                        builder.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (function.isHiddenForResolutionEverywhereBesideSupercalls()) {
                        builder.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            builder.append(this.renderKeyword("fun")).append(" ");
            final List<TypeParameterDescriptor> typeParameters = function.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            this.renderTypeParameters(typeParameters, builder, true);
            this.renderReceiver(function, builder);
        }
        this.renderName(function, builder, true);
        final List<ValueParameterDescriptor> valueParameters = function.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        this.renderValueParameters(valueParameters, function.hasSynthesizedParameterNames(), builder);
        this.renderReceiverAfterName(function, builder);
        final KotlinType returnType = function.getReturnType();
        if (!this.getWithoutReturnType() && (this.getUnitReturnType() || returnType == null || !KotlinBuiltIns.isUnit(returnType))) {
            final StringBuilder append = builder.append(": ");
            final KotlinType type = returnType;
            append.append((type == null) ? "[NULL]" : this.renderType(type));
        }
        final List<TypeParameterDescriptor> typeParameters2 = function.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
        this.renderWhereSuffix(typeParameters2, builder);
    }
    
    private final void renderReceiverAfterName(final CallableDescriptor callableDescriptor, final StringBuilder builder) {
        if (!this.getReceiverAfterName()) {
            return;
        }
        final ReceiverParameterDescriptor receiver = callableDescriptor.getExtensionReceiverParameter();
        if (receiver != null) {
            final StringBuilder append = builder.append(" on ");
            final KotlinType type = receiver.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            append.append(this.renderType(type));
        }
    }
    
    private final String renderForReceiver(final KotlinType $this$renderForReceiver) {
        String result = this.renderType($this$renderForReceiver);
        if ((this.shouldRenderAsPrettyFunctionType($this$renderForReceiver) && !TypeUtils.isNullableType($this$renderForReceiver)) || $this$renderForReceiver instanceof DefinitelyNotNullType) {
            result = '(' + result + ')';
        }
        return result;
    }
    
    private final void renderContextReceivers(final List<? extends ReceiverParameterDescriptor> contextReceivers, final StringBuilder builder) {
        if (!contextReceivers.isEmpty()) {
            builder.append("context(");
            final Iterator iterator = contextReceivers.iterator();
            int n = 0;
            while (iterator.hasNext()) {
                final int i = n;
                ++n;
                final ReceiverParameterDescriptor contextReceiver = (ReceiverParameterDescriptor)iterator.next();
                this.renderAnnotations(builder, contextReceiver, AnnotationUseSiteTarget.RECEIVER);
                final KotlinType type = contextReceiver.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                final String typeString = this.renderForReceiver(type);
                builder.append(typeString);
                if (i == CollectionsKt__CollectionsKt.getLastIndex((List<?>)contextReceivers)) {
                    builder.append(") ");
                }
                else {
                    builder.append(", ");
                }
            }
        }
    }
    
    private final void renderReceiver(final CallableDescriptor callableDescriptor, final StringBuilder builder) {
        final ReceiverParameterDescriptor receiver = callableDescriptor.getExtensionReceiverParameter();
        if (receiver != null) {
            this.renderAnnotations(builder, receiver, AnnotationUseSiteTarget.RECEIVER);
            final KotlinType type = receiver.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            final String typeString = this.renderForReceiver(type);
            builder.append(typeString).append(".");
        }
    }
    
    private final void renderConstructor(final ConstructorDescriptor constructor, final StringBuilder builder) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_2         /* builder */
        //     2: aload_1         /* constructor */
        //     3: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //     6: aconst_null    
        //     7: iconst_2       
        //     8: aconst_null    
        //     9: invokestatic    kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderAnnotations$default:(Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl;Ljava/lang/StringBuilder;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationUseSiteTarget;ILjava/lang/Object;)V
        //    12: aload_0         /* this */
        //    13: getfield        kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.options:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererOptionsImpl;
        //    16: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererOptionsImpl.getRenderDefaultVisibility:()Z
        //    19: ifne            39
        //    22: aload_1         /* constructor */
        //    23: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getConstructedClass:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    28: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getModality:()Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //    33: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/Modality.SEALED:Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //    36: if_acmpeq       64
        //    39: aload_0         /* this */
        //    40: aload_1         /* constructor */
        //    41: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getVisibility:()Lkotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //    46: dup            
        //    47: ldc_w           "getVisibility(...)"
        //    50: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    53: aload_2         /* builder */
        //    54: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderVisibility:(Lkotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;Ljava/lang/StringBuilder;)Z
        //    57: ifeq            64
        //    60: iconst_1       
        //    61: goto            65
        //    64: iconst_0       
        //    65: istore_3        /* visibilityRendered */
        //    66: aload_0         /* this */
        //    67: aload_1         /* constructor */
        //    68: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    71: aload_2         /* builder */
        //    72: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderMemberKind:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Ljava/lang/StringBuilder;)V
        //    75: aload_0         /* this */
        //    76: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getRenderConstructorKeyword:()Z
        //    79: ifne            95
        //    82: aload_1         /* constructor */
        //    83: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.isPrimary:()Z
        //    88: ifeq            95
        //    91: iload_3         /* visibilityRendered */
        //    92: ifeq            99
        //    95: iconst_1       
        //    96: goto            100
        //    99: iconst_0       
        //   100: istore          constructorKeywordRendered
        //   102: iload           constructorKeywordRendered
        //   104: ifeq            119
        //   107: aload_2         /* builder */
        //   108: aload_0         /* this */
        //   109: ldc_w           "constructor"
        //   112: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderKeyword:(Ljava/lang/String;)Ljava/lang/String;
        //   115: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   118: pop            
        //   119: aload_1         /* constructor */
        //   120: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
        //   125: dup            
        //   126: ldc_w           "getContainingDeclaration(...)"
        //   129: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   132: astore          classDescriptor
        //   134: aload_0         /* this */
        //   135: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getSecondaryConstructorsAsPrimary:()Z
        //   138: ifeq            184
        //   141: iload           constructorKeywordRendered
        //   143: ifeq            154
        //   146: aload_2         /* builder */
        //   147: ldc_w           " "
        //   150: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   153: pop            
        //   154: aload_0         /* this */
        //   155: aload           classDescriptor
        //   157: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   160: aload_2         /* builder */
        //   161: iconst_1       
        //   162: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderName:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Ljava/lang/StringBuilder;Z)V
        //   165: aload_0         /* this */
        //   166: aload_1         /* constructor */
        //   167: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getTypeParameters:()Ljava/util/List;
        //   172: dup            
        //   173: ldc_w           "getTypeParameters(...)"
        //   176: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   179: aload_2         /* builder */
        //   180: iconst_0       
        //   181: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderTypeParameters:(Ljava/util/List;Ljava/lang/StringBuilder;Z)V
        //   184: aload_0         /* this */
        //   185: aload_1         /* constructor */
        //   186: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getValueParameters:()Ljava/util/List;
        //   191: dup            
        //   192: ldc_w           "getValueParameters(...)"
        //   195: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   198: checkcast       Ljava/util/Collection;
        //   201: aload_1         /* constructor */
        //   202: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.hasSynthesizedParameterNames:()Z
        //   207: aload_2         /* builder */
        //   208: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderValueParameters:(Ljava/util/Collection;ZLjava/lang/StringBuilder;)V
        //   211: aload_0         /* this */
        //   212: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getRenderConstructorDelegation:()Z
        //   215: ifeq            458
        //   218: aload_1         /* constructor */
        //   219: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.isPrimary:()Z
        //   224: ifne            458
        //   227: aload           classDescriptor
        //   229: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   232: ifeq            458
        //   235: aload           classDescriptor
        //   237: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   240: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getUnsubstitutedPrimaryConstructor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   245: astore          primaryConstructor
        //   247: aload           primaryConstructor
        //   249: ifnull          458
        //   252: aload           primaryConstructor
        //   254: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getValueParameters:()Ljava/util/List;
        //   259: dup            
        //   260: ldc_w           "getValueParameters(...)"
        //   263: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   266: checkcast       Ljava/lang/Iterable;
        //   269: astore          $this$filter$iv
        //   271: iconst_0       
        //   272: istore          $i$f$filter
        //   274: aload           $this$filter$iv
        //   276: astore          10
        //   278: new             Ljava/util/ArrayList;
        //   281: dup            
        //   282: invokespecial   java/util/ArrayList.<init>:()V
        //   285: checkcast       Ljava/util/Collection;
        //   288: astore          destination$iv$iv
        //   290: iconst_0       
        //   291: istore          $i$f$filterTo
        //   293: aload           $this$filterTo$iv$iv
        //   295: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   300: astore          13
        //   302: aload           13
        //   304: invokeinterface java/util/Iterator.hasNext:()Z
        //   309: ifeq            372
        //   312: aload           13
        //   314: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   319: astore          element$iv$iv
        //   321: aload           element$iv$iv
        //   323: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   326: astore          it
        //   328: iconst_0       
        //   329: istore          $i$a$-filter-DescriptorRendererImpl$renderConstructor$parametersWithoutDefault$1
        //   331: aload           it
        //   333: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //   338: ifne            355
        //   341: aload           it
        //   343: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getVarargElementType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   348: ifnonnull       355
        //   351: iconst_1       
        //   352: goto            356
        //   355: iconst_0       
        //   356: ifeq            302
        //   359: aload           destination$iv$iv
        //   361: aload           element$iv$iv
        //   363: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   368: pop            
        //   369: goto            302
        //   372: aload           destination$iv$iv
        //   374: checkcast       Ljava/util/List;
        //   377: nop            
        //   378: astore          parametersWithoutDefault
        //   380: aload           parametersWithoutDefault
        //   382: checkcast       Ljava/util/Collection;
        //   385: invokeinterface java/util/Collection.isEmpty:()Z
        //   390: ifne            397
        //   393: iconst_1       
        //   394: goto            398
        //   397: iconst_0       
        //   398: ifeq            458
        //   401: aload_2         /* builder */
        //   402: ldc_w           " : "
        //   405: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   408: aload_0         /* this */
        //   409: ldc_w           "this"
        //   412: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderKeyword:(Ljava/lang/String;)Ljava/lang/String;
        //   415: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   418: pop            
        //   419: aload_2         /* builder */
        //   420: aload           parametersWithoutDefault
        //   422: checkcast       Ljava/lang/Iterable;
        //   425: ldc_w           ", "
        //   428: checkcast       Ljava/lang/CharSequence;
        //   431: ldc_w           "("
        //   434: checkcast       Ljava/lang/CharSequence;
        //   437: ldc_w           ")"
        //   440: checkcast       Ljava/lang/CharSequence;
        //   443: iconst_0       
        //   444: aconst_null    
        //   445: getstatic       kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl$$Lambda$3.INSTANCE:Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl$$Lambda$3;
        //   448: bipush          24
        //   450: aconst_null    
        //   451: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   454: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   457: pop            
        //   458: aload_0         /* this */
        //   459: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getSecondaryConstructorsAsPrimary:()Z
        //   462: ifeq            483
        //   465: aload_0         /* this */
        //   466: aload_1         /* constructor */
        //   467: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getTypeParameters:()Ljava/util/List;
        //   472: dup            
        //   473: ldc_w           "getTypeParameters(...)"
        //   476: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   479: aload_2         /* builder */
        //   480: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderWhereSuffix:(Ljava/util/List;Ljava/lang/StringBuilder;)V
        //   483: return         
        //    StackMapTable: 00 11 27 18 40 01 1D 03 40 01 FD 00 12 00 01 FF 00 22 00 06 07 00 02 07 06 54 07 00 8B 00 00 07 02 AD 00 00 1D FF 00 75 00 0E 07 00 02 07 06 54 07 00 8B 00 00 00 00 00 00 00 00 07 01 D0 00 07 01 D9 00 00 FC 00 34 07 01 20 40 01 F8 00 0F FF 00 18 00 08 07 00 02 07 06 54 07 00 8B 00 00 00 00 07 02 3B 00 00 40 01 FF 00 3B 00 03 07 00 02 07 06 54 07 00 8B 00 00 F8 00 18
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void renderWhereSuffix(final List<? extends TypeParameterDescriptor> typeParameters, final StringBuilder builder) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.getWithoutTypeParameters:()Z
        //     4: ifeq            8
        //     7: return         
        //     8: new             Ljava/util/ArrayList;
        //    11: dup            
        //    12: iconst_0       
        //    13: invokespecial   java/util/ArrayList.<init>:(I)V
        //    16: astore_3        /* upperBoundStrings */
        //    17: aload_1         /* typeParameters */
        //    18: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    23: astore          4
        //    25: aload           4
        //    27: invokeinterface java/util/Iterator.hasNext:()Z
        //    32: ifeq            192
        //    35: aload           4
        //    37: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    42: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    45: astore          typeParameter
        //    47: aload           typeParameter
        //    49: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //    54: dup            
        //    55: ldc_w           "getUpperBounds(...)"
        //    58: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    61: checkcast       Ljava/lang/Iterable;
        //    64: iconst_1       
        //    65: invokestatic    kotlin/collections/CollectionsKt.drop:(Ljava/lang/Iterable;I)Ljava/util/List;
        //    68: checkcast       Ljava/lang/Iterable;
        //    71: astore          6
        //    73: nop            
        //    74: iconst_0       
        //    75: istore          $i$f$mapTo
        //    77: aload           $this$mapTo$iv
        //    79: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    84: astore          8
        //    86: aload           8
        //    88: invokeinterface java/util/Iterator.hasNext:()Z
        //    93: ifeq            184
        //    96: aload           8
        //    98: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   103: astore          item$iv
        //   105: aload_3         /* upperBoundStrings */
        //   106: checkcast       Ljava/util/Collection;
        //   109: aload           item$iv
        //   111: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   114: astore          10
        //   116: astore          12
        //   118: iconst_0       
        //   119: istore          $i$a$-mapTo-DescriptorRendererImpl$renderWhereSuffix$1
        //   121: new             Ljava/lang/StringBuilder;
        //   124: dup            
        //   125: invokespecial   java/lang/StringBuilder.<init>:()V
        //   128: aload_0         /* this */
        //   129: aload           typeParameter
        //   131: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   136: dup            
        //   137: ldc             "getName(...)"
        //   139: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   142: iconst_0       
        //   143: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderName:(Lkotlin/reflect/jvm/internal/impl/name/Name;Z)Ljava/lang/String;
        //   146: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   149: ldc_w           " : "
        //   152: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   155: aload_0         /* this */
        //   156: aload           it
        //   158: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   161: aload           it
        //   163: invokevirtual   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/lang/String;
        //   166: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   169: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   172: aload           12
        //   174: swap           
        //   175: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   180: pop            
        //   181: goto            86
        //   184: aload_3         /* upperBoundStrings */
        //   185: checkcast       Ljava/util/Collection;
        //   188: pop            
        //   189: goto            25
        //   192: aload_3         /* upperBoundStrings */
        //   193: checkcast       Ljava/util/Collection;
        //   196: invokeinterface java/util/Collection.isEmpty:()Z
        //   201: ifne            208
        //   204: iconst_1       
        //   205: goto            209
        //   208: iconst_0       
        //   209: ifeq            262
        //   212: aload_2         /* builder */
        //   213: ldc_w           " "
        //   216: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   219: aload_0         /* this */
        //   220: ldc_w           "where"
        //   223: invokespecial   kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererImpl.renderKeyword:(Ljava/lang/String;)Ljava/lang/String;
        //   226: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   229: ldc_w           " "
        //   232: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   235: pop            
        //   236: aload_3         /* upperBoundStrings */
        //   237: checkcast       Ljava/lang/Iterable;
        //   240: aload_2         /* builder */
        //   241: checkcast       Ljava/lang/Appendable;
        //   244: ldc_w           ", "
        //   247: checkcast       Ljava/lang/CharSequence;
        //   250: aconst_null    
        //   251: aconst_null    
        //   252: iconst_0       
        //   253: aconst_null    
        //   254: aconst_null    
        //   255: bipush          124
        //   257: aconst_null    
        //   258: invokestatic    kotlin/collections/CollectionsKt.joinTo$default:(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Appendable;
        //   261: pop            
        //   262: return         
        //    Signature:
        //  (Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;>;Ljava/lang/StringBuilder;)V
        //    StackMapTable: 00 08 08 FF 00 10 00 05 07 00 02 00 07 00 8B 07 04 29 07 01 D9 00 00 FF 00 3C 00 09 07 00 02 00 07 00 8B 07 04 29 07 01 D9 07 02 BD 00 00 07 01 D9 00 00 FF 00 61 00 05 07 00 02 00 07 00 8B 07 04 29 07 01 D9 00 00 FA 00 07 0F 40 01 FF 00 34 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void renderValueParameters(final Collection<? extends ValueParameterDescriptor> parameters, final boolean synthesizedParameterNames, final StringBuilder builder) {
        final boolean includeNames = this.shouldRenderParameterNames(synthesizedParameterNames);
        final int parameterCount = parameters.size();
        this.getValueParametersHandler().appendBeforeValueParameters(parameterCount, builder);
        final Iterator iterator = parameters.iterator();
        int n = 0;
        while (iterator.hasNext()) {
            final int index = n;
            ++n;
            final ValueParameterDescriptor parameter = (ValueParameterDescriptor)iterator.next();
            this.getValueParametersHandler().appendBeforeValueParameter(parameter, index, parameterCount, builder);
            this.renderValueParameter(parameter, includeNames, builder, false);
            this.getValueParametersHandler().appendAfterValueParameter(parameter, index, parameterCount, builder);
        }
        this.getValueParametersHandler().appendAfterValueParameters(parameterCount, builder);
    }
    
    private final boolean shouldRenderParameterNames(final boolean synthesizedParameterNames) {
        return switch (WhenMappings.$EnumSwitchMapping$1[this.getParameterNameRenderingPolicy().ordinal()]) {
            case 1 -> true;
            case 2 -> !synthesizedParameterNames;
            case 3 -> false;
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    private final void renderValueParameter(final ValueParameterDescriptor valueParameter, final boolean includeName, final StringBuilder builder, final boolean topLevel) {
        if (topLevel) {
            builder.append(this.renderKeyword("value-parameter")).append(" ");
        }
        if (this.getVerbose()) {
            builder.append("/*").append(valueParameter.getIndex()).append("*/ ");
        }
        renderAnnotations$default(this, builder, valueParameter, null, 2, null);
        this.renderModifier(builder, valueParameter.isCrossinline(), "crossinline");
        this.renderModifier(builder, valueParameter.isNoinline(), "noinline");
        boolean b = false;
        Label_0156: {
            if (this.getRenderPrimaryConstructorParametersAsProperties()) {
                final CallableDescriptor containingDeclaration = valueParameter.getContainingDeclaration();
                final ClassConstructorDescriptor classConstructorDescriptor = (containingDeclaration instanceof ClassConstructorDescriptor) ? ((ClassConstructorDescriptor)containingDeclaration) : null;
                if (classConstructorDescriptor != null && classConstructorDescriptor.isPrimary()) {
                    b = true;
                    break Label_0156;
                }
            }
            b = false;
        }
        final boolean isPrimaryConstructor = b;
        if (isPrimaryConstructor) {
            this.renderModifier(builder, this.getActualPropertiesInPrimaryConstructor(), "actual");
        }
        this.renderVariable(valueParameter, includeName, builder, topLevel, isPrimaryConstructor);
        final boolean withDefaultValue = this.getDefaultParameterValueRenderer() != null && (this.getDebugMode() ? valueParameter.declaresDefaultValue() : DescriptorUtilsKt.declaresOrInheritsDefaultValue(valueParameter));
        if (withDefaultValue) {
            final StringBuilder append = new StringBuilder().append(" = ");
            final Function1<ValueParameterDescriptor, String> defaultParameterValueRenderer = this.getDefaultParameterValueRenderer();
            Intrinsics.checkNotNull(defaultParameterValueRenderer);
            builder.append(append.append(defaultParameterValueRenderer.invoke(valueParameter)).toString());
        }
    }
    
    private final void renderValVarPrefix(final VariableDescriptor variable, final StringBuilder builder, final boolean isInPrimaryConstructor) {
        if (isInPrimaryConstructor || !(variable instanceof ValueParameterDescriptor)) {
            builder.append(this.renderKeyword(variable.isVar() ? "var" : "val")).append(" ");
        }
    }
    
    static /* synthetic */ void renderValVarPrefix$default(final DescriptorRendererImpl descriptorRendererImpl, final VariableDescriptor variable, final StringBuilder builder, boolean isInPrimaryConstructor, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            isInPrimaryConstructor = false;
        }
        descriptorRendererImpl.renderValVarPrefix(variable, builder, isInPrimaryConstructor);
    }
    
    private final void renderVariable(final VariableDescriptor variable, final boolean includeName, final StringBuilder builder, final boolean topLevel, final boolean isInPrimaryConstructor) {
        final KotlinType type = variable.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        final KotlinType realType = type;
        final ValueParameterDescriptor valueParameterDescriptor = (variable instanceof ValueParameterDescriptor) ? ((ValueParameterDescriptor)variable) : null;
        final KotlinType varargElementType = (valueParameterDescriptor != null) ? valueParameterDescriptor.getVarargElementType() : null;
        KotlinType kotlinType;
        if ((kotlinType = varargElementType) == null) {
            kotlinType = realType;
        }
        final KotlinType typeToRender = kotlinType;
        this.renderModifier(builder, varargElementType != null, "vararg");
        if (isInPrimaryConstructor || (topLevel && !this.getStartFromName())) {
            this.renderValVarPrefix(variable, builder, isInPrimaryConstructor);
        }
        if (includeName) {
            this.renderName(variable, builder, topLevel);
            builder.append(": ");
        }
        builder.append(this.renderType(typeToRender));
        this.renderInitializer(variable, builder);
        if (this.getVerbose() && varargElementType != null) {
            builder.append(" /*").append(this.renderType(realType)).append("*/");
        }
    }
    
    private final void renderProperty(final PropertyDescriptor property, final StringBuilder builder) {
        if (!this.getStartFromName()) {
            if (!this.getStartFromDeclarationKeyword()) {
                final List<ReceiverParameterDescriptor> contextReceiverParameters = property.getContextReceiverParameters();
                Intrinsics.checkNotNullExpressionValue(contextReceiverParameters, "getContextReceiverParameters(...)");
                this.renderContextReceivers(contextReceiverParameters, builder);
                this.renderPropertyAnnotations(property, builder);
                final DescriptorVisibility visibility = property.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                this.renderVisibility(visibility, builder);
                this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.CONST) && property.isConst(), "const");
                this.renderMemberModifiers(property, builder);
                this.renderModalityForCallable(property, builder);
                this.renderOverride(property, builder);
                this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.LATEINIT) && property.isLateInit(), "lateinit");
                this.renderMemberKind(property, builder);
            }
            renderValVarPrefix$default(this, property, builder, false, 4, null);
            final List<TypeParameterDescriptor> typeParameters = property.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            this.renderTypeParameters(typeParameters, builder, true);
            this.renderReceiver(property, builder);
        }
        this.renderName(property, builder, true);
        final StringBuilder append = builder.append(": ");
        final KotlinType type = property.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        append.append(this.renderType(type));
        this.renderReceiverAfterName(property, builder);
        this.renderInitializer(property, builder);
        final List<TypeParameterDescriptor> typeParameters2 = property.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
        this.renderWhereSuffix(typeParameters2, builder);
    }
    
    private final void renderPropertyAnnotations(final PropertyDescriptor property, final StringBuilder builder) {
        if (!this.getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            return;
        }
        renderAnnotations$default(this, builder, property, null, 2, null);
        final FieldDescriptor backingField = property.getBackingField();
        if (backingField != null) {
            final FieldDescriptor it = backingField;
            final int n = 0;
            this.renderAnnotations(builder, it, AnnotationUseSiteTarget.FIELD);
        }
        final FieldDescriptor delegateField = property.getDelegateField();
        if (delegateField != null) {
            final FieldDescriptor it = delegateField;
            final int n2 = 0;
            this.renderAnnotations(builder, it, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
        }
        if (this.getPropertyAccessorRenderingPolicy() == PropertyAccessorRenderingPolicy.NONE) {
            final PropertyGetterDescriptor getter = property.getGetter();
            if (getter != null) {
                final PropertyGetterDescriptor it2 = getter;
                final int n3 = 0;
                this.renderAnnotations(builder, it2, AnnotationUseSiteTarget.PROPERTY_GETTER);
            }
            final PropertySetterDescriptor setter2 = property.getSetter();
            if (setter2 != null) {
                final PropertySetterDescriptor setter = setter2;
                final int n4 = 0;
                final PropertySetterDescriptor it3 = setter;
                final int n5 = 0;
                this.renderAnnotations(builder, it3, AnnotationUseSiteTarget.PROPERTY_SETTER);
                final List<ValueParameterDescriptor> valueParameters = setter.getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
                final ValueParameterDescriptor it4 = (ValueParameterDescriptor)CollectionsKt___CollectionsKt.single((List<?>)valueParameters);
                final int n6 = 0;
                Intrinsics.checkNotNull(it4);
                this.renderAnnotations(builder, it4, AnnotationUseSiteTarget.SETTER_PARAMETER);
            }
        }
    }
    
    private final void renderInitializer(final VariableDescriptor variable, final StringBuilder builder) {
        if (this.getIncludePropertyConstant()) {
            final ConstantValue<?> compileTimeInitializer = variable.getCompileTimeInitializer();
            if (compileTimeInitializer != null) {
                final ConstantValue constant = compileTimeInitializer;
                final int n = 0;
                final String renderedConstant = this.renderConstant(constant);
                if (renderedConstant != null) {
                    builder.append(" = ").append(this.escape(renderedConstant));
                }
            }
        }
    }
    
    private final void renderTypeAlias(final TypeAliasDescriptor typeAlias, final StringBuilder builder) {
        renderAnnotations$default(this, builder, typeAlias, null, 2, null);
        final DescriptorVisibility visibility = typeAlias.getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        this.renderVisibility(visibility, builder);
        this.renderMemberModifiers(typeAlias, builder);
        builder.append(this.renderKeyword("typealias")).append(" ");
        this.renderName(typeAlias, builder, true);
        final List<TypeParameterDescriptor> declaredTypeParameters = typeAlias.getDeclaredTypeParameters();
        Intrinsics.checkNotNullExpressionValue(declaredTypeParameters, "getDeclaredTypeParameters(...)");
        this.renderTypeParameters(declaredTypeParameters, builder, false);
        this.renderCapturedTypeParametersIfRequired(typeAlias, builder);
        builder.append(" = ").append(this.renderType(typeAlias.getUnderlyingType()));
    }
    
    private final void renderCapturedTypeParametersIfRequired(final ClassifierDescriptorWithTypeParameters classifier, final StringBuilder builder) {
        final List<TypeParameterDescriptor> declaredTypeParameters = classifier.getDeclaredTypeParameters();
        Intrinsics.checkNotNullExpressionValue(declaredTypeParameters, "getDeclaredTypeParameters(...)");
        final List typeParameters = declaredTypeParameters;
        final List<TypeParameterDescriptor> parameters = classifier.getTypeConstructor().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        final List typeConstructorParameters = parameters;
        if (this.getVerbose() && classifier.isInner() && typeConstructorParameters.size() > typeParameters.size()) {
            builder.append(" /*captured type parameters: ");
            this.renderTypeParameterList(builder, typeConstructorParameters.subList(typeParameters.size(), typeConstructorParameters.size()));
            builder.append("*/");
        }
    }
    
    private final void renderClass(final ClassDescriptor klass, final StringBuilder builder) {
        final boolean isEnumEntry = klass.getKind() == ClassKind.ENUM_ENTRY;
        if (!this.getStartFromName()) {
            final List<ReceiverParameterDescriptor> contextReceivers = klass.getContextReceivers();
            Intrinsics.checkNotNullExpressionValue(contextReceivers, "getContextReceivers(...)");
            this.renderContextReceivers(contextReceivers, builder);
            renderAnnotations$default(this, builder, klass, null, 2, null);
            if (!isEnumEntry) {
                final DescriptorVisibility visibility = klass.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                this.renderVisibility(visibility, builder);
            }
            if ((klass.getKind() != ClassKind.INTERFACE || klass.getModality() != Modality.ABSTRACT) && (!klass.getKind().isSingleton() || klass.getModality() != Modality.FINAL)) {
                final Modality modality = klass.getModality();
                Intrinsics.checkNotNullExpressionValue(modality, "getModality(...)");
                this.renderModality(modality, builder, this.implicitModalityWithoutExtensions(klass));
            }
            this.renderMemberModifiers(klass, builder);
            this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.INNER) && klass.isInner(), "inner");
            this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.DATA) && klass.isData(), "data");
            this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.INLINE) && klass.isInline(), "inline");
            this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.VALUE) && klass.isValue(), "value");
            this.renderModifier(builder, this.getModifiers().contains(DescriptorRendererModifier.FUN) && klass.isFun(), "fun");
            this.renderClassKindPrefix(klass, builder);
        }
        if (!DescriptorUtils.isCompanionObject(klass)) {
            if (!this.getStartFromName()) {
                this.renderSpaceIfNeeded(builder);
            }
            this.renderName(klass, builder, true);
        }
        else {
            this.renderCompanionObjectName(klass, builder);
        }
        if (isEnumEntry) {
            return;
        }
        final List<TypeParameterDescriptor> declaredTypeParameters = klass.getDeclaredTypeParameters();
        Intrinsics.checkNotNullExpressionValue(declaredTypeParameters, "getDeclaredTypeParameters(...)");
        final List typeParameters = declaredTypeParameters;
        this.renderTypeParameters(typeParameters, builder, false);
        this.renderCapturedTypeParametersIfRequired(klass, builder);
        if (!klass.getKind().isSingleton() && this.getClassWithPrimaryConstructor()) {
            final ClassConstructorDescriptor primaryConstructor = klass.getUnsubstitutedPrimaryConstructor();
            if (primaryConstructor != null) {
                builder.append(" ");
                renderAnnotations$default(this, builder, primaryConstructor, null, 2, null);
                final DescriptorVisibility visibility2 = primaryConstructor.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility2, "getVisibility(...)");
                this.renderVisibility(visibility2, builder);
                builder.append(this.renderKeyword("constructor"));
                final List<ValueParameterDescriptor> valueParameters = primaryConstructor.getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
                this.renderValueParameters(valueParameters, primaryConstructor.hasSynthesizedParameterNames(), builder);
            }
        }
        this.renderSuperTypes(klass, builder);
        this.renderWhereSuffix(typeParameters, builder);
    }
    
    private final void renderSuperTypes(final ClassDescriptor klass, final StringBuilder builder) {
        if (this.getWithoutSuperTypes()) {
            return;
        }
        if (KotlinBuiltIns.isNothing(klass.getDefaultType())) {
            return;
        }
        final Collection<KotlinType> supertypes2 = klass.getTypeConstructor().getSupertypes();
        Intrinsics.checkNotNullExpressionValue(supertypes2, "getSupertypes(...)");
        final Collection supertypes = supertypes2;
        if (supertypes.isEmpty() || (supertypes.size() == 1 && KotlinBuiltIns.isAnyOrNullableAny(supertypes.iterator().next()))) {
            return;
        }
        this.renderSpaceIfNeeded(builder);
        builder.append(": ");
        CollectionsKt___CollectionsKt.joinTo$default(supertypes, builder, ", ", null, null, 0, null, new DescriptorRendererImpl$$Lambda$4(this), 60, null);
    }
    
    private final void renderClassKindPrefix(final ClassDescriptor klass, final StringBuilder builder) {
        builder.append(this.renderKeyword(DescriptorRenderer.Companion.getClassifierKindPrefix(klass)));
    }
    
    private final void renderPackageView(final PackageViewDescriptor packageView, final StringBuilder builder) {
        this.renderPackageHeader(packageView.getFqName(), "package", builder);
        if (this.getDebugMode()) {
            builder.append(" in context of ");
            this.renderName(packageView.getModule(), builder, false);
        }
    }
    
    private final void renderPackageFragment(final PackageFragmentDescriptor fragment, final StringBuilder builder) {
        this.renderPackageHeader(fragment.getFqName(), "package-fragment", builder);
        if (this.getDebugMode()) {
            builder.append(" in ");
            this.renderName(fragment.getContainingDeclaration(), builder, false);
        }
    }
    
    private final void renderPackageHeader(final FqName fqName, final String fragmentOrView, final StringBuilder builder) {
        builder.append(this.renderKeyword(fragmentOrView));
        final String fqNameString = this.renderFqName(fqName.toUnsafe());
        if (fqNameString.length() > 0) {
            builder.append(" ");
            builder.append(fqNameString);
        }
    }
    
    private final void renderAccessorModifiers(final PropertyAccessorDescriptor descriptor, final StringBuilder builder) {
        this.renderMemberModifiers(descriptor, builder);
    }
    
    private final void renderSpaceIfNeeded(final StringBuilder builder) {
        final int length = builder.length();
        if (length == 0 || builder.charAt() != ' ') {
            builder.append(' ');
        }
    }
    
    private final boolean overridesSomething(final CallableMemberDescriptor callable) {
        return !callable.getOverriddenDescriptors().isEmpty();
    }
    
    @NotNull
    public ClassifierNamePolicy getClassifierNamePolicy() {
        return this.options.getClassifierNamePolicy();
    }
    
    @Override
    public void setClassifierNamePolicy(@NotNull final ClassifierNamePolicy <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.options.setClassifierNamePolicy(<set-?>);
    }
    
    public boolean getWithDefinedIn() {
        return this.options.getWithDefinedIn();
    }
    
    @Override
    public void setWithDefinedIn(final boolean <set-?>) {
        this.options.setWithDefinedIn(<set-?>);
    }
    
    public boolean getWithSourceFileForTopLevel() {
        return this.options.getWithSourceFileForTopLevel();
    }
    
    @NotNull
    public Set<DescriptorRendererModifier> getModifiers() {
        return this.options.getModifiers();
    }
    
    @Override
    public void setModifiers(@NotNull final Set<? extends DescriptorRendererModifier> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.options.setModifiers(<set-?>);
    }
    
    public boolean getStartFromName() {
        return this.options.getStartFromName();
    }
    
    @Override
    public void setStartFromName(final boolean <set-?>) {
        this.options.setStartFromName(<set-?>);
    }
    
    public boolean getStartFromDeclarationKeyword() {
        return this.options.getStartFromDeclarationKeyword();
    }
    
    @Override
    public boolean getDebugMode() {
        return this.options.getDebugMode();
    }
    
    @Override
    public void setDebugMode(final boolean <set-?>) {
        this.options.setDebugMode(<set-?>);
    }
    
    public boolean getClassWithPrimaryConstructor() {
        return this.options.getClassWithPrimaryConstructor();
    }
    
    public boolean getVerbose() {
        return this.options.getVerbose();
    }
    
    @Override
    public void setVerbose(final boolean <set-?>) {
        this.options.setVerbose(<set-?>);
    }
    
    public boolean getUnitReturnType() {
        return this.options.getUnitReturnType();
    }
    
    @Override
    public boolean getEnhancedTypes() {
        return this.options.getEnhancedTypes();
    }
    
    public boolean getWithoutReturnType() {
        return this.options.getWithoutReturnType();
    }
    
    public boolean getNormalizedVisibilities() {
        return this.options.getNormalizedVisibilities();
    }
    
    public boolean getRenderDefaultVisibility() {
        return this.options.getRenderDefaultVisibility();
    }
    
    public boolean getRenderDefaultModality() {
        return this.options.getRenderDefaultModality();
    }
    
    public boolean getRenderConstructorDelegation() {
        return this.options.getRenderConstructorDelegation();
    }
    
    public boolean getRenderPrimaryConstructorParametersAsProperties() {
        return this.options.getRenderPrimaryConstructorParametersAsProperties();
    }
    
    public boolean getActualPropertiesInPrimaryConstructor() {
        return this.options.getActualPropertiesInPrimaryConstructor();
    }
    
    public boolean getUninferredTypeParameterAsName() {
        return this.options.getUninferredTypeParameterAsName();
    }
    
    @NotNull
    public OverrideRenderingPolicy getOverrideRenderingPolicy() {
        return this.options.getOverrideRenderingPolicy();
    }
    
    @NotNull
    public ValueParametersHandler getValueParametersHandler() {
        return this.options.getValueParametersHandler();
    }
    
    @NotNull
    public RenderingFormat getTextFormat() {
        return this.options.getTextFormat();
    }
    
    @Override
    public void setTextFormat(@NotNull final RenderingFormat <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.options.setTextFormat(<set-?>);
    }
    
    @NotNull
    public Set<FqName> getExcludedAnnotationClasses() {
        return this.options.getExcludedAnnotationClasses();
    }
    
    @NotNull
    @Override
    public Set<FqName> getExcludedTypeAnnotationClasses() {
        return this.options.getExcludedTypeAnnotationClasses();
    }
    
    @Override
    public void setExcludedTypeAnnotationClasses(@NotNull final Set<FqName> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.options.setExcludedTypeAnnotationClasses(<set-?>);
    }
    
    @Nullable
    public Function1<AnnotationDescriptor, Boolean> getAnnotationFilter() {
        return this.options.getAnnotationFilter();
    }
    
    public boolean getEachAnnotationOnNewLine() {
        return this.options.getEachAnnotationOnNewLine();
    }
    
    @NotNull
    @Override
    public AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy() {
        return this.options.getAnnotationArgumentsRenderingPolicy();
    }
    
    @Override
    public void setAnnotationArgumentsRenderingPolicy(@NotNull final AnnotationArgumentsRenderingPolicy <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.options.setAnnotationArgumentsRenderingPolicy(<set-?>);
    }
    
    public boolean getIncludeAnnotationArguments() {
        return this.options.getIncludeAnnotationArguments();
    }
    
    public boolean getIncludeEmptyAnnotationArguments() {
        return this.options.getIncludeEmptyAnnotationArguments();
    }
    
    public boolean getBoldOnlyForNamesInHtml() {
        return this.options.getBoldOnlyForNamesInHtml();
    }
    
    public boolean getIncludePropertyConstant() {
        return this.options.getIncludePropertyConstant();
    }
    
    @NotNull
    public ParameterNameRenderingPolicy getParameterNameRenderingPolicy() {
        return this.options.getParameterNameRenderingPolicy();
    }
    
    @Override
    public void setParameterNameRenderingPolicy(@NotNull final ParameterNameRenderingPolicy <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.options.setParameterNameRenderingPolicy(<set-?>);
    }
    
    public boolean getWithoutTypeParameters() {
        return this.options.getWithoutTypeParameters();
    }
    
    @Override
    public void setWithoutTypeParameters(final boolean <set-?>) {
        this.options.setWithoutTypeParameters(<set-?>);
    }
    
    public boolean getReceiverAfterName() {
        return this.options.getReceiverAfterName();
    }
    
    @Override
    public void setReceiverAfterName(final boolean <set-?>) {
        this.options.setReceiverAfterName(<set-?>);
    }
    
    public boolean getRenderCompanionObjectName() {
        return this.options.getRenderCompanionObjectName();
    }
    
    @Override
    public void setRenderCompanionObjectName(final boolean <set-?>) {
        this.options.setRenderCompanionObjectName(<set-?>);
    }
    
    public boolean getWithoutSuperTypes() {
        return this.options.getWithoutSuperTypes();
    }
    
    @Override
    public void setWithoutSuperTypes(final boolean <set-?>) {
        this.options.setWithoutSuperTypes(<set-?>);
    }
    
    @NotNull
    public Function1<KotlinType, KotlinType> getTypeNormalizer() {
        return this.options.getTypeNormalizer();
    }
    
    @Nullable
    public Function1<ValueParameterDescriptor, String> getDefaultParameterValueRenderer() {
        return this.options.getDefaultParameterValueRenderer();
    }
    
    public boolean getSecondaryConstructorsAsPrimary() {
        return this.options.getSecondaryConstructorsAsPrimary();
    }
    
    @NotNull
    public PropertyAccessorRenderingPolicy getPropertyAccessorRenderingPolicy() {
        return this.options.getPropertyAccessorRenderingPolicy();
    }
    
    public boolean getRenderDefaultAnnotationArguments() {
        return this.options.getRenderDefaultAnnotationArguments();
    }
    
    public boolean getAlwaysRenderModifiers() {
        return this.options.getAlwaysRenderModifiers();
    }
    
    public boolean getRenderConstructorKeyword() {
        return this.options.getRenderConstructorKeyword();
    }
    
    public boolean getRenderUnabbreviatedType() {
        return this.options.getRenderUnabbreviatedType();
    }
    
    public boolean getRenderTypeExpansions() {
        return this.options.getRenderTypeExpansions();
    }
    
    public boolean getRenderAbbreviatedTypeComments() {
        return this.options.getRenderAbbreviatedTypeComments();
    }
    
    public boolean getIncludeAdditionalModifiers() {
        return this.options.getIncludeAdditionalModifiers();
    }
    
    public boolean getParameterNamesInFunctionalTypes() {
        return this.options.getParameterNamesInFunctionalTypes();
    }
    
    public boolean getPresentableUnresolvedTypes() {
        return this.options.getPresentableUnresolvedTypes();
    }
    
    public boolean getInformativeErrorType() {
        return this.options.getInformativeErrorType();
    }
    
    private static final Unit functionTypeAnnotationsRenderer_delegate$lambda$1$lambda$0(final DescriptorRendererOptions $this$withOptions) {
        Intrinsics.checkNotNullParameter($this$withOptions, "$this$withOptions");
        $this$withOptions.setExcludedTypeAnnotationClasses(SetsKt___SetsKt.plus((Set<? extends FqName>)$this$withOptions.getExcludedTypeAnnotationClasses(), (Iterable<? extends FqName>)CollectionsKt__CollectionsKt.listOf(new FqName[] { StandardNames.FqNames.extensionFunctionType, StandardNames.FqNames.contextFunctionTypeParams })));
        return Unit.INSTANCE;
    }
    
    private static final DescriptorRendererImpl functionTypeAnnotationsRenderer_delegate$lambda$1(final DescriptorRendererImpl this$0) {
        final DescriptorRenderer withOptions = this$0.withOptions(DescriptorRendererImpl$$Lambda$5.INSTANCE);
        Intrinsics.checkNotNull(withOptions, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        return (DescriptorRendererImpl)withOptions;
    }
    
    private static final Object renderTypeConstructor$lambda$8(final KotlinType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (it instanceof StubTypeForBuilderInference) ? ((StubTypeForBuilderInference)it).getOriginalTypeVariable() : it;
    }
    
    private static final CharSequence appendTypeProjections$lambda$10(final DescriptorRendererImpl this$0, final TypeProjection it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CharSequence charSequence;
        if (it.isStarProjection()) {
            charSequence = "*";
        }
        else {
            final KotlinType type2 = it.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            final String type = this$0.renderType(type2);
            charSequence = ((it.getProjectionKind() == Variance.INVARIANT) ? type : new StringBuilder().append(it.getProjectionKind()).append(' ').append(type).toString());
        }
        return charSequence;
    }
    
    private static final CharSequence renderConstructor$lambda$26(final ValueParameterDescriptor it) {
        return "";
    }
    
    private static final CharSequence renderSuperTypes$lambda$36(final DescriptorRendererImpl this$0, final KotlinType it) {
        Intrinsics.checkNotNull(it);
        return this$0.renderType(it);
    }
    
    private final class RenderDeclarationDescriptorVisitor implements DeclarationDescriptorVisitor<Unit, StringBuilder>
    {
        public RenderDeclarationDescriptorVisitor() {
        }
        
        public void visitValueParameterDescriptor(@NotNull final ValueParameterDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.renderValueParameter(descriptor, true, builder, true);
        }
        
        public void visitPropertyDescriptor(@NotNull final PropertyDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.renderProperty(descriptor, builder);
        }
        
        public void visitPropertyGetterDescriptor(@NotNull final PropertyGetterDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            this.visitPropertyAccessorDescriptor(descriptor, builder, "getter");
        }
        
        public void visitPropertySetterDescriptor(@NotNull final PropertySetterDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            this.visitPropertyAccessorDescriptor(descriptor, builder, "setter");
        }
        
        private final void visitPropertyAccessorDescriptor(final PropertyAccessorDescriptor descriptor, final StringBuilder builder, final String kind) {
            switch (WhenMappings.$EnumSwitchMapping$0[DescriptorRendererImpl.this.getPropertyAccessorRenderingPolicy().ordinal()]) {
                case 1: {
                    DescriptorRendererImpl.this.renderAccessorModifiers(descriptor, builder);
                    builder.append(kind + " for ");
                    final DescriptorRendererImpl this$0 = DescriptorRendererImpl.this;
                    final PropertyDescriptor correspondingProperty = descriptor.getCorrespondingProperty();
                    Intrinsics.checkNotNullExpressionValue(correspondingProperty, "getCorrespondingProperty(...)");
                    this$0.renderProperty(correspondingProperty, builder);
                    break;
                }
                case 2: {
                    this.visitFunctionDescriptor((FunctionDescriptor)descriptor, builder);
                    break;
                }
                case 3: {
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        
        public void visitFunctionDescriptor(@NotNull final FunctionDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.renderFunction(descriptor, builder);
        }
        
        public void visitReceiverParameterDescriptor(@NotNull final ReceiverParameterDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.append(descriptor.getName());
        }
        
        public void visitConstructorDescriptor(@NotNull final ConstructorDescriptor constructorDescriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(constructorDescriptor, "constructorDescriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.renderConstructor(constructorDescriptor, builder);
        }
        
        public void visitTypeParameterDescriptor(@NotNull final TypeParameterDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.renderTypeParameter(descriptor, builder, true);
        }
        
        public void visitPackageFragmentDescriptor(@NotNull final PackageFragmentDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.renderPackageFragment(descriptor, builder);
        }
        
        public void visitPackageViewDescriptor(@NotNull final PackageViewDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.renderPackageView(descriptor, builder);
        }
        
        public void visitModuleDeclaration(@NotNull final ModuleDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.renderName(descriptor, builder, true);
        }
        
        public void visitClassDescriptor(@NotNull final ClassDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.renderClass(descriptor, builder);
        }
        
        public void visitTypeAliasDescriptor(@NotNull final TypeAliasDescriptor descriptor, @NotNull final StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.renderTypeAlias(descriptor, builder);
        }
    }
}
