// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config;

import java.math.BigInteger;

public final class ConfigMemorySize
{
    private BigInteger bytes;
    
    private ConfigMemorySize(final BigInteger bytes) {
        if (bytes.signum() < 0) {
            throw new IllegalArgumentException("Attempt to construct ConfigMemorySize with negative number: " + bytes);
        }
        this.bytes = bytes;
    }
    
    public static ConfigMemorySize ofBytes(final BigInteger bytes) {
        return new ConfigMemorySize(bytes);
    }
    
    public static ConfigMemorySize ofBytes(final long bytes) {
        return new ConfigMemorySize(BigInteger.valueOf(bytes));
    }
    
    public long toBytes() {
        if (this.bytes.bitLength() < 64) {
            return this.bytes.longValue();
        }
        throw new IllegalArgumentException("size-in-bytes value is out of range for a 64-bit long: '" + this.bytes + "'");
    }
    
    public BigInteger toBytesBigInteger() {
        return this.bytes;
    }
    
    @Override
    public String toString() {
        return "ConfigMemorySize(" + this.bytes + ")";
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof ConfigMemorySize && ((ConfigMemorySize)other).bytes.equals(this.bytes);
    }
    
    @Override
    public int hashCode() {
        return this.bytes.hashCode();
    }
}
