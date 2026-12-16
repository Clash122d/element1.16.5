// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.SmartList;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nStaticScopeForKotlinEnum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticScopeForKotlinEnum.kt\norg/jetbrains/kotlin/resolve/scopes/StaticScopeForKotlinEnum\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1#2:69\n865#3,2:70\n865#3,2:72\n*S KotlinDebug\n*F\n+ 1 StaticScopeForKotlinEnum.kt\norg/jetbrains/kotlin/resolve/scopes/StaticScopeForKotlinEnum\n*L\n59#1:70,2\n62#1:72,2\n*E\n" })
public final class StaticScopeForKotlinEnum extends MemberScopeImpl
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ClassDescriptor containingClass;
    private final boolean enumEntriesCanBeUsed;
    @NotNull
    private final NotNullLazyValue functions$delegate;
    @NotNull
    private final NotNullLazyValue properties$delegate;
    
    public StaticScopeForKotlinEnum(@NotNull final StorageManager storageManager, @NotNull final ClassDescriptor containingClass, final boolean enumEntriesCanBeUsed) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.containingClass = containingClass;
        this.enumEntriesCanBeUsed = enumEntriesCanBeUsed;
        final boolean b = this.containingClass.getKind() == ClassKind.ENUM_CLASS;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Class should be an enum: " + this.containingClass));
        }
        this.functions$delegate = storageManager.createLazyValue((Function0<?>)new StaticScopeForKotlinEnum$$Lambda$0(this));
        this.properties$delegate = storageManager.createLazyValue((Function0<?>)new StaticScopeForKotlinEnum$$Lambda$1(this));
    }
    
    @Nullable
    public Void getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }
    
    private final List<SimpleFunctionDescriptor> getFunctions() {
        return StorageKt.getValue((NotNullLazyValue<? extends List<SimpleFunctionDescriptor>>)this.functions$delegate, (Object)this, (KProperty<?>)StaticScopeForKotlinEnum.$$delegatedProperties[0]);
    }
    
    private final List<PropertyDescriptor> getProperties() {
        return StorageKt.getValue((NotNullLazyValue<? extends List<PropertyDescriptor>>)this.properties$delegate, (Object)this, (KProperty<?>)StaticScopeForKotlinEnum.$$delegatedProperties[1]);
    }
    
    @NotNull
    @Override
    public List<CallableMemberDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return CollectionsKt___CollectionsKt.plus((Collection<? extends CallableMemberDescriptor>)this.getFunctions(), (Iterable<? extends CallableMemberDescriptor>)this.getProperties());
    }
    
    @NotNull
    @Override
    public SmartList<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* location */
        //     7: ldc             "location"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/StaticScopeForKotlinEnum.getFunctions:()Ljava/util/List;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_3       
        //    20: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList;
        //    23: dup            
        //    24: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList.<init>:()V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv
        //    32: iconst_0       
        //    33: istore          $i$f$filterTo
        //    35: aload_3         /* $this$filterTo$iv */
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          6
        //    43: aload           6
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            99
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          element$iv
        //    62: aload           element$iv
        //    64: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    67: astore          it
        //    69: iconst_0       
        //    70: istore          $i$a$-filterTo-StaticScopeForKotlinEnum$getContributedFunctions$1
        //    72: aload           it
        //    74: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    79: aload_1         /* name */
        //    80: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    83: ifeq            43
        //    86: aload           destination$iv
        //    88: aload           element$iv
        //    90: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    95: pop            
        //    96: goto            43
        //    99: aload           destination$iv
        //   101: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList;
        //   104: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 02 FF 00 2B 00 07 00 07 00 9D 00 00 07 00 85 00 07 00 9F 00 00 FF 00 37 00 05 00 00 00 00 07 00 85 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* location */
        //     7: ldc             "location"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/StaticScopeForKotlinEnum.getProperties:()Ljava/util/List;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_3       
        //    20: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList;
        //    23: dup            
        //    24: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList.<init>:()V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv
        //    32: iconst_0       
        //    33: istore          $i$f$filterTo
        //    35: aload_3         /* $this$filterTo$iv */
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          6
        //    43: aload           6
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            99
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          element$iv
        //    62: aload           element$iv
        //    64: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //    67: astore          it
        //    69: iconst_0       
        //    70: istore          $i$a$-filterTo-StaticScopeForKotlinEnum$getContributedVariables$1
        //    72: aload           it
        //    74: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    79: aload_1         /* name */
        //    80: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    83: ifeq            43
        //    86: aload           destination$iv
        //    88: aload           element$iv
        //    90: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    95: pop            
        //    96: goto            43
        //    99: aload           destination$iv
        //   101: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
        //    StackMapTable: 00 02 FF 00 2B 00 07 00 07 00 9D 00 00 07 00 85 00 07 00 9F 00 00 FF 00 37 00 05 00 00 00 00 07 00 85 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final List functions_delegate$lambda$1(final StaticScopeForKotlinEnum this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return CollectionsKt__CollectionsKt.listOf(new SimpleFunctionDescriptor[] { DescriptorFactory.createEnumValueOfMethod(this$0.containingClass), DescriptorFactory.createEnumValuesMethod(this$0.containingClass) });
    }
    
    private static final List properties_delegate$lambda$2(final StaticScopeForKotlinEnum this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.enumEntriesCanBeUsed ? CollectionsKt__CollectionsKt.listOfNotNull(DescriptorFactory.createEnumEntriesProperty(this$0.containingClass)) : CollectionsKt__CollectionsKt.emptyList();
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(StaticScopeForKotlinEnum.class), "functions", "getFunctions()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(StaticScopeForKotlinEnum.class), "properties", "getProperties()Ljava/util/List;")) };
    }
}
