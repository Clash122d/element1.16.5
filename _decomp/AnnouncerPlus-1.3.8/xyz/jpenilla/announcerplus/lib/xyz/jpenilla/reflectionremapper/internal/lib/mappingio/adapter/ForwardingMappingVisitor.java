// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.adapter;

import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import java.util.Set;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;

public abstract class ForwardingMappingVisitor implements MappingVisitor
{
    protected final MappingVisitor next;
    
    protected ForwardingMappingVisitor(final MappingVisitor next) {
        Objects.requireNonNull(next, "null next");
        this.next = next;
    }
    
    @Override
    public Set<MappingFlag> getFlags() {
        return this.next.getFlags();
    }
    
    @Override
    public void reset() {
        this.next.reset();
    }
    
    @Override
    public boolean visitHeader() throws IOException {
        return this.next.visitHeader();
    }
    
    @Override
    public void visitNamespaces(final String srcNamespace, final List<String> dstNamespaces) throws IOException {
        this.next.visitNamespaces(srcNamespace, dstNamespaces);
    }
    
    @Override
    public void visitMetadata(final String key, @Nullable final String value) throws IOException {
        this.next.visitMetadata(key, value);
    }
    
    @Override
    public boolean visitContent() throws IOException {
        return this.next.visitContent();
    }
    
    @Override
    public boolean visitClass(final String srcName) throws IOException {
        return this.next.visitClass(srcName);
    }
    
    @Override
    public boolean visitField(final String srcName, @Nullable final String srcDesc) throws IOException {
        return this.next.visitField(srcName, srcDesc);
    }
    
    @Override
    public boolean visitMethod(final String srcName, @Nullable final String srcDesc) throws IOException {
        return this.next.visitMethod(srcName, srcDesc);
    }
    
    @Override
    public boolean visitMethodArg(final int argPosition, final int lvIndex, @Nullable final String srcName) throws IOException {
        return this.next.visitMethodArg(argPosition, lvIndex, srcName);
    }
    
    @Override
    public boolean visitMethodVar(final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName) throws IOException {
        return this.next.visitMethodVar(lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName);
    }
    
    @Override
    public boolean visitEnd() throws IOException {
        return this.next.visitEnd();
    }
    
    @Override
    public void visitDstName(final MappedElementKind targetKind, final int namespace, final String name) throws IOException {
        this.next.visitDstName(targetKind, namespace, name);
    }
    
    @Override
    public void visitDstDesc(final MappedElementKind targetKind, final int namespace, final String desc) throws IOException {
        this.next.visitDstDesc(targetKind, namespace, desc);
    }
    
    @Override
    public boolean visitElementContent(final MappedElementKind targetKind) throws IOException {
        return this.next.visitElementContent(targetKind);
    }
    
    @Override
    public void visitComment(final MappedElementKind targetKind, final String comment) throws IOException {
        this.next.visitComment(targetKind, comment);
    }
}
