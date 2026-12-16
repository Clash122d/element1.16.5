// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.adapter;

import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingUtil;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import org.jetbrains.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.util.Collection;
import java.util.EnumSet;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import java.util.Set;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.util.Map;

public final class MappingSourceNsSwitch extends ForwardingMappingVisitor
{
    private final String newSourceNsName;
    private final boolean dropMissingNewSrcName;
    private int newSourceNs;
    private String oldSourceNsName;
    private final Map<String, String> classMap;
    private boolean classMapReady;
    private boolean passThrough;
    private boolean relayHeaderOrMetadata;
    private String srcName;
    private String srcDesc;
    private int argIdx;
    private int lvIndex;
    private int startOpIdx;
    private int endOpIdx;
    private String[] dstNames;
    private String[] dstDescs;
    
    public MappingSourceNsSwitch(final MappingVisitor next, final String newSourceNs) {
        this(next, newSourceNs, false);
    }
    
    public MappingSourceNsSwitch(final MappingVisitor next, final String newSourceNs, final boolean dropMissingNewSrcName) {
        super(next);
        this.classMap = new HashMap<String, String>();
        this.newSourceNsName = newSourceNs;
        this.dropMissingNewSrcName = dropMissingNewSrcName;
    }
    
    @Override
    public Set<MappingFlag> getFlags() {
        if (this.passThrough) {
            return this.next.getFlags();
        }
        final Set<MappingFlag> ret = EnumSet.noneOf(MappingFlag.class);
        ret.addAll(this.next.getFlags());
        ret.add(MappingFlag.NEEDS_MULTIPLE_PASSES);
        ret.add(MappingFlag.NEEDS_ELEMENT_UNIQUENESS);
        return ret;
    }
    
    @Override
    public void reset() {
        this.classMapReady = false;
        this.passThrough = false;
        this.classMap.clear();
        this.next.reset();
    }
    
    @Override
    public boolean visitHeader() throws IOException {
        return !this.classMapReady || this.next.visitHeader();
    }
    
    @Override
    public void visitNamespaces(final String srcNamespace, final List<String> dstNamespaces) throws IOException {
        if (!this.classMapReady) {
            if (srcNamespace.equals(this.newSourceNsName)) {
                this.classMapReady = true;
                this.passThrough = true;
                this.relayHeaderOrMetadata = this.next.visitHeader();
                if (this.relayHeaderOrMetadata) {
                    this.next.visitNamespaces(srcNamespace, dstNamespaces);
                }
            }
            else {
                this.newSourceNs = dstNamespaces.indexOf(this.newSourceNsName);
                if (this.newSourceNs < 0) {
                    throw new RuntimeException("invalid new source ns " + this.newSourceNsName + ": not in " + dstNamespaces + " or " + srcNamespace);
                }
                this.oldSourceNsName = srcNamespace;
                final int count = dstNamespaces.size();
                this.dstNames = new String[count];
            }
        }
        else {
            this.relayHeaderOrMetadata = true;
            final List<String> newDstNamespaces = new ArrayList<String>(dstNamespaces);
            newDstNamespaces.set(this.newSourceNs, this.oldSourceNsName);
            this.next.visitNamespaces(this.newSourceNsName, newDstNamespaces);
            final Set<MappingFlag> flags = this.next.getFlags();
            if (flags.contains(MappingFlag.NEEDS_DST_FIELD_DESC) || flags.contains(MappingFlag.NEEDS_DST_METHOD_DESC)) {
                this.dstDescs = new String[dstNamespaces.size()];
            }
            else {
                this.dstDescs = null;
            }
        }
    }
    
    @Override
    public void visitMetadata(final String key, @Nullable final String value) throws IOException {
        if (this.classMapReady && this.relayHeaderOrMetadata) {
            this.next.visitMetadata(key, value);
        }
    }
    
    @Override
    public boolean visitContent() throws IOException {
        if (!this.classMapReady) {
            return true;
        }
        this.relayHeaderOrMetadata = true;
        return this.next.visitContent();
    }
    
    @Override
    public boolean visitClass(final String srcName) throws IOException {
        if (this.passThrough) {
            return this.next.visitClass(srcName);
        }
        this.srcName = srcName;
        return true;
    }
    
    @Override
    public boolean visitField(final String srcName, @Nullable final String srcDesc) throws IOException {
        assert this.classMapReady;
        if (this.passThrough) {
            return this.next.visitField(srcName, srcDesc);
        }
        this.srcName = srcName;
        this.srcDesc = srcDesc;
        return true;
    }
    
    @Override
    public boolean visitMethod(final String srcName, @Nullable final String srcDesc) throws IOException {
        assert this.classMapReady;
        if (this.passThrough) {
            return this.next.visitMethod(srcName, srcDesc);
        }
        this.srcName = srcName;
        this.srcDesc = srcDesc;
        return true;
    }
    
