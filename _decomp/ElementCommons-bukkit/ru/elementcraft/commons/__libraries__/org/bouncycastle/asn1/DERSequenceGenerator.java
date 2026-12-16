// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;

public class DERSequenceGenerator extends DERGenerator
{
    private final ByteArrayOutputStream _bOut;
    
    public DERSequenceGenerator(final OutputStream outputStream) throws IOException {
        super(outputStream);
        this._bOut = new ByteArrayOutputStream();
    }
    
    public DERSequenceGenerator(final OutputStream outputStream, final int n, final boolean b) throws IOException {
        super(outputStream, n, b);
        this._bOut = new ByteArrayOutputStream();
    }
    
    public void addObject(final ASN1Encodable asn1Encodable) throws IOException {
        asn1Encodable.toASN1Primitive().encodeTo(this._bOut, "DER");
    }
    
    @Override
    public OutputStream getRawOutputStream() {
        return this._bOut;
    }
    
    public void close() throws IOException {
        this.writeDEREncoded(48, this._bOut.toByteArray());
    }
}
