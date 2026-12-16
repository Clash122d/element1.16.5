// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.tiny;

import java.util.EnumSet;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.List;
import java.io.IOException;
import java.io.Writer;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingWriter;

public final class Tiny1FileWriter implements MappingWriter
{
    private static final Set<MappingFlag> flags;
    private final Writer writer;
    private String classSrcName;
    private String memberSrcName;
    private String memberSrcDesc;
    private String[] dstNames;
    
    public Tiny1FileWriter(final Writer writer) {
        this.writer = writer;
    }
    
    @Override
    public void close() throws IOException {
        this.writer.close();
    }
    
    @Override
    public Set<MappingFlag> getFlags() {
        return Tiny1FileWriter.flags;
    }
    
    @Override
    public void visitNamespaces(final String srcNamespace, final List<String> dstNamespaces) throws IOException {
        this.dstNames = new String[dstNamespaces.size()];
        this.write("v1\t");
        this.write(srcNamespace);
        for (final String dstNamespace : dstNamespaces) {
            this.writeTab();
            this.write(dstNamespace);
        }
        this.writeLn();
    }
    
    @Override
    public void visitMetadata(final String key, @Nullable final String value) throws IOException {
        switch (key) {
            case "next-intermediary-class":
            case "next-intermediary-field":
            case "next-intermediary-method": {
                this.write("# INTERMEDIARY-COUNTER ");
                switch (key) {
                    case "next-intermediary-class": {
                        this.write("class");
                        break;
                    }
                    case "next-intermediary-field": {
                        this.write("field");
                        break;
                    }
                    case "next-intermediary-method": {
                        this.write("method");
                        break;
                    }
                    default: {
                        throw new IllegalStateException();
                    }
                }
                this.write(" ");
                this.write(value);
                this.writeLn();
                break;
            }
        }
    }
    
    @Override
    public boolean visitClass(final String srcName) throws IOException {
        this.classSrcName = srcName;
        return true;
    }
    
    @Override
    public boolean visitField(final String srcName, @Nullable final String srcDesc) throws IOException {
        this.memberSrcName = srcName;
        this.memberSrcDesc = srcDesc;
        return true;
    }
    
    @Override
    public boolean visitMethod(final String srcName, @Nullable final String srcDesc) throws IOException {
        this.memberSrcName = srcName;
        this.memberSrcDesc = srcDesc;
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
    public void visitDstName(final MappedElementKind targetKind, final int namespace, final String name) {
        this.dstNames[namespace] = name;
    }
    
    @Override
    public boolean visitElementContent(final MappedElementKind targetKind) throws IOException {
        boolean found = false;
        for (final String dstName : this.dstNames) {
            if (dstName != null) {
                found = true;
                break;
            }
        }
        if (!found) {
            return true;
        }
        switch (targetKind) {
            case CLASS: {
                this.write("CLASS");
                break;
            }
            case FIELD: {
                this.write("FIELD");
                break;
            }
            case METHOD: {
                this.write("METHOD");
                break;
            }
            default: {
                throw new IllegalStateException("unexpected invocation for " + targetKind);
            }
        }
        this.writeTab();
        this.write(this.classSrcName);
        if (targetKind != MappedElementKind.CLASS) {
            this.writeTab();
            this.write(this.memberSrcDesc);
            this.writeTab();
            this.write(this.memberSrcName);
        }
        for (final String dstName : this.dstNames) {
            this.writeTab();
            if (dstName != null) {
                this.write(dstName);
            }
        }
        this.writeLn();
        Arrays.fill(this.dstNames, null);
        return targetKind == MappedElementKind.CLASS;
    }
    
    @Override
    public void visitComment(final MappedElementKind targetKind, final String comment) throws IOException {
    }
    
    private void write(final String str) throws IOException {
        this.writer.write(str);
    }
    
    private void writeLn() throws IOException {
        this.writer.write(10);
    }
    
    private void writeTab() throws IOException {
        this.writer.write(9);
    }
    
    static {
        flags = EnumSet.of(MappingFlag.NEEDS_SRC_FIELD_DESC, MappingFlag.NEEDS_SRC_METHOD_DESC);
    }
}
