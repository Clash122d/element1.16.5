// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KProperty;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;

@SourceDebugExtension({ "SMAP\nLazyPackageViewDescriptorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyPackageViewDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/LazyPackageViewDescriptorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n1557#2:72\n1628#2,3:73\n*S KotlinDebug\n*F\n+ 1 LazyPackageViewDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/LazyPackageViewDescriptorImpl\n*L\n49#1:72\n49#1:73,3\n*E\n" })
public class LazyPackageViewDescriptorImpl extends DeclarationDescriptorImpl implements PackageViewDescriptor
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ModuleDescriptorImpl module;
    @NotNull
    private final FqName fqName;
    @NotNull
    private final NotNullLazyValue fragments$delegate;
    @NotNull
    private final NotNullLazyValue empty$delegate;
    @NotNull
    private final MemberScope memberScope;
    
    public LazyPackageViewDescriptorImpl(@NotNull final ModuleDescriptorImpl module, @NotNull final FqName fqName, @NotNull final StorageManager storageManager) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        super(Annotations.Companion.getEMPTY(), fqName.shortNameOrSpecial());
        this.module = module;
        this.fqName = fqName;
        this.fragments$delegate = storageManager.createLazyValue((Function0<?>)new LazyPackageViewDescriptorImpl$$Lambda$0(this));
        this.empty$delegate = storageManager.createLazyValue((Function0<?>)new LazyPackageViewDescriptorImpl$$Lambda$1(this));
        this.memberScope = new LazyScopeAdapter(storageManager, new LazyPackageViewDescriptorImpl$$Lambda$2(this));
    }
    
    @NotNull
    @Override
    public ModuleDescriptorImpl getModule() {
        return this.module;
    }
    
    @NotNull
    @Override
    public FqName getFqName() {
        return this.fqName;
    }
    
    @NotNull
    @Override
    public List<PackageFragmentDescriptor> getFragments() {
        return StorageKt.getValue((NotNullLazyValue<? extends List<PackageFragmentDescriptor>>)this.fragments$delegate, (Object)this, (KProperty<?>)LazyPackageViewDescriptorImpl.$$delegatedProperties[0]);
    }
    
    protected final boolean getEmpty() {
        return StorageKt.getValue((NotNullLazyValue<? extends Boolean>)this.empty$delegate, (Object)this, (KProperty<?>)LazyPackageViewDescriptorImpl.$$delegatedProperties[1]);
    }
    
    @Override
    public boolean isEmpty() {
        return this.getEmpty();
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        return this.memberScope;
    }
    
    @Nullable
    @Override
    public PackageViewDescriptor getContainingDeclaration() {
        return this.getFqName().isRoot() ? null : this.getModule().getPackage(this.getFqName().parent());
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final PackageViewDescriptor packageViewDescriptor = (other instanceof PackageViewDescriptor) ? ((PackageViewDescriptor)other) : null;
        if (packageViewDescriptor == null) {
            return false;
        }
        final PackageViewDescriptor that = packageViewDescriptor;
        return Intrinsics.areEqual(this.getFqName(), that.getFqName()) && Intrinsics.areEqual(this.getModule(), that.getModule());
    }
    
    @Override
    public int hashCode() {
        int result = this.getModule().hashCode();
        result = 31 * result + this.getFqName().hashCode();
        return result;
    }
    
    @Override
    public <R, D> R accept(@NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return visitor.visitPackageViewDescriptor(this, data);
    }
    
    private static final List fragments_delegate$lambda$0(final LazyPackageViewDescriptorImpl this$0) {
        return PackageFragmentProviderKt.packageFragments(this$0.getModule().getPackageFragmentProvider(), this$0.getFqName());
    }
    
    private static final boolean empty_delegate$lambda$1(final LazyPackageViewDescriptorImpl this$0) {
        return PackageFragmentProviderKt.isEmpty(this$0.getModule().getPackageFragmentProvider(), this$0.getFqName());
    }
    
    private static final MemberScope memberScope$lambda$3(final LazyPackageViewDescriptorImpl this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.isEmpty:()Z
        //     4: ifeq            16
        //     7: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope$Empty.INSTANCE:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope$Empty;
        //    10: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    13: goto            191
        //    16: aload_0         /* this$0 */
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.getFragments:()Ljava/util/List;
        //    20: checkcast       Ljava/lang/Iterable;
        //    23: astore_2        /* $this$map$iv */
        //    24: iconst_0       
        //    25: istore_3        /* $i$f$map */
        //    26: aload_2         /* $this$map$iv */
        //    27: astore          4
        //    29: new             Ljava/util/ArrayList;
        //    32: dup            
        //    33: aload_2         /* $this$map$iv */
        //    34: bipush          10
        //    36: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    39: invokespecial   java/util/ArrayList.<init>:(I)V
        //    42: checkcast       Ljava/util/Collection;
        //    45: astore          destination$iv$iv
        //    47: iconst_0       
        //    48: istore          $i$f$mapTo
        //    50: aload           $this$mapTo$iv$iv
        //    52: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    57: astore          7
        //    59: aload           7
        //    61: invokeinterface java/util/Iterator.hasNext:()Z
        //    66: ifeq            111
        //    69: aload           7
        //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    76: astore          item$iv$iv
        //    78: aload           destination$iv$iv
        //    80: aload           item$iv$iv
        //    82: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //    85: astore          9
        //    87: astore          11
        //    89: iconst_0       
        //    90: istore          $i$a$-map-LazyPackageViewDescriptorImpl$memberScope$1$scopes$1
        //    92: aload           it
        //    94: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    99: aload           11
        //   101: swap           
        //   102: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   107: pop            
        //   108: goto            59
        //   111: aload           destination$iv$iv
        //   113: checkcast       Ljava/util/List;
        //   116: nop            
        //   117: checkcast       Ljava/util/Collection;
        //   120: new             Lkotlin/reflect/jvm/internal/impl/descriptors/impl/SubpackagesScope;
        //   123: dup            
        //   124: aload_0         /* this$0 */
        //   125: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.getModule:()Lkotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl;
        //   128: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //   131: aload_0         /* this$0 */
        //   132: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.getFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   135: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/SubpackagesScope.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lkotlin/reflect/jvm/internal/impl/name/FqName;)V
        //   138: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   141: astore_1        /* scopes */
        //   142: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope$Companion;
        //   145: new             Ljava/lang/StringBuilder;
        //   148: dup            
        //   149: invokespecial   java/lang/StringBuilder.<init>:()V
        //   152: ldc_w           "package view scope for "
        //   155: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   158: aload_0         /* this$0 */
        //   159: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.getFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   162: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   165: ldc_w           " in "
        //   168: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   171: aload_0         /* this$0 */
        //   172: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.getModule:()Lkotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl;
        //   175: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   178: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   181: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   184: aload_1         /* scopes */
        //   185: checkcast       Ljava/lang/Iterable;
        //   188: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope$Companion.create:(Ljava/lang/String;Ljava/lang/Iterable;)Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   191: areturn        
        //    StackMapTable: 00 04 10 FF 00 2A 00 08 07 00 02 00 00 00 00 07 00 E1 00 07 00 E7 00 00 F9 00 33 FF 00 4F 00 00 00 01 07 00 17
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(LazyPackageViewDescriptorImpl.class, "fragments", "getFragments()Ljava/util/List;", 0)), Reflection.property1(new PropertyReference1Impl(LazyPackageViewDescriptorImpl.class, "empty", "getEmpty()Z", 0)) };
    }
}
