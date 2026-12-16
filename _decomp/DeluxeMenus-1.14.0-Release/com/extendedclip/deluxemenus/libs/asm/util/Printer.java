// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import java.io.IOException;
import java.io.InputStream;
import com.extendedclip.deluxemenus.libs.asm.ClassReader;
import java.io.FileInputStream;
import com.extendedclip.deluxemenus.libs.asm.ClassVisitor;
import java.util.Iterator;
import java.io.PrintWriter;
import com.extendedclip.deluxemenus.libs.asm.Label;
import com.extendedclip.deluxemenus.libs.asm.Handle;
import com.extendedclip.deluxemenus.libs.asm.Attribute;
import com.extendedclip.deluxemenus.libs.asm.TypePath;
import java.util.ArrayList;
import java.util.List;

public abstract class Printer
{
    public static final String[] OPCODES;
    public static final String[] TYPES;
    public static final String[] HANDLE_TAG;
    private static final String UNSUPPORTED_OPERATION = "Must be overridden";
    protected final int api;
    protected final StringBuilder stringBuilder;
    public final List<Object> text;
    
    protected Printer(final int api) {
        this.api = api;
        this.stringBuilder = new StringBuilder();
        this.text = new ArrayList<Object>();
    }
    
    public abstract void visit(final int p0, final int p1, final String p2, final String p3, final String p4, final String[] p5);
    
    public abstract void visitSource(final String p0, final String p1);
    
    public Printer visitModule(final String name, final int access, final String version) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public void visitNestHost(final String nestHost) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract void visitOuterClass(final String p0, final String p1, final String p2);
    
    public abstract Printer visitClassAnnotation(final String p0, final boolean p1);
    
    public Printer visitClassTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract void visitClassAttribute(final Attribute p0);
    
    public void visitNestMember(final String nestMember) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    @Deprecated
    public void visitPermittedSubtypeExperimental(final String permittedSubtype) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract void visitInnerClass(final String p0, final String p1, final String p2, final int p3);
    
    @Deprecated
    public Printer visitRecordComponentExperimental(final int access, final String name, final String descriptor, final String signature) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract Printer visitField(final int p0, final String p1, final String p2, final String p3, final Object p4);
    
    public abstract Printer visitMethod(final int p0, final String p1, final String p2, final String p3, final String[] p4);
    
    public abstract void visitClassEnd();
    
