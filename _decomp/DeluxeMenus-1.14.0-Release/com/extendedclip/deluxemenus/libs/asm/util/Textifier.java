// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import java.util.Collections;
import java.util.Arrays;
import com.extendedclip.deluxemenus.libs.asm.TypeReference;
import com.extendedclip.deluxemenus.libs.asm.signature.SignatureVisitor;
import com.extendedclip.deluxemenus.libs.asm.signature.SignatureReader;
import java.util.HashMap;
import com.extendedclip.deluxemenus.libs.asm.Handle;
import com.extendedclip.deluxemenus.libs.asm.Type;
import com.extendedclip.deluxemenus.libs.asm.Attribute;
import com.extendedclip.deluxemenus.libs.asm.TypePath;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import com.extendedclip.deluxemenus.libs.asm.Label;
import java.util.Map;
import java.util.List;

public class Textifier extends Printer
{
    private static final String USAGE = "Prints a disassembled view of the given class.\nUsage: Textifier [-debug] <fully qualified class name or class file name>";
    public static final int INTERNAL_NAME = 0;
    public static final int FIELD_DESCRIPTOR = 1;
    public static final int FIELD_SIGNATURE = 2;
    public static final int METHOD_DESCRIPTOR = 3;
    public static final int METHOD_SIGNATURE = 4;
    public static final int CLASS_SIGNATURE = 5;
    public static final int HANDLE_DESCRIPTOR = 9;
    private static final String CLASS_SUFFIX = ".class";
    private static final String DEPRECATED = "// DEPRECATED\n";
    private static final String INVISIBLE = " // invisible\n";
    private static final List<String> FRAME_TYPES;
    protected String tab;
    protected String tab2;
    protected String tab3;
    protected String ltab;
    protected Map<Label, String> labelNames;
    private int access;
    private int numAnnotationValues;
    
    public Textifier() {
        this(458752);
        if (this.getClass() != Textifier.class) {
            throw new IllegalStateException();
        }
    }
    
    protected Textifier(final int api) {
        super(api);
        this.tab = "  ";
        this.tab2 = "    ";
        this.tab3 = "      ";
        this.ltab = "   ";
    }
    
    public static void main(final String[] args) throws IOException {
        main(args, new PrintWriter(System.out, true), new PrintWriter(System.err, true));
    }
    
    static void main(final String[] args, final PrintWriter output, final PrintWriter logger) throws IOException {
        Printer.main(args, "Prints a disassembled view of the given class.\nUsage: Textifier [-debug] <fully qualified class name or class file name>", new Textifier(), output, logger);
    }
    
    @Override
    public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
        if ((access & 0x8000) != 0x0) {
            return;
        }
        this.access = access;
        final int majorVersion = version & 0xFFFF;
        final int minorVersion = version >>> 16;
        this.stringBuilder.setLength();
        this.stringBuilder.append("// class version ").append(majorVersion).append('.').append(minorVersion).append(" (").append(version).append(")\n");
        if ((access & 0x20000) != 0x0) {
            this.stringBuilder.append("// DEPRECATED\n");
        }
        this.appendRawAccess(access);
        this.appendDescriptor(5, signature);
        if (signature != null) {
            this.appendJavaDeclaration(name, signature);
        }
        this.appendAccess(access & 0xFFFF7FDF);
        if ((access & 0x2000) != 0x0) {
            this.stringBuilder.append("@interface ");
        }
        else if ((access & 0x200) != 0x0) {
            this.stringBuilder.append("interface ");
        }
        else if ((access & 0x4000) == 0x0) {
            this.stringBuilder.append("class ");
        }
        this.appendDescriptor(0, name);
        if (superName != null && !"java/lang/Object".equals(superName)) {
            this.stringBuilder.append(" extends ");
            this.appendDescriptor(0, superName);
        }
        if (interfaces != null && interfaces.length > 0) {
            this.stringBuilder.append(" implements ");
            for (int i = 0; i < interfaces.length; ++i) {
                this.appendDescriptor(0, interfaces[i]);
                if (i != interfaces.length - 1) {
                    this.stringBuilder.append(' ');
                }
            }
        }
        this.stringBuilder.append(" {\n\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitSource(final String file, final String debug) {
        this.stringBuilder.setLength();
        if (file != null) {
            this.stringBuilder.append(this.tab).append("// compiled from: ").append(file).append('\n');
        }
        if (debug != null) {
            this.stringBuilder.append(this.tab).append("// debug info: ").append(debug).append('\n');
        }
        if (this.stringBuilder.length() > 0) {
            this.text.add(this.stringBuilder.toString());
        }
    }
    
