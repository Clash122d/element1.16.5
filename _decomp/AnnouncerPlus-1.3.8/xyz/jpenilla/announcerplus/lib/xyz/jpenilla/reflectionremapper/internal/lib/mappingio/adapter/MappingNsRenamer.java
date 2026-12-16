// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.adapter;

import java.io.IOException;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.util.Map;

public final class MappingNsRenamer extends ForwardingMappingVisitor
{
    private final Map<String, String> nameMap;
    
    public MappingNsRenamer(final MappingVisitor next, final Map<String, String> nameMap) {
        super(next);
        Objects.requireNonNull(nameMap, "null name map");
        this.nameMap = nameMap;
    }
    
    @Override
    public void visitNamespaces(final String srcNamespace, final List<String> dstNamespaces) throws IOException {
        final String newSrcNamespace = this.nameMap.getOrDefault(srcNamespace, srcNamespace);
        final List<String> newDstNamespaces = new ArrayList<String>(dstNamespaces.size());
        for (final String ns : dstNamespaces) {
            newDstNamespaces.add(this.nameMap.getOrDefault(ns, ns));
        }
        super.visitNamespaces(newSrcNamespace, newDstNamespaces);
    }
}
