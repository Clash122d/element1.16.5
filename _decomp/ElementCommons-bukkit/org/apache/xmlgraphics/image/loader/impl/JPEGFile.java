// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import java.io.DataInputStream;
import java.io.InputStream;
import javax.imageio.stream.ImageInputStream;
import java.io.DataInput;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class JPEGFile implements JPEGConstants
{
    protected static final Log log;
    private DataInput in;
    
    public JPEGFile(final ImageInputStream in) {
        this.in = in;
    }
    
    public JPEGFile(final InputStream in) {
        this.in = new DataInputStream(in);
    }
    
    public DataInput getDataInput() {
        return this.in;
    }
    
    public int readMarkerSegment() throws IOException {
        int marker;
        do {
            marker = (this.in.readByte() & 0xFF);
        } while (marker != 255);
        int segID;
        do {
            segID = (this.in.readByte() & 0xFF);
        } while (segID == 255);
        return segID;
    }
    
    public int readSegmentLength() throws IOException {
        final int reclen = this.in.readUnsignedShort();
        return reclen;
    }
    
    public void skipCurrentMarkerSegment() throws IOException {
        final int reclen = this.readSegmentLength();
        this.in.skipBytes(reclen - 2);
    }
    
    static {
        log = LogFactory.getLog(JPEGFile.class);
    }
}
