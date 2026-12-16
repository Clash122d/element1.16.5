// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import java.util.Collection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleExceptionKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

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
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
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
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this$0.packageViewDescriptorFactory.compute(this$0, fqName, this$0.storageManager);
    }
    
    private static final CompositePackageFragmentProvider packageFragmentProviderForWholeModuleWithDependencies_delegate$lambda$10(final ModuleDescriptorImpl this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this$0 */
        //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.dependencies:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDependencies;
        //    11: astore_2        /* $this$sure$iv */
        //    12: iconst_0       
        //    13: istore_3        /* $i$f$sure */
        //    14: aload_2         /* $this$sure$iv */
        //    15: dup            
        //    16: ifnonnull       63
        //    19: pop            
        //    20: iconst_0       
        //    21: istore          $i$a$-sure-ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2$moduleDependencies$1
        //    23: new             Ljava/lang/StringBuilder;
        //    26: dup            
        //    27: invokespecial   java/lang/StringBuilder.<init>:()V
        //    30: ldc             "Dependencies of module "
        //    32: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    35: aload_0         /* this$0 */
        //    36: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getId:()Ljava/lang/String;
        //    39: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    42: ldc_w           " were not set before querying module content"
        //    45: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    48: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    51: astore          13
        //    53: new             Ljava/lang/AssertionError;
        //    56: dup            
        //    57: aload           13
        //    59: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    62: athrow         
        //    63: astore_1        /* moduleDependencies */
        //    64: aload_1         /* moduleDependencies */
        //    65: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDependencies.getAllDependencies:()Ljava/util/List;
        //    70: astore_2        /* dependenciesDescriptors */
        //    71: aload_0         /* this$0 */
        //    72: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.assertValid:()V
        //    75: aload_2         /* dependenciesDescriptors */
        //    76: aload_0         /* this$0 */
        //    77: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //    82: istore_3       
        //    83: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //    86: ifeq            137
        //    89: iload_3        
        //    90: ifne            137
        //    93: iconst_0       
        //    94: istore          $i$a$-assert-ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2$1
        //    96: new             Ljava/lang/StringBuilder;
        //    99: dup            
        //   100: invokespecial   java/lang/StringBuilder.<init>:()V
        //   103: ldc_w           "Module "
        //   106: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   109: aload_0         /* this$0 */
        //   110: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getId:()Ljava/lang/String;
        //   113: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   116: ldc_w           " is not contained in its own dependencies, this is probably a misconfiguration"
        //   119: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   122: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   125: astore          null
        //   127: new             Ljava/lang/AssertionError;
        //   130: dup            
        //   131: aload           4
        //   133: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   136: athrow         
        //   137: aload_2         /* dependenciesDescriptors */
        //   138: checkcast       Ljava/lang/Iterable;
        //   141: astore_3        /* $this$forEach$iv */
        //   142: iconst_0       
        //   143: istore          $i$f$forEach
        //   145: aload_3         /* $this$forEach$iv */
        //   146: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   151: astore          5
        //   153: aload           5
        //   155: invokeinterface java/util/Iterator.hasNext:()Z
        //   160: ifeq            263
        //   163: aload           5
        //   165: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   170: astore          element$iv
        //   172: aload           element$iv
        //   174: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl;
        //   177: astore          dependency
        //   179: iconst_0       
        //   180: istore          $i$a$-forEach-ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2$2
        //   182: aload           dependency
        //   184: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.isInitialized:()Z
        //   187: istore          9
        //   189: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //   192: ifeq            258
        //   195: iload           9
        //   197: ifne            258
        //   200: iconst_0       
        //   201: istore          $i$a$-assert-ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2$2$1
        //   203: new             Ljava/lang/StringBuilder;
        //   206: dup            
        //   207: invokespecial   java/lang/StringBuilder.<init>:()V
        //   210: ldc_w           "Dependency module "
        //   213: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   216: aload           dependency
        //   218: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getId:()Ljava/lang/String;
        //   221: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   224: ldc_w           " was not initialized by the time contents of dependent module "
        //   227: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   230: aload_0         /* this$0 */
        //   231: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getId:()Ljava/lang/String;
        //   234: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   237: ldc_w           " were queried"
        //   240: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   243: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   246: astore          null
        //   248: new             Ljava/lang/AssertionError;
        //   251: dup            
        //   252: aload           10
        //   254: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   257: athrow         
        //   258: nop            
        //   259: nop            
        //   260: goto            153
        //   263: nop            
        //   264: aload_2         /* dependenciesDescriptors */
        //   265: checkcast       Ljava/lang/Iterable;
        //   268: astore_3        /* $this$map$iv */
        //   269: iconst_0       
        //   270: istore          $i$f$map
        //   272: aload_3         /* $this$map$iv */
        //   273: astore          5
        //   275: new             Ljava/util/ArrayList;
        //   278: dup            
        //   279: aload_3         /* $this$map$iv */
        //   280: bipush          10
        //   282: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   285: invokespecial   java/util/ArrayList.<init>:(I)V
        //   288: checkcast       Ljava/util/Collection;
        //   291: astore          destination$iv$iv
        //   293: iconst_0       
        //   294: istore          $i$f$mapTo
        //   296: aload           $this$mapTo$iv$iv
        //   298: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   303: astore          8
        //   305: aload           8
        //   307: invokeinterface java/util/Iterator.hasNext:()Z
        //   312: ifeq            359
        //   315: aload           8
        //   317: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   322: astore          item$iv$iv
        //   324: aload           destination$iv$iv
        //   326: aload           item$iv$iv
        //   328: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl;
        //   331: astore          10
        //   333: astore          12
        //   335: iconst_0       
        //   336: istore          $i$a$-map-ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2$3
        //   338: aload           it
        //   340: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.packageFragmentProviderForModuleContent:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;
        //   343: dup            
        //   344: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   347: aload           12
        //   349: swap           
        //   350: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   355: pop            
        //   356: goto            305
        //   359: aload           destination$iv$iv
        //   361: checkcast       Ljava/util/List;
        //   364: nop            
        //   365: new             Ljava/lang/StringBuilder;
        //   368: dup            
        //   369: invokespecial   java/lang/StringBuilder.<init>:()V
        //   372: ldc_w           "CompositeProvider@ModuleDescriptor for "
        //   375: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   378: aload_0         /* this$0 */
        //   379: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   382: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   385: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   388: astore          14
        //   390: astore          15
        //   392: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/CompositePackageFragmentProvider;
        //   395: dup            
        //   396: aload           15
        //   398: aload           14
        //   400: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/CompositePackageFragmentProvider.<init>:(Ljava/util/List;Ljava/lang/String;)V
        //   403: areturn        
        //    StackMapTable: 00 07 F7 00 3F 07 00 C9 FD 00 49 00 07 01 48 FE 00 0F 00 00 07 01 AA FB 00 68 F8 00 04 FF 00 29 00 09 07 00 02 00 00 00 00 00 07 01 C1 00 07 01 AA 00 00 F9 00 35
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
