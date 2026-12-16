// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import com.extendedclip.deluxemenus.libs.asm.ConstantDynamic;
import com.extendedclip.deluxemenus.libs.asm.Type;
import com.extendedclip.deluxemenus.libs.asm.Opcodes;
import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.asm.Handle;
import com.extendedclip.deluxemenus.libs.asm.Attribute;
import com.extendedclip.deluxemenus.libs.asm.TypeReference;
import com.extendedclip.deluxemenus.libs.asm.TypePath;
import com.extendedclip.deluxemenus.libs.asm.AnnotationVisitor;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import com.extendedclip.deluxemenus.libs.asm.tree.analysis.AnalyzerException;
import com.extendedclip.deluxemenus.libs.asm.tree.analysis.Interpreter;
import com.extendedclip.deluxemenus.libs.asm.tree.analysis.BasicValue;
import com.extendedclip.deluxemenus.libs.asm.tree.analysis.Analyzer;
import com.extendedclip.deluxemenus.libs.asm.tree.analysis.BasicVerifier;
import com.extendedclip.deluxemenus.libs.asm.tree.MethodNode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import com.extendedclip.deluxemenus.libs.asm.Label;
import java.util.Map;
import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;

public class CheckMethodAdapter extends MethodVisitor
{
    private static final Method[] OPCODE_METHODS;
    private static final String INVALID = "Invalid ";
    private static final String INVALID_DESCRIPTOR = "Invalid descriptor: ";
    private static final String INVALID_TYPE_REFERENCE = "Invalid type reference sort 0x";
    private static final String INVALID_LOCAL_VARIABLE_INDEX = "Invalid local variable index";
    private static final String MUST_NOT_BE_NULL_OR_EMPTY = " (must not be null or empty)";
    private static final String START_LABEL = "start label";
    private static final String END_LABEL = "end label";
    public int version;
    private int access;
    private int visibleAnnotableParameterCount;
    private int invisibleAnnotableParameterCount;
    private boolean visitCodeCalled;
    private boolean visitMaxCalled;
    private boolean visitEndCalled;
    private int insnCount;
    private final Map<Label, Integer> labelInsnIndices;
    private Set<Label> referencedLabels;
    private int lastFrameInsnIndex;
    private int numExpandedFrames;
    private int numCompressedFrames;
    private List<Label> handlers;
    
    public CheckMethodAdapter(final MethodVisitor methodvisitor) {
        this(methodvisitor, new HashMap<Label, Integer>());
    }
    
    public CheckMethodAdapter(final MethodVisitor methodVisitor, final Map<Label, Integer> labelInsnIndices) {
        this(458752, methodVisitor, labelInsnIndices);
        if (this.getClass() != CheckMethodAdapter.class) {
            throw new IllegalStateException();
        }
    }
    
    protected CheckMethodAdapter(final int api, final MethodVisitor methodVisitor, final Map<Label, Integer> labelInsnIndices) {
        super(api, methodVisitor);
        this.lastFrameInsnIndex = -1;
        this.labelInsnIndices = labelInsnIndices;
        this.referencedLabels = new HashSet<Label>();
        this.handlers = new ArrayList<Label>();
    }
    
    public CheckMethodAdapter(final int access, final String name, final String descriptor, final MethodVisitor methodVisitor, final Map<Label, Integer> labelInsnIndices) {
        this(458752, access, name, descriptor, methodVisitor, labelInsnIndices);
        if (this.getClass() != CheckMethodAdapter.class) {
            throw new IllegalStateException();
        }
    }
    
    protected CheckMethodAdapter(final int api, final int access, final String name, final String descriptor, final MethodVisitor methodVisitor, final Map<Label, Integer> labelInsnIndices) {
        this(api, new MethodNode(api, access, name, descriptor, null, null) {
            @Override
            public void visitEnd() {
                final Analyzer<BasicValue> analyzer = new Analyzer<BasicValue>(new BasicVerifier());
                try {
                    analyzer.analyze("dummy", this);
                }
                catch (final IndexOutOfBoundsException e) {
                    if (this.maxLocals == 0 && this.maxStack == 0) {
                        throw new IllegalArgumentException("Data flow checking option requires valid, non zero maxLocals and maxStack.", e);
                    }
                    this.throwError(analyzer, e);
                }
                catch (final AnalyzerException e2) {
                    this.throwError(analyzer, e2);
                }
                if (methodVisitor != null) {
                    this.accept(methodVisitor);
                }
            }
            
            private void throwError(final Analyzer<BasicValue> analyzer, final Exception e) {
                final StringWriter stringWriter = new StringWriter();
                final PrintWriter printWriter = new PrintWriter(stringWriter, true);
                CheckClassAdapter.printAnalyzerResult(this, analyzer, printWriter);
                printWriter.close();
                throw new IllegalArgumentException(e.getMessage() + ' ' + stringWriter.toString(), e);
            }
        }, labelInsnIndices);
        this.access = access;
    }
    
