// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.model;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;

public class MojangProfileTextureMeta
{
    private String model;
    
    public String getModel() {
        return this.model;
    }
    
    public void setModel(final String model) {
        this.model = model;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MojangProfileTextureMeta)) {
            return false;
        }
        final MojangProfileTextureMeta other = (MojangProfileTextureMeta)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$model = this.getModel();
        final Object other$model = other.getModel();
        if (this$model == null) {
            if (other$model == null) {
                return true;
            }
        }
        else if (this$model.equals(other$model)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(@Nullable final Object other) {
        return other instanceof MojangProfileTextureMeta;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $model = this.getModel();
        result = result * 59 + (($model == null) ? 43 : $model.hashCode());
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MojangProfileTextureMeta(model=" + (Object)this.getModel() + ")";
    }
}
