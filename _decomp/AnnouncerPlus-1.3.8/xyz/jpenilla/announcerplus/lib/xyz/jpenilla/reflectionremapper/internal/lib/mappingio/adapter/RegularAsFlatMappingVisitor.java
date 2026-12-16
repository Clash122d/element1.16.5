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
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.FlatMappingVisitor;

public final class RegularAsFlatMappingVisitor implements FlatMappingVisitor
{
    private final MappingVisitor next;
    private boolean relayDstFieldDescs;
    private boolean relayDstMethodDescs;
    private String lastClass;
    private boolean relayLastClass;
    private String lastMemberName;
    private String lastMemberDesc;
    private boolean lastMemberIsField;
    private boolean relayLastMember;
    private int lastArgPosition;
    private int lastLvIndex;
    private int lastStartOpIdx;
    private boolean lastMethodSubIsArg;
    private boolean relayLastMethodSub;
    
    public RegularAsFlatMappingVisitor(final MappingVisitor next) {
        this.next = next;
    }
    
    @Override
    public Set<MappingFlag> getFlags() {
        return this.next.getFlags();
    }
    
    @Override
    public void reset() {
        this.lastClass = null;
        final String s = null;
        this.lastMemberDesc = s;
        this.lastMemberName = s;
        final int lastArgPosition = -1;
        this.lastStartOpIdx = lastArgPosition;
        this.lastLvIndex = lastArgPosition;
        this.lastArgPosition = lastArgPosition;
        this.next.reset();
    }
    
    @Override
    public boolean visitHeader() throws IOException {
        return this.next.visitHeader();
    }
    
