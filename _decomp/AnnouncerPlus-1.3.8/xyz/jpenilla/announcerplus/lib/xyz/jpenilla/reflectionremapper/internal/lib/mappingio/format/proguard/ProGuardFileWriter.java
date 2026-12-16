// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.proguard;

import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import org.objectweb.asm.Type;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.io.IOException;
import java.util.Objects;
import java.io.Writer;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingWriter;

public final class ProGuardFileWriter implements MappingWriter
{
    private final Writer writer;
    private int dstNamespace;
    private final String dstNamespaceString;
    
    public ProGuardFileWriter(final Writer writer) {
        this(writer, 0);
    }
    
    public ProGuardFileWriter(final Writer writer, final int dstNamespace) {
        this.dstNamespace = -1;
        this.writer = Objects.requireNonNull(writer, "writer cannot be null");
        this.dstNamespace = dstNamespace;
        this.dstNamespaceString = null;
        if (dstNamespace < 0) {
            throw new IllegalArgumentException("Namespace must be non-negative, found " + dstNamespace);
        }
    }
    
    public ProGuardFileWriter(final Writer writer, final String dstNamespace) {
        this.dstNamespace = -1;
        this.writer = Objects.requireNonNull(writer, "writer cannot be null");
        this.dstNamespaceString = Objects.requireNonNull(dstNamespace, "namespace cannot be null");
    }
    
    @Override
    public void close() throws IOException {
        this.writer.close();
    }
    
    @Override
    public void visitNamespaces(final String srcNamespace, final List<String> dstNamespaces) throws IOException {
        if (this.dstNamespaceString != null) {
            this.dstNamespace = dstNamespaces.indexOf(this.dstNamespaceString);
            if (this.dstNamespace == -1) {
                throw new RuntimeException("Invalid destination namespace '" + this.dstNamespaceString + "' not in [" + String.join(", ", dstNamespaces) + ']');
            }
        }
        if (this.dstNamespace >= dstNamespaces.size()) {
            throw new IndexOutOfBoundsException("Namespace " + this.dstNamespace + " doesn't exist in [" + String.join(", ", dstNamespaces) + ']');
        }
    }
    
    @Override
    public boolean visitClass(final String srcName) throws IOException {
        this.writer.write(toJavaClassName(srcName));
        this.writeArrow();
        return true;
    }
    
    @Override
    public boolean visitField(final String srcName, @Nullable final String srcDesc) throws IOException {
        this.writeIndent();
        this.writer.write(toJavaType(srcDesc));
        this.writer.write(32);
        this.writer.write(srcName);
        this.writeArrow();
        return true;
    }
    
    @Override
    public boolean visitMethod(final String srcName, @Nullable final String srcDesc) throws IOException {
        final Type type = Type.getMethodType(srcDesc);
        this.writeIndent();
        this.writer.write(toJavaType(type.getReturnType().getDescriptor()));
        this.writer.write(32);
        this.writer.write(srcName);
        this.writer.write(40);
        final Type[] args = type.getArgumentTypes();
        for (int i = 0; i < args.length; ++i) {
            if (i > 0) {
                this.writer.write(44);
            }
            this.writer.write(toJavaType(args[i].getDescriptor()));
        }
        this.writer.write(41);
        this.writeArrow();
        return true;
    }
    
    @Override
    public boolean visitMethodArg(final int argPosition, final int lvIndex, @Nullable final String srcName) throws IOException {
        return false;
    }
    
    @Override
    public boolean visitMethodVar(final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName) throws IOException {
        return false;
    }
    
    @Override
    public void visitDstName(final MappedElementKind targetKind, final int namespace, final String name) throws IOException {
        if (this.dstNamespace != namespace) {
            return;
        }
        if (targetKind == MappedElementKind.CLASS) {
            this.writer.write(toJavaClassName(name));
            this.writer.write(58);
        }
        else {
            this.writer.write(name);
        }
        this.writer.write(10);
    }
    
    @Override
    public void visitComment(final MappedElementKind targetKind, final String comment) throws IOException {
    }
    
    private void writeArrow() throws IOException {
        this.writer.write(" -> ");
    }
    
    private void writeIndent() throws IOException {
        this.writer.write("    ");
    }
    
    private static String toJavaClassName(final String name) {
        return name.replace('/', '.');
    }
    
    private static String toJavaType(final String descriptor) {
        final StringBuilder result = new StringBuilder();
        int arrayLevel = 0;
        for (int i = 0; i < descriptor.length(); ++i) {
            switch (descriptor.charAt(i)) {
                case '[': {
                    ++arrayLevel;
                    break;
                }
                case 'B': {
                    result.append("byte");
                    break;
                }
                case 'S': {
                    result.append("short");
                    break;
                }
                case 'I': {
                    result.append("int");
                    break;
                }
                case 'J': {
                    result.append("long");
                    break;
                }
                case 'F': {
                    result.append("float");
                    break;
                }
                case 'D': {
                    result.append("double");
                    break;
                }
                case 'C': {
                    result.append("char");
                    break;
                }
                case 'Z': {
                    result.append("boolean");
                    break;
                }
                case 'V': {
                    result.append("void");
                    break;
                }
                case 'L': {
                    while (i + 1 < descriptor.length()) {
                        final char c = descriptor.charAt(++i);
                        if (c == '/') {
                            result.append('.');
                        }
                        else {
                            if (c == ';') {
                                break;
                            }
                            result.append(c);
                        }
                    }
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unknown character in descriptor: " + descriptor.charAt(i));
                }
            }
        }
        while (arrayLevel > 0) {
            result.append("[]");
            --arrayLevel;
        }
        return result.toString();
    }
}
