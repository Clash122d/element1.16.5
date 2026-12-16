// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce;

import javax.crypto.SecretKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.Mac;
import java.security.spec.KeySpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.SecretKeyFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.MacData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.DigestInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERNull;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.ContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.Pfx;

public class PKCS12Util
{
    public static byte[] convertToDefiniteLength(final byte[] array) throws IOException {
        return Pfx.getInstance(array).getEncoded("DER");
    }
    
    public static byte[] convertToDefiniteLength(final byte[] array, final char[] array2, final String s) throws IOException {
        final Pfx instance = Pfx.getInstance(array);
        final ContentInfo authSafe = instance.getAuthSafe();
        final ContentInfo contentInfo = new ContentInfo(authSafe.getContentType(), new DEROctetString(ASN1Primitive.fromByteArray(ASN1OctetString.getInstance(authSafe.getContent()).getOctets()).getEncoded("DER")));
        final MacData macData = instance.getMacData();
        MacData macData2;
        try {
            final int intValue = macData.getIterationCount().intValue();
            macData2 = new MacData(new DigestInfo(new AlgorithmIdentifier(macData.getMac().getAlgorithmId().getAlgorithm(), DERNull.INSTANCE), calculatePbeMac(macData.getMac().getAlgorithmId().getAlgorithm(), macData.getSalt(), intValue, array2, ASN1OctetString.getInstance(contentInfo.getContent()).getOctets(), s)), macData.getSalt(), intValue);
        }
        catch (final Exception ex) {
            throw new IOException("error constructing MAC: " + ex.toString());
        }
        return new Pfx(contentInfo, macData2).getEncoded("DER");
    }
    
    private static byte[] calculatePbeMac(final ASN1ObjectIdentifier asn1ObjectIdentifier, final byte[] salt, final int iterationCount, final char[] password, final byte[] input, final String s) throws Exception {
        final SecretKeyFactory instance = SecretKeyFactory.getInstance(asn1ObjectIdentifier.getId(), s);
        final PBEParameterSpec params = new PBEParameterSpec(salt, iterationCount);
        final SecretKey generateSecret = instance.generateSecret(new PBEKeySpec(password));
        final Mac instance2 = Mac.getInstance(asn1ObjectIdentifier.getId(), s);
        instance2.init(generateSecret, params);
        instance2.update(input);
        return instance2.doFinal();
    }
}
