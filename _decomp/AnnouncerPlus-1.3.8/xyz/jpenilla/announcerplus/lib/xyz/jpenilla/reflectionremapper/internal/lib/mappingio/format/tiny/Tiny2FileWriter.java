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

public final class Tiny2FileWriter implements MappingWriter
{
    private static final Set<MappingFlag> flags;
    private final Writer writer;
    private boolean escapeNames;
    private boolean wroteEscapedNamesProperty;
    private String[] dstNames;
    
    public Tiny2FileWriter(final Writer writer, final boolean escapeNames) {
        this.writer = writer;
        this.escapeNames = escapeNames;
    }
    
    @Override
    public void close() throws IOException {
        this.writer.close();
    }
    
    @Override
    public Set<MappingFlag> getFlags() {
        return Tiny2FileWriter.flags;
    }
    
    @Override
    public void visitNamespaces(final String srcNamespace, final List<String> dstNamespaces) throws IOException {
        this.dstNames = new String[dstNamespaces.size()];
        this.write("tiny\t2\t0\t");
        this.write(srcNamespace);
        for (final String dstNamespace : dstNamespaces) {
            this.writeTab();
            this.write(dstNamespace);
        }
        this.writeLn();
    }
    
    @Override
    public void visitMetadata(final String key, @Nullable final String value) throws IOException {
        if (key.equals("escaped-names")) {
            this.escapeNames = true;
            this.wroteEscapedNamesProperty = true;
        }
        this.writeTab();
        this.write(key);
        if (value != null) {
            this.writeTab();
            this.write(value);
        }
        this.writeLn();
    }
    
    @Override
    public boolean visitContent() throws IOException {
        if (this.escapeNames && !this.wroteEscapedNamesProperty) {
            this.write("\t");
            this.write("escaped-names");
            this.writeLn();
        }
        return true;
    }
    
    @Override
    public boolean visitClass(final String srcName) throws IOException {
        this.write("c\t");
        this.writeName(srcName);
        return true;
    }
    
    @Override
    public boolean visitField(final String srcName, @Nullable final String srcDesc) throws IOException {
        this.write("\tf\t");
        this.writeName(srcDesc);
        this.writeTab();
        this.writeName(srcName);
        return true;
    }
    
    @Override
    public boolean visitMethod(final String srcName, @Nullable final String srcDesc) throws IOException {
        this.write("\tm\t");
        this.writeName(srcDesc);
        this.writeTab();
        this.writeName(srcName);
        return true;
    }
    
    @Override
    public boolean visitMethodArg(final int argPosition, final int lvIndex, @Nullable final String srcName) throws IOException {
        this.write("\t\tp\t");
        this.write(lvIndex);
        this.writeTab();
        if (srcName != null) {
            this.writeName(srcName);
        }
        return true;
    }
    
    @Override
    public boolean visitMethodVar(final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName) throws IOException {
        this.write("\t\tv\t");
        this.write(lvIndex);
        this.writeTab();
        this.write(startOpIdx);
        this.writeTab();
        this.write(Math.max(lvtRowIndex, -1));
        this.writeTab();
        if (srcName != null) {
            this.writeName(srcName);
        }
        return true;
    }
    
    @Override
    public void visitDstName(final MappedElementKind targetKind, final int namespace, final String name) {
        this.dstNames[namespace] = name;
    }
    
    @Override
    public boolean visitElementContent(final MappedElementKind targetKind) throws IOException {
        for (final String dstName : this.dstNames) {
            this.writeTab();
            if (dstName != null) {
                this.writeName(dstName);
            }
        }
        this.writeLn();
        Arrays.fill(this.dstNames, null);
        return true;
    }
    
    @Override
    public void visitComment(final MappedElementKind targetKind, final String comment) throws IOException {
        this.writeTabs(targetKind.level);
        this.write("\tc\t");
        this.writeEscaped(comment);
        this.writeLn();
    }
    
    private void write(final String str) throws IOException {
        this.writer.write(str);
    }
    
    private void write(final int i) throws IOException {
        this.write(Integer.toString(i));
    }
    
    private void writeEscaped(final String str) throws IOException {
        Tiny2Util.writeEscaped(str, this.writer);
    }
    
    private void writeName(final String str) throws IOException {
        if (this.escapeNames) {
            this.writeEscaped(str);
        }
        else {
            this.write(str);
        }
    }
    
    private void writeLn() throws IOException {
        this.writer.write(10);
    }
    
    private void writeTab() throws IOException {
        this.writer.write(9);
    }
    
    private void writeTabs(final int count) throws IOException {
        for (int i = 0; i < count; ++i) {
            this.writer.write(9);
        }
    }
    
    static {
        flags = EnumSet.of(MappingFlag.NEEDS_HEADER_METADATA, MappingFlag.NEEDS_METADATA_UNIQUENESS, MappingFlag.NEEDS_ELEMENT_UNIQUENESS, MappingFlag.NEEDS_SRC_FIELD_DESC, MappingFlag.NEEDS_SRC_METHOD_DESC);
    }
}
