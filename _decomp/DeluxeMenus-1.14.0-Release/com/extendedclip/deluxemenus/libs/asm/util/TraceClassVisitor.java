// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;
import com.extendedclip.deluxemenus.libs.asm.FieldVisitor;
import com.extendedclip.deluxemenus.libs.asm.RecordComponentVisitor;
import com.extendedclip.deluxemenus.libs.asm.Attribute;
import com.extendedclip.deluxemenus.libs.asm.TypePath;
import com.extendedclip.deluxemenus.libs.asm.AnnotationVisitor;
import com.extendedclip.deluxemenus.libs.asm.ModuleVisitor;
import java.io.PrintWriter;
import com.extendedclip.deluxemenus.libs.asm.ClassVisitor;

public final class TraceClassVisitor extends ClassVisitor
{
    private final PrintWriter printWriter;
    public final Printer p;
    
    public TraceClassVisitor(final PrintWriter printWriter) {
        this(null, printWriter);
    }
    
    public TraceClassVisitor(final ClassVisitor classVisitor, final PrintWriter printWriter) {
        this(classVisitor, new Textifier(), printWriter);
    }
    
    public TraceClassVisitor(final ClassVisitor classVisitor, final Printer printer, final PrintWriter printWriter) {
        super(17301504, classVisitor);
        this.printWriter = printWriter;
        this.p = printer;
    }
    
    @Override
    public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
        this.p.visit(version, access, name, signature, superName, interfaces);
        super.visit(version, access, name, signature, superName, interfaces);
    }
    
    @Override
    public void visitSource(final String file, final String debug) {
        this.p.visitSource(file, debug);
        super.visitSource(file, debug);
    }
    
    @Override
    public ModuleVisitor visitModule(final String name, final int flags, final String version) {
        final Printer modulePrinter = this.p.visitModule(name, flags, version);
        return new TraceModuleVisitor(super.visitModule(name, flags, version), modulePrinter);
    }
    
    @Override
    public void visitNestHost(final String nestHost) {
        this.p.visitNestHost(nestHost);
        super.visitNestHost(nestHost);
    }
    
    @Override
    public void visitOuterClass(final String owner, final String name, final String descriptor) {
        this.p.visitOuterClass(owner, name, descriptor);
        super.visitOuterClass(owner, name, descriptor);
    }
    
    @Override
    public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
        final Printer annotationPrinter = this.p.visitClassAnnotation(descriptor, visible);
        return new TraceAnnotationVisitor(super.visitAnnotation(descriptor, visible), annotationPrinter);
    }
    
    @Override
    public AnnotationVisitor visitTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        final Printer annotationPrinter = this.p.visitClassTypeAnnotation(typeRef, typePath, descriptor, visible);
        return new TraceAnnotationVisitor(super.visitTypeAnnotation(typeRef, typePath, descriptor, visible), annotationPrinter);
    }
    
    @Override
    public void visitAttribute(final Attribute attribute) {
        this.p.visitClassAttribute(attribute);
        super.visitAttribute(attribute);
    }
    
    @Override
    public void visitNestMember(final String nestMember) {
        this.p.visitNestMember(nestMember);
        super.visitNestMember(nestMember);
    }
    
    @Override
    public void visitPermittedSubtypeExperimental(final String permittedSubtype) {
        this.p.visitPermittedSubtypeExperimental(permittedSubtype);
        super.visitPermittedSubtypeExperimental(permittedSubtype);
    }
    
    @Override
    public void visitInnerClass(final String name, final String outerName, final String innerName, final int access) {
        this.p.visitInnerClass(name, outerName, innerName, access);
        super.visitInnerClass(name, outerName, innerName, access);
    }
    
    @Override
    public RecordComponentVisitor visitRecordComponentExperimental(final int access, final String name, final String descriptor, final String signature) {
        final Printer recordComponentPrinter = this.p.visitRecordComponentExperimental(access, name, descriptor, signature);
        return new TraceRecordComponentVisitor(super.visitRecordComponentExperimental(access, name, descriptor, signature), recordComponentPrinter);
    }
    
    @Override
    public FieldVisitor visitField(final int access, final String name, final String descriptor, final String signature, final Object value) {
        final Printer fieldPrinter = this.p.visitField(access, name, descriptor, signature, value);
        return new TraceFieldVisitor(super.visitField(access, name, descriptor, signature, value), fieldPrinter);
    }
    
    @Override
    public MethodVisitor visitMethod(final int access, final String name, final String descriptor, final String signature, final String[] exceptions) {
        final Printer methodPrinter = this.p.visitMethod(access, name, descriptor, signature, exceptions);
        return new TraceMethodVisitor(super.visitMethod(access, name, descriptor, signature, exceptions), methodPrinter);
    }
    
    @Override
    public void visitEnd() {
        this.p.visitClassEnd();
        if (this.printWriter != null) {
            this.p.print(this.printWriter);
            this.printWriter.flush();
        }
        super.visitEnd();
    }
}
