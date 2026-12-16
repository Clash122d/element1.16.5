// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.cmp;

import java.io.IOException;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

class CMPUtil
{
    static void derEncodeToStream(final ASN1Object asn1Object, final OutputStream outputStream) {
        try {
            asn1Object.encodeTo(outputStream, "DER");
            outputStream.close();
        }
        catch (final IOException ex) {
            throw new CMPRuntimeException("unable to DER encode object: " + ex.getMessage(), ex);
        }
    }
}
