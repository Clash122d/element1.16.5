// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.regex.Matcher;
import me.neznamy.tab.api.TABAPI;
import me.neznamy.tab.shared.features.interfaces.Feature;
import java.util.Arrays;
import java.util.Iterator;
import me.neznamy.tab.shared.placeholders.ServerPlaceholder;
import me.neznamy.tab.shared.placeholders.PlayerPlaceholder;
import java.util.Collection;
import me.neznamy.tab.shared.placeholders.RelationalPlaceholder;
import me.neznamy.tab.shared.features.interfaces.Refreshable;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.cpu.UsageType;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import me.neznamy.tab.shared.placeholders.PlaceholderRegistry;
import java.util.List;
import me.neznamy.tab.api.AFKProvider;
import me.neznamy.tab.shared.placeholders.Placeholder;
import java.util.Set;
import java.util.Map;
import me.neznamy.tab.shared.TAB;
import java.util.regex.Pattern;
import me.neznamy.tab.shared.features.interfaces.Loadable;
import me.neznamy.tab.shared.features.interfaces.QuitEventListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;

public class PlaceholderManager implements JoinEventListener, QuitEventListener, Loadable
{
    private final Pattern placeholderPattern;
    private TAB tab;
    public int defaultRefresh;
    public Map<String, Integer> serverPlaceholderRefreshIntervals;
    public Map<String, Integer> playerPlaceholderRefreshIntervals;
    private Map<String, Integer> relationalPlaceholderRefreshIntervals;
    public Set<String> allUsedPlaceholderIdentifiers;
    public Map<String, Placeholder> registeredPlaceholders;
    private AFKProvider afk;
    private List<PlaceholderRegistry> registry;
    public long lastSuccessfulRefresh;
    
    public PlaceholderManager(final TAB tab) {
        this.placeholderPattern = Pattern.compile("%([^%]*)%");
        this.serverPlaceholderRefreshIntervals = new HashMap<String, Integer>();
        this.playerPlaceholderRefreshIntervals = new HashMap<String, Integer>();
        this.relationalPlaceholderRefreshIntervals = new HashMap<String, Integer>();
        this.allUsedPlaceholderIdentifiers = new HashSet<String>();
        this.registeredPlaceholders = new HashMap<String, Placeholder>();
        this.registry = new ArrayList<PlaceholderRegistry>();
        this.tab = tab;
        this.findAllUsed(tab.getConfiguration().config.getValues());
        this.findAllUsed(tab.getConfiguration().animation.getValues());
        this.findAllUsed(tab.getConfiguration().bossbar.getValues());
        if (tab.getConfiguration().premiumconfig != null) {
            this.findAllUsed(tab.getConfiguration().premiumconfig.getValues());
        }
        this.loadRefreshIntervals();
        final AtomicInteger atomic = new AtomicInteger();
        tab.getCPUManager().startRepeatingMeasuredTask(50, "refreshing placeholders", this.getFeatureType(), UsageType.REPEATING_TASK, new Runnable() {
            @Override
            public void run() {
                final int loopTime = atomic.addAndGet(50);
                final Set<TabPlayer> players = new HashSet<TabPlayer>();
                for (final TabPlayer p : tab.getPlayers()) {
                    if (p.isLoaded()) {
                        players.add(p);
                    }
                }
                final Map<TabPlayer, Set<Refreshable>> update = new HashMap<TabPlayer, Set<Refreshable>>();
                final Map<TabPlayer, Set<Refreshable>> forceUpdate = new HashMap<TabPlayer, Set<Refreshable>>();
                boolean somethingChanged = false;
                for (final String identifier : PlaceholderManager.this.allUsedPlaceholderIdentifiers) {
                    final Placeholder placeholder = PlaceholderManager.this.getPlaceholder(identifier);
                    if (placeholder == null) {
                        continue;
                    }
                    if (loopTime % placeholder.getRefresh() != 0) {
                        continue;
                    }
                    if (placeholder instanceof RelationalPlaceholder) {
                        final RelationalPlaceholder relPlaceholder = (RelationalPlaceholder)placeholder;
                        final long startTime = System.nanoTime();
                        for (final TabPlayer p2 : players) {
                            for (final TabPlayer p3 : players) {
                                if (relPlaceholder.update(p2, p3)) {
                                    if (!forceUpdate.containsKey(p3)) {
                                        forceUpdate.put(p3, new HashSet<Refreshable>());
                                    }
                                    forceUpdate.get(p3).addAll(PlaceholderManager.this.getPlaceholderUsage(relPlaceholder.getIdentifier()));
                                    somethingChanged = true;
                                }
                                if (relPlaceholder.update(p3, p2)) {
                                    if (!forceUpdate.containsKey(p2)) {
                                        forceUpdate.put(p2, new HashSet<Refreshable>());
                                    }
                                    forceUpdate.get(p2).addAll(PlaceholderManager.this.getPlaceholderUsage(relPlaceholder.getIdentifier()));
                                    somethingChanged = true;
                                }
                            }
                        }
                        tab.getCPUManager().addPlaceholderTime(relPlaceholder.getIdentifier(), System.nanoTime() - startTime);
                    }
                    if (placeholder instanceof PlayerPlaceholder) {
                        final long startTime2 = System.nanoTime();
                        for (final TabPlayer all : players) {
                            if (((PlayerPlaceholder)placeholder).update(all)) {
                                if (!update.containsKey(all)) {
                                    update.put(all, new HashSet<Refreshable>());
                                }
                                update.get(all).addAll(PlaceholderManager.this.getPlaceholderUsage(placeholder.getIdentifier()));
                                somethingChanged = true;
                            }
                        }
                        tab.getCPUManager().addPlaceholderTime(placeholder.getIdentifier(), System.nanoTime() - startTime2);
                    }
                    if (!(placeholder instanceof ServerPlaceholder)) {
                        continue;
                    }
                    final long startTime2 = System.nanoTime();
                    if (((ServerPlaceholder)placeholder).update()) {
                        final Set<Refreshable> usage = PlaceholderManager.this.getPlaceholderUsage(placeholder.getIdentifier());
                        somethingChanged = true;
                        for (final TabPlayer all2 : players) {
                            if (!update.containsKey(all2)) {
                                update.put(all2, new HashSet<Refreshable>());
                            }
                            update.get(all2).addAll(usage);
                        }
                    }
                    tab.getCPUManager().addPlaceholderTime(placeholder.getIdentifier(), System.nanoTime() - startTime2);
                }
                if (somethingChanged) {
                    PlaceholderManager.this.refresh(forceUpdate, update);
                }
                PlaceholderManager.this.lastSuccessfulRefresh = System.currentTimeMillis();
            }
        });
    }
    
