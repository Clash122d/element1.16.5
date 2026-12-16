// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.configurationdata.CommentsConfiguration;

public interface SettingsHolder
{
    default void registerComments(@NotNull final CommentsConfiguration conf) {
    }
}
