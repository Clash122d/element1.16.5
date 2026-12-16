// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.StreamCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.io.CipherInputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BufferedBlockCipher;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.RecipientOperator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class BcPasswordEnvelopedRecipient extends BcPasswordRecipient
{
    public BcPasswordEnvelopedRecipient(final char[] array) {
        super(array);
    }
    
    public RecipientOperator getRecipientOperator(final AlgorithmIdentifier algorithmIdentifier, final AlgorithmIdentifier algorithmIdentifier2, final byte[] array, final byte[] array2) throws CMSException {
        return new RecipientOperator(new InputDecryptor() {
            final /* synthetic */ Object val$dataCipher = EnvelopedDataHelper.createContentCipher(false, this.extractSecretKey(algorithmIdentifier, algorithmIdentifier2, array, array2), algorithmIdentifier2);
            
            public AlgorithmIdentifier getAlgorithmIdentifier() {
                return algorithmIdentifier2;
            }
            
            public InputStream getInputStream(final InputStream inputStream) {
                if (this.val$dataCipher instanceof BufferedBlockCipher) {
                    return new CipherInputStream(inputStream, (BufferedBlockCipher)this.val$dataCipher);
                }
                return new CipherInputStream(inputStream, (StreamCipher)this.val$dataCipher);
            }
        });
    }
}
