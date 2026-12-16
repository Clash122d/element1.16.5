// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.plugin;

import net.skinsrestorer.shared.update.UpdateCheckInit;
import net.skinsrestorer.shared.log.SRLogLevel;
import java.util.Objects;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shadow.injector.InjectorBuilder;
import java.nio.file.Path;
import net.skinsrestorer.shared.log.SRPlatformLogger;
import net.skinsrestorer.shadow.injector.Injector;
import java.util.function.Consumer;

public class SRBootstrapper
{
    public static void startPlugin(final Consumer<Runnable> shutdownHookConsumer, final Consumer<Injector> platformRegister, final SRPlatformLogger isrLogger, final boolean loggerColor, final Class<? extends SRPlatformAdapter<?, ?>> adapterClass, final Class<?> srPlatformClass, final Path dataFolder, final Class<? extends SRPlatformInit> initCLass) {
        SRPlugin srPlugin = null;
        try {
            final Injector injector = new InjectorBuilder().addDefaultHandlers("net.skinsrestorer").create();
            platformRegister.accept(injector);
            injector.register(SRLogger.class, new SRLogger(isrLogger, loggerColor));
            final SRPlatformAdapter<?, ?> adapter = injector.getSingleton(adapterClass);
            injector.register(SRPlatformAdapter.class, adapter);
            if (adapter instanceof SRServerAdapter) {
                final SRServerAdapter<?, ?> serverAdapter = (SRServerAdapter)adapter;
                injector.register(SRServerAdapter.class, serverAdapter);
            }
            else if (adapter instanceof SRProxyAdapter) {
                final SRProxyAdapter<?, ?> proxyAdapter = (SRProxyAdapter)adapter;
                injector.register(SRProxyAdapter.class, proxyAdapter);
            }
            srPlugin = new SRPlugin(injector, dataFolder);
            injector.getSingleton(srPlatformClass);
            final SRPlugin obj = srPlugin;
            Objects.requireNonNull(obj);
            shutdownHookConsumer.accept(obj::shutdown);
            srPlugin.startup(initCLass);
        }
        catch (final Throwable t) {
            isrLogger.log(SRLogLevel.SEVERE, "An unexpected error occurred while starting the plugin. Please check the console for more details.", t);
            if (SRPlugin.isUnitTest()) {
                throw new AssertionError((Object)t);
            }
        }
        if (srPlugin != null && !srPlugin.isUpdaterInitialized()) {
            isrLogger.log(SRLogLevel.WARNING, "Updater was not initialized, a error occurred while starting the plugin. Forcing updater to initialize.");
            try {
                srPlugin.initUpdateCheck(UpdateCheckInit.InitCause.ERROR);
            }
            catch (final Throwable t) {
                isrLogger.log(SRLogLevel.SEVERE, "An unexpected error occurred while initializing the updater. Please check the console for more details.", t);
            }
        }
    }
}
