// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scoreboard;

import java.lang.reflect.Field;
import java.util.EnumMap;
import me.lucko.shadow.bukkit.PackageVersion;
import me.lucko.helper.reflect.MinecraftVersions;
import me.lucko.helper.reflect.MinecraftVersion;
import com.comphenix.protocol.events.InternalStructure;
import com.comphenix.protocol.utility.MinecraftReflection;
import java.util.Optional;
import com.comphenix.protocol.events.AbstractStructure;
import com.comphenix.protocol.PacketType;
import java.util.List;
import java.util.ArrayList;
import com.comphenix.protocol.events.PacketContainer;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import me.lucko.helper.protocol.Protocol;
import me.lucko.helper.text.Text;
import com.google.common.base.Preconditions;
import java.util.Objects;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import java.util.Set;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public class PacketScoreboardTeam implements ScoreboardTeam
{
    private static final boolean SUPPORTS_COLLISION_RULE;
    private static final boolean GTEQ_1_13;
    private static final boolean GTEQ_1_17;
    private static final int MAX_NAME_LENGTH = 32;
    private static final int MAX_PREFIX_SUFFIX_LENGTH = 16;
    private static final int MAX_TEAM_MEMBER_LENGTH = 40;
    private final String id;
    private boolean autoSubscribe;
    private final Set<String> players;
    private final Set<Player> subscribed;
    private String displayName;
    private String prefix;
    private String suffix;
    private boolean allowFriendlyFire;
    private boolean canSeeFriendlyInvisibles;
    private NameTagVisibility nameTagVisibility;
    private CollisionRule collisionRule;
    private ChatColor color;
    private static final Map<ChatColor, Integer> COLOR_CODES;
    
    private static String trimName(final String name) {
        return (name.length() > 32) ? name.substring(0, 32) : name;
    }
    
    private static String trimPrefixSuffix(final String name) {
        return (name.length() > 16) ? name.substring(0, 16) : name;
    }
    
    private static String trimMember(final String name) {
        return (name.length() > 40) ? name.substring(0, 40) : name;
    }
    
    public PacketScoreboardTeam(final String id, final String displayName, final boolean autoSubscribe) {
        this.players = Collections.synchronizedSet(new HashSet<String>());
        this.subscribed = Collections.synchronizedSet(new HashSet<Player>());
        this.prefix = "";
        this.suffix = "";
        this.allowFriendlyFire = true;
        this.canSeeFriendlyInvisibles = true;
        this.nameTagVisibility = NameTagVisibility.ALWAYS;
        this.collisionRule = CollisionRule.ALWAYS;
        this.color = ChatColor.RESET;
        Objects.requireNonNull(id, "id");
        Preconditions.checkArgument(id.length() <= 16, (Object)"id cannot be longer than 16 characters");
        this.id = id;
        this.displayName = trimName(Text.colorize(Objects.requireNonNull(displayName, "displayName")));
        this.autoSubscribe = autoSubscribe;
    }
    
    public PacketScoreboardTeam(final String id, final String displayName) {
        this(id, displayName, true);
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
        Protocol.broadcastPacket(this.subscribed, this.newUpdatePacket());
    }
    
    @Override
    public String getPrefix() {
        return this.prefix;
    }
    
    @Override
    public void setPrefix(String prefix) {
        Objects.requireNonNull(prefix, "prefix");
        prefix = trimPrefixSuffix(Text.colorize(prefix));
        if (this.prefix.equals(prefix)) {
            return;
        }
        this.prefix = prefix;
        Protocol.broadcastPacket(this.subscribed, this.newUpdatePacket());
    }
    
    @Override
    public String getSuffix() {
        return this.suffix;
    }
    
    @Override
    public void setSuffix(String suffix) {
        Objects.requireNonNull(suffix, "suffix");
        suffix = trimPrefixSuffix(Text.colorize(suffix));
        if (this.suffix.equals(suffix)) {
            return;
        }
        this.suffix = suffix;
        Protocol.broadcastPacket(this.subscribed, this.newUpdatePacket());
    }
    
    @Override
    public boolean isAllowFriendlyFire() {
        return this.allowFriendlyFire;
    }
    
    @Override
    public void setAllowFriendlyFire(final boolean allowFriendlyFire) {
        if (this.allowFriendlyFire == allowFriendlyFire) {
            return;
        }
        this.allowFriendlyFire = allowFriendlyFire;
        Protocol.broadcastPacket(this.subscribed, this.newUpdatePacket());
    }
    
    @Override
    public boolean isCanSeeFriendlyInvisibles() {
        return this.canSeeFriendlyInvisibles;
    }
    
    @Override
    public void setCanSeeFriendlyInvisibles(final boolean canSeeFriendlyInvisibles) {
        if (this.canSeeFriendlyInvisibles == canSeeFriendlyInvisibles) {
            return;
        }
        this.canSeeFriendlyInvisibles = canSeeFriendlyInvisibles;
        Protocol.broadcastPacket(this.subscribed, this.newUpdatePacket());
    }
    
    @Override
    public NameTagVisibility getNameTagVisibility() {
        return this.nameTagVisibility;
    }
    
    @Override
    public void setNameTagVisibility(final NameTagVisibility nameTagVisibility) {
        Objects.requireNonNull(nameTagVisibility, "nameTagVisibility");
        if (this.nameTagVisibility == nameTagVisibility) {
            return;
        }
        this.nameTagVisibility = nameTagVisibility;
        Protocol.broadcastPacket(this.subscribed, this.newUpdatePacket());
    }
    
    @Override
    public CollisionRule getCollisionRule() {
        return this.collisionRule;
    }
    
    @Override
    public void setCollisionRule(final CollisionRule collisionRule) {
        Objects.requireNonNull(collisionRule, "collisionRule");
        if (this.collisionRule == collisionRule) {
            return;
        }
        this.collisionRule = collisionRule;
        Protocol.broadcastPacket(this.subscribed, this.newUpdatePacket());
    }
    
    @Override
    public ChatColor getColor() {
        return this.color;
    }
    
    @Override
    public void setColor(final ChatColor color) {
        Objects.requireNonNull(color, "color");
        if (this.color == color) {
            return;
        }
        this.color = color;
        Protocol.broadcastPacket(this.subscribed, this.newUpdatePacket());
    }
    
    @Override
    public boolean addPlayer(String player) {
        Objects.requireNonNull(player, "player");
        player = trimMember(player);
        if (!this.players.add(player)) {
            return false;
        }
        Protocol.broadcastPacket(this.subscribed, this.newTeamMemberUpdatePacket(player, MemberAction.ADD));
        return true;
    }
    
    @Override
    public boolean removePlayer(String player) {
        Objects.requireNonNull(player, "player");
        player = trimMember(player);
        if (!this.players.remove(player)) {
            return false;
        }
        Protocol.broadcastPacket(this.subscribed, this.newTeamMemberUpdatePacket(player, MemberAction.REMOVE));
        return true;
    }
    
    @Override
    public boolean hasPlayer(final String player) {
        Objects.requireNonNull(player, "player");
        return this.players.contains(trimMember(player));
    }
    
    @Override
    public Set<String> getPlayers() {
        return (Set<String>)ImmutableSet.copyOf((Collection)this.players);
    }
    
    @Override
    public void subscribe(final Player player) {
        Protocol.sendPacket(player, this.newCreatePacket());
        this.subscribed.add(player);
    }
    
    @Override
    public void unsubscribe(final Player player) {
        this.unsubscribe(player, false);
    }
    
    @Override
    public void unsubscribe(final Player player, final boolean fast) {
        if (!this.subscribed.remove(player) || fast) {
            return;
        }
        Protocol.sendPacket(player, this.newRemovePacket());
    }
    
    @Override
    public void unsubscribeAll() {
        Protocol.broadcastPacket(this.subscribed, this.newRemovePacket());
        this.subscribed.clear();
    }
    
    private PacketContainer newCreatePacket() {
        final PacketContainer packet = this.newUpdatePacket();
        packet.getIntegers().write((int)(PacketScoreboardTeam.GTEQ_1_13 ? 0 : 1), (Object)UpdateType.CREATE.getCode());
        final List<String> players = new ArrayList<String>(this.getPlayers());
        packet.getSpecificModifier((Class)Collection.class).write(0, (Object)players);
        return packet;
    }
    
    private PacketContainer newRemovePacket() {
        final PacketContainer packet = new PacketContainer(PacketType.Play.Server.SCOREBOARD_TEAM);
        packet.getStrings().write(0, (Object)this.getId());
        packet.getIntegers().write((int)(PacketScoreboardTeam.GTEQ_1_13 ? 0 : 1), (Object)UpdateType.REMOVE.getCode());
        return packet;
    }
    
    private PacketContainer newUpdatePacket() {
        final PacketContainer packet = new PacketContainer(PacketType.Play.Server.SCOREBOARD_TEAM);
        packet.getStrings().write(0, (Object)this.getId());
        packet.getIntegers().write((int)(PacketScoreboardTeam.GTEQ_1_13 ? 0 : 1), (Object)UpdateType.UPDATE.getCode());
        AbstractStructure struct;
        if (PacketScoreboardTeam.GTEQ_1_17) {
            struct = ((Optional)packet.getOptionalStructures().readSafely(0)).get();
        }
        else {
            struct = (AbstractStructure)packet;
        }
        if (PacketScoreboardTeam.GTEQ_1_13) {
            struct.getChatComponents().write(0, (Object)PacketScoreboard.toComponent(this.getDisplayName()));
            struct.getChatComponents().write(1, (Object)PacketScoreboard.toComponent(this.getPrefix()));
            struct.getChatComponents().write(2, (Object)PacketScoreboard.toComponent(this.getSuffix()));
        }
        else {
            struct.getStrings().write(1, (Object)this.getDisplayName());
            struct.getStrings().write(2, (Object)this.getPrefix());
            struct.getStrings().write(3, (Object)this.getSuffix());
        }
        int flags = 0;
        if (this.isAllowFriendlyFire()) {
            flags |= 0x1;
        }
        if (this.isCanSeeFriendlyInvisibles()) {
            flags |= 0x2;
        }
        struct.getIntegers().write(PacketScoreboardTeam.GTEQ_1_17 ? 0 : (PacketScoreboardTeam.GTEQ_1_13 ? 1 : 2), (Object)flags);
        struct.getStrings().write(PacketScoreboardTeam.GTEQ_1_17 ? 0 : (PacketScoreboardTeam.GTEQ_1_13 ? 1 : 4), (Object)this.getNameTagVisibility().getProtocolName());
        if (PacketScoreboardTeam.SUPPORTS_COLLISION_RULE) {
            struct.getStrings().write(PacketScoreboardTeam.GTEQ_1_17 ? 1 : (PacketScoreboardTeam.GTEQ_1_13 ? 2 : 5), (Object)this.getCollisionRule().getProtocolName());
        }
        if (PacketScoreboardTeam.GTEQ_1_13) {
            struct.getEnumModifier((Class)ChatColor.class, MinecraftReflection.getMinecraftClass("EnumChatFormat")).write(0, (Object)this.getColor());
        }
        else {
            struct.getIntegers().write(0, (Object)PacketScoreboardTeam.COLOR_CODES.getOrDefault(this.getColor(), -1));
        }
        if (PacketScoreboardTeam.GTEQ_1_17) {
            packet.getOptionalStructures().write(0, (Object)Optional.of((InternalStructure)struct));
        }
        return packet;
    }
    
    private PacketContainer newTeamMemberUpdatePacket(final String player, final MemberAction action) {
        final PacketContainer packet = new PacketContainer(PacketType.Play.Server.SCOREBOARD_TEAM);
        packet.getStrings().write(0, (Object)this.getId());
        switch (action) {
            case ADD: {
                packet.getIntegers().write((int)(PacketScoreboardTeam.GTEQ_1_13 ? 0 : 1), (Object)UpdateType.ADD_PLAYERS.getCode());
                break;
            }
            case REMOVE: {
                packet.getIntegers().write((int)(PacketScoreboardTeam.GTEQ_1_13 ? 0 : 1), (Object)UpdateType.REMOVE_PLAYERS.getCode());
                break;
            }
            default: {
                throw new RuntimeException();
            }
        }
        packet.getSpecificModifier((Class)Collection.class).write(0, (Object)Collections.singletonList(player));
        return packet;
    }
    
    static {
        SUPPORTS_COLLISION_RULE = MinecraftVersion.getRuntimeVersion().isAfterOrEq(MinecraftVersions.v1_9);
        GTEQ_1_13 = MinecraftVersion.getRuntimeVersion().isAfterOrEq(MinecraftVersions.v1_13);
        GTEQ_1_17 = PackageVersion.runtimeVersion().isAfterOrEq(PackageVersion.v1_17_R1);
        final Map<ChatColor, Integer> codes = new EnumMap<ChatColor, Integer>(ChatColor.class);
        try {
            final Field codeField = ChatColor.class.getDeclaredField("intCode");
            codeField.setAccessible(true);
            for (final ChatColor color : ChatColor.values()) {
                if (color.isColor()) {
                    codes.put(color, codeField.getInt(color));
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        COLOR_CODES = codes;
    }
    
    private enum MemberAction
    {
        ADD, 
        REMOVE;
    }
    
    private enum UpdateType
    {
        CREATE(0), 
        REMOVE(1), 
        UPDATE(2), 
        ADD_PLAYERS(3), 
        REMOVE_PLAYERS(4);
        
        private final int code;
        
        private UpdateType(final int code) {
            this.code = code;
        }
        
        public int getCode() {
            return this.code;
        }
    }
}
