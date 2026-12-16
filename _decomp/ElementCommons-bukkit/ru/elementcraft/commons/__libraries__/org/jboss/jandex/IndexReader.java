// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.io.IOException;
import java.io.BufferedInputStream;
import java.io.InputStream;

public final class IndexReader
{
    private static final int MAGIC = -1161945323;
    private PackedDataInputStream input;
    private int version;
    private IndexReaderImpl reader;
    
    public IndexReader(final InputStream input) {
        this.version = -1;
        this.input = new PackedDataInputStream(new BufferedInputStream(input));
    }
    
    public Index read() throws IOException {
        if (this.version == -1) {
            this.readVersion();
        }
        return this.reader.read();
    }
    
    private void initReader(final int version) throws IOException {
        IndexReaderImpl reader;
        if (version >= 2 && version <= 3) {
            reader = new IndexReaderV1(this.input, version);
        }
        else {
            if (version < 6 || version > 12) {
                this.input.close();
                throw new UnsupportedVersion("Can't read index version " + version + "; this IndexReader only supports index versions " + 2 + "-" + 3 + "," + 6 + "-" + 12);
            }
            reader = new IndexReaderV2(this.input, version);
        }
        this.reader = reader;
    }
    
    public int getIndexVersion() throws IOException {
        if (this.version == -1) {
            this.readVersion();
        }
        return this.version;
    }
    
    private void readVersion() throws IOException {
        if (this.input.readInt() != -1161945323) {
            this.input.close();
            throw new IllegalArgumentException("Not a jandex index");
        }
        this.initReader(this.version = this.input.readUnsignedByte());
    }
}
