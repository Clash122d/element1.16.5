// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;

public abstract class ProtoContainer
{
    @NotNull
    private final NameResolver nameResolver;
    @NotNull
    private final TypeTable typeTable;
    @Nullable
    private final SourceElement source;
    
    private ProtoContainer(final NameResolver nameResolver, final TypeTable typeTable, final SourceElement source) {
        this.nameResolver = nameResolver;
        this.typeTable = typeTable;
        this.source = source;
    }
    
    @NotNull
    public final NameResolver getNameResolver() {
        return this.nameResolver;
    }
    
    @NotNull
    public final TypeTable getTypeTable() {
        return this.typeTable;
    }
    
    @Nullable
    public final SourceElement getSource() {
        return this.source;
    }
    
    @NotNull
    public abstract FqName debugFqName();
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + this.debugFqName();
    }
    
    public static final class Class extends ProtoContainer
    {
        @NotNull
        private final ProtoBuf.Class classProto;
        @Nullable
        private final Class outerClass;
        @NotNull
        private final ClassId classId;
        @NotNull
        private final ProtoBuf.Class.Kind kind;
        private final boolean isInner;
        private final boolean isData;
        
        public Class(@NotNull final ProtoBuf.Class classProto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @Nullable final SourceElement source, @Nullable final Class outerClass) {
            Intrinsics.checkNotNullParameter(classProto, "classProto");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            super(nameResolver, typeTable, source, null);
            this.classProto = classProto;
            this.outerClass = outerClass;
            this.classId = NameResolverUtilKt.getClassId(nameResolver, this.classProto.getFqName());
            ProtoBuf.Class.Kind class1;
            if ((class1 = Flags.CLASS_KIND.get(this.classProto.getFlags())) == null) {
                class1 = ProtoBuf.Class.Kind.CLASS;
            }
            this.kind = class1;
            final Boolean value = Flags.IS_INNER.get(this.classProto.getFlags());
            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
            this.isInner = value;
            final Boolean value2 = Flags.IS_DATA.get(this.classProto.getFlags());
            Intrinsics.checkNotNullExpressionValue(value2, "get(...)");
            this.isData = value2;
        }
        
        @NotNull
        public final ProtoBuf.Class getClassProto() {
            return this.classProto;
        }
        
        @Nullable
        public final Class getOuterClass() {
            return this.outerClass;
        }
        
        @NotNull
        public final ClassId getClassId() {
            return this.classId;
        }
        
        @NotNull
        public final ProtoBuf.Class.Kind getKind() {
            return this.kind;
        }
        
        public final boolean isInner() {
            return this.isInner;
        }
        
        @NotNull
        @Override
        public FqName debugFqName() {
            return this.classId.asSingleFqName();
        }
    }
    
    public static final class Package extends ProtoContainer
    {
        @NotNull
        private final FqName fqName;
        
        public Package(@NotNull final FqName fqName, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @Nullable final SourceElement source) {
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            super(nameResolver, typeTable, source, null);
            this.fqName = fqName;
        }
        
        @NotNull
        @Override
        public FqName debugFqName() {
            return this.fqName;
        }
    }
}
