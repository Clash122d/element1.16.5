// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.FieldVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Attribute;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.TypePath;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.AnnotationVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.RecordComponentVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;

public abstract class MetadataAwareClassVisitor extends ClassVisitor
{
    private boolean triggerNestHost;
    private boolean triggerOuterClass;
    private boolean triggerAttributes;
    
    protected MetadataAwareClassVisitor(final int api, final ClassVisitor classVisitor) {
        super(api, classVisitor);
        this.triggerNestHost = true;
        this.triggerOuterClass = true;
        this.triggerAttributes = true;
    }
    
    protected void onNestHost() {
    }
    
    protected void onOuterType() {
    }
    
    protected void onAfterAttributes() {
    }
    
    private void considerTriggerNestHost() {
        if (this.triggerNestHost) {
            this.triggerNestHost = false;
            this.onNestHost();
        }
    }
    
    private void considerTriggerOuterClass() {
        if (this.triggerOuterClass) {
            this.triggerOuterClass = false;
            this.onOuterType();
        }
    }
    
    private void considerTriggerAfterAttributes() {
        if (this.triggerAttributes) {
            this.triggerAttributes = false;
            this.onAfterAttributes();
        }
    }
    
    @Override
    public final void visitNestHost(final String nestHost) {
        this.triggerNestHost = false;
        this.onVisitNestHost(nestHost);
    }
    
    protected void onVisitNestHost(final String nestHost) {
        super.visitNestHost(nestHost);
    }
    
    @Override
    public final void visitOuterClass(final String owner, @MaybeNull final String name, @MaybeNull final String descriptor) {
        this.considerTriggerNestHost();
        this.triggerOuterClass = false;
        this.onVisitOuterClass(owner, name, descriptor);
    }
    
    protected void onVisitOuterClass(final String owner, @MaybeNull final String name, @MaybeNull final String descriptor) {
        super.visitOuterClass(owner, name, descriptor);
    }
    
    @Override
    public final void visitPermittedSubclass(final String permittedSubclass) {
        this.considerTriggerNestHost();
        this.considerTriggerOuterClass();
        this.considerTriggerAfterAttributes();
        this.onVisitPermittedSubclass(permittedSubclass);
    }
    
    protected void onVisitPermittedSubclass(final String permittedSubclass) {
        super.visitPermittedSubclass(permittedSubclass);
    }
    
    @MaybeNull
    @Override
    public RecordComponentVisitor visitRecordComponent(final String name, final String descriptor, @MaybeNull final String signature) {
        this.considerTriggerNestHost();
        this.considerTriggerOuterClass();
        this.considerTriggerAfterAttributes();
        return this.onVisitRecordComponent(name, descriptor, signature);
    }
    
    @MaybeNull
    protected RecordComponentVisitor onVisitRecordComponent(final String name, final String descriptor, @MaybeNull final String signature) {
        return super.visitRecordComponent(name, descriptor, signature);
    }
    
    @MaybeNull
    @Override
    public final AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
        this.considerTriggerNestHost();
        this.considerTriggerOuterClass();
        return this.onVisitAnnotation(descriptor, visible);
    }
    
    @MaybeNull
    protected AnnotationVisitor onVisitAnnotation(final String descriptor, final boolean visible) {
        return super.visitAnnotation(descriptor, visible);
    }
    
    @MaybeNull
    @Override
    public final AnnotationVisitor visitTypeAnnotation(final int typeReference, final TypePath typePath, final String descriptor, final boolean visible) {
        this.considerTriggerNestHost();
        this.considerTriggerOuterClass();
        return this.onVisitTypeAnnotation(typeReference, typePath, descriptor, visible);
    }
    
    @MaybeNull
    protected AnnotationVisitor onVisitTypeAnnotation(final int typeReference, final TypePath typePath, final String descriptor, final boolean visible) {
        return super.visitTypeAnnotation(typeReference, typePath, descriptor, visible);
    }
    
    @Override
    public final void visitAttribute(final Attribute attribute) {
        this.considerTriggerNestHost();
        this.considerTriggerOuterClass();
        this.onVisitAttribute(attribute);
    }
    
    protected void onVisitAttribute(final Attribute attribute) {
        super.visitAttribute(attribute);
    }
    
    @Override
    public final void visitNestMember(final String nestMember) {
        this.considerTriggerNestHost();
        this.considerTriggerOuterClass();
        this.considerTriggerAfterAttributes();
        this.onVisitNestMember(nestMember);
    }
    
    protected void onVisitNestMember(final String nestMember) {
        super.visitNestMember(nestMember);
    }
    
    @Override
    public final void visitInnerClass(final String name, @MaybeNull final String outerName, @MaybeNull final String innerName, final int modifiers) {
        this.considerTriggerNestHost();
        this.considerTriggerOuterClass();
        this.considerTriggerAfterAttributes();
        this.onVisitInnerClass(name, outerName, innerName, modifiers);
    }
    
    protected void onVisitInnerClass(final String internalName, @MaybeNull final String outerName, @MaybeNull final String innerName, final int modifiers) {
        super.visitInnerClass(internalName, outerName, innerName, modifiers);
    }
    
    @MaybeNull
    @Override
    public final FieldVisitor visitField(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final Object value) {
        this.considerTriggerNestHost();
        this.considerTriggerOuterClass();
        this.considerTriggerAfterAttributes();
        return this.onVisitField(modifiers, internalName, descriptor, signature, value);
    }
    
    @MaybeNull
    protected FieldVisitor onVisitField(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final Object value) {
        return super.visitField(modifiers, internalName, descriptor, signature, value);
    }
    
    @MaybeNull
    @Override
    public final MethodVisitor visitMethod(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final String[] exception) {
        this.considerTriggerNestHost();
        this.considerTriggerOuterClass();
        this.considerTriggerAfterAttributes();
        return this.onVisitMethod(modifiers, internalName, descriptor, signature, exception);
    }
    
    @MaybeNull
    protected MethodVisitor onVisitMethod(final int modifiers, final String internalName, final String descriptor, @MaybeNull final String signature, @MaybeNull final String[] exception) {
        return super.visitMethod(modifiers, internalName, descriptor, signature, exception);
    }
    
    @Override
    public final void visitEnd() {
        this.considerTriggerNestHost();
        this.considerTriggerOuterClass();
        this.considerTriggerAfterAttributes();
        this.onVisitEnd();
    }
    
    protected void onVisitEnd() {
        super.visitEnd();
    }
}
