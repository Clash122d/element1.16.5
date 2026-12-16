// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.adapter.RegularAsFlatMappingVisitor;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.adapter.FlatAsRegularMappingVisitor;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.io.IOException;
import java.util.Set;

public interface FlatMappingVisitor
{
    default Set<MappingFlag> getFlags() {
        return MappingFlag.NONE;
    }
    
    default void reset() {
        throw new UnsupportedOperationException();
    }
    
    default boolean visitHeader() throws IOException {
        return true;
    }
    
    void visitNamespaces(final String p0, final List<String> p1) throws IOException;
    
    default void visitMetadata(final String key, @Nullable final String value) throws IOException {
    }
    
    default boolean visitContent() throws IOException {
        return true;
    }
    
    boolean visitClass(final String p0, @Nullable final String[] p1) throws IOException;
    
    void visitClassComment(final String p0, @Nullable final String[] p1, final String p2) throws IOException;
    
    boolean visitField(final String p0, final String p1, @Nullable final String p2, @Nullable final String[] p3, @Nullable final String[] p4, @Nullable final String[] p5) throws IOException;
    
    void visitFieldComment(final String p0, final String p1, @Nullable final String p2, @Nullable final String[] p3, @Nullable final String[] p4, @Nullable final String[] p5, final String p6) throws IOException;
    
    boolean visitMethod(final String p0, final String p1, @Nullable final String p2, @Nullable final String[] p3, @Nullable final String[] p4, @Nullable final String[] p5) throws IOException;
    
    void visitMethodComment(final String p0, final String p1, @Nullable final String p2, @Nullable final String[] p3, @Nullable final String[] p4, @Nullable final String[] p5, final String p6) throws IOException;
    
    boolean visitMethodArg(final String p0, final String p1, @Nullable final String p2, final int p3, final int p4, @Nullable final String p5, @Nullable final String[] p6, @Nullable final String[] p7, @Nullable final String[] p8, final String[] p9) throws IOException;
    
    void visitMethodArgComment(final String p0, final String p1, @Nullable final String p2, final int p3, final int p4, @Nullable final String p5, @Nullable final String[] p6, @Nullable final String[] p7, @Nullable final String[] p8, @Nullable final String[] p9, final String p10) throws IOException;
    
    boolean visitMethodVar(final String p0, final String p1, @Nullable final String p2, final int p3, final int p4, final int p5, final int p6, @Nullable final String p7, @Nullable final String[] p8, @Nullable final String[] p9, @Nullable final String[] p10, final String[] p11) throws IOException;
    
    void visitMethodVarComment(final String p0, final String p1, @Nullable final String p2, final int p3, final int p4, final int p5, final int p6, @Nullable final String p7, @Nullable final String[] p8, @Nullable final String[] p9, @Nullable final String[] p10, @Nullable final String[] p11, final String p12) throws IOException;
    
    default boolean visitEnd() throws IOException {
        return true;
    }
    
    default MappingVisitor asRegularVisitor() {
        return new FlatAsRegularMappingVisitor(this);
    }
    
    default FlatMappingVisitor fromRegularVisitor(final MappingVisitor visitor) {
        return new RegularAsFlatMappingVisitor(visitor);
    }
    
    default boolean visitField(final String srcClsName, final String srcName, @Nullable final String srcDesc, final String[] dstNames) throws IOException {
        Objects.requireNonNull(dstNames);
        return this.visitField(srcClsName, srcName, srcDesc, null, dstNames, null);
    }
    
    default boolean visitMethod(final String srcClsName, final String srcName, @Nullable final String srcDesc, final String[] dstNames) throws IOException {
        Objects.requireNonNull(dstNames);
        return this.visitMethod(srcClsName, srcName, srcDesc, null, dstNames, null);
    }
    
    default boolean visitMethodArg(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int argPosition, final int lvIndex, @Nullable final String srcName, final String[] dstNames) throws IOException {
        Objects.requireNonNull(dstNames);
        return this.visitMethodArg(srcClsName, srcMethodName, srcMethodDesc, argPosition, lvIndex, srcName, null, null, null, dstNames);
    }
    
    default boolean visitMethodVar(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName, final String[] dstNames) throws IOException {
        Objects.requireNonNull(dstNames);
        return this.visitMethodVar(srcClsName, srcMethodName, srcMethodDesc, lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName, null, null, null, dstNames);
    }
    
    default boolean visitClass(final String srcName, final String dstName) throws IOException {
        return this.visitClass(srcName, MappingUtil.toArray(dstName));
    }
    
    default void visitClassComment(final String srcName, final String comment) throws IOException {
        this.visitClassComment(srcName, (String)null, comment);
    }
    
    default void visitClassComment(final String srcName, @Nullable final String dstName, final String comment) throws IOException {
        this.visitClassComment(srcName, MappingUtil.toArray(dstName), comment);
    }
    
    default boolean visitField(final String srcClsName, final String srcName, @Nullable final String srcDesc, final String dstName) throws IOException {
        return this.visitField(srcClsName, srcName, srcDesc, null, dstName, null);
    }
    
