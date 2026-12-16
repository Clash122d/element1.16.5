// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.perm;

import java.util.Optional;
import com.google.common.collect.ImmutableSet;
import java.util.logging.Level;
import java.util.Iterator;
import com.earth2me.essentials.perm.impl.AbstractVaultHandler;
import org.bukkit.plugin.Plugin;
import com.earth2me.essentials.perm.impl.ConfigPermissionsHandler;
import java.util.Arrays;
import com.earth2me.essentials.perm.impl.SuperpermsHandler;
import com.earth2me.essentials.perm.impl.GenericVaultHandler;
import com.earth2me.essentials.perm.impl.ModernVaultHandler;
import com.earth2me.essentials.perm.impl.LuckPermsHandler;
import java.util.function.Supplier;
import com.earth2me.essentials.User;
import java.util.function.Function;
import com.earth2me.essentials.utils.TriState;
import org.bukkit.entity.Player;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.OfflinePlayer;
import com.earth2me.essentials.Essentials;

public class PermissionsHandler implements IPermissionsHandler
{
    private final transient String defaultGroup = "default";
    private final transient Essentials ess;
    private transient IPermissionsHandler handler;
    private transient boolean useSuperperms;
    private Class<?> lastHandler;
    
    public PermissionsHandler(final Essentials plugin, final boolean useSuperperms) {
        this.handler = null;
        this.lastHandler = null;
        this.ess = plugin;
        this.useSuperperms = useSuperperms;
    }
    
    @Override
    public String getGroup(final OfflinePlayer base) {
        final long start = System.nanoTime();
        String group = this.handler.getGroup(base);
        if (group == null) {
            group = "default";
        }
        this.checkPermLag(start, String.format("Getting group for %s", base.getName()));
        return group;
    }
    
    @Override
    public List<String> getGroups(final OfflinePlayer base) {
        final long start = System.nanoTime();
        final List<String> groups = new ArrayList<String>();
        groups.add("default");
        groups.addAll(this.handler.getGroups(base));
        this.checkPermLag(start, String.format("Getting groups for %s", base.getName()));
        return Collections.unmodifiableList((List<? extends String>)groups);
    }
    
    @Override
    public List<String> getGroups() {
        final long start = System.nanoTime();
        List<String> groups = this.handler.getGroups();
        if (groups == null || groups.isEmpty()) {
            groups = Collections.singletonList("default");
        }
        this.checkPermLag(start, "Getting all groups");
        return Collections.unmodifiableList((List<? extends String>)groups);
    }
    
    @Override
    public boolean addToGroup(final OfflinePlayer base, final String group) {
        final long start = System.nanoTime();
        final boolean result = this.handler.addToGroup(base, group);
        this.checkPermLag(start, String.format("Adding group to %s", base.getName()));
        return result;
    }
    
    @Override
    public boolean removeFromGroup(final OfflinePlayer base, final String group) {
        final long start = System.nanoTime();
        final boolean result = this.handler.removeFromGroup(base, group);
        this.checkPermLag(start, String.format("Removing group from %s", base.getName()));
        return result;
    }
    
    @Override
    public boolean canBuild(final Player base, final String group) {
        return this.handler.canBuild(base, group);
    }
    
    @Override
    public boolean inGroup(final Player base, final String group) {
        final long start = System.nanoTime();
        final boolean result = this.handler.inGroup(base, group);
        this.checkPermLag(start, String.format("Checking if %s is in group %s", base.getName(), group));
        return result;
    }
    
    @Override
    public boolean hasPermission(final Player base, final String node) {
        return this.handler.hasPermission(base, node);
    }
    
    @Override
    public boolean isPermissionSet(final Player base, final String node) {
        return this.handler.isPermissionSet(base, node);
    }
    
    @Override
    public TriState isPermissionSetExact(final Player base, final String node) {
        return this.handler.isPermissionSetExact(base, node);
    }
    
    @Override
    public String getPrefix(final Player base) {
        final long start = System.nanoTime();
        String prefix = this.handler.getPrefix(base);
        if (prefix == null) {
            prefix = "";
        }
        this.checkPermLag(start, String.format("Getting prefix for %s", base.getName()));
        return prefix;
    }
    
    @Override
    public String getSuffix(final Player base) {
        final long start = System.nanoTime();
        String suffix = this.handler.getSuffix(base);
        if (suffix == null) {
            suffix = "";
        }
        this.checkPermLag(start, String.format("Getting suffix for %s", base.getName()));
        return suffix;
    }
    