    private void loadRefreshIntervals() {
        for (final Object category : this.tab.getConfiguration().config.getConfigurationSection("placeholderapi-refresh-intervals").keySet()) {
            if (!Arrays.asList("default-refresh-interval", "server", "player", "relational").contains(category.toString())) {
                this.tab.getErrorManager().startupWarn("Unknown placeholder category \"" + category + "\". Valid categories are \"server\", \"player\" and \"relational\"");
            }
        }
        this.defaultRefresh = this.tab.getConfiguration().config.getInt("placeholderapi-refresh-intervals.default-refresh-interval", 100);
        for (final Map.Entry<Object, Object> placeholder : this.tab.getConfiguration().config.getConfigurationSection("placeholderapi-refresh-intervals.server").entrySet()) {
            this.serverPlaceholderRefreshIntervals.put(placeholder.getKey() + "", this.tab.getErrorManager().parseInteger(placeholder.getValue() + "", this.defaultRefresh, "refresh interval"));
            this.tab.debug("Loaded refresh " + placeholder.getValue() + " for SERVER placeholder " + placeholder.getKey());
        }
        for (final Map.Entry<Object, Object> placeholder : this.tab.getConfiguration().config.getConfigurationSection("placeholderapi-refresh-intervals.player").entrySet()) {
            this.playerPlaceholderRefreshIntervals.put(placeholder.getKey() + "", this.tab.getErrorManager().parseInteger(placeholder.getValue() + "", this.defaultRefresh, "refresh interval"));
            this.tab.debug("Loaded refresh " + placeholder.getValue() + " for PLAYER placeholder " + placeholder.getKey());
        }
        for (final Map.Entry<Object, Object> placeholder : this.tab.getConfiguration().config.getConfigurationSection("placeholderapi-refresh-intervals.relational").entrySet()) {
            this.relationalPlaceholderRefreshIntervals.put(placeholder.getKey() + "", this.tab.getErrorManager().parseInteger(placeholder.getValue() + "", this.defaultRefresh, "refresh interval"));
            this.tab.debug("Loaded refresh " + placeholder.getValue() + " for RELATIONAL placeholder " + placeholder.getKey());
        }
    }
    
