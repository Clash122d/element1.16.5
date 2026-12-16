// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.placeholders;

import me.neznamy.tab.shared.features.PlaceholderManager;
import org.bukkit.plugin.Plugin;
import me.neznamy.tab.platforms.bukkit.BukkitPlatform;
import me.neznamy.tab.api.AFKProvider;
import me.neznamy.tab.platforms.bukkit.placeholders.afk.None;
import me.neznamy.tab.platforms.bukkit.placeholders.afk.AntiAFKPlus;
import me.neznamy.tab.platforms.bukkit.placeholders.afk.Essentials;
import me.neznamy.tab.platforms.bukkit.placeholders.afk.AutoAFK;
import me.neznamy.tab.platforms.bukkit.placeholders.afk.AFKPlus;
import me.neznamy.tab.platforms.bukkit.placeholders.afk.xAntiAFK;
import java.util.Iterator;
import me.neznamy.tab.shared.placeholders.ServerPlaceholder;
import org.bukkit.Statistic;
import org.bukkit.OfflinePlayer;
import me.neznamy.tab.shared.TAB;
import java.math.BigDecimal;
import org.bukkit.entity.Player;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.placeholders.PlayerPlaceholder;
import java.util.ArrayList;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import java.text.NumberFormat;
import java.util.Locale;
import me.neznamy.tab.shared.placeholders.Placeholder;
import java.util.List;
import net.milkbowl.vault.chat.Chat;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.java.JavaPlugin;
import java.text.DecimalFormat;
import me.neznamy.tab.shared.placeholders.PlaceholderRegistry;

public class BukkitPlaceholderRegistry implements PlaceholderRegistry
{
    public final DecimalFormat decimal2;
    private JavaPlugin plugin;
    private Economy economy;
    private Chat chat;
    private List<Placeholder> placeholders;
    
    public BukkitPlaceholderRegistry(final JavaPlugin plugin) {
        (this.decimal2 = (DecimalFormat)NumberFormat.getNumberInstance(Locale.US)).applyPattern("#.##");
        this.plugin = plugin;
        if (Bukkit.getPluginManager().isPluginEnabled("Vault")) {
            final RegisteredServiceProvider<Economy> rspEconomy = (RegisteredServiceProvider<Economy>)Bukkit.getServicesManager().getRegistration((Class)Economy.class);
            if (rspEconomy != null) {
                this.economy = (Economy)rspEconomy.getProvider();
            }
            final RegisteredServiceProvider<Chat> rspChat = (RegisteredServiceProvider<Chat>)Bukkit.getServicesManager().getRegistration((Class)Chat.class);
            if (rspChat != null) {
                this.chat = (Chat)rspChat.getProvider();
            }
        }
    }
    
