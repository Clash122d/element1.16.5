// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.io.IOException;
import java.io.OutputStream;

public final class IndexWriter
{
    private final OutputStream out;
    
    public IndexWriter(final OutputStream out) {
        this.out = out;
    }
    
    public int write(final Index index) throws IOException {
        return this.write(index, 12);
    }
    
    @Deprecated
    public int write(final Index index, final byte version) throws IOException {
        return this.write(index, version & 0xFF);
    }
    
    public int write(final Index index, final int version) throws IOException {
        final IndexWriterImpl writer = this.getWriter(version);
        if (writer == null) {
            throw new UnsupportedVersion("Can't write index version " + version + "; this IndexWriter only supports index versions " + 1 + "-" + 3 + "," + 6 + "-" + 12);
        }
        return writer.write(index);
    }
    
    private IndexWriterImpl getWriter(final int version) {
        if (version >= 1 && version <= 3) {
            return new IndexWriterV1(this.out, version);
        }
        if (version >= 6 && version <= 12) {
            return new IndexWriterV2(this.out, version);
        }
        return null;
    }
}
