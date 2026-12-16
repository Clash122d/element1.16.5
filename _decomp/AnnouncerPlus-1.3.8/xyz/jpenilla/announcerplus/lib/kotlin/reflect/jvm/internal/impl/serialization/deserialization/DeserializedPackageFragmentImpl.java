// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolverImpl;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nDeserializedPackageFragmentImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedPackageFragmentImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/DeserializedPackageFragmentImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n774#2:64\n865#2,2:65\n1557#2:67\n1628#2,3:68\n*S KotlinDebug\n*F\n+ 1 DeserializedPackageFragmentImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/DeserializedPackageFragmentImpl\n*L\n54#1:64\n54#1:65,2\n56#1:67\n56#1:68,3\n*E\n" })
public abstract class DeserializedPackageFragmentImpl extends DeserializedPackageFragment
{
    @NotNull
    private final BinaryVersion metadataVersion;
    @Nullable
    private final DeserializedContainerSource containerSource;
    @NotNull
    private final NameResolverImpl nameResolver;
    @NotNull
    private final ProtoBasedClassDataFinder classDataFinder;
    @Nullable
    private ProtoBuf.PackageFragment _proto;
    private MemberScope _memberScope;
    
    public DeserializedPackageFragmentImpl(@NotNull final FqName fqName, @NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module, @NotNull final ProtoBuf.PackageFragment proto, @NotNull final BinaryVersion metadataVersion, @Nullable final DeserializedContainerSource containerSource) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        super(fqName, storageManager, module);
        this.metadataVersion = metadataVersion;
        this.containerSource = containerSource;
        final ProtoBuf.StringTable strings = proto.getStrings();
        Intrinsics.checkNotNullExpressionValue(strings, "getStrings(...)");
        final ProtoBuf.QualifiedNameTable qualifiedNames = proto.getQualifiedNames();
        Intrinsics.checkNotNullExpressionValue(qualifiedNames, "getQualifiedNames(...)");
        this.nameResolver = new NameResolverImpl(strings, qualifiedNames);
        this.classDataFinder = new ProtoBasedClassDataFinder(proto, this.nameResolver, this.metadataVersion, new DeserializedPackageFragmentImpl$$Lambda$0(this));
        this._proto = proto;
    }
    
    @NotNull
    @Override
    public ProtoBasedClassDataFinder getClassDataFinder() {
        return this.classDataFinder;
    }
    
    @Override
    public void initialize(@NotNull final DeserializationComponents components) {
        Intrinsics.checkNotNullParameter(components, "components");
        final ProtoBuf.PackageFragment proto2 = this._proto;
        if (proto2 == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize".toString());
        }
        final ProtoBuf.PackageFragment proto = proto2;
        this._proto = null;
        final PackageFragmentDescriptor packageDescriptor = this;
        final ProtoBuf.Package package1 = proto.getPackage();
        Intrinsics.checkNotNullExpressionValue(package1, "getPackage(...)");
        this._memberScope = new DeserializedPackageMemberScope(packageDescriptor, package1, this.nameResolver, this.metadataVersion, this.containerSource, components, "scope of " + this, new DeserializedPackageFragmentImpl$$Lambda$1(this));
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        MemberScope memberScope;
        if ((memberScope = this._memberScope) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_memberScope");
            memberScope = null;
        }
        return memberScope;
    }
    
    private static final SourceElement classDataFinder$lambda$0(final DeserializedPackageFragmentImpl this$0, final ClassId it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        final DeserializedContainerSource containerSource = this$0.containerSource;
        SourceElement no_SOURCE;
        if (containerSource != null) {
            no_SOURCE = containerSource;
        }
        else {
            Intrinsics.checkNotNullExpressionValue(no_SOURCE = SourceElement.NO_SOURCE, "NO_SOURCE");
        }
        return no_SOURCE;
    }
    
    private static final Collection initialize$lambda$3(final DeserializedPackageFragmentImpl this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "this$0"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this$0 */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializedPackageFragmentImpl.getClassDataFinder:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder;
        //    10: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.getAllClassIds:()Ljava/util/Collection;
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_1        /* $this$filter$iv */
        //    17: iconst_0       
        //    18: istore_2        /* $i$f$filter */
        //    19: aload_1         /* $this$filter$iv */
        //    20: astore_3       
        //    21: new             Ljava/util/ArrayList;
        //    24: dup            
        //    25: invokespecial   java/util/ArrayList.<init>:()V
        //    28: checkcast       Ljava/util/Collection;
        //    31: astore          destination$iv$iv
        //    33: iconst_0       
        //    34: istore          $i$f$filterTo
        //    36: aload_3         /* $this$filterTo$iv$iv */
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          6
        //    44: aload           6
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            118
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          element$iv$iv
        //    63: aload           element$iv$iv
        //    65: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //    68: astore          classId
        //    70: iconst_0       
        //    71: istore          $i$a$-filter-DeserializedPackageFragmentImpl$initialize$1$1
        //    73: aload           classId
        //    75: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.isNestedClass:()Z
        //    78: ifne            101
        //    81: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer$Companion;
        //    84: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer$Companion.getBLACK_LIST:()Ljava/util/Set;
        //    87: aload           classId
        //    89: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //    94: ifne            101
        //    97: iconst_1       
        //    98: goto            102
        //   101: iconst_0       
        //   102: ifeq            44
        //   105: aload           destination$iv$iv
        //   107: aload           element$iv$iv
        //   109: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   114: pop            
        //   115: goto            44
        //   118: aload           destination$iv$iv
        //   120: checkcast       Ljava/util/List;
        //   123: nop            
        //   124: checkcast       Ljava/lang/Iterable;
        //   127: astore_1       
        //   128: nop            
        //   129: iconst_0       
        //   130: istore_2        /* $i$f$map */
        //   131: aload_1         /* $this$map$iv */
        //   132: astore_3       
        //   133: new             Ljava/util/ArrayList;
        //   136: dup            
        //   137: aload_1         /* $this$map$iv */
        //   138: bipush          10
        //   140: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   143: invokespecial   java/util/ArrayList.<init>:(I)V
        //   146: checkcast       Ljava/util/Collection;
        //   149: astore          destination$iv$iv
        //   151: iconst_0       
        //   152: istore          $i$f$mapTo
        //   154: aload_3         /* $this$mapTo$iv$iv */
        //   155: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   160: astore          6
        //   162: aload           6
        //   164: invokeinterface java/util/Iterator.hasNext:()Z
        //   169: ifeq            212
        //   172: aload           6
        //   174: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   179: astore          item$iv$iv
        //   181: aload           destination$iv$iv
        //   183: aload           item$iv$iv
        //   185: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   188: astore          8
        //   190: astore          10
        //   192: iconst_0       
        //   193: istore          $i$a$-map-DeserializedPackageFragmentImpl$initialize$1$2
        //   195: aload           it
        //   197: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   200: aload           10
        //   202: swap           
        //   203: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   208: pop            
        //   209: goto            162
        //   212: aload           destination$iv$iv
        //   214: checkcast       Ljava/util/List;
        //   217: nop            
        //   218: checkcast       Ljava/util/Collection;
        //   221: areturn        
        //    StackMapTable: 00 06 FF 00 2C 00 07 00 00 00 00 07 00 C8 00 07 00 CE 00 00 FC 00 38 07 00 78 40 01 F8 00 0F FD 00 2B 00 07 00 CE F9 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
