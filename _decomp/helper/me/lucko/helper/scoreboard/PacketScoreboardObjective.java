// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scoreboard;

import me.lucko.helper.reflect.MinecraftVersions;
import me.lucko.helper.reflect.MinecraftVersion;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.PacketContainer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import com.comphenix.protocol.wrappers.EnumWrappers;
import javax.annotation.Nullable;
import com.google.common.collect.ImmutableMap;
import me.lucko.helper.protocol.Protocol;
import me.lucko.helper.text.Text;
import com.google.common.base.Preconditions;
import java.util.Objects;
import java.util.HashSet;
import java.util.Collections;
import java.util.HashMap;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.entity.Player;
import java.util.Set;
import java.util.Map;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public class PacketScoreboardObjective implements ScoreboardObjective
{
    private static final boolean USING_CHAT_COMPONENTS;
    private static final int MAX_SCORE_LENGTH = 40;
    private static final int MAX_NAME_LENGTH = 32;
    private final String id;
    private boolean autoSubscribe;
    private final Map<String, Integer> scores;
    private final Set<Player> subscribed;
    private String displayName;
    private DisplaySlot displaySlot;
    
    private static String trimScore(final String name) {
        return (name.length() > 40) ? name.substring(0, 40) : name;
    }
    
    private static String trimName(final String name) {
        return (name.length() > 32) ? name.substring(0, 32) : name;
    }
    
    public PacketScoreboardObjective(final String id, final String displayName, final DisplaySlot displaySlot, final boolean autoSubscribe) {
        this.scores = Collections.synchronizedMap(new HashMap<String, Integer>());
        this.subscribed = Collections.synchronizedSet(new HashSet<Player>());
        Objects.requireNonNull(id, "id");
        Preconditions.checkArgument(id.length() <= 16, (Object)"id cannot be longer than 16 characters");
        this.id = id;
        this.displayName = trimName(Text.colorize(Objects.requireNonNull(displayName, "displayName")));
        this.displaySlot = Objects.requireNonNull(displaySlot, "displaySlot");
        this.autoSubscribe = autoSubscribe;
    }
    
    public PacketScoreboardObjective(final String id, final String displayName, final DisplaySlot displaySlot) {
        this(id, displayName, displaySlot, true);
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public boolean shouldAutoSubscribe() {
        return this.autoSubscribe;
    }
    
    @Override
    public void setAutoSubscribe(final boolean autoSubscribe) {
        this.autoSubscribe = autoSubscribe;
    }
    
    @Override
    public String getDisplayName() {
        return this.displayName;
    }
    
    @Override
    public void setDisplayName(String displayName) {
        Objects.requireNonNull(displayName, "displayName");
        displayName = trimName(Text.colorize(displayName));
        if (this.displayName.equals(displayName)) {
            return;
        }
        this.displayName = displayName;
        Protocol.broadcastPacket(this.subscribed, this.newObjectivePacket(UpdateType.UPDATE));
    }
    
    @Override
    public DisplaySlot getDisplaySlot() {
        return this.displaySlot;
    }
    
    @Override
    public void setDisplaySlot(final DisplaySlot displaySlot) {
        Objects.requireNonNull(displaySlot, "displaySlot");
        if (this.displaySlot == displaySlot) {
            return;
        }
        this.displaySlot = displaySlot;
        Protocol.broadcastPacket(this.subscribed, this.newDisplaySlotPacket(displaySlot));
    }
    
    @Override
    public Map<String, Integer> getScores() {
        return (Map<String, Integer>)ImmutableMap.copyOf((Map)this.scores);
    }
    
    @Override
    public boolean hasScore(final String name) {
        Objects.requireNonNull(name, "name");
        return this.scores.containsKey(trimScore(Text.colorize(name)));
    }
    
    @Nullable
    @Override
    public Integer getScore(final String name) {
        Objects.requireNonNull(name, "name");
        return this.scores.get(trimScore(Text.colorize(name)));
    }
    
    @Override
    public void setScore(String name, final int value) {
        Objects.requireNonNull(name, "name");
        name = trimScore(Text.colorize(name));
        final Integer oldValue = this.scores.put(name, value);
        if (oldValue != null && oldValue == value) {
            return;
        }
        Protocol.broadcastPacket(this.subscribed, this.newScorePacket(name, value, EnumWrappers.ScoreboardAction.CHANGE));
    }
    
    @Override
    public boolean removeScore(String name) {
        Objects.requireNonNull(name, "name");
        name = trimScore(Text.colorize(name));
        if (this.scores.remove(name) == null) {
            return false;
        }
        Protocol.broadcastPacket(this.subscribed, this.newScorePacket(name, 0, EnumWrappers.ScoreboardAction.REMOVE));
        return true;
    }
    
    @Override
    public void clearScores() {
        this.scores.clear();
        Protocol.broadcastPacket(this.subscribed, this.newObjectivePacket(UpdateType.REMOVE));
        for (final Player player : this.subscribed) {
            this.subscribe(player);
        }
    }
    
    @Override
    public void applyScores(final Map<String, Integer> scores) {
        Objects.requireNonNull(scores, "scores");
        final Set<String> toRemove = new HashSet<String>(this.getScores().keySet());
        for (final Map.Entry<String, Integer> score : scores.entrySet()) {
            toRemove.remove(trimScore(Text.colorize(score.getKey())));
        }
        for (final String name : toRemove) {
            this.removeScore(name);
        }
        for (final Map.Entry<String, Integer> score : scores.entrySet()) {
            this.setScore(score.getKey(), score.getValue());
        }
    }
    
    @Override
    public void applyLines(final String... lines) {
        this.applyLines(Arrays.asList(lines));
    }
    
    @Override
    public void applyLines(final Collection<String> lines) {
        Objects.requireNonNull(lines, "lines");
        final Map<String, Integer> scores = new HashMap<String, Integer>();
        int i = lines.size();
        for (final String line : lines) {
            scores.put(line, i--);
        }
        this.applyScores(scores);
    }
    
    @Override
    public void subscribe(final Player player) {
        Objects.requireNonNull(player, "player");
        Protocol.sendPacket(player, this.newObjectivePacket(UpdateType.CREATE));
        Protocol.sendPacket(player, this.newDisplaySlotPacket(this.getDisplaySlot()));
        for (final Map.Entry<String, Integer> score : this.getScores().entrySet()) {
            Protocol.sendPacket(player, this.newScorePacket(score.getKey(), score.getValue(), EnumWrappers.ScoreboardAction.CHANGE));
        }
        this.subscribed.add(player);
    }
    
    @Override
    public void unsubscribe(final Player player) {
        this.unsubscribe(player, false);
    }
    
    @Override
    public void unsubscribe(final Player player, final boolean fast) {
        Objects.requireNonNull(player, "player");
        if (!this.subscribed.remove(player) || fast) {
            return;
        }
        Protocol.sendPacket(player, this.newObjectivePacket(UpdateType.REMOVE));
    }
    
    @Override
    public void unsubscribeAll() {
        Protocol.broadcastPacket(this.subscribed, this.newObjectivePacket(UpdateType.REMOVE));
        this.subscribed.clear();
    }
    
    private PacketContainer newObjectivePacket(final UpdateType mode) {
        final PacketContainer packet = new PacketContainer(PacketType.Play.Server.SCOREBOARD_OBJECTIVE);
        packet.getStrings().write(0, (Object)this.getId());
        packet.getIntegers().write(0, (Object)mode.getCode());
        if (PacketScoreboardObjective.USING_CHAT_COMPONENTS) {
            packet.getChatComponents().write(0, (Object)PacketScoreboard.toComponent(this.getDisplayName()));
        }
        else {
            packet.getStrings().write(1, (Object)this.getDisplayName());
        }
        packet.getEnumModifier((Class)HealthDisplay.class, 2).write(0, (Object)HealthDisplay.INTEGER);
        return packet;
    }
    
    private PacketContainer newScorePacket(final String name, final int value, final EnumWrappers.ScoreboardAction action) {
        final PacketContainer packet = new PacketContainer(PacketType.Play.Server.SCOREBOARD_SCORE);
        packet.getStrings().write(0, (Object)name);
        packet.getScoreboardActions().write(0, (Object)action);
        packet.getStrings().write(1, (Object)this.getId());
        packet.getIntegers().write(0, (Object)value);
        return packet;
    }
    
    private PacketContainer newDisplaySlotPacket(final DisplaySlot displaySlot) {
        final PacketContainer packet = new PacketContainer(PacketType.Play.Server.SCOREBOARD_DISPLAY_OBJECTIVE);
        int slot = 0;
        switch (displaySlot) {
            case PLAYER_LIST: {
                slot = 0;
                break;
            }
            case SIDEBAR: {
                slot = 1;
                break;
            }
            case BELOW_NAME: {
                slot = 2;
                break;
            }
            default: {
                throw new RuntimeException();
            }
        }
        packet.getIntegers().write(0, (Object)slot);
        packet.getStrings().write(0, (Object)this.getId());
        return packet;
    }
    
    static {
        USING_CHAT_COMPONENTS = MinecraftVersion.getRuntimeVersion().isAfterOrEq(MinecraftVersions.v1_13);
    }
    
    private enum UpdateType
    {
        CREATE(0), 
        REMOVE(1), 
        UPDATE(2);
        
        private final int code;
        
        private UpdateType(final int code) {
            this.code = code;
        }
        
        public int getCode() {
            return this.code;
        }
    }
    
    private enum HealthDisplay
    {
        INTEGER, 
        HEARTS;
    }
}
