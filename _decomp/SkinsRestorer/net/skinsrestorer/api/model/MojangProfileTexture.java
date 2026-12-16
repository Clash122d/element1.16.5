// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.model;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.regex.Pattern;

public class MojangProfileTexture
{
    public static final Pattern URL_STRIP_PATTERN;
    private String url;
    private MojangProfileTextureMeta metadata;
    
    public String getStrippedUrl() {
        return MojangProfileTexture.URL_STRIP_PATTERN.matcher(this.url).replaceAll("");
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public MojangProfileTextureMeta getMetadata() {
        return this.metadata;
    }
    
    public void setUrl(final String url) {
        this.url = url;
    }
    
    public void setMetadata(final MojangProfileTextureMeta metadata) {
        this.metadata = metadata;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MojangProfileTexture)) {
            return false;
        }
        final MojangProfileTexture other = (MojangProfileTexture)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$url = this.getUrl();
        final Object other$url = other.getUrl();
        Label_0065: {
            if (this$url == null) {
                if (other$url == null) {
                    break Label_0065;
                }
            }
            else if (this$url.equals(other$url)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$metadata = this.getMetadata();
        final Object other$metadata = other.getMetadata();
        if (this$metadata == null) {
            if (other$metadata == null) {
                return true;
            }
        }
        else if (this$metadata.equals(other$metadata)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(@Nullable final Object other) {
        return other instanceof MojangProfileTexture;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $url = this.getUrl();
        result = result * 59 + (($url == null) ? 43 : $url.hashCode());
        final Object $metadata = this.getMetadata();
        result = result * 59 + (($metadata == null) ? 43 : $metadata.hashCode());
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MojangProfileTexture(url=" + (Object)this.getUrl() + ", metadata=" + this.getMetadata() + ")";
    }
    
    static {
        URL_STRIP_PATTERN = Pattern.compile("^https?://textures\\.minecraft\\.net/texture/");
    }
}
