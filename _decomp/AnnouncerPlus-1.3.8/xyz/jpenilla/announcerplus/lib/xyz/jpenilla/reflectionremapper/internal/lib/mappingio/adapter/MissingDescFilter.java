// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.adapter;

import java.io.IOException;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;

public final class MissingDescFilter extends ForwardingMappingVisitor
{
    public MissingDescFilter(final MappingVisitor next) {
        super(next);
    }
    
    @Override
    public boolean visitField(final String srcName, @Nullable final String srcDesc) throws IOException {
        return srcDesc != null && super.visitField(srcName, srcDesc);
    }
    
    @Override
    public boolean visitMethod(final String srcName, @Nullable final String srcDesc) throws IOException {
        return srcDesc != null && super.visitMethod(srcName, srcDesc);
    }
}