    @Override
    public void registerContext(final String context, final Function<User, Iterable<String>> calculator, final Supplier<Iterable<String>> suggestions) {
        this.handler.registerContext(context, calculator, suggestions);
    }
    
    @Override
    public void unregisterContexts() {
        this.handler.unregisterContexts();
    }
    
    @Override
    public String getBackendName() {
        return this.handler.getBackendName();
    }
    
    @Override
    public boolean tryProvider(final Essentials ess) {
        return true;
    }
    
    public void checkPermissions() {
        final List<Class<? extends SuperpermsHandler>> providerClazz = (List<Class<? extends SuperpermsHandler>>)Arrays.asList(LuckPermsHandler.class, ModernVaultHandler.class, GenericVaultHandler.class, SuperpermsHandler.class);
        for (final Class<? extends IPermissionsHandler> providerClass : providerClazz) {
            try {
                final IPermissionsHandler provider = (IPermissionsHandler)providerClass.newInstance();
                if (!provider.tryProvider(this.ess)) {
                    continue;
                }
                if (provider.getClass().isInstance(this.handler)) {
                    return;
                }
                if (this.handler != null) {
                    this.unregisterContexts();
                }
                this.handler = provider;
                this.initContexts();
                break;
            }
            catch (final Throwable t) {}
        }
        if (this.handler == null) {
            if (this.useSuperperms) {
                this.handler = new SuperpermsHandler();
            }
            else {
                this.handler = new ConfigPermissionsHandler((Plugin)this.ess);
            }
        }
        final Class<?> handlerClass = this.handler.getClass();
        if (this.lastHandler != null && this.lastHandler == handlerClass) {
            return;
        }
        this.lastHandler = handlerClass;
        if (this.handler instanceof AbstractVaultHandler) {
            String enabledPermsPlugin = ((AbstractVaultHandler)this.handler).getEnabledPermsPlugin();
            if (enabledPermsPlugin == null) {
                enabledPermsPlugin = "generic";
            }
            this.ess.getLogger().info("Using Vault based permissions (" + enabledPermsPlugin + ")");
        }
        else if (this.handler.getClass() == SuperpermsHandler.class) {
            if (this.handler.tryProvider(this.ess)) {
                this.ess.getLogger().warning("Detected supported permissions plugin " + ((SuperpermsHandler)this.handler).getEnabledPermsPlugin() + " without Vault installed.");
                this.ess.getLogger().warning("Features such as chat prefixes/suffixes and group-related functionality will not work until you install Vault.");
            }
            this.ess.getLogger().info("Using superperms-based permissions.");
        }
        else if (this.handler.getClass() == ConfigPermissionsHandler.class) {
            this.ess.getLogger().info("Using config file enhanced permissions.");
            this.ess.getLogger().info("Permissions listed in as player-commands will be given to all users.");
        }
    }
    
    public void setUseSuperperms(final boolean useSuperperms) {
        this.useSuperperms = useSuperperms;
    }
    
    public String getName() {
        return this.handler.getClass().getSimpleName().replace("Provider", "");
    }
    
    private void checkPermLag(final long start, final String summary) {
        final long elapsed = System.nanoTime() - start;
        if (elapsed > this.ess.getSettings().getPermissionsLagWarning()) {
            this.ess.getLogger().log(Level.WARNING, String.format("Permissions lag notice with (%s). Response took %fms. Summary: %s", this.getName(), elapsed / 1000000.0, summary));
        }
    }
    
    private void initContexts() {
        this.registerContext("essentials:afk", user -> Collections.singleton(String.valueOf(user.isAfk())), () -> ImmutableSet.of((Object)"true", (Object)"false"));
        this.registerContext("essentials:muted", user -> Collections.singleton(String.valueOf(user.isMuted())), () -> ImmutableSet.of((Object)"true", (Object)"false"));
        this.registerContext("essentials:vanished", user -> Collections.singleton(String.valueOf(user.isHidden())), () -> ImmutableSet.of((Object)"true", (Object)"false"));
        this.registerContext("essentials:jailed", user -> Collections.singleton(String.valueOf(user.isJailed())), () -> ImmutableSet.of((Object)"true", (Object)"false"));
        this.registerContext("essentials:jail", user -> Optional.ofNullable(user.getJail()).map(xva$0 -> Arrays.asList(xva$0)).orElse(Collections.emptyList()), () -> {
            try {
                return this.ess.getJails().getList();
            }
            catch (final Exception e) {
                return (Iterable<String>)Collections.emptyList();
            }
        });
    }
}
