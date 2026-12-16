// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio;

import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.io.IOException;
import java.util.Set;

public interface MappingVisitor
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
    
    boolean visitClass(final String p0) throws IOException;
    
    boolean visitField(final String p0, @Nullable final String p1) throws IOException;
    
    boolean visitMethod(final String p0, @Nullable final String p1) throws IOException;
    
    boolean visitMethodArg(final int p0, final int p1, @Nullable final String p2) throws IOException;
    
    boolean visitMethodVar(final int p0, final int p1, final int p2, final int p3, @Nullable final String p4) throws IOException;
    
    default boolean visitEnd() throws IOException {
        return true;
    }
    
    void visitDstName(final MappedElementKind p0, final int p1, final String p2) throws IOException;
    
    default void visitDstDesc(final MappedElementKind targetKind, final int namespace, final String desc) throws IOException {
    }
    
    default boolean visitElementContent(final MappedElementKind targetKind) throws IOException {
        return true;
    }
    
    void visitComment(final MappedElementKind p0, final String p1) throws IOException;
}
