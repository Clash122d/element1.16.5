// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;

public interface KotlinJvmBinaryClass
{
    @NotNull
    ClassId getClassId();
    
    @NotNull
    String getLocation();
    
    void loadClassAnnotations(@NotNull final AnnotationVisitor p0, @Nullable final byte[] p1);
    
    void visitMembers(@NotNull final MemberVisitor p0, @Nullable final byte[] p1);
    
    @NotNull
    KotlinClassHeader getClassHeader();
    
    public interface AnnotationArgumentVisitor
    {
        void visit(@Nullable final Name p0, @Nullable final Object p1);
        
        void visitClassLiteral(@Nullable final Name p0, @NotNull final ClassLiteralValue p1);
        
        void visitEnum(@Nullable final Name p0, @NotNull final ClassId p1, @NotNull final Name p2);
        
        @Nullable
        AnnotationArgumentVisitor visitAnnotation(@Nullable final Name p0, @NotNull final ClassId p1);
        
        @Nullable
        AnnotationArrayArgumentVisitor visitArray(@Nullable final Name p0);
        
        void visitEnd();
    }
    
    public interface AnnotationArrayArgumentVisitor
    {
        void visit(@Nullable final Object p0);
        
        void visitEnum(@NotNull final ClassId p0, @NotNull final Name p1);
        
        void visitClassLiteral(@NotNull final ClassLiteralValue p0);
        
        @Nullable
        AnnotationArgumentVisitor visitAnnotation(@NotNull final ClassId p0);
        
        void visitEnd();
    }
    
    public interface AnnotationVisitor
    {
        @Nullable
        AnnotationArgumentVisitor visitAnnotation(@NotNull final ClassId p0, @NotNull final SourceElement p1);
        
        void visitEnd();
    }
    
    public interface MemberVisitor
    {
        @Nullable
        MethodAnnotationVisitor visitMethod(@NotNull final Name p0, @NotNull final String p1);
        
        @Nullable
        AnnotationVisitor visitField(@NotNull final Name p0, @NotNull final String p1, @Nullable final Object p2);
    }
    
    public interface MethodAnnotationVisitor extends AnnotationVisitor
    {
        @Nullable
        AnnotationArgumentVisitor visitParameterAnnotation(final int p0, @NotNull final ClassId p1, @NotNull final SourceElement p2);
    }
}
