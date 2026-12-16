// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PEMException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PasswordException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PEMDecryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PEMDecryptorProvider;

public class BcPEMDecryptorProvider implements PEMDecryptorProvider
{
    private final char[] password;
    
    public BcPEMDecryptorProvider(final char[] password) {
        this.password = password;
    }
    
    public PEMDecryptor get(final String s) {
        return new PEMDecryptor() {
            public byte[] decrypt(final byte[] array, final byte[] array2) throws PEMException {
                if (BcPEMDecryptorProvider.this.password == null) {
                    throw new PasswordException("Password is null, but a password is required");
                }
                return PEMUtilities.crypt(false, array, BcPEMDecryptorProvider.this.password, s, array2);
            }
        };
    }
}
