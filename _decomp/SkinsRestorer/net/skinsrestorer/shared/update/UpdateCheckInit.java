// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.update;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadLocalRandom;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.Optional;
import net.skinsrestorer.shadow.injector.Injector;
import net.skinsrestorer.shared.plugin.SRPlatformAdapter;
import net.skinsrestorer.shared.plugin.SRPlugin;

public class UpdateCheckInit
{
    final SRPlugin plugin;
    final SRPlatformAdapter<?, ?> adapter;
    final UpdateCheckerGitHub updateChecker;
    final UpdateCheckExecutor updateCheckExecutor;
    final Injector injector;
    
    public Optional<UpdateDownloader> getDownloader() {
        final boolean downloaderDisabled = Files.exists(this.plugin.getDataFolder().resolve("noupdate.txt"), new LinkOption[0]);
        final DownloaderClassProvider downloaderClassProvider = this.injector.getIfAvailable(DownloaderClassProvider.class);
        return (downloaderClassProvider == null || downloaderDisabled) ? Optional.empty() : Optional.of((UpdateDownloader)this.injector.getSingleton((Class<T>)downloaderClassProvider.get()));
    }
    
    public void run(final InitCause cause) {
        final UpdateDownloader downloader = this.getDownloader().orElse(null);
        this.updateCheckExecutor.checkUpdate(cause.toUpdateCause(), this.updateChecker, downloader, true);
        final int delayInt = 60 + ThreadLocalRandom.current().nextInt(181);
        this.adapter.runRepeatAsync(() -> this.updateCheckExecutor.checkUpdate(UpdateCause.SCHEDULED, this.updateChecker, downloader, false), delayInt, delayInt, TimeUnit.MINUTES);
    }
    
    @Inject
    public UpdateCheckInit(final SRPlugin plugin, final SRPlatformAdapter<?, ?> adapter, final UpdateCheckerGitHub updateChecker, final UpdateCheckExecutor updateCheckExecutor, final Injector injector) {
        this.plugin = plugin;
        this.adapter = adapter;
        this.updateChecker = updateChecker;
        this.updateCheckExecutor = updateCheckExecutor;
        this.injector = injector;
    }
    
    public enum InitCause
    {
        STARTUP, 
        ERROR;
        
        public UpdateCause toUpdateCause() {
            return (this == InitCause.STARTUP) ? UpdateCause.STARTUP : UpdateCause.ERROR;
        }
        
        static {
            $VALUES = new InitCause[] { InitCause.STARTUP, InitCause.ERROR };
        }
    }
}
