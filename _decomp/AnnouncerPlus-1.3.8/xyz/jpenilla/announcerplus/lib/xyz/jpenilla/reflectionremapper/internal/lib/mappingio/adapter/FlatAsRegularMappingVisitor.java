// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.adapter;

import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import java.util.Arrays;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.FlatMappingVisitor;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;

public final class FlatAsRegularMappingVisitor implements MappingVisitor
{
    private final FlatMappingVisitor next;
    private String srcClsName;
    private String srcMemberName;
    private String srcMemberDesc;
    private String srcMemberSubName;
    private int argIdx;
    private int lvIndex;
    private int startOpIdx;
    private int endOpIdx;
    private String[] dstNames;
    private String[] dstClassNames;
    private String[] dstMemberNames;
    private String[] dstMemberDescs;
    
    public FlatAsRegularMappingVisitor(final FlatMappingVisitor out) {
        this.next = out;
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
        final int count = dstNamespaces.size();
        this.dstNames = new String[count];
        final Set<MappingFlag> flags = this.next.getFlags();
        if (flags.contains(MappingFlag.NEEDS_ELEMENT_UNIQUENESS)) {
            this.dstClassNames = new String[count];
            this.dstMemberNames = new String[count];
        }
        else {
            final String[] array = null;
            this.dstMemberNames = array;
            this.dstClassNames = array;
        }
        this.dstMemberDescs = (String[])((flags.contains(MappingFlag.NEEDS_DST_FIELD_DESC) || flags.contains(MappingFlag.NEEDS_DST_METHOD_DESC)) ? new String[count] : null);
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
    public boolean visitClass(final String srcName) {
        this.srcClsName = srcName;
        Arrays.fill(this.dstNames, null);
        if (this.dstClassNames != null) {
            Arrays.fill(this.dstClassNames, null);
        }
        return true;
    }
    
    @Override
    public boolean visitField(final String srcName, @Nullable final String srcDesc) {
        this.srcMemberName = srcName;
        this.srcMemberDesc = srcDesc;
        Arrays.fill(this.dstNames, null);
        if (this.dstMemberNames != null) {
            Arrays.fill(this.dstMemberNames, null);
        }
        if (this.dstMemberDescs != null) {
            Arrays.fill(this.dstMemberDescs, null);
        }
        return true;
    }
    
    @Override
    public boolean visitMethod(final String srcName, @Nullable final String srcDesc) {
        this.srcMemberName = srcName;
        this.srcMemberDesc = srcDesc;
        Arrays.fill(this.dstNames, null);
        if (this.dstMemberNames != null) {
            Arrays.fill(this.dstMemberNames, null);
        }
        if (this.dstMemberDescs != null) {
            Arrays.fill(this.dstMemberDescs, null);
        }
        return true;
    }
    
    @Override
    public boolean visitMethodArg(final int argPosition, final int lvIndex, @Nullable final String srcName) {
        this.srcMemberSubName = srcName;
        this.argIdx = argPosition;
        this.lvIndex = lvIndex;
        Arrays.fill(this.dstNames, null);
        return true;
    }
    
    @Override
    public boolean visitMethodVar(final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName) {
        this.srcMemberSubName = srcName;
        this.argIdx = lvtRowIndex;
        this.lvIndex = lvIndex;
        this.startOpIdx = startOpIdx;
        this.endOpIdx = endOpIdx;
        Arrays.fill(this.dstNames, null);
        return true;
    }
    
    @Override
    public boolean visitEnd() throws IOException {
        return this.next.visitEnd();
    }
    
    @Override
    public void visitDstName(final MappedElementKind targetKind, final int namespace, final String name) {
        this.dstNames[namespace] = name;
    }
    
    @Override
    public void visitDstDesc(final MappedElementKind targetKind, final int namespace, final String desc) {
        if (this.dstMemberDescs != null) {
            this.dstMemberDescs[namespace] = desc;
        }
    }
    
    @Override
    public boolean visitElementContent(final MappedElementKind targetKind) throws IOException {
        boolean relay = false;
        switch (targetKind) {
            case CLASS: {
                relay = this.next.visitClass(this.srcClsName, this.dstNames);
                if (relay && this.dstClassNames != null) {
                    System.arraycopy(this.dstNames, 0, this.dstClassNames, 0, this.dstNames.length);
                    break;
                }
                break;
            }
            case FIELD: {
                relay = this.next.visitField(this.srcClsName, this.srcMemberName, this.srcMemberDesc, this.dstClassNames, this.dstNames, this.dstMemberDescs);
                if (relay && this.dstMemberNames != null) {
                    System.arraycopy(this.dstNames, 0, this.dstMemberNames, 0, this.dstNames.length);
                    break;
                }
                break;
            }
            case METHOD: {
                relay = this.next.visitMethod(this.srcClsName, this.srcMemberName, this.srcMemberDesc, this.dstClassNames, this.dstNames, this.dstMemberDescs);
                if (relay && this.dstMemberNames != null) {
                    System.arraycopy(this.dstNames, 0, this.dstMemberNames, 0, this.dstNames.length);
                    break;
                }
                break;
            }
            case METHOD_ARG: {
                relay = this.next.visitMethodArg(this.srcClsName, this.srcMemberName, this.srcMemberDesc, this.argIdx, this.lvIndex, this.srcMemberSubName, this.dstClassNames, this.dstMemberNames, this.dstMemberDescs, this.dstNames);
                break;
            }
            case METHOD_VAR: {
                relay = this.next.visitMethodVar(this.srcClsName, this.srcMemberName, this.srcMemberDesc, this.argIdx, this.lvIndex, this.startOpIdx, this.endOpIdx, this.srcMemberSubName, this.dstClassNames, this.dstMemberNames, this.dstMemberDescs, this.dstNames);
                break;
            }
            default: {
                throw new IllegalStateException();
            }
        }
        return relay;
    }
    
    @Override
    public void visitComment(final MappedElementKind targetKind, final String comment) throws IOException {
        switch (targetKind) {
            case CLASS: {
                this.next.visitClassComment(this.srcClsName, this.dstClassNames, comment);
                break;
            }
            case FIELD: {
                this.next.visitFieldComment(this.srcClsName, this.srcMemberName, this.srcMemberDesc, this.dstClassNames, this.dstMemberNames, this.dstMemberDescs, comment);
                break;
            }
            case METHOD: {
                this.next.visitMethodComment(this.srcClsName, this.srcMemberName, this.srcMemberDesc, this.dstClassNames, this.dstMemberNames, this.dstMemberDescs, comment);
                break;
            }
            case METHOD_ARG: {
                this.next.visitMethodArgComment(this.srcClsName, this.srcMemberName, this.srcMemberDesc, this.argIdx, this.lvIndex, this.srcMemberSubName, this.dstClassNames, this.dstMemberNames, this.dstMemberDescs, this.dstNames, comment);
                break;
            }
            case METHOD_VAR: {
                this.next.visitMethodVarComment(this.srcClsName, this.srcMemberName, this.srcMemberDesc, this.argIdx, this.lvIndex, this.startOpIdx, this.endOpIdx, this.srcMemberSubName, this.dstClassNames, this.dstMemberNames, this.dstMemberDescs, this.dstNames, comment);
                break;
            }
        }
    }
}
