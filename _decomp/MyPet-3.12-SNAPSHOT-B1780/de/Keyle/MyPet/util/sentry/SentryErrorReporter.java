// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry;

import de.Keyle.MyPet.api.Util;
import java.util.HashSet;
import java.util.Set;
import org.apache.logging.log4j.core.filter.AbstractFilter;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.Layout;
import org.apache.logging.log4j.core.Filter;
import org.apache.logging.log4j.core.appender.AbstractAppender;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.api.util.hooks.PluginHook;
import java.util.Optional;
import org.bukkit.configuration.InvalidConfigurationException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ConcurrentModificationException;
import de.Keyle.MyPet.util.sentry.event.BreadcrumbBuilder;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.MyPetApi;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.util.sentry.event.UserBuilder;
import de.Keyle.MyPet.api.MyPetVersion;
import de.Keyle.MyPet.util.sentry.marshaller.gson.GsonSentryClientFactory;
import org.apache.logging.log4j.core.Appender;
import de.Keyle.MyPet.util.sentry.context.Context;
import java.util.UUID;
import de.Keyle.MyPet.api.util.ErrorReporter;

public class SentryErrorReporter implements ErrorReporter
{
    private static UUID serverUUID;
    protected SentryClient sentry;
    protected Context context;
    protected Appender loggerAppender;
    protected boolean enabled;
    protected boolean hooksLoaded;
    
    public SentryErrorReporter() {
        this.loggerAppender = null;
        this.enabled = false;
        this.hooksLoaded = false;
    }
    
    @Override
    public void onEnable() {
        final SentryClientFactory factory = new GsonSentryClientFactory();
        this.sentry = SentryClientFactory.sentryClient("https://14aec086f95d4fbe8a378638c80b68fa@sentry.io/1368849?stacktrace.app.packages=", factory);
        (this.context = this.sentry.getContext()).addTag("plugin_build", "" + MyPetVersion.getBuild());
        this.context.setUser(new UserBuilder().setId(SentryErrorReporter.serverUUID.toString()).build());
        this.sentry.setServerName(Bukkit.getServer().getVersion());
        this.sentry.setRelease(MyPetVersion.getVersion());
        this.sentry.setEnvironment(MyPetVersion.isDevBuild() ? "development" : "production");
        this.addPlugins();
        (this.loggerAppender = (Appender)new MyPetExceptionAppender()).start();
        final Logger logger = (Logger)LogManager.getRootLogger();
        logger.addAppender(this.loggerAppender);
        this.enabled = true;
    }
    
    protected void addPlugins() {
        String plugin = null;
        final List<String> plugins = Arrays.stream(Bukkit.getPluginManager().getPlugins()).map(plugin -> plugin.getName() + " (" + plugin.getDescription().getVersion() + ")").collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        int pluginCounter = 1;
        StringBuilder part = new StringBuilder();
        final Iterator<String> iterator = plugins.iterator();
        while (iterator.hasNext()) {
            plugin = iterator.next();
            if (part.length() + plugin.length() + "\n".length() > 400) {
                this.context.addExtra("plugins_" + pluginCounter, part.toString());
                ++pluginCounter;
                part = new StringBuilder();
            }
            part.append(plugin).append("\n");
        }
        if (part.length() > 0) {
            this.context.addExtra("plugins_" + pluginCounter, part.toString());
        }
    }
    
    protected void addPluginHooks() {
        if (MyPetApi.getPluginHookManager() == null || MyPetApi.getPluginHookManager().getHooks() == null) {
            return;
        }
        String hook = null;
        final List<String> hooks = MyPetApi.getPluginHookManager().getHooks().stream().map(hook -> {
            final PluginHookName hookNameAnnotation = hook.getClass().getAnnotation(PluginHookName.class);
            final String message = hook.getPluginName();
            String message2 = message + " (" + Bukkit.getPluginManager().getPlugin(hook.getPluginName()).getDescription().getVersion() + ")";
            if (!hookNameAnnotation.classPath().equalsIgnoreCase("")) {
                message2 = message2 + " (" + hookNameAnnotation.classPath() + ")";
            }
            final String message3 = message2 + hook.getActivationMessage();
            return message3;
        }).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        int hookCounter = 1;
        StringBuilder part = new StringBuilder();
        final Iterator<String> iterator = hooks.iterator();
        while (iterator.hasNext()) {
            hook = iterator.next();
            if (part.length() + hook.length() + "\n".length() > 400) {
                this.context.addExtra("hooks_" + hookCounter, part.toString());
                ++hookCounter;
                part = new StringBuilder();
            }
            part.append(hook).append("\n");
        }
        if (part.length() > 0) {
            this.context.addExtra("hooks_" + hookCounter, part.toString());
        }
        this.hooksLoaded = true;
    }
    