    private void refresh(final Map<TabPlayer, Set<Refreshable>> forceUpdate, final Map<TabPlayer, Set<Refreshable>> update) {
        for (final Map.Entry<TabPlayer, Set<Refreshable>> entry : update.entrySet()) {
            if (forceUpdate.containsKey(entry.getKey())) {
                entry.getValue().removeAll(forceUpdate.get(entry.getKey()));
            }
        }
        this.tab.getCPUManager().runTask("refreshing", new Runnable() {
            @Override
            public void run() {
                for (final Map.Entry<TabPlayer, Set<Refreshable>> entry : forceUpdate.entrySet()) {
                    for (final Refreshable r : entry.getValue()) {
                        final long startTime = System.nanoTime();
                        r.refresh(entry.getKey(), true);
                        PlaceholderManager.this.tab.getCPUManager().addTime(r.getFeatureType(), UsageType.REFRESHING, System.nanoTime() - startTime);
                    }
                }
                for (final Map.Entry<TabPlayer, Set<Refreshable>> entry : update.entrySet()) {
                    for (final Refreshable r : entry.getValue()) {
                        final long startTime = System.nanoTime();
                        r.refresh(entry.getKey(), false);
                        PlaceholderManager.this.tab.getCPUManager().addTime(r.getFeatureType(), UsageType.REFRESHING, System.nanoTime() - startTime);
                    }
                }
            }
        });
    }
    
    public Set<Refreshable> getPlaceholderUsage(final String identifier) {
        final Set<Refreshable> set = new HashSet<Refreshable>();
        for (final Feature r : new ArrayList(this.tab.getFeatureManager().getAllFeatures())) {
            if (!(r instanceof Refreshable)) {
                continue;
            }
            if (!((Refreshable)r).getUsedPlaceholders().contains(identifier)) {
                continue;
            }
            set.add((Refreshable)r);
        }
        return set;
    }
    
