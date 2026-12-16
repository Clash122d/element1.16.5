// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.data;

import java.util.Objects;
import java.net.URL;

public final class Mirror
{
    private final URL mirroring;
    private final URL original;
    
    public Mirror(final URL mirroring, final URL original) {
        this.mirroring = mirroring;
        this.original = original;
    }
    
    public URL getMirroring() {
        return this.mirroring;
    }
    
    public URL getOriginal() {
        return this.original;
    }
    
    @Override
    public String toString() {
        return "Mirror{mirror=" + this.mirroring + ", original=" + this.original + '}';
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Mirror mirror1 = (Mirror)o;
        return Objects.equals(this.mirroring, mirror1.mirroring) && Objects.equals(this.original, mirror1.original);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.mirroring, this.original);
    }
}
