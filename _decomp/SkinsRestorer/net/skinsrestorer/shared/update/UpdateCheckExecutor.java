// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.update;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.config.AdvancedConfig;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.plugin.SRPlatformAdapter;

public class UpdateCheckExecutor
{
    private final SRPlatformAdapter<?, ?> adapter;
    private final SettingsManager settings;
    
    public void checkUpdate(final UpdateCause cause, final UpdateCheckerGitHub updateChecker, final UpdateDownloader downloader, final boolean isSync) {
        if (this.settings.getProperty(AdvancedConfig.NO_CONNECTIONS)) {
            updateChecker.printUpToDate(UpdateCause.NO_NETWORK);
            return;
        }
        final Runnable check = () -> updateChecker.checkForUpdate(cause, downloader);
        if (isSync) {
            this.adapter.runAsync(check);
        }
        else {
            check.run();
        }
    }
    
    @Inject
    public UpdateCheckExecutor(final SRPlatformAdapter<?, ?> adapter, final SettingsManager settings) {
        this.adapter = adapter;
        this.settings = settings;
    }
}
