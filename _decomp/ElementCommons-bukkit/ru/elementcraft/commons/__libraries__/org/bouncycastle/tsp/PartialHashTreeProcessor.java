// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.tsp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.io.OutputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.tsp.PartialHashtree;

public class PartialHashTreeProcessor
{
    private final byte[][] values;
    
    public PartialHashTreeProcessor(final PartialHashtree partialHashtree) {
        this.values = partialHashtree.getValues();
    }
    
    public byte[] getHash(final DigestCalculator digestCalculator) {
        if (this.values.length == 1) {
            return this.values[0];
        }
        try {
            final OutputStream outputStream = digestCalculator.getOutputStream();
            for (int i = 1; i != this.values.length; ++i) {
                outputStream.write(this.values[i]);
            }
            return digestCalculator.getDigest();
        }
        catch (final IOException ex) {
            throw new IllegalStateException("calculator failed: " + ex.getMessage());
        }
    }
    
    public void verifyContainsHash(final byte[] array) throws PartialHashTreeVerificationException {
        if (!this.containsHash(array)) {
            throw new PartialHashTreeVerificationException("calculated hash is not present in partial hash tree");
        }
    }
    
    public boolean containsHash(final byte[] array) {
        for (int i = 1; i != this.values.length; ++i) {
            if (Arrays.areEqual(array, this.values[i])) {
                return true;
            }
        }
        return false;
    }
}
