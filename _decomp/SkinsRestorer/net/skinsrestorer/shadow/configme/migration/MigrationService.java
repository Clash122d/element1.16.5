// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.migration;

import net.skinsrestorer.shadow.configme.configurationdata.ConfigurationData;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;

public interface MigrationService
{
    public static final boolean MIGRATION_REQUIRED = true;
    public static final boolean NO_MIGRATION_NEEDED = false;
    
    boolean checkAndMigrate(@NotNull final PropertyReader p0, @NotNull final ConfigurationData p1);
}
