// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import com.extendedclip.deluxemenus.libs.asm.tree.analysis.Frame;
import com.extendedclip.deluxemenus.libs.asm.tree.TryCatchBlockNode;
import java.util.Iterator;
import java.util.List;
import com.extendedclip.deluxemenus.libs.asm.tree.analysis.AnalyzerException;
import com.extendedclip.deluxemenus.libs.asm.tree.analysis.Interpreter;
import com.extendedclip.deluxemenus.libs.asm.tree.analysis.BasicValue;
import com.extendedclip.deluxemenus.libs.asm.tree.analysis.Analyzer;
import com.extendedclip.deluxemenus.libs.asm.tree.analysis.SimpleVerifier;
import com.extendedclip.deluxemenus.libs.asm.tree.MethodNode;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.asm.Type;
import com.extendedclip.deluxemenus.libs.asm.tree.ClassNode;
import java.io.InputStream;
import com.extendedclip.deluxemenus.libs.asm.ClassReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import com.extendedclip.deluxemenus.libs.asm.Attribute;
import com.extendedclip.deluxemenus.libs.asm.TypeReference;
import com.extendedclip.deluxemenus.libs.asm.TypePath;
import com.extendedclip.deluxemenus.libs.asm.AnnotationVisitor;
import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;
import com.extendedclip.deluxemenus.libs.asm.FieldVisitor;
import com.extendedclip.deluxemenus.libs.asm.RecordComponentVisitor;
import com.extendedclip.deluxemenus.libs.asm.ModuleVisitor;
import java.util.HashMap;
import com.extendedclip.deluxemenus.libs.asm.Label;
import java.util.Map;
import com.extendedclip.deluxemenus.libs.asm.ClassVisitor;

public class CheckClassAdapter extends ClassVisitor
{
    private static final String USAGE = "Verifies the given class.\nUsage: CheckClassAdapter <fully qualified class name or class file name>";
    private static final String ERROR_AT = ": error at index ";
    private boolean checkDataFlow;
    private int version;
    private boolean visitCalled;
    private boolean visitModuleCalled;
    private boolean visitSourceCalled;
    private boolean visitOuterClassCalled;
    private boolean visitNestHostCalled;
    private String nestMemberPackageName;
    private boolean visitEndCalled;
    private Map<Label, Integer> labelInsnIndices;
    
    public CheckClassAdapter(final ClassVisitor classVisitor) {
        this(classVisitor, true);
    }
    
    public CheckClassAdapter(final ClassVisitor classVisitor, final boolean checkDataFlow) {
        this(458752, classVisitor, checkDataFlow);
        if (this.getClass() != CheckClassAdapter.class) {
            throw new IllegalStateException();
        }
    }
    
    protected CheckClassAdapter(final int api, final ClassVisitor classVisitor, final boolean checkDataFlow) {
        super(api, classVisitor);
        this.labelInsnIndices = new HashMap<Label, Integer>();
        this.checkDataFlow = checkDataFlow;
    }
    
