// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.jcajce;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.ecc.ECCCMSSharedInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Pack;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;

class RFC5753KeyMaterialGenerator implements KeyMaterialGenerator
{
    public byte[] generateKDFMaterial(final AlgorithmIdentifier algorithmIdentifier, final int n, final byte[] array) {
        final ECCCMSSharedInfo ecccmsSharedInfo = new ECCCMSSharedInfo(algorithmIdentifier, array, Pack.intToBigEndian(n));
        try {
            return ecccmsSharedInfo.getEncoded("DER");
        }
        catch (final IOException obj) {
            throw new IllegalStateException("Unable to create KDF material: " + obj);
        }
    }
}
