// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.model;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;

public class MojangProfileResponse
{
    private long timestamp;
    private String profileId;
    private String profileName;
    private boolean signatureRequired;
    private MojangProfileTextures textures;
    
    public long getTimestamp() {
        return this.timestamp;
    }
    
    public String getProfileId() {
        return this.profileId;
    }
    
    public String getProfileName() {
        return this.profileName;
    }
    
    public boolean isSignatureRequired() {
        return this.signatureRequired;
    }
    
    public MojangProfileTextures getTextures() {
        return this.textures;
    }
    
    public void setTimestamp(final long timestamp) {
        this.timestamp = timestamp;
    }
    
    public void setProfileId(final String profileId) {
        this.profileId = profileId;
    }
    
    public void setProfileName(final String profileName) {
        this.profileName = profileName;
    }
    
    public void setSignatureRequired(final boolean signatureRequired) {
        this.signatureRequired = signatureRequired;
    }
    
    public void setTextures(final MojangProfileTextures textures) {
        this.textures = textures;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MojangProfileResponse)) {
            return false;
        }
        final MojangProfileResponse other = (MojangProfileResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getTimestamp() != other.getTimestamp()) {
            return false;
        }
        if (this.isSignatureRequired() != other.isSignatureRequired()) {
            return false;
        }
        final Object this$profileId = this.getProfileId();
        final Object other$profileId = other.getProfileId();
        Label_0092: {
            if (this$profileId == null) {
                if (other$profileId == null) {
                    break Label_0092;
                }
            }
            else if (this$profileId.equals(other$profileId)) {
                break Label_0092;
            }
            return false;
        }
        final Object this$profileName = this.getProfileName();
        final Object other$profileName = other.getProfileName();
        Label_0129: {
            if (this$profileName == null) {
                if (other$profileName == null) {
                    break Label_0129;
                }
            }
            else if (this$profileName.equals(other$profileName)) {
                break Label_0129;
            }
            return false;
        }
        final Object this$textures = this.getTextures();
        final Object other$textures = other.getTextures();
        if (this$textures == null) {
            if (other$textures == null) {
                return true;
            }
        }
        else if (this$textures.equals(other$textures)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(@Nullable final Object other) {
        return other instanceof MojangProfileResponse;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $timestamp = this.getTimestamp();
        result = result * 59 + (int)($timestamp >>> 32 ^ $timestamp);
        result = result * 59 + (this.isSignatureRequired() ? 79 : 97);
        final Object $profileId = this.getProfileId();
        result = result * 59 + (($profileId == null) ? 43 : $profileId.hashCode());
        final Object $profileName = this.getProfileName();
        result = result * 59 + (($profileName == null) ? 43 : $profileName.hashCode());
        final Object $textures = this.getTextures();
        result = result * 59 + (($textures == null) ? 43 : $textures.hashCode());
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MojangProfileResponse(timestamp=" + this.getTimestamp() + ", profileId=" + (Object)this.getProfileId() + ", profileName=" + (Object)this.getProfileName() + ", signatureRequired=" + this.isSignatureRequired() + ", textures=" + this.getTextures() + ")";
    }
}
