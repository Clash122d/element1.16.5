// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.parsers;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHPublicKeyParameters;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.Streams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DHParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyParser;

public class DHIESPublicKeyParser implements KeyParser
{
    private DHParameters dhParams;
    
    public DHIESPublicKeyParser(final DHParameters dhParams) {
        this.dhParams = dhParams;
    }
    
    public AsymmetricKeyParameter readKey(final InputStream inputStream) throws IOException {
        final byte[] magnitude = new byte[(this.dhParams.getP().bitLength() + 7) / 8];
        Streams.readFully(inputStream, magnitude, 0, magnitude.length);
        return new DHPublicKeyParameters(new BigInteger(1, magnitude), this.dhParams);
    }
}
