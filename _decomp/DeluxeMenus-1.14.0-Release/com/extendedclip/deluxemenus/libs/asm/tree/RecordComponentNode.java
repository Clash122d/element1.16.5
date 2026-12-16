// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.tree;

import com.extendedclip.deluxemenus.libs.asm.ClassVisitor;
import com.extendedclip.deluxemenus.libs.asm.TypePath;
import com.extendedclip.deluxemenus.libs.asm.AnnotationVisitor;
import com.extendedclip.deluxemenus.libs.asm.Attribute;
import java.util.List;
import com.extendedclip.deluxemenus.libs.asm.RecordComponentVisitor;

@Deprecated
public class RecordComponentNode extends RecordComponentVisitor
{
    @Deprecated
    public int accessExperimental;
    @Deprecated
    public String nameExperimental;
    @Deprecated
    public String descriptorExperimental;
    @Deprecated
    public String signatureExperimental;
    @Deprecated
    public List<AnnotationNode> visibleAnnotationsExperimental;
    @Deprecated
    public List<AnnotationNode> invisibleAnnotationsExperimental;
    @Deprecated
    public List<TypeAnnotationNode> visibleTypeAnnotationsExperimental;
    @Deprecated
    public List<TypeAnnotationNode> invisibleTypeAnnotationsExperimental;
    @Deprecated
    public List<Attribute> attrsExperimental;
    
    @Deprecated
    public RecordComponentNode(final int access, final String name, final String descriptor, final String signature) {
        this(458752, access, name, descriptor, signature);
        if (this.getClass() != RecordComponentNode.class) {
            throw new IllegalStateException();
        }
    }
    
    @Deprecated
    public RecordComponentNode(final int api, final int access, final String name, final String descriptor, final String signature) {
        super(api);
        this.accessExperimental = access;
        this.nameExperimental = name;
        this.descriptorExperimental = descriptor;
        this.signatureExperimental = signature;
    }
    
    @Override
    public AnnotationVisitor visitAnnotationExperimental(final String descriptor, final boolean visible) {
        final AnnotationNode annotation = new AnnotationNode(descriptor);
        if (visible) {
            this.visibleAnnotationsExperimental = Util.add(this.visibleAnnotationsExperimental, annotation);
        }
        else {
            this.invisibleAnnotationsExperimental = Util.add(this.invisibleAnnotationsExperimental, annotation);
        }
        return annotation;
    }
    
    @Override
    public AnnotationVisitor visitTypeAnnotationExperimental(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        final TypeAnnotationNode typeAnnotation = new TypeAnnotationNode(typeRef, typePath, descriptor);
        if (visible) {
            this.visibleTypeAnnotationsExperimental = Util.add(this.visibleTypeAnnotationsExperimental, typeAnnotation);
        }
        else {
            this.invisibleTypeAnnotationsExperimental = Util.add(this.invisibleTypeAnnotationsExperimental, typeAnnotation);
        }
        return typeAnnotation;
    }
    
    @Override
    public void visitAttributeExperimental(final Attribute attribute) {
        this.attrsExperimental = Util.add(this.attrsExperimental, attribute);
    }
    
    @Override
    public void visitEndExperimental() {
    }
    
    @Deprecated
    public void checkExperimental(final int api) {
        if (api != 17301504) {
            throw new UnsupportedClassVersionException();
        }
    }
    
    @Deprecated
    public void acceptExperimental(final ClassVisitor classVisitor) {
        final RecordComponentVisitor recordComponentVisitor = classVisitor.visitRecordComponentExperimental(this.accessExperimental, this.nameExperimental, this.descriptorExperimental, this.signatureExperimental);
        if (recordComponentVisitor == null) {
            return;
        }
        if (this.visibleAnnotationsExperimental != null) {
            for (int i = 0, n = this.visibleAnnotationsExperimental.size(); i < n; ++i) {
                final AnnotationNode annotation = this.visibleAnnotationsExperimental.get(i);
                annotation.accept(recordComponentVisitor.visitAnnotationExperimental(annotation.desc, true));
            }
        }
        if (this.invisibleAnnotationsExperimental != null) {
            for (int i = 0, n = this.invisibleAnnotationsExperimental.size(); i < n; ++i) {
                final AnnotationNode annotation = this.invisibleAnnotationsExperimental.get(i);
                annotation.accept(recordComponentVisitor.visitAnnotationExperimental(annotation.desc, false));
            }
        }
        if (this.visibleTypeAnnotationsExperimental != null) {
            for (int i = 0, n = this.visibleTypeAnnotationsExperimental.size(); i < n; ++i) {
                final TypeAnnotationNode typeAnnotation = this.visibleTypeAnnotationsExperimental.get(i);
                typeAnnotation.accept(recordComponentVisitor.visitTypeAnnotationExperimental(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, true));
            }
        }
        if (this.invisibleTypeAnnotationsExperimental != null) {
            for (int i = 0, n = this.invisibleTypeAnnotationsExperimental.size(); i < n; ++i) {
                final TypeAnnotationNode typeAnnotation = this.invisibleTypeAnnotationsExperimental.get(i);
                typeAnnotation.accept(recordComponentVisitor.visitTypeAnnotationExperimental(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, false));
            }
        }
        if (this.attrsExperimental != null) {
            for (int i = 0, n = this.attrsExperimental.size(); i < n; ++i) {
                recordComponentVisitor.visitAttributeExperimental(this.attrsExperimental.get(i));
            }
        }
        recordComponentVisitor.visitEndExperimental();
    }
}