    default boolean visitField(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String dstClsName, final String dstName, @Nullable final String dstDesc) throws IOException {
        return this.visitField(srcClsName, srcName, srcDesc, MappingUtil.toArray(dstClsName), MappingUtil.toArray(dstName), MappingUtil.toArray(dstDesc));
    }
    
    default void visitFieldComment(final String srcClsName, final String srcName, @Nullable final String srcDesc, final String comment) throws IOException {
        this.visitFieldComment(srcClsName, srcName, srcDesc, null, null, (String)null, comment);
    }
    
    default void visitFieldComment(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String dstClsName, @Nullable final String dstName, @Nullable final String dstDesc, final String comment) throws IOException {
        this.visitFieldComment(srcClsName, srcName, srcDesc, MappingUtil.toArray(dstClsName), MappingUtil.toArray(dstName), MappingUtil.toArray(dstDesc), comment);
    }
    
    default boolean visitMethod(final String srcClsName, final String srcName, @Nullable final String srcDesc, final String dstName) throws IOException {
        return this.visitMethod(srcClsName, srcName, srcDesc, null, dstName, null);
    }
    
    default boolean visitMethod(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String dstClsName, final String dstName, @Nullable final String dstDesc) throws IOException {
        return this.visitMethod(srcClsName, srcName, srcDesc, MappingUtil.toArray(dstClsName), MappingUtil.toArray(dstName), MappingUtil.toArray(dstDesc));
    }
    
    default void visitMethodComment(final String srcClsName, final String srcName, @Nullable final String srcDesc, final String comment) throws IOException {
        this.visitMethodComment(srcClsName, srcName, srcDesc, null, null, (String)null, comment);
    }
    
    default void visitMethodComment(final String srcClsName, final String srcName, @Nullable final String srcDesc, @Nullable final String dstClsName, @Nullable final String dstName, @Nullable final String dstDesc, final String comment) throws IOException {
        this.visitMethodComment(srcClsName, srcName, srcDesc, MappingUtil.toArray(dstClsName), MappingUtil.toArray(dstName), MappingUtil.toArray(dstDesc), comment);
    }
    
    default boolean visitMethodArg(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int argPosition, final int lvIndex, @Nullable final String srcName, final String dstName) throws IOException {
        return this.visitMethodArg(srcClsName, srcMethodName, srcMethodDesc, argPosition, lvIndex, srcName, null, null, null, dstName);
    }
    
    default boolean visitMethodArg(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int argPosition, final int lvIndex, @Nullable final String srcName, @Nullable final String dstClsName, @Nullable final String dstMethodName, @Nullable final String dstMethodDesc, final String dstName) throws IOException {
        return this.visitMethodArg(srcClsName, srcMethodName, srcMethodDesc, argPosition, lvIndex, srcName, MappingUtil.toArray(dstClsName), MappingUtil.toArray(dstMethodName), MappingUtil.toArray(dstMethodDesc), MappingUtil.toArray(dstName));
    }
    
    default void visitMethodArgComment(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int argPosition, final int lvIndex, @Nullable final String srcName, final String comment) throws IOException {
        this.visitMethodArgComment(srcClsName, srcMethodName, srcMethodDesc, argPosition, lvIndex, srcName, null, null, null, (String)null, comment);
    }
    
    default void visitMethodArgComment(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int argPosition, final int lvIndex, @Nullable final String srcName, @Nullable final String dstClsName, @Nullable final String dstMethodName, @Nullable final String dstMethodDesc, @Nullable final String dstName, final String comment) throws IOException {
        this.visitMethodArgComment(srcClsName, srcMethodName, srcMethodDesc, argPosition, lvIndex, srcName, MappingUtil.toArray(dstClsName), MappingUtil.toArray(dstMethodName), MappingUtil.toArray(dstMethodDesc), MappingUtil.toArray(dstName), comment);
    }
    
    default boolean visitMethodVar(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName, final String dstName) throws IOException {
        return this.visitMethodVar(srcClsName, srcMethodName, srcMethodDesc, lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName, null, null, null, dstName);
    }
    
    default boolean visitMethodVar(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName, @Nullable final String dstClsName, @Nullable final String dstMethodName, @Nullable final String dstMethodDesc, final String dstName) throws IOException {
        return this.visitMethodVar(srcClsName, srcMethodName, srcMethodDesc, lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName, MappingUtil.toArray(dstClsName), MappingUtil.toArray(dstMethodName), MappingUtil.toArray(dstMethodDesc), MappingUtil.toArray(dstName));
    }
    
    default void visitMethodVarComment(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName, final String comment) throws IOException {
        this.visitMethodVarComment(srcClsName, srcMethodName, srcMethodDesc, lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName, null, null, null, (String)null, comment);
    }
    
    default void visitMethodVarComment(final String srcClsName, final String srcMethodName, @Nullable final String srcMethodDesc, final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName, @Nullable final String dstClsName, @Nullable final String dstMethodName, @Nullable final String dstMethodDesc, @Nullable final String dstName, final String comment) throws IOException {
        this.visitMethodVarComment(srcClsName, srcMethodName, srcMethodDesc, lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName, MappingUtil.toArray(dstClsName), MappingUtil.toArray(dstMethodName), MappingUtil.toArray(dstMethodDesc), MappingUtil.toArray(dstName), comment);
    }
}
