// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Set;
import kotlin._Assertions;
import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleExceptionKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

@SourceDebugExtension({ "SMAP\nModuleDescriptorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ModuleDescriptorImpl\n+ 2 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n19#2:181\n19#2:185\n19#2:186\n19#2:188\n774#3:182\n865#3,2:183\n1863#3,2:189\n1557#3:191\n1628#3,3:192\n1#4:187\n*S KotlinDebug\n*F\n+ 1 ModuleDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ModuleDescriptorImpl\n*L\n72#1:181\n75#1:185\n78#1:186\n91#1:188\n72#1:182\n72#1:183,2\n95#1:189,2\n101#1:191\n101#1:192,3\n*E\n" })
public final class ModuleDescriptorImpl extends DeclarationDescriptorImpl implements ModuleDescriptor
{
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final KotlinBuiltIns builtIns;
    @Nullable
    private final TargetPlatform platform;
    @Nullable
    private final Name stableName;
    @NotNull
    private final Map<ModuleCapability<?>, Object> capabilities;
    @NotNull
    private final PackageViewDescriptorFactory packageViewDescriptorFactory;
    @Nullable
    private ModuleDependencies dependencies;
    @Nullable
    private PackageFragmentProvider packageFragmentProviderForModuleContent;
    private boolean isValid;
    @NotNull
    private final MemoizedFunctionToNotNull<FqName, PackageViewDescriptor> packages;
    @NotNull
    private final Lazy packageFragmentProviderForWholeModuleWithDependencies$delegate;
    
