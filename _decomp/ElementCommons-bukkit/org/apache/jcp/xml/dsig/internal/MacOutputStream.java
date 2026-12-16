// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal;

import javax.crypto.Mac;
import java.io.ByteArrayOutputStream;

public class MacOutputStream extends ByteArrayOutputStream
{
    private final Mac mac;
    
    public MacOutputStream(final Mac mac) {
        this.mac = mac;
    }
    
    @Override
    public void write(final int arg0) {
        super.write(arg0);
        this.mac.update((byte)arg0);
    }
    
    @Override
    public void write(final byte[] arg0, final int arg1, final int arg2) {
        super.write(arg0, arg1, arg2);
        this.mac.update(arg0, arg1, arg2);
    }
}
