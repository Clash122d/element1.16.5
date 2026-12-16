// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config;

import java.security.KeyStore;
import java.io.OutputStream;

public class PKCS12StoreParameter extends ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.PKCS12StoreParameter
{
    public PKCS12StoreParameter(final OutputStream outputStream, final char[] array) {
        super(outputStream, array, false);
    }
    
    public PKCS12StoreParameter(final OutputStream outputStream, final KeyStore.ProtectionParameter protectionParameter) {
        super(outputStream, protectionParameter, false);
    }
    
    public PKCS12StoreParameter(final OutputStream outputStream, final char[] password, final boolean b) {
        super(outputStream, new KeyStore.PasswordProtection(password), b);
    }
    
    public PKCS12StoreParameter(final OutputStream outputStream, final KeyStore.ProtectionParameter protectionParameter, final boolean b) {
        super(outputStream, protectionParameter, b);
    }
}
