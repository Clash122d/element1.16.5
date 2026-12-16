// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin._Assertions;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KProperty;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;

@SourceDebugExtension({ "SMAP\nJvmBuiltIns.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltIns.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n*L\n1#1,103:1\n1#2:104\n19#3:105\n*S KotlinDebug\n*F\n+ 1 JvmBuiltIns.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns\n*L\n80#1:105\n*E\n" })
public final class JvmBuiltIns extends KotlinBuiltIns
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final Kind kind;
    @Nullable
    private Function0<Settings> settingsComputation;
    @NotNull
    private final NotNullLazyValue customizer$delegate;
    
    public JvmBuiltIns(@NotNull final StorageManager storageManager, @NotNull final Kind kind) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kind, "kind");
        super(storageManager);
        this.kind = kind;
        this.customizer$delegate = storageManager.createLazyValue((Function0<?>)new JvmBuiltIns$$Lambda$0(this, storageManager));
        switch (WhenMappings.$EnumSwitchMapping$0[this.kind.ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                this.createBuiltInsModule(false);
                break;
            }
            case 3: {
                this.createBuiltInsModule(true);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
    
    public final void setPostponedSettingsComputation(@NotNull final Function0<Settings> computation) {
        Intrinsics.checkNotNullParameter(computation, "computation");
        final boolean b = this.settingsComputation == null;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)"JvmBuiltins repeated initialization");
        }
        this.settingsComputation = computation;
    }
    
    public final void initialize(@NotNull final ModuleDescriptor moduleDescriptor, final boolean isAdditionalBuiltInsFeatureSupported) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        this.setPostponedSettingsComputation(new JvmBuiltIns$$Lambda$1(moduleDescriptor, isAdditionalBuiltInsFeatureSupported));
    }
    
    @NotNull
    public final JvmBuiltInsCustomizer getCustomizer() {
        return StorageKt.getValue((NotNullLazyValue<? extends JvmBuiltInsCustomizer>)this.customizer$delegate, (Object)this, (KProperty<?>)JvmBuiltIns.$$delegatedProperties[0]);
    }
    
    @NotNull
    @Override
    protected PlatformDependentDeclarationFilter getPlatformDependentDeclarationFilter() {
        return this.getCustomizer();
    }
    
    @NotNull
    @Override
    protected AdditionalClassPartsProvider getAdditionalClassPartsProvider() {
        return this.getCustomizer();
    }
    
    @NotNull
    @Override
    protected List<ClassDescriptorFactory> getClassDescriptorFactories() {
        final Iterable<ClassDescriptorFactory> classDescriptorFactories = super.getClassDescriptorFactories();
        Intrinsics.checkNotNullExpressionValue(classDescriptorFactories, "getClassDescriptorFactories(...)");
        final StorageManager storageManager = this.getStorageManager();
        Intrinsics.checkNotNullExpressionValue(storageManager, "getStorageManager(...)");
        final ModuleDescriptorImpl builtInsModule = this.getBuiltInsModule();
        Intrinsics.checkNotNullExpressionValue(builtInsModule, "getBuiltInsModule(...)");
        return (List<ClassDescriptorFactory>)CollectionsKt___CollectionsKt.plus((Iterable<? extends JvmBuiltInClassDescriptorFactory>)classDescriptorFactories, new JvmBuiltInClassDescriptorFactory(storageManager, builtInsModule, null, 4, null));
    }
    
    private static final Settings initialize$lambda$1(final ModuleDescriptor $moduleDescriptor, final boolean $isAdditionalBuiltInsFeatureSupported) {
        return new Settings($moduleDescriptor, $isAdditionalBuiltInsFeatureSupported);
    }
    
    private static final Settings customizer_delegate$lambda$5$lambda$4(final JvmBuiltIns this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns.settingsComputation:Lkotlin/jvm/functions/Function0;
        //     4: astore_1       
        //     5: nop            
        //     6: iconst_0       
        //     7: istore_2        /* $i$f$sure */
        //     8: aload_1         /* $this$sure$iv */
        //     9: dup            
        //    10: ifnonnull       30
        //    13: pop            
        //    14: iconst_0       
        //    15: istore_3        /* $i$a$-sure-JvmBuiltIns$customizer$2$1$1 */
        //    16: ldc             "JvmBuiltins instance has not been initialized properly"
        //    18: astore          4
        //    20: new             Ljava/lang/AssertionError;
        //    23: dup            
        //    24: aload           4
        //    26: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    29: athrow         
        //    30: invokeinterface kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    35: astore_1       
        //    36: aload_1        
        //    37: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns$Settings;
        //    40: astore_2        /* it */
        //    41: iconst_0       
        //    42: istore_3        /* $i$a$-also-JvmBuiltIns$customizer$2$1$2 */
        //    43: aload_0         /* this$0 */
        //    44: aconst_null    
        //    45: putfield        kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns.settingsComputation:Lkotlin/jvm/functions/Function0;
        //    48: nop            
        //    49: aload_1        
        //    50: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns$Settings;
        //    53: areturn        
        //    StackMapTable: 00 01 5E 07 00 B5
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final JvmBuiltInsCustomizer customizer_delegate$lambda$5(final JvmBuiltIns this$0, final StorageManager $storageManager) {
        final ModuleDescriptorImpl builtInsModule = this$0.getBuiltInsModule();
        Intrinsics.checkNotNullExpressionValue(builtInsModule, "getBuiltInsModule(...)");
        return new JvmBuiltInsCustomizer(builtInsModule, $storageManager, new JvmBuiltIns$$Lambda$2(this$0));
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(JvmBuiltIns.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0)) };
    }
    
    public enum Kind
    {
        FROM_DEPENDENCIES, 
        FROM_CLASS_LOADER, 
        FALLBACK;
        
        private static final /* synthetic */ Kind[] $VALUES;
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])Kind.$VALUES);
        }
    }
    
    public static final class Settings
    {
        @NotNull
        private final ModuleDescriptor ownerModuleDescriptor;
        private final boolean isAdditionalBuiltInsFeatureSupported;
        
        public Settings(@NotNull final ModuleDescriptor ownerModuleDescriptor, final boolean isAdditionalBuiltInsFeatureSupported) {
            Intrinsics.checkNotNullParameter(ownerModuleDescriptor, "ownerModuleDescriptor");
            this.ownerModuleDescriptor = ownerModuleDescriptor;
            this.isAdditionalBuiltInsFeatureSupported = isAdditionalBuiltInsFeatureSupported;
        }
        
        @NotNull
        public final ModuleDescriptor getOwnerModuleDescriptor() {
            return this.ownerModuleDescriptor;
        }
        
        public final boolean isAdditionalBuiltInsFeatureSupported() {
            return this.isAdditionalBuiltInsFeatureSupported;
        }
    }
}
