// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.io.MacOutputStream;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.jcajce.JceGenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import javax.crypto.Mac;
import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.MacCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.RecipientOperator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.KeyTransRecipientId;
import java.security.PrivateKey;

public class JceKTSKeyTransAuthenticatedRecipient extends JceKTSKeyTransRecipient
{
    public JceKTSKeyTransAuthenticatedRecipient(final PrivateKey privateKey, final KeyTransRecipientId keyTransRecipientId) throws IOException {
        super(privateKey, JceKTSKeyTransRecipient.getPartyVInfoFromRID(keyTransRecipientId));
    }
    
    public RecipientOperator getRecipientOperator(final AlgorithmIdentifier algorithmIdentifier, final AlgorithmIdentifier algorithmIdentifier2, final byte[] array) throws CMSException {
        final Key secretKey = this.extractSecretKey(algorithmIdentifier, algorithmIdentifier2, array);
        return new RecipientOperator(new MacCalculator() {
            final /* synthetic */ Mac val$dataMac = JceKTSKeyTransAuthenticatedRecipient.this.contentHelper.createContentMac(secretKey, algorithmIdentifier2);
            
            public AlgorithmIdentifier getAlgorithmIdentifier() {
                return algorithmIdentifier2;
            }
            
            public GenericKey getKey() {
                return new JceGenericKey(algorithmIdentifier2, secretKey);
            }
            
            public OutputStream getOutputStream() {
                return new MacOutputStream(this.val$dataMac);
            }
            
            public byte[] getMac() {
                return this.val$dataMac.doFinal();
            }
        });
    }
}
