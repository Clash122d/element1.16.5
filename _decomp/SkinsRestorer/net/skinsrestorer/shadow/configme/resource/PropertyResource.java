// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.resource;

import net.skinsrestorer.shadow.configme.configurationdata.ConfigurationData;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface PropertyResource
{
    @NotNull
    PropertyReader createReader();
    
    void exportProperties(@NotNull final ConfigurationData p0);
}
