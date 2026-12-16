// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.io;

import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;

public class FlateEncodeOutputStream extends DeflaterOutputStream implements Finalizable
{
    public FlateEncodeOutputStream(final OutputStream out) {
        super(out);
    }
    
    @Override
    public void finalizeStream() throws IOException {
        this.finish();
        this.flush();
        this.def.end();
        if (this.out instanceof Finalizable) {
            ((Finalizable)this.out).finalizeStream();
        }
    }
}
