// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.layout;

import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.TreeMap;
import java.util.Comparator;
import java.util.Collection;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import me.neznamy.tab.api.TabPlayer;
import java.util.Iterator;
import me.neznamy.tab.shared.config.ConfigurationFile;
import me.neznamy.tab.shared.placeholders.conditions.Condition;
import java.util.Arrays;
import me.neznamy.tab.shared.config.YamlConfigurationFile;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.List;
import java.util.Map;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;

public class Layout implements Loadable, JoinEventListener
{
    private TAB tab;
    private LayoutDirection direction;
    private Map<Integer, FixedSlot> fixedSlots;
    private List<ParentGroup> parentGroups;
    private Map<String, ChildGroup> childGroups;
    private Map<Integer, UUID> uuids;
    
    public Layout(final TAB tab) {
        this.fixedSlots = new HashMap<Integer, FixedSlot>();
        this.parentGroups = new ArrayList<ParentGroup>();
        this.childGroups = new HashMap<String, ChildGroup>();
        this.uuids = new HashMap<Integer, UUID>();
        this.tab = tab;
        try {
            new File(tab.getPlatform().getDataFolder() + File.separator + "layout").mkdirs();
            final ConfigurationFile file = new YamlConfigurationFile(this.getClass().getClassLoader().getResourceAsStream("layout/default.yml"), new File(tab.getPlatform().getDataFolder(), "layout" + File.separator + "default.yml"));
            final String type = file.getString("direction", "COLUMNS");
            try {
                this.direction = LayoutDirection.valueOf(type);
            }
            catch (final Throwable e) {
                tab.getErrorManager().startupWarn("\"&e" + type + "&c\" is not a valid type of layout direction. Valid options are: &e" + Arrays.deepToString(LayoutDirection.values()) + ". &bUsing COLUMNS");
                this.direction = LayoutDirection.COLUMNS;
            }
            for (int i = 1; i <= 80; ++i) {
                this.fixedSlots.put(i, new FixedSlot(i, "", null));
            }
            for (int i = 1; i <= 80; ++i) {
                this.uuids.put(i, UUID.randomUUID());
            }
            for (final String fixedSlot : file.getStringList("fixed-slots")) {
                final String[] array = fixedSlot.split(":");
                final int slot = Integer.parseInt(array[0]);
                final String text = array[1];
                String skin = null;
                if (array.length == 3) {
                    skin = array[2];
                }
                this.fixedSlots.put(slot, new FixedSlot(slot, text, skin));
            }
            for (final Object obj : file.getConfigurationSection("child-groups").keySet()) {
                final String title = file.getString("child-groups." + obj + ".title");
                final Condition condition = Condition.getCondition(file.getString("child-groups." + obj + ".condition"));
                this.childGroups.put(obj.toString(), new ChildGroup(title, condition));
            }
            for (final Object obj : file.getConfigurationSection("parent-groups").keySet()) {
                final Condition condition2 = Condition.getCondition(file.getString("parent-groups." + obj + ".condition"));
                final List<Integer> positions = new ArrayList<Integer>();
                for (final String line : file.getStringList("parent-groups." + obj + ".slots")) {
                    final String[] arr = line.split("-");
                    final int from = Integer.parseInt(arr[0]);
                    for (int to = Integer.parseInt(arr[1]), j = from; j <= to; ++j) {
                        positions.add(j);
                    }
                }
                final List<ChildGroup> childs = new ArrayList<ChildGroup>();
                if (file.hasConfigOption("parent-groups." + obj + ".child-groups")) {
                    for (final String child : file.getStringList("parent-groups." + obj + ".child-groups")) {
                        if (this.childGroups.containsKey(child)) {
                            childs.add(this.childGroups.get(child));
                        }
                    }
                }
                this.parentGroups.add(new ParentGroup(condition2, positions, childs));
            }
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    private Map<Integer, IChatBaseComponent> doTick(final TabPlayer viewer, final List<TabPlayer> players) {
        final Map<Integer, IChatBaseComponent> result = new HashMap<Integer, IChatBaseComponent>();
        for (int i = 1; i <= 80; ++i) {
            result.put(i, new IChatBaseComponent(""));
        }
        for (final FixedSlot fixed : this.fixedSlots.values()) {
            result.put(fixed.getSlot(), IChatBaseComponent.optimizedComponent(fixed.getText(viewer)));
        }
        for (final ParentGroup parent : this.parentGroups) {
            final List<TabPlayer> meetingCondition = new ArrayList<TabPlayer>();
            for (final TabPlayer target : players) {
                if (parent.getCondition() == null || parent.getCondition().isMet(target)) {
                    meetingCondition.add(target);
                }
            }
            players.removeAll(meetingCondition);
            result.putAll(parent.createLayout(viewer, meetingCondition));
        }
        return result;
    }
    
    private List<TabPlayer> sortPlayers(final Collection<TabPlayer> players) {
        Map<TabPlayer, String> teamMap = new HashMap<TabPlayer, String>();
        for (final TabPlayer p : players) {
            teamMap.put(p, p.getTeamName());
        }
        teamMap = this.sortByValue(teamMap);
        return new ArrayList<TabPlayer>(teamMap.keySet());
    }
    
    private <K, V extends Comparable<V>> Map<K, V> sortByValue(final Map<K, V> map) {
        final Comparator<K> valueComparator = new Comparator<K>() {
            @Override
            public int compare(final K k1, final K k2) {
                final int compare = map.get(k2).compareTo(map.get(k1));
                if (compare == 0) {
                    return 1;
                }
                return -compare;
            }
        };
        final Map<K, V> sortedByValues = new TreeMap<K, V>(valueComparator);
        sortedByValues.putAll((Map<? extends K, ? extends V>)map);
        return sortedByValues;
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.TABLIST_LAYOUT;
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        final List<PacketPlayOutPlayerInfo.PlayerInfoData> list = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
        for (final FixedSlot s : this.fixedSlots.values()) {
            s.onJoin(connectedPlayer);
        }
        for (final Map.Entry<Integer, IChatBaseComponent> entry : this.doTick(connectedPlayer, this.sortPlayers(this.tab.getPlayers())).entrySet()) {
            final int slot = this.translateSlot(entry.getKey());
            list.add(new PacketPlayOutPlayerInfo.PlayerInfoData("\u0001SLOT-" + ((slot < 10) ? ("0" + slot) : (slot + "")), this.uuids.get(slot), null, 0, PacketPlayOutPlayerInfo.EnumGamemode.CREATIVE, entry.getValue()));
        }
        connectedPlayer.sendCustomPacket(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER, list), this.getFeatureType());
    }
    
    private int translateSlot(final int slot) {
        if (this.direction == LayoutDirection.ROWS) {
            return (slot - 1) % 4 * 20 + (slot - (slot - 1) % 4) / 4 + 1;
        }
        return slot;
    }
    
    @Override
    public void load() {
        this.tab.getCPUManager().startRepeatingMeasuredTask(500, "ticking layout", this.getFeatureType(), UsageType.REPEATING_TASK, new Runnable() {
            @Override
            public void run() {
                final List<TabPlayer> players = Layout.this.sortPlayers(Layout.this.tab.getPlayers());
                for (final TabPlayer p : Layout.this.tab.getPlayers()) {
                    if (!p.isLoaded()) {
                        continue;
                    }
                    final List<PacketPlayOutPlayerInfo.PlayerInfoData> list = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
                    for (final Map.Entry<Integer, IChatBaseComponent> entry : Layout.this.doTick(p, new ArrayList(players)).entrySet()) {
                        final int slot = Layout.this.translateSlot(entry.getKey());
                        list.add(new PacketPlayOutPlayerInfo.PlayerInfoData(Layout.this.uuids.get(slot), entry.getValue()));
                    }
                    p.sendCustomPacket(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.UPDATE_DISPLAY_NAME, list), Layout.this.getFeatureType());
                }
            }
        });
        final List<TabPlayer> players = this.sortPlayers(this.tab.getPlayers());
        for (final TabPlayer p : this.tab.getPlayers()) {
            final List<PacketPlayOutPlayerInfo.PlayerInfoData> list = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
            for (final FixedSlot s : this.fixedSlots.values()) {
                s.onJoin(p);
            }
            for (final Map.Entry<Integer, IChatBaseComponent> entry : this.doTick(p, new ArrayList<TabPlayer>(players)).entrySet()) {
                final int slot = this.translateSlot(entry.getKey());
                list.add(new PacketPlayOutPlayerInfo.PlayerInfoData("\u0001SLOT-" + ((slot < 10) ? ("0" + slot) : (slot + "")), this.uuids.get(slot), null, 0, PacketPlayOutPlayerInfo.EnumGamemode.CREATIVE, entry.getValue()));
            }
            p.sendCustomPacket(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER, list), this.getFeatureType());
        }
    }
    
    @Override
    public void unload() {
        final List<TabPlayer> players = this.sortPlayers(this.tab.getPlayers());
        for (final TabPlayer p : this.tab.getPlayers()) {
            final List<PacketPlayOutPlayerInfo.PlayerInfoData> list = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
            for (final Map.Entry<Integer, IChatBaseComponent> entry : this.doTick(p, new ArrayList<TabPlayer>(players)).entrySet()) {
                final int slot = this.translateSlot(entry.getKey());
                list.add(new PacketPlayOutPlayerInfo.PlayerInfoData(this.uuids.get(slot)));
            }
            p.sendCustomPacket(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER, list), this.getFeatureType());
        }
    }
}
