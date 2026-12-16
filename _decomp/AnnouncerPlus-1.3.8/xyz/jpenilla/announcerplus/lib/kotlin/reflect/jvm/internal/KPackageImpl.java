// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Triple;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KCallable;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001)B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010 \u001a\u00020!H\u0016J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\b\u0010&\u001a\u00020!H\u0016J\b\u0010'\u001a\u00020(H\u0016R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\f\u0012\b\u0012\u00060\nR\u00020\u00000\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00038TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0015¨\u0006*" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPackageImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "jClass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "getJClass", "()Ljava/lang/Class;", "data", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPackageImpl$Data;", "methodOwner", "getMethodOwner", "scope", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "members", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable;", "getMembers", "()Ljava/util/Collection;", "constructorDescriptors", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "getProperties", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "name", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;", "getFunctions", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "getLocalProperty", "index", "", "equals", "", "other", "", "hashCode", "toString", "", "Data", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nKPackageImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPackageImpl.kt\nkotlin/reflect/jvm/internal/KPackageImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n" })
public final class KPackageImpl extends KDeclarationContainerImpl
{
    @NotNull
    private final Class<?> jClass;
    @NotNull
    private final Lazy<Data> data;
    
    public KPackageImpl(@NotNull final Class<?> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.jClass = jClass;
        this.data = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<? extends Data>)new KPackageImpl$$Lambda$0(this));
    }
    
    @NotNull
    @Override
    public Class<?> getJClass() {
        return this.jClass;
    }
    
    @NotNull
    @Override
    protected Class<?> getMethodOwner() {
        Class<?> clazz;
        if ((clazz = this.data.getValue().getMultifileFacade()) == null) {
            clazz = this.getJClass();
        }
        return clazz;
    }
    
    private final MemberScope getScope() {
        return this.data.getValue().getScope();
    }
    
    @NotNull
    @Override
    public Collection<KCallable<?>> getMembers() {
        return (Collection<KCallable<?>>)this.data.getValue().getMembers();
    }
    
    @NotNull
    @Override
    public Collection<ConstructorDescriptor> getConstructorDescriptors() {
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getProperties(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (Collection<PropertyDescriptor>)this.getScope().getContributedVariables(name, NoLookupLocation.FROM_REFLECTION);
    }
    
    @NotNull
    @Override
    public Collection<FunctionDescriptor> getFunctions(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (Collection<FunctionDescriptor>)this.getScope().getContributedFunctions(name, NoLookupLocation.FROM_REFLECTION);
    }
    
    @Nullable
    @Override
    public PropertyDescriptor getLocalProperty(final int index) {
        final Triple<JvmNameResolver, ProtoBuf.Package, JvmMetadataVersion> metadata = this.data.getValue().getMetadata();
        PropertyDescriptor propertyDescriptor;
        if (metadata != null) {
            final Triple<JvmNameResolver, ProtoBuf.Package, JvmMetadataVersion> triple = metadata;
            final int n = 0;
            final JvmNameResolver nameResolver = triple.component1();
            final ProtoBuf.Package packageProto = triple.component2();
            final JvmMetadataVersion metadataVersion = triple.component3();
            final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = packageProto;
            final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, List<ProtoBuf.Property>> packageLocalVariable = JvmProtoBuf.packageLocalVariable;
            Intrinsics.checkNotNullExpressionValue(packageLocalVariable, "packageLocalVariable");
            final ProtoBuf.Property property = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, List<ProtoBuf.Property>>)packageLocalVariable, index);
            if (property != null) {
                final ProtoBuf.Property proto = property;
                final int n2 = 0;
                final Class<?> jClass = this.getJClass();
                final MessageLite proto2 = proto;
                final NameResolver nameResolver2 = nameResolver;
                final ProtoBuf.TypeTable typeTable = packageProto.getTypeTable();
                Intrinsics.checkNotNullExpressionValue(typeTable, "getTypeTable(...)");
                propertyDescriptor = UtilKt.deserializeToDescriptor(jClass, proto2, nameResolver2, new TypeTable(typeTable), (BinaryVersion)metadataVersion, (Function2<? super MemberDeserializer, ? super MessageLite, ? extends PropertyDescriptor>)KPackageImpl$getLocalProperty$1$1.KPackageImpl$getLocalProperty$1$1$1.INSTANCE);
            }
            else {
                propertyDescriptor = null;
            }
        }
        else {
            propertyDescriptor = null;
        }
        return propertyDescriptor;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof KPackageImpl && Intrinsics.areEqual(this.getJClass(), ((KPackageImpl)other).getJClass());
    }
    
    @Override
    public int hashCode() {
        return this.getJClass().hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "file class " + ReflectClassUtilKt.getClassId(this.getJClass()).asSingleFqName();
    }
    
    private static final Data data$lambda$0(final KPackageImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return new Data();
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR!\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R/\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR%\u0010\u001e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030 0\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\n\u001a\u0004\b!\u0010\"¨\u0006$" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPackageImpl$Data;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "<init>", "(Lkotlin/reflect/jvm/internal/KPackageImpl;)V", "xyz.jpenilla.announcerplus.lib.kotlinClass", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectKotlinClass;", "getKotlinClass", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", "xyz.jpenilla.announcerplus.lib.kotlinClass$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "scope", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "scope$delegate", "multifileFacade", "Ljava/lang/Class;", "getMultifileFacade", "()Ljava/lang/Class;", "multifileFacade$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "metadata", "Lxyz/jpenilla/announcerplus/lib/kotlin/Triple;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;", "getMetadata", "()Lkotlin/Triple;", "metadata$delegate", "members", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl;", "getMembers", "()Ljava/util/Collection;", "members$delegate", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    private final class Data extends KDeclarationContainerImpl.Data
    {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
        @NotNull
        private final ReflectProperties.LazySoftVal kotlinClass$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal scope$delegate;
        @NotNull
        private final Lazy multifileFacade$delegate;
        @NotNull
        private final Lazy metadata$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal members$delegate;
        
        public Data() {
            this.kotlinClass$delegate = ReflectProperties.lazySoft((Function0<Object>)new KPackageImpl$Data$$Lambda$0(KPackageImpl.this));
            this.scope$delegate = ReflectProperties.lazySoft((Function0<Object>)new KPackageImpl$Data$$Lambda$1(this));
            this.multifileFacade$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new KPackageImpl$Data$$Lambda$2(this, KPackageImpl.this));
            this.metadata$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new KPackageImpl$Data$$Lambda$3(this));
            this.members$delegate = ReflectProperties.lazySoft((Function0<Object>)new KPackageImpl$Data$$Lambda$4(KPackageImpl.this, this));
        }
        
        private final ReflectKotlinClass getKotlinClass() {
            return (ReflectKotlinClass)this.kotlinClass$delegate.getValue(this, Data.$$delegatedProperties[0]);
        }
        
        @NotNull
        public final MemberScope getScope() {
            final Object value = this.scope$delegate.getValue(this, Data.$$delegatedProperties[1]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (MemberScope)value;
        }
        
        @Nullable
        public final Class<?> getMultifileFacade() {
            return this.multifileFacade$delegate.getValue();
        }
        
        @Nullable
        public final Triple<JvmNameResolver, ProtoBuf.Package, JvmMetadataVersion> getMetadata() {
            return this.metadata$delegate.getValue();
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getMembers() {
            final Object value = this.members$delegate.getValue(this, Data.$$delegatedProperties[2]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Collection<KCallableImpl<?>>)value;
        }
        
        private static final ReflectKotlinClass kotlinClass_delegate$lambda$0(final KPackageImpl this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return ReflectKotlinClass.Factory.create(this$0.getJClass());
        }
        
        private static final MemberScope scope_delegate$lambda$1(final Data this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            final ReflectKotlinClass klass = this$0.getKotlinClass();
            return (klass != null) ? this$0.getModuleData().getPackagePartScopeCache().getPackagePartScope(klass) : MemberScope.Empty.INSTANCE;
        }
        
        private static final Class multifileFacade_delegate$lambda$2(final Data this$0, final KPackageImpl this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            final ReflectKotlinClass kotlinClass = this$0.getKotlinClass();
            String multifileClassName = null;
            Label_0035: {
                if (kotlinClass != null) {
                    final KotlinClassHeader classHeader = kotlinClass.getClassHeader();
                    if (classHeader != null) {
                        multifileClassName = classHeader.getMultifileClassName();
                        break Label_0035;
                    }
                }
                multifileClassName = null;
            }
            final String facadeName = multifileClassName;
            return (facadeName != null && facadeName.length() > 0) ? this$1.getJClass().getClassLoader().loadClass(StringsKt__StringsJVMKt.replace$default(facadeName, '/', '.', false, 4, null)) : null;
        }
        
        private static final Triple metadata_delegate$lambda$4(final Data this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            final ReflectKotlinClass kotlinClass = this$0.getKotlinClass();
            if (kotlinClass != null) {
                final KotlinClassHeader classHeader = kotlinClass.getClassHeader();
                if (classHeader != null) {
                    final KotlinClassHeader header = classHeader;
                    final int n = 0;
                    final String[] data = header.getData();
                    final String[] strings = header.getStrings();
                    Triple triple;
                    if (data != null && strings != null) {
                        final Pair<JvmNameResolver, ProtoBuf.Package> packageData = JvmProtoBufUtil.readPackageDataFrom(data, strings);
                        final JvmNameResolver nameResolver = packageData.component1();
                        final ProtoBuf.Package proto = packageData.component2();
                        triple = new Triple(nameResolver, proto, header.getMetadataVersion());
                    }
                    else {
                        triple = null;
                    }
                    return triple;
                }
            }
            return null;
        }
        
        private static final Collection members_delegate$lambda$5(final KPackageImpl this$0, final Data this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            return this$0.getMembers(this$1.getScope(), MemberBelonginess.DECLARED);
        }
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "xyz.jpenilla.announcerplus.lib.kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "members", "getMembers()Ljava/util/Collection;")) };
        }
    }
}
