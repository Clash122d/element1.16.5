// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.MacCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.DigestInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.MacData;

class MacDataGenerator
{
    private PKCS12MacCalculatorBuilder builder;
    
    MacDataGenerator(final PKCS12MacCalculatorBuilder builder) {
        this.builder = builder;
    }
    
    public MacData build(final char[] array, final byte[] b) throws PKCSException {
        MacCalculator build;
        try {
            build = this.builder.build(array);
            final OutputStream outputStream = build.getOutputStream();
            outputStream.write(b);
            outputStream.close();
        }
        catch (final Exception ex) {
            throw new PKCSException("unable to process data: " + ex.getMessage(), ex);
        }
        final AlgorithmIdentifier algorithmIdentifier = build.getAlgorithmIdentifier();
        final DigestInfo digestInfo = new DigestInfo(this.builder.getDigestAlgorithmIdentifier(), build.getMac());
        final PKCS12PBEParams instance = PKCS12PBEParams.getInstance(algorithmIdentifier.getParameters());
        return new MacData(digestInfo, instance.getIV(), instance.getIterations().intValue());
    }
}
