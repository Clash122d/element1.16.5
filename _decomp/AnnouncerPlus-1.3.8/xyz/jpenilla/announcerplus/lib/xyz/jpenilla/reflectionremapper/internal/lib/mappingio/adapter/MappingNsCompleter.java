// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.adapter;

import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.util.Map;

public final class MappingNsCompleter extends ForwardingMappingVisitor
{
    private final Map<String, String> alternatives;
    private final boolean addMissingNs;
    private int[] alternativesMapping;
    private String srcName;
    private String[] dstNames;
    private boolean relayHeaderOrMetadata;
    
    public MappingNsCompleter(final MappingVisitor next, final Map<String, String> alternatives) {
        this(next, alternatives, false);
    }
    
    public MappingNsCompleter(final MappingVisitor next, final Map<String, String> alternatives, final boolean addMissingNs) {
        super(next);
        this.alternatives = alternatives;
        this.addMissingNs = addMissingNs;
    }
    
    @Override
    public boolean visitHeader() throws IOException {
        this.relayHeaderOrMetadata = this.next.visitHeader();
        return true;
    }
    
    @Override
    public void visitNamespaces(final String srcNamespace, List<String> dstNamespaces) throws IOException {
        if (this.addMissingNs) {
            boolean copied = false;
            for (final String ns : this.alternatives.keySet()) {
                if (!ns.equals(srcNamespace)) {
                    if (dstNamespaces.contains(ns)) {
                        continue;
                    }
                    if (!copied) {
                        dstNamespaces = new ArrayList<String>(dstNamespaces);
                        copied = true;
                    }
                    dstNamespaces.add(ns);
                }
            }
        }
        final int count = dstNamespaces.size();
        this.alternativesMapping = new int[count];
        this.dstNames = new String[count];
        for (int i = 0; i < count; ++i) {
            final String src = this.alternatives.get(dstNamespaces.get(i));
            int srcIdx;
            if (src == null) {
                srcIdx = i;
            }
            else if (src.equals(srcNamespace)) {
                srcIdx = -1;
            }
            else {
                srcIdx = dstNamespaces.indexOf(src);
                if (srcIdx < 0) {
                    throw new RuntimeException("invalid alternative mapping ns " + src + ": not in " + dstNamespaces + " or " + srcNamespace);
                }
            }
            this.alternativesMapping[i] = srcIdx;
        }
        if (this.relayHeaderOrMetadata) {
            this.next.visitNamespaces(srcNamespace, dstNamespaces);
        }
    }
    
    @Override
    public void visitMetadata(final String key, @Nullable final String value) throws IOException {
        if (this.relayHeaderOrMetadata) {
            this.next.visitMetadata(key, value);
        }
    }
    
    @Override
    public boolean visitContent() throws IOException {
        this.relayHeaderOrMetadata = true;
        return this.next.visitContent();
    }
    
    @Override
    public boolean visitClass(final String srcName) throws IOException {
        this.srcName = srcName;
        return this.next.visitClass(srcName);
    }
    
    @Override
    public boolean visitField(final String srcName, @Nullable final String srcDesc) throws IOException {
        this.srcName = srcName;
        return this.next.visitField(srcName, srcDesc);
    }
    
    @Override
    public boolean visitMethod(final String srcName, @Nullable final String srcDesc) throws IOException {
        this.srcName = srcName;
        return this.next.visitMethod(srcName, srcDesc);
    }
    
    @Override
    public boolean visitMethodArg(final int argPosition, final int lvIndex, @Nullable final String srcName) throws IOException {
        this.srcName = srcName;
        return this.next.visitMethodArg(argPosition, lvIndex, srcName);
    }
    
    @Override
    public boolean visitMethodVar(final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName) throws IOException {
        this.srcName = srcName;
        return this.next.visitMethodVar(lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName);
    }
    
    @Override
    public void visitDstName(final MappedElementKind targetKind, final int namespace, final String name) {
        this.dstNames[namespace] = name;
    }
    
    @Override
    public boolean visitElementContent(final MappedElementKind targetKind) throws IOException {
    Label_0133:
        for (int i = 0; i < this.dstNames.length; ++i) {
            String name = this.dstNames[i];
            if (name == null) {
                int src = i;
                long visited = 1L << src;
                do {
                    final int newSrc = this.alternativesMapping[src];
                    if (newSrc < 0) {
                        name = this.srcName;
                        break;
                    }
                    if (newSrc == src) {
                        continue Label_0133;
                    }
                    if ((visited & 1L << newSrc) != 0x0L) {
                        continue Label_0133;
                    }
                    src = newSrc;
                    name = this.dstNames[src];
                    visited |= 1L << src;
                } while (name == null);
                assert name != null;
            }
            this.next.visitDstName(targetKind, i, name);
        }
        Arrays.fill(this.dstNames, null);
        return this.next.visitElementContent(targetKind);
    }
}
