// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.jcajce;

import java.util.zip.DeflaterOutputStream;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OutputCompressor;

public class ZlibCompressor implements OutputCompressor
{
    private static final String ZLIB = "1.2.840.113549.1.9.16.3.8";
    
    public AlgorithmIdentifier getAlgorithmIdentifier() {
        return new AlgorithmIdentifier(new ASN1ObjectIdentifier("1.2.840.113549.1.9.16.3.8"));
    }
    
    public OutputStream getOutputStream(final OutputStream out) {
        return new DeflaterOutputStream(out);
    }
}
