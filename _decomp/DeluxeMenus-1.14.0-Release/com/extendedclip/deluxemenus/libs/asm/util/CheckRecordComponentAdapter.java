// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import com.extendedclip.deluxemenus.libs.asm.Attribute;
import com.extendedclip.deluxemenus.libs.asm.TypeReference;
import com.extendedclip.deluxemenus.libs.asm.TypePath;
import com.extendedclip.deluxemenus.libs.asm.AnnotationVisitor;
import com.extendedclip.deluxemenus.libs.asm.RecordComponentVisitor;

public class CheckRecordComponentAdapter extends RecordComponentVisitor
{
    private boolean visitEndCalled;
    
    public CheckRecordComponentAdapter(final RecordComponentVisitor recordComponentVisitor) {
        this(17301504, recordComponentVisitor);
        if (this.getClass() != CheckRecordComponentAdapter.class) {
            throw new IllegalStateException();
        }
    }
    
    protected CheckRecordComponentAdapter(final int api, final RecordComponentVisitor recordComponentVisitor) {
        super(api, recordComponentVisitor);
    }
    
    @Override
    public AnnotationVisitor visitAnnotationExperimental(final String descriptor, final boolean visible) {
        this.checkVisitEndNotCalled();
        CheckMethodAdapter.checkDescriptor(49, descriptor, false);
        return new CheckAnnotationAdapter(super.visitAnnotationExperimental(descriptor, visible));
    }
    
    @Override
    public AnnotationVisitor visitTypeAnnotationExperimental(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        this.checkVisitEndNotCalled();
        final int sort = new TypeReference(typeRef).getSort();
        if (sort != 19) {
            throw new IllegalArgumentException("Invalid type reference sort 0x" + Integer.toHexString(sort));
        }
        CheckClassAdapter.checkTypeRef(typeRef);
        CheckMethodAdapter.checkDescriptor(49, descriptor, false);
        return new CheckAnnotationAdapter(super.visitTypeAnnotationExperimental(typeRef, typePath, descriptor, visible));
    }
    
    @Override
    public void visitAttributeExperimental(final Attribute attribute) {
        this.checkVisitEndNotCalled();
        if (attribute == null) {
            throw new IllegalArgumentException("Invalid attribute (must not be null)");
        }
        super.visitAttributeExperimental(attribute);
    }
    
    @Override
    public void visitEndExperimental() {
        this.checkVisitEndNotCalled();
        this.visitEndCalled = true;
        super.visitEndExperimental();
    }
    
    private void checkVisitEndNotCalled() {
        if (this.visitEndCalled) {
            throw new IllegalStateException("Cannot call a visit method after visitEnd has been called");
        }
    }
}
