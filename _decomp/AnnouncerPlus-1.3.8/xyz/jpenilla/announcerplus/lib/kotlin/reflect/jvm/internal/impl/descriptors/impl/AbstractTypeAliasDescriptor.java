// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;

@SourceDebugExtension({ "SMAP\nAbstractTypeAliasDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeAliasDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/AbstractTypeAliasDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1611#2,9:130\n1863#2:139\n1864#2:141\n1620#2:142\n1#3:140\n*S KotlinDebug\n*F\n+ 1 AbstractTypeAliasDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/AbstractTypeAliasDescriptor\n*L\n69#1:130,9\n69#1:139\n69#1:141\n69#1:142\n69#1:140\n*E\n" })
public abstract class AbstractTypeAliasDescriptor extends DeclarationDescriptorNonRootImpl implements TypeAliasDescriptor
{
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final DescriptorVisibility visibilityImpl;
    @NotNull
    private final NotNullLazyValue constructors$delegate;
    private List<? extends TypeParameterDescriptor> declaredTypeParametersImpl;
    @NotNull
    private final AbstractTypeAliasDescriptor$typeConstructor.AbstractTypeAliasDescriptor$typeConstructor$1 typeConstructor;
    
    public AbstractTypeAliasDescriptor(@NotNull final StorageManager storageManager, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final SourceElement sourceElement, @NotNull final DescriptorVisibility visibilityImpl) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        Intrinsics.checkNotNullParameter(visibilityImpl, "visibilityImpl");
        super(containingDeclaration, annotations, name, sourceElement);
        this.storageManager = storageManager;
        this.visibilityImpl = visibilityImpl;
        this.constructors$delegate = this.storageManager.createLazyValue((Function0<?>)new AbstractTypeAliasDescriptor$$Lambda$0(this));
        this.typeConstructor = new AbstractTypeAliasDescriptor$typeConstructor.AbstractTypeAliasDescriptor$typeConstructor$1(this);
    }
    
    @NotNull
    protected final StorageManager getStorageManager() {
        return this.storageManager;
    }
    
    public final void initialize(@NotNull final List<? extends TypeParameterDescriptor> declaredTypeParameters) {
        Intrinsics.checkNotNullParameter(declaredTypeParameters, "declaredTypeParameters");
        this.declaredTypeParametersImpl = declaredTypeParameters;
    }
    
    @Override
    public <R, D> R accept(@NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return visitor.visitTypeAliasDescriptor(this, data);
    }
    
    @Override
    public boolean isInner() {
        return TypeUtils.contains(this.getUnderlyingType(), new AbstractTypeAliasDescriptor$$Lambda$1(this));
    }
    
    @NotNull
    public final Collection<TypeAliasConstructorDescriptor> getTypeAliasConstructors() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeAliasDescriptor.getClassDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //     4: dup            
        //     5: ifnonnull       16
        //     8: pop            
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    12: checkcast       Ljava/util/Collection;
        //    15: areturn        
        //    16: astore_1        /* classDescriptor */
        //    17: aload_1         /* classDescriptor */
        //    18: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getConstructors:()Ljava/util/Collection;
        //    23: dup            
        //    24: ldc             "getConstructors(...)"
        //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    29: checkcast       Ljava/lang/Iterable;
        //    32: astore_2        /* $this$mapNotNull$iv */
        //    33: iconst_0       
        //    34: istore_3        /* $i$f$mapNotNull */
        //    35: aload_2         /* $this$mapNotNull$iv */
        //    36: astore          4
        //    38: new             Ljava/util/ArrayList;
        //    41: dup            
        //    42: invokespecial   java/util/ArrayList.<init>:()V
        //    45: checkcast       Ljava/util/Collection;
        //    48: astore          destination$iv$iv
        //    50: iconst_0       
        //    51: istore          $i$f$mapNotNullTo
        //    53: aload           $this$mapNotNullTo$iv$iv
        //    55: astore          $this$forEach$iv$iv$iv
        //    57: iconst_0       
        //    58: istore          $i$f$forEach
        //    60: aload           $this$forEach$iv$iv$iv
        //    62: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    67: astore          9
        //    69: aload           9
        //    71: invokeinterface java/util/Iterator.hasNext:()Z
        //    76: ifeq            153
        //    79: aload           9
        //    81: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    86: astore          element$iv$iv$iv
        //    88: aload           element$iv$iv$iv
        //    90: astore          element$iv$iv
        //    92: iconst_0       
        //    93: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    95: aload           element$iv$iv
        //    97: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   100: astore          it
        //   102: iconst_0       
        //   103: istore          $i$a$-mapNotNull-AbstractTypeAliasDescriptor$getTypeAliasConstructors$1
        //   105: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion;
        //   108: aload_0         /* this */
        //   109: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeAliasDescriptor.storageManager:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   112: aload_0         /* this */
        //   113: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   116: aload           it
        //   118: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   121: aload           it
        //   123: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion.createIfAvailable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;
        //   126: dup            
        //   127: ifnull          148
        //   130: astore          it$iv$iv
        //   132: iconst_0       
        //   133: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   135: aload           destination$iv$iv
        //   137: aload           it$iv$iv
        //   139: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   144: pop            
        //   145: goto            149
        //   148: pop            
        //   149: nop            
        //   150: goto            69
        //   153: nop            
        //   154: aload           destination$iv$iv
        //   156: checkcast       Ljava/util/List;
        //   159: nop            
        //   160: checkcast       Ljava/util/Collection;
        //   163: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;>;
        //    StackMapTable: 00 05 50 07 00 8D FF 00 34 00 0A 07 00 02 00 00 00 00 07 00 8B 00 00 00 07 00 A2 00 00 F7 00 4E 07 00 BC 00 FF 00 03 00 06 00 00 00 00 00 07 00 8B 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        List<? extends TypeParameterDescriptor> declaredTypeParametersImpl;
        if ((declaredTypeParametersImpl = this.declaredTypeParametersImpl) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("declaredTypeParametersImpl");
            declaredTypeParametersImpl = null;
        }
        return (List<TypeParameterDescriptor>)declaredTypeParametersImpl;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        return Modality.FINAL;
    }
    
    @NotNull
    @Override
    public DescriptorVisibility getVisibility() {
        return this.visibilityImpl;
    }
    
    @Override
    public boolean isExpect() {
        return false;
    }
    
    @Override
    public boolean isActual() {
        return false;
    }
    
    @Override
    public boolean isExternal() {
        return false;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        return (TypeConstructor)this.typeConstructor;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "typealias " + this.getName().asString();
    }
    
    @NotNull
    @Override
    public TypeAliasDescriptor getOriginal() {
        final DeclarationDescriptorWithSource original = super.getOriginal();
        Intrinsics.checkNotNull(original, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (TypeAliasDescriptor)original;
    }
    
    @NotNull
    protected abstract List<TypeParameterDescriptor> getTypeConstructorTypeParameters();
    
    @NotNull
    protected final SimpleType computeDefaultType() {
        final ClassifierDescriptor classifierDescriptor = this;
        final ClassDescriptor classDescriptor = this.getClassDescriptor();
        MemberScope unsubstitutedMemberScope;
        if (classDescriptor == null || (unsubstitutedMemberScope = classDescriptor.getUnsubstitutedMemberScope()) == null) {
            unsubstitutedMemberScope = MemberScope.Empty.INSTANCE;
        }
        final SimpleType unsubstitutedType = TypeUtils.makeUnsubstitutedType(classifierDescriptor, unsubstitutedMemberScope, new AbstractTypeAliasDescriptor$$Lambda$2(this));
        Intrinsics.checkNotNullExpressionValue(unsubstitutedType, "makeUnsubstitutedType(...)");
        return unsubstitutedType;
    }
    
    private static final Collection constructors_delegate$lambda$0(final AbstractTypeAliasDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.getTypeAliasConstructors();
    }
    
    private static final Boolean isInner$lambda$2(final AbstractTypeAliasDescriptor this$0, final UnwrappedType type) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(type);
        if (!KotlinTypeKt.isError(type)) {
            final AbstractTypeAliasDescriptor $this$isInner_u24lambda_u242_u24lambda_u241 = this$0;
            final int n = 0;
            final ClassifierDescriptor constructorDescriptor = type.getConstructor().getDeclarationDescriptor();
            if (constructorDescriptor instanceof TypeParameterDescriptor && !Intrinsics.areEqual(constructorDescriptor.getContainingDeclaration(), this$0)) {
                return true;
            }
        }
        return false;
    }
    
    private static final SimpleType computeDefaultType$lambda$4(final AbstractTypeAliasDescriptor this$0, final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final ClassifierDescriptor refineDescriptor = kotlinTypeRefiner.refineDescriptor(this$0);
        return (refineDescriptor != null) ? refineDescriptor.getDefaultType() : null;
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbstractTypeAliasDescriptor.class), "constructors", "getConstructors()Ljava/util/Collection;")) };
    }
}
