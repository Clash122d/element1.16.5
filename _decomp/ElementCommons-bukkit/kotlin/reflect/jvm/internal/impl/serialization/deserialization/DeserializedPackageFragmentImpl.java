// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolverImpl;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.jvm.internal.SourceDebugExtension;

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
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializedPackageFragmentImpl.getClassDataFinder:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder;
        //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.getAllClassIds:()Ljava/util/Collection;
        //     7: checkcast       Ljava/lang/Iterable;
        //    10: astore_1        /* $this$filter$iv */
        //    11: iconst_0       
        //    12: istore_2        /* $i$f$filter */
        //    13: aload_1         /* $this$filter$iv */
        //    14: astore_3       
        //    15: new             Ljava/util/ArrayList;
        //    18: dup            
        //    19: invokespecial   java/util/ArrayList.<init>:()V
        //    22: checkcast       Ljava/util/Collection;
        //    25: astore          destination$iv$iv
        //    27: iconst_0       
        //    28: istore          $i$f$filterTo
        //    30: aload_3         /* $this$filterTo$iv$iv */
        //    31: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    36: astore          6
        //    38: aload           6
        //    40: invokeinterface java/util/Iterator.hasNext:()Z
        //    45: ifeq            112
        //    48: aload           6
        //    50: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    55: astore          element$iv$iv
        //    57: aload           element$iv$iv
        //    59: checkcast       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //    62: astore          classId
        //    64: iconst_0       
        //    65: istore          $i$a$-filter-DeserializedPackageFragmentImpl$initialize$1$1
        //    67: aload           classId
        //    69: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.isNestedClass:()Z
        //    72: ifne            95
        //    75: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer.Companion:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer$Companion;
        //    78: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer$Companion.getBLACK_LIST:()Ljava/util/Set;
        //    81: aload           classId
        //    83: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //    88: ifne            95
        //    91: iconst_1       
        //    92: goto            96
        //    95: iconst_0       
        //    96: ifeq            38
        //    99: aload           destination$iv$iv
        //   101: aload           element$iv$iv
        //   103: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   108: pop            
        //   109: goto            38
        //   112: aload           destination$iv$iv
        //   114: checkcast       Ljava/util/List;
        //   117: nop            
        //   118: checkcast       Ljava/lang/Iterable;
        //   121: astore_1       
        //   122: nop            
        //   123: iconst_0       
        //   124: istore_2        /* $i$f$map */
        //   125: aload_1         /* $this$map$iv */
        //   126: astore_3       
        //   127: new             Ljava/util/ArrayList;
        //   130: dup            
        //   131: aload_1         /* $this$map$iv */
        //   132: bipush          10
        //   134: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   137: invokespecial   java/util/ArrayList.<init>:(I)V
        //   140: checkcast       Ljava/util/Collection;
        //   143: astore          destination$iv$iv
        //   145: iconst_0       
        //   146: istore          $i$f$mapTo
        //   148: aload_3         /* $this$mapTo$iv$iv */
        //   149: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   154: astore          6
        //   156: aload           6
        //   158: invokeinterface java/util/Iterator.hasNext:()Z
        //   163: ifeq            206
        //   166: aload           6
        //   168: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   173: astore          item$iv$iv
        //   175: aload           destination$iv$iv
        //   177: aload           item$iv$iv
        //   179: checkcast       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   182: astore          8
        //   184: astore          10
        //   186: iconst_0       
        //   187: istore          $i$a$-map-DeserializedPackageFragmentImpl$initialize$1$2
        //   189: aload           it
        //   191: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   194: aload           10
        //   196: swap           
        //   197: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   202: pop            
        //   203: goto            156
        //   206: aload           destination$iv$iv
        //   208: checkcast       Ljava/util/List;
        //   211: nop            
        //   212: checkcast       Ljava/util/Collection;
        //   215: areturn        
        //    StackMapTable: 00 06 FF 00 26 00 07 00 00 00 00 07 00 C7 00 07 00 CD 00 00 FC 00 38 07 00 78 40 01 F8 00 0F FD 00 2B 00 07 00 CD F9 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
