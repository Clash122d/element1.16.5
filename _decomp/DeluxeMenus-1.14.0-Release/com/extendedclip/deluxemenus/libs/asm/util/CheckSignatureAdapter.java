// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import java.util.EnumSet;
import com.extendedclip.deluxemenus.libs.asm.signature.SignatureVisitor;

public class CheckSignatureAdapter extends SignatureVisitor
{
    public static final int CLASS_SIGNATURE = 0;
    public static final int METHOD_SIGNATURE = 1;
    public static final int TYPE_SIGNATURE = 2;
    private static final EnumSet<State> VISIT_FORMAL_TYPE_PARAMETER_STATES;
    private static final EnumSet<State> VISIT_CLASS_BOUND_STATES;
    private static final EnumSet<State> VISIT_INTERFACE_BOUND_STATES;
    private static final EnumSet<State> VISIT_SUPER_CLASS_STATES;
    private static final EnumSet<State> VISIT_INTERFACE_STATES;
    private static final EnumSet<State> VISIT_PARAMETER_TYPE_STATES;
    private static final EnumSet<State> VISIT_RETURN_TYPE_STATES;
    private static final EnumSet<State> VISIT_EXCEPTION_TYPE_STATES;
    private static final String INVALID = "Invalid ";
    private final int type;
    private State state;
    private boolean canBeVoid;
    private final SignatureVisitor signatureVisitor;
    
    public CheckSignatureAdapter(final int type, final SignatureVisitor signatureVisitor) {
        this(458752, type, signatureVisitor);
    }
    
    protected CheckSignatureAdapter(final int api, final int type, final SignatureVisitor signatureVisitor) {
        super(api);
        this.type = type;
        this.state = State.EMPTY;
        this.signatureVisitor = signatureVisitor;
    }
    
    @Override
    public void visitFormalTypeParameter(final String name) {
        if (this.type == 2 || !CheckSignatureAdapter.VISIT_FORMAL_TYPE_PARAMETER_STATES.contains(this.state)) {
            throw new IllegalStateException();
        }
        this.checkIdentifier(name, "formal type parameter");
        this.state = State.FORMAL;
        if (this.signatureVisitor != null) {
            this.signatureVisitor.visitFormalTypeParameter(name);
        }
    }
    
    @Override
    public SignatureVisitor visitClassBound() {
        if (this.type == 2 || !CheckSignatureAdapter.VISIT_CLASS_BOUND_STATES.contains(this.state)) {
            throw new IllegalStateException();
        }
        this.state = State.BOUND;
        return new CheckSignatureAdapter(2, (this.signatureVisitor == null) ? null : this.signatureVisitor.visitClassBound());
    }
    
    @Override
    public SignatureVisitor visitInterfaceBound() {
        if (this.type == 2 || !CheckSignatureAdapter.VISIT_INTERFACE_BOUND_STATES.contains(this.state)) {
            throw new IllegalStateException();
        }
        return new CheckSignatureAdapter(2, (this.signatureVisitor == null) ? null : this.signatureVisitor.visitInterfaceBound());
    }
    
    @Override
    public SignatureVisitor visitSuperclass() {
        if (this.type != 0 || !CheckSignatureAdapter.VISIT_SUPER_CLASS_STATES.contains(this.state)) {
            throw new IllegalStateException();
        }
        this.state = State.SUPER;
        return new CheckSignatureAdapter(2, (this.signatureVisitor == null) ? null : this.signatureVisitor.visitSuperclass());
    }
    
    @Override
    public SignatureVisitor visitInterface() {
        if (this.type != 0 || !CheckSignatureAdapter.VISIT_INTERFACE_STATES.contains(this.state)) {
            throw new IllegalStateException();
        }
        return new CheckSignatureAdapter(2, (this.signatureVisitor == null) ? null : this.signatureVisitor.visitInterface());
    }
    
    @Override
    public SignatureVisitor visitParameterType() {
        if (this.type != 1 || !CheckSignatureAdapter.VISIT_PARAMETER_TYPE_STATES.contains(this.state)) {
            throw new IllegalStateException();
        }
        this.state = State.PARAM;
        return new CheckSignatureAdapter(2, (this.signatureVisitor == null) ? null : this.signatureVisitor.visitParameterType());
    }
    
    @Override
    public SignatureVisitor visitReturnType() {
        if (this.type != 1 || !CheckSignatureAdapter.VISIT_RETURN_TYPE_STATES.contains(this.state)) {
            throw new IllegalStateException();
        }
        this.state = State.RETURN;
        final CheckSignatureAdapter checkSignatureAdapter = new CheckSignatureAdapter(2, (this.signatureVisitor == null) ? null : this.signatureVisitor.visitReturnType());
        checkSignatureAdapter.canBeVoid = true;
        return checkSignatureAdapter;
    }
    
    @Override
    public SignatureVisitor visitExceptionType() {
        if (this.type != 1 || !CheckSignatureAdapter.VISIT_EXCEPTION_TYPE_STATES.contains(this.state)) {
            throw new IllegalStateException();
        }
        return new CheckSignatureAdapter(2, (this.signatureVisitor == null) ? null : this.signatureVisitor.visitExceptionType());
    }
    