    @Override
    public boolean visitMethodArg(final int argPosition, final int lvIndex, @Nullable final String srcName) throws IOException {
        assert this.classMapReady;
        if (this.passThrough) {
            return this.next.visitMethodArg(argPosition, lvIndex, srcName);
        }
        this.srcName = srcName;
        this.argIdx = argPosition;
        this.lvIndex = lvIndex;
        return true;
    }
    
    @Override
    public boolean visitMethodVar(final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName) throws IOException {
        assert this.classMapReady;
        if (this.passThrough) {
            return this.next.visitMethodVar(lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName);
        }
        this.srcName = srcName;
        this.argIdx = lvtRowIndex;
        this.lvIndex = lvIndex;
        this.startOpIdx = startOpIdx;
        this.endOpIdx = endOpIdx;
        return true;
    }
    
    @Override
    public boolean visitEnd() throws IOException {
        if (!this.classMapReady) {
            this.classMapReady = true;
            return false;
        }
        return this.next.visitEnd();
    }
    
    @Override
    public void visitDstName(final MappedElementKind targetKind, final int namespace, final String name) throws IOException {
        if (!this.classMapReady) {
            if (namespace == this.newSourceNs) {
                this.classMap.put(this.srcName, name);
            }
            return;
        }
        if (this.passThrough) {
            this.next.visitDstName(targetKind, namespace, name);
            return;
        }
        if (namespace >= this.dstNames.length) {
            throw new IllegalArgumentException("out of bounds namespace");
        }
        this.dstNames[namespace] = name;
    }
    
    @Override
    public void visitDstDesc(final MappedElementKind targetKind, final int namespace, final String desc) throws IOException {
        if (this.passThrough) {
            this.next.visitDstDesc(targetKind, namespace, desc);
        }
        else if (this.classMapReady && this.dstDescs != null) {
            this.dstDescs[namespace] = desc;
        }
    }
    
    @Override
    public boolean visitElementContent(final MappedElementKind targetKind) throws IOException {
        if (!this.classMapReady) {
            return false;
        }
        if (this.passThrough) {
            return this.next.visitElementContent(targetKind);
        }
        String dstName = this.dstNames[this.newSourceNs];
        if (dstName == null && targetKind != MappedElementKind.METHOD_ARG && targetKind != MappedElementKind.METHOD_VAR) {
            if (this.dropMissingNewSrcName && !this.srcName.startsWith("<")) {
                Arrays.fill(this.dstNames, null);
                if (this.dstDescs != null) {
                    Arrays.fill(this.dstDescs, null);
                }
                return false;
            }
            dstName = this.srcName;
        }
        boolean relay = false;
        switch (targetKind) {
            case CLASS: {
                relay = this.next.visitClass(dstName);
                break;
            }
            case FIELD: {
                relay = this.next.visitField(dstName, (this.srcDesc != null) ? MappingUtil.mapDesc(this.srcDesc, this.classMap) : null);
                break;
            }
            case METHOD: {
                relay = this.next.visitMethod(dstName, (this.srcDesc != null) ? MappingUtil.mapDesc(this.srcDesc, this.classMap) : null);
                break;
            }
            case METHOD_ARG: {
                relay = this.next.visitMethodArg(this.argIdx, this.lvIndex, dstName);
                break;
            }
            case METHOD_VAR: {
                relay = this.next.visitMethodVar(this.argIdx, this.lvIndex, this.startOpIdx, this.endOpIdx, dstName);
                break;
            }
            default: {
                throw new IllegalStateException();
            }
        }
        if (relay) {
            final boolean sendDesc = this.dstDescs != null && this.srcDesc != null && (targetKind == MappedElementKind.FIELD || targetKind == MappedElementKind.METHOD);
            for (int i = 0; i < this.dstNames.length; ++i) {
                if (i == this.newSourceNs) {
                    this.next.visitDstName(targetKind, i, this.srcName);
                    if (sendDesc) {
                        this.next.visitDstDesc(targetKind, i, this.srcDesc);
                    }
                }
                else {
                    final String name = this.dstNames[i];
                    if (name != null) {
                        this.next.visitDstName(targetKind, i, name);
                    }
                    if (sendDesc) {
                        final String desc = this.dstDescs[i];
                        if (desc != null) {
                            this.next.visitDstDesc(targetKind, i, desc);
                        }
                    }
                }
            }
            relay = this.next.visitElementContent(targetKind);
        }
        Arrays.fill(this.dstNames, null);
        if (this.dstDescs != null) {
            Arrays.fill(this.dstDescs, null);
        }
        return relay;
    }
}
