// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import java.util.Collections;
import java.util.Arrays;
import com.extendedclip.deluxemenus.libs.asm.ConstantDynamic;
import com.extendedclip.deluxemenus.libs.asm.Type;
import com.extendedclip.deluxemenus.libs.asm.Handle;
import java.util.HashMap;
import com.extendedclip.deluxemenus.libs.asm.Attribute;
import com.extendedclip.deluxemenus.libs.asm.TypePath;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import com.extendedclip.deluxemenus.libs.asm.Label;
import java.util.Map;
import java.util.List;

public class ASMifier extends Printer
{
    private static final String USAGE = "Prints the ASM code to generate the given class.\nUsage: ASMifier [-debug] <fully qualified class name or class file name>";
    private static final int ACCESS_CLASS = 262144;
    private static final int ACCESS_FIELD = 524288;
    private static final int ACCESS_INNER = 1048576;
    private static final int ACCESS_MODULE = 2097152;
    private static final String ANNOTATION_VISITOR = "annotationVisitor";
    private static final String ANNOTATION_VISITOR0 = "annotationVisitor0 = ";
    private static final String COMMA = "\", \"";
    private static final String END_ARRAY = " });\n";
    private static final String END_PARAMETERS = ");\n\n";
    private static final String NEW_OBJECT_ARRAY = ", new Object[] {";
    private static final String VISIT_END = ".visitEnd();\n";
    private static final List<String> FRAME_TYPES;
    private static final Map<Integer, String> CLASS_VERSIONS;
    protected final String name;
    protected final int id;
    protected Map<Label, String> labelNames;
    
    public ASMifier() {
        this(458752, "classWriter", 0);
        if (this.getClass() != ASMifier.class) {
            throw new IllegalStateException();
        }
    }
    
    protected ASMifier(final int api, final String visitorVariableName, final int annotationVisitorId) {
        super(api);
        this.name = visitorVariableName;
        this.id = annotationVisitorId;
    }
    
    public static void main(final String[] args) throws IOException {
        main(args, new PrintWriter(System.out, true), new PrintWriter(System.err, true));
    }
    
    static void main(final String[] args, final PrintWriter output, final PrintWriter logger) throws IOException {
        Printer.main(args, "Prints the ASM code to generate the given class.\nUsage: ASMifier [-debug] <fully qualified class name or class file name>", new ASMifier(), output, logger);
    }
    
