// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate;

import ru.elementcraft.elementtestdonate.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;

public enum ButtonClickType permits ButtonClickType$1, ButtonClickType$2
{
    FIRST {
        @Override
        public long getAdditionTime(final ConfigurationProvider<Configuration> configurationProvider) {
            return ((Configuration)configurationProvider.get()).getDonate().getAdditionTestTime();
        }
    }, 
    SECOND {
        @Override
        public long getAdditionTime(final ConfigurationProvider<Configuration> configurationProvider) {
            return 0L;
        }
    };
    
    public abstract long getAdditionTime(final ConfigurationProvider<Configuration> configurationProvider);
}
