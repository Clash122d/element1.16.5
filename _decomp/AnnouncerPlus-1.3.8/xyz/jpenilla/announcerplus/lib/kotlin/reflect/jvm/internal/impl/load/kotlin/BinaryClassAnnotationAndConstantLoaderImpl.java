// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ULongValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.LongValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.UIntValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.UShortValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ShortValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.UByteValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ByteValue;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationDeserializer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

public final class BinaryClassAnnotationAndConstantLoaderImpl extends AbstractBinaryClassAnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>>
{
    @NotNull
    private final ModuleDescriptor module;
    @NotNull
    private final NotFoundClasses notFoundClasses;
    @NotNull
    private final AnnotationDeserializer annotationDeserializer;
    @NotNull
    private JvmMetadataVersion jvmMetadataVersion;
    
    public BinaryClassAnnotationAndConstantLoaderImpl(@NotNull final ModuleDescriptor module, @NotNull final NotFoundClasses notFoundClasses, @NotNull final StorageManager storageManager, @NotNull final KotlinClassFinder kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "xyz.jpenilla.announcerplus.lib.kotlinClassFinder");
        super(storageManager, kotlinClassFinder);
        this.module = module;
        this.notFoundClasses = notFoundClasses;
        this.annotationDeserializer = new AnnotationDeserializer(this.module, this.notFoundClasses);
        this.jvmMetadataVersion = JvmMetadataVersion.INSTANCE;
    }
    
    @NotNull
    @Override
    public JvmMetadataVersion getJvmMetadataVersion() {
        return this.jvmMetadataVersion;
    }
    
    public void setJvmMetadataVersion(@NotNull final JvmMetadataVersion <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.jvmMetadataVersion = <set-?>;
    }
    
    @NotNull
    @Override
    public AnnotationDescriptor loadAnnotation(@NotNull final ProtoBuf.Annotation proto, @NotNull final NameResolver nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        return this.annotationDeserializer.deserializeAnnotation(proto, nameResolver);
    }
    
    @Nullable
    @Override
    protected ConstantValue<?> loadConstant(@NotNull final String desc, @NotNull final Object initializer) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        Object o = null;
        Label_0190: {
            if (StringsKt__StringsKt.contains$default("ZBCS", desc, false, 2, null)) {
                final int intValue = (int)initializer;
                switch (desc.hashCode()) {
                    case 66: {
                        if (!desc.equals("B")) {
                            break;
                        }
                        o = (byte)intValue;
                        break Label_0190;
                    }
                    case 67: {
                        if (!desc.equals("C")) {
                            break;
                        }
                        o = (char)intValue;
                        break Label_0190;
                    }
                    case 83: {
                        if (!desc.equals("S")) {
                            break;
                        }
                        o = (short)intValue;
                        break Label_0190;
                    }
                    case 90: {
                        if (desc.equals("Z")) {
                            o = (intValue != 0);
                            break Label_0190;
                        }
                        break;
                    }
                }
                throw new AssertionError((Object)desc);
            }
            o = initializer;
        }
        final Object normalizedValue = o;
        return ConstantValueFactory.INSTANCE.createConstantValue(normalizedValue, this.module);
    }
    
    @Nullable
    @Override
    protected ConstantValue<?> transformToUnsignedConstant(@NotNull final ConstantValue<?> constant) {
        Intrinsics.checkNotNullParameter(constant, "constant");
        return (constant instanceof ByteValue) ? new UByteValue(((ConstantValue<Number>)constant).getValue().byteValue()) : ((constant instanceof ShortValue) ? new UShortValue(((ConstantValue<Number>)constant).getValue().shortValue()) : ((constant instanceof IntValue) ? new UIntValue(((ConstantValue<Number>)constant).getValue().intValue()) : ((constant instanceof LongValue) ? ((ConstantValue)new ULongValue(((ConstantValue<Number>)constant).getValue().longValue())) : constant)));
    }
    
    @Nullable
    @Override
    protected KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotation(@NotNull final ClassId annotationClassId, @NotNull final SourceElement source, @NotNull final List<AnnotationDescriptor> result) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        final ClassDescriptor annotationClass = this.resolveClass(annotationClassId);
        return (KotlinJvmBinaryClass.AnnotationArgumentVisitor)new BinaryClassAnnotationAndConstantLoaderImpl$loadAnnotation.BinaryClassAnnotationAndConstantLoaderImpl$loadAnnotation$1(this, annotationClass, annotationClassId, (List)result, source);
    }
    
    private final ConstantValue<?> createConstant(final Name name, final Object value) {
        ConstantValue<?> constantValue;
        if ((constantValue = ConstantValueFactory.INSTANCE.createConstantValue(value, this.module)) == null) {
            constantValue = ErrorValue.Companion.create("Unsupported annotation argument: " + name);
        }
        return constantValue;
    }
    
    private final ClassDescriptor resolveClass(final ClassId classId) {
        return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.module, classId, this.notFoundClasses);
    }
    
    private abstract class AbstractAnnotationArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor
    {
        public AbstractAnnotationArgumentVisitor() {
        }
        
        public abstract void visitConstantValue(@Nullable final Name p0, @NotNull final ConstantValue<?> p1);
        
        public abstract void visitArrayValue(@Nullable final Name p0, @NotNull final ArrayList<ConstantValue<?>> p1);
        
        @Override
        public void visit(@Nullable final Name name, @Nullable final Object value) {
            this.visitConstantValue(name, BinaryClassAnnotationAndConstantLoaderImpl.this.createConstant(name, value));
        }
        
        @Override
        public void visitClassLiteral(@Nullable final Name name, @NotNull final ClassLiteralValue value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.visitConstantValue(name, new KClassValue(value));
        }
        
        @Override
        public void visitEnum(@Nullable final Name name, @NotNull final ClassId enumClassId, @NotNull final Name enumEntryName) {
            Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
            Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
            this.visitConstantValue(name, new EnumValue(enumClassId, enumEntryName));
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(@Nullable final Name name) {
            return (KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor)new BinaryClassAnnotationAndConstantLoaderImpl$AbstractAnnotationArgumentVisitor$visitArray.BinaryClassAnnotationAndConstantLoaderImpl$AbstractAnnotationArgumentVisitor$visitArray$1(BinaryClassAnnotationAndConstantLoaderImpl.this, name, this);
        }
        
        @Nullable
        @Override
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(@Nullable final Name name, @NotNull final ClassId classId) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            final ArrayList list = new ArrayList();
            final BinaryClassAnnotationAndConstantLoaderImpl this$0 = BinaryClassAnnotationAndConstantLoaderImpl.this;
            final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
            Intrinsics.checkNotNullExpressionValue(no_SOURCE, "NO_SOURCE");
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotation = this$0.loadAnnotation(classId, no_SOURCE, list);
            Intrinsics.checkNotNull(loadAnnotation);
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor visitor = loadAnnotation;
            return (KotlinJvmBinaryClass.AnnotationArgumentVisitor)new BinaryClassAnnotationAndConstantLoaderImpl$AbstractAnnotationArgumentVisitor$visitAnnotation.BinaryClassAnnotationAndConstantLoaderImpl$AbstractAnnotationArgumentVisitor$visitAnnotation$1(visitor, this, name, list);
        }
    }
}