    @Override
    public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
        String simpleName;
        if (name == null) {
            simpleName = "module-info";
        }
        else {
            final int lastSlashIndex = name.lastIndexOf(47);
            if (lastSlashIndex == -1) {
                simpleName = name;
            }
            else {
                this.text.add("package asm." + name.substring(0, lastSlashIndex).replace('/', '.') + ";\n");
                simpleName = name.substring(lastSlashIndex + 1).replaceAll("[-\\(\\)]", "_");
            }
        }
        this.text.add("import org.objectweb.asm.AnnotationVisitor;\n");
        this.text.add("import org.objectweb.asm.Attribute;\n");
        this.text.add("import org.objectweb.asm.ClassReader;\n");
        this.text.add("import org.objectweb.asm.ClassWriter;\n");
        this.text.add("import org.objectweb.asm.ConstantDynamic;\n");
        this.text.add("import org.objectweb.asm.FieldVisitor;\n");
        this.text.add("import org.objectweb.asm.Handle;\n");
        this.text.add("import org.objectweb.asm.Label;\n");
        this.text.add("import org.objectweb.asm.MethodVisitor;\n");
        this.text.add("import org.objectweb.asm.Opcodes;\n");
        this.text.add("import org.objectweb.asm.RecordComponentVisitor;\n");
        this.text.add("import org.objectweb.asm.Type;\n");
        this.text.add("import org.objectweb.asm.TypePath;\n");
        this.text.add("public class " + simpleName + "Dump implements Opcodes {\n\n");
        this.text.add("public static byte[] dump () throws Exception {\n\n");
        this.text.add("ClassWriter classWriter = new ClassWriter(0);\n");
        this.text.add("FieldVisitor fieldVisitor;\n");
        this.text.add("RecordComponentVisitor recordComponentVisitor;\n");
        this.text.add("MethodVisitor methodVisitor;\n");
        this.text.add("AnnotationVisitor annotationVisitor0;\n\n");
        this.stringBuilder.setLength();
        this.stringBuilder.append("classWriter.visit(");
        final String versionString = ASMifier.CLASS_VERSIONS.get(version);
        if (versionString != null) {
            this.stringBuilder.append(versionString);
        }
        else {
            this.stringBuilder.append(version);
        }
        this.stringBuilder.append(", ");
        this.appendAccessFlags(access | 0x40000);
        this.stringBuilder.append(", ");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(signature);
        this.stringBuilder.append(", ");
        this.appendConstant(superName);
        this.stringBuilder.append(", ");
        if (interfaces != null && interfaces.length > 0) {
            this.stringBuilder.append("new String[] {");
            for (int i = 0; i < interfaces.length; ++i) {
                this.stringBuilder.append((i == 0) ? " " : ", ");
                this.appendConstant(interfaces[i]);
            }
            this.stringBuilder.append(" }");
        }
        else {
            this.stringBuilder.append("null");
        }
        this.stringBuilder.append(");\n\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitSource(final String file, final String debug) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("classWriter.visitSource(");
        this.appendConstant(file);
        this.stringBuilder.append(", ");
        this.appendConstant(debug);
        this.stringBuilder.append(");\n\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public Printer visitModule(final String name, final int flags, final String version) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("ModuleVisitor moduleVisitor = classWriter.visitModule(");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendAccessFlags(flags | 0x200000);
        this.stringBuilder.append(", ");
        this.appendConstant(version);
        this.stringBuilder.append(");\n\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("moduleVisitor", 0);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    @Override
    public void visitNestHost(final String nestHost) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("classWriter.visitNestHost(");
        this.appendConstant(nestHost);
        this.stringBuilder.append(");\n\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitOuterClass(final String owner, final String name, final String descriptor) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("classWriter.visitOuterClass(");
        this.appendConstant(owner);
        this.stringBuilder.append(", ");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(");\n\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public ASMifier visitClassAnnotation(final String descriptor, final boolean visible) {
        return this.visitAnnotation(descriptor, visible);
    }
    
    @Override
    public ASMifier visitClassTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        return this.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }
    
    @Override
    public void visitClassAttribute(final Attribute attribute) {
        this.visitAttribute(attribute);
    }
    
    @Override
    public void visitNestMember(final String nestMember) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("classWriter.visitNestMember(");
        this.appendConstant(nestMember);
        this.stringBuilder.append(");\n\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitPermittedSubtypeExperimental(final String visitPermittedSubtype) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("classWriter.visitPermittedSubtypeExperimental(");
        this.appendConstant(visitPermittedSubtype);
        this.stringBuilder.append(");\n\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitInnerClass(final String name, final String outerName, final String innerName, final int access) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("classWriter.visitInnerClass(");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(outerName);
        this.stringBuilder.append(", ");
        this.appendConstant(innerName);
        this.stringBuilder.append(", ");
        this.appendAccessFlags(access | 0x100000);
        this.stringBuilder.append(");\n\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public ASMifier visitRecordComponentExperimental(final int access, final String name, final String descriptor, final String signature) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("{\n");
        this.stringBuilder.append("recordComponentVisitor = classWriter.visitRecordComponentExperimental(");
        this.appendAccessFlags(access | 0x80000);
        this.stringBuilder.append(", ");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ");
        this.appendConstant(signature);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("recordComponentVisitor", 0);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    @Override
    public ASMifier visitField(final int access, final String name, final String descriptor, final String signature, final Object value) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("{\n");
        this.stringBuilder.append("fieldVisitor = classWriter.visitField(");
        this.appendAccessFlags(access | 0x80000);
        this.stringBuilder.append(", ");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ");
        this.appendConstant(signature);
        this.stringBuilder.append(", ");
        this.appendConstant(value);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("fieldVisitor", 0);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    @Override
    public ASMifier visitMethod(final int access, final String name, final String descriptor, final String signature, final String[] exceptions) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("{\n");
        this.stringBuilder.append("methodVisitor = classWriter.visitMethod(");
        this.appendAccessFlags(access);
        this.stringBuilder.append(", ");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ");
        this.appendConstant(signature);
        this.stringBuilder.append(", ");
        if (exceptions != null && exceptions.length > 0) {
            this.stringBuilder.append("new String[] {");
            for (int i = 0; i < exceptions.length; ++i) {
                this.stringBuilder.append((i == 0) ? " " : ", ");
                this.appendConstant(exceptions[i]);
            }
            this.stringBuilder.append(" }");
        }
        else {
            this.stringBuilder.append("null");
        }
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("methodVisitor", 0);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    @Override
    public void visitClassEnd() {
        this.text.add("classWriter.visitEnd();\n\n");
        this.text.add("return classWriter.toByteArray();\n");
        this.text.add("}\n");
        this.text.add("}\n");
    }
    
    @Override
    public void visitMainClass(final String mainClass) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("moduleVisitor.visitMainClass(");
        this.appendConstant(mainClass);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitPackage(final String packaze) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("moduleVisitor.visitPackage(");
        this.appendConstant(packaze);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitRequire(final String module, final int access, final String version) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("moduleVisitor.visitRequire(");
        this.appendConstant(module);
        this.stringBuilder.append(", ");
        this.appendAccessFlags(access | 0x200000);
        this.stringBuilder.append(", ");
        this.appendConstant(version);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitExport(final String packaze, final int access, final String... modules) {
        this.visitExportOrOpen("moduleVisitor.visitExport(", packaze, access, modules);
    }
    
    @Override
    public void visitOpen(final String packaze, final int access, final String... modules) {
        this.visitExportOrOpen("moduleVisitor.visitOpen(", packaze, access, modules);
    }
    
    private void visitExportOrOpen(final String visitMethod, final String packaze, final int access, final String... modules) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(visitMethod);
        this.appendConstant(packaze);
        this.stringBuilder.append(", ");
        this.appendAccessFlags(access | 0x200000);
        if (modules != null && modules.length > 0) {
            this.stringBuilder.append(", new String[] {");
            for (int i = 0; i < modules.length; ++i) {
                this.stringBuilder.append((i == 0) ? " " : ", ");
                this.appendConstant(modules[i]);
            }
            this.stringBuilder.append(" }");
        }
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitUse(final String service) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("moduleVisitor.visitUse(");
        this.appendConstant(service);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitProvide(final String service, final String... providers) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("moduleVisitor.visitProvide(");
        this.appendConstant(service);
        this.stringBuilder.append(",  new String[] {");
        for (int i = 0; i < providers.length; ++i) {
            this.stringBuilder.append((i == 0) ? " " : ", ");
            this.appendConstant(providers[i]);
        }
        this.stringBuilder.append(" });\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitModuleEnd() {
        this.text.add("moduleVisitor.visitEnd();\n");
    }
    
    @Override
    public void visit(final String name, final Object value) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("annotationVisitor").append(this.id).append(".visit(");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(value);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitEnum(final String name, final String descriptor, final String value) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("annotationVisitor").append(this.id).append(".visitEnum(");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ");
        this.appendConstant(value);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public ASMifier visitAnnotation(final String name, final String descriptor) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("{\n").append("AnnotationVisitor annotationVisitor").append(this.id + 1).append(" = annotationVisitor");
        this.stringBuilder.append(this.id).append(".visitAnnotation(");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("annotationVisitor", this.id + 1);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    @Override
    public ASMifier visitArray(final String name) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("{\n");
        this.stringBuilder.append("AnnotationVisitor annotationVisitor").append(this.id + 1).append(" = annotationVisitor");
        this.stringBuilder.append(this.id).append(".visitArray(");
        this.appendConstant(name);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("annotationVisitor", this.id + 1);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    @Override
    public void visitAnnotationEnd() {
        this.stringBuilder.setLength();
        this.stringBuilder.append("annotationVisitor").append(this.id).append(".visitEnd();\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public ASMifier visitRecordComponentAnnotationExperimental(final String descriptor, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("{\n").append("annotationVisitor0 = ").append(this.name).append(".visitAnnotationExperimental(");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ").append(visible).append(");\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("annotationVisitor", 0);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    @Override
    public ASMifier visitRecordComponentTypeAnnotationExperimental(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        return this.visitTypeAnnotation("visitTypeAnnotationExperimental", typeRef, typePath, descriptor, visible);
    }
    
    @Override
    public void visitRecordComponentAttributeExperimental(final Attribute attribute) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("// ATTRIBUTE ").append(attribute.type).append('\n');
        if (attribute instanceof ASMifierSupport) {
            if (this.labelNames == null) {
                this.labelNames = new HashMap<Label, String>();
            }
            this.stringBuilder.append("{\n");
            ((ASMifierSupport)attribute).asmify(this.stringBuilder, "attribute", this.labelNames);
            this.stringBuilder.append(this.name).append(".visitAttributeExperimental(attribute);\n");
            this.stringBuilder.append("}\n");
        }
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitRecordComponentEndExperimental() {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitEndExperimental();\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public ASMifier visitFieldAnnotation(final String descriptor, final boolean visible) {
        return this.visitAnnotation(descriptor, visible);
    }
    
    @Override
    public ASMifier visitFieldTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        return this.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }
    
    @Override
    public void visitFieldAttribute(final Attribute attribute) {
        this.visitAttribute(attribute);
    }
    
    @Override
    public void visitFieldEnd() {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitEnd();\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitParameter(final String parameterName, final int access) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitParameter(");
        Printer.appendString(this.stringBuilder, parameterName);
        this.stringBuilder.append(", ");
        this.appendAccessFlags(access);
        this.text.add(this.stringBuilder.append(");\n").toString());
    }
    
    @Override
    public ASMifier visitAnnotationDefault() {
        this.stringBuilder.setLength();
        this.stringBuilder.append("{\n").append("annotationVisitor0 = ").append(this.name).append(".visitAnnotationDefault();\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("annotationVisitor", 0);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    @Override
    public ASMifier visitMethodAnnotation(final String descriptor, final boolean visible) {
        return this.visitAnnotation(descriptor, visible);
    }
    
    @Override
    public ASMifier visitMethodTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        return this.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }
    
    @Override
    public ASMifier visitAnnotableParameterCount(final int parameterCount, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitAnnotableParameterCount(").append(parameterCount).append(", ").append(visible).append(");\n");
        this.text.add(this.stringBuilder.toString());
        return this;
    }
    
    @Override
    public ASMifier visitParameterAnnotation(final int parameter, final String descriptor, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("{\n").append("annotationVisitor0 = ").append(this.name).append(".visitParameterAnnotation(").append(parameter).append(", ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ").append(visible).append(");\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("annotationVisitor", 0);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    @Override
    public void visitMethodAttribute(final Attribute attribute) {
        this.visitAttribute(attribute);
    }
    
    @Override
    public void visitCode() {
        this.text.add(this.name + ".visitCode();\n");
    }
    
    @Override
    public void visitFrame(final int type, final int numLocal, final Object[] local, final int numStack, final Object[] stack) {
        this.stringBuilder.setLength();
        switch (type) {
            case -1:
            case 0: {
                this.declareFrameTypes(numLocal, local);
                this.declareFrameTypes(numStack, stack);
                if (type == -1) {
                    this.stringBuilder.append(this.name).append(".visitFrame(Opcodes.F_NEW, ");
                }
                else {
                    this.stringBuilder.append(this.name).append(".visitFrame(Opcodes.F_FULL, ");
                }
                this.stringBuilder.append(numLocal).append(", new Object[] {");
                this.appendFrameTypes(numLocal, local);
                this.stringBuilder.append("}, ").append(numStack).append(", new Object[] {");
                this.appendFrameTypes(numStack, stack);
                this.stringBuilder.append('}');
                break;
            }
            case 1: {
                this.declareFrameTypes(numLocal, local);
                this.stringBuilder.append(this.name).append(".visitFrame(Opcodes.F_APPEND,").append(numLocal).append(", new Object[] {");
                this.appendFrameTypes(numLocal, local);
                this.stringBuilder.append("}, 0, null");
                break;
            }
            case 2: {
                this.stringBuilder.append(this.name).append(".visitFrame(Opcodes.F_CHOP,").append(numLocal).append(", null, 0, null");
                break;
            }
            case 3: {
                this.stringBuilder.append(this.name).append(".visitFrame(Opcodes.F_SAME, 0, null, 0, null");
                break;
            }
            case 4: {
                this.declareFrameTypes(1, stack);
                this.stringBuilder.append(this.name).append(".visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {");
                this.appendFrameTypes(1, stack);
                this.stringBuilder.append('}');
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitInsn(final int opcode) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitInsn(").append(ASMifier.OPCODES[opcode]).append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitIntInsn(final int opcode, final int operand) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitIntInsn(").append(ASMifier.OPCODES[opcode]).append(", ").append((opcode == 188) ? ASMifier.TYPES[operand] : Integer.toString(operand)).append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitVarInsn(final int opcode, final int var) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitVarInsn(").append(ASMifier.OPCODES[opcode]).append(", ").append(var).append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitTypeInsn(final int opcode, final String type) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitTypeInsn(").append(ASMifier.OPCODES[opcode]).append(", ");
        this.appendConstant(type);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitFieldInsn(final int opcode, final String owner, final String name, final String descriptor) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitFieldInsn(").append(ASMifier.OPCODES[opcode]).append(", ");
        this.appendConstant(owner);
        this.stringBuilder.append(", ");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitMethodInsn(final int opcode, final String owner, final String name, final String descriptor, final boolean isInterface) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitMethodInsn(").append(ASMifier.OPCODES[opcode]).append(", ");
        this.appendConstant(owner);
        this.stringBuilder.append(", ");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ");
        this.stringBuilder.append(isInterface ? "true" : "false");
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitInvokeDynamicInsn(final String name, final String descriptor, final Handle bootstrapMethodHandle, final Object... bootstrapMethodArguments) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitInvokeDynamicInsn(");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ");
        this.appendConstant(bootstrapMethodHandle);
        this.stringBuilder.append(", new Object[]{");
        for (int i = 0; i < bootstrapMethodArguments.length; ++i) {
            this.appendConstant(bootstrapMethodArguments[i]);
            if (i != bootstrapMethodArguments.length - 1) {
                this.stringBuilder.append(", ");
            }
        }
        this.stringBuilder.append("});\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitJumpInsn(final int opcode, final Label label) {
        this.stringBuilder.setLength();
        this.declareLabel(label);
        this.stringBuilder.append(this.name).append(".visitJumpInsn(").append(ASMifier.OPCODES[opcode]).append(", ");
        this.appendLabel(label);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitLabel(final Label label) {
        this.stringBuilder.setLength();
        this.declareLabel(label);
        this.stringBuilder.append(this.name).append(".visitLabel(");
        this.appendLabel(label);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitLdcInsn(final Object value) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitLdcInsn(");
        this.appendConstant(value);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitIincInsn(final int var, final int increment) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitIincInsn(").append(var).append(", ").append(increment).append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitTableSwitchInsn(final int min, final int max, final Label dflt, final Label... labels) {
        this.stringBuilder.setLength();
        for (final Label label : labels) {
            this.declareLabel(label);
        }
        this.declareLabel(dflt);
        this.stringBuilder.append(this.name).append(".visitTableSwitchInsn(").append(min).append(", ").append(max).append(", ");
        this.appendLabel(dflt);
        this.stringBuilder.append(", new Label[] {");
        for (int i = 0; i < labels.length; ++i) {
            this.stringBuilder.append((i == 0) ? " " : ", ");
            this.appendLabel(labels[i]);
        }
        this.stringBuilder.append(" });\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitLookupSwitchInsn(final Label dflt, final int[] keys, final Label[] labels) {
        this.stringBuilder.setLength();
        for (final Label label : labels) {
            this.declareLabel(label);
        }
        this.declareLabel(dflt);
        this.stringBuilder.append(this.name).append(".visitLookupSwitchInsn(");
        this.appendLabel(dflt);
        this.stringBuilder.append(", new int[] {");
        for (int i = 0; i < keys.length; ++i) {
            this.stringBuilder.append((i == 0) ? " " : ", ").append(keys[i]);
        }
        this.stringBuilder.append(" }, new Label[] {");
        for (int i = 0; i < labels.length; ++i) {
            this.stringBuilder.append((i == 0) ? " " : ", ");
            this.appendLabel(labels[i]);
        }
        this.stringBuilder.append(" });\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitMultiANewArrayInsn(final String descriptor, final int numDimensions) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitMultiANewArrayInsn(");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ").append(numDimensions).append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public ASMifier visitInsnAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        return this.visitTypeAnnotation("visitInsnAnnotation", typeRef, typePath, descriptor, visible);
    }
    
    @Override
    public void visitTryCatchBlock(final Label start, final Label end, final Label handler, final String type) {
        this.stringBuilder.setLength();
        this.declareLabel(start);
        this.declareLabel(end);
        this.declareLabel(handler);
        this.stringBuilder.append(this.name).append(".visitTryCatchBlock(");
        this.appendLabel(start);
        this.stringBuilder.append(", ");
        this.appendLabel(end);
        this.stringBuilder.append(", ");
        this.appendLabel(handler);
        this.stringBuilder.append(", ");
        this.appendConstant(type);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public ASMifier visitTryCatchAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        return this.visitTypeAnnotation("visitTryCatchAnnotation", typeRef, typePath, descriptor, visible);
    }
    
    @Override
    public void visitLocalVariable(final String name, final String descriptor, final String signature, final Label start, final Label end, final int index) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitLocalVariable(");
        this.appendConstant(name);
        this.stringBuilder.append(", ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ");
        this.appendConstant(signature);
        this.stringBuilder.append(", ");
        this.appendLabel(start);
        this.stringBuilder.append(", ");
        this.appendLabel(end);
        this.stringBuilder.append(", ").append(index).append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public Printer visitLocalVariableAnnotation(final int typeRef, final TypePath typePath, final Label[] start, final Label[] end, final int[] index, final String descriptor, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("{\n").append("annotationVisitor0 = ").append(this.name).append(".visitLocalVariableAnnotation(").append(typeRef);
        if (typePath == null) {
            this.stringBuilder.append(", null, ");
        }
        else {
            this.stringBuilder.append(", TypePath.fromString(\"").append(typePath).append("\"), ");
        }
        this.stringBuilder.append("new Label[] {");
        for (int i = 0; i < start.length; ++i) {
            this.stringBuilder.append((i == 0) ? " " : ", ");
            this.appendLabel(start[i]);
        }
        this.stringBuilder.append(" }, new Label[] {");
        for (int i = 0; i < end.length; ++i) {
            this.stringBuilder.append((i == 0) ? " " : ", ");
            this.appendLabel(end[i]);
        }
        this.stringBuilder.append(" }, new int[] {");
        for (int i = 0; i < index.length; ++i) {
            this.stringBuilder.append((i == 0) ? " " : ", ").append(index[i]);
        }
        this.stringBuilder.append(" }, ");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ").append(visible).append(");\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("annotationVisitor", 0);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    @Override
    public void visitLineNumber(final int line, final Label start) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitLineNumber(").append(line).append(", ");
        this.appendLabel(start);
        this.stringBuilder.append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitMaxs(final int maxStack, final int maxLocals) {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitMaxs(").append(maxStack).append(", ").append(maxLocals).append(");\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    @Override
    public void visitMethodEnd() {
        this.stringBuilder.setLength();
        this.stringBuilder.append(this.name).append(".visitEnd();\n");
        this.text.add(this.stringBuilder.toString());
    }
    
    public ASMifier visitAnnotation(final String descriptor, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("{\n").append("annotationVisitor0 = ").append(this.name).append(".visitAnnotation(");
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ").append(visible).append(");\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("annotationVisitor", 0);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    public ASMifier visitTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        return this.visitTypeAnnotation("visitTypeAnnotation", typeRef, typePath, descriptor, visible);
    }
    
    public ASMifier visitTypeAnnotation(final String method, final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("{\n").append("annotationVisitor0 = ").append(this.name).append(".").append(method).append("(").append(typeRef);
        if (typePath == null) {
            this.stringBuilder.append(", null, ");
        }
        else {
            this.stringBuilder.append(", TypePath.fromString(\"").append(typePath).append("\"), ");
        }
        this.appendConstant(descriptor);
        this.stringBuilder.append(", ").append(visible).append(");\n");
        this.text.add(this.stringBuilder.toString());
        final ASMifier asmifier = this.createASMifier("annotationVisitor", 0);
        this.text.add(asmifier.getText());
        this.text.add("}\n");
        return asmifier;
    }
    
    public void visitAttribute(final Attribute attribute) {
        this.stringBuilder.setLength();
        this.stringBuilder.append("// ATTRIBUTE ").append(attribute.type).append('\n');
        if (attribute instanceof ASMifierSupport) {
            if (this.labelNames == null) {
                this.labelNames = new HashMap<Label, String>();
            }
            this.stringBuilder.append("{\n");
            ((ASMifierSupport)attribute).asmify(this.stringBuilder, "attribute", this.labelNames);
            this.stringBuilder.append(this.name).append(".visitAttribute(attribute);\n");
            this.stringBuilder.append("}\n");
        }
        this.text.add(this.stringBuilder.toString());
    }
    
    protected ASMifier createASMifier(final String visitorVariableName, final int annotationVisitorId) {
        return new ASMifier(this.api, visitorVariableName, annotationVisitorId);
    }
    
    private void appendAccessFlags(final int accessFlags) {
        boolean isEmpty = true;
        if ((accessFlags & 0x1) != 0x0) {
            this.stringBuilder.append("ACC_PUBLIC");
            isEmpty = false;
        }
        if ((accessFlags & 0x2) != 0x0) {
            this.stringBuilder.append("ACC_PRIVATE");
            isEmpty = false;
        }
        if ((accessFlags & 0x4) != 0x0) {
            this.stringBuilder.append("ACC_PROTECTED");
            isEmpty = false;
        }
        if ((accessFlags & 0x10) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            if ((accessFlags & 0x200000) == 0x0) {
                this.stringBuilder.append("ACC_FINAL");
            }
            else {
                this.stringBuilder.append("ACC_TRANSITIVE");
            }
            isEmpty = false;
        }
        if ((accessFlags & 0x8) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            this.stringBuilder.append("ACC_STATIC");
            isEmpty = false;
        }
        if ((accessFlags & 0x20) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            if ((accessFlags & 0x40000) == 0x0) {
                if ((accessFlags & 0x200000) == 0x0) {
                    this.stringBuilder.append("ACC_SYNCHRONIZED");
                }
                else {
                    this.stringBuilder.append("ACC_TRANSITIVE");
                }
            }
            else {
                this.stringBuilder.append("ACC_SUPER");
            }
            isEmpty = false;
        }
        if ((accessFlags & 0x40) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            if ((accessFlags & 0x80000) == 0x0) {
                if ((accessFlags & 0x200000) == 0x0) {
                    this.stringBuilder.append("ACC_BRIDGE");
                }
                else {
                    this.stringBuilder.append("ACC_STATIC_PHASE");
                }
            }
            else {
                this.stringBuilder.append("ACC_VOLATILE");
            }
            isEmpty = false;
        }
        if ((accessFlags & 0x80) != 0x0 && (accessFlags & 0xC0000) == 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            this.stringBuilder.append("ACC_VARARGS");
            isEmpty = false;
        }
        if ((accessFlags & 0x80) != 0x0 && (accessFlags & 0x80000) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            this.stringBuilder.append("ACC_TRANSIENT");
            isEmpty = false;
        }
        if ((accessFlags & 0x100) != 0x0 && (accessFlags & 0xC0000) == 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            this.stringBuilder.append("ACC_NATIVE");
            isEmpty = false;
        }
        if ((accessFlags & 0x4000) != 0x0 && (accessFlags & 0x1C0000) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            this.stringBuilder.append("ACC_ENUM");
            isEmpty = false;
        }
        if ((accessFlags & 0x2000) != 0x0 && (accessFlags & 0x140000) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            this.stringBuilder.append("ACC_ANNOTATION");
            isEmpty = false;
        }
        if ((accessFlags & 0x400) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            this.stringBuilder.append("ACC_ABSTRACT");
            isEmpty = false;
        }
        if ((accessFlags & 0x200) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            this.stringBuilder.append("ACC_INTERFACE");
            isEmpty = false;
        }
        if ((accessFlags & 0x800) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            this.stringBuilder.append("ACC_STRICT");
            isEmpty = false;
        }
        if ((accessFlags & 0x1000) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            this.stringBuilder.append("ACC_SYNTHETIC");
            isEmpty = false;
        }
        if ((accessFlags & 0x20000) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            this.stringBuilder.append("ACC_DEPRECATED");
            isEmpty = false;
        }
        if ((accessFlags & 0x8000) != 0x0) {
            if (!isEmpty) {
                this.stringBuilder.append(" | ");
            }
            if ((accessFlags & 0x40000) == 0x0) {
                this.stringBuilder.append("ACC_MANDATED");
            }
            else {
                this.stringBuilder.append("ACC_MODULE");
            }
            isEmpty = false;
        }
        if (isEmpty) {
            this.stringBuilder.append('0');
        }
    }
    
    protected void appendConstant(final Object value) {
        if (value == null) {
            this.stringBuilder.append("null");
        }
        else if (value instanceof String) {
            Printer.appendString(this.stringBuilder, (String)value);
        }
        else if (value instanceof Type) {
            this.stringBuilder.append("Type.getType(\"");
            this.stringBuilder.append(((Type)value).getDescriptor());
            this.stringBuilder.append("\")");
        }
        else if (value instanceof Handle) {
            this.stringBuilder.append("new Handle(");
            final Handle handle = (Handle)value;
            this.stringBuilder.append("Opcodes.").append(ASMifier.HANDLE_TAG[handle.getTag()]).append(", \"");
            this.stringBuilder.append(handle.getOwner()).append("\", \"");
            this.stringBuilder.append(handle.getName()).append("\", \"");
            this.stringBuilder.append(handle.getDesc()).append("\", ");
            this.stringBuilder.append(handle.isInterface()).append(")");
        }
        else if (value instanceof ConstantDynamic) {
            this.stringBuilder.append("new ConstantDynamic(\"");
            final ConstantDynamic constantDynamic = (ConstantDynamic)value;
            this.stringBuilder.append(constantDynamic.getName()).append("\", \"");
            this.stringBuilder.append(constantDynamic.getDescriptor()).append("\", ");
            this.appendConstant(constantDynamic.getBootstrapMethod());
            this.stringBuilder.append(", new Object[] {");
            for (int bootstrapMethodArgumentCount = constantDynamic.getBootstrapMethodArgumentCount(), i = 0; i < bootstrapMethodArgumentCount; ++i) {
                this.appendConstant(constantDynamic.getBootstrapMethodArgument(i));
                if (i != bootstrapMethodArgumentCount - 1) {
                    this.stringBuilder.append(", ");
                }
            }
            this.stringBuilder.append("})");
        }
        else if (value instanceof Byte) {
            this.stringBuilder.append("new Byte((byte)").append(value).append(')');
        }
        else if (value instanceof Boolean) {
            this.stringBuilder.append(value ? "Boolean.TRUE" : "Boolean.FALSE");
        }
        else if (value instanceof Short) {
            this.stringBuilder.append("new Short((short)").append(value).append(')');
        }
        else if (value instanceof Character) {
            this.stringBuilder.append("new Character((char)").append((int)(char)value).append(')');
        }
        else if (value instanceof Integer) {
            this.stringBuilder.append("new Integer(").append(value).append(')');
        }
        else if (value instanceof Float) {
            this.stringBuilder.append("new Float(\"").append(value).append("\")");
        }
        else if (value instanceof Long) {
            this.stringBuilder.append("new Long(").append(value).append("L)");
        }
        else if (value instanceof Double) {
            this.stringBuilder.append("new Double(\"").append(value).append("\")");
        }
        else if (value instanceof byte[]) {
            final byte[] byteArray = (byte[])value;
            this.stringBuilder.append("new byte[] {");
            for (int j = 0; j < byteArray.length; ++j) {
                this.stringBuilder.append((j == 0) ? "" : ",").append(byteArray[j]);
            }
            this.stringBuilder.append('}');
        }
        else if (value instanceof boolean[]) {
            final boolean[] booleanArray = (boolean[])value;
            this.stringBuilder.append("new boolean[] {");
            for (int j = 0; j < booleanArray.length; ++j) {
                this.stringBuilder.append((j == 0) ? "" : ",").append(booleanArray[j]);
            }
            this.stringBuilder.append('}');
        }
        else if (value instanceof short[]) {
            final short[] shortArray = (short[])value;
            this.stringBuilder.append("new short[] {");
            for (int j = 0; j < shortArray.length; ++j) {
                this.stringBuilder.append((j == 0) ? "" : ",").append("(short)").append(shortArray[j]);
            }
            this.stringBuilder.append('}');
        }
        else if (value instanceof char[]) {
            final char[] charArray = (char[])value;
            this.stringBuilder.append("new char[] {");
            for (int j = 0; j < charArray.length; ++j) {
                this.stringBuilder.append((j == 0) ? "" : ",").append("(char)").append((int)charArray[j]);
            }
            this.stringBuilder.append('}');
        }
        else if (value instanceof int[]) {
            final int[] intArray = (int[])value;
            this.stringBuilder.append("new int[] {");
            for (int j = 0; j < intArray.length; ++j) {
                this.stringBuilder.append((j == 0) ? "" : ",").append(intArray[j]);
            }
            this.stringBuilder.append('}');
        }
        else if (value instanceof long[]) {
            final long[] longArray = (long[])value;
            this.stringBuilder.append("new long[] {");
            for (int j = 0; j < longArray.length; ++j) {
                this.stringBuilder.append((j == 0) ? "" : ",").append(longArray[j]).append('L');
            }
            this.stringBuilder.append('}');
        }
        else if (value instanceof float[]) {
            final float[] floatArray = (float[])value;
            this.stringBuilder.append("new float[] {");
            for (int j = 0; j < floatArray.length; ++j) {
                this.stringBuilder.append((j == 0) ? "" : ",").append(floatArray[j]).append('f');
            }
            this.stringBuilder.append('}');
        }
        else if (value instanceof double[]) {
            final double[] doubleArray = (double[])value;
            this.stringBuilder.append("new double[] {");
            for (int j = 0; j < doubleArray.length; ++j) {
                this.stringBuilder.append((j == 0) ? "" : ",").append(doubleArray[j]).append('d');
            }
            this.stringBuilder.append('}');
        }
    }
    
    private void declareFrameTypes(final int numTypes, final Object[] frameTypes) {
        for (int i = 0; i < numTypes; ++i) {
            if (frameTypes[i] instanceof Label) {
                this.declareLabel((Label)frameTypes[i]);
            }
        }
    }
    
    private void appendFrameTypes(final int numTypes, final Object[] frameTypes) {
        for (int i = 0; i < numTypes; ++i) {
            if (i > 0) {
                this.stringBuilder.append(", ");
            }
            if (frameTypes[i] instanceof String) {
                this.appendConstant(frameTypes[i]);
            }
            else if (frameTypes[i] instanceof Integer) {
                this.stringBuilder.append(ASMifier.FRAME_TYPES.get((int)frameTypes[i]));
            }
            else {
                this.appendLabel((Label)frameTypes[i]);
            }
        }
    }
    
    protected void declareLabel(final Label label) {
        if (this.labelNames == null) {
            this.labelNames = new HashMap<Label, String>();
        }
        String labelName = this.labelNames.get(label);
        if (labelName == null) {
            labelName = "label" + this.labelNames.size();
            this.labelNames.put(label, labelName);
            this.stringBuilder.append("Label ").append(labelName).append(" = new Label();\n");
        }
    }
    
    protected void appendLabel(final Label label) {
        this.stringBuilder.append(this.labelNames.get(label));
    }
    
    static {
        FRAME_TYPES = Collections.unmodifiableList((List<? extends String>)Arrays.asList("Opcodes.TOP", "Opcodes.INTEGER", "Opcodes.FLOAT", "Opcodes.DOUBLE", "Opcodes.LONG", "Opcodes.NULL", "Opcodes.UNINITIALIZED_THIS"));
        final HashMap<Integer, String> classVersions = new HashMap<Integer, String>();
        classVersions.put(196653, "V1_1");
        classVersions.put(46, "V1_2");
        classVersions.put(47, "V1_3");
        classVersions.put(48, "V1_4");
        classVersions.put(49, "V1_5");
        classVersions.put(50, "V1_6");
        classVersions.put(51, "V1_7");
        classVersions.put(52, "V1_8");
        classVersions.put(53, "V9");
        classVersions.put(54, "V10");
        classVersions.put(55, "V11");
        classVersions.put(56, "V12");
        classVersions.put(57, "V13");
        classVersions.put(58, "V14");
        CLASS_VERSIONS = Collections.unmodifiableMap((Map<? extends Integer, ? extends String>)classVersions);
    }
}
