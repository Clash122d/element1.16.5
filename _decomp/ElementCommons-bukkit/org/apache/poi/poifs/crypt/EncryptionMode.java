// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt;

import org.apache.poi.poifs.crypt.xor.XOREncryptionInfoBuilder;
import org.apache.poi.poifs.crypt.agile.AgileEncryptionInfoBuilder;
import org.apache.poi.poifs.crypt.standard.StandardEncryptionInfoBuilder;
import org.apache.poi.poifs.crypt.cryptoapi.CryptoAPIEncryptionInfoBuilder;
import org.apache.poi.poifs.crypt.binaryrc4.BinaryRC4EncryptionInfoBuilder;
import java.util.function.Supplier;

public enum EncryptionMode
{
    binaryRC4((Supplier<EncryptionInfoBuilder>)BinaryRC4EncryptionInfoBuilder::new, 1, 1, 0), 
    cryptoAPI((Supplier<EncryptionInfoBuilder>)CryptoAPIEncryptionInfoBuilder::new, 4, 2, 4), 
    standard((Supplier<EncryptionInfoBuilder>)StandardEncryptionInfoBuilder::new, 4, 2, 36), 
    agile((Supplier<EncryptionInfoBuilder>)AgileEncryptionInfoBuilder::new, 4, 4, 64), 
    xor((Supplier<EncryptionInfoBuilder>)XOREncryptionInfoBuilder::new, 0, 0, 0);
    
    public final Supplier<EncryptionInfoBuilder> builder;
    public final int versionMajor;
    public final int versionMinor;
    public final int encryptionFlags;
    
    private EncryptionMode(final Supplier<EncryptionInfoBuilder> builder, final int versionMajor, final int versionMinor, final int encryptionFlags) {
        this.builder = builder;
        this.versionMajor = versionMajor;
        this.versionMinor = versionMinor;
        this.encryptionFlags = encryptionFlags;
    }
}