    @Override
    public void visitParameter(final String name, final int access) {
        if (name != null) {
            checkUnqualifiedName(this.version, name, "name");
        }
        CheckClassAdapter.checkAccess(access, 36880);
        super.visitParameter(name, access);
    }
    
    @Override
    public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
        this.checkVisitEndNotCalled();
        checkDescriptor(this.version, descriptor, false);
        return new CheckAnnotationAdapter(super.visitAnnotation(descriptor, visible));
    }
    
    @Override
    public AnnotationVisitor visitTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        this.checkVisitEndNotCalled();
        final int sort = new TypeReference(typeRef).getSort();
        if (sort != 1 && sort != 18 && sort != 20 && sort != 21 && sort != 22 && sort != 23) {
            throw new IllegalArgumentException("Invalid type reference sort 0x" + Integer.toHexString(sort));
        }
        CheckClassAdapter.checkTypeRef(typeRef);
        checkDescriptor(this.version, descriptor, false);
        return new CheckAnnotationAdapter(super.visitTypeAnnotation(typeRef, typePath, descriptor, visible));
    }
    
    @Override
    public AnnotationVisitor visitAnnotationDefault() {
        this.checkVisitEndNotCalled();
        return new CheckAnnotationAdapter(super.visitAnnotationDefault(), false);
    }
    
    @Override
    public void visitAnnotableParameterCount(final int parameterCount, final boolean visible) {
        this.checkVisitEndNotCalled();
        if (visible) {
            this.visibleAnnotableParameterCount = parameterCount;
        }
        else {
            this.invisibleAnnotableParameterCount = parameterCount;
        }
        super.visitAnnotableParameterCount(parameterCount, visible);
    }
    
    @Override
    public AnnotationVisitor visitParameterAnnotation(final int parameter, final String descriptor, final boolean visible) {
        this.checkVisitEndNotCalled();
        if ((visible && this.visibleAnnotableParameterCount > 0 && parameter >= this.visibleAnnotableParameterCount) || (!visible && this.invisibleAnnotableParameterCount > 0 && parameter >= this.invisibleAnnotableParameterCount)) {
            throw new IllegalArgumentException("Invalid parameter index");
        }
        checkDescriptor(this.version, descriptor, false);
        return new CheckAnnotationAdapter(super.visitParameterAnnotation(parameter, descriptor, visible));
    }
    
    @Override
    public void visitAttribute(final Attribute attribute) {
        this.checkVisitEndNotCalled();
        if (attribute == null) {
            throw new IllegalArgumentException("Invalid attribute (must not be null)");
        }
        super.visitAttribute(attribute);
    }
    
    @Override
    public void visitCode() {
        if ((this.access & 0x400) != 0x0) {
            throw new UnsupportedOperationException("Abstract methods cannot have code");
        }
        this.visitCodeCalled = true;
        super.visitCode();
    }
    
    @Override
    public void visitFrame(final int type, final int numLocal, final Object[] local, final int numStack, final Object[] stack) {
        if (this.insnCount == this.lastFrameInsnIndex) {
            throw new IllegalStateException("At most one frame can be visited at a given code location.");
        }
        this.lastFrameInsnIndex = this.insnCount;
        int maxNumLocal = 0;
        int maxNumStack = 0;
        switch (type) {
            case -1:
            case 0: {
                maxNumLocal = Integer.MAX_VALUE;
                maxNumStack = Integer.MAX_VALUE;
                break;
            }
            case 3: {
                maxNumLocal = 0;
                maxNumStack = 0;
                break;
            }
            case 4: {
                maxNumLocal = 0;
                maxNumStack = 1;
                break;
            }
            case 1:
            case 2: {
                maxNumLocal = 3;
                maxNumStack = 0;
                break;
            }
            default: {
                throw new IllegalArgumentException("Invalid frame type " + type);
            }
        }
        if (numLocal > maxNumLocal) {
            throw new IllegalArgumentException("Invalid numLocal=" + numLocal + " for frame type " + type);
        }
        if (numStack > maxNumStack) {
            throw new IllegalArgumentException("Invalid numStack=" + numStack + " for frame type " + type);
        }
        if (type != 2) {
            if (numLocal > 0 && (local == null || local.length < numLocal)) {
                throw new IllegalArgumentException("Array local[] is shorter than numLocal");
            }
            for (int i = 0; i < numLocal; ++i) {
                this.checkFrameValue(local[i]);
            }
        }
        if (numStack > 0 && (stack == null || stack.length < numStack)) {
            throw new IllegalArgumentException("Array stack[] is shorter than numStack");
        }
        for (int i = 0; i < numStack; ++i) {
            this.checkFrameValue(stack[i]);
        }
        if (type == -1) {
            ++this.numExpandedFrames;
        }
        else {
            ++this.numCompressedFrames;
        }
        if (this.numExpandedFrames > 0 && this.numCompressedFrames > 0) {
            throw new IllegalArgumentException("Expanded and compressed frames must not be mixed.");
        }
        super.visitFrame(type, numLocal, local, numStack, stack);
    }
    
    @Override
    public void visitInsn(final int opcode) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_INSN);
        super.visitInsn(opcode);
        ++this.insnCount;
    }
    
    @Override
    public void visitIntInsn(final int opcode, final int operand) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_INT_INSN);
        switch (opcode) {
            case 16: {
                checkSignedByte(operand, "Invalid operand");
                break;
            }
            case 17: {
                checkSignedShort(operand, "Invalid operand");
                break;
            }
            case 188: {
                if (operand < 4 || operand > 11) {
                    throw new IllegalArgumentException("Invalid operand (must be an array type code T_...): " + operand);
                }
                break;
            }
            default: {
                throw new AssertionError();
            }
        }
        super.visitIntInsn(opcode, operand);
        ++this.insnCount;
    }
    
    @Override
    public void visitVarInsn(final int opcode, final int var) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_VAR_INSN);
        checkUnsignedShort(var, "Invalid local variable index");
        super.visitVarInsn(opcode, var);
        ++this.insnCount;
    }
    
    @Override
    public void visitTypeInsn(final int opcode, final String type) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_TYPE_INSN);
        checkInternalName(this.version, type, "type");
        if (opcode == 187 && type.charAt(0) == '[') {
            throw new IllegalArgumentException("NEW cannot be used to create arrays: " + type);
        }
        super.visitTypeInsn(opcode, type);
        ++this.insnCount;
    }
    
    @Override
    public void visitFieldInsn(final int opcode, final String owner, final String name, final String descriptor) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_FIELD_INSN);
        checkInternalName(this.version, owner, "owner");
        checkUnqualifiedName(this.version, name, "name");
        checkDescriptor(this.version, descriptor, false);
        super.visitFieldInsn(opcode, owner, name, descriptor);
        ++this.insnCount;
    }
    
    @Override
    public void visitMethodInsn(final int opcodeAndSource, final String owner, final String name, final String descriptor, final boolean isInterface) {
        if (this.api < 327680 && (opcodeAndSource & 0x100) == 0x0) {
            super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
            return;
        }
        final int opcode = opcodeAndSource & 0xFFFFFEFF;
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_METHOD_INSN);
        if (opcode != 183 || !"<init>".equals(name)) {
            checkMethodIdentifier(this.version, name, "name");
        }
        checkInternalName(this.version, owner, "owner");
        checkMethodDescriptor(this.version, descriptor);
        if (opcode == 182 && isInterface) {
            throw new IllegalArgumentException("INVOKEVIRTUAL can't be used with interfaces");
        }
        if (opcode == 185 && !isInterface) {
            throw new IllegalArgumentException("INVOKEINTERFACE can't be used with classes");
        }
        if (opcode == 183 && isInterface && (this.version & 0xFFFF) < 52) {
            throw new IllegalArgumentException("INVOKESPECIAL can't be used with interfaces prior to Java 8");
        }
        super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
        ++this.insnCount;
    }
    
    @Override
    public void visitInvokeDynamicInsn(final String name, final String descriptor, final Handle bootstrapMethodHandle, final Object... bootstrapMethodArguments) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkMethodIdentifier(this.version, name, "name");
        checkMethodDescriptor(this.version, descriptor);
        if (bootstrapMethodHandle.getTag() != 6 && bootstrapMethodHandle.getTag() != 8) {
            throw new IllegalArgumentException("invalid handle tag " + bootstrapMethodHandle.getTag());
        }
        for (final Object bootstrapMethodArgument : bootstrapMethodArguments) {
            this.checkLdcConstant(bootstrapMethodArgument);
        }
        super.visitInvokeDynamicInsn(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
        ++this.insnCount;
    }
    
    @Override
    public void visitJumpInsn(final int opcode, final Label label) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_JUMP_INSN);
        this.checkLabel(label, false, "label");
        super.visitJumpInsn(opcode, label);
        this.referencedLabels.add(label);
        ++this.insnCount;
    }
    
    @Override
    public void visitLabel(final Label label) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        this.checkLabel(label, false, "label");
        if (this.labelInsnIndices.get(label) != null) {
            throw new IllegalArgumentException("Already visited label");
        }
        this.labelInsnIndices.put(label, this.insnCount);
        super.visitLabel(label);
    }
    
    @Override
    public void visitLdcInsn(final Object value) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        this.checkLdcConstant(value);
        super.visitLdcInsn(value);
        ++this.insnCount;
    }
    
    @Override
    public void visitIincInsn(final int var, final int increment) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkUnsignedShort(var, "Invalid local variable index");
        checkSignedShort(increment, "Invalid increment");
        super.visitIincInsn(var, increment);
        ++this.insnCount;
    }
    
    @Override
    public void visitTableSwitchInsn(final int min, final int max, final Label dflt, final Label... labels) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        if (max < min) {
            throw new IllegalArgumentException("Max = " + max + " must be greater than or equal to min = " + min);
        }
        this.checkLabel(dflt, false, "default label");
        if (labels == null || labels.length != max - min + 1) {
            throw new IllegalArgumentException("There must be max - min + 1 labels");
        }
        for (int i = 0; i < labels.length; ++i) {
            this.checkLabel(labels[i], false, "label at index " + i);
        }
        super.visitTableSwitchInsn(min, max, dflt, labels);
        for (final Label label : labels) {
            this.referencedLabels.add(label);
        }
        ++this.insnCount;
    }
    
    @Override
    public void visitLookupSwitchInsn(final Label dflt, final int[] keys, final Label[] labels) {
        this.checkVisitMaxsNotCalled();
        this.checkVisitCodeCalled();
        this.checkLabel(dflt, false, "default label");
        if (keys == null || labels == null || keys.length != labels.length) {
            throw new IllegalArgumentException("There must be the same number of keys and labels");
        }
        for (int i = 0; i < labels.length; ++i) {
            this.checkLabel(labels[i], false, "label at index " + i);
        }
        super.visitLookupSwitchInsn(dflt, keys, labels);
        this.referencedLabels.add(dflt);
        for (final Label label : labels) {
            this.referencedLabels.add(label);
        }
        ++this.insnCount;
    }
    
    @Override
    public void visitMultiANewArrayInsn(final String descriptor, final int numDimensions) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkDescriptor(this.version, descriptor, false);
        if (descriptor.charAt(0) != '[') {
            throw new IllegalArgumentException("Invalid descriptor (must be an array type descriptor): " + descriptor);
        }
        if (numDimensions < 1) {
            throw new IllegalArgumentException("Invalid dimensions (must be greater than 0): " + numDimensions);
        }
        if (numDimensions > descriptor.lastIndexOf(91) + 1) {
            throw new IllegalArgumentException("Invalid dimensions (must not be greater than numDimensions(descriptor)): " + numDimensions);
        }
        super.visitMultiANewArrayInsn(descriptor, numDimensions);
        ++this.insnCount;
    }
    
    @Override
    public AnnotationVisitor visitInsnAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        final int sort = new TypeReference(typeRef).getSort();
        if (sort != 67 && sort != 68 && sort != 69 && sort != 70 && sort != 71 && sort != 72 && sort != 73 && sort != 74 && sort != 75) {
            throw new IllegalArgumentException("Invalid type reference sort 0x" + Integer.toHexString(sort));
        }
        CheckClassAdapter.checkTypeRef(typeRef);
        checkDescriptor(this.version, descriptor, false);
        return new CheckAnnotationAdapter(super.visitInsnAnnotation(typeRef, typePath, descriptor, visible));
    }
    
    @Override
    public void visitTryCatchBlock(final Label start, final Label end, final Label handler, final String type) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        this.checkLabel(start, false, "start label");
        this.checkLabel(end, false, "end label");
        this.checkLabel(handler, false, "handler label");
        if (this.labelInsnIndices.get(start) != null || this.labelInsnIndices.get(end) != null || this.labelInsnIndices.get(handler) != null) {
            throw new IllegalStateException("Try catch blocks must be visited before their labels");
        }
        if (type != null) {
            checkInternalName(this.version, type, "type");
        }
        super.visitTryCatchBlock(start, end, handler, type);
        this.handlers.add(start);
        this.handlers.add(end);
    }
    
    @Override
    public AnnotationVisitor visitTryCatchAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        final int sort = new TypeReference(typeRef).getSort();
        if (sort != 66) {
            throw new IllegalArgumentException("Invalid type reference sort 0x" + Integer.toHexString(sort));
        }
        CheckClassAdapter.checkTypeRef(typeRef);
        checkDescriptor(this.version, descriptor, false);
        return new CheckAnnotationAdapter(super.visitTryCatchAnnotation(typeRef, typePath, descriptor, visible));
    }
    
    @Override
    public void visitLocalVariable(final String name, final String descriptor, final String signature, final Label start, final Label end, final int index) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkUnqualifiedName(this.version, name, "name");
        checkDescriptor(this.version, descriptor, false);
        if (signature != null) {
            CheckClassAdapter.checkFieldSignature(signature);
        }
        this.checkLabel(start, true, "start label");
        this.checkLabel(end, true, "end label");
        checkUnsignedShort(index, "Invalid local variable index");
        final int startInsnIndex = this.labelInsnIndices.get(start);
        final int endInsnIndex = this.labelInsnIndices.get(end);
        if (endInsnIndex < startInsnIndex) {
            throw new IllegalArgumentException("Invalid start and end labels (end must be greater than start)");
        }
        super.visitLocalVariable(name, descriptor, signature, start, end, index);
    }
    
    @Override
    public AnnotationVisitor visitLocalVariableAnnotation(final int typeRef, final TypePath typePath, final Label[] start, final Label[] end, final int[] index, final String descriptor, final boolean visible) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        final int sort = new TypeReference(typeRef).getSort();
        if (sort != 64 && sort != 65) {
            throw new IllegalArgumentException("Invalid type reference sort 0x" + Integer.toHexString(sort));
        }
        CheckClassAdapter.checkTypeRef(typeRef);
        checkDescriptor(this.version, descriptor, false);
        if (start == null || end == null || index == null || end.length != start.length || index.length != start.length) {
            throw new IllegalArgumentException("Invalid start, end and index arrays (must be non null and of identical length");
        }
        for (int i = 0; i < start.length; ++i) {
            this.checkLabel(start[i], true, "start label");
            this.checkLabel(end[i], true, "end label");
            checkUnsignedShort(index[i], "Invalid local variable index");
            final int startInsnIndex = this.labelInsnIndices.get(start[i]);
            final int endInsnIndex = this.labelInsnIndices.get(end[i]);
            if (endInsnIndex < startInsnIndex) {
                throw new IllegalArgumentException("Invalid start and end labels (end must be greater than start)");
            }
        }
        return super.visitLocalVariableAnnotation(typeRef, typePath, start, end, index, descriptor, visible);
    }
    
    @Override
    public void visitLineNumber(final int line, final Label start) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        checkUnsignedShort(line, "Invalid line number");
        this.checkLabel(start, true, "start label");
        super.visitLineNumber(line, start);
    }
    
    @Override
    public void visitMaxs(final int maxStack, final int maxLocals) {
        this.checkVisitCodeCalled();
        this.checkVisitMaxsNotCalled();
        this.visitMaxCalled = true;
        for (final Label l : this.referencedLabels) {
            if (this.labelInsnIndices.get(l) == null) {
                throw new IllegalStateException("Undefined label used");
            }
        }
        for (int i = 0; i < this.handlers.size(); i += 2) {
            final Integer startInsnIndex = this.labelInsnIndices.get(this.handlers.get(i));
            final Integer endInsnIndex = this.labelInsnIndices.get(this.handlers.get(i + 1));
            if (startInsnIndex == null || endInsnIndex == null) {
                throw new IllegalStateException("Undefined try catch block labels");
            }
            if (endInsnIndex <= startInsnIndex) {
                throw new IllegalStateException("Emty try catch block handler range");
            }
        }
        checkUnsignedShort(maxStack, "Invalid max stack");
        checkUnsignedShort(maxLocals, "Invalid max locals");
        super.visitMaxs(maxStack, maxLocals);
    }
    
    @Override
    public void visitEnd() {
        this.checkVisitEndNotCalled();
        this.visitEndCalled = true;
        super.visitEnd();
    }
    
    private void checkVisitCodeCalled() {
        if (!this.visitCodeCalled) {
            throw new IllegalStateException("Cannot visit instructions before visitCode has been called.");
        }
    }
    
    private void checkVisitMaxsNotCalled() {
        if (this.visitMaxCalled) {
            throw new IllegalStateException("Cannot visit instructions after visitMaxs has been called.");
        }
    }
    
    private void checkVisitEndNotCalled() {
        if (this.visitEndCalled) {
            throw new IllegalStateException("Cannot visit elements after visitEnd has been called.");
        }
    }
    
    private void checkFrameValue(final Object value) {
        if (value == Opcodes.TOP || value == Opcodes.INTEGER || value == Opcodes.FLOAT || value == Opcodes.LONG || value == Opcodes.DOUBLE || value == Opcodes.NULL || value == Opcodes.UNINITIALIZED_THIS) {
            return;
        }
        if (value instanceof String) {
            checkInternalName(this.version, (String)value, "Invalid stack frame value");
        }
        else {
            if (!(value instanceof Label)) {
                throw new IllegalArgumentException("Invalid stack frame value: " + value);
            }
            this.referencedLabels.add((Label)value);
        }
    }
    
    private static void checkOpcodeMethod(final int opcode, final Method method) {
        if (opcode < 0 || opcode > 199 || CheckMethodAdapter.OPCODE_METHODS[opcode] != method) {
            throw new IllegalArgumentException("Invalid opcode: " + opcode);
        }
    }
    
    private static void checkSignedByte(final int value, final String message) {
        if (value < -128 || value > 127) {
            throw new IllegalArgumentException(message + " (must be a signed byte): " + value);
        }
    }
    
    private static void checkSignedShort(final int value, final String message) {
        if (value < -32768 || value > 32767) {
            throw new IllegalArgumentException(message + " (must be a signed short): " + value);
        }
    }
    
    private static void checkUnsignedShort(final int value, final String message) {
        if (value < 0 || value > 65535) {
            throw new IllegalArgumentException(message + " (must be an unsigned short): " + value);
        }
    }
    
    static void checkConstant(final Object value) {
        if (!(value instanceof Integer) && !(value instanceof Float) && !(value instanceof Long) && !(value instanceof Double) && !(value instanceof String)) {
            throw new IllegalArgumentException("Invalid constant: " + value);
        }
    }
    
    private void checkLdcConstant(final Object value) {
        if (value instanceof Type) {
            final int sort = ((Type)value).getSort();
            if (sort != 10 && sort != 9 && sort != 11) {
                throw new IllegalArgumentException("Illegal LDC constant value");
            }
            if (sort != 11 && (this.version & 0xFFFF) < 49) {
                throw new IllegalArgumentException("ldc of a constant class requires at least version 1.5");
            }
            if (sort == 11 && (this.version & 0xFFFF) < 51) {
                throw new IllegalArgumentException("ldc of a method type requires at least version 1.7");
            }
        }
        else if (value instanceof Handle) {
            if ((this.version & 0xFFFF) < 51) {
                throw new IllegalArgumentException("ldc of a Handle requires at least version 1.7");
            }
            final Handle handle = (Handle)value;
            final int tag = handle.getTag();
            if (tag < 1 || tag > 9) {
                throw new IllegalArgumentException("invalid handle tag " + tag);
            }
            checkInternalName(this.version, handle.getOwner(), "handle owner");
            if (tag <= 4) {
                checkDescriptor(this.version, handle.getDesc(), false);
            }
            else {
                checkMethodDescriptor(this.version, handle.getDesc());
            }
            final String handleName = handle.getName();
            if (!"<init>".equals(handleName) || tag != 8) {
                checkMethodIdentifier(this.version, handleName, "handle name");
            }
        }
        else if (value instanceof ConstantDynamic) {
            if ((this.version & 0xFFFF) < 55) {
                throw new IllegalArgumentException("ldc of a ConstantDynamic requires at least version 11");
            }
            final ConstantDynamic constantDynamic = (ConstantDynamic)value;
            checkMethodIdentifier(this.version, constantDynamic.getName(), "constant dynamic name");
            checkDescriptor(this.version, constantDynamic.getDescriptor(), false);
            this.checkLdcConstant(constantDynamic.getBootstrapMethod());
            for (int bootstrapMethodArgumentCount = constantDynamic.getBootstrapMethodArgumentCount(), i = 0; i < bootstrapMethodArgumentCount; ++i) {
                this.checkLdcConstant(constantDynamic.getBootstrapMethodArgument(i));
            }
        }
        else {
            checkConstant(value);
        }
    }
    
    static void checkUnqualifiedName(final int version, final String name, final String message) {
        checkIdentifier(version, name, 0, -1, message);
    }
    
    static void checkIdentifier(final int version, final String name, final int startPos, final int endPos, final String message) {
        if (name != null) {
            if (endPos == -1) {
                if (name.length() <= startPos) {
                    throw new IllegalArgumentException("Invalid " + message + " (must not be null or empty)");
                }
            }
            else if (endPos <= startPos) {
                throw new IllegalArgumentException("Invalid " + message + " (must not be null or empty)");
            }
            final int max = (endPos == -1) ? name.length() : endPos;
            if ((version & 0xFFFF) >= 49) {
                for (int i = startPos; i < max; i = name.offsetByCodePoints(i, 1)) {
                    if (".;[/".indexOf(name.codePointAt(i)) != -1) {
                        throw new IllegalArgumentException("Invalid " + message + " (must not contain . ; [ or /): " + name);
                    }
                }
                return;
            }
            for (int i = startPos; i < max; i = name.offsetByCodePoints(i, 1)) {
                if (i == startPos) {
                    if (!Character.isJavaIdentifierStart(name.codePointAt(i))) {
                        throw new IllegalArgumentException("Invalid " + message + " (must be a valid Java identifier): " + name);
                    }
                }
                else if (!Character.isJavaIdentifierPart(name.codePointAt(i))) {
                    throw new IllegalArgumentException("Invalid " + message + " (must be a valid Java identifier): " + name);
                }
            }
            return;
        }
        throw new IllegalArgumentException("Invalid " + message + " (must not be null or empty)");
    }
    
    static void checkMethodIdentifier(final int version, final String name, final String message) {
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Invalid " + message + " (must not be null or empty)");
        }
        if ((version & 0xFFFF) >= 49) {
            for (int i = 0; i < name.length(); i = name.offsetByCodePoints(i, 1)) {
                if (".;[/<>".indexOf(name.codePointAt(i)) != -1) {
                    throw new IllegalArgumentException("Invalid " + message + " (must be a valid unqualified name): " + name);
                }
            }
            return;
        }
        for (int i = 0; i < name.length(); i = name.offsetByCodePoints(i, 1)) {
            if (i == 0) {
                if (!Character.isJavaIdentifierStart(name.codePointAt(i))) {
                    throw new IllegalArgumentException("Invalid " + message + " (must be a '<init>', '<clinit>' or a valid Java identifier): " + name);
                }
            }
            else if (!Character.isJavaIdentifierPart(name.codePointAt(i))) {
                throw new IllegalArgumentException("Invalid " + message + " (must be a '<init>', '<clinit>' or a valid Java identifier): " + name);
            }
        }
    }
    
    static void checkInternalName(final int version, final String name, final String message) {
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Invalid " + message + " (must not be null or empty)");
        }
        if (name.charAt(0) == '[') {
            checkDescriptor(version, name, false);
        }
        else {
            checkInternalClassName(version, name, message);
        }
    }
    
    private static void checkInternalClassName(final int version, final String name, final String message) {
        try {
            int startIndex;
            int slashIndex;
            for (startIndex = 0; (slashIndex = name.indexOf(47, startIndex + 1)) != -1; startIndex = slashIndex + 1) {
                checkIdentifier(version, name, startIndex, slashIndex, null);
            }
            checkIdentifier(version, name, startIndex, name.length(), null);
        }
        catch (final IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid " + message + " (must be an internal class name): " + name, e);
        }
    }
    
    static void checkDescriptor(final int version, final String descriptor, final boolean canBeVoid) {
        final int endPos = checkDescriptor(version, descriptor, 0, canBeVoid);
        if (endPos != descriptor.length()) {
            throw new IllegalArgumentException("Invalid descriptor: " + descriptor);
        }
    }
    
    private static int checkDescriptor(final int version, final String descriptor, final int startPos, final boolean canBeVoid) {
        if (descriptor == null || startPos >= descriptor.length()) {
            throw new IllegalArgumentException("Invalid type descriptor (must not be null or empty)");
        }
        switch (descriptor.charAt(startPos)) {
            case 'V': {
                if (canBeVoid) {
                    return startPos + 1;
                }
                throw new IllegalArgumentException("Invalid descriptor: " + descriptor);
            }
            case 'B':
            case 'C':
            case 'D':
            case 'F':
            case 'I':
            case 'J':
            case 'S':
            case 'Z': {
                return startPos + 1;
            }
            case '[': {
                int pos;
                for (pos = startPos + 1; pos < descriptor.length() && descriptor.charAt(pos) == '['; ++pos) {}
                if (pos < descriptor.length()) {
                    return checkDescriptor(version, descriptor, pos, false);
                }
                throw new IllegalArgumentException("Invalid descriptor: " + descriptor);
            }
            case 'L': {
                final int endPos = descriptor.indexOf(59, startPos);
                if (startPos == -1 || endPos - startPos < 2) {
                    throw new IllegalArgumentException("Invalid descriptor: " + descriptor);
                }
                try {
                    checkInternalClassName(version, descriptor.substring(startPos + 1, endPos), null);
                }
                catch (final IllegalArgumentException e) {
                    throw new IllegalArgumentException("Invalid descriptor: " + descriptor, e);
                }
                return endPos + 1;
            }
            default: {
                throw new IllegalArgumentException("Invalid descriptor: " + descriptor);
            }
        }
    }
    
    static void checkMethodDescriptor(final int version, final String descriptor) {
        if (descriptor == null || descriptor.length() == 0) {
            throw new IllegalArgumentException("Invalid method descriptor (must not be null or empty)");
        }
        if (descriptor.charAt(0) != '(' || descriptor.length() < 3) {
            throw new IllegalArgumentException("Invalid descriptor: " + descriptor);
        }
        int pos = 1;
        Label_0142: {
            if (descriptor.charAt(pos) != ')') {
                while (descriptor.charAt(pos) != 'V') {
                    pos = checkDescriptor(version, descriptor, pos, false);
                    if (pos >= descriptor.length() || descriptor.charAt(pos) == ')') {
                        break Label_0142;
                    }
                }
                throw new IllegalArgumentException("Invalid descriptor: " + descriptor);
            }
        }
        pos = checkDescriptor(version, descriptor, pos + 1, true);
        if (pos != descriptor.length()) {
            throw new IllegalArgumentException("Invalid descriptor: " + descriptor);
        }
    }
    
    private void checkLabel(final Label label, final boolean checkVisited, final String message) {
        if (label == null) {
            throw new IllegalArgumentException("Invalid " + message + " (must not be null)");
        }
        if (checkVisited && this.labelInsnIndices.get(label) == null) {
            throw new IllegalArgumentException("Invalid " + message + " (must be visited first)");
        }
    }
    
    static {
        OPCODE_METHODS = new Method[] { Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INT_INSN, Method.VISIT_INT_INSN, null, null, null, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, null, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_VAR_INSN, null, null, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_FIELD_INSN, Method.VISIT_FIELD_INSN, Method.VISIT_FIELD_INSN, Method.VISIT_FIELD_INSN, Method.VISIT_METHOD_INSN, Method.VISIT_METHOD_INSN, Method.VISIT_METHOD_INSN, Method.VISIT_METHOD_INSN, null, Method.VISIT_TYPE_INSN, Method.VISIT_INT_INSN, Method.VISIT_TYPE_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_TYPE_INSN, Method.VISIT_TYPE_INSN, Method.VISIT_INSN, Method.VISIT_INSN, null, null, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN };
    }
    
    private enum Method
    {
        VISIT_INSN, 
        VISIT_INT_INSN, 
        VISIT_VAR_INSN, 
        VISIT_TYPE_INSN, 
        VISIT_FIELD_INSN, 
        VISIT_METHOD_INSN, 
        VISIT_JUMP_INSN;
    }
}
