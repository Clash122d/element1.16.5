// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;

public final class ReflectKotlinClass implements KotlinJvmBinaryClass
{
    @NotNull
    public static final Factory Factory;
    @NotNull
    private final Class<?> klass;
    @NotNull
    private final KotlinClassHeader classHeader;
    
    private ReflectKotlinClass(final Class<?> klass, final KotlinClassHeader classHeader) {
        this.klass = klass;
        this.classHeader = classHeader;
    }
    
    @NotNull
    public final Class<?> getKlass() {
        return this.klass;
    }
    
    @NotNull
    @Override
    public KotlinClassHeader getClassHeader() {
        return this.classHeader;
    }
    
    @NotNull
    @Override
    public String getLocation() {
        final StringBuilder sb = new StringBuilder();
        final String name = this.klass.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return sb.append(StringsKt__StringsJVMKt.replace$default(name, '.', '/', false, 4, null)).append(".class").toString();
    }
    
    @NotNull
    @Override
    public ClassId getClassId() {
        return ReflectClassUtilKt.getClassId(this.klass);
    }
    
    @Override
    public void loadClassAnnotations(@NotNull final AnnotationVisitor visitor, @Nullable final byte[] cachedContents) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        ReflectClassStructure.INSTANCE.loadClassAnnotations(this.klass, visitor);
    }
    
    @Override
    public void visitMembers(@NotNull final MemberVisitor visitor, @Nullable final byte[] cachedContents) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        ReflectClassStructure.INSTANCE.visitMembers(this.klass, visitor);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ReflectKotlinClass && Intrinsics.areEqual(this.klass, ((ReflectKotlinClass)other).klass);
    }
    
    @Override
    public int hashCode() {
        return this.klass.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.klass;
    }
    
    static {
        Factory = new Factory(null);
    }
    
    public static final class Factory
    {
        private Factory() {
        }
        
        @Nullable
        public final ReflectKotlinClass create(@NotNull final Class<?> klass) {
            Intrinsics.checkNotNullParameter(klass, "klass");
            final ReadKotlinClassHeaderAnnotationVisitor headerReader = new ReadKotlinClassHeaderAnnotationVisitor();
            ReflectClassStructure.INSTANCE.loadClassAnnotations(klass, headerReader);
            final KotlinClassHeader headerWithDefaultMetadataVersion = headerReader.createHeaderWithDefaultMetadataVersion();
            if (headerWithDefaultMetadataVersion == null) {
                return null;
            }
            return new ReflectKotlinClass(klass, headerWithDefaultMetadataVersion, null);
        }
    }
}
