// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.data;

import java.util.Objects;
import java.net.URL;

public final class Repository
{
    private final URL url;
    
    public Repository(final URL url) {
        this.url = url;
    }
    
    public URL getUrl() {
        return this.url;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Repository that = (Repository)o;
        return this.url.equals(that.url);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.url);
    }
    
    @Override
    public String toString() {
        return "Repository{, url='" + this.url + '\'' + '}';
    }
}
