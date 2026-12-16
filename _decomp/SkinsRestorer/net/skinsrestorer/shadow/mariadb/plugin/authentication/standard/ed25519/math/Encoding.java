// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.authentication.standard.ed25519.math;

public abstract class Encoding
{
    protected Field f;
    
    public synchronized void setField(final Field f) {
        if (this.f != null) {
            throw new IllegalStateException("already set");
        }
        this.f = f;
    }
    
    public abstract byte[] encode(final FieldElement p0);
    
    public abstract FieldElement decode(final byte[] p0);
    
    public abstract boolean isNegative(final FieldElement p0);
}
