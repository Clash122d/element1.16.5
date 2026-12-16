// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;

@SourceDebugExtension({ "SMAP\nJvmBuiltInClassDescriptorFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltInClassDescriptorFactory.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInClassDescriptorFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n808#2,11:58\n*S KotlinDebug\n*F\n+ 1 JvmBuiltInClassDescriptorFactory.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInClassDescriptorFactory\n*L\n23#1:58,11\n*E\n" })
public final class JvmBuiltInClassDescriptorFactory implements ClassDescriptorFactory
{
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ModuleDescriptor moduleDescriptor;
    @NotNull
    private final Function1<ModuleDescriptor, DeclarationDescriptor> computeContainingDeclaration;
    @NotNull
    private final NotNullLazyValue cloneable$delegate;
    @NotNull
    private static final FqName KOTLIN_FQ_NAME;
    @NotNull
    private static final Name CLONEABLE_NAME;
    @NotNull
    private static final ClassId CLONEABLE_CLASS_ID;
    
    public JvmBuiltInClassDescriptorFactory(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor moduleDescriptor, @NotNull final Function1<? super ModuleDescriptor, ? extends DeclarationDescriptor> computeContainingDeclaration) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(computeContainingDeclaration, "computeContainingDeclaration");
        this.moduleDescriptor = moduleDescriptor;
        this.computeContainingDeclaration = (Function1<ModuleDescriptor, DeclarationDescriptor>)computeContainingDeclaration;
        this.cloneable$delegate = storageManager.createLazyValue((Function0<?>)new JvmBuiltInClassDescriptorFactory$$Lambda$0(this, storageManager));
    }
    
    private final ClassDescriptorImpl getCloneable() {
        return StorageKt.getValue((NotNullLazyValue<? extends ClassDescriptorImpl>)this.cloneable$delegate, (Object)this, (KProperty<?>)JvmBuiltInClassDescriptorFactory.$$delegatedProperties[0]);
    }
    
    @Override
    public boolean shouldCreateClass(@NotNull final FqName packageFqName, @NotNull final Name name) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.areEqual(name, JvmBuiltInClassDescriptorFactory.CLONEABLE_NAME) && Intrinsics.areEqual(packageFqName, JvmBuiltInClassDescriptorFactory.KOTLIN_FQ_NAME);
    }
    
    @Nullable
    @Override
    public ClassDescriptor createClass(@NotNull final ClassId classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        return Intrinsics.areEqual(classId, JvmBuiltInClassDescriptorFactory.CLONEABLE_CLASS_ID) ? ((ClassDescriptor)this.getCloneable()) : null;
    }
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getAllContributedClassesIfPossible(@NotNull final FqName packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return (Collection<ClassDescriptor>)(Intrinsics.areEqual(packageFqName, JvmBuiltInClassDescriptorFactory.KOTLIN_FQ_NAME) ? SetsKt__SetsJVMKt.setOf(this.getCloneable()) : ((Collection)SetsKt__SetsKt.emptySet()));
    }
    
    private static final BuiltInsPackageFragment _init_$lambda$0(final ModuleDescriptor module) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "module"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* module */
        //     7: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInClassDescriptorFactory.KOTLIN_FQ_NAME:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    10: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getPackage:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/descriptors/PackageViewDescriptor;
        //    15: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PackageViewDescriptor.getFragments:()Ljava/util/List;
        //    20: checkcast       Ljava/lang/Iterable;
        //    23: astore_1        /* $this$filterIsInstance$iv */
        //    24: iconst_0       
        //    25: istore_2        /* $i$f$filterIsInstance */
        //    26: aload_1         /* $this$filterIsInstance$iv */
        //    27: astore_3       
        //    28: new             Ljava/util/ArrayList;
        //    31: dup            
        //    32: invokespecial   java/util/ArrayList.<init>:()V
        //    35: checkcast       Ljava/util/Collection;
        //    38: astore          destination$iv$iv
        //    40: iconst_0       
        //    41: istore          $i$f$filterIsInstanceTo
        //    43: aload_3         /* $this$filterIsInstanceTo$iv$iv */
        //    44: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    49: astore          6
        //    51: aload           6
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            91
        //    61: aload           6
        //    63: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    68: astore          element$iv$iv
        //    70: aload           element$iv$iv
        //    72: instanceof      Lkotlin/reflect/jvm/internal/impl/builtins/BuiltInsPackageFragment;
        //    75: ifeq            51
        //    78: aload           destination$iv$iv
        //    80: aload           element$iv$iv
        //    82: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    87: pop            
        //    88: goto            51
        //    91: aload           destination$iv$iv
        //    93: checkcast       Ljava/util/List;
        //    96: nop            
        //    97: invokestatic    kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   100: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/BuiltInsPackageFragment;
        //   103: areturn        
        //    StackMapTable: 00 02 FF 00 33 00 07 00 00 00 00 07 00 85 00 07 00 A4 00 00 F9 00 27
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final ClassDescriptorImpl cloneable_delegate$lambda$2(final JvmBuiltInClassDescriptorFactory this$0, final StorageManager $storageManager) {
        final ClassDescriptorImpl $this$cloneable_delegate_u24lambda_u242_u24lambda_u241;
        final ClassDescriptorImpl classDescriptorImpl = $this$cloneable_delegate_u24lambda_u242_u24lambda_u241 = new ClassDescriptorImpl(this$0.computeContainingDeclaration.invoke(this$0.moduleDescriptor), JvmBuiltInClassDescriptorFactory.CLONEABLE_NAME, Modality.ABSTRACT, ClassKind.INTERFACE, (Collection<KotlinType>)CollectionsKt__CollectionsJVMKt.listOf(this$0.moduleDescriptor.getBuiltIns().getAnyType()), SourceElement.NO_SOURCE, (boolean)(0 != 0), $storageManager);
        final int n = 0;
        $this$cloneable_delegate_u24lambda_u242_u24lambda_u241.initialize(new CloneableClassScope($storageManager, $this$cloneable_delegate_u24lambda_u242_u24lambda_u241), SetsKt__SetsKt.emptySet(), null);
        return classDescriptorImpl;
    }
    
    public static final /* synthetic */ ClassId access$getCLONEABLE_CLASS_ID$cp() {
        return JvmBuiltInClassDescriptorFactory.CLONEABLE_CLASS_ID;
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(JvmBuiltInClassDescriptorFactory.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0)) };
        Companion = new Companion(null);
        KOTLIN_FQ_NAME = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
        CLONEABLE_NAME = StandardNames.FqNames.cloneable.shortName();
        CLONEABLE_CLASS_ID = ClassId.Companion.topLevel(StandardNames.FqNames.cloneable.toSafe());
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final ClassId getCLONEABLE_CLASS_ID() {
            return JvmBuiltInClassDescriptorFactory.access$getCLONEABLE_CLASS_ID$cp();
        }
    }
}
