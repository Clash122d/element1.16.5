// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security;

import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.store.FileStore;

public class SecureFileStore extends FileStore
{
    private byte[] key;
    private final BlockCipher cipher;
    private final BlockCipher cipherForInitVector;
    private byte[] buffer;
    private long pos;
    private final byte[] bufferForInitVector;
    private final int keyIterations;
    
    public SecureFileStore(final DataHandler dataHandler, final String s, final String s2, final String s3, final byte[] key, final int keyIterations) {
        super(dataHandler, s, s2);
        this.buffer = new byte[4];
        this.key = key;
        this.cipher = CipherFactory.getBlockCipher(s3);
        this.cipherForInitVector = CipherFactory.getBlockCipher(s3);
        this.keyIterations = keyIterations;
        this.bufferForInitVector = new byte[16];
    }
    
    @Override
    protected byte[] generateSalt() {
        return MathUtils.secureRandomBytes(16);
    }
    
    @Override
    protected void initKey(final byte[] array) {
        this.key = SHA256.getHashWithSalt(this.key, array);
        for (int i = 0; i < this.keyIterations; ++i) {
            this.key = SHA256.getHash(this.key, true);
        }
        this.cipher.setKey(this.key);
        this.key = SHA256.getHash(this.key, true);
        this.cipherForInitVector.setKey(this.key);
    }
    
    @Override
    protected void writeDirect(final byte[] array, final int n, final int n2) {
        super.write(array, n, n2);
        this.pos += n2;
    }
    
    @Override
    public void write(final byte[] array, final int n, final int n2) {
        if (this.buffer.length < array.length) {
            this.buffer = new byte[n2];
        }
        System.arraycopy(array, n, this.buffer, 0, n2);
        this.xorInitVector(this.buffer, 0, n2, this.pos);
        this.cipher.encrypt(this.buffer, 0, n2);
        super.write(this.buffer, 0, n2);
        this.pos += n2;
    }
    
    @Override
    public void readFullyDirect(final byte[] array, final int n, final int n2) {
        super.readFully(array, n, n2);
        this.pos += n2;
    }
    
    @Override
    public void readFully(final byte[] array, final int n, final int n2) {
        super.readFully(array, n, n2);
        for (int i = 0; i < n2; ++i) {
            if (array[i] != 0) {
                this.cipher.decrypt(array, n, n2);
                this.xorInitVector(array, n, n2, this.pos);
                break;
            }
        }
        this.pos += n2;
    }
    
    @Override
    public void seek(final long pos) {
        super.seek(this.pos = pos);
    }
    
    private void xorInitVector(final byte[] array, int n, int i, long n2) {
        final byte[] bufferForInitVector = this.bufferForInitVector;
        while (i > 0) {
            for (int j = 0; j < 16; j += 8) {
                Bits.writeLong(bufferForInitVector, j, n2 + j >>> 3);
            }
            this.cipherForInitVector.encrypt(bufferForInitVector, 0, 16);
            for (int k = 0; k < 16; ++k) {
                final int n3 = n + k;
                array[n3] ^= bufferForInitVector[k];
            }
            n2 += 16L;
            n += 16;
            i -= 16;
        }
    }
}
