// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.pem.PemGenerationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OutputEncryptor;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PKCS8Generator;

public class JcaPKCS8Generator extends PKCS8Generator
{
    public JcaPKCS8Generator(final PrivateKey privateKey, final OutputEncryptor outputEncryptor) throws PemGenerationException {
        super(PrivateKeyInfo.getInstance(privateKey.getEncoded()), outputEncryptor);
    }
}
