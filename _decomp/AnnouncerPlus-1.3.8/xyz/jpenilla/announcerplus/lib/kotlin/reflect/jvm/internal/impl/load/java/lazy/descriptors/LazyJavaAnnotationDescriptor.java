// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassObjectAnnotationArgument;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationAsAnnotationArgument;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLiteralAnnotationArgument;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;

@SourceDebugExtension({ "SMAP\nLazyJavaAnnotationDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaAnnotationDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1557#2:125\n1628#2,3:126\n1611#2,9:130\n1863#2:139\n1864#2:141\n1620#2:142\n1#3:129\n1#3:140\n*S KotlinDebug\n*F\n+ 1 LazyJavaAnnotationDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor\n*L\n94#1:125\n94#1:126,3\n62#1:130,9\n62#1:139\n62#1:141\n62#1:142\n62#1:140\n*E\n" })
public final class LazyJavaAnnotationDescriptor implements PossiblyExternalAnnotationDescriptor
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final LazyJavaResolverContext c;
    @NotNull
    private final JavaAnnotation javaAnnotation;
    @NotNull
    private final NullableLazyValue fqName$delegate;
    @NotNull
    private final NotNullLazyValue type$delegate;
    @NotNull
    private final JavaSourceElement source;
    @NotNull
    private final NotNullLazyValue allValueArguments$delegate;
    private final boolean isIdeExternalAnnotation;
    private final boolean isFreshlySupportedTypeUseAnnotation;
    
    public LazyJavaAnnotationDescriptor(@NotNull final LazyJavaResolverContext c, @NotNull final JavaAnnotation javaAnnotation, final boolean isFreshlySupportedAnnotation) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(javaAnnotation, "javaAnnotation");
        this.c = c;
        this.javaAnnotation = javaAnnotation;
        this.fqName$delegate = this.c.getStorageManager().createNullableLazyValue((Function0<?>)new LazyJavaAnnotationDescriptor$$Lambda$0(this));
        this.type$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaAnnotationDescriptor$$Lambda$1(this));
        this.source = this.c.getComponents().getSourceElementFactory().source(this.javaAnnotation);
        this.allValueArguments$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaAnnotationDescriptor$$Lambda$2(this));
        this.isIdeExternalAnnotation = this.javaAnnotation.isIdeExternalAnnotation();
        this.isFreshlySupportedTypeUseAnnotation = (this.javaAnnotation.isFreshlySupportedTypeUseAnnotation() || isFreshlySupportedAnnotation);
    }
    
    @Nullable
    @Override
    public FqName getFqName() {
        return StorageKt.getValue((NullableLazyValue<? extends FqName>)this.fqName$delegate, (Object)this, (KProperty<?>)LazyJavaAnnotationDescriptor.$$delegatedProperties[0]);
    }
    
    @NotNull
    @Override
    public SimpleType getType() {
        return StorageKt.getValue((NotNullLazyValue<? extends SimpleType>)this.type$delegate, (Object)this, (KProperty<?>)LazyJavaAnnotationDescriptor.$$delegatedProperties[1]);
    }
    
    @NotNull
    @Override
    public JavaSourceElement getSource() {
        return this.source;
    }
    
    @NotNull
    @Override
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        return StorageKt.getValue((NotNullLazyValue<? extends Map<Name, ConstantValue<?>>>)this.allValueArguments$delegate, (Object)this, (KProperty<?>)LazyJavaAnnotationDescriptor.$$delegatedProperties[2]);
    }
    
    private final ConstantValue<?> resolveAnnotationArgument(final JavaAnnotationArgument argument) {
        ConstantValue<?> constantValue;
        if (argument instanceof JavaLiteralAnnotationArgument) {
            constantValue = ConstantValueFactory.createConstantValue$default(ConstantValueFactory.INSTANCE, ((JavaLiteralAnnotationArgument)argument).getValue(), null, 2, null);
        }
        else if (argument instanceof JavaEnumValueAnnotationArgument) {
            constantValue = this.resolveFromEnumValue(((JavaEnumValueAnnotationArgument)argument).getEnumClassId(), ((JavaEnumValueAnnotationArgument)argument).getEntryName());
        }
        else if (argument instanceof JavaArrayAnnotationArgument) {
            Name name;
            if ((name = argument.getName()) == null) {
                name = JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME;
            }
            final Name name2 = name;
            Intrinsics.checkNotNull(name2);
            constantValue = this.resolveFromArray(name2, ((JavaArrayAnnotationArgument)argument).getElements());
        }
        else {
            constantValue = ((argument instanceof JavaAnnotationAsAnnotationArgument) ? this.resolveFromAnnotation(((JavaAnnotationAsAnnotationArgument)argument).getAnnotation()) : ((argument instanceof JavaClassObjectAnnotationArgument) ? this.resolveFromJavaClassObjectType(((JavaClassObjectAnnotationArgument)argument).getReferencedType()) : null));
        }
        return constantValue;
    }
    
    private final ConstantValue<?> resolveFromAnnotation(final JavaAnnotation javaAnnotation) {
        return new AnnotationValue(new LazyJavaAnnotationDescriptor(this.c, javaAnnotation, false, 4, null));
    }
    
    private final ConstantValue<?> resolveFromArray(final Name argumentName, final List<? extends JavaAnnotationArgument> elements) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //     4: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //     7: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeKt.isError:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    10: ifeq            15
        //    13: aconst_null    
        //    14: areturn        
        //    15: aload_1         /* argumentName */
        //    16: aload_0         /* this */
        //    17: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    20: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getAnnotationClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    23: dup            
        //    24: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    27: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils.getAnnotationParameterByName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //    30: dup            
        //    31: ifnull          43
        //    34: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    39: dup            
        //    40: ifnonnull       88
        //    43: pop            
        //    44: aload_0         /* this */
        //    45: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    48: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    51: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getModule:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //    54: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    59: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //    62: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;
        //    65: iconst_0       
        //    66: anewarray       Ljava/lang/String;
        //    69: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.createErrorType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;[Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorType;
        //    72: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    75: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getArrayType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    78: dup            
        //    79: ldc_w           "getArrayType(...)"
        //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    85: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    88: astore_3        /* arrayType */
        //    89: aload_2         /* elements */
        //    90: checkcast       Ljava/lang/Iterable;
        //    93: astore          $this$map$iv
        //    95: iconst_0       
        //    96: istore          $i$f$map
        //    98: aload           $this$map$iv
        //   100: astore          7
        //   102: new             Ljava/util/ArrayList;
        //   105: dup            
        //   106: aload           $this$map$iv
        //   108: bipush          10
        //   110: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   113: invokespecial   java/util/ArrayList.<init>:(I)V
        //   116: checkcast       Ljava/util/Collection;
        //   119: astore          destination$iv$iv
        //   121: iconst_0       
        //   122: istore          $i$f$mapTo
        //   124: aload           $this$mapTo$iv$iv
        //   126: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   131: astore          10
        //   133: aload           10
        //   135: invokeinterface java/util/Iterator.hasNext:()Z
        //   140: ifeq            199
        //   143: aload           10
        //   145: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   150: astore          item$iv$iv
        //   152: aload           destination$iv$iv
        //   154: aload           item$iv$iv
        //   156: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;
        //   159: astore          12
        //   161: astore          14
        //   163: iconst_0       
        //   164: istore          $i$a$-map-LazyJavaAnnotationDescriptor$resolveFromArray$values$1
        //   166: aload_0         /* this */
        //   167: aload           argument
        //   169: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor.resolveAnnotationArgument:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   172: dup            
        //   173: ifnonnull       187
        //   176: pop            
        //   177: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/NullValue;
        //   180: dup            
        //   181: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/NullValue.<init>:()V
        //   184: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   187: aload           14
        //   189: swap           
        //   190: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   195: pop            
        //   196: goto            133
        //   199: aload           destination$iv$iv
        //   201: checkcast       Ljava/util/List;
        //   204: nop            
        //   205: astore          values
        //   207: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory;
        //   210: aload           values
        //   212: aload_3         /* arrayType */
        //   213: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory.createArrayValue:(Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //   216: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   219: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue<*>;
        //    StackMapTable: 00 06 0F FF 00 1B 00 03 07 00 02 00 07 01 11 00 01 07 01 13 6C 07 00 F8 FF 00 2C 00 0B 07 00 02 00 00 07 00 F8 00 00 00 00 07 01 4B 00 07 01 51 00 00 FF 00 35 00 0F 07 00 02 00 00 07 00 F8 00 00 00 00 07 01 4B 00 07 01 51 00 00 00 07 01 4B 00 01 07 00 E7 FF 00 0B 00 09 00 00 00 07 00 F8 00 00 00 00 07 01 4B 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final ConstantValue<?> resolveFromEnumValue(final ClassId enumClassId, final Name entryName) {
        if (enumClassId == null || entryName == null) {
            return null;
        }
        return new EnumValue(enumClassId, entryName);
    }
    
    private final ConstantValue<?> resolveFromJavaClassObjectType(final JavaType javaType) {
        return KClassValue.Companion.create(this.c.getTypeResolver().transformJavaType(javaType, JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, false, false, null, 7, null)));
    }
    
    @NotNull
    @Override
    public String toString() {
        return DescriptorRenderer.renderAnnotation$default(DescriptorRenderer.FQ_NAMES_IN_TYPES, this, null, 2, null);
    }
    
    private final ClassDescriptor createTypeForMissingDependencies(final FqName fqName) {
        return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.c.getModule(), ClassId.Companion.topLevel(fqName), this.c.getComponents().getDeserializedDescriptorResolver().getComponents().getNotFoundClasses());
    }
    
    @Override
    public boolean isIdeExternalAnnotation() {
        return this.isIdeExternalAnnotation;
    }
    
    public final boolean isFreshlySupportedTypeUseAnnotation() {
        return this.isFreshlySupportedTypeUseAnnotation;
    }
    
    private static final FqName fqName_delegate$lambda$0(final LazyJavaAnnotationDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final ClassId classId = this$0.javaAnnotation.getClassId();
        return (classId != null) ? classId.asSingleFqName() : null;
    }
    
    private static final SimpleType type_delegate$lambda$2(final LazyJavaAnnotationDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final FqName fqName2 = this$0.getFqName();
        if (fqName2 == null) {
            return ErrorUtils.createErrorType(ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, this$0.javaAnnotation.toString());
        }
        final FqName fqName = fqName2;
        ClassDescriptor classDescriptor;
        if ((classDescriptor = JavaToKotlinClassMapper.mapJavaToKotlin$default(JavaToKotlinClassMapper.INSTANCE, fqName, this$0.c.getModule().getBuiltIns(), null, 4, null)) == null) {
            final JavaClass resolve = this$0.javaAnnotation.resolve();
            ClassDescriptor resolveClass;
            if (resolve != null) {
                final JavaClass javaClass = resolve;
                final int n = 0;
                classDescriptor = (resolveClass = this$0.c.getComponents().getModuleClassResolver().resolveClass(javaClass));
            }
            else {
                classDescriptor = (resolveClass = null);
            }
            if (resolveClass == null) {
                classDescriptor = this$0.createTypeForMissingDependencies(fqName);
            }
        }
        final ClassDescriptor annotationClass = classDescriptor;
        return annotationClass.getDefaultType();
    }
    
    private static final Map allValueArguments_delegate$lambda$5(final LazyJavaAnnotationDescriptor this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this$0 */
        //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor.javaAnnotation:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotation;
        //    11: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotation.getArguments:()Ljava/util/Collection;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_1        /* $this$mapNotNull$iv */
        //    20: iconst_0       
        //    21: istore_2        /* $i$f$mapNotNull */
        //    22: aload_1         /* $this$mapNotNull$iv */
        //    23: astore_3       
        //    24: new             Ljava/util/ArrayList;
        //    27: dup            
        //    28: invokespecial   java/util/ArrayList.<init>:()V
        //    31: checkcast       Ljava/util/Collection;
        //    34: astore          destination$iv$iv
        //    36: iconst_0       
        //    37: istore          $i$f$mapNotNullTo
        //    39: aload_3         /* $this$mapNotNullTo$iv$iv */
        //    40: astore          $this$forEach$iv$iv$iv
        //    42: iconst_0       
        //    43: istore          $i$f$forEach
        //    45: aload           $this$forEach$iv$iv$iv
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          8
        //    54: aload           8
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            161
        //    64: aload           8
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv$iv$iv
        //    73: aload           element$iv$iv$iv
        //    75: astore          element$iv$iv
        //    77: iconst_0       
        //    78: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    80: aload           element$iv$iv
        //    82: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;
        //    85: astore          arg
        //    87: iconst_0       
        //    88: istore          $i$a$-mapNotNull-LazyJavaAnnotationDescriptor$allValueArguments$2$1
        //    90: aload           arg
        //    92: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    97: dup            
        //    98: ifnonnull       105
        //   101: pop            
        //   102: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   105: astore          name
        //   107: aload_0         /* this$0 */
        //   108: aload           arg
        //   110: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor.resolveAnnotationArgument:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   113: dup            
        //   114: ifnull          132
        //   117: astore          value
        //   119: iconst_0       
        //   120: istore          $i$a$-let-LazyJavaAnnotationDescriptor$allValueArguments$2$1$1
        //   122: aload           name
        //   124: aload           value
        //   126: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   129: goto            134
        //   132: pop            
        //   133: aconst_null    
        //   134: dup            
        //   135: ifnull          156
        //   138: astore          it$iv$iv
        //   140: iconst_0       
        //   141: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   143: aload           destination$iv$iv
        //   145: aload           it$iv$iv
        //   147: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   152: pop            
        //   153: goto            157
        //   156: pop            
        //   157: nop            
        //   158: goto            54
        //   161: nop            
        //   162: aload           destination$iv$iv
        //   164: checkcast       Ljava/util/List;
        //   167: nop            
        //   168: checkcast       Ljava/lang/Iterable;
        //   171: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   174: areturn        
        //    StackMapTable: 00 07 FF 00 36 00 09 07 00 02 00 00 00 07 01 4B 00 00 00 07 01 51 00 00 FF 00 32 00 0D 07 00 02 00 00 00 07 01 4B 00 00 00 07 01 51 00 00 00 07 00 AA 00 01 07 00 C5 FF 00 1A 00 09 07 00 02 00 00 00 07 01 4B 00 00 00 07 01 51 00 01 07 00 E7 41 07 02 13 55 07 02 13 00 FF 00 03 00 05 00 00 00 00 07 01 4B 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaAnnotationDescriptor.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;")) };
    }
}
