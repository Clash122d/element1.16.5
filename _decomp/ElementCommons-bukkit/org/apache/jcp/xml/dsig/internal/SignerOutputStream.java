// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal;

import java.security.SignatureException;
import java.security.Signature;
import java.io.ByteArrayOutputStream;

public class SignerOutputStream extends ByteArrayOutputStream
{
    private final Signature sig;
    
    public SignerOutputStream(final Signature sig) {
        this.sig = sig;
    }
    
    @Override
    public void write(final int arg0) {
        super.write(arg0);
        try {
            this.sig.update((byte)arg0);
        }
        catch (final SignatureException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void write(final byte[] arg0, final int arg1, final int arg2) {
        super.write(arg0, arg1, arg2);
        try {
            this.sig.update(arg0, arg1, arg2);
        }
        catch (final SignatureException e) {
            throw new RuntimeException(e);
        }
    }
}
