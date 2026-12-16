// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.MutablePropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.MutablePropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.properties.ObservableProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.properties.Delegates;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.properties.ReadWriteProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nDescriptorRendererOptionsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorRendererOptionsImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererOptionsImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Delegates.kt\nkotlin/properties/Delegates\n*L\n1#1,136:1\n1#2:137\n51#3,3:138\n*S KotlinDebug\n*F\n+ 1 DescriptorRendererOptionsImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererOptionsImpl\n*L\n61#1:138,3\n*E\n" })
public final class DescriptorRendererOptionsImpl implements DescriptorRendererOptions
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    private boolean isLocked;
    @NotNull
    private final ReadWriteProperty classifierNamePolicy$delegate;
    @NotNull
    private final ReadWriteProperty withDefinedIn$delegate;
    @NotNull
    private final ReadWriteProperty withSourceFileForTopLevel$delegate;
    @NotNull
    private final ReadWriteProperty modifiers$delegate;
    @NotNull
    private final ReadWriteProperty startFromName$delegate;
    @NotNull
    private final ReadWriteProperty startFromDeclarationKeyword$delegate;
    @NotNull
    private final ReadWriteProperty debugMode$delegate;
    @NotNull
    private final ReadWriteProperty classWithPrimaryConstructor$delegate;
    @NotNull
    private final ReadWriteProperty verbose$delegate;
    @NotNull
    private final ReadWriteProperty unitReturnType$delegate;
    @NotNull
    private final ReadWriteProperty withoutReturnType$delegate;
    @NotNull
    private final ReadWriteProperty enhancedTypes$delegate;
    @NotNull
    private final ReadWriteProperty normalizedVisibilities$delegate;
    @NotNull
    private final ReadWriteProperty renderDefaultVisibility$delegate;
    @NotNull
    private final ReadWriteProperty renderDefaultModality$delegate;
    @NotNull
    private final ReadWriteProperty renderConstructorDelegation$delegate;
    @NotNull
    private final ReadWriteProperty renderPrimaryConstructorParametersAsProperties$delegate;
    @NotNull
    private final ReadWriteProperty actualPropertiesInPrimaryConstructor$delegate;
    @NotNull
    private final ReadWriteProperty uninferredTypeParameterAsName$delegate;
    @NotNull
    private final ReadWriteProperty includePropertyConstant$delegate;
    @NotNull
    private final ReadWriteProperty propertyConstantRenderer$delegate;
    @NotNull
    private final ReadWriteProperty withoutTypeParameters$delegate;
    @NotNull
    private final ReadWriteProperty withoutSuperTypes$delegate;
    @NotNull
    private final ReadWriteProperty typeNormalizer$delegate;
    @NotNull
    private final ReadWriteProperty defaultParameterValueRenderer$delegate;
    @NotNull
    private final ReadWriteProperty secondaryConstructorsAsPrimary$delegate;
    @NotNull
    private final ReadWriteProperty overrideRenderingPolicy$delegate;
    @NotNull
    private final ReadWriteProperty valueParametersHandler$delegate;
    @NotNull
    private final ReadWriteProperty textFormat$delegate;
    @NotNull
    private final ReadWriteProperty parameterNameRenderingPolicy$delegate;
    @NotNull
    private final ReadWriteProperty receiverAfterName$delegate;
    @NotNull
    private final ReadWriteProperty renderCompanionObjectName$delegate;
    @NotNull
    private final ReadWriteProperty propertyAccessorRenderingPolicy$delegate;
    @NotNull
    private final ReadWriteProperty renderDefaultAnnotationArguments$delegate;
    @NotNull
    private final ReadWriteProperty eachAnnotationOnNewLine$delegate;
    @NotNull
    private final ReadWriteProperty excludedAnnotationClasses$delegate;
    @NotNull
    private final ReadWriteProperty excludedTypeAnnotationClasses$delegate;
    @NotNull
    private final ReadWriteProperty annotationFilter$delegate;
    @NotNull
    private final ReadWriteProperty annotationArgumentsRenderingPolicy$delegate;
    @NotNull
    private final ReadWriteProperty alwaysRenderModifiers$delegate;
    @NotNull
    private final ReadWriteProperty renderConstructorKeyword$delegate;
    @NotNull
    private final ReadWriteProperty renderUnabbreviatedType$delegate;
    @NotNull
    private final ReadWriteProperty renderTypeExpansions$delegate;
    @NotNull
    private final ReadWriteProperty includeAdditionalModifiers$delegate;
    @NotNull
    private final ReadWriteProperty parameterNamesInFunctionalTypes$delegate;
    @NotNull
    private final ReadWriteProperty renderFunctionContracts$delegate;
    @NotNull
    private final ReadWriteProperty presentableUnresolvedTypes$delegate;
    @NotNull
    private final ReadWriteProperty boldOnlyForNamesInHtml$delegate;
    @NotNull
    private final ReadWriteProperty informativeErrorType$delegate;
    
    public DescriptorRendererOptionsImpl() {
        this.classifierNamePolicy$delegate = this.property(ClassifierNamePolicy.SOURCE_CODE_QUALIFIED.INSTANCE);
        this.withDefinedIn$delegate = this.property(true);
        this.withSourceFileForTopLevel$delegate = this.property(true);
        this.modifiers$delegate = this.property(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS);
        this.startFromName$delegate = this.property(false);
        this.startFromDeclarationKeyword$delegate = this.property(false);
        this.debugMode$delegate = this.property(false);
        this.classWithPrimaryConstructor$delegate = this.property(false);
        this.verbose$delegate = this.property(false);
        this.unitReturnType$delegate = this.property(true);
        this.withoutReturnType$delegate = this.property(false);
        this.enhancedTypes$delegate = this.property(false);
        this.normalizedVisibilities$delegate = this.property(false);
        this.renderDefaultVisibility$delegate = this.property(true);
        this.renderDefaultModality$delegate = this.property(true);
        this.renderConstructorDelegation$delegate = this.property(false);
        this.renderPrimaryConstructorParametersAsProperties$delegate = this.property(false);
        this.actualPropertiesInPrimaryConstructor$delegate = this.property(false);
        this.uninferredTypeParameterAsName$delegate = this.property(false);
        this.includePropertyConstant$delegate = this.property(false);
        this.propertyConstantRenderer$delegate = this.property((Object)null);
        this.withoutTypeParameters$delegate = this.property(false);
        this.withoutSuperTypes$delegate = this.property(false);
        this.typeNormalizer$delegate = this.property(DescriptorRendererOptionsImpl$$Lambda$0.INSTANCE);
        this.defaultParameterValueRenderer$delegate = this.property(DescriptorRendererOptionsImpl$$Lambda$1.INSTANCE);
        this.secondaryConstructorsAsPrimary$delegate = this.property(true);
        this.overrideRenderingPolicy$delegate = this.property(OverrideRenderingPolicy.RENDER_OPEN);
        this.valueParametersHandler$delegate = this.property(DescriptorRenderer.ValueParametersHandler.DEFAULT.INSTANCE);
        this.textFormat$delegate = this.property(RenderingFormat.PLAIN);
        this.parameterNameRenderingPolicy$delegate = this.property(ParameterNameRenderingPolicy.ALL);
        this.receiverAfterName$delegate = this.property(false);
        this.renderCompanionObjectName$delegate = this.property(false);
        this.propertyAccessorRenderingPolicy$delegate = this.property(PropertyAccessorRenderingPolicy.DEBUG);
        this.renderDefaultAnnotationArguments$delegate = this.property(false);
        this.eachAnnotationOnNewLine$delegate = this.property(false);
        this.excludedAnnotationClasses$delegate = this.property(SetsKt__SetsKt.emptySet());
        this.excludedTypeAnnotationClasses$delegate = this.property(ExcludedTypeAnnotations.INSTANCE.getInternalAnnotationsForResolve());
        this.annotationFilter$delegate = this.property((Object)null);
        this.annotationArgumentsRenderingPolicy$delegate = this.property(AnnotationArgumentsRenderingPolicy.NO_ARGUMENTS);
        this.alwaysRenderModifiers$delegate = this.property(false);
        this.renderConstructorKeyword$delegate = this.property(true);
        this.renderUnabbreviatedType$delegate = this.property(true);
        this.renderTypeExpansions$delegate = this.property(false);
        this.includeAdditionalModifiers$delegate = this.property(true);
        this.parameterNamesInFunctionalTypes$delegate = this.property(true);
        this.renderFunctionContracts$delegate = this.property(false);
        this.presentableUnresolvedTypes$delegate = this.property(false);
        this.boldOnlyForNamesInHtml$delegate = this.property(false);
        this.informativeErrorType$delegate = this.property(true);
    }
    
    public final boolean isLocked() {
        return this.isLocked;
    }
    
    public final void lock() {
        final boolean b = !this.isLocked;
        if (_Assertions.ENABLED && !b) {
            throw new AssertionError((Object)"Assertion failed");
        }
        this.isLocked = true;
    }
    
    @NotNull
    public final DescriptorRendererOptionsImpl copy() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererOptionsImpl.<init>:()V
        //     7: astore_1        /* copy */
        //     8: aload_0         /* this */
        //     9: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    12: invokevirtual   java/lang/Class.getDeclaredFields:()[Ljava/lang/reflect/Field;
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ArrayIteratorKt.iterator:([Ljava/lang/Object;)Ljava/util/Iterator;
        //    18: astore_2       
        //    19: aload_2        
        //    20: invokeinterface java/util/Iterator.hasNext:()Z
        //    25: ifeq            345
        //    28: aload_2        
        //    29: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    34: checkcast       Ljava/lang/reflect/Field;
        //    37: astore_3        /* field */
        //    38: aload_3         /* field */
        //    39: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //    42: bipush          8
        //    44: iand           
        //    45: ifne            19
        //    48: aload_3         /* field */
        //    49: iconst_1       
        //    50: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //    53: aload_3         /* field */
        //    54: aload_0         /* this */
        //    55: invokevirtual   java/lang/reflect/Field.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    58: astore          6
        //    60: aload           6
        //    62: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/properties/ObservableProperty;
        //    65: ifeq            76
        //    68: aload           6
        //    70: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/properties/ObservableProperty;
        //    73: goto            77
        //    76: aconst_null    
        //    77: dup            
        //    78: ifnonnull       85
        //    81: pop            
        //    82: goto            19
        //    85: astore          property
        //    87: aload_3         /* field */
        //    88: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //    91: dup            
        //    92: ldc_w           "getName(...)"
        //    95: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    98: ldc_w           "is"
        //   101: iconst_0       
        //   102: iconst_2       
        //   103: aconst_null    
        //   104: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.startsWith$default:(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
        //   107: ifne            114
        //   110: iconst_1       
        //   111: goto            115
        //   114: iconst_0       
        //   115: istore          5
        //   117: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //   120: ifeq            146
        //   123: iload           5
        //   125: ifne            146
        //   128: iconst_0       
        //   129: istore          $i$a$-assert-DescriptorRendererOptionsImpl$copy$1
        //   131: ldc_w           "Fields named is* are not supported here yet"
        //   134: astore          null
        //   136: new             Ljava/lang/AssertionError;
        //   139: dup            
        //   140: aload           6
        //   142: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   145: athrow         
        //   146: aload           property
        //   148: aload_0         /* this */
        //   149: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererOptionsImpl;.class
        //   151: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   154: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KDeclarationContainer;
        //   157: aload_3         /* field */
        //   158: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //   161: new             Ljava/lang/StringBuilder;
        //   164: dup            
        //   165: invokespecial   java/lang/StringBuilder.<init>:()V
        //   168: ldc_w           "get"
        //   171: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   174: aload_3         /* field */
        //   175: invokevirtual   java/lang/reflect/Field.getName:()Ljava/lang/String;
        //   178: dup            
        //   179: ldc_w           "getName(...)"
        //   182: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   185: astore          6
        //   187: aload           6
        //   189: checkcast       Ljava/lang/CharSequence;
        //   192: invokeinterface java/lang/CharSequence.length:()I
        //   197: ifle            204
        //   200: iconst_1       
        //   201: goto            205
        //   204: iconst_0       
        //   205: ifeq            296
        //   208: aload           6
        //   210: iconst_0       
        //   211: invokevirtual   java/lang/String.charAt:(I)C
        //   214: istore          7
        //   216: astore          14
        //   218: astore          13
        //   220: astore          12
        //   222: astore          11
        //   224: astore          10
        //   226: iconst_0       
        //   227: istore          $i$a$-replaceFirstCharWithChar-DescriptorRendererOptionsImpl$copy$value$1
        //   229: iload           p0
        //   231: invokestatic    java/lang/Character.toUpperCase:(C)C
        //   234: istore          15
        //   236: aload           10
        //   238: aload           11
        //   240: aload           12
        //   242: aload           13
        //   244: aload           14
        //   246: iload           15
        //   248: istore          7
        //   250: aload           6
        //   252: astore          8
        //   254: iconst_1       
        //   255: istore          9
        //   257: aload           8
        //   259: iload           9
        //   261: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   264: dup            
        //   265: ldc_w           "substring(...)"
        //   268: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   271: astore          8
        //   273: new             Ljava/lang/StringBuilder;
        //   276: dup            
        //   277: invokespecial   java/lang/StringBuilder.<init>:()V
        //   280: iload           7
        //   282: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   285: aload           8
        //   287: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   290: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   293: goto            298
        //   296: aload           6
        //   298: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   301: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   304: astore          16
        //   306: astore          17
        //   308: astore          18
        //   310: new             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/PropertyReference1Impl;
        //   313: dup            
        //   314: aload           18
        //   316: aload           17
        //   318: aload           16
        //   320: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/PropertyReference1Impl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KDeclarationContainer;Ljava/lang/String;Ljava/lang/String;)V
        //   323: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty;
        //   326: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/properties/ObservableProperty.getValue:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KProperty;)Ljava/lang/Object;
        //   329: astore          value
        //   331: aload_3         /* field */
        //   332: aload_1         /* copy */
        //   333: aload_1         /* copy */
        //   334: aload           value
        //   336: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/renderer/DescriptorRendererOptionsImpl.property:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/properties/ReadWriteProperty;
        //   339: invokevirtual   java/lang/reflect/Field.set:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   342: goto            19
        //   345: aload_1         /* copy */
        //   346: areturn        
        //    StackMapTable: 00 0C FD 00 13 07 00 02 07 01 2C FC 00 38 07 01 35 40 07 01 43 47 07 01 43 FC 00 1C 07 01 43 40 01 1E FF 00 39 00 07 07 00 02 07 00 02 07 01 2C 07 01 35 00 00 07 01 70 00 05 07 01 43 07 00 02 07 01 61 07 01 70 07 01 63 FF 00 00 00 07 07 00 02 07 00 02 07 01 2C 07 01 35 00 00 07 01 70 00 06 07 01 43 07 00 02 07 01 61 07 01 70 07 01 63 01 FF 00 5A 00 07 07 00 02 07 00 02 07 01 2C 07 01 35 00 00 07 01 70 00 05 07 01 43 07 00 02 07 01 61 07 01 70 07 01 63 FF 00 01 00 04 07 00 02 07 00 02 07 01 2C 07 01 35 00 06 07 01 43 07 00 02 07 01 61 07 01 70 07 01 63 07 01 70 FF 00 2E 00 02 00 07 00 02 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final <T> ReadWriteProperty<DescriptorRendererOptionsImpl, T> property(final T initialValue) {
        final Delegates this_$iv = Delegates.INSTANCE;
        final int $i$f$vetoable = 0;
        return (ReadWriteProperty<DescriptorRendererOptionsImpl, T>)new ObservableProperty<T>(initialValue, this) {
            @Override
            protected boolean beforeChange(final KProperty<?> property, final T oldValue, final T newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                final int n = 0;
                if (this.this$0.isLocked()) {
                    throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
                }
                return true;
            }
        };
    }
    
    @NotNull
    public ClassifierNamePolicy getClassifierNamePolicy() {
        return this.classifierNamePolicy$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[0]);
    }
    
    @Override
    public void setClassifierNamePolicy(@NotNull final ClassifierNamePolicy <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.classifierNamePolicy$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[0], <set-?>);
    }
    
    public boolean getWithDefinedIn() {
        return this.withDefinedIn$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[1]);
    }
    
    @Override
    public void setWithDefinedIn(final boolean <set-?>) {
        this.withDefinedIn$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[1], <set-?>);
    }
    
    public boolean getWithSourceFileForTopLevel() {
        return this.withSourceFileForTopLevel$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[2]);
    }
    
    @NotNull
    public Set<DescriptorRendererModifier> getModifiers() {
        return this.modifiers$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[3]);
    }
    
    @Override
    public void setModifiers(@NotNull final Set<? extends DescriptorRendererModifier> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.modifiers$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[3], <set-?>);
    }
    
    public boolean getStartFromName() {
        return this.startFromName$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[4]);
    }
    
    @Override
    public void setStartFromName(final boolean <set-?>) {
        this.startFromName$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[4], <set-?>);
    }
    
    public boolean getStartFromDeclarationKeyword() {
        return this.startFromDeclarationKeyword$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[5]);
    }
    
    @Override
    public boolean getDebugMode() {
        return this.debugMode$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[6]);
    }
    
    @Override
    public void setDebugMode(final boolean <set-?>) {
        this.debugMode$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[6], <set-?>);
    }
    
    public boolean getClassWithPrimaryConstructor() {
        return this.classWithPrimaryConstructor$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[7]);
    }
    
    public boolean getVerbose() {
        return this.verbose$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[8]);
    }
    
    @Override
    public void setVerbose(final boolean <set-?>) {
        this.verbose$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[8], <set-?>);
    }
    
    public boolean getUnitReturnType() {
        return this.unitReturnType$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[9]);
    }
    
    public boolean getWithoutReturnType() {
        return this.withoutReturnType$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[10]);
    }
    
    @Override
    public boolean getEnhancedTypes() {
        return this.enhancedTypes$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[11]);
    }
    
    public boolean getNormalizedVisibilities() {
        return this.normalizedVisibilities$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[12]);
    }
    
    public boolean getRenderDefaultVisibility() {
        return this.renderDefaultVisibility$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[13]);
    }
    
    public boolean getRenderDefaultModality() {
        return this.renderDefaultModality$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[14]);
    }
    
    public boolean getRenderConstructorDelegation() {
        return this.renderConstructorDelegation$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[15]);
    }
    
    public boolean getRenderPrimaryConstructorParametersAsProperties() {
        return this.renderPrimaryConstructorParametersAsProperties$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[16]);
    }
    
    public boolean getActualPropertiesInPrimaryConstructor() {
        return this.actualPropertiesInPrimaryConstructor$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[17]);
    }
    
    public boolean getUninferredTypeParameterAsName() {
        return this.uninferredTypeParameterAsName$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[18]);
    }
    
    public boolean getIncludePropertyConstant() {
        return this.includePropertyConstant$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[19]);
    }
    
    @Nullable
    public Function1<ConstantValue<?>, String> getPropertyConstantRenderer() {
        return this.propertyConstantRenderer$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[20]);
    }
    
    public boolean getWithoutTypeParameters() {
        return this.withoutTypeParameters$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[21]);
    }
    
    @Override
    public void setWithoutTypeParameters(final boolean <set-?>) {
        this.withoutTypeParameters$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[21], <set-?>);
    }
    
    public boolean getWithoutSuperTypes() {
        return this.withoutSuperTypes$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[22]);
    }
    
    @Override
    public void setWithoutSuperTypes(final boolean <set-?>) {
        this.withoutSuperTypes$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[22], <set-?>);
    }
    
    @NotNull
    public Function1<KotlinType, KotlinType> getTypeNormalizer() {
        return this.typeNormalizer$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[23]);
    }
    
    @Nullable
    public Function1<ValueParameterDescriptor, String> getDefaultParameterValueRenderer() {
        return this.defaultParameterValueRenderer$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[24]);
    }
    
    public boolean getSecondaryConstructorsAsPrimary() {
        return this.secondaryConstructorsAsPrimary$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[25]);
    }
    
    @NotNull
    public OverrideRenderingPolicy getOverrideRenderingPolicy() {
        return this.overrideRenderingPolicy$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[26]);
    }
    
    @NotNull
    public DescriptorRenderer.ValueParametersHandler getValueParametersHandler() {
        return this.valueParametersHandler$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[27]);
    }
    
    @NotNull
    public RenderingFormat getTextFormat() {
        return this.textFormat$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[28]);
    }
    
    @Override
    public void setTextFormat(@NotNull final RenderingFormat <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.textFormat$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[28], <set-?>);
    }
    
    @NotNull
    public ParameterNameRenderingPolicy getParameterNameRenderingPolicy() {
        return this.parameterNameRenderingPolicy$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[29]);
    }
    
    @Override
    public void setParameterNameRenderingPolicy(@NotNull final ParameterNameRenderingPolicy <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.parameterNameRenderingPolicy$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[29], <set-?>);
    }
    
    public boolean getReceiverAfterName() {
        return this.receiverAfterName$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[30]);
    }
    
    @Override
    public void setReceiverAfterName(final boolean <set-?>) {
        this.receiverAfterName$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[30], <set-?>);
    }
    
    public boolean getRenderCompanionObjectName() {
        return this.renderCompanionObjectName$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[31]);
    }
    
    @Override
    public void setRenderCompanionObjectName(final boolean <set-?>) {
        this.renderCompanionObjectName$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[31], <set-?>);
    }
    
    @NotNull
    public PropertyAccessorRenderingPolicy getPropertyAccessorRenderingPolicy() {
        return this.propertyAccessorRenderingPolicy$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[32]);
    }
    
    public boolean getRenderDefaultAnnotationArguments() {
        return this.renderDefaultAnnotationArguments$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[33]);
    }
    
    public boolean getEachAnnotationOnNewLine() {
        return this.eachAnnotationOnNewLine$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[34]);
    }
    
    @NotNull
    public Set<FqName> getExcludedAnnotationClasses() {
        return this.excludedAnnotationClasses$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[35]);
    }
    
    @NotNull
    @Override
    public Set<FqName> getExcludedTypeAnnotationClasses() {
        return this.excludedTypeAnnotationClasses$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[36]);
    }
    
    @Override
    public void setExcludedTypeAnnotationClasses(@NotNull final Set<FqName> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.excludedTypeAnnotationClasses$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[36], <set-?>);
    }
    
    @Nullable
    public Function1<AnnotationDescriptor, Boolean> getAnnotationFilter() {
        return this.annotationFilter$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[37]);
    }
    
    @NotNull
    @Override
    public AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy() {
        return this.annotationArgumentsRenderingPolicy$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[38]);
    }
    
    @Override
    public void setAnnotationArgumentsRenderingPolicy(@NotNull final AnnotationArgumentsRenderingPolicy <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.annotationArgumentsRenderingPolicy$delegate.setValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[38], <set-?>);
    }
    
    public boolean getAlwaysRenderModifiers() {
        return this.alwaysRenderModifiers$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[39]);
    }
    
    public boolean getRenderConstructorKeyword() {
        return this.renderConstructorKeyword$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[40]);
    }
    
    public boolean getRenderUnabbreviatedType() {
        return this.renderUnabbreviatedType$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[41]);
    }
    
    public boolean getRenderTypeExpansions() {
        return this.renderTypeExpansions$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[42]);
    }
    
    public boolean getIncludeAdditionalModifiers() {
        return this.includeAdditionalModifiers$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[43]);
    }
    
    public boolean getParameterNamesInFunctionalTypes() {
        return this.parameterNamesInFunctionalTypes$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[44]);
    }
    
    public boolean getPresentableUnresolvedTypes() {
        return this.presentableUnresolvedTypes$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[46]);
    }
    
    public boolean getBoldOnlyForNamesInHtml() {
        return this.boldOnlyForNamesInHtml$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[47]);
    }
    
    public boolean getInformativeErrorType() {
        return this.informativeErrorType$delegate.getValue(this, DescriptorRendererOptionsImpl.$$delegatedProperties[48]);
    }
    
    @Override
    public boolean getIncludeAnnotationArguments() {
        return DefaultImpls.getIncludeAnnotationArguments(this);
    }
    
    @Override
    public boolean getIncludeEmptyAnnotationArguments() {
        return DefaultImpls.getIncludeEmptyAnnotationArguments(this);
    }
    
    private static final KotlinType typeNormalizer_delegate$lambda$2(final KotlinType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }
    
    private static final String defaultParameterValueRenderer_delegate$lambda$3(final ValueParameterDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "...";
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withDefinedIn", "getWithDefinedIn()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "modifiers", "getModifiers()Ljava/util/Set;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "startFromName", "getStartFromName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "debugMode", "getDebugMode()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "verbose", "getVerbose()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "unitReturnType", "getUnitReturnType()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withoutReturnType", "getWithoutReturnType()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "enhancedTypes", "getEnhancedTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderDefaultModality", "getRenderDefaultModality()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "receiverAfterName", "getReceiverAfterName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "informativeErrorType", "getInformativeErrorType()Z")) };
    }
}
