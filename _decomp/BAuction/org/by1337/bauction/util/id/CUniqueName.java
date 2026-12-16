// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.id;

import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import org.by1337.bauction.api.util.UniqueName;

@Deprecated(forRemoval = true)
public class CUniqueName implements UniqueName
{
    private final String key;
    private final int seed;
    private final long pos;
    
    public CUniqueName(final String key, final int seed, final long pos) {
        this.key = key;
        this.seed = seed;
        this.pos = pos;
    }
    
    public CUniqueName(final String key) {
        this.key = key;
        this.seed = -1;
        this.pos = -1L;
    }
    
    @Override
    public String getKey() {
        return this.key;
    }
    
    @Override
    public int getSeed() {
        return this.seed;
    }
    
    @Override
    public long getPos() {
        return this.pos;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof final CUniqueName that) {
            return this.key.equals(that.key);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.key.hashCode();
    }
    
    @Override
    public boolean canBeCompressToSeedAndPos() {
        return this.seed > 0 && this.pos > 0L;
    }
    
    @Override
    public String toString() {
        return this.key + ":" + this.seed + ":" + this.pos;
    }
    
    public static CUniqueName fromString(final String s) {
        final String[] parts = s.split(":");
        if (parts.length == 3) {
            final String key = parts[0];
            final int seed = Integer.parseInt(parts[1]);
            final long pos = Long.parseLong(parts[2]);
            return new CUniqueName(key, seed, pos);
        }
        if (parts.length == 1) {
            return new CUniqueName(parts[0]);
        }
        throw new IllegalArgumentException("Invalid string format for CUniqueName: " + s);
    }
    
    @Override
    public byte[] getBytes() throws IOException {
        try (final ByteArrayOutputStream out = new ByteArrayOutputStream();
             final DataOutputStream data = new DataOutputStream(out)) {
            data.writeUTF(this.getKey());
            data.flush();
            return out.toByteArray();
        }
    }
    
    public static UniqueName fromBytes(final byte[] arr) throws IOException {
        try (final DataInputStream in = new DataInputStream(new ByteArrayInputStream(arr))) {
            return new CUniqueName(in.readUTF());
        }
    }
}
