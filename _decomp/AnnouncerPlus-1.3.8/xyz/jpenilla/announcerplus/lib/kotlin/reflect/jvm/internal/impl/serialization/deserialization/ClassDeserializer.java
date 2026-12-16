// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nClassDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/ClassDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n295#3,2:93\n*S KotlinDebug\n*F\n+ 1 ClassDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/ClassDeserializer\n*L\n57#1:93,2\n*E\n" })
public final class ClassDeserializer
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final DeserializationComponents components;
    @NotNull
    private final Function1<ClassKey, ClassDescriptor> classes;
    @NotNull
    private static final Set<ClassId> BLACK_LIST;
    
    public ClassDeserializer(@NotNull final DeserializationComponents components) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.components = components;
        this.classes = (Function1)this.components.getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super Object, ?>)new ClassDeserializer$$Lambda$0(this));
    }
    
    @Nullable
    public final ClassDescriptor deserializeClass(@NotNull final ClassId classId, @Nullable final ClassData classData) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        return this.classes.invoke(new ClassKey(classId, classData));
    }
    
    public static /* synthetic */ ClassDescriptor deserializeClass$default(final ClassDeserializer classDeserializer, final ClassId classId, ClassData classData, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            classData = null;
        }
        return classDeserializer.deserializeClass(classId, classData);
    }
    
    private final ClassDescriptor createClass(final ClassKey key) {
        final ClassId classId = key.getClassId();
        for (final ClassDescriptorFactory factory : this.components.getFictitiousClassDescriptorFactories()) {
            final ClassDescriptor class1 = factory.createClass(classId);
            if (class1 != null) {
                final ClassDescriptor it = class1;
                final int n = 0;
                return it;
            }
        }
        if (ClassDeserializer.BLACK_LIST.contains(classId)) {
            return null;
        }
        ClassData classData;
        if ((classData = key.getClassData()) == null && (classData = this.components.getClassDataFinder().findClassData(classId)) == null) {
            return null;
        }
        final ClassData classData2 = classData;
        final NameResolver nameResolver = classData2.component1();
        final ProtoBuf.Class classProto = classData2.component2();
        final BinaryVersion metadataVersion = classData2.component3();
        final SourceElement sourceElement = classData2.component4();
        final ClassId outerClassId = classId.getOuterClassId();
        DeserializationContext deserializationContext = null;
        Label_0363: {
            if (outerClassId == null) {
                final List fragments = PackageFragmentProviderKt.packageFragments(this.components.getPackageFragmentProvider(), classId.getPackageFqName());
                final Iterable $this$firstOrNull$iv = fragments;
                final int $i$f$firstOrNull = 0;
                while (true) {
                    for (final Object element$iv : $this$firstOrNull$iv) {
                        final PackageFragmentDescriptor it2 = (PackageFragmentDescriptor)element$iv;
                        final int n2 = 0;
                        if (it2 instanceof DeserializedPackageFragment || ((DeserializedPackageFragment)it2).hasTopLevelClass(classId.getShortClassName())) {
                            final Object o = element$iv;
                            final PackageFragmentDescriptor packageFragmentDescriptor = (PackageFragmentDescriptor)o;
                            if (packageFragmentDescriptor == null) {
                                return null;
                            }
                            final PackageFragmentDescriptor fragment = packageFragmentDescriptor;
                            final DeserializationComponents components = this.components;
                            final PackageFragmentDescriptor descriptor = fragment;
                            final NameResolver nameResolver2 = nameResolver;
                            final ProtoBuf.TypeTable typeTable = classProto.getTypeTable();
                            Intrinsics.checkNotNullExpressionValue(typeTable, "getTypeTable(...)");
                            final TypeTable typeTable2 = new TypeTable(typeTable);
                            final VersionRequirementTable.Companion companion = VersionRequirementTable.Companion;
                            final ProtoBuf.VersionRequirementTable versionRequirementTable = classProto.getVersionRequirementTable();
                            Intrinsics.checkNotNullExpressionValue(versionRequirementTable, "getVersionRequirementTable(...)");
                            deserializationContext = components.createContext(descriptor, nameResolver2, typeTable2, companion.create(versionRequirementTable), metadataVersion, null);
                            break Label_0363;
                        }
                    }
                    final Object o = null;
                    continue;
                }
            }
            final ClassDescriptor deserializeClass$default = deserializeClass$default(this, outerClassId, null, 2, null);
            final DeserializedClassDescriptor deserializedClassDescriptor = (deserializeClass$default instanceof DeserializedClassDescriptor) ? ((DeserializedClassDescriptor)deserializeClass$default) : null;
            if (deserializedClassDescriptor == null) {
                return null;
            }
            final DeserializedClassDescriptor outerClass = deserializedClassDescriptor;
            if (!outerClass.hasNestedClass$deserialization(classId.getShortClassName())) {
                return null;
            }
            deserializationContext = outerClass.getC();
        }
        final DeserializationContext outerContext = deserializationContext;
        return new DeserializedClassDescriptor(outerContext, classProto, nameResolver, metadataVersion, sourceElement);
    }
    
    private static final ClassDescriptor classes$lambda$0(final ClassDeserializer this$0, final ClassKey key) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "key");
        return this$0.createClass(key);
    }
    
    public static final /* synthetic */ Set access$getBLACK_LIST$cp() {
        return ClassDeserializer.BLACK_LIST;
    }
    
    static {
        Companion = new Companion(null);
        final ClassId.Companion companion = ClassId.Companion;
        final FqName safe = StandardNames.FqNames.cloneable.toSafe();
        Intrinsics.checkNotNullExpressionValue(safe, "toSafe(...)");
        BLACK_LIST = SetsKt__SetsJVMKt.setOf(companion.topLevel(safe));
    }
    
    private static final class ClassKey
    {
        @NotNull
        private final ClassId classId;
        @Nullable
        private final ClassData classData;
        
        public ClassKey(@NotNull final ClassId classId, @Nullable final ClassData classData) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            this.classId = classId;
            this.classData = classData;
        }
        
        @NotNull
        public final ClassId getClassId() {
            return this.classId;
        }
        
        @Nullable
        public final ClassData getClassData() {
            return this.classData;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return other instanceof ClassKey && Intrinsics.areEqual(this.classId, ((ClassKey)other).classId);
        }
        
        @Override
        public int hashCode() {
            return this.classId.hashCode();
        }
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Set<ClassId> getBLACK_LIST() {
            return ClassDeserializer.access$getBLACK_LIST$cp();
        }
    }
}
