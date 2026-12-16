// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;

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
        PackageViewDescriptor package1;
        if (this.getFqName().isRoot()) {
            package1 = null;
        }
        else {
            final ModuleDescriptorImpl module = this.getModule();
            final FqName parent = this.getFqName().parent();
            Intrinsics.checkNotNullExpressionValue(parent, "parent(...)");
            package1 = module.getPackage(parent);
        }
        return package1;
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
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return PackageFragmentProviderKt.packageFragments(this$0.getModule().getPackageFragmentProvider(), this$0.getFqName());
    }
    
    private static final boolean empty_delegate$lambda$1(final LazyPackageViewDescriptorImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return PackageFragmentProviderKt.isEmpty(this$0.getModule().getPackageFragmentProvider(), this$0.getFqName());
    }
    
    private static final MemberScope memberScope$lambda$3(final LazyPackageViewDescriptorImpl this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "this$0"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this$0 */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.isEmpty:()Z
        //    10: ifeq            22
        //    13: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope$Empty.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope$Empty;
        //    16: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    19: goto            197
        //    22: aload_0         /* this$0 */
        //    23: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.getFragments:()Ljava/util/List;
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: astore_2        /* $this$map$iv */
        //    30: iconst_0       
        //    31: istore_3        /* $i$f$map */
        //    32: aload_2         /* $this$map$iv */
        //    33: astore          4
        //    35: new             Ljava/util/ArrayList;
        //    38: dup            
        //    39: aload_2         /* $this$map$iv */
        //    40: bipush          10
        //    42: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    45: invokespecial   java/util/ArrayList.<init>:(I)V
        //    48: checkcast       Ljava/util/Collection;
        //    51: astore          destination$iv$iv
        //    53: iconst_0       
        //    54: istore          $i$f$mapTo
        //    56: aload           $this$mapTo$iv$iv
        //    58: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    63: astore          7
        //    65: aload           7
        //    67: invokeinterface java/util/Iterator.hasNext:()Z
        //    72: ifeq            117
        //    75: aload           7
        //    77: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    82: astore          item$iv$iv
        //    84: aload           destination$iv$iv
        //    86: aload           item$iv$iv
        //    88: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //    91: astore          9
        //    93: astore          11
        //    95: iconst_0       
        //    96: istore          $i$a$-map-LazyPackageViewDescriptorImpl$memberScope$1$scopes$1
        //    98: aload           it
        //   100: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   105: aload           11
        //   107: swap           
        //   108: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   113: pop            
        //   114: goto            65
        //   117: aload           destination$iv$iv
        //   119: checkcast       Ljava/util/List;
        //   122: nop            
        //   123: checkcast       Ljava/util/Collection;
        //   126: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/SubpackagesScope;
        //   129: dup            
        //   130: aload_0         /* this$0 */
        //   131: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.getModule:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl;
        //   134: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //   137: aload_0         /* this$0 */
        //   138: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.getFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   141: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/SubpackagesScope.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)V
        //   144: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   147: astore_1        /* scopes */
        //   148: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope$Companion;
        //   151: new             Ljava/lang/StringBuilder;
        //   154: dup            
        //   155: invokespecial   java/lang/StringBuilder.<init>:()V
        //   158: ldc_w           "package view scope for "
        //   161: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   164: aload_0         /* this$0 */
        //   165: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.getFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   168: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   171: ldc_w           " in "
        //   174: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   177: aload_0         /* this$0 */
        //   178: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyPackageViewDescriptorImpl.getModule:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl;
        //   181: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ModuleDescriptorImpl.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   184: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   187: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   190: aload_1         /* scopes */
        //   191: checkcast       Ljava/lang/Iterable;
        //   194: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ChainedMemberScope$Companion.create:(Ljava/lang/String;Ljava/lang/Iterable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   197: areturn        
        //    StackMapTable: 00 04 16 FF 00 2A 00 08 07 00 02 00 00 00 00 07 00 E7 00 07 00 ED 00 00 F9 00 33 FF 00 4F 00 00 00 01 07 00 17
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyPackageViewDescriptorImpl.class), "fragments", "getFragments()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyPackageViewDescriptorImpl.class), "empty", "getEmpty()Z")) };
    }
}
