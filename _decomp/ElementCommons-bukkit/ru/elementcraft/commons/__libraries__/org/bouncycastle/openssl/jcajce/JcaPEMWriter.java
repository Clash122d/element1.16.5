// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.pem.PemGenerationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.pem.PemObjectGenerator;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PEMEncryptor;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.pem.PemWriter;

public class JcaPEMWriter extends PemWriter
{
    public JcaPEMWriter(final Writer writer) {
        super(writer);
    }
    
    public void writeObject(final Object o) throws IOException {
        this.writeObject(o, null);
    }
    
    public void writeObject(final Object o, final PEMEncryptor pemEncryptor) throws IOException {
        try {
            super.writeObject(new JcaMiscPEMGenerator(o, pemEncryptor));
        }
        catch (final PemGenerationException ex) {
            if (ex.getCause() instanceof IOException) {
                throw (IOException)ex.getCause();
            }
            throw ex;
        }
    }
    
    @Override
    public void writeObject(final PemObjectGenerator pemObjectGenerator) throws IOException {
        super.writeObject(pemObjectGenerator);
    }
}
