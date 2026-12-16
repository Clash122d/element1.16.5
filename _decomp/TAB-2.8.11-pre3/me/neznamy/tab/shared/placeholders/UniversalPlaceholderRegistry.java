// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders;

import java.util.Collection;
import java.util.Arrays;
import me.neznamy.tab.shared.placeholders.conditions.Condition;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import me.neznamy.tab.shared.permission.LuckPerms;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import java.util.Map;
import me.neznamy.tab.shared.TAB;
import java.util.ArrayList;
import java.util.List;
import java.text.DecimalFormat;

public class UniversalPlaceholderRegistry implements PlaceholderRegistry
{
    private final DecimalFormat decimal2;
    private List<Placeholder> placeholders;
    
    public UniversalPlaceholderRegistry() {
        this.decimal2 = new DecimalFormat("#.##");
    }
    
    @Override
    public List<Placeholder> registerPlaceholders() {
        this.placeholders = new ArrayList<Placeholder>();
        final Map<String, Object> serverAliases = TAB.getInstance().getConfiguration().config.getConfigurationSection("server-aliases");
        this.placeholders.add(new PlayerPlaceholder("%" + TAB.getInstance().getPlatform().getSeparatorType() + "%", 1000) {
            @Override
            public String get(final TabPlayer p) {
                if (serverAliases.containsKey(p.getWorldName())) {
                    return serverAliases.get(p.getWorldName()) + "";
                }
                return p.getWorldName();
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%" + TAB.getInstance().getPlatform().getSeparatorType() + "online%", 1000) {
            @Override
            public String get(final TabPlayer p) {
                int var = 0;
                for (final TabPlayer all : TAB.getInstance().getPlayers()) {
                    if (p.getWorldName().equals(all.getWorldName())) {
                        ++var;
                    }
                }
                return var + "";
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%nick%", 100000000) {
            @Override
            public String get(final TabPlayer p) {
                return p.getName();
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%player%", 100000000) {
            @Override
            public String get(final TabPlayer p) {
                return p.getName();
            }
        });
        final double timeOffset = TAB.getInstance().getConfiguration().config.getDouble("placeholders.time-offset", 0.0);
        final SimpleDateFormat timeFormat = TAB.getInstance().getErrorManager().createDateFormat(TAB.getInstance().getConfiguration().config.getString("placeholders.time-format", "[HH:mm:ss / h:mm a]"), "[HH:mm:ss / h:mm a]");
        this.placeholders.add(new ServerPlaceholder("%time%", 900) {
            @Override
            public String get() {
                return timeFormat.format(new Date(System.currentTimeMillis() + (int)(timeOffset * 3600000.0)));
            }
        });
        final SimpleDateFormat dateFormat = TAB.getInstance().getErrorManager().createDateFormat(TAB.getInstance().getConfiguration().config.getString("placeholders.date-format", "dd.MM.yyyy"), "dd.MM.yyyy");
        this.placeholders.add(new ServerPlaceholder("%date%", 60000) {
            @Override
            public String get() {
                return dateFormat.format(new Date(System.currentTimeMillis() + (int)(timeOffset * 3600000.0)));
            }
        });
        this.placeholders.add(new ServerPlaceholder("%online%", 1000) {
            @Override
            public String get() {
                return TAB.getInstance().getPlayers().size() + "";
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%ping%", 50) {
            @Override
            public String get(final TabPlayer p) {
                return p.getPing() + "";
            }
        });
        this.placeholders.add(new PlayerPlaceholder("%player-version%", 100000000) {
            @Override
            public String get(final TabPlayer p) {
                return p.getVersion().getFriendlyName();
            }
        });
        this.placeholders.add(new ServerPlaceholder("%maxplayers%", 100000000) {
            @Override
            public String get() {
                return TAB.getInstance().getPlatform().getMaxPlayers() + "";
            }
        });
        this.placeholders.add(new ServerPlaceholder("%%", 100000000) {
            @Override
            public String get() {
                return "%";
            }
        });
        this.registerLuckPermsPlaceholders();
        this.registerMemoryPlaceholders();
        this.registerStaffPlaceholders();
        this.registerRankPlaceholder();
        this.registerAnimationPlaceholders();
        if (TAB.getInstance().isPremium()) {
            this.registerConditionPlaceholders();
        }
        return this.placeholders;
    }
    
    private void registerMemoryPlaceholders() {
        this.placeholders.add(new ServerPlaceholder("%memory-used%", 200) {
            @Override
            public String get() {
                return (int)((Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1048576L) + "";
            }
        });
        this.placeholders.add(new ServerPlaceholder("%memory-max%", 100000000) {
            @Override
            public String get() {
                return (int)(Runtime.getRuntime().maxMemory() / 1048576L) + "";
            }
        });
        this.placeholders.add(new ServerPlaceholder("%memory-used-gb%", 200) {
            @Override
            public String get() {
                return UniversalPlaceholderRegistry.this.decimal2.format((Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024.0f / 1024.0f / 1024.0f) + "";
            }
        });
        this.placeholders.add(new ServerPlaceholder("%memory-max-gb%", 100000000) {
            @Override
            public String get() {
                return UniversalPlaceholderRegistry.this.decimal2.format(Runtime.getRuntime().maxMemory() / 1024.0f / 1024.0f / 1024.0f) + "";
            }
        });
    }
    
    private void registerLuckPermsPlaceholders() {
        if (TAB.getInstance().getPermissionPlugin() instanceof LuckPerms) {
            this.placeholders.add(new PlayerPlaceholder("%luckperms-prefix%", 500) {
                @Override
                public String get(final TabPlayer p) {
                    return ((LuckPerms)TAB.getInstance().getPermissionPlugin()).getPrefix(p);
                }
            });
            this.placeholders.add(new PlayerPlaceholder("%luckperms-suffix%", 500) {
                @Override
                public String get(final TabPlayer p) {
                    return ((LuckPerms)TAB.getInstance().getPermissionPlugin()).getSuffix(p);
                }
            });
        }
    }
    
    private void registerStaffPlaceholders() {
        this.placeholders.add(new ServerPlaceholder("%staffonline%", 2000) {
            @Override
            public String get() {
                int var = 0;
                for (final TabPlayer all : TAB.getInstance().getPlayers()) {
                    if (all.isStaff()) {
                        ++var;
                    }
                }
                return var + "";
            }
        });
        this.placeholders.add(new ServerPlaceholder("%nonstaffonline%", 2000) {
            @Override
            public String get() {
                int var = TAB.getInstance().getPlayers().size();
                for (final TabPlayer all : TAB.getInstance().getPlayers()) {
                    if (all.isStaff()) {
                        --var;
                    }
                }
                return var + "";
            }
        });
    }
    
    private void registerRankPlaceholder() {
        final Map<Object, Object> rankAliases = TAB.getInstance().getConfiguration().config.getConfigurationSection("rank-aliases");
        this.placeholders.add(new PlayerPlaceholder("%rank%", 1000) {
            @Override
            public String get(final TabPlayer p) {
                for (final Map.Entry<Object, Object> entry : rankAliases.entrySet()) {
                    if (String.valueOf(entry.getKey()).equalsIgnoreCase(p.getGroup())) {
                        return entry.getValue().toString();
                    }
                }
                if (rankAliases.containsKey("_OTHER_")) {
                    return rankAliases.get("_OTHER_").toString();
                }
                return p.getGroup();
            }
            
            @Override
            public String[] getNestedStrings() {
                final Set<String> list = new HashSet<String>();
                for (final Object value : rankAliases.values()) {
                    list.add(String.valueOf(value).replace("%rank%", ""));
                }
                return list.toArray(new String[0]);
            }
        });
    }
    
    private void registerAnimationPlaceholders() {
        for (final Object s : TAB.getInstance().getConfiguration().animation.getConfigurationSection("animations").keySet()) {
            final Animation a = new Animation(s + "", TAB.getInstance().getConfiguration().animation.getStringList("animations." + s + ".texts"), TAB.getInstance().getConfiguration().animation.getInt("animations." + s + ".change-interval", 0));
            this.placeholders.add(new ServerPlaceholder("%animation:" + a.getName() + "%", 50) {
                @Override
                public String get() {
                    return a.getMessage();
                }
                
                @Override
                public String[] getNestedStrings() {
                    return a.getAllMessages();
                }
            });
        }
    }
    
    private void registerConditionPlaceholders() {
        Condition.conditions = new HashMap<String, Condition>();
        for (final Object condition : TAB.getInstance().getConfiguration().premiumconfig.getConfigurationSection("conditions").keySet()) {
            final List<String> list = TAB.getInstance().getConfiguration().premiumconfig.getStringList("conditions." + condition + ".conditions");
            final String type = TAB.getInstance().getConfiguration().premiumconfig.getString("conditions." + condition + ".type");
            final String yes = TAB.getInstance().getConfiguration().premiumconfig.getString("conditions." + condition + ".true");
            final String no = TAB.getInstance().getConfiguration().premiumconfig.getString("conditions." + condition + ".false");
            final Condition c = Condition.compile(condition + "", list, type, yes, no);
            Condition.conditions.put(condition + "", c);
            this.placeholders.add(new PlayerPlaceholder("%condition:" + c.getName() + "%", (int)TAB.getInstance().getConfiguration().config.getInt("placeholderapi-refresh-intervals.default-refresh-interval", 100)) {
                @Override
                public String get(final TabPlayer p) {
                    return c.getText(p);
                }
                
                @Override
                public String[] getNestedStrings() {
                    final List<String> list = new ArrayList<String>(Arrays.asList(super.getNestedStrings()));
                    list.addAll(Arrays.asList(c.yes, c.no));
                    return list.toArray(new String[0]);
                }
            });
        }
    }
}
