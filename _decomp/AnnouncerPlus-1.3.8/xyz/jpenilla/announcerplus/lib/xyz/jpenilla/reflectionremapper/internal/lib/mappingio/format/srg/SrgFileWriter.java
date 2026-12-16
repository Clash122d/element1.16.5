// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.srg;

import java.util.Collection;
import java.util.EnumSet;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.io.IOException;
import java.io.Writer;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingWriter;

public final class SrgFileWriter implements MappingWriter
{
    private static final Set<MappingFlag> srgFlags;
    private static final Set<MappingFlag> xsrgFlags;
    private final Writer writer;
    private final boolean xsrg;
    private String classSrcName;
    private String memberSrcName;
    private String memberSrcDesc;
    private String classDstName;
    private String memberDstName;
    private String memberDstDesc;
    
    public SrgFileWriter(final Writer writer, final boolean xsrg) {
        this.writer = writer;
        this.xsrg = xsrg;
    }
    
    @Override
    public void close() throws IOException {
        this.writer.close();
    }
    
    @Override
    public Set<MappingFlag> getFlags() {
        return this.xsrg ? SrgFileWriter.xsrgFlags : SrgFileWriter.srgFlags;
    }
    
    @Override
    public void visitNamespaces(final String srcNamespace, final List<String> dstNamespaces) throws IOException {
    }
    
    @Override
    public boolean visitClass(final String srcName) throws IOException {
        this.classSrcName = srcName;
        this.classDstName = null;
        return true;
    }
    
    @Override
    public boolean visitField(final String srcName, @Nullable final String srcDesc) throws IOException {
        this.memberSrcName = srcName;
        this.memberSrcDesc = srcDesc;
        this.memberDstName = null;
        this.memberDstDesc = null;
        return true;
    }
    
    @Override
    public boolean visitMethod(final String srcName, @Nullable final String srcDesc) throws IOException {
        this.memberSrcName = srcName;
        this.memberSrcDesc = srcDesc;
        this.memberDstName = null;
        this.memberDstDesc = null;
        return true;
    }
    
    @Override
    public boolean visitMethodArg(final int argPosition, final int lvIndex, @Nullable final String srcName) throws IOException {
        return false;
    }
    
    @Override
    public boolean visitMethodVar(final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName) throws IOException {
        return false;
    }
    
    @Override
    public void visitDstName(final MappedElementKind targetKind, final int namespace, final String name) {
        if (namespace != 0) {
            return;
        }
        switch (targetKind) {
            case CLASS: {
                this.classDstName = name;
                break;
            }
            case FIELD:
            case METHOD: {
                this.memberDstName = name;
                break;
            }
        }
    }
    
    @Override
    public void visitDstDesc(final MappedElementKind targetKind, final int namespace, final String desc) throws IOException {
        if (namespace != 0) {
            return;
        }
        this.memberDstDesc = desc;
    }
    
    @Override
    public boolean visitElementContent(final MappedElementKind targetKind) throws IOException {
        switch (targetKind) {
            case CLASS: {
                if (this.classDstName == null) {
                    return true;
                }
                this.write("CL: ");
                break;
            }
            case FIELD: {
                if (this.memberDstName == null) {
                    return false;
                }
                this.write("FD: ");
                break;
            }
            case METHOD: {
                if (this.memberDstName == null || this.memberDstDesc == null) {
                    return false;
                }
                this.write("MD: ");
                break;
            }
            default: {
                throw new IllegalStateException("unexpected invocation for " + targetKind);
            }
        }
        this.write(this.classSrcName);
        if (targetKind != MappedElementKind.CLASS) {
            this.write("/");
            this.write(this.memberSrcName);
            if (targetKind == MappedElementKind.METHOD || this.xsrg) {
                this.write(" ");
                this.write(this.memberSrcDesc);
            }
        }
        this.write(" ");
        if (this.classDstName == null) {
            this.classDstName = this.classSrcName;
        }
        this.write(this.classDstName);
        if (targetKind != MappedElementKind.CLASS) {
            this.write("/");
            this.write(this.memberDstName);
            if (targetKind == MappedElementKind.METHOD || this.xsrg) {
                this.write(" ");
                this.write(this.memberDstDesc);
            }
        }
        this.writeLn();
        return targetKind == MappedElementKind.CLASS;
    }
    
    @Override
    public void visitComment(final MappedElementKind targetKind, final String comment) throws IOException {
    }
    
    private void write(final String str) throws IOException {
        this.writer.write(str);
    }
    
    private void writeLn() throws IOException {
        this.writer.write(10);
    }
    
    static {
        srgFlags = EnumSet.of(MappingFlag.NEEDS_SRC_METHOD_DESC, MappingFlag.NEEDS_DST_METHOD_DESC);
        (xsrgFlags = EnumSet.copyOf(SrgFileWriter.srgFlags)).add(MappingFlag.NEEDS_SRC_FIELD_DESC);
        SrgFileWriter.xsrgFlags.add(MappingFlag.NEEDS_DST_FIELD_DESC);
    }
}