    @Override
    public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
        if (this.visitCalled) {
            throw new IllegalStateException("visit must be called only once");
        }
        this.visitCalled = true;
        this.checkState();
        checkAccess(access, 194097);
        if (name == null) {
            throw new IllegalArgumentException("Illegal class name (null)");
        }
        if (!name.endsWith("package-info") && !name.endsWith("module-info")) {
            CheckMethodAdapter.checkInternalName(version, name, "class name");
        }
        if ("java/lang/Object".equals(name)) {
            if (superName != null) {
                throw new IllegalArgumentException("The super class name of the Object class must be 'null'");
            }
        }
        else if (name.endsWith("module-info")) {
            if (superName != null) {
                throw new IllegalArgumentException("The super class name of a module-info class must be 'null'");
            }
        }
        else {
            CheckMethodAdapter.checkInternalName(version, superName, "super class name");
        }
        if (signature != null) {
            checkClassSignature(signature);
        }
        if ((access & 0x200) != 0x0 && !"java/lang/Object".equals(superName)) {
            throw new IllegalArgumentException("The super class name of interfaces must be 'java/lang/Object'");
        }
        if (interfaces != null) {
            for (int i = 0; i < interfaces.length; ++i) {
                CheckMethodAdapter.checkInternalName(version, interfaces[i], "interface name at index " + i);
            }
        }
        super.visit(this.version = version, access, name, signature, superName, interfaces);
    }
    
    @Override
    public void visitSource(final String file, final String debug) {
        this.checkState();
        if (this.visitSourceCalled) {
            throw new IllegalStateException("visitSource can be called only once.");
        }
        this.visitSourceCalled = true;
        super.visitSource(file, debug);
    }
    
    @Override
    public ModuleVisitor visitModule(final String name, final int access, final String version) {
        this.checkState();
        if (this.visitModuleCalled) {
            throw new IllegalStateException("visitModule can be called only once.");
        }
        this.visitModuleCalled = true;
        checkFullyQualifiedName(this.version, name, "module name");
        checkAccess(access, 36896);
        final CheckModuleAdapter checkModuleAdapter = new CheckModuleAdapter(this.api, super.visitModule(name, access, version), (access & 0x20) != 0x0);
        checkModuleAdapter.classVersion = this.version;
        return checkModuleAdapter;
    }
    
    @Override
    public void visitNestHost(final String nestHost) {
        this.checkState();
        CheckMethodAdapter.checkInternalName(this.version, nestHost, "nestHost");
        if (this.visitNestHostCalled) {
            throw new IllegalStateException("visitNestHost can be called only once.");
        }
        if (this.nestMemberPackageName != null) {
            throw new IllegalStateException("visitNestHost and visitNestMember are mutually exclusive.");
        }
        this.visitNestHostCalled = true;
        super.visitNestHost(nestHost);
    }
    
    @Override
    public void visitNestMember(final String nestMember) {
        this.checkState();
        CheckMethodAdapter.checkInternalName(this.version, nestMember, "nestMember");
        if (this.visitNestHostCalled) {
            throw new IllegalStateException("visitMemberOfNest and visitNestHost are mutually exclusive.");
        }
        final String packageName = packageName(nestMember);
        if (this.nestMemberPackageName == null) {
            this.nestMemberPackageName = packageName;
        }
        else if (!this.nestMemberPackageName.equals(packageName)) {
            throw new IllegalStateException("nest member " + nestMember + " should be in the package " + this.nestMemberPackageName);
        }
        super.visitNestMember(nestMember);
    }
    
    @Override
    public void visitPermittedSubtypeExperimental(final String permittedSubtype) {
        this.checkState();
        CheckMethodAdapter.checkInternalName(this.version, permittedSubtype, "permittedSubtype");
        super.visitPermittedSubtypeExperimental(permittedSubtype);
    }
    
    @Override
    public void visitOuterClass(final String owner, final String name, final String descriptor) {
        this.checkState();
        if (this.visitOuterClassCalled) {
            throw new IllegalStateException("visitOuterClass can be called only once.");
        }
        this.visitOuterClassCalled = true;
        if (owner == null) {
            throw new IllegalArgumentException("Illegal outer class owner");
        }
        if (descriptor != null) {
            CheckMethodAdapter.checkMethodDescriptor(this.version, descriptor);
        }
        super.visitOuterClass(owner, name, descriptor);
    }
    
    @Override
    public void visitInnerClass(final String name, final String outerName, final String innerName, final int access) {
        this.checkState();
        CheckMethodAdapter.checkInternalName(this.version, name, "class name");
        if (outerName != null) {
            CheckMethodAdapter.checkInternalName(this.version, outerName, "outer class name");
        }
        if (innerName != null) {
            int startIndex;
            for (startIndex = 0; startIndex < innerName.length() && Character.isDigit(innerName.charAt(startIndex)); ++startIndex) {}
            if (startIndex == 0 || startIndex < innerName.length()) {
                CheckMethodAdapter.checkIdentifier(this.version, innerName, startIndex, -1, "inner class name");
            }
        }
        checkAccess(access, 30239);
        super.visitInnerClass(name, outerName, innerName, access);
    }
    
    @Override
    public RecordComponentVisitor visitRecordComponentExperimental(final int access, final String name, final String descriptor, final String signature) {
        this.checkState();
        checkAccess(access, 131072);
        CheckMethodAdapter.checkUnqualifiedName(this.version, name, "record component name");
        CheckMethodAdapter.checkDescriptor(this.version, descriptor, false);
        if (signature != null) {
            checkFieldSignature(signature);
        }
        return new CheckRecordComponentAdapter(this.api, super.visitRecordComponentExperimental(access, name, descriptor, signature));
    }
    
    @Override
    public FieldVisitor visitField(final int access, final String name, final String descriptor, final String signature, final Object value) {
        this.checkState();
        checkAccess(access, 184543);
        CheckMethodAdapter.checkUnqualifiedName(this.version, name, "field name");
        CheckMethodAdapter.checkDescriptor(this.version, descriptor, false);
        if (signature != null) {
            checkFieldSignature(signature);
        }
        if (value != null) {
            CheckMethodAdapter.checkConstant(value);
        }
        return new CheckFieldAdapter(this.api, super.visitField(access, name, descriptor, signature, value));
    }
    
    @Override
    public MethodVisitor visitMethod(final int access, final String name, final String descriptor, final String signature, final String[] exceptions) {
        this.checkState();
        checkAccess(access, 171519);
        if (!"<init>".equals(name) && !"<clinit>".equals(name)) {
            CheckMethodAdapter.checkMethodIdentifier(this.version, name, "method name");
        }
        CheckMethodAdapter.checkMethodDescriptor(this.version, descriptor);
        if (signature != null) {
            checkMethodSignature(signature);
        }
        if (exceptions != null) {
            for (int i = 0; i < exceptions.length; ++i) {
                CheckMethodAdapter.checkInternalName(this.version, exceptions[i], "exception name at index " + i);
            }
        }
        CheckMethodAdapter checkMethodAdapter;
        if (this.checkDataFlow) {
            checkMethodAdapter = new CheckMethodAdapter(this.api, access, name, descriptor, super.visitMethod(access, name, descriptor, signature, exceptions), this.labelInsnIndices);
        }
        else {
            checkMethodAdapter = new CheckMethodAdapter(this.api, super.visitMethod(access, name, descriptor, signature, exceptions), this.labelInsnIndices);
        }
        checkMethodAdapter.version = this.version;
        return checkMethodAdapter;
    }
    
    @Override
    public AnnotationVisitor visitAnnotation(final String descriptor, final boolean visible) {
        this.checkState();
        CheckMethodAdapter.checkDescriptor(this.version, descriptor, false);
        return new CheckAnnotationAdapter(super.visitAnnotation(descriptor, visible));
    }
    
    @Override
    public AnnotationVisitor visitTypeAnnotation(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        this.checkState();
        final int sort = new TypeReference(typeRef).getSort();
        if (sort != 0 && sort != 17 && sort != 16) {
            throw new IllegalArgumentException("Invalid type reference sort 0x" + Integer.toHexString(sort));
        }
        checkTypeRef(typeRef);
        CheckMethodAdapter.checkDescriptor(this.version, descriptor, false);
        return new CheckAnnotationAdapter(super.visitTypeAnnotation(typeRef, typePath, descriptor, visible));
    }
    
    @Override
    public void visitAttribute(final Attribute attribute) {
        this.checkState();
        if (attribute == null) {
            throw new IllegalArgumentException("Invalid attribute (must not be null)");
        }
        super.visitAttribute(attribute);
    }
    
    @Override
    public void visitEnd() {
        this.checkState();
        this.visitEndCalled = true;
        super.visitEnd();
    }
    
    private void checkState() {
        if (!this.visitCalled) {
            throw new IllegalStateException("Cannot visit member before visit has been called.");
        }
        if (this.visitEndCalled) {
            throw new IllegalStateException("Cannot visit member after visitEnd has been called.");
        }
    }
    
    static void checkAccess(final int access, final int possibleAccess) {
        if ((access & ~possibleAccess) != 0x0) {
            throw new IllegalArgumentException("Invalid access flags: " + access);
        }
        final int publicProtectedPrivate = 7;
        if (Integer.bitCount(access & publicProtectedPrivate) > 1) {
            throw new IllegalArgumentException("public, protected and private are mutually exclusive: " + access);
        }
        if (Integer.bitCount(access & 0x410) > 1) {
            throw new IllegalArgumentException("final and abstract are mutually exclusive: " + access);
        }
    }
    
    static void checkFullyQualifiedName(final int version, final String name, final String source) {
        try {
            int startIndex;
            int dotIndex;
            for (startIndex = 0; (dotIndex = name.indexOf(46, startIndex + 1)) != -1; startIndex = dotIndex + 1) {
                CheckMethodAdapter.checkIdentifier(version, name, startIndex, dotIndex, null);
            }
            CheckMethodAdapter.checkIdentifier(version, name, startIndex, name.length(), null);
        }
        catch (final IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid " + source + " (must be a fully qualified name): " + name, e);
        }
    }
    
    public static void checkClassSignature(final String signature) {
        int pos = 0;
        if (getChar(signature, 0) == '<') {
            pos = checkTypeParameters(signature, pos);
        }
        for (pos = checkClassTypeSignature(signature, pos); getChar(signature, pos) == 'L'; pos = checkClassTypeSignature(signature, pos)) {}
        if (pos != signature.length()) {
            throw new IllegalArgumentException(signature + ": error at index " + pos);
        }
    }
    
    public static void checkMethodSignature(final String signature) {
        int pos = 0;
        if (getChar(signature, 0) == '<') {
            pos = checkTypeParameters(signature, pos);
        }
        for (pos = checkChar('(', signature, pos); "ZCBSIFJDL[T".indexOf(getChar(signature, pos)) != -1; pos = checkJavaTypeSignature(signature, pos)) {}
        pos = checkChar(')', signature, pos);
        if (getChar(signature, pos) == 'V') {
            ++pos;
        }
        else {
            pos = checkJavaTypeSignature(signature, pos);
        }
        while (getChar(signature, pos) == '^') {
            ++pos;
            if (getChar(signature, pos) == 'L') {
                pos = checkClassTypeSignature(signature, pos);
            }
            else {
                pos = checkTypeVariableSignature(signature, pos);
            }
        }
        if (pos != signature.length()) {
            throw new IllegalArgumentException(signature + ": error at index " + pos);
        }
    }
    
    public static void checkFieldSignature(final String signature) {
        final int pos = checkReferenceTypeSignature(signature, 0);
        if (pos != signature.length()) {
            throw new IllegalArgumentException(signature + ": error at index " + pos);
        }
    }
    
    private static int checkTypeParameters(final String signature, final int startPos) {
        int pos;
        for (pos = startPos, pos = checkChar('<', signature, pos), pos = checkTypeParameter(signature, pos); getChar(signature, pos) != '>'; pos = checkTypeParameter(signature, pos)) {}
        return pos + 1;
    }
    
    private static int checkTypeParameter(final String signature, final int startPos) {
        int pos = startPos;
        pos = checkSignatureIdentifier(signature, pos);
        pos = checkChar(':', signature, pos);
        if ("L[T".indexOf(getChar(signature, pos)) != -1) {
            pos = checkReferenceTypeSignature(signature, pos);
        }
        while (getChar(signature, pos) == ':') {
            pos = checkReferenceTypeSignature(signature, pos + 1);
        }
        return pos;
    }
    
    private static int checkReferenceTypeSignature(final String signature, final int pos) {
        switch (getChar(signature, pos)) {
            case 'L': {
                return checkClassTypeSignature(signature, pos);
            }
            case '[': {
                return checkJavaTypeSignature(signature, pos + 1);
            }
            default: {
                return checkTypeVariableSignature(signature, pos);
            }
        }
    }
    
    private static int checkClassTypeSignature(final String signature, final int startPos) {
        int pos;
        for (pos = startPos, pos = checkChar('L', signature, pos), pos = checkSignatureIdentifier(signature, pos); getChar(signature, pos) == '/'; pos = checkSignatureIdentifier(signature, pos + 1)) {}
        if (getChar(signature, pos) == '<') {
            pos = checkTypeArguments(signature, pos);
        }
        while (getChar(signature, pos) == '.') {
            pos = checkSignatureIdentifier(signature, pos + 1);
            if (getChar(signature, pos) == '<') {
                pos = checkTypeArguments(signature, pos);
            }
        }
        return checkChar(';', signature, pos);
    }
    
    private static int checkTypeArguments(final String signature, final int startPos) {
        int pos;
        for (pos = startPos, pos = checkChar('<', signature, pos), pos = checkTypeArgument(signature, pos); getChar(signature, pos) != '>'; pos = checkTypeArgument(signature, pos)) {}
        return pos + 1;
    }
    
    private static int checkTypeArgument(final String signature, final int startPos) {
        int pos = startPos;
        final char c = getChar(signature, pos);
        if (c == '*') {
            return pos + 1;
        }
        if (c == '+' || c == '-') {
            ++pos;
        }
        return checkReferenceTypeSignature(signature, pos);
    }
    
    private static int checkTypeVariableSignature(final String signature, final int startPos) {
        int pos = startPos;
        pos = checkChar('T', signature, pos);
        pos = checkSignatureIdentifier(signature, pos);
        return checkChar(';', signature, pos);
    }
    
    private static int checkJavaTypeSignature(final String signature, final int startPos) {
        final int pos = startPos;
        switch (getChar(signature, pos)) {
            case 'B':
            case 'C':
            case 'D':
            case 'F':
            case 'I':
            case 'J':
            case 'S':
            case 'Z': {
                return pos + 1;
            }
            default: {
                return checkReferenceTypeSignature(signature, pos);
            }
        }
    }
    
    private static int checkSignatureIdentifier(final String signature, final int startPos) {
        int pos;
        for (pos = startPos; pos < signature.length() && ".;[/<>:".indexOf(signature.codePointAt(pos)) == -1; pos = signature.offsetByCodePoints(pos, 1)) {}
        if (pos == startPos) {
            throw new IllegalArgumentException(signature + ": identifier expected at index " + startPos);
        }
        return pos;
    }
    
    private static int checkChar(final char c, final String signature, final int pos) {
        if (getChar(signature, pos) == c) {
            return pos + 1;
        }
        throw new IllegalArgumentException(signature + ": '" + c + "' expected at index " + pos);
    }
    
    private static char getChar(final String string, final int pos) {
        return (pos < string.length()) ? string.charAt(pos) : '\0';
    }
    
    static void checkTypeRef(final int typeRef) {
        int mask = 0;
        switch (typeRef >>> 24) {
            case 0:
            case 1:
            case 22: {
                mask = -65536;
                break;
            }
            case 19:
            case 20:
            case 21:
            case 64:
            case 65:
            case 67:
            case 68:
            case 69:
            case 70: {
                mask = -16777216;
                break;
            }
            case 16:
            case 17:
            case 18:
            case 23:
            case 66: {
                mask = -256;
                break;
            }
            case 71:
            case 72:
            case 73:
            case 74:
            case 75: {
                mask = -16776961;
                break;
            }
            default: {
                throw new AssertionError();
            }
        }
        if ((typeRef & ~mask) != 0x0) {
            throw new IllegalArgumentException("Invalid type reference 0x" + Integer.toHexString(typeRef));
        }
    }
    
    private static String packageName(final String name) {
        final int index = name.lastIndexOf(47);
        if (index == -1) {
            return "";
        }
        return name.substring(0, index);
    }
    
    public static void main(final String[] args) throws IOException {
        main(args, new PrintWriter(System.err, true));
    }
    
    static void main(final String[] args, final PrintWriter logger) throws IOException {
        if (args.length != 1) {
            logger.println("Verifies the given class.\nUsage: CheckClassAdapter <fully qualified class name or class file name>");
            return;
        }
        ClassReader classReader;
        if (args[0].endsWith(".class")) {
            final InputStream inputStream = new FileInputStream(args[0]);
            classReader = new ClassReader(inputStream);
        }
        else {
            classReader = new ClassReader(args[0]);
        }
        verify(classReader, false, logger);
    }
    
    public static void verify(final ClassReader classReader, final boolean printResults, final PrintWriter printWriter) {
        verify(classReader, null, printResults, printWriter);
    }
    
    public static void verify(final ClassReader classReader, final ClassLoader loader, final boolean printResults, final PrintWriter printWriter) {
        final ClassNode classNode = new ClassNode();
        classReader.accept(new CheckClassAdapter(17301504, classNode, false) {}, 2);
        final Type syperType = (classNode.superName == null) ? null : Type.getObjectType(classNode.superName);
        final List<MethodNode> methods = classNode.methods;
        final List<Type> interfaces = new ArrayList<Type>();
        for (final String interfaceName : classNode.interfaces) {
            interfaces.add(Type.getObjectType(interfaceName));
        }
        for (final MethodNode method : methods) {
            final SimpleVerifier verifier = new SimpleVerifier(Type.getObjectType(classNode.name), syperType, interfaces, (classNode.access & 0x200) != 0x0);
            final Analyzer<BasicValue> analyzer = new Analyzer<BasicValue>(verifier);
            if (loader != null) {
                verifier.setClassLoader(loader);
            }
            try {
                analyzer.analyze(classNode.name, method);
            }
            catch (final AnalyzerException e) {
                e.printStackTrace(printWriter);
            }
            if (printResults) {
                printAnalyzerResult(method, analyzer, printWriter);
            }
        }
        printWriter.flush();
    }
    
    static void printAnalyzerResult(final MethodNode method, final Analyzer<BasicValue> analyzer, final PrintWriter printWriter) {
        final Textifier textifier = new Textifier();
        final TraceMethodVisitor traceMethodVisitor = new TraceMethodVisitor(textifier);
        printWriter.println(method.name + method.desc);
        for (int i = 0; i < method.instructions.size(); ++i) {
            method.instructions.get(i).accept(traceMethodVisitor);
            final StringBuilder stringBuilder = new StringBuilder();
            final Frame<BasicValue> frame = analyzer.getFrames()[i];
            if (frame == null) {
                stringBuilder.append('?');
            }
            else {
                for (int j = 0; j < frame.getLocals(); ++j) {
                    stringBuilder.append(getUnqualifiedName(frame.getLocal(j).toString())).append(' ');
                }
                stringBuilder.append(" : ");
                for (int j = 0; j < frame.getStackSize(); ++j) {
                    stringBuilder.append(getUnqualifiedName(frame.getStack(j).toString())).append(' ');
                }
            }
            while (stringBuilder.length() < method.maxStack + method.maxLocals + 1) {
                stringBuilder.append(' ');
            }
            printWriter.print(Integer.toString(i + 100000).substring(1));
            printWriter.print(" " + (Object)stringBuilder + " : " + textifier.text.get(textifier.text.size() - 1));
        }
        for (final TryCatchBlockNode tryCatchBlock : method.tryCatchBlocks) {
            tryCatchBlock.accept(traceMethodVisitor);
            printWriter.print(" " + textifier.text.get(textifier.text.size() - 1));
        }
        printWriter.println();
    }
    
    private static String getUnqualifiedName(final String name) {
        final int lastSlashIndex = name.lastIndexOf(47);
        if (lastSlashIndex == -1) {
            return name;
        }
        int endIndex = name.length();
        if (name.charAt(endIndex - 1) == ';') {
            --endIndex;
        }
        return name.substring(lastSlashIndex + 1, endIndex);
    }
}
