// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf;

import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.MacCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp.PBMParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.PKMACValue;

class PKMACValueVerifier
{
    private final PKMACBuilder builder;
    
    public PKMACValueVerifier(final PKMACBuilder builder) {
        this.builder = builder;
    }
    
    public boolean isValid(final PKMACValue pkmacValue, final char[] array, final SubjectPublicKeyInfo subjectPublicKeyInfo) throws CRMFException {
        this.builder.setParameters(PBMParameter.getInstance(pkmacValue.getAlgId().getParameters()));
        final MacCalculator build = this.builder.build(array);
        final OutputStream outputStream = build.getOutputStream();
        try {
            outputStream.write(subjectPublicKeyInfo.getEncoded("DER"));
            outputStream.close();
        }
        catch (final IOException ex) {
            throw new CRMFException("exception encoding mac input: " + ex.getMessage(), ex);
        }
        return Arrays.constantTimeAreEqual(build.getMac(), pkmacValue.getValue().getBytes());
    }
}
