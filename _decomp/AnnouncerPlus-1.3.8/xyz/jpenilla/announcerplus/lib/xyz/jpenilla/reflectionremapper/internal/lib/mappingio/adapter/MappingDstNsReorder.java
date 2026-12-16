// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.adapter;

import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import java.io.IOException;
import java.util.Arrays;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.util.List;

public final class MappingDstNsReorder extends ForwardingMappingVisitor
{
    private final List<String> newDstNs;
    private int[] nsMap;
    
    public MappingDstNsReorder(final MappingVisitor next, final List<String> newDstNs) {
        super(next);
        Objects.requireNonNull(newDstNs, "null newDstNs list");
        this.newDstNs = newDstNs;
    }
    
    public MappingDstNsReorder(final MappingVisitor next, final String... newDstNs) {
        this(next, Arrays.asList(newDstNs));
    }
    
    @Override
    public void visitNamespaces(final String srcNamespace, final List<String> dstNamespaces) throws IOException {
        this.nsMap = new int[dstNamespaces.size()];
        for (int i = 0; i < dstNamespaces.size(); ++i) {
            this.nsMap[i] = this.newDstNs.indexOf(dstNamespaces.get(i));
        }
        super.visitNamespaces(srcNamespace, this.newDstNs);
    }
    
    @Override
    public void visitDstName(final MappedElementKind targetKind, int namespace, final String name) throws IOException {
        namespace = this.nsMap[namespace];
        if (namespace >= 0) {
            super.visitDstName(targetKind, namespace, name);
        }
    }
    
    @Override
    public void visitDstDesc(final MappedElementKind targetKind, int namespace, final String desc) throws IOException {
        namespace = this.nsMap[namespace];
        if (namespace >= 0) {
            super.visitDstDesc(targetKind, namespace, desc);
        }
    }
}
