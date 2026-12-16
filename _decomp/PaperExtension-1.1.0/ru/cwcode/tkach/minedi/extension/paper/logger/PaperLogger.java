// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.extension.paper.logger;

import ru.cwcode.tkach.minedi.logging.preprocess.DynamicPrefixLogPrefixer;
import ru.cwcode.tkach.minedi.logging.LogLevel;
import ru.cwcode.tkach.minedi.logging.LogState;
import ru.cwcode.cwutils.l10n.L10nPlatform;
import ru.cwcode.cwutils.config.SimpleConfig;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.cwutils.l10n.PaperL10nPlatform;
import ru.cwcode.tkach.minedi.extension.paper.PaperPlatform;
import ru.cwcode.tkach.minedi.logging.Log;

public class PaperLogger extends Log
{
    public PaperLogger(final PaperPlatform plugin) {
        final SimpleConfig config = new SimpleConfig("logger", (L10nPlatform)new PaperL10nPlatform((JavaPlugin)plugin, plugin.getFile()));
        final LogState logState = new LogState();
        for (final LogLevel value : LogLevel.values()) {
            final String logLevelState = config.get(value.name().toLowerCase(), "default");
            if (!logLevelState.equals("default")) {
                logState.setEnabled(value, Boolean.parseBoolean(logLevelState));
            }
        }
        this.consumers.add(new PaperLogConsumer(logState, plugin));
        this.prefixers.addFirst(new DynamicPrefixLogPrefixer(() -> Thread.currentThread().getName()));
    }
}
