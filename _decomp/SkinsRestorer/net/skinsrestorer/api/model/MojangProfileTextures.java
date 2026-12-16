// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.model;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;

public class MojangProfileTextures
{
    private MojangProfileTexture SKIN;
    private MojangProfileTexture CAPE;
    
    public MojangProfileTexture getSKIN() {
        return this.SKIN;
    }
    
    public MojangProfileTexture getCAPE() {
        return this.CAPE;
    }
    
    public void setSKIN(final MojangProfileTexture SKIN) {
        this.SKIN = SKIN;
    }
    
    public void setCAPE(final MojangProfileTexture CAPE) {
        this.CAPE = CAPE;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MojangProfileTextures)) {
            return false;
        }
        final MojangProfileTextures other = (MojangProfileTextures)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$SKIN = this.getSKIN();
        final Object other$SKIN = other.getSKIN();
        Label_0065: {
            if (this$SKIN == null) {
                if (other$SKIN == null) {
                    break Label_0065;
                }
            }
            else if (this$SKIN.equals(other$SKIN)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$CAPE = this.getCAPE();
        final Object other$CAPE = other.getCAPE();
        if (this$CAPE == null) {
            if (other$CAPE == null) {
                return true;
            }
        }
        else if (this$CAPE.equals(other$CAPE)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(@Nullable final Object other) {
        return other instanceof MojangProfileTextures;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $SKIN = this.getSKIN();
        result = result * 59 + (($SKIN == null) ? 43 : $SKIN.hashCode());
        final Object $CAPE = this.getCAPE();
        result = result * 59 + (($CAPE == null) ? 43 : $CAPE.hashCode());
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MojangProfileTextures(SKIN=" + this.getSKIN() + ", CAPE=" + this.getCAPE() + ")";
    }
}