    @Override
    public List<Placeholder> registerPlaceholders() {
        (this.placeholders = new ArrayList<Placeholder>()).add(new PlayerPlaceholder("%money%", 1000) {
            @Override
            public String get(final TabPlayer p) {
                if (Bukkit.getPluginManager().isPluginEnabled("Essentials")) {
                    try {
                        final Object essentials = Bukkit.getPluginManager().getPlugin("Essentials");
                        final Object user = essentials.getClass().getMethod("getUser", Player.class).invoke(essentials, p.getPlayer());
                        final BigDecimal money = (BigDecimal)user.getClass().getMethod("getMoney", (Class<?>[])new Class[0]).invoke(user, new Object[0]);
                        return BukkitPlaceholderRegistry.this.decimal2.format(money.doubleValue());
                    }
                    catch (final Exception e) {
                        TAB.getInstance().getErrorManager().printError("Failed to get player balance of " + p.getName() + " using Essentials", e);
                        return "-";
                    }
                }
                if (BukkitPlaceholderRegistry.this.economy != null) {
                    return BukkitPlaceholderRegistry.this.decimal2.format(BukkitPlaceholderRegistry.this.economy.getBalance((OfflinePlayer)p.getPlayer()));
                }
                return "-";
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%displayname%", 500) {
            @Override
            public String get(final TabPlayer p) {
                return ((Player)p.getPlayer()).getDisplayName();
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%deaths%", 1000) {
            @Override
            public String get(final TabPlayer p) {
                return ((Player)p.getPlayer()).getStatistic(Statistic.DEATHS) + "";
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%health%", 100) {
            @Override
            public String get(final TabPlayer p) {
                return (int)Math.ceil(((Player)p.getPlayer()).getHealth()) + "";
            }
        });
        this.placeholders.add(new ServerPlaceholder("%tps%", 1000) {
            @Override
            public String get() {
                try {
                    final Object nmsServer = Bukkit.getServer().getClass().getMethod("getServer", (Class<?>[])new Class[0]).invoke(Bukkit.getServer(), new Object[0]);
                    final double value = ((double[])nmsServer.getClass().getField("recentTps").get(nmsServer))[0];
                    return BukkitPlaceholderRegistry.this.decimal2.format(Math.min(20.0, value));
                }
                catch (final Throwable t) {
                    return "-1";
                }
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%canseeonline%", 2000) {
            @Override
            public String get(final TabPlayer p) {
                int var = 0;
                for (final TabPlayer all : TAB.getInstance().getPlayers()) {
                    if (((Player)p.getPlayer()).canSee((Player)all.getPlayer())) {
                        ++var;
                    }
                }
                return var + "";
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%canseestaffonline%", 2000) {
            @Override
            public String get(final TabPlayer p) {
                int var = 0;
                for (final TabPlayer all : TAB.getInstance().getPlayers()) {
                    if (all.isStaff() && ((Player)p.getPlayer()).canSee((Player)all.getPlayer())) {
                        ++var;
                    }
                }
                return var + "";
            }
        });
        this.registerAFKPlaceholder();
        this.registerVaultPlaceholders();
        this.registerPositionPlaceholders();
        this.registerEssentialsPlaceholders();
        this.registerSyncPlaceholders();
        return this.placeholders;
    }
    
    private void registerAFKPlaceholder() {
        final String noAfk = TAB.getInstance().getConfiguration().config.getString("placeholders.afk-no", "");
        final String yesAfk = TAB.getInstance().getConfiguration().config.getString("placeholders.afk-yes", " &4*&4&lAFK&4*&r");
        AFKProvider afk;
        if (Bukkit.getPluginManager().isPluginEnabled("xAntiAFK")) {
            afk = new xAntiAFK();
        }
        else if (Bukkit.getPluginManager().isPluginEnabled("AFKPlus")) {
            afk = new AFKPlus();
        }
        else if (Bukkit.getPluginManager().isPluginEnabled("AutoAFK")) {
            afk = new AutoAFK();
        }
        else if (Bukkit.getPluginManager().isPluginEnabled("Essentials")) {
            afk = new Essentials();
        }
        else if (Bukkit.getPluginManager().isPluginEnabled("AntiAFKPlus")) {
            afk = new AntiAFKPlus();
        }
        else {
            afk = new None();
        }
        TAB.getInstance().getPlaceholderManager().setAFKProvider(afk);
        this.placeholders.add(new PlayerPlaceholder("%afk%", 500) {
            @Override
            public String get(final TabPlayer p) {
                try {
                    return TAB.getInstance().getPlaceholderManager().getAFKProvider().isAFK(p) ? yesAfk : noAfk;
                }
                catch (final Throwable t) {
                    return TAB.getInstance().getErrorManager().printError("", "Failed to check AFK status of " + p.getName() + " using " + TAB.getInstance().getPlaceholderManager().getAFKProvider().getClass().getSimpleName(), t);
                }
            }
            
            @Override
            public String[] getNestedStrings() {
                return new String[] { yesAfk, noAfk };
            }
        });
    }
    
    private void registerVaultPlaceholders() {
        if (Bukkit.getPluginManager().isPluginEnabled("Vault") && this.chat != null) {
            this.placeholders.add(new PlayerPlaceholder("%vault-prefix%", 500) {
                @Override
                public String get(final TabPlayer p) {
                    final String prefix = BukkitPlaceholderRegistry.this.chat.getPlayerPrefix((Player)p.getPlayer());
                    return (prefix != null) ? prefix : "";
                }
            });
            this.placeholders.add(new PlayerPlaceholder("%vault-suffix%", 500) {
                @Override
                public String get(final TabPlayer p) {
                    final String suffix = BukkitPlaceholderRegistry.this.chat.getPlayerSuffix((Player)p.getPlayer());
                    return (suffix != null) ? suffix : "";
                }
            });
        }
        else {
            this.placeholders.add(new ServerPlaceholder("%vault-prefix%", 1000000) {
                @Override
                public String get() {
                    return "";
                }
            });
            this.placeholders.add(new ServerPlaceholder("%vault-suffix%", 1000000) {
                @Override
                public String get() {
                    return "";
                }
            });
        }
    }
    
    private void registerPositionPlaceholders() {
        this.placeholders.add(new PlayerPlaceholder("%xPos%", 100) {
            @Override
            public String get(final TabPlayer p) {
                return ((Player)p.getPlayer()).getLocation().getBlockX() + "";
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%yPos%", 100) {
            @Override
            public String get(final TabPlayer p) {
                return ((Player)p.getPlayer()).getLocation().getBlockY() + "";
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%zPos%", 100) {
            @Override
            public String get(final TabPlayer p) {
                return ((Player)p.getPlayer()).getLocation().getBlockZ() + "";
            }
        });
    }
    
    private void registerEssentialsPlaceholders() {
        if (Bukkit.getPluginManager().isPluginEnabled("Essentials")) {
            this.placeholders.add(new PlayerPlaceholder("%essentialsnick%", 1000) {
                @Override
                public String get(final TabPlayer p) {
                    String name = null;
                    if (Bukkit.getPluginManager().isPluginEnabled("Essentials")) {
                        try {
                            final Object essentials = Bukkit.getPluginManager().getPlugin("Essentials");
                            final Object user = essentials.getClass().getMethod("getUser", Player.class).invoke(essentials, p.getPlayer());
                            name = (String)user.getClass().getMethod("getNickname", (Class<?>[])new Class[0]).invoke(user, new Object[0]);
                        }
                        catch (final Exception e) {
                            TAB.getInstance().getErrorManager().printError("Failed to get Essentials nickname of " + p.getName(), e);
                        }
                    }
                    if (name == null || name.length() == 0) {
                        return p.getName();
                    }
                    return TAB.getInstance().getConfiguration().getSecretOption("essentials-nickname-prefix", "") + name;
                }
            });
        }
        else {
            this.placeholders.add(new PlayerPlaceholder("%essentialsnick%", 100000000) {
                @Override
                public String get(final TabPlayer p) {
                    return p.getName();
                }
            });
        }
    }
    
    private void registerSyncPlaceholders() {
        final PlaceholderManager pl = TAB.getInstance().getPlaceholderManager();
        for (final String identifier : pl.allUsedPlaceholderIdentifiers) {
            if (identifier.startsWith("%sync:")) {
                int refresh;
                if (pl.serverPlaceholderRefreshIntervals.containsKey(identifier)) {
                    refresh = pl.serverPlaceholderRefreshIntervals.get(identifier);
                }
                else if (pl.playerPlaceholderRefreshIntervals.containsKey(identifier)) {
                    refresh = pl.playerPlaceholderRefreshIntervals.get(identifier);
                }
                else {
                    refresh = pl.defaultRefresh;
                }
                this.placeholders.add(new PlayerPlaceholder(identifier, refresh) {
                    @Override
                    public String get(final TabPlayer p) {
                        Bukkit.getScheduler().runTask((Plugin)BukkitPlaceholderRegistry.this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                final long time = System.nanoTime();
                                final String syncedPlaceholder = PlayerPlaceholder.this.identifier.substring(6, PlayerPlaceholder.this.identifier.length() - 1);
                                final String value = ((BukkitPlatform)TAB.getInstance().getPlatform()).setPlaceholders((Player)p.getPlayer(), "%" + syncedPlaceholder + "%");
                                PlayerPlaceholder.this.lastValue.put(p.getName(), value);
                                if (!PlayerPlaceholder.this.forceUpdate.contains(p.getName())) {
                                    PlayerPlaceholder.this.forceUpdate.add(p.getName());
                                }
                                TAB.getInstance().getCPUManager().addPlaceholderTime(PlayerPlaceholder.this.getIdentifier(), System.nanoTime() - time);
                            }
                        });
                        return this.getLastValue(p);
                    }
                });
            }
        }
    }
}
