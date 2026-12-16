// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.jcajce;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptor;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.io.CipherInputStream;
import java.io.InputStream;
import javax.crypto.Cipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputAEADDecryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.RecipientOperator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import java.security.PrivateKey;

public class JceKeyTransAuthEnvelopedRecipient extends JceKeyTransRecipient
{
    public JceKeyTransAuthEnvelopedRecipient(final PrivateKey privateKey) {
        super(privateKey);
    }
    
    public RecipientOperator getRecipientOperator(final AlgorithmIdentifier algorithmIdentifier, final AlgorithmIdentifier algorithmIdentifier2, final byte[] array) throws CMSException {
        return new RecipientOperator(new InputAEADDecryptor() {
            final /* synthetic */ Cipher val$dataCipher = JceKeyTransAuthEnvelopedRecipient.this.contentHelper.createContentCipher(this.extractSecretKey(algorithmIdentifier, algorithmIdentifier2, array), algorithmIdentifier2);
            
            public AlgorithmIdentifier getAlgorithmIdentifier() {
                return algorithmIdentifier2;
            }
            
            public InputStream getInputStream(final InputStream inputStream) {
                return new CipherInputStream(inputStream, this.val$dataCipher);
            }
            
            public OutputStream getAADStream() {
                return new AADStream(this.val$dataCipher);
            }
            
            public byte[] getMAC() {
                return new byte[0];
            }
        });
    }
    
    private static class AADStream extends OutputStream
    {
        private Cipher cipher;
        private byte[] oneByte;
        
        public AADStream(final Cipher cipher) {
            this.oneByte = new byte[1];
            this.cipher = cipher;
        }
        
        @Override
        public void write(final byte[] src, final int offset, final int len) throws IOException {
            this.cipher.updateAAD(src, offset, len);
        }
        
        @Override
        public void write(final int n) throws IOException {
            this.oneByte[0] = (byte)n;
            this.cipher.updateAAD(this.oneByte);
        }
    }
}