    @Override
    public void visitBaseType(final char descriptor) {
        if (this.type != 2 || this.state != State.EMPTY) {
            throw new IllegalStateException();
        }
        if (descriptor == 'V') {
            if (!this.canBeVoid) {
                throw new IllegalArgumentException("Base type descriptor can't be V");
            }
        }
        else if ("ZCBSIFJD".indexOf(descriptor) == -1) {
            throw new IllegalArgumentException("Base type descriptor must be one of ZCBSIFJD");
        }
        this.state = State.SIMPLE_TYPE;
        if (this.signatureVisitor != null) {
            this.signatureVisitor.visitBaseType(descriptor);
        }
    }
    
    @Override
    public void visitTypeVariable(final String name) {
        if (this.type != 2 || this.state != State.EMPTY) {
            throw new IllegalStateException();
        }
        this.checkIdentifier(name, "type variable");
        this.state = State.SIMPLE_TYPE;
        if (this.signatureVisitor != null) {
            this.signatureVisitor.visitTypeVariable(name);
        }
    }
    
    @Override
    public SignatureVisitor visitArrayType() {
        if (this.type != 2 || this.state != State.EMPTY) {
            throw new IllegalStateException();
        }
        this.state = State.SIMPLE_TYPE;
        return new CheckSignatureAdapter(2, (this.signatureVisitor == null) ? null : this.signatureVisitor.visitArrayType());
    }
    
    @Override
    public void visitClassType(final String name) {
        if (this.type != 2 || this.state != State.EMPTY) {
            throw new IllegalStateException();
        }
        this.checkClassName(name, "class name");
        this.state = State.CLASS_TYPE;
        if (this.signatureVisitor != null) {
            this.signatureVisitor.visitClassType(name);
        }
    }
    
    @Override
    public void visitInnerClassType(final String name) {
        if (this.state != State.CLASS_TYPE) {
            throw new IllegalStateException();
        }
        this.checkIdentifier(name, "inner class name");
        if (this.signatureVisitor != null) {
            this.signatureVisitor.visitInnerClassType(name);
        }
    }
    
    @Override
    public void visitTypeArgument() {
        if (this.state != State.CLASS_TYPE) {
            throw new IllegalStateException();
        }
        if (this.signatureVisitor != null) {
            this.signatureVisitor.visitTypeArgument();
        }
    }
    
    @Override
    public SignatureVisitor visitTypeArgument(final char wildcard) {
        if (this.state != State.CLASS_TYPE) {
            throw new IllegalStateException();
        }
        if ("+-=".indexOf(wildcard) == -1) {
            throw new IllegalArgumentException("Wildcard must be one of +-=");
        }
        return new CheckSignatureAdapter(2, (this.signatureVisitor == null) ? null : this.signatureVisitor.visitTypeArgument(wildcard));
    }
    
    @Override
    public void visitEnd() {
        if (this.state != State.CLASS_TYPE) {
            throw new IllegalStateException();
        }
        this.state = State.END;
        if (this.signatureVisitor != null) {
            this.signatureVisitor.visitEnd();
        }
    }
    
    private void checkClassName(final String name, final String message) {
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Invalid " + message + " (must not be null or empty)");
        }
        for (int i = 0; i < name.length(); ++i) {
            if (".;[<>:".indexOf(name.charAt(i)) != -1) {
                throw new IllegalArgumentException("Invalid " + message + " (must not contain . ; [ < > or :): " + name);
            }
        }
    }
    
    private void checkIdentifier(final String name, final String message) {
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Invalid " + message + " (must not be null or empty)");
        }
        for (int i = 0; i < name.length(); ++i) {
            if (".;[/<>:".indexOf(name.charAt(i)) != -1) {
                throw new IllegalArgumentException("Invalid " + message + " (must not contain . ; [ / < > or :): " + name);
            }
        }
    }
    
    static {
        VISIT_FORMAL_TYPE_PARAMETER_STATES = EnumSet.of(State.EMPTY, State.FORMAL, State.BOUND);
        VISIT_CLASS_BOUND_STATES = EnumSet.of(State.FORMAL);
        VISIT_INTERFACE_BOUND_STATES = EnumSet.of(State.FORMAL, State.BOUND);
        VISIT_SUPER_CLASS_STATES = EnumSet.of(State.EMPTY, State.FORMAL, State.BOUND);
        VISIT_INTERFACE_STATES = EnumSet.of(State.SUPER);
        VISIT_PARAMETER_TYPE_STATES = EnumSet.of(State.EMPTY, State.FORMAL, State.BOUND, State.PARAM);
        VISIT_RETURN_TYPE_STATES = EnumSet.of(State.EMPTY, State.FORMAL, State.BOUND, State.PARAM);
        VISIT_EXCEPTION_TYPE_STATES = EnumSet.of(State.RETURN);
    }
    
    private enum State
    {
        EMPTY, 
        FORMAL, 
        BOUND, 
        SUPER, 
        PARAM, 
        RETURN, 
        SIMPLE_TYPE, 
        CLASS_TYPE, 
        END;
    }
}
