// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.commons;

import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;
import com.extendedclip.deluxemenus.libs.asm.FieldVisitor;
import com.extendedclip.deluxemenus.libs.asm.RecordComponentVisitor;
import java.util.List;
import com.extendedclip.deluxemenus.libs.asm.Attribute;
import com.extendedclip.deluxemenus.libs.asm.TypePath;
import com.extendedclip.deluxemenus.libs.asm.AnnotationVisitor;
import com.extendedclip.deluxemenus.libs.asm.ModuleVisitor;
import com.extendedclip.deluxemenus.libs.asm.ClassVisitor;

public class ClassRemapper extends ClassVisitor
{
    protected final Remapper remapper;
    protected String className;
    
    public ClassRemapper(final ClassVisitor classVisitor, final Remapper remapper) {
        this(458752, classVisitor, remapper);
    }
    
    protected ClassRemapper(final int api, final ClassVisitor classVisitor, final Remapper remapper) {
        super(api, classVisitor);
        this.remapper = remapper;
    }
    
    @Override
    public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
        this.className = name;
        super.visit(version, access, this.remapper.mapType(name), this.remapper.mapSignature(signature, false), this.remapper.mapType(superName), (String[])((interfaces == null) ? null : this.remapper.mapTypes(interfaces)));
    }
    
    @Override
    public ModuleVisitor visitModule(final String name, final int flags, final String version) {
        final ModuleVisitor moduleVisitor = super.visitModule(this.remapper.mapModuleName(name), flags, version);
        return (moduleVisitor == null) ? null : this.createModuleRemapper(moduleVisitor);
    }
    
    @Override
    public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
        final AnnotationVisitor annotationVisitor = super.visitAnnotation(this.remapper.mapDesc(descriptor), visible);
        return (annotationVisitor == null) ? null : this.createAnnotationRemapper(annotationVisitor);
    }
    
    @Override
    public AnnotationVisitor visitTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        final AnnotationVisitor annotationVisitor = super.visitTypeAnnotation(typeRef, typePath, this.remapper.mapDesc(descriptor), visible);
        return (annotationVisitor == null) ? null : this.createAnnotationRemapper(annotationVisitor);
    }
    
    @Override
    public void visitAttribute(final Attribute attribute) {
        if (attribute instanceof ModuleHashesAttribute) {
            final ModuleHashesAttribute moduleHashesAttribute = (ModuleHashesAttribute)attribute;
            final List<String> modules = moduleHashesAttribute.modules;
            for (int i = 0; i < modules.size(); ++i) {
                modules.set(i, this.remapper.mapModuleName(modules.get(i)));
            }
        }
        super.visitAttribute(attribute);
    }
    
    @Override
    public RecordComponentVisitor visitRecordComponentExperimental(final int access, final String name, final String descriptor, final String signature) {
        final RecordComponentVisitor recordComponentVisitor = super.visitRecordComponentExperimental(access, this.remapper.mapRecordComponentNameExperimental(this.className, name, descriptor), this.remapper.mapDesc(descriptor), this.remapper.mapSignature(signature, true));
        return (recordComponentVisitor == null) ? null : this.createRecordComponentRemapper(recordComponentVisitor);
    }
    
    @Override
    public FieldVisitor visitField(final int access, final String name, final String descriptor, final String signature, final Object value) {
        final FieldVisitor fieldVisitor = super.visitField(access, this.remapper.mapFieldName(this.className, name, descriptor), this.remapper.mapDesc(descriptor), this.remapper.mapSignature(signature, true), (value == null) ? null : this.remapper.mapValue(value));
        return (fieldVisitor == null) ? null : this.createFieldRemapper(fieldVisitor);
    }
    
    @Override
    public MethodVisitor visitMethod(final int access, final String name, final String descriptor, final String signature, final String[] exceptions) {
        final String remappedDescriptor = this.remapper.mapMethodDesc(descriptor);
        final MethodVisitor methodVisitor = super.visitMethod(access, this.remapper.mapMethodName(this.className, name, descriptor), remappedDescriptor, this.remapper.mapSignature(signature, false), (String[])((exceptions == null) ? null : this.remapper.mapTypes(exceptions)));
        return (methodVisitor == null) ? null : this.createMethodRemapper(methodVisitor);
    }
    
    @Override
    public void visitInnerClass(final String name, final String outerName, final String innerName, final int access) {
        super.visitInnerClass(this.remapper.mapType(name), (outerName == null) ? null : this.remapper.mapType(outerName), (innerName == null) ? null : this.remapper.mapInnerClassName(name, outerName, innerName), access);
    }
    
    @Override
    public void visitOuterClass(final String owner, final String name, final String descriptor) {
        super.visitOuterClass(this.remapper.mapType(owner), (name == null) ? null : this.remapper.mapMethodName(owner, name, descriptor), (descriptor == null) ? null : this.remapper.mapMethodDesc(descriptor));
    }
    
    @Override
    public void visitNestHost(final String nestHost) {
        super.visitNestHost(this.remapper.mapType(nestHost));
    }
    
    @Override
    public void visitNestMember(final String nestMember) {
        super.visitNestMember(this.remapper.mapType(nestMember));
    }
    
    @Override
    public void visitPermittedSubtypeExperimental(final String permittedSubtype) {
        super.visitPermittedSubtypeExperimental(this.remapper.mapType(permittedSubtype));
    }
    
    protected FieldVisitor createFieldRemapper(final FieldVisitor fieldVisitor) {
        return new FieldRemapper(this.api, fieldVisitor, this.remapper);
    }
    
    protected MethodVisitor createMethodRemapper(final MethodVisitor methodVisitor) {
        return new MethodRemapper(this.api, methodVisitor, this.remapper);
    }
    
    protected AnnotationVisitor createAnnotationRemapper(final AnnotationVisitor annotationVisitor) {
        return new AnnotationRemapper(this.api, annotationVisitor, this.remapper);
    }
    
    protected ModuleVisitor createModuleRemapper(final ModuleVisitor moduleVisitor) {
        return new ModuleRemapper(this.api, moduleVisitor, this.remapper);
    }
    
    protected RecordComponentVisitor createRecordComponentRemapper(final RecordComponentVisitor recordComponentVisitor) {
        return new RecordComponentRemapper(this.api, recordComponentVisitor, this.remapper);
    }
}