    @Override
    public Printer visitModule(final String name, final int access, final String version) {
        this.stringBuilder.setLength();
        if ((access & 0x20) != 0x0) {
            this.stringBuilder.append("open ");
        }
        this.stringBuilder.append("module ").append(name).append(" { ").append((version == null) ? "" : ("// " + version)).append("\n\n");
        this.text.add(this.stringBuilder.toString());
        return this.addNewTextifier(null);
    }
    
    @Override
    public void visitNestHost(final String nestHost) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab).append("NESTHOST ");
        this.appendDescriptor(0, nestHost);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitOuterClass(final String owner, final String name, final String descriptor) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab).append("OUTERCLASS ");
        this.appendDescriptor(0, owner);
        this.stringBuilder.append(' ');
        if (name != null) {
            this.stringBuilder.append(name).append(' ');
        }
        this.appendDescriptor(3, descriptor);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public Textifier visitClassAnnotation(final String descriptor, final boolean visible) {
        this.text.add("\n");
        return this.visitAnnotation(descriptor, visible);
    }
    
    @Override
    public Printer visitClassTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        this.text.add("\n");
        return this.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }
    
    @Override
    public void visitClassAttribute(final Attribute attribute) {
        this.text.add("\n");
        this.visitAttribute(attribute);
    }
    
    @Override
    public void visitNestMember(final String nestMember) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab).append("NESTMEMBER ");
        this.appendDescriptor(0, nestMember);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitPermittedSubtypeExperimental(final String permittedSubtype) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab).append("PERMITTEDSUBTYPE ");
        this.appendDescriptor(0, permittedSubtype);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitInnerClass(final String name, final String outerName, final String innerName, final int access) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab);
        this.appendRawAccess(access & 0xFFFFFFDF);
        this.stringBuilder.append(this.tab);
        this.appendAccess(access);
        this.stringBuilder.append("INNERCLASS ");
        this.appendDescriptor(0, name);
        this.stringBuilder.append(' ');
        this.appendDescriptor(0, outerName);
        this.stringBuilder.append(' ');
        this.appendDescriptor(0, innerName);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public Printer visitRecordComponentExperimental(final int access, final String name, final String descriptor, final String signature) {
        this.stringBuilder.setLength();
        this.stringBuilder.append('\n');
        if ((access & 0x20000) != 0x0) {
            this.stringBuilder.append(this.tab).append("// DEPRECATED\n");
        }
        this.stringBuilder.append(this.tab);
        this.appendRawAccess(access);
        if (signature != null) {
            this.stringBuilder.append(this.tab);
            this.appendDescriptor(2, signature);
            this.stringBuilder.append(this.tab);
            this.appendJavaDeclaration(name, signature);
        }
        this.stringBuilder.append(this.tab);
        this.appendAccess(access);
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append(' ').append(name);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
        return this.addNewTextifier(null);
    }
    
    @Override
    public Textifier visitField(final int access, final String name, final String descriptor, final String signature, final Object value) {
        this.stringBuilder.setLength();
        this.stringBuilder.append('\n');
        if ((access & 0x20000) != 0x0) {
            this.stringBuilder.append(this.tab).append("// DEPRECATED\n");
        }
        this.stringBuilder.append(this.tab);
        this.appendRawAccess(access);
        if (signature != null) {
            this.stringBuilder.append(this.tab);
            this.appendDescriptor(2, signature);
            this.stringBuilder.append(this.tab);
            this.appendJavaDeclaration(name, signature);
        }
        this.stringBuilder.append(this.tab);
        this.appendAccess(access);
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append(' ').append(name);
        if (value != null) {
            this.stringBuilder.append(" = ");
            if (value instanceof String) {
                this.stringBuilder.append('\"').append(value).append('\"');
            }
            else {
                this.stringBuilder.append(value);
            }
        }
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
        return this.addNewTextifier(null);
    }
    
    @Override
    public Textifier visitMethod(final int access, final String name, final String descriptor, final String signature, final String[] exceptions) {
        this.stringBuilder.setLength();
        this.stringBuilder.append('\n');
        if ((access & 0x20000) != 0x0) {
            this.stringBuilder.append(this.tab).append("// DEPRECATED\n");
        }
        this.stringBuilder.append(this.tab);
        this.appendRawAccess(access);
        if (signature != null) {
            this.stringBuilder.append(this.tab);
            this.appendDescriptor(4, signature);
            this.stringBuilder.append(this.tab);
            this.appendJavaDeclaration(name, signature);
        }
        this.stringBuilder.append(this.tab);
        this.appendAccess(access & 0xFFFFFF3F);
        if ((access & 0x100) != 0x0) {
            this.stringBuilder.append("native ");
        }
        if ((access & 0x80) != 0x0) {
            this.stringBuilder.append("varargs ");
        }
        if ((access & 0x40) != 0x0) {
            this.stringBuilder.append("bridge ");
        }
        if ((this.access & 0x200) != 0x0 && (access & 0x408) == 0x0) {
            this.stringBuilder.append("default ");
        }
        this.stringBuilder.append(name);
        this.appendDescriptor(3, descriptor);
        if (exceptions != null && exceptions.length > 0) {
            this.stringBuilder.append(" throws ");
            for (final String exception : exceptions) {
                this.appendDescriptor(0, exception);
                this.stringBuilder.append(' ');
            }
        }
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
        return this.addNewTextifier(null);
    }
    
    @Override
    public void visitClassEnd() {
        this.text.add("}\n");
    }
    
    @Override
    public void visitMainClass(final String mainClass) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("  // main class ").append(mainClass).append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitPackage(final String packaze) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("  // package ").append(packaze).append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitRequire(final String require, final int access, final String version) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab).append("requires ");
        if ((access & 0x20) != 0x0) {
            this.stringBuilder.append("transitive ");
        }
        if ((access & 0x40) != 0x0) {
            this.stringBuilder.append("static ");
        }
        this.stringBuilder.append(require).append(';');
        this.appendRawAccess(access);
        if (version != null) {
            this.stringBuilder.append("  // version ").append(version).append('\n');
        }
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitExport(final String packaze, final int access, final String... modules) {
        this.visitExportOrOpen("exports ", packaze, access, modules);
    }
    
    @Override
    public void visitOpen(final String packaze, final int access, final String... modules) {
        this.visitExportOrOpen("opens ", packaze, access, modules);
    }
    
    private void visitExportOrOpen(final String method, final String packaze, final int access, final String... modules) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab).append(method);
        this.stringBuilder.append(packaze);
        if (modules != null && modules.length > 0) {
            this.stringBuilder.append(" to");
        }
        else {
            this.stringBuilder.append(';');
        }
        this.appendRawAccess(access);
        if (modules != null && modules.length > 0) {
            for (int i = 0; i < modules.length; ++i) {
                this.stringBuilder.append(this.tab2).append(modules[i]);
                this.stringBuilder.append((i != modules.length - 1) ? ",\n" : ";\n");
            }
        }
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitUse(final String use) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab).append("uses ");
        this.appendDescriptor(0, use);
        this.stringBuilder.append(";\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitProvide(final String provide, final String... providers) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab).append("provides ");
        this.appendDescriptor(0, provide);
        this.stringBuilder.append(" with\n");
        for (int i = 0; i < providers.length; ++i) {
            this.stringBuilder.append(this.tab2);
            this.appendDescriptor(0, providers[i]);
            this.stringBuilder.append((i != providers.length - 1) ? ",\n" : ";\n");
        }
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitModuleEnd() {
    }
    
    @Override
    public void visit(final String name, final Object value) {
        this.visitAnnotationValue(name);
        if (value instanceof String) {
            this.visitString((String)value);
        }
        else if (value instanceof Type) {
            this.visitType((Type)value);
        }
        else if (value instanceof Byte) {
            this.visitByte((byte)value);
        }
        else if (value instanceof Boolean) {
            this.visitBoolean((boolean)value);
        }
        else if (value instanceof Short) {
            this.visitShort((short)value);
        }
        else if (value instanceof Character) {
            this.visitChar((char)value);
        }
        else if (value instanceof Integer) {
            this.visitInt((int)value);
        }
        else if (value instanceof Float) {
            this.visitFloat((float)value);
        }
        else if (value instanceof Long) {
            this.visitLong((long)value);
        }
        else if (value instanceof Double) {
            this.visitDouble((double)value);
        }
        else if (value.getClass().isArray()) {
            this.stringBuilder.append('{');
            if (value instanceof byte[]) {
                final byte[] byteArray = (byte[])value;
                for (int i = 0; i < byteArray.length; ++i) {
                    this.maybeAppendComma(i);
                    this.visitByte(byteArray[i]);
                }
            }
            else if (value instanceof boolean[]) {
                final boolean[] booleanArray = (boolean[])value;
                for (int i = 0; i < booleanArray.length; ++i) {
                    this.maybeAppendComma(i);
                    this.visitBoolean(booleanArray[i]);
                }
            }
            else if (value instanceof short[]) {
                final short[] shortArray = (short[])value;
                for (int i = 0; i < shortArray.length; ++i) {
                    this.maybeAppendComma(i);
                    this.visitShort(shortArray[i]);
                }
            }
            else if (value instanceof char[]) {
                final char[] charArray = (char[])value;
                for (int i = 0; i < charArray.length; ++i) {
                    this.maybeAppendComma(i);
                    this.visitChar(charArray[i]);
                }
            }
            else if (value instanceof int[]) {
                final int[] intArray = (int[])value;
                for (int i = 0; i < intArray.length; ++i) {
                    this.maybeAppendComma(i);
                    this.visitInt(intArray[i]);
                }
            }
            else if (value instanceof long[]) {
                final long[] longArray = (long[])value;
                for (int i = 0; i < longArray.length; ++i) {
                    this.maybeAppendComma(i);
                    this.visitLong(longArray[i]);
                }
            }
            else if (value instanceof float[]) {
                final float[] floatArray = (float[])value;
                for (int i = 0; i < floatArray.length; ++i) {
                    this.maybeAppendComma(i);
                    this.visitFloat(floatArray[i]);
                }
            }
            else if (value instanceof double[]) {
                final double[] doubleArray = (double[])value;
                for (int i = 0; i < doubleArray.length; ++i) {
                    this.maybeAppendComma(i);
                    this.visitDouble(doubleArray[i]);
                }
            }
            this.stringBuilder.append('}');
        }
        this.text.add(this.stringBuilder.toString());
    }
    
    private void visitInt(final int value) {
        this.stringBuilder.append(value);
    }
    
    private void visitLong(final long value) {
        this.stringBuilder.append(value).append('L');
    }
    
    private void visitFloat(final float value) {
        this.stringBuilder.append(value).append('F');
    }
    
    private void visitDouble(final double value) {
        this.stringBuilder.append(value).append('D');
    }
    
    private void visitChar(final char value) {
        this.stringBuilder.append("(char)").append((int)value);
    }
    
    private void visitShort(final short value) {
        this.stringBuilder.append("(short)").append(value);
    }
    
    private void visitByte(final byte value) {
        this.stringBuilder.append("(byte)").append(value);
    }
    
    private void visitBoolean(final boolean value) {
        this.stringBuilder.append(value);
    }
    
    private void visitString(final String value) {
        Printer.appendString(this.stringBuilder, value);
    }
    
    private void visitType(final Type value) {
        this.stringBuilder.append(value.getClassName()).append(".class");
    }
    
    @Override
    public void visitEnum(final String name, final String descriptor, final String value) {
        this.visitAnnotationValue(name);
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append('.').append(value);
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public Textifier visitAnnotation(final String name, final String descriptor) {
        this.visitAnnotationValue(name);
        this.stringBuilder.append('@');
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append('(');
        this.text.add(this.stringBuilder.toString());
        return this.addNewTextifier(")");
    }
    
    @Override
    public Textifier visitArray(final String name) {
        this.visitAnnotationValue(name);
        this.stringBuilder.append('{');
        this.text.add(this.stringBuilder.toString());
        return this.addNewTextifier("}");
    }
    
    @Override
    public void visitAnnotationEnd() {
    }
    
    private void visitAnnotationValue(final String name) {
        this.stringBuilder.setLength();
        this.maybeAppendComma(this.numAnnotationValues++);
        if (name != null) {
            this.stringBuilder.append(name).append('=');
        }
    }
    
    @Override
    public Textifier visitRecordComponentAnnotationExperimental(final String descriptor, final boolean visible) {
        return this.visitAnnotation(descriptor, visible);
    }
    
    @Override
    public Printer visitRecordComponentTypeAnnotationExperimental(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        return this.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }
    
    @Override
    public void visitRecordComponentAttributeExperimental(final Attribute attribute) {
        this.visitAttribute(attribute);
    }
    
    @Override
    public void visitRecordComponentEndExperimental() {
    }
    
    @Override
    public Textifier visitFieldAnnotation(final String descriptor, final boolean visible) {
        return this.visitAnnotation(descriptor, visible);
    }
    
    @Override
    public Printer visitFieldTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        return this.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }
    
    @Override
    public void visitFieldAttribute(final Attribute attribute) {
        this.visitAttribute(attribute);
    }
    
    @Override
    public void visitFieldEnd() {
    }
    
    @Override
    public void visitParameter(final String name, final int access) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("// parameter ");
        this.appendAccess(access);
        this.stringBuilder.append(' ').append((name == null) ? "<no name>" : name).append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public Textifier visitAnnotationDefault() {
        this.text.add(this.tab2 + "default=");
        return this.addNewTextifier("\n");
    }
    
    @Override
    public Textifier visitMethodAnnotation(final String descriptor, final boolean visible) {
        return this.visitAnnotation(descriptor, visible);
    }
    
    @Override
    public Printer visitMethodTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        return this.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }
    
    @Override
    public Textifier visitAnnotableParameterCount(final int parameterCount, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("// annotable parameter count: ");
        this.stringBuilder.append(parameterCount);
        this.stringBuilder.append(visible ? " (visible)\n" : " (invisible)\n");
        this.text.add(this.stringBuilder.toString());
        return this;
    }
    
    @Override
    public Textifier visitParameterAnnotation(final int parameter, final String descriptor, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append('@');
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append('(');
        this.text.add(this.stringBuilder.toString());
        this.stringBuilder.setLength();
        this.stringBuilder.append(visible ? ") // parameter " : ") // invisible, parameter ").append(parameter).append('\n');
        return this.addNewTextifier(this.stringBuilder.toString());
    }
    
    @Override
    public void visitMethodAttribute(final Attribute attribute) {
        this.visitAttribute(attribute);
    }
    
    @Override
    public void visitCode() {
    }
    
    @Override
    public void visitFrame(final int type, final int numLocal, final Object[] local, final int numStack, final Object[] stack) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.ltab);
        this.stringBuilder.append("FRAME ");
        switch (type) {
            case -1:
            case 0: {
                this.stringBuilder.append("FULL [");
                this.appendFrameTypes(numLocal, local);
                this.stringBuilder.append("] [");
                this.appendFrameTypes(numStack, stack);
                this.stringBuilder.append(']');
                break;
            }
            case 1: {
                this.stringBuilder.append("APPEND [");
                this.appendFrameTypes(numLocal, local);
                this.stringBuilder.append(']');
                break;
            }
            case 2: {
                this.stringBuilder.append("CHOP ").append(numLocal);
                break;
            }
            case 3: {
                this.stringBuilder.append("SAME");
                break;
            }
            case 4: {
                this.stringBuilder.append("SAME1 ");
                this.appendFrameTypes(1, stack);
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitInsn(final int opcode) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append(Textifier.OPCODES[opcode]).append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitIntInsn(final int opcode, final int operand) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append(Textifier.OPCODES[opcode]).append(' ').append((opcode == 188) ? Textifier.TYPES[operand] : Integer.toString(operand)).append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitVarInsn(final int opcode, final int var) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append(Textifier.OPCODES[opcode]).append(' ').append(var).append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitTypeInsn(final int opcode, final String type) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append(Textifier.OPCODES[opcode]).append(' ');
        this.appendDescriptor(0, type);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitFieldInsn(final int opcode, final String owner, final String name, final String descriptor) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append(Textifier.OPCODES[opcode]).append(' ');
        this.appendDescriptor(0, owner);
        this.stringBuilder.append('.').append(name).append(" : ");
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitMethodInsn(final int opcode, final String owner, final String name, final String descriptor, final boolean isInterface) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append(Textifier.OPCODES[opcode]).append(' ');
        this.appendDescriptor(0, owner);
        this.stringBuilder.append('.').append(name).append(' ');
        this.appendDescriptor(3, descriptor);
        if (isInterface) {
            this.stringBuilder.append(" (itf)");
        }
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitInvokeDynamicInsn(final String name, final String descriptor, final Handle bootstrapMethodHandle, final Object... bootstrapMethodArguments) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("INVOKEDYNAMIC").append(' ');
        this.stringBuilder.append(name);
        this.appendDescriptor(3, descriptor);
        this.stringBuilder.append(" [");
        this.stringBuilder.append('\n');
        this.stringBuilder.append(this.tab3);
        this.appendHandle(bootstrapMethodHandle);
        this.stringBuilder.append('\n');
        this.stringBuilder.append(this.tab3).append("// arguments:");
        if (bootstrapMethodArguments.length == 0) {
            this.stringBuilder.append(" none");
        }
        else {
            this.stringBuilder.append('\n');
            for (final Object value : bootstrapMethodArguments) {
                this.stringBuilder.append(this.tab3);
                if (value instanceof String) {
                    Printer.appendString(this.stringBuilder, (String)value);
                }
                else if (value instanceof Type) {
                    final Type type = (Type)value;
                    if (type.getSort() == 11) {
                        this.appendDescriptor(3, type.getDescriptor());
                    }
                    else {
                        this.visitType(type);
                    }
                }
                else if (value instanceof Handle) {
                    this.appendHandle((Handle)value);
                }
                else {
                    this.stringBuilder.append(value);
                }
                this.stringBuilder.append(", \n");
            }
            this.stringBuilder.setLength();
        }
        this.stringBuilder.append('\n');
        this.stringBuilder.append(this.tab2).append("]\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitJumpInsn(final int opcode, final Label label) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append(Textifier.OPCODES[opcode]).append(' ');
        this.appendLabel(label);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitLabel(final Label label) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.ltab);
        this.appendLabel(label);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitLdcInsn(final Object value) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("LDC ");
        if (value instanceof String) {
            Printer.appendString(this.stringBuilder, (String)value);
        }
        else if (value instanceof Type) {
            this.stringBuilder.append(((Type)value).getDescriptor()).append(".class");
        }
        else {
            this.stringBuilder.append(value);
        }
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitIincInsn(final int var, final int increment) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("IINC ").append(var).append(' ').append(increment).append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitTableSwitchInsn(final int min, final int max, final Label dflt, final Label... labels) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("TABLESWITCH\n");
        for (int i = 0; i < labels.length; ++i) {
            this.stringBuilder.append(this.tab3).append(min + i).append(": ");
            this.appendLabel(labels[i]);
            this.stringBuilder.append('\n');
        }
        this.stringBuilder.append(this.tab3).append("default: ");
        this.appendLabel(dflt);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitLookupSwitchInsn(final Label dflt, final int[] keys, final Label[] labels) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("LOOKUPSWITCH\n");
        for (int i = 0; i < labels.length; ++i) {
            this.stringBuilder.append(this.tab3).append(keys[i]).append(": ");
            this.appendLabel(labels[i]);
            this.stringBuilder.append('\n');
        }
        this.stringBuilder.append(this.tab3).append("default: ");
        this.appendLabel(dflt);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitMultiANewArrayInsn(final String descriptor, final int numDimensions) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("MULTIANEWARRAY ");
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append(' ').append(numDimensions).append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public Printer visitInsnAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        return this.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }
    
    @Override
    public void visitTryCatchBlock(final Label start, final Label end, final Label handler, final String type) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("TRYCATCHBLOCK ");
        this.appendLabel(start);
        this.stringBuilder.append(' ');
        this.appendLabel(end);
        this.stringBuilder.append(' ');
        this.appendLabel(handler);
        this.stringBuilder.append(' ');
        this.appendDescriptor(0, type);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public Printer visitTryCatchAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("TRYCATCHBLOCK @");
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append('(');
        this.text.add(this.stringBuilder.toString());
        this.stringBuilder.setLength();
        this.stringBuilder.append(") : ");
        this.appendTypeReference(typeRef);
        this.stringBuilder.append(", ").append(typePath);
        this.stringBuilder.append(visible ? "\n" : " // invisible\n");
        return this.addNewTextifier(this.stringBuilder.toString());
    }
    
    @Override
    public void visitLocalVariable(final String name, final String descriptor, final String signature, final Label start, final Label end, final int index) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("LOCALVARIABLE ").append(name).append(' ');
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append(' ');
        this.appendLabel(start);
        this.stringBuilder.append(' ');
        this.appendLabel(end);
        this.stringBuilder.append(' ').append(index).append('\n');
        if (signature != null) {
            this.stringBuilder.append(this.tab2);
            this.appendDescriptor(2, signature);
            this.stringBuilder.append(this.tab2);
            this.appendJavaDeclaration(name, signature);
        }
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public Printer visitLocalVariableAnnotation(final int typeRef, final TypePath typePath, final Label[] start, final Label[] end, final int[] index, final String descriptor, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("LOCALVARIABLE @");
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append('(');
        this.text.add(this.stringBuilder.toString());
        this.stringBuilder.setLength();
        this.stringBuilder.append(") : ");
        this.appendTypeReference(typeRef);
        this.stringBuilder.append(", ").append(typePath);
        for (int i = 0; i < start.length; ++i) {
            this.stringBuilder.append(" [ ");
            this.appendLabel(start[i]);
            this.stringBuilder.append(" - ");
            this.appendLabel(end[i]);
            this.stringBuilder.append(" - ").append(index[i]).append(" ]");
        }
        this.stringBuilder.append(visible ? "\n" : " // invisible\n");
        return this.addNewTextifier(this.stringBuilder.toString());
    }
    
    @Override
    public void visitLineNumber(final int line, final Label start) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("LINENUMBER ").append(line).append(' ');
        this.appendLabel(start);
        this.stringBuilder.append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitMaxs(final int maxStack, final int maxLocals) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("MAXSTACK = ").append(maxStack).append('\n');
        this.text.add(this.stringBuilder.toString());
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab2).append("MAXLOCALS = ").append(maxLocals).append('\n');
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitMethodEnd() {
    }
    
    public Textifier visitAnnotation(final String descriptor, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab).append('@');
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append('(');
        this.text.add(this.stringBuilder.toString());
        return this.addNewTextifier(visible ? ")\n" : ") // invisible\n");
    }
    
    public Textifier visitTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab).append('@');
        this.appendDescriptor(1, descriptor);
        this.stringBuilder.append('(');
        this.text.add(this.stringBuilder.toString());
        this.stringBuilder.setLength();
        this.stringBuilder.append(") : ");
        this.appendTypeReference(typeRef);
        this.stringBuilder.append(", ").append(typePath);
        this.stringBuilder.append(visible ? "\n" : " // invisible\n");
        return this.addNewTextifier(this.stringBuilder.toString());
    }
    
    public void visitAttribute(final Attribute attribute) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.tab).append("ATTRIBUTE ");
        this.appendDescriptor(-1, attribute.type);
        if (attribute instanceof TextifierSupport) {
            if (this.labelNames == null) {
                this.labelNames = new HashMap<Label, String>();
            }
            ((TextifierSupport)attribute).textify(this.stringBuilder, this.labelNames);
        }
        else {
            this.stringBuilder.append(" : unknown\n");
        }
        this.text.add(this.stringBuilder.toString());
    }
    
    private void appendAccess(final int accessFlags) {
        if ((accessFlags & 0x1) != 0x0) {
            this.stringBuilder.append("public ");
        }
        if ((accessFlags & 0x2) != 0x0) {
            this.stringBuilder.append("private ");
        }
        if ((accessFlags & 0x4) != 0x0) {
            this.stringBuilder.append("protected ");
        }
        if ((accessFlags & 0x10) != 0x0) {
            this.stringBuilder.append("final ");
        }
        if ((accessFlags & 0x8) != 0x0) {
            this.stringBuilder.append("static ");
        }
        if ((accessFlags & 0x20) != 0x0) {
            this.stringBuilder.append("synchronized ");
        }
        if ((accessFlags & 0x40) != 0x0) {
            this.stringBuilder.append("volatile ");
        }
        if ((accessFlags & 0x80) != 0x0) {
            this.stringBuilder.append("transient ");
        }
        if ((accessFlags & 0x400) != 0x0) {
            this.stringBuilder.append("abstract ");
        }
        if ((accessFlags & 0x800) != 0x0) {
            this.stringBuilder.append("strictfp ");
        }
        if ((accessFlags & 0x1000) != 0x0) {
            this.stringBuilder.append("synthetic ");
        }
        if ((accessFlags & 0x8000) != 0x0) {
            this.stringBuilder.append("mandated ");
        }
        if ((accessFlags & 0x4000) != 0x0) {
            this.stringBuilder.append("enum ");
        }
    }
    
    private void appendRawAccess(final int accessFlags) {
        this.stringBuilder.append("// access flags 0x").append(Integer.toHexString(accessFlags).toUpperCase()).append('\n');
    }
    
    protected void appendDescriptor(final int type, final String value) {
        if (type == 5 || type == 2 || type == 4) {
            if (value != null) {
                this.stringBuilder.append("// signature ").append(value).append('\n');
            }
        }
        else {
            this.stringBuilder.append(value);
        }
    }
    
    private void appendJavaDeclaration(final String name, final String signature) {
        final TraceSignatureVisitor traceSignatureVisitor = new TraceSignatureVisitor(this.access);
        new SignatureReader(signature).accept(traceSignatureVisitor);
        this.stringBuilder.append("// declaration: ");
        if (traceSignatureVisitor.getReturnType() != null) {
            this.stringBuilder.append(traceSignatureVisitor.getReturnType());
            this.stringBuilder.append(' ');
        }
        this.stringBuilder.append(name);
        this.stringBuilder.append(traceSignatureVisitor.getDeclaration());
        if (traceSignatureVisitor.getExceptions() != null) {
            this.stringBuilder.append(" throws ").append(traceSignatureVisitor.getExceptions());
        }
        this.stringBuilder.append('\n');
    }
    
    protected void appendLabel(final Label label) {
        if (this.labelNames == null) {
            this.labelNames = new HashMap<Label, String>();
        }
        String name = this.labelNames.get(label);
        if (name == null) {
            name = "L" + this.labelNames.size();
            this.labelNames.put(label, name);
        }
        this.stringBuilder.append(name);
    }
    
    protected void appendHandle(final Handle handle) {
        final int tag = handle.getTag();
        this.stringBuilder.append("// handle kind 0x").append(Integer.toHexString(tag)).append(" : ");
        boolean isMethodHandle = false;
        switch (tag) {
            case 1: {
                this.stringBuilder.append("GETFIELD");
                break;
            }
            case 2: {
                this.stringBuilder.append("GETSTATIC");
                break;
            }
            case 3: {
                this.stringBuilder.append("PUTFIELD");
                break;
            }
            case 4: {
                this.stringBuilder.append("PUTSTATIC");
                break;
            }
            case 9: {
                this.stringBuilder.append("INVOKEINTERFACE");
                isMethodHandle = true;
                break;
            }
            case 7: {
                this.stringBuilder.append("INVOKESPECIAL");
                isMethodHandle = true;
                break;
            }
            case 6: {
                this.stringBuilder.append("INVOKESTATIC");
                isMethodHandle = true;
                break;
            }
            case 5: {
                this.stringBuilder.append("INVOKEVIRTUAL");
                isMethodHandle = true;
                break;
            }
            case 8: {
                this.stringBuilder.append("NEWINVOKESPECIAL");
                isMethodHandle = true;
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
        this.stringBuilder.append('\n');
        this.stringBuilder.append(this.tab3);
        this.appendDescriptor(0, handle.getOwner());
        this.stringBuilder.append('.');
        this.stringBuilder.append(handle.getName());
        if (!isMethodHandle) {
            this.stringBuilder.append('(');
        }
        this.appendDescriptor(9, handle.getDesc());
        if (!isMethodHandle) {
            this.stringBuilder.append(')');
        }
        if (handle.isInterface()) {
            this.stringBuilder.append(" itf");
        }
    }
    
    private void maybeAppendComma(final int numValues) {
        if (numValues > 0) {
            this.stringBuilder.append(", ");
        }
    }
    
    private void appendTypeReference(final int typeRef) {
        final TypeReference typeReference = new TypeReference(typeRef);
        switch (typeReference.getSort()) {
            case 0: {
                this.stringBuilder.append("CLASS_TYPE_PARAMETER ").append(typeReference.getTypeParameterIndex());
                break;
            }
            case 1: {
                this.stringBuilder.append("METHOD_TYPE_PARAMETER ").append(typeReference.getTypeParameterIndex());
                break;
            }
            case 16: {
                this.stringBuilder.append("CLASS_EXTENDS ").append(typeReference.getSuperTypeIndex());
                break;
            }
            case 17: {
                this.stringBuilder.append("CLASS_TYPE_PARAMETER_BOUND ").append(typeReference.getTypeParameterIndex()).append(", ").append(typeReference.getTypeParameterBoundIndex());
                break;
            }
            case 18: {
                this.stringBuilder.append("METHOD_TYPE_PARAMETER_BOUND ").append(typeReference.getTypeParameterIndex()).append(", ").append(typeReference.getTypeParameterBoundIndex());
                break;
            }
            case 19: {
                this.stringBuilder.append("FIELD");
                break;
            }
            case 20: {
                this.stringBuilder.append("METHOD_RETURN");
                break;
            }
            case 21: {
                this.stringBuilder.append("METHOD_RECEIVER");
                break;
            }
            case 22: {
                this.stringBuilder.append("METHOD_FORMAL_PARAMETER ").append(typeReference.getFormalParameterIndex());
                break;
            }
            case 23: {
                this.stringBuilder.append("THROWS ").append(typeReference.getExceptionIndex());
                break;
            }
            case 64: {
                this.stringBuilder.append("LOCAL_VARIABLE");
                break;
            }
            case 65: {
                this.stringBuilder.append("RESOURCE_VARIABLE");
                break;
            }
            case 66: {
                this.stringBuilder.append("EXCEPTION_PARAMETER ").append(typeReference.getTryCatchBlockIndex());
                break;
            }
            case 67: {
                this.stringBuilder.append("INSTANCEOF");
                break;
            }
            case 68: {
                this.stringBuilder.append("NEW");
                break;
            }
            case 69: {
                this.stringBuilder.append("CONSTRUCTOR_REFERENCE");
                break;
            }
            case 70: {
                this.stringBuilder.append("METHOD_REFERENCE");
                break;
            }
            case 71: {
                this.stringBuilder.append("CAST ").append(typeReference.getTypeArgumentIndex());
                break;
            }
            case 72: {
                this.stringBuilder.append("CONSTRUCTOR_INVOCATION_TYPE_ARGUMENT ").append(typeReference.getTypeArgumentIndex());
                break;
            }
            case 73: {
                this.stringBuilder.append("METHOD_INVOCATION_TYPE_ARGUMENT ").append(typeReference.getTypeArgumentIndex());
                break;
            }
            case 74: {
                this.stringBuilder.append("CONSTRUCTOR_REFERENCE_TYPE_ARGUMENT ").append(typeReference.getTypeArgumentIndex());
                break;
            }
            case 75: {
                this.stringBuilder.append("METHOD_REFERENCE_TYPE_ARGUMENT ").append(typeReference.getTypeArgumentIndex());
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    private void appendFrameTypes(final int numTypes, final Object[] frameTypes) {
        for (int i = 0; i < numTypes; ++i) {
            if (i > 0) {
                this.stringBuilder.append(' ');
            }
            if (frameTypes[i] instanceof String) {
                final String descriptor = (String)frameTypes[i];
                if (descriptor.charAt(0) == '[') {
                    this.appendDescriptor(1, descriptor);
                }
                else {
                    this.appendDescriptor(0, descriptor);
                }
            }
            else if (frameTypes[i] instanceof Integer) {
                this.stringBuilder.append(Textifier.FRAME_TYPES.get((int)frameTypes[i]));
            }
            else {
                this.appendLabel((Label)frameTypes[i]);
            }
        }
    }
    
    private Textifier addNewTextifier(final String endText) {
        final Textifier textifier = this.createTextifier();
        this.text.add(textifier.getText());
        if (endText != null) {
            this.text.add(endText);
        }
        return textifier;
    }
    
    protected Textifier createTextifier() {
        return new Textifier(this.api);
    }
    
    static {
        FRAME_TYPES = Collections.unmodifiableList((List<? extends String>)Arrays.asList("T", "I", "F", "D", "J", "N", "U"));
    }
}