    @Override
    public void visitNamespaces(final String srcNamespace, final List<String> dstNamespaces) throws IOException {
        this.next.visitNamespaces(srcNamespace, dstNamespaces);
        final Set<MappingFlag> flags = this.next.getFlags();
        this.relayDstFieldDescs = flags.contains(MappingFlag.NEEDS_DST_FIELD_DESC);
        this.relayDstMethodDescs = flags.contains(MappingFlag.NEEDS_DST_METHOD_DESC);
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
    public boolean visitClass(final String srcName, final String[] dstNames) throws IOException {
        return this.visitClass(srcName, dstNames, null);
    }
    
    @Override
    public boolean visitClass(final String srcName, final String dstName) throws IOException {
        return this.visitClass(srcName, null, dstName);
    }
    
    private boolean visitClass(final String srcName, @Nullable final String[] dstNames, @Nullable final String dstName) throws IOException {
        if (!srcName.equals(this.lastClass)) {
            this.lastClass = srcName;
            final String s = null;
            this.lastMemberDesc = s;
            this.lastMemberName = s;
            final int lastArgPosition = -1;
            this.lastStartOpIdx = lastArgPosition;
            this.lastLvIndex = lastArgPosition;
            this.lastArgPosition = lastArgPosition;
            this.relayLastClass = (this.next.visitClass(srcName) && this.visitDstNames(MappedElementKind.CLASS, dstNames, dstName));
        }
        return this.relayLastClass;
    }
    
    @Override
    public void visitClassComment(final String srcName, @Nullable final String[] dstNames, final String comment) throws IOException {
        if (!this.visitClass(srcName, dstNames, null)) {
            return;
        }
        this.next.visitComment(MappedElementKind.CLASS, comment);
    }
    
    @Override
    public void visitClassComment(final String srcName, @Nullable final String dstName, final String comment) throws IOException {
        if (!this.visitClass(srcName, null, dstName)) {
            return;
        }
        this.next.visitComment(MappedElementKind.CLASS, comment);
    }
    
    @Override
    public boolean visitField(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String[] dstClsNames, final String[] dstNames, @Nullable final String[] dstDescs) throws IOException {
        return this.visitField(srcClsName, srcName, srcDesc, dstClsNames, dstNames, dstDescs, null, null, null);
    }
    
    @Override
    public boolean visitField(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String dstClsName, final String dstName, @Nullable final String dstDesc) throws IOException {
        return this.visitField(srcClsName, srcName, srcDesc, null, null, null, dstClsName, dstName, dstDesc);
    }
    
    private boolean visitField(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String[] dstClsNames, @Nullable final String[] dstNames, @Nullable final String[] dstDescs, @Nullable final String dstClsName, @Nullable final String dstName, @Nullable final String dstDesc) throws IOException {
        if (!this.visitClass(srcClsName, dstClsNames, dstClsName)) {
            return false;
        }
        if (!this.lastMemberIsField || !srcName.equals(this.lastMemberName) || (srcDesc != null && !srcDesc.equals(this.lastMemberDesc))) {
            this.lastMemberName = srcName;
            this.lastMemberDesc = srcDesc;
            this.lastMemberIsField = true;
            final int lastArgPosition = -1;
            this.lastStartOpIdx = lastArgPosition;
            this.lastLvIndex = lastArgPosition;
            this.lastArgPosition = lastArgPosition;
            this.relayLastMember = (this.next.visitField(srcName, srcDesc) && this.visitDstNamesDescs(MappedElementKind.FIELD, dstNames, dstDescs, dstName, dstDesc));
        }
        return this.relayLastMember;
    }
    
    @Override
    public void visitFieldComment(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String[] dstClsNames, @Nullable final String[] dstNames, @Nullable final String[] dstDescs, final String comment) throws IOException {
        if (!this.visitField(srcClsName, srcName, srcDesc, dstClsNames, dstNames, dstDescs, null, null, null)) {
            return;
        }
        this.next.visitComment(MappedElementKind.FIELD, comment);
    }
    
    @Override
    public void visitFieldComment(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String dstClsName, @Nullable final String dstName, @Nullable final String dstDesc, final String comment) throws IOException {
        if (!this.visitField(srcClsName, srcName, srcDesc, null, null, null, dstClsName, dstName, dstDesc)) {
            return;
        }
        this.next.visitComment(MappedElementKind.FIELD, comment);
    }
    
    @Override
    public boolean visitMethod(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String[] dstClsNames, final String[] dstNames, @Nullable final String[] dstDescs) throws IOException {
        return this.visitMethod(srcClsName, srcName, srcDesc, dstClsNames, dstNames, dstDescs, null, null, null);
    }
    
    @Override
    public boolean visitMethod(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String dstClsName, final String dstName, @Nullable final String dstDesc) throws IOException {
        return this.visitMethod(srcClsName, srcName, srcDesc, null, null, null, dstClsName, dstName, dstDesc);
    }
    
    private boolean visitMethod(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String[] dstClsNames, @Nullable final String[] dstNames, @Nullable final String[] dstDescs, @Nullable final String dstClsName, @Nullable final String dstName, @Nullable final String dstDesc) throws IOException {
        if (!this.visitClass(srcClsName, dstClsNames, dstClsName)) {
            return false;
        }
        if (this.lastMemberIsField || !srcName.equals(this.lastMemberName) || (srcDesc != null && !srcDesc.equals(this.lastMemberDesc))) {
            this.lastMemberName = srcName;
            this.lastMemberDesc = srcDesc;
            this.lastMemberIsField = false;
            final int lastArgPosition = -1;
            this.lastStartOpIdx = lastArgPosition;
            this.lastLvIndex = lastArgPosition;
            this.lastArgPosition = lastArgPosition;
            this.relayLastMember = (this.next.visitMethod(srcName, srcDesc) && this.visitDstNamesDescs(MappedElementKind.METHOD, dstNames, dstDescs, dstName, dstDesc));
        }
        return this.relayLastMember;
    }
    
    @Override
    public void visitMethodComment(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String[] dstClsNames, @Nullable final String[] dstNames, @Nullable final String[] dstDescs, final String comment) throws IOException {
        if (!this.visitMethod(srcClsName, srcName, srcDesc, dstClsNames, dstNames, dstDescs, null, null, null)) {
            return;
        }
        this.next.visitComment(MappedElementKind.METHOD, comment);
    }
    
    @Override
    public void visitMethodComment(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String dstClsName, @Nullable final String dstName, @Nullable final String dstDesc, final String comment) throws IOException {
        if (!this.visitMethod(srcClsName, srcName, srcDesc, null, null, null, dstClsName, dstName, dstDesc)) {
            return;
        }
        this.next.visitComment(MappedElementKind.METHOD, comment);
    }
    
    @Override
    public boolean visitMethodArg(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int argPosition, final int lvIndex, @Nullable final String srcArgName, @Nullable final String[] dstClsNames, @Nullable final String[] dstMethodNames, @Nullable final String[] dstMethodDescs, final String[] dstArgNames) throws IOException {
        return this.visitMethodArg(srcClsName, srcMethodName, srcMethodDesc, argPosition, lvIndex, srcArgName, dstClsNames, dstMethodNames, dstMethodDescs, dstArgNames, null, null, null, null);
    }
    
    @Override
    public boolean visitMethodArg(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int argPosition, final int lvIndex, @Nullable final String srcArgName, @Nullable final String dstClsName, @Nullable final String dstMethodName, @Nullable final String dstMethodDesc, final String dstArgName) throws IOException {
        return this.visitMethodArg(srcClsName, srcMethodName, srcMethodDesc, argPosition, lvIndex, srcArgName, null, null, null, null, dstClsName, dstMethodName, dstMethodDesc, dstArgName);
    }
    
    private boolean visitMethodArg(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int argPosition, final int lvIndex, @Nullable final String srcName, @Nullable final String[] dstClsNames, @Nullable final String[] dstMethodNames, @Nullable final String[] dstMethodDescs, @Nullable final String[] dstNames, @Nullable final String dstClsName, @Nullable final String dstMethodName, @Nullable final String dstMethodDesc, @Nullable final String dstName) throws IOException {
        if (!this.visitMethod(srcClsName, srcMethodName, srcMethodDesc, dstClsNames, dstMethodNames, dstMethodDescs, dstClsName, dstMethodName, dstMethodDesc)) {
            return false;
        }
        if (!this.lastMethodSubIsArg || argPosition != this.lastArgPosition || lvIndex != this.lastLvIndex) {
            this.lastArgPosition = argPosition;
            this.lastLvIndex = lvIndex;
            this.lastMethodSubIsArg = true;
            this.relayLastMethodSub = (this.next.visitMethodArg(argPosition, lvIndex, srcName) && this.visitDstNames(MappedElementKind.METHOD_ARG, dstNames, dstName));
        }
        return this.relayLastMethodSub;
    }
    
    @Override
    public void visitMethodArgComment(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int argPosition, final int lvIndex, @Nullable final String srcArgName, @Nullable final String[] dstClsNames, @Nullable final String[] dstMethodNames, @Nullable final String[] dstMethodDescs, @Nullable final String[] dstArgNames, final String comment) throws IOException {
        if (!this.visitMethodArg(srcClsName, srcMethodName, srcMethodDesc, argPosition, lvIndex, srcArgName, dstClsNames, dstMethodNames, dstMethodDescs, dstArgNames, null, null, null, null)) {
            return;
        }
        this.next.visitComment(MappedElementKind.METHOD_ARG, comment);
    }
    
    @Override
    public void visitMethodArgComment(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int argPosition, final int lvIndex, @Nullable final String srcArgName, @Nullable final String dstClsName, @Nullable final String dstMethodName, @Nullable final String dstMethodDesc, @Nullable final String dstArgName, final String comment) throws IOException {
        if (!this.visitMethodArg(srcClsName, srcMethodName, srcMethodDesc, argPosition, lvIndex, srcArgName, null, null, null, null, dstClsName, dstMethodName, dstMethodDesc, dstArgName)) {
            return;
        }
        this.next.visitComment(MappedElementKind.METHOD_ARG, comment);
    }
    
    @Override
    public boolean visitMethodVar(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcVarName, @Nullable final String[] dstClsNames, @Nullable final String[] dstMethodNames, @Nullable final String[] dstMethodDescs, final String[] dstVarNames) throws IOException {
        return this.visitMethodVar(srcClsName, srcMethodName, srcMethodDesc, lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcVarName, dstClsNames, dstMethodNames, dstMethodDescs, dstVarNames, null, null, null, null);
    }
    
    @Override
    public boolean visitMethodVar(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcVarName, @Nullable final String dstClsName, @Nullable final String dstMethodName, @Nullable final String dstMethodDesc, final String dstVarName) throws IOException {
        return this.visitMethodVar(srcClsName, srcMethodName, srcMethodDesc, lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcVarName, null, null, null, null, dstClsName, dstMethodName, dstMethodDesc, dstVarName);
    }
    
    private boolean visitMethodVar(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName, @Nullable final String[] dstClsNames, @Nullable final String[] dstMethodNames, @Nullable final String[] dstMethodDescs, @Nullable final String[] dstNames, @Nullable final String dstClsName, @Nullable final String dstMethodName, @Nullable final String dstMethodDesc, @Nullable final String dstName) throws IOException {
        if (!this.visitMethod(srcClsName, srcMethodName, srcMethodDesc, dstClsNames, dstMethodNames, dstMethodDescs, dstClsName, dstMethodName, dstMethodDesc)) {
            return false;
        }
        if (this.lastMethodSubIsArg || lvtRowIndex != this.lastArgPosition || lvIndex != this.lastLvIndex || startOpIdx != this.lastStartOpIdx) {
            this.lastArgPosition = lvtRowIndex;
            this.lastLvIndex = lvIndex;
            this.lastStartOpIdx = startOpIdx;
            this.lastMethodSubIsArg = false;
            this.relayLastMethodSub = (this.next.visitMethodVar(lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName) && this.visitDstNames(MappedElementKind.METHOD_VAR, dstNames, dstName));
        }
        return this.relayLastMethodSub;
    }
    
    @Override
    public void visitMethodVarComment(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcVarName, @Nullable final String[] dstClsNames, @Nullable final String[] dstMethodNames, @Nullable final String[] dstMethodDescs, @Nullable final String[] dstVarNames, final String comment) throws IOException {
        if (!this.visitMethodVar(srcClsName, srcMethodName, srcMethodDesc, lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcVarName, dstClsNames, dstMethodNames, dstMethodDescs, dstVarNames, null, null, null, null)) {
            return;
        }
        this.next.visitComment(MappedElementKind.METHOD_VAR, comment);
    }
    
    @Override
    public void visitMethodVarComment(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcVarName, @Nullable final String dstClsName, @Nullable final String dstMethodName, @Nullable final String dstMethodDesc, @Nullable final String dstVarName, final String comment) throws IOException {
        if (!this.visitMethodVar(srcClsName, srcMethodName, srcMethodDesc, lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcVarName, null, null, null, null, dstClsName, dstMethodName, dstMethodDesc, dstVarName)) {
            return;
        }
        this.next.visitComment(MappedElementKind.METHOD_VAR, comment);
    }
    
    @Override
    public boolean visitEnd() throws IOException {
        return this.next.visitEnd();
    }
    
    private boolean visitDstNames(final MappedElementKind targetKind, @Nullable final String[] dstNames, @Nullable final String dstName) throws IOException {
        if (dstNames != null) {
            for (int i = 0; i < dstNames.length; ++i) {
                final String name = dstNames[i];
                if (name != null) {
                    this.next.visitDstName(targetKind, i, name);
                }
            }
        }
        else if (dstName != null) {
            this.next.visitDstName(targetKind, 0, dstName);
        }
        return this.next.visitElementContent(targetKind);
    }
    
    private boolean visitDstNamesDescs(final MappedElementKind targetKind, @Nullable final String[] dstNames, @Nullable final String[] dstDescs, @Nullable final String dstName, @Nullable final String dstDesc) throws IOException {
        final boolean relayMemberDesc = (targetKind == MappedElementKind.FIELD && this.relayDstFieldDescs) || (targetKind != MappedElementKind.FIELD && this.relayDstMethodDescs);
        if (dstNames != null || dstDescs != null) {
            if (dstNames != null) {
                for (int i = 0; i < dstNames.length; ++i) {
                    final String name = dstNames[i];
                    if (name != null) {
                        this.next.visitDstName(targetKind, i, name);
                    }
                }
            }
            if (dstDescs != null && relayMemberDesc) {
                for (int i = 0; i < dstDescs.length; ++i) {
                    final String desc = dstDescs[i];
                    if (desc != null) {
                        this.next.visitDstDesc(targetKind, i, desc);
                    }
                }
            }
        }
        else {
            if (dstName != null) {
                this.next.visitDstName(targetKind, 0, dstName);
            }
            if (dstDesc != null && relayMemberDesc) {
                this.next.visitDstDesc(targetKind, 0, dstDesc);
            }
        }
        return this.next.visitElementContent(targetKind);
    }
}