    @Override
    public void onDisable() {
        if (this.enabled && this.loggerAppender != null) {
            final Logger logger = (Logger)LogManager.getRootLogger();
            this.loggerAppender.stop();
            logger.removeAppender(this.loggerAppender);
        }
        this.enabled = false;
    }
    
    @Override
    public void sendError(final Throwable t, final String... context) {
        if (!this.enabled) {
            return;
        }
        boolean myPetWasCause = this.filter(t);
        for (Throwable throwable = t; throwable.getCause() != null; throwable = throwable.getCause(), myPetWasCause = (myPetWasCause || this.filter(throwable))) {}
        if (!myPetWasCause) {
            return;
        }
        for (final String c : context) {
            this.context.recordBreadcrumb(new BreadcrumbBuilder().setMessage(c).build());
        }
        if (!this.hooksLoaded) {
            this.addPluginHooks();
        }
        this.sentry.sendException(t);
        this.context.clearBreadcrumbs();
    }
    
    protected boolean filter(final Throwable t) {
        if (t instanceof ConcurrentModificationException || t instanceof IOException || t instanceof VirtualMachineError || t instanceof LinkageError || t instanceof FileNotFoundException || t instanceof InvalidConfigurationException) {
            return false;
        }
        final String simpleName = t.getClass().getSimpleName();
        switch (simpleName) {
            case "AuthenticationException": {
                return false;
            }
            default: {
                if (t instanceof NullPointerException) {
                    Optional<StackTraceElement> element = Arrays.stream(t.getStackTrace()).limit(3L).filter(stackTraceElement -> stackTraceElement.getClassName().contains("MyPet")).findFirst();
                    if (!element.isPresent()) {
                        return false;
                    }
                    element = Arrays.stream(t.getStackTrace()).filter(trace -> trace.toString().contains("BukkitAdapter.adapt")).findFirst();
                    if (element.isPresent()) {
                        return false;
                    }
                }
                Optional<StackTraceElement> element = Arrays.stream(t.getStackTrace()).filter(trace -> trace.getClassName().contains("mypet") && trace.getClassName().contains("npc")).findFirst();
                if (element.isPresent()) {
                    return false;
                }
                final long myPetTraces = Arrays.stream(t.getStackTrace()).limit(5L).filter(stackTraceElement -> stackTraceElement.getClassName().contains("MyPet")).count();
                return myPetTraces >= 1L;
            }
        }
    }
    
    public static UUID getServerUUID() {
        return SentryErrorReporter.serverUUID;
    }
    
    public static void setServerUUID(final UUID serverUUID) {
        SentryErrorReporter.serverUUID = serverUUID;
    }
    
    static {
        SentryErrorReporter.serverUUID = UUID.randomUUID();
    }
    
    protected class MyPetExceptionAppender extends AbstractAppender
    {
        protected MyPetExceptionAppender() {
            super("MyPet-Exception-Appender", (Filter)new MyPetFilter(), (Layout)null);
        }
        
        public void append(final LogEvent logEvent) {
            if (logEvent.getThrown() != null) {
                SentryErrorReporter.this.sendError(logEvent.getThrown(), new String[0]);
            }
        }
    }
    
    protected class MyPetFilter extends AbstractFilter
    {
        protected Set<String> alreadySent;
        
        protected MyPetFilter() {
            this.alreadySent = new HashSet<String>();
        }
        
        public Filter.Result filter(final LogEvent event) {
            if (event.getThrown() != null) {
                final Throwable thrown = event.getThrown();
                if (Util.findStringInThrowable(thrown, "MyPet") && !this.alreadySent.contains(thrown.getMessage() + thrown.getStackTrace()[0])) {
                    this.alreadySent.add(thrown.getMessage() + thrown.getStackTrace()[0]);
                    return Filter.Result.ACCEPT;
                }
            }
            return Filter.Result.DENY;
        }
    }
}