    @Override
    public void load() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            this.onJoin(p);
        }
    }
    
    @Override
    public void unload() {
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        for (final Placeholder pl : this.getAllPlaceholders()) {
            if (pl instanceof RelationalPlaceholder) {
                for (final TabPlayer all : this.tab.getPlayers()) {
                    ((RelationalPlaceholder)pl).update(connectedPlayer, all);
                    ((RelationalPlaceholder)pl).update(all, connectedPlayer);
                }
            }
            if (pl instanceof PlayerPlaceholder) {
                ((PlayerPlaceholder)pl).update(connectedPlayer);
            }
        }
    }
    
    @Override
    public void onQuit(final TabPlayer disconnectedPlayer) {
        for (final Placeholder pl : this.getAllPlaceholders()) {
            if (pl instanceof RelationalPlaceholder) {
                for (final TabPlayer all : this.tab.getPlayers()) {
                    ((RelationalPlaceholder)pl).lastValue.remove(all.getName() + "-" + disconnectedPlayer.getName());
                    ((RelationalPlaceholder)pl).lastValue.remove(disconnectedPlayer.getName() + "-" + all.getName());
                }
            }
            if (pl instanceof PlayerPlaceholder) {
                ((PlayerPlaceholder)pl).lastValue.remove(disconnectedPlayer.getName());
                ((PlayerPlaceholder)pl).forceUpdate.remove(disconnectedPlayer.getName());
            }
        }
    }
    
    public AFKProvider getAFKProvider() {
        return this.afk;
    }
    
    public void setAFKProvider(final AFKProvider afk) {
        this.tab.debug("Loaded AFK provider: " + afk.getClass().getSimpleName());
        this.afk = afk;
    }
    
    public void addRegistry(final PlaceholderRegistry registry) {
        this.registry.add(registry);
    }
    
    public void registerPlaceholders() {
        for (final PlaceholderRegistry r : this.registry) {
            for (final Placeholder p : r.registerPlaceholders()) {
                this.registeredPlaceholders.put(p.getIdentifier(), p);
            }
        }
        this.registeredPlaceholders.putAll(TABAPI.getAPIPlaceholders());
        for (final String placeholder : this.allUsedPlaceholderIdentifiers) {
            this.categorizeUsedPlaceholder(placeholder);
        }
    }
    
    public int getRelationalRefresh(final String identifier) {
        if (this.relationalPlaceholderRefreshIntervals.containsKey(identifier)) {
            return this.relationalPlaceholderRefreshIntervals.get(identifier);
        }
        return this.defaultRefresh;
    }
    
    public Collection<Placeholder> getAllPlaceholders() {
        return this.registeredPlaceholders.values();
    }
    
    public Placeholder getPlaceholder(final String identifier) {
        return this.registeredPlaceholders.get(identifier);
    }
    
    public List<String> getUsedPlaceholderIdentifiersRecursive(final String... strings) {
        final List<String> base = new ArrayList<String>();
        for (final String string : strings) {
            for (final String s : this.detectAll(string)) {
                if (!base.contains(s)) {
                    base.add(s);
                }
            }
        }
        for (final String placeholder : new HashSet(base)) {
            final Placeholder pl = TAB.getInstance().getPlaceholderManager().getPlaceholder(placeholder);
            if (pl == null) {
                continue;
            }
            for (final String nestedString : pl.getNestedStrings()) {
                base.addAll(this.getUsedPlaceholderIdentifiersRecursive(nestedString));
            }
        }
        return base;
    }
    
    public List<String> detectAll(final String text) {
        final List<String> placeholders = new ArrayList<String>();
        if (text == null) {
            return placeholders;
        }
        final Matcher m = this.placeholderPattern.matcher(text);
        while (m.find()) {
            placeholders.add(m.group());
        }
        return placeholders;
    }
    
    public void findAllUsed(final Object object) {
        if (object instanceof Map) {
            for (final Object value : ((Map)object).values()) {
                this.findAllUsed(value);
            }
        }
        if (object instanceof List) {
            for (final Object line : (List)object) {
                this.findAllUsed(line);
            }
        }
        if (object instanceof String) {
            for (final String placeholder : this.detectAll((String)object)) {
                this.allUsedPlaceholderIdentifiers.add(placeholder);
            }
        }
    }
    
    public void categorizeUsedPlaceholder(final String identifier) {
        if (this.registeredPlaceholders.containsKey(identifier)) {
            return;
        }
        this.tab.getPlatform().registerUnknownPlaceholder(identifier);
    }
    
    public void registerPlaceholder(final Placeholder placeholder) {
        this.registeredPlaceholders.put(placeholder.getIdentifier(), placeholder);
    }
    
    public void checkForRegistration(final String... texts) {
        for (final String text : texts) {
            for (final String identifier : this.detectAll(text)) {
                this.allUsedPlaceholderIdentifiers.add(identifier);
                this.categorizeUsedPlaceholder(identifier);
            }
        }
        this.tab.getFeatureManager().refreshUsedPlaceholders();
    }
    
    public String color(final String textToTranslate) {
        if (textToTranslate == null) {
            return null;
        }
        if (!textToTranslate.contains("&")) {
            return textToTranslate;
        }
        final char[] b = textToTranslate.toCharArray();
        for (int i = 0; i < b.length - 1; ++i) {
            if (b[i] == '&' && "0123456789AaBbCcDdEeFfKkLlMmNnOoRrXx".indexOf(b[i + 1]) > -1) {
                b[i] = '§';
                b[i + 1] = Character.toLowerCase(b[i + 1]);
            }
        }
        return new String(b);
    }
    
    public String getLastColors(final String input) {
        String result = "";
        final int length = input.length();
        for (int index = length - 1; index > -1; --index) {
            final char section = input.charAt(index);
            if (section == '§' && index < length - 1) {
                final char c = input.charAt(index + 1);
                if ("0123456789AaBbCcDdEeFfKkLlMmNnOoRr".contains(c + "")) {
                    result = "§" + c + result;
                    if ("0123456789AaBbCcDdEeFfRr".contains(c + "")) {
                        break;
                    }
                }
            }
        }
        return result;
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.PLACEHOLDER_REFRESHING;
    }
}
