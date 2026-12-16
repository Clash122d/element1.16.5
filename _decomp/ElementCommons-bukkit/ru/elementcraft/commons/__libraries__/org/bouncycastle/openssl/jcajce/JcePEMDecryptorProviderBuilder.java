// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PEMException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PasswordException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PEMDecryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PEMDecryptorProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import java.security.Provider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;

public class JcePEMDecryptorProviderBuilder
{
    private JcaJceHelper helper;
    
    public JcePEMDecryptorProviderBuilder() {
        this.helper = new DefaultJcaJceHelper();
    }
    
    public JcePEMDecryptorProviderBuilder setProvider(final Provider provider) {
        this.helper = new ProviderJcaJceHelper(provider);
        return this;
    }
    
    public JcePEMDecryptorProviderBuilder setProvider(final String s) {
        this.helper = new NamedJcaJceHelper(s);
        return this;
    }
    
    public PEMDecryptorProvider build(final char[] array) {
        return new PEMDecryptorProvider() {
            public PEMDecryptor get(final String s) {
                return new PEMDecryptor() {
                    public byte[] decrypt(final byte[] array, final byte[] array2) throws PEMException {
                        if (array == null) {
                            throw new PasswordException("Password is null, but a password is required");
                        }
                        return PEMUtilities.crypt(false, JcePEMDecryptorProviderBuilder.this.helper, array, array, s, array2);
                    }
                };
            }
        };
    }
}