    @JvmOverloads
    public ModuleDescriptorImpl(@NotNull final Name moduleName, @NotNull final StorageManager storageManager, @NotNull final KotlinBuiltIns builtIns, @Nullable final TargetPlatform platform, @NotNull final Map<ModuleCapability<?>, ?> capabilities, @Nullable final Name stableName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        super(Annotations.Companion.getEMPTY(), moduleName);
        this.storageManager = storageManager;
        this.builtIns = builtIns;
        this.platform = platform;
        this.stableName = stableName;
        if (!moduleName.isSpecial()) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.capabilities = (Map<ModuleCapability<?>, Object>)capabilities;
        PackageViewDescriptorFactory packageViewDescriptorFactory;
        if ((packageViewDescriptorFactory = this.getCapability(PackageViewDescriptorFactory.Companion.getCAPABILITY())) == null) {
            packageViewDescriptorFactory = PackageViewDescriptorFactory.Default.INSTANCE;
        }
        this.packageViewDescriptorFactory = packageViewDescriptorFactory;
        this.isValid = true;
        this.packages = this.storageManager.createMemoizedFunction((Function1<? super FqName, ? extends PackageViewDescriptor>)new ModuleDescriptorImpl$$Lambda$0(this));
        this.packageFragmentProviderForWholeModuleWithDependencies$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new ModuleDescriptorImpl$$Lambda$1(this));
    }
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        return this.builtIns;
    }
    
    public boolean isValid() {
        return this.isValid;
    }
    
    public void assertValid() {
        if (!this.isValid()) {
            InvalidModuleExceptionKt.moduleInvalidated(this);
        }
    }
    
    @NotNull
    @Override
    public List<ModuleDescriptor> getExpectedByModules() {
        final Object $this$sure$iv = this.dependencies;
        final int $i$f$sure = 0;
        final Object o = $this$sure$iv;
        if (o == null) {
            final int n = 0;
            throw new AssertionError((Object)("Dependencies of module " + this.getId() + " were not set"));
        }
        return (List<ModuleDescriptor>)((ModuleDependencies)o).getDirectExpectedByDependencies();
    }
    
    @NotNull
    @Override
    public PackageViewDescriptor getPackage(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.assertValid();
        return this.packages.invoke(fqName);
    }
    
    @NotNull
    @Override
    public Collection<FqName> getSubPackagesOf(@NotNull final FqName fqName, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        this.assertValid();
        return this.getPackageFragmentProvider().getSubPackagesOf(fqName, nameFilter);
    }
    
    private final CompositePackageFragmentProvider getPackageFragmentProviderForWholeModuleWithDependencies() {
        return this.packageFragmentProviderForWholeModuleWithDependencies$delegate.getValue();
    }
    
    private final boolean isInitialized() {
        return this.packageFragmentProviderForModuleContent != null;
    }
    
    public final void setDependencies(@NotNull final ModuleDependencies dependencies) {
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        final boolean b = this.dependencies == null;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Dependencies of " + this.getId() + " were already set"));
        }
        this.dependencies = dependencies;
    }
    
    public final void setDependencies(@NotNull final ModuleDescriptorImpl... descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        this.setDependencies(ArraysKt___ArraysKt.toList(descriptors));
    }
    
    public final void setDependencies(@NotNull final List<ModuleDescriptorImpl> descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        this.setDependencies(descriptors, SetsKt__SetsKt.emptySet());
    }
    
    public final void setDependencies(@NotNull final List<ModuleDescriptorImpl> descriptors, @NotNull final Set<ModuleDescriptorImpl> friends) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        Intrinsics.checkNotNullParameter(friends, "friends");
        this.setDependencies(new ModuleDependenciesImpl(descriptors, friends, CollectionsKt__CollectionsKt.emptyList(), SetsKt__SetsKt.emptySet()));
    }
    
    @Override
    public boolean shouldSeeInternalsOf(@NotNull final ModuleDescriptor targetModule) {
        Intrinsics.checkNotNullParameter(targetModule, "targetModule");
        if (Intrinsics.areEqual(this, targetModule)) {
            return true;
        }
        final ModuleDependencies dependencies = this.dependencies;
        Intrinsics.checkNotNull(dependencies);
        return CollectionsKt___CollectionsKt.contains(dependencies.getModulesWhoseInternalsAreVisible(), targetModule) || this.getExpectedByModules().contains(targetModule) || targetModule.getExpectedByModules().contains(this);
    }
    
    private final String getId() {
        final String string = this.getName().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    public final void initialize(@NotNull final PackageFragmentProvider providerForModuleContent) {
        Intrinsics.checkNotNullParameter(providerForModuleContent, "providerForModuleContent");
        final boolean b = !this.isInitialized();
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Attempt to initialize module " + this.getId() + " twice"));
        }
        this.packageFragmentProviderForModuleContent = providerForModuleContent;
    }
    
    @NotNull
    public final PackageFragmentProvider getPackageFragmentProvider() {
        this.assertValid();
        return this.getPackageFragmentProviderForWholeModuleWithDependencies();
    }
    
    @Nullable
    @Override
    public <T> T getCapability(@NotNull final ModuleCapability<T> capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        Object value;
        if ((value = this.capabilities.get(capability)) == null) {
            value = null;
        }
        return (T)value;
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder $this$toString_u24lambda_u2413;
        final StringBuilder sb = $this$toString_u24lambda_u2413 = new StringBuilder();
        final int n = 0;
        $this$toString_u24lambda_u2413.append(super.toString());
        if (!this.isValid()) {
            $this$toString_u24lambda_u2413.append(" !isValid");
        }
        $this$toString_u24lambda_u2413.append(" packageFragmentProvider: ");
        final StringBuilder sb2 = $this$toString_u24lambda_u2413;
        final PackageFragmentProvider packageFragmentProviderForModuleContent = this.packageFragmentProviderForModuleContent;
        String simpleName = null;
        Label_0068: {
            if (packageFragmentProviderForModuleContent != null) {
                final Class<? extends PackageFragmentProvider> class1 = packageFragmentProviderForModuleContent.getClass();
                if (class1 != null) {
                    simpleName = class1.getSimpleName();
                    break Label_0068;
                }
            }
            simpleName = null;
        }
        sb2.append(simpleName);
        return sb.toString();
    }
    
    @Nullable
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        return DefaultImpls.getContainingDeclaration(this);
    }
    
    @Nullable
    @Override
    public <R, D> R accept(@NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return DefaultImpls.accept(this, visitor, data);
    }
    
    @JvmOverloads
    public ModuleDescriptorImpl(@NotNull final Name moduleName, @NotNull final StorageManager storageManager, @NotNull final KotlinBuiltIns builtIns, @Nullable final TargetPlatform platform) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        this(moduleName, storageManager, builtIns, platform, null, null, 48, null);
    }
    
    private static final PackageViewDescriptor packages$lambda$0(final ModuleDescriptorImpl this$0, final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this$0.packageViewDescriptorFactory.compute(this$0, fqName, this$0.storageManager);
    }
    
    private static final CompositePackageFragmentProvider packageFragmentProviderForWholeModuleWithDependencies_delegate$lambda$10(final ModuleDescriptorImpl this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.dependencies:Lkotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDependencies;
        //     4: astore_2        /* $this$sure$iv */
        //     5: iconst_0       
        //     6: istore_3        /* $i$f$sure */
        //     7: aload_2         /* $this$sure$iv */
        //     8: dup            
        //     9: ifnonnull       56
        //    12: pop            
        //    13: iconst_0       
        //    14: istore          $i$a$-sure-ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2$moduleDependencies$1
        //    16: new             Ljava/lang/StringBuilder;
        //    19: dup            
        //    20: invokespecial   java/lang/StringBuilder.<init>:()V
        //    23: ldc             "Dependencies of module "
        //    25: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    28: aload_0         /* this$0 */
        //    29: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getId:()Ljava/lang/String;
        //    32: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    35: ldc_w           " were not set before querying module content"
        //    38: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    41: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    44: astore          13
        //    46: new             Ljava/lang/AssertionError;
        //    49: dup            
        //    50: aload           13
        //    52: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    55: athrow         
        //    56: astore_1        /* moduleDependencies */
        //    57: aload_1         /* moduleDependencies */
        //    58: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDependencies.getAllDependencies:()Ljava/util/List;
        //    63: astore_2        /* dependenciesDescriptors */
        //    64: aload_0         /* this$0 */
        //    65: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.assertValid:()V
        //    68: aload_2         /* dependenciesDescriptors */
        //    69: aload_0         /* this$0 */
        //    70: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //    75: istore_3       
        //    76: getstatic       kotlin/_Assertions.ENABLED:Z
        //    79: ifeq            130
        //    82: iload_3        
        //    83: ifne            130
        //    86: iconst_0       
        //    87: istore          $i$a$-assert-ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2$1
        //    89: new             Ljava/lang/StringBuilder;
        //    92: dup            
        //    93: invokespecial   java/lang/StringBuilder.<init>:()V
        //    96: ldc_w           "Module "
        //    99: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   102: aload_0         /* this$0 */
        //   103: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getId:()Ljava/lang/String;
        //   106: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   109: ldc_w           " is not contained in its own dependencies, this is probably a misconfiguration"
        //   112: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   115: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   118: astore          null
        //   120: new             Ljava/lang/AssertionError;
        //   123: dup            
        //   124: aload           4
        //   126: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   129: athrow         
        //   130: aload_2         /* dependenciesDescriptors */
        //   131: checkcast       Ljava/lang/Iterable;
        //   134: astore_3        /* $this$forEach$iv */
        //   135: iconst_0       
        //   136: istore          $i$f$forEach
        //   138: aload_3         /* $this$forEach$iv */
        //   139: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   144: astore          5
        //   146: aload           5
        //   148: invokeinterface java/util/Iterator.hasNext:()Z
        //   153: ifeq            256
        //   156: aload           5
        //   158: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   163: astore          element$iv
        //   165: aload           element$iv
        //   167: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl;
        //   170: astore          dependency
        //   172: iconst_0       
        //   173: istore          $i$a$-forEach-ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2$2
        //   175: aload           dependency
        //   177: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.isInitialized:()Z
        //   180: istore          9
        //   182: getstatic       kotlin/_Assertions.ENABLED:Z
        //   185: ifeq            251
        //   188: iload           9
        //   190: ifne            251
        //   193: iconst_0       
        //   194: istore          $i$a$-assert-ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2$2$1
        //   196: new             Ljava/lang/StringBuilder;
        //   199: dup            
        //   200: invokespecial   java/lang/StringBuilder.<init>:()V
        //   203: ldc_w           "Dependency module "
        //   206: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   209: aload           dependency
        //   211: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getId:()Ljava/lang/String;
        //   214: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   217: ldc_w           " was not initialized by the time contents of dependent module "
        //   220: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   223: aload_0         /* this$0 */
        //   224: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getId:()Ljava/lang/String;
        //   227: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   230: ldc_w           " were queried"
        //   233: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   236: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   239: astore          null
        //   241: new             Ljava/lang/AssertionError;
        //   244: dup            
        //   245: aload           10
        //   247: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   250: athrow         
        //   251: nop            
        //   252: nop            
        //   253: goto            146
        //   256: nop            
        //   257: aload_2         /* dependenciesDescriptors */
        //   258: checkcast       Ljava/lang/Iterable;
        //   261: astore_3        /* $this$map$iv */
        //   262: iconst_0       
        //   263: istore          $i$f$map
        //   265: aload_3         /* $this$map$iv */
        //   266: astore          5
        //   268: new             Ljava/util/ArrayList;
        //   271: dup            
        //   272: aload_3         /* $this$map$iv */
        //   273: bipush          10
        //   275: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   278: invokespecial   java/util/ArrayList.<init>:(I)V
        //   281: checkcast       Ljava/util/Collection;
        //   284: astore          destination$iv$iv
        //   286: iconst_0       
        //   287: istore          $i$f$mapTo
        //   289: aload           $this$mapTo$iv$iv
        //   291: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   296: astore          8
        //   298: aload           8
        //   300: invokeinterface java/util/Iterator.hasNext:()Z
        //   305: ifeq            352
        //   308: aload           8
        //   310: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   315: astore          item$iv$iv
        //   317: aload           destination$iv$iv
        //   319: aload           item$iv$iv
        //   321: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl;
        //   324: astore          10
        //   326: astore          12
        //   328: iconst_0       
        //   329: istore          $i$a$-map-ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2$3
        //   331: aload           it
        //   333: getfield        kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.packageFragmentProviderForModuleContent:Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;
        //   336: dup            
        //   337: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   340: aload           12
        //   342: swap           
        //   343: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   348: pop            
        //   349: goto            298
        //   352: aload           destination$iv$iv
        //   354: checkcast       Ljava/util/List;
        //   357: nop            
        //   358: new             Ljava/lang/StringBuilder;
        //   361: dup            
        //   362: invokespecial   java/lang/StringBuilder.<init>:()V
        //   365: ldc_w           "CompositeProvider@ModuleDescriptor for "
        //   368: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   371: aload_0         /* this$0 */
        //   372: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   375: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   378: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   381: astore          14
        //   383: astore          15
        //   385: new             Lkotlin/reflect/jvm/internal/impl/descriptors/impl/CompositePackageFragmentProvider;
        //   388: dup            
        //   389: aload           15
        //   391: aload           14
        //   393: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/CompositePackageFragmentProvider.<init>:(Ljava/util/List;Ljava/lang/String;)V
        //   396: areturn        
        //    StackMapTable: 00 07 78 07 00 C9 FD 00 49 00 07 01 48 FE 00 0F 00 00 07 01 A9 FB 00 68 F8 00 04 FF 00 29 00 09 07 00 02 00 00 00 00 00 07 01 C0 00 07 01 A9 00 00 F9 00 35
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
