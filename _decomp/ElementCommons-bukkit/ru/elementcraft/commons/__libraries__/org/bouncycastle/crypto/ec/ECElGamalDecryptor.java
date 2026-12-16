// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECAlgorithms;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPrivateKeyParameters;

public class ECElGamalDecryptor implements ECDecryptor
{
    private ECPrivateKeyParameters key;
    
    public void init(final CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof ECPrivateKeyParameters)) {
            throw new IllegalArgumentException("ECPrivateKeyParameters are required for decryption.");
        }
        this.key = (ECPrivateKeyParameters)cipherParameters;
    }
    
    public ECPoint decrypt(final ECPair ecPair) {
        if (this.key == null) {
            throw new IllegalStateException("ECElGamalDecryptor not initialised");
        }
        final ECCurve curve = this.key.getParameters().getCurve();
        return ECAlgorithms.cleanPoint(curve, ecPair.getY()).subtract(ECAlgorithms.cleanPoint(curve, ecPair.getX()).multiply(this.key.getD())).normalize();
    }
}
