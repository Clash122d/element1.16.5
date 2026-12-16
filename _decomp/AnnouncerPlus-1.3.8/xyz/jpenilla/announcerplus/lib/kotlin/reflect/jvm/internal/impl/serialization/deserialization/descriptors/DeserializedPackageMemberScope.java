// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nDeserializedPackageMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedPackageMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedPackageMemberScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1368#2:82\n1454#2,5:83\n1755#2,3:88\n*S KotlinDebug\n*F\n+ 1 DeserializedPackageMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedPackageMemberScope\n*L\n55#1:82\n55#1:83,5\n58#1:88,3\n*E\n" })
public class DeserializedPackageMemberScope extends DeserializedMemberScope
{
    @NotNull
    private final PackageFragmentDescriptor packageDescriptor;
    @NotNull
    private final String debugName;
    @NotNull
    private final FqName packageFqName;
    
    public DeserializedPackageMemberScope(@NotNull final PackageFragmentDescriptor packageDescriptor, @NotNull final ProtoBuf.Package proto, @NotNull final NameResolver nameResolver, @NotNull final BinaryVersion metadataVersion, @Nullable final DeserializedContainerSource containerSource, @NotNull final DeserializationComponents components, @NotNull final String debugName, @NotNull final Function0<? extends Collection<Name>> classNames) {
        Intrinsics.checkNotNullParameter(packageDescriptor, "packageDescriptor");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(classNames, "classNames");
        final ProtoBuf.TypeTable typeTable = proto.getTypeTable();
        Intrinsics.checkNotNullExpressionValue(typeTable, "getTypeTable(...)");
        final TypeTable typeTable2 = new TypeTable(typeTable);
        final VersionRequirementTable.Companion companion = VersionRequirementTable.Companion;
        final ProtoBuf.VersionRequirementTable versionRequirementTable = proto.getVersionRequirementTable();
        Intrinsics.checkNotNullExpressionValue(versionRequirementTable, "getVersionRequirementTable(...)");
        final DeserializationContext context = components.createContext(packageDescriptor, nameResolver, typeTable2, companion.create(versionRequirementTable), metadataVersion, containerSource);
        final List<ProtoBuf.Function> functionList = proto.getFunctionList();
        Intrinsics.checkNotNullExpressionValue(functionList, "getFunctionList(...)");
        final List<ProtoBuf.Property> propertyList = proto.getPropertyList();
        Intrinsics.checkNotNullExpressionValue(propertyList, "getPropertyList(...)");
        final List<ProtoBuf.TypeAlias> typeAliasList = proto.getTypeAliasList();
        Intrinsics.checkNotNullExpressionValue(typeAliasList, "getTypeAliasList(...)");
        super(context, functionList, propertyList, typeAliasList, classNames);
        this.packageDescriptor = packageDescriptor;
        this.debugName = debugName;
        this.packageFqName = this.packageDescriptor.getFqName();
    }
    
    @NotNull
    @Override
    public List<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "kindFilter"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameFilter */
        //     7: ldc             "nameFilter"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: aload_1         /* kindFilter */
        //    14: aload_2         /* nameFilter */
        //    15: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
        //    18: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
        //    21: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPackageMemberScope.computeDescriptors:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    24: aload_0         /* this */
        //    25: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPackageMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    28: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //    31: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getFictitiousClassDescriptorFactories:()Ljava/lang/Iterable;
        //    34: astore_3       
        //    35: astore          12
        //    37: iconst_0       
        //    38: istore          $i$f$flatMap
        //    40: aload_3         /* $this$flatMap$iv */
        //    41: astore          5
        //    43: new             Ljava/util/ArrayList;
        //    46: dup            
        //    47: invokespecial   java/util/ArrayList.<init>:()V
        //    50: checkcast       Ljava/util/Collection;
        //    53: astore          destination$iv$iv
        //    55: iconst_0       
        //    56: istore          $i$f$flatMapTo
        //    58: aload           $this$flatMapTo$iv$iv
        //    60: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    65: astore          8
        //    67: aload           8
        //    69: invokeinterface java/util/Iterator.hasNext:()Z
        //    74: ifeq            123
        //    77: aload           8
        //    79: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    84: astore          element$iv$iv
        //    86: aload           element$iv$iv
        //    88: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/deserialization/ClassDescriptorFactory;
        //    91: astore          it
        //    93: iconst_0       
        //    94: istore          $i$a$-flatMap-DeserializedPackageMemberScope$getContributedDescriptors$1
        //    96: aload           it
        //    98: aload_0         /* this */
        //    99: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPackageMemberScope.packageFqName:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   102: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/deserialization/ClassDescriptorFactory.getAllContributedClassesIfPossible:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Ljava/util/Collection;
        //   107: checkcast       Ljava/lang/Iterable;
        //   110: astore          list$iv$iv
        //   112: aload           destination$iv$iv
        //   114: aload           list$iv$iv
        //   116: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   119: pop            
        //   120: goto            67
        //   123: aload           destination$iv$iv
        //   125: checkcast       Ljava/util/List;
        //   128: nop            
        //   129: aload           12
        //   131: swap           
        //   132: checkcast       Ljava/lang/Iterable;
        //   135: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   138: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;
        //    StackMapTable: 00 02 FF 00 43 00 0D 07 00 02 00 00 00 00 00 07 00 A6 00 07 00 AE 00 00 00 07 00 A6 00 00 FF 00 37 00 0D 00 00 00 00 00 00 07 00 A6 00 00 00 00 00 07 00 A6 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected boolean hasClass(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!super.hasClass(name)) {
            final Iterable $this$any$iv = this.getC().getComponents().getFictitiousClassDescriptorFactories();
            final int $i$f$any = 0;
            boolean b = false;
            Label_0107: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final ClassDescriptorFactory it = (ClassDescriptorFactory)element$iv;
                        final int n = 0;
                        if (it.shouldCreateClass(this.packageFqName, name)) {
                            b = true;
                            break Label_0107;
                        }
                    }
                    b = false;
                }
            }
            if (!b) {
                return false;
            }
        }
        return true;
    }
    
    @NotNull
    @Override
    protected ClassId createClassId(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ClassId(this.packageFqName, name);
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        this.recordLookup(name, location);
        return super.getContributedClassifier(name, location);
    }
    
    @Override
    public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        UtilsKt.record(this.getC().getComponents().getLookupTracker(), location, this.packageDescriptor, name);
    }
    
    @NotNull
    @Override
    protected Set<Name> getNonDeclaredFunctionNames() {
        return SetsKt__SetsKt.emptySet();
    }
    
    @NotNull
    @Override
    protected Set<Name> getNonDeclaredVariableNames() {
        return SetsKt__SetsKt.emptySet();
    }
    
    @Nullable
    @Override
    protected Set<Name> getNonDeclaredClassifierNames() {
        return SetsKt__SetsKt.emptySet();
    }
    
    @Override
    protected void addEnumEntryDescriptors(@NotNull final Collection<DeclarationDescriptor> result, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.debugName;
    }
}
