// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERNull;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import javax.crypto.spec.PBEKeySpec;

public class PBKDF2KeySpec extends PBEKeySpec
{
    private static final AlgorithmIdentifier defaultPRF;
    private AlgorithmIdentifier prf;
    
    public PBKDF2KeySpec(final char[] password, final byte[] salt, final int iterationCount, final int keyLength, final AlgorithmIdentifier prf) {
        super(password, salt, iterationCount, keyLength);
        this.prf = prf;
    }
    
    public boolean isDefaultPrf() {
        return PBKDF2KeySpec.defaultPRF.equals(this.prf);
    }
    
    public AlgorithmIdentifier getPrf() {
        return this.prf;
    }
    
    static {
        defaultPRF = new AlgorithmIdentifier(PKCSObjectIdentifiers.id_hmacWithSHA1, DERNull.INSTANCE);
    }
}
