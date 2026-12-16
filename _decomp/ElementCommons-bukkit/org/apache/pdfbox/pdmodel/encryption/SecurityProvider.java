// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

import java.lang.reflect.InvocationTargetException;
import java.io.IOException;
import java.security.Provider;

public class SecurityProvider
{
    private static Provider provider;
    
    private SecurityProvider() {
    }
    
    public static Provider getProvider() throws IOException {
        if (SecurityProvider.provider == null) {
            try {
                final Class<Provider> providerClass = (Class<Provider>)Class.forName("ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider.BouncyCastleProvider");
                SecurityProvider.provider = providerClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final ClassNotFoundException ex) {
                throw new IOException(ex);
            }
            catch (final InstantiationException ex2) {
                throw new IOException(ex2);
            }
            catch (final IllegalAccessException ex3) {
                throw new IOException(ex3);
            }
            catch (final NoSuchMethodException ex4) {
                throw new IOException(ex4);
            }
            catch (final InvocationTargetException ex5) {
                throw new IOException(ex5);
            }
        }
        return SecurityProvider.provider;
    }
    
    public static void setProvider(final Provider provider) {
        SecurityProvider.provider = provider;
    }
    
    static {
        SecurityProvider.provider = null;
    }
}
