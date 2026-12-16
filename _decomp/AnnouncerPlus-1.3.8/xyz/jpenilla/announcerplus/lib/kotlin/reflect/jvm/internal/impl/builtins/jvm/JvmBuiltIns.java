// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;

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
        Intrinsics.checkNotNullParameter($moduleDescriptor, "$moduleDescriptor");
        return new Settings($moduleDescriptor, $isAdditionalBuiltInsFeatureSupported);
    }
    
    private static final Settings customizer_delegate$lambda$5$lambda$4(final JvmBuiltIns this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "this$0"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this$0 */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns.settingsComputation:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    10: astore_1       
        //    11: nop            
        //    12: iconst_0       
        //    13: istore_2        /* $i$f$sure */
        //    14: aload_1         /* $this$sure$iv */
        //    15: dup            
        //    16: ifnonnull       36
        //    19: pop            
        //    20: iconst_0       
        //    21: istore_3        /* $i$a$-sure-JvmBuiltIns$customizer$2$1$1 */
        //    22: ldc             "JvmBuiltins instance has not been initialized properly"
        //    24: astore          4
        //    26: new             Ljava/lang/AssertionError;
        //    29: dup            
        //    30: aload           4
        //    32: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    35: athrow         
        //    36: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    41: astore_1       
        //    42: aload_1        
        //    43: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns$Settings;
        //    46: astore_2        /* it */
        //    47: iconst_0       
        //    48: istore_3        /* $i$a$-also-JvmBuiltIns$customizer$2$1$2 */
        //    49: aload_0         /* this$0 */
        //    50: aconst_null    
        //    51: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns.settingsComputation:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    54: nop            
        //    55: aload_1        
        //    56: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns$Settings;
        //    59: areturn        
        //    StackMapTable: 00 01 64 07 00 B8
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final JvmBuiltInsCustomizer customizer_delegate$lambda$5(final JvmBuiltIns this$0, final StorageManager $storageManager) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($storageManager, "$storageManager");
        final ModuleDescriptorImpl builtInsModule = this$0.getBuiltInsModule();
        Intrinsics.checkNotNullExpressionValue(builtInsModule, "getBuiltInsModule(...)");
        return new JvmBuiltInsCustomizer(builtInsModule, $storageManager, new JvmBuiltIns$$Lambda$2(this$0));
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JvmBuiltIns.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;")) };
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