    public void visitMainClass(final String mainClass) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public void visitPackage(final String packaze) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public void visitRequire(final String module, final int access, final String version) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public void visitExport(final String packaze, final int access, final String... modules) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public void visitOpen(final String packaze, final int access, final String... modules) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public void visitUse(final String service) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public void visitProvide(final String service, final String... providers) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public void visitModuleEnd() {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract void visit(final String p0, final Object p1);
    
    public abstract void visitEnum(final String p0, final String p1, final String p2);
    
    public abstract Printer visitAnnotation(final String p0, final String p1);
    
    public abstract Printer visitArray(final String p0);
    
    public abstract void visitAnnotationEnd();
    
    @Deprecated
    public Printer visitRecordComponentAnnotationExperimental(final String descriptor, final boolean visible) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    @Deprecated
    public Printer visitRecordComponentTypeAnnotationExperimental(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    @Deprecated
    public void visitRecordComponentAttributeExperimental(final Attribute attribute) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    @Deprecated
    public void visitRecordComponentEndExperimental() {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract Printer visitFieldAnnotation(final String p0, final boolean p1);
    
    public Printer visitFieldTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract void visitFieldAttribute(final Attribute p0);
    
    public abstract void visitFieldEnd();
    
    public void visitParameter(final String name, final int access) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract Printer visitAnnotationDefault();
    
    public abstract Printer visitMethodAnnotation(final String p0, final boolean p1);
    
    public Printer visitMethodTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public Printer visitAnnotableParameterCount(final int parameterCount, final boolean visible) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract Printer visitParameterAnnotation(final int p0, final String p1, final boolean p2);
    
    public abstract void visitMethodAttribute(final Attribute p0);
    
    public abstract void visitCode();
    
    public abstract void visitFrame(final int p0, final int p1, final Object[] p2, final int p3, final Object[] p4);
    
    public abstract void visitInsn(final int p0);
    
    public abstract void visitIntInsn(final int p0, final int p1);
    
    public abstract void visitVarInsn(final int p0, final int p1);
    
    public abstract void visitTypeInsn(final int p0, final String p1);
    
    public abstract void visitFieldInsn(final int p0, final String p1, final String p2, final String p3);
    
    @Deprecated
    public void visitMethodInsn(final int opcode, final String owner, final String name, final String descriptor) {
        this.visitMethodInsn(opcode, owner, name, descriptor, opcode == 185);
    }
    
    public void visitMethodInsn(final int opcode, final String owner, final String name, final String descriptor, final boolean isInterface) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract void visitInvokeDynamicInsn(final String p0, final String p1, final Handle p2, final Object... p3);
    
    public abstract void visitJumpInsn(final int p0, final Label p1);
    
    public abstract void visitLabel(final Label p0);
    
    public abstract void visitLdcInsn(final Object p0);
    
    public abstract void visitIincInsn(final int p0, final int p1);
    
    public abstract void visitTableSwitchInsn(final int p0, final int p1, final Label p2, final Label... p3);
    
    public abstract void visitLookupSwitchInsn(final Label p0, final int[] p1, final Label[] p2);
    
    public abstract void visitMultiANewArrayInsn(final String p0, final int p1);
    
    public Printer visitInsnAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract void visitTryCatchBlock(final Label p0, final Label p1, final Label p2, final String p3);
    
    public Printer visitTryCatchAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract void visitLocalVariable(final String p0, final String p1, final String p2, final Label p3, final Label p4, final int p5);
    
    public Printer visitLocalVariableAnnotation(final int typeRef, final TypePath typePath, final Label[] start, final Label[] end, final int[] index, final String descriptor, final boolean visible) {
        throw new UnsupportedOperationException("Must be overridden");
    }
    
    public abstract void visitLineNumber(final int p0, final Label p1);
    
    public abstract void visitMaxs(final int p0, final int p1);
    
    public abstract void visitMethodEnd();
    
    public List<Object> getText() {
        return this.text;
    }
    
    public void print(final PrintWriter printWriter) {
        printList(printWriter, this.text);
    }
    
    static void printList(final PrintWriter printWriter, final List<?> list) {
        for (final Object o : list) {
            if (o instanceof List) {
                printList(printWriter, (List<?>)o);
            }
            else {
                printWriter.print(o.toString());
            }
        }
    }
    
    public static void appendString(final StringBuilder stringBuilder, final String string) {
        stringBuilder.append('\"');
        for (int i = 0; i < string.length(); ++i) {
            final char c = string.charAt(i);
            if (c == '\n') {
                stringBuilder.append("\\n");
            }
            else if (c == '\r') {
                stringBuilder.append("\\r");
            }
            else if (c == '\\') {
                stringBuilder.append("\\\\");
            }
            else if (c == '\"') {
                stringBuilder.append("\\\"");
            }
            else if (c < ' ' || c > '\u007f') {
                stringBuilder.append("\\u");
                if (c < '\u0010') {
                    stringBuilder.append("000");
                }
                else if (c < '\u0100') {
                    stringBuilder.append("00");
                }
                else if (c < '\u1000') {
                    stringBuilder.append('0');
                }
                stringBuilder.append(Integer.toString(c, 16));
            }
            else {
                stringBuilder.append(c);
            }
        }
        stringBuilder.append('\"');
    }
    
    static void main(final String[] args, final String usage, final Printer printer, final PrintWriter output, final PrintWriter logger) throws IOException {
        if (args.length < 1 || args.length > 2 || (args[0].equals("-debug") && args.length != 2)) {
            logger.println(usage);
            return;
        }
        final TraceClassVisitor traceClassVisitor = new TraceClassVisitor(null, printer, output);
        String className;
        int parsingOptions;
        if (args[0].equals("-debug")) {
            className = args[1];
            parsingOptions = 2;
        }
        else {
            className = args[0];
            parsingOptions = 0;
        }
        if (className.endsWith(".class") || className.indexOf(92) != -1 || className.indexOf(47) != -1) {
            final InputStream inputStream = new FileInputStream(className);
            new ClassReader(inputStream).accept(traceClassVisitor, parsingOptions);
        }
        else {
            new ClassReader(className).accept(traceClassVisitor, parsingOptions);
        }
    }
    
    static {
        OPCODES = new String[] { "NOP", "ACONST_NULL", "ICONST_M1", "ICONST_0", "ICONST_1", "ICONST_2", "ICONST_3", "ICONST_4", "ICONST_5", "LCONST_0", "LCONST_1", "FCONST_0", "FCONST_1", "FCONST_2", "DCONST_0", "DCONST_1", "BIPUSH", "SIPUSH", "LDC", "LDC_W", "LDC2_W", "ILOAD", "LLOAD", "FLOAD", "DLOAD", "ALOAD", "ILOAD_0", "ILOAD_1", "ILOAD_2", "ILOAD_3", "LLOAD_0", "LLOAD_1", "LLOAD_2", "LLOAD_3", "FLOAD_0", "FLOAD_1", "FLOAD_2", "FLOAD_3", "DLOAD_0", "DLOAD_1", "DLOAD_2", "DLOAD_3", "ALOAD_0", "ALOAD_1", "ALOAD_2", "ALOAD_3", "IALOAD", "LALOAD", "FALOAD", "DALOAD", "AALOAD", "BALOAD", "CALOAD", "SALOAD", "ISTORE", "LSTORE", "FSTORE", "DSTORE", "ASTORE", "ISTORE_0", "ISTORE_1", "ISTORE_2", "ISTORE_3", "LSTORE_0", "LSTORE_1", "LSTORE_2", "LSTORE_3", "FSTORE_0", "FSTORE_1", "FSTORE_2", "FSTORE_3", "DSTORE_0", "DSTORE_1", "DSTORE_2", "DSTORE_3", "ASTORE_0", "ASTORE_1", "ASTORE_2", "ASTORE_3", "IASTORE", "LASTORE", "FASTORE", "DASTORE", "AASTORE", "BASTORE", "CASTORE", "SASTORE", "POP", "POP2", "DUP", "DUP_X1", "DUP_X2", "DUP2", "DUP2_X1", "DUP2_X2", "SWAP", "IADD", "LADD", "FADD", "DADD", "ISUB", "LSUB", "FSUB", "DSUB", "IMUL", "LMUL", "FMUL", "DMUL", "IDIV", "LDIV", "FDIV", "DDIV", "IREM", "LREM", "FREM", "DREM", "INEG", "LNEG", "FNEG", "DNEG", "ISHL", "LSHL", "ISHR", "LSHR", "IUSHR", "LUSHR", "IAND", "LAND", "IOR", "LOR", "IXOR", "LXOR", "IINC", "I2L", "I2F", "I2D", "L2I", "L2F", "L2D", "F2I", "F2L", "F2D", "D2I", "D2L", "D2F", "I2B", "I2C", "I2S", "LCMP", "FCMPL", "FCMPG", "DCMPL", "DCMPG", "IFEQ", "IFNE", "IFLT", "IFGE", "IFGT", "IFLE", "IF_ICMPEQ", "IF_ICMPNE", "IF_ICMPLT", "IF_ICMPGE", "IF_ICMPGT", "IF_ICMPLE", "IF_ACMPEQ", "IF_ACMPNE", "GOTO", "JSR", "RET", "TABLESWITCH", "LOOKUPSWITCH", "IRETURN", "LRETURN", "FRETURN", "DRETURN", "ARETURN", "RETURN", "GETSTATIC", "PUTSTATIC", "GETFIELD", "PUTFIELD", "INVOKEVIRTUAL", "INVOKESPECIAL", "INVOKESTATIC", "INVOKEINTERFACE", "INVOKEDYNAMIC", "NEW", "NEWARRAY", "ANEWARRAY", "ARRAYLENGTH", "ATHROW", "CHECKCAST", "INSTANCEOF", "MONITORENTER", "MONITOREXIT", "WIDE", "MULTIANEWARRAY", "IFNULL", "IFNONNULL" };
        TYPES = new String[] { "", "", "", "", "T_BOOLEAN", "T_CHAR", "T_FLOAT", "T_DOUBLE", "T_BYTE", "T_SHORT", "T_INT", "T_LONG" };
        HANDLE_TAG = new String[] { "", "H_GETFIELD", "H_GETSTATIC", "H_PUTFIELD", "H_PUTSTATIC", "H_INVOKEVIRTUAL", "H_INVOKESTATIC", "H_INVOKESPECIAL", "H_NEWINVOKESPECIAL", "H_INVOKEINTERFACE" };
    }
}
