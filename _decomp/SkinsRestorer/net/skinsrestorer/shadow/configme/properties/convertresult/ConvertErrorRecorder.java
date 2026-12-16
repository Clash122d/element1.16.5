// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties.convertresult;

import net.skinsrestorer.shadow.jbannotations.NotNull;

public class ConvertErrorRecorder
{
    private boolean hasError;
    
    public void setHasError(@NotNull final String reason) {
        this.hasError = true;
    }
    
    public boolean isFullyValid() {
        return !this.hasError;
    }
}
