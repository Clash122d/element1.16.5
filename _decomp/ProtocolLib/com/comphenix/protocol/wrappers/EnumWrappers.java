// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.ExactReflection;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.lang.Validate;
import org.bukkit.ChatColor;
import java.util.Locale;
import org.bukkit.GameMode;
import java.util.HashSet;
import java.util.HashMap;
import java.util.EnumSet;
import java.util.List;
import java.lang.reflect.Field;
import com.comphenix.protocol.ProtocolLogger;
import java.lang.reflect.Method;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMatchers;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.utility.MinecraftReflection;
import java.util.Set;
import com.comphenix.protocol.reflect.EquivalentConverter;
import java.util.Map;

public abstract class EnumWrappers
{
    private static Class<?> PROTOCOL_CLASS;
    private static Class<?> CLIENT_COMMAND_CLASS;
    private static Class<?> CHAT_VISIBILITY_CLASS;
    private static Class<?> DIFFICULTY_CLASS;
    private static Class<?> ENTITY_USE_ACTION_CLASS;
    private static Class<?> GAMEMODE_CLASS;
    private static Class<?> RESOURCE_PACK_STATUS_CLASS;
    private static Class<?> PLAYER_INFO_ACTION_CLASS;
    private static Class<?> TITLE_ACTION_CLASS;
    private static Class<?> WORLD_BORDER_ACTION_CLASS;
    private static Class<?> COMBAT_EVENT_TYPE_CLASS;
    private static Class<?> PLAYER_DIG_TYPE_CLASS;
    private static Class<?> PLAYER_ACTION_CLASS;
    private static Class<?> SCOREBOARD_ACTION_CLASS;
    private static Class<?> PARTICLE_CLASS;
    private static Class<?> SOUND_CATEGORY_CLASS;
    private static Class<?> ITEM_SLOT_CLASS;
    private static Class<?> HAND_CLASS;
    private static Class<?> DIRECTION_CLASS;
    private static Class<?> CHAT_TYPE_CLASS;
    private static Class<?> ENTITY_POSE_CLASS;
    private static Class<?> DISPLAY_SLOT_CLASS;
    private static Class<?> RENDER_TYPE_CLASS;
    private static Class<?> CHAT_FORMATTING_CLASS;
    private static Class<?> CLIENT_INTENT_CLASS;
    private static boolean INITIALIZING;
    private static boolean INITIALIZED;
    private static Map<Class<?>, EquivalentConverter<?>> FROM_NATIVE;
    private static Map<Class<?>, EquivalentConverter<?>> FROM_WRAPPER;
    static Set<String> INVALID;
    
    private static void initialize() {
        if (EnumWrappers.INITIALIZED) {
            return;
        }
        synchronized (EnumWrappers.class) {
            if (EnumWrappers.INITIALIZING || EnumWrappers.INITIALIZED) {
                return;
            }
            EnumWrappers.INITIALIZING = true;
            EnumWrappers.PROTOCOL_CLASS = MinecraftReflection.getEnumProtocolClass();
            EnumWrappers.CLIENT_COMMAND_CLASS = getEnum(PacketType.Play.Client.CLIENT_COMMAND.getPacketClass(), 0);
            if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
                EnumWrappers.CHAT_VISIBILITY_CLASS = MinecraftReflection.getMinecraftClass("world.entity.player.EnumChatVisibility", "world.entity.player.ChatVisibility", "world.entity.player.ChatVisiblity");
            }
            else {
                EnumWrappers.CHAT_VISIBILITY_CLASS = getEnum(PacketType.Play.Client.SETTINGS.getPacketClass(), 0);
            }
            try {
                EnumWrappers.DIFFICULTY_CLASS = getEnum(PacketType.Play.Server.SERVER_DIFFICULTY.getPacketClass(), 0);
            }
            catch (final Exception ex) {
                EnumWrappers.DIFFICULTY_CLASS = getEnum(PacketType.Play.Server.LOGIN.getPacketClass(), 1);
            }
            if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
                EnumWrappers.GAMEMODE_CLASS = getEnum(MinecraftReflection.getPlayerInfoDataClass(), 0);
            }
            else {
                EnumWrappers.GAMEMODE_CLASS = getEnum(PacketType.Play.Server.LOGIN.getPacketClass(), 0);
            }
            EnumWrappers.RESOURCE_PACK_STATUS_CLASS = getEnum(PacketType.Play.Client.RESOURCE_PACK_STATUS.getPacketClass(), 0);
            EnumWrappers.TITLE_ACTION_CLASS = getEnum(PacketType.Play.Server.TITLE.getPacketClass(), 0);
            EnumWrappers.WORLD_BORDER_ACTION_CLASS = getEnum(PacketType.Play.Server.WORLD_BORDER.getPacketClass(), 0);
            EnumWrappers.COMBAT_EVENT_TYPE_CLASS = getEnum(PacketType.Play.Server.COMBAT_EVENT.getPacketClass(), 0);
            EnumWrappers.PLAYER_DIG_TYPE_CLASS = getEnum(PacketType.Play.Client.BLOCK_DIG.getPacketClass(), 1);
            EnumWrappers.PLAYER_ACTION_CLASS = getEnum(PacketType.Play.Client.ENTITY_ACTION.getPacketClass(), 0);
            EnumWrappers.SCOREBOARD_ACTION_CLASS = getEnum(PacketType.Play.Server.SCOREBOARD_SCORE.getPacketClass(), 0);
            EnumWrappers.PARTICLE_CLASS = getEnum(PacketType.Play.Server.WORLD_PARTICLES.getPacketClass(), 0);
            EnumWrappers.PLAYER_INFO_ACTION_CLASS = getEnum(PacketType.Play.Server.PLAYER_INFO.getPacketClass(), 0);
            if (EnumWrappers.PLAYER_INFO_ACTION_CLASS == null) {
                EnumWrappers.PLAYER_INFO_ACTION_CLASS = PacketType.Play.Server.PLAYER_INFO.getPacketClass().getClasses()[1];
            }
            try {
                EnumWrappers.SOUND_CATEGORY_CLASS = MinecraftReflection.getMinecraftClass("sounds.SoundCategory");
            }
            catch (final Exception ex) {
                EnumWrappers.SOUND_CATEGORY_CLASS = getEnum(PacketType.Play.Server.NAMED_SOUND_EFFECT.getPacketClass(), 0);
            }
            try {
                EnumWrappers.ITEM_SLOT_CLASS = MinecraftReflection.getMinecraftClass("world.entity.EnumItemSlot", "world.entity.EquipmentSlot", "EnumItemSlot");
            }
            catch (final Exception ex) {
                EnumWrappers.ITEM_SLOT_CLASS = getEnum(PacketType.Play.Server.ENTITY_EQUIPMENT.getPacketClass(), 0);
            }
            if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
                EnumWrappers.HAND_CLASS = MinecraftReflection.getMinecraftClass("world.EnumHand", "world.InteractionHand");
                final FuzzyReflection fuzzy = FuzzyReflection.fromClass(MinecraftReflection.getEnumEntityUseActionClass(), true);
                final Method getType = fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterCount(0).returnTypeMatches(FuzzyMatchers.except(Void.class)).build());
                EnumWrappers.ENTITY_USE_ACTION_CLASS = getType.getReturnType();
            }
            else {
                EnumWrappers.HAND_CLASS = getEnum(PacketType.Play.Client.USE_ENTITY.getPacketClass(), 1);
                EnumWrappers.ENTITY_USE_ACTION_CLASS = getEnum(PacketType.Play.Client.USE_ENTITY.getPacketClass(), 0);
            }
            if (MinecraftVersion.WILD_UPDATE.atOrAbove()) {
                EnumWrappers.DIRECTION_CLASS = MinecraftReflection.getMinecraftClass("core.EnumDirection", "core.Direction");
            }
            else {
                EnumWrappers.DIRECTION_CLASS = getEnum(PacketType.Play.Server.SPAWN_ENTITY_PAINTING.getPacketClass(), 0);
            }
            EnumWrappers.CHAT_TYPE_CLASS = getEnum(PacketType.Play.Server.CHAT.getPacketClass(), 0);
            EnumWrappers.ENTITY_POSE_CLASS = MinecraftReflection.getNullableNMS("world.entity.EntityPose", "world.entity.Pose", "EntityPose");
            EnumWrappers.DISPLAY_SLOT_CLASS = MinecraftReflection.getNullableNMS("world.scores.DisplaySlot", new String[0]);
            EnumWrappers.RENDER_TYPE_CLASS = MinecraftReflection.getNullableNMS("world.scores.criteria.ObjectiveCriteria$RenderType", "world.scores.criteria.IScoreboardCriteria$EnumScoreboardHealthDisplay", "IScoreboardCriteria$EnumScoreboardHealthDisplay");
            EnumWrappers.CHAT_FORMATTING_CLASS = MinecraftReflection.getNullableNMS("ChatFormatting", "EnumChatFormat");
            EnumWrappers.CLIENT_INTENT_CLASS = getEnum(PacketType.Handshake.Client.SET_PROTOCOL.getPacketClass(), 0);
            associate(EnumWrappers.PROTOCOL_CLASS, PacketType.Protocol.class, getProtocolConverter());
            associate(EnumWrappers.CLIENT_COMMAND_CLASS, ClientCommand.class, getClientCommandConverter());
            associate(EnumWrappers.CHAT_VISIBILITY_CLASS, ChatVisibility.class, getChatVisibilityConverter());
            associate(EnumWrappers.DIFFICULTY_CLASS, Difficulty.class, getDifficultyConverter());
            associate(EnumWrappers.GAMEMODE_CLASS, NativeGameMode.class, getGameModeConverter());
            associate(EnumWrappers.RESOURCE_PACK_STATUS_CLASS, ResourcePackStatus.class, getResourcePackStatusConverter());
            associate(EnumWrappers.PLAYER_INFO_ACTION_CLASS, PlayerInfoAction.class, getPlayerInfoActionConverter());
            associate(EnumWrappers.TITLE_ACTION_CLASS, TitleAction.class, getTitleActionConverter());
            associate(EnumWrappers.WORLD_BORDER_ACTION_CLASS, WorldBorderAction.class, getWorldBorderActionConverter());
            associate(EnumWrappers.COMBAT_EVENT_TYPE_CLASS, CombatEventType.class, getCombatEventTypeConverter());
            associate(EnumWrappers.PLAYER_DIG_TYPE_CLASS, PlayerDigType.class, getPlayerDiggingActionConverter());
            associate(EnumWrappers.PLAYER_ACTION_CLASS, PlayerAction.class, getEntityActionConverter());
            associate(EnumWrappers.SCOREBOARD_ACTION_CLASS, ScoreboardAction.class, getUpdateScoreActionConverter());
            associate(EnumWrappers.PARTICLE_CLASS, Particle.class, getParticleConverter());
            associate(EnumWrappers.SOUND_CATEGORY_CLASS, SoundCategory.class, getSoundCategoryConverter());
            associate(EnumWrappers.ITEM_SLOT_CLASS, ItemSlot.class, getItemSlotConverter());
            associate(EnumWrappers.DIRECTION_CLASS, Direction.class, getDirectionConverter());
            associate(EnumWrappers.CHAT_TYPE_CLASS, ChatType.class, getChatTypeConverter());
            associate(EnumWrappers.HAND_CLASS, Hand.class, getHandConverter());
            associate(EnumWrappers.ENTITY_USE_ACTION_CLASS, EntityUseAction.class, getEntityUseActionConverter());
            associate(EnumWrappers.DISPLAY_SLOT_CLASS, DisplaySlot.class, getDisplaySlotConverter());
            associate(EnumWrappers.RENDER_TYPE_CLASS, RenderType.class, getRenderTypeConverter());
            associate(EnumWrappers.CHAT_FORMATTING_CLASS, ChatFormatting.class, getChatFormattingConverter());
            associate(EnumWrappers.CLIENT_INTENT_CLASS, ClientIntent.class, getClientIntentConverter());
            if (EnumWrappers.ENTITY_POSE_CLASS != null) {
                associate(EnumWrappers.ENTITY_POSE_CLASS, EntityPose.class, getEntityPoseConverter());
            }
            EnumWrappers.INITIALIZED = true;
        }
    }
    
    private static void associate(final Class<?> nativeClass, final Class<?> wrapperClass, final EquivalentConverter<?> converter) {
        if (nativeClass != null) {
            EnumWrappers.FROM_NATIVE.put(nativeClass, converter);
            EnumWrappers.FROM_WRAPPER.put(wrapperClass, converter);
        }
        else {
            EnumWrappers.INVALID.add(wrapperClass.getSimpleName());
        }
    }
    
    private static Class<?> getEnum(final Class<?> clazz, final int index) {
        if (clazz == null) {
            return null;
        }
        final List<Field> enumFields = FuzzyReflection.fromClass(clazz, true).getFieldListByType(Enum.class);
        if (enumFields.size() <= index) {
            ProtocolLogger.debug("Enum field not found at index {0} of {1}", index, clazz);
            return null;
        }
        return enumFields.get(index).getType();
    }
    
    public static Map<Class<?>, EquivalentConverter<?>> getFromNativeMap() {
        return EnumWrappers.FROM_NATIVE;
    }
    
    public static Map<Class<?>, EquivalentConverter<?>> getFromWrapperMap() {
        return EnumWrappers.FROM_WRAPPER;
    }
    
    public static Class<?> getProtocolClass() {
        initialize();
        return EnumWrappers.PROTOCOL_CLASS;
    }
    
    public static Class<?> getClientCommandClass() {
        initialize();
        return EnumWrappers.CLIENT_COMMAND_CLASS;
    }
    
    public static Class<?> getChatVisibilityClass() {
        initialize();
        return EnumWrappers.CHAT_VISIBILITY_CLASS;
    }
    
    public static Class<?> getDifficultyClass() {
        initialize();
        return EnumWrappers.DIFFICULTY_CLASS;
    }
    
    public static Class<?> getEntityUseActionClass() {
        initialize();
        return EnumWrappers.ENTITY_USE_ACTION_CLASS;
    }
    
    public static Class<?> getGameModeClass() {
        initialize();
        return EnumWrappers.GAMEMODE_CLASS;
    }
    
    public static Class<?> getResourcePackStatusClass() {
        initialize();
        return EnumWrappers.RESOURCE_PACK_STATUS_CLASS;
    }
    
    public static Class<?> getPlayerInfoActionClass() {
        initialize();
        return EnumWrappers.PLAYER_INFO_ACTION_CLASS;
    }
    
    public static Class<?> getTitleActionClass() {
        initialize();
        return EnumWrappers.TITLE_ACTION_CLASS;
    }
    
    public static Class<?> getWorldBorderActionClass() {
        initialize();
        return EnumWrappers.WORLD_BORDER_ACTION_CLASS;
    }
    
    public static Class<?> getCombatEventTypeClass() {
        initialize();
        return EnumWrappers.COMBAT_EVENT_TYPE_CLASS;
    }
    
    public static Class<?> getPlayerDigTypeClass() {
        initialize();
        return EnumWrappers.PLAYER_DIG_TYPE_CLASS;
    }
    
    public static Class<?> getPlayerActionClass() {
        initialize();
        return EnumWrappers.PLAYER_ACTION_CLASS;
    }
    
    public static Class<?> getScoreboardActionClass() {
        initialize();
        return EnumWrappers.SCOREBOARD_ACTION_CLASS;
    }
    
    public static Class<?> getParticleClass() {
        initialize();
        return EnumWrappers.PARTICLE_CLASS;
    }
    
    public static Class<?> getSoundCategoryClass() {
        initialize();
        return EnumWrappers.SOUND_CATEGORY_CLASS;
    }
    
    public static Class<?> getItemSlotClass() {
        initialize();
        return EnumWrappers.ITEM_SLOT_CLASS;
    }
    
    public static Class<?> getHandClass() {
        initialize();
        return EnumWrappers.HAND_CLASS;
    }
    
    public static Class<?> getDirectionClass() {
        initialize();
        return EnumWrappers.DIRECTION_CLASS;
    }
    
    public static Class<?> getChatTypeClass() {
        initialize();
        return EnumWrappers.CHAT_TYPE_CLASS;
    }
    
    public static Class<?> getEntityPoseClass() {
        initialize();
        return EnumWrappers.ENTITY_POSE_CLASS;
    }
    
    public static Class<?> getDisplaySlotClass() {
        initialize();
        return EnumWrappers.DISPLAY_SLOT_CLASS;
    }
    
    public static Class<?> getRenderTypeClass() {
        initialize();
        return EnumWrappers.RENDER_TYPE_CLASS;
    }
    
    public static Class<?> getChatFormattingClass() {
        initialize();
        return EnumWrappers.CHAT_FORMATTING_CLASS;
    }
    
    public static Class<?> getClientIntentClass() {
        initialize();
        return EnumWrappers.CLIENT_INTENT_CLASS;
    }
    
    public static EquivalentConverter<PacketType.Protocol> getProtocolConverter() {
        return new EnumConverter<PacketType.Protocol>(getProtocolClass(), PacketType.Protocol.class);
    }
    
    public static EquivalentConverter<ClientCommand> getClientCommandConverter() {
        return new EnumConverter<ClientCommand>(getClientCommandClass(), ClientCommand.class);
    }
    
    public static EquivalentConverter<ChatVisibility> getChatVisibilityConverter() {
        return new EnumConverter<ChatVisibility>(getChatVisibilityClass(), ChatVisibility.class);
    }
    
    public static EquivalentConverter<Difficulty> getDifficultyConverter() {
        return new EnumConverter<Difficulty>(getDifficultyClass(), Difficulty.class);
    }
    
    public static EquivalentConverter<EntityUseAction> getEntityUseActionConverter() {
        return new EnumConverter<EntityUseAction>(getEntityUseActionClass(), EntityUseAction.class);
    }
    
    public static EquivalentConverter<NativeGameMode> getGameModeConverter() {
        return new EnumConverter<NativeGameMode>(getGameModeClass(), NativeGameMode.class);
    }
    
    public static EquivalentConverter<ResourcePackStatus> getResourcePackStatusConverter() {
        return new EnumConverter<ResourcePackStatus>(getResourcePackStatusClass(), ResourcePackStatus.class);
    }
    
    public static EquivalentConverter<PlayerInfoAction> getPlayerInfoActionConverter() {
        return new EnumConverter<PlayerInfoAction>(getPlayerInfoActionClass(), PlayerInfoAction.class);
    }
    
    public static EquivalentConverter<TitleAction> getTitleActionConverter() {
        return new EnumConverter<TitleAction>(getTitleActionClass(), TitleAction.class);
    }
    
    public static EquivalentConverter<WorldBorderAction> getWorldBorderActionConverter() {
        return new EnumConverter<WorldBorderAction>(getWorldBorderActionClass(), WorldBorderAction.class);
    }
    
    public static EquivalentConverter<CombatEventType> getCombatEventTypeConverter() {
        return new EnumConverter<CombatEventType>(getCombatEventTypeClass(), CombatEventType.class);
    }
    
    public static EquivalentConverter<PlayerDigType> getPlayerDiggingActionConverter() {
        return new AliasedEnumConverter<PlayerDigType>(getPlayerDigTypeClass(), PlayerDigType.class);
    }
    
    public static EquivalentConverter<PlayerAction> getEntityActionConverter() {
        return new AliasedEnumConverter<PlayerAction>(getPlayerActionClass(), PlayerAction.class);
    }
    
    public static EquivalentConverter<ScoreboardAction> getUpdateScoreActionConverter() {
        return new EnumConverter<ScoreboardAction>(getScoreboardActionClass(), ScoreboardAction.class);
    }
    
    public static EquivalentConverter<Particle> getParticleConverter() {
        return new EnumConverter<Particle>(getParticleClass(), Particle.class);
    }
    
    public static EquivalentConverter<SoundCategory> getSoundCategoryConverter() {
        return new EnumConverter<SoundCategory>(getSoundCategoryClass(), SoundCategory.class);
    }
    
    public static EquivalentConverter<ItemSlot> getItemSlotConverter() {
        return new EnumConverter<ItemSlot>(getItemSlotClass(), ItemSlot.class);
    }
    
    public static EquivalentConverter<Hand> getHandConverter() {
        return new EnumConverter<Hand>(getHandClass(), Hand.class);
    }
    
    public static EquivalentConverter<Direction> getDirectionConverter() {
        return new EnumConverter<Direction>(getDirectionClass(), Direction.class);
    }
    
    public static EquivalentConverter<ChatType> getChatTypeConverter() {
        return new EnumConverter<ChatType>(getChatTypeClass(), ChatType.class);
    }
    
    public static EquivalentConverter<DisplaySlot> getDisplaySlotConverter() {
        return new EnumConverter<DisplaySlot>(getDisplaySlotClass(), DisplaySlot.class);
    }
    
    public static EquivalentConverter<RenderType> getRenderTypeConverter() {
        return new EnumConverter<RenderType>(getRenderTypeClass(), RenderType.class);
    }
    
    public static EquivalentConverter<ChatFormatting> getChatFormattingConverter() {
        return new EnumConverter<ChatFormatting>(getChatFormattingClass(), ChatFormatting.class);
    }
    
    public static EquivalentConverter<ClientIntent> getClientIntentConverter() {
        return new EnumConverter<ClientIntent>(getClientIntentClass(), ClientIntent.class);
    }
    
    public static EquivalentConverter<EntityPose> getEntityPoseConverter() {
        if (getEntityPoseClass() == null) {
            return null;
        }
        return new EnumConverter<EntityPose>(getEntityPoseClass(), EntityPose.class);
    }
    
    public static <T extends Enum<T>> EquivalentConverter<T> getGenericConverter(final Class<?> genericClass, final Class<T> specificType) {
        return new EnumConverter<T>(genericClass, specificType);
    }
    
    public static <E extends Enum<E>> EnumSet<E> createEmptyEnumSet(final Class<?> clazz) {
        return EnumSet.noneOf(clazz);
    }
    
    static {
        EnumWrappers.PROTOCOL_CLASS = null;
        EnumWrappers.CLIENT_COMMAND_CLASS = null;
        EnumWrappers.CHAT_VISIBILITY_CLASS = null;
        EnumWrappers.DIFFICULTY_CLASS = null;
        EnumWrappers.ENTITY_USE_ACTION_CLASS = null;
        EnumWrappers.GAMEMODE_CLASS = null;
        EnumWrappers.RESOURCE_PACK_STATUS_CLASS = null;
        EnumWrappers.PLAYER_INFO_ACTION_CLASS = null;
        EnumWrappers.TITLE_ACTION_CLASS = null;
        EnumWrappers.WORLD_BORDER_ACTION_CLASS = null;
        EnumWrappers.COMBAT_EVENT_TYPE_CLASS = null;
        EnumWrappers.PLAYER_DIG_TYPE_CLASS = null;
        EnumWrappers.PLAYER_ACTION_CLASS = null;
        EnumWrappers.SCOREBOARD_ACTION_CLASS = null;
        EnumWrappers.PARTICLE_CLASS = null;
        EnumWrappers.SOUND_CATEGORY_CLASS = null;
        EnumWrappers.ITEM_SLOT_CLASS = null;
        EnumWrappers.HAND_CLASS = null;
        EnumWrappers.DIRECTION_CLASS = null;
        EnumWrappers.CHAT_TYPE_CLASS = null;
        EnumWrappers.ENTITY_POSE_CLASS = null;
        EnumWrappers.DISPLAY_SLOT_CLASS = null;
        EnumWrappers.RENDER_TYPE_CLASS = null;
        EnumWrappers.CHAT_FORMATTING_CLASS = null;
        EnumWrappers.CLIENT_INTENT_CLASS = null;
        EnumWrappers.INITIALIZING = false;
        EnumWrappers.INITIALIZED = false;
        EnumWrappers.FROM_NATIVE = new HashMap<Class<?>, EquivalentConverter<?>>();
        EnumWrappers.FROM_WRAPPER = new HashMap<Class<?>, EquivalentConverter<?>>();
        EnumWrappers.INVALID = new HashSet<String>();
    }
    
    public enum ClientCommand
    {
        PERFORM_RESPAWN, 
        REQUEST_STATS, 
        OPEN_INVENTORY_ACHIEVEMENT;
    }
    
    public enum ChatVisibility
    {
        FULL, 
        SYSTEM, 
        HIDDEN;
    }
    
    public enum Difficulty
    {
        PEACEFUL, 
        EASY, 
        NORMAL, 
        HARD;
    }
    
    public enum EntityUseAction
    {
        INTERACT, 
        ATTACK, 
        INTERACT_AT;
    }
    
    public enum NativeGameMode
    {
        NOT_SET, 
        SURVIVAL, 
        CREATIVE, 
        ADVENTURE, 
        SPECTATOR, 
        @Deprecated
        NONE;
        
        public GameMode toBukkit() {
            switch (this.ordinal()) {
                case 3: {
                    return GameMode.ADVENTURE;
                }
                case 2: {
                    return GameMode.CREATIVE;
                }
                case 4: {
                    return GameMode.SPECTATOR;
                }
                case 1: {
                    return GameMode.SURVIVAL;
                }
                default: {
                    return null;
                }
            }
        }
        
        public static NativeGameMode fromBukkit(final GameMode mode) {
            switch (mode) {
                case ADVENTURE: {
                    return NativeGameMode.ADVENTURE;
                }
                case CREATIVE: {
                    return NativeGameMode.CREATIVE;
                }
                case SPECTATOR: {
                    return NativeGameMode.SPECTATOR;
                }
                case SURVIVAL: {
                    return NativeGameMode.SURVIVAL;
                }
                default: {
                    return null;
                }
            }
        }
    }
    
    public enum ResourcePackStatus
    {
        SUCCESSFULLY_LOADED, 
        DECLINED, 
        FAILED_DOWNLOAD, 
        ACCEPTED, 
        DOWNLOADED, 
        INVALID_URL, 
        FAILED_RELOAD, 
        DISCARDED;
    }
    
    public enum PlayerInfoAction
    {
        ADD_PLAYER, 
        INITIALIZE_CHAT, 
        UPDATE_GAME_MODE, 
        UPDATE_LISTED, 
        UPDATE_LATENCY, 
        UPDATE_DISPLAY_NAME, 
        @Deprecated
        REMOVE_PLAYER;
    }
    
    public enum TitleAction
    {
        TITLE, 
        SUBTITLE, 
        ACTIONBAR, 
        TIMES, 
        CLEAR, 
        RESET;
    }
    
    public enum WorldBorderAction
    {
        SET_SIZE, 
        LERP_SIZE, 
        SET_CENTER, 
        INITIALIZE, 
        SET_WARNING_TIME, 
        SET_WARNING_BLOCKS;
    }
    
    public enum CombatEventType
    {
        ENTER_COMBAT, 
        END_COMBAT, 
        ENTITY_DIED;
    }
    
    public enum PlayerDigType implements AliasedEnum
    {
        START_DESTROY_BLOCK(new String[0]), 
        ABORT_DESTROY_BLOCK(new String[0]), 
        STOP_DESTROY_BLOCK(new String[0]), 
        DROP_ALL_ITEMS(new String[0]), 
        DROP_ITEM(new String[0]), 
        RELEASE_USE_ITEM(new String[0]), 
        SWAP_HELD_ITEMS(new String[] { "SWAP_ITEM_WITH_OFFHAND" });
        
        final String[] aliases;
        
        private PlayerDigType(final String[] aliases) {
            this.aliases = aliases;
        }
        
        @Override
        public String[] getAliases() {
            return this.aliases;
        }
    }
    
    public enum PlayerAction implements AliasedEnum
    {
        START_SNEAKING(new String[] { "PRESS_SHIFT_KEY" }), 
        STOP_SNEAKING(new String[] { "RELEASE_SHIFT_KEY" }), 
        STOP_SLEEPING(new String[0]), 
        START_SPRINTING(new String[0]), 
        STOP_SPRINTING(new String[0]), 
        START_RIDING_JUMP(new String[0]), 
        STOP_RIDING_JUMP(new String[0]), 
        OPEN_INVENTORY(new String[0]), 
        START_FALL_FLYING(new String[0]);
        
        final String[] aliases;
        
        private PlayerAction(final String[] aliases) {
            this.aliases = aliases;
        }
        
        @Override
        public String[] getAliases() {
            return this.aliases;
        }
    }
    
    public enum ScoreboardAction
    {
        CHANGE, 
        REMOVE;
    }
    
    public enum Particle
    {
        EXPLOSION_NORMAL("explode", 0, true), 
        EXPLOSION_LARGE("largeexplode", 1, true), 
        EXPLOSION_HUGE("hugeexplosion", 2, true), 
        FIREWORKS_SPARK("fireworksSpark", 3, false), 
        WATER_BUBBLE("bubble", 4, false), 
        WATER_SPLASH("splash", 5, false), 
        WATER_WAKE("wake", 6, false), 
        SUSPENDED("suspended", 7, false), 
        SUSPENDED_DEPTH("depthsuspend", 8, false), 
        CRIT("crit", 9, false), 
        CRIT_MAGIC("magicCrit", 10, false), 
        SMOKE_NORMAL("smoke", 11, false), 
        SMOKE_LARGE("largesmoke", 12, false), 
        SPELL("spell", 13, false), 
        SPELL_INSTANT("instantSpell", 14, false), 
        SPELL_MOB("mobSpell", 15, false), 
        SPELL_MOB_AMBIENT("mobSpellAmbient", 16, false), 
        SPELL_WITCH("witchMagic", 17, false), 
        DRIP_WATER("dripWater", 18, false), 
        DRIP_LAVA("dripLava", 19, false), 
        VILLAGER_ANGRY("angryVillager", 20, false), 
        VILLAGER_HAPPY("happyVillager", 21, false), 
        TOWN_AURA("townaura", 22, false), 
        NOTE("note", 23, false), 
        PORTAL("portal", 24, false), 
        ENCHANTMENT_TABLE("enchantmenttable", 25, false), 
        FLAME("flame", 26, false), 
        LAVA("lava", 27, false), 
        FOOTSTEP("footstep", 28, false), 
        CLOUD("cloud", 29, false), 
        REDSTONE("reddust", 30, false), 
        SNOWBALL("snowballpoof", 31, false), 
        SNOW_SHOVEL("snowshovel", 32, false), 
        SLIME("slime", 33, false), 
        HEART("heart", 34, false), 
        BARRIER("barrier", 35, false), 
        ITEM_CRACK("iconcrack", 36, false, 2), 
        BLOCK_CRACK("blockcrack", 37, false, 1), 
        BLOCK_DUST("blockdust", 38, false, 1), 
        WATER_DROP("droplet", 39, false), 
        ITEM_TAKE("take", 40, false), 
        MOB_APPEARANCE("mobappearance", 41, true), 
        DRAGON_BREATH("dragonbreath", 42, false), 
        END_ROD("endRod", 43, false), 
        DAMAGE_INDICATOR("damageIndicator", 44, true), 
        SWEEP_ATTACK("sweepAttack", 45, true), 
        FALLING_DUST("fallingdust", 46, false, 1), 
        TOTEM("totem", 47, false), 
        SPIT("spit", 48, true);
        
        private static final Map<String, Particle> BY_NAME;
        private static final Map<Integer, Particle> BY_ID;
        private final String name;
        private final int id;
        private final boolean longDistance;
        private final int dataLength;
        
        private Particle(final String name, final int id, final boolean longDistance) {
            this(name, id, longDistance, 0);
        }
        
        private Particle(final String name, final int id, final boolean longDistance, final int dataLength) {
            this.name = name;
            this.id = id;
            this.longDistance = longDistance;
            this.dataLength = dataLength;
        }
        
        public String getName() {
            return this.name;
        }
        
        public int getId() {
            return this.id;
        }
        
        public boolean isLongDistance() {
            return this.longDistance;
        }
        
        public int getDataLength() {
            return this.dataLength;
        }
        
        public static Particle getByName(final String name) {
            return Particle.BY_NAME.get(name.toLowerCase(Locale.ENGLISH));
        }
        
        public static Particle getById(final int id) {
            return Particle.BY_ID.get(id);
        }
        
        static {
            BY_ID = new HashMap<Integer, Particle>();
            BY_NAME = new HashMap<String, Particle>();
            for (final Particle particle : values()) {
                Particle.BY_NAME.put(particle.getName().toLowerCase(Locale.ENGLISH), particle);
                Particle.BY_ID.put(particle.getId(), particle);
            }
        }
    }
    
    public enum SoundCategory
    {
        MASTER("master"), 
        MUSIC("music"), 
        RECORDS("record"), 
        WEATHER("weather"), 
        BLOCKS("block"), 
        HOSTILE("hostile"), 
        NEUTRAL("neutral"), 
        PLAYERS("player"), 
        AMBIENT("ambient"), 
        VOICE("voice");
        
        private static final Map<String, SoundCategory> LOOKUP;
        private final String key;
        
        private SoundCategory(final String key) {
            this.key = key;
        }
        
        public String getKey() {
            return this.key;
        }
        
        public static SoundCategory getByKey(final String key) {
            return SoundCategory.LOOKUP.get(key.toLowerCase(Locale.ENGLISH));
        }
        
        static {
            LOOKUP = new HashMap<String, SoundCategory>();
            for (final SoundCategory category : values()) {
                SoundCategory.LOOKUP.put(category.key, category);
            }
        }
    }
    
    public enum ItemSlot
    {
        MAINHAND, 
        OFFHAND, 
        FEET, 
        LEGS, 
        CHEST, 
        HEAD, 
        BODY;
    }
    
    public enum Hand
    {
        MAIN_HAND, 
        OFF_HAND;
    }
    
    public enum Direction
    {
        DOWN, 
        UP, 
        NORTH, 
        SOUTH, 
        WEST, 
        EAST;
    }
    
    public enum ChatType
    {
        CHAT, 
        SYSTEM, 
        GAME_INFO;
        
        public byte getId() {
            return (byte)this.ordinal();
        }
    }
    
    public enum EntityPose
    {
        STANDING, 
        FALL_FLYING, 
        SLEEPING, 
        SWIMMING, 
        SPIN_ATTACK, 
        CROUCHING, 
        LONG_JUMPING, 
        DYING, 
        CROAKING, 
        USING_TONGUE, 
        SITTING, 
        ROARING, 
        SNIFFING, 
        EMERGING, 
        DIGGING, 
        SLIDING, 
        SHOOTING, 
        INHALING;
        
        private static final EquivalentConverter<EntityPose> POSE_CONVERTER;
        
        public static EntityPose fromNms(final Object nms) {
            if (EntityPose.POSE_CONVERTER == null) {
                throw new IllegalStateException("EntityPose is only available in Minecraft version 1.13 +");
            }
            return EntityPose.POSE_CONVERTER.getSpecific(nms);
        }
        
        public Object toNms() {
            if (EntityPose.POSE_CONVERTER == null) {
                throw new IllegalStateException("EntityPose is only available in Minecraft version 1.13 +");
            }
            return EntityPose.POSE_CONVERTER.getGeneric(this);
        }
        
        static {
            POSE_CONVERTER = EnumWrappers.getEntityPoseConverter();
        }
    }
    
    public enum Dimension
    {
        OVERWORLD(0), 
        THE_NETHER(-1), 
        THE_END(1);
        
        private final int id;
        
        private Dimension(final int id) {
            this.id = id;
        }
        
        public int getId() {
            return this.id;
        }
        
        public static Dimension fromId(final int id) {
            switch (id) {
                case 0: {
                    return Dimension.OVERWORLD;
                }
                case -1: {
                    return Dimension.THE_NETHER;
                }
                case 1: {
                    return Dimension.THE_END;
                }
                default: {
                    throw new IllegalArgumentException("Invalid dimension ID: " + id);
                }
            }
        }
    }
    
    public enum DisplaySlot
    {
        LIST, 
        SIDEBAR, 
        BELOW_NAME, 
        TEAM_BLACK, 
        TEAM_DARK_BLUE, 
        TEAM_DARK_GREEN, 
        TEAM_DARK_AQUA, 
        TEAM_DARK_RED, 
        TEAM_DARK_PURPLE, 
        TEAM_GOLD, 
        TEAM_GRAY, 
        TEAM_DARK_GRAY, 
        TEAM_BLUE, 
        TEAM_GREEN, 
        TEAM_AQUA, 
        TEAM_RED, 
        TEAM_LIGHT_PURPLE, 
        TEAM_YELLOW, 
        TEAM_WHITE;
    }
    
    public enum RenderType
    {
        INTEGER, 
        HEARTS;
    }
    
    public enum ChatFormatting
    {
        BLACK, 
        DARK_BLUE, 
        DARK_GREEN, 
        DARK_AQUA, 
        DARK_RED, 
        DARK_PURPLE, 
        GOLD, 
        GRAY, 
        DARK_GRAY, 
        BLUE, 
        GREEN, 
        AQUA, 
        RED, 
        LIGHT_PURPLE, 
        YELLOW, 
        WHITE, 
        OBFUSCATED, 
        BOLD, 
        STRIKETHROUGH, 
        UNDERLINE, 
        ITALIC, 
        RESET;
        
        public ChatColor toBukkit() {
            switch (this.ordinal()) {
                case 0: {
                    return ChatColor.BLACK;
                }
                case 1: {
                    return ChatColor.DARK_BLUE;
                }
                case 2: {
                    return ChatColor.DARK_GREEN;
                }
                case 3: {
                    return ChatColor.DARK_AQUA;
                }
                case 4: {
                    return ChatColor.DARK_RED;
                }
                case 5: {
                    return ChatColor.DARK_PURPLE;
                }
                case 6: {
                    return ChatColor.GOLD;
                }
                case 7: {
                    return ChatColor.GRAY;
                }
                case 8: {
                    return ChatColor.DARK_GRAY;
                }
                case 9: {
                    return ChatColor.BLUE;
                }
                case 10: {
                    return ChatColor.GREEN;
                }
                case 11: {
                    return ChatColor.AQUA;
                }
                case 12: {
                    return ChatColor.RED;
                }
                case 13: {
                    return ChatColor.LIGHT_PURPLE;
                }
                case 14: {
                    return ChatColor.YELLOW;
                }
                case 15: {
                    return ChatColor.WHITE;
                }
                case 16: {
                    return ChatColor.MAGIC;
                }
                case 17: {
                    return ChatColor.BOLD;
                }
                case 18: {
                    return ChatColor.STRIKETHROUGH;
                }
                case 19: {
                    return ChatColor.UNDERLINE;
                }
                case 20: {
                    return ChatColor.ITALIC;
                }
                case 21: {
                    return ChatColor.RESET;
                }
                default: {
                    throw new IllegalStateException("Unimplemented Bukkit equivalent for " + this.name());
                }
            }
        }
        
        public static ChatFormatting fromBukkit(final ChatColor color) {
            switch (color) {
                case BLACK: {
                    return ChatFormatting.BLACK;
                }
                case DARK_BLUE: {
                    return ChatFormatting.DARK_BLUE;
                }
                case DARK_GREEN: {
                    return ChatFormatting.DARK_GREEN;
                }
                case DARK_AQUA: {
                    return ChatFormatting.DARK_AQUA;
                }
                case DARK_RED: {
                    return ChatFormatting.DARK_RED;
                }
                case DARK_PURPLE: {
                    return ChatFormatting.DARK_PURPLE;
                }
                case GOLD: {
                    return ChatFormatting.GOLD;
                }
                case GRAY: {
                    return ChatFormatting.GRAY;
                }
                case DARK_GRAY: {
                    return ChatFormatting.DARK_GRAY;
                }
                case BLUE: {
                    return ChatFormatting.BLUE;
                }
                case GREEN: {
                    return ChatFormatting.GREEN;
                }
                case AQUA: {
                    return ChatFormatting.AQUA;
                }
                case RED: {
                    return ChatFormatting.RED;
                }
                case LIGHT_PURPLE: {
                    return ChatFormatting.LIGHT_PURPLE;
                }
                case YELLOW: {
                    return ChatFormatting.YELLOW;
                }
                case WHITE: {
                    return ChatFormatting.WHITE;
                }
                case MAGIC: {
                    return ChatFormatting.OBFUSCATED;
                }
                case BOLD: {
                    return ChatFormatting.BOLD;
                }
                case STRIKETHROUGH: {
                    return ChatFormatting.STRIKETHROUGH;
                }
                case UNDERLINE: {
                    return ChatFormatting.UNDERLINE;
                }
                case ITALIC: {
                    return ChatFormatting.ITALIC;
                }
                case RESET: {
                    return ChatFormatting.RESET;
                }
                default: {
                    throw new IllegalStateException("Unknown ChatColor " + color);
                }
            }
        }
    }
    
    public enum ClientIntent
    {
        STATUS, 
        LOGIN, 
        TRANSFER;
    }
    
    public static class EnumConverter<T extends Enum<T>> implements EquivalentConverter<T>
    {
        private final Class<?> genericType;
        private final Class<T> specificType;
        
        public EnumConverter(final Class<?> genericType, final Class<T> specificType) {
            Validate.notNull((Object)specificType, "specificType cannot be null");
            this.genericType = genericType;
            this.specificType = specificType;
        }
        
        @Override
        public T getSpecific(final Object generic) {
            return Enum.valueOf(this.specificType, ((Enum)generic).name());
        }
        
        @Override
        public Object getGeneric(final T specific) {
            return Enum.valueOf(this.genericType, specific.name());
        }
        
        @Override
        public Class<T> getSpecificType() {
            return this.specificType;
        }
    }
    
    public static class AliasedEnumConverter<T extends Enum<T> & AliasedEnum> implements EquivalentConverter<T>
    {
        private final Class<?> genericType;
        private final Class<T> specificType;
        private final Map<T, Object> genericMap;
        private final Map<Object, T> specificMap;
        
        public AliasedEnumConverter(final Class<?> genericType, final Class<T> specificType) {
            this.genericMap = new ConcurrentHashMap<T, Object>();
            this.specificMap = new ConcurrentHashMap<Object, T>();
            this.genericType = genericType;
            this.specificType = specificType;
        }
        
        @Override
        public T getSpecific(final Object generic) {
            return this.specificMap.computeIfAbsent(generic, x -> {
                final String name = ((Enum)generic).name();
                try {
                    return Enum.valueOf(this.specificType, name);
                }
                catch (final Exception ex) {
                    final Enum[] array = this.specificType.getEnumConstants();
                    int i = 0;
                    for (int length = array.length; i < length; ++i) {
                        final T elem = (T)array[i];
                        elem.getAliases();
                        final String[] array2;
                        final int length2 = array2.length;
                        int j = 0;
                        while (j < length2) {
                            final String alias = array2[j];
                            if (alias.equals(name)) {
                                return elem;
                            }
                            else {
                                ++j;
                            }
                        }
                    }
                    new IllegalArgumentException("Unknown enum constant " + name);
                    throw;
                }
            });
        }
        
        @Override
        public Object getGeneric(final T specific) {
            return this.genericMap.computeIfAbsent(specific, x -> {
                final String name = specific.name();
                try {
                    return Enum.valueOf(this.genericType, specific.name());
                }
                catch (final Exception ex) {
                    this.genericType.getEnumConstants();
                    final Object[] array;
                    int i = 0;
                    for (int length = array.length; i < length; ++i) {
                        final Object rawElem = array[i];
                        final Enum elem = (Enum)rawElem;
                        ((AliasedEnum)specific).getAliases();
                        final String[] array2;
                        final int length2 = array2.length;
                        int j = 0;
                        while (j < length2) {
                            final String alias = array2[j];
                            if (alias.equals(elem.name())) {
                                return elem;
                            }
                            else {
                                ++j;
                            }
                        }
                    }
                    new IllegalArgumentException("Unknown enum constant " + name);
                    throw;
                }
            });
        }
        
        @Override
        public Class<T> getSpecificType() {
            return this.specificType;
        }
    }
    
    public static class FauxEnumConverter<T extends Enum<T>> implements EquivalentConverter<T>
    {
        private final Class<T> specificClass;
        private final Class<?> genericClass;
        private final Map<Object, T> lookup;
        
        public FauxEnumConverter(final Class<T> specific, final Class<?> generic) {
            Validate.notNull((Object)specific, "specific class cannot be null");
            Validate.notNull((Object)generic, "generic class cannot be null");
            this.specificClass = specific;
            this.genericClass = generic;
            this.lookup = new HashMap<Object, T>();
        }
        
        @Override
        public Object getGeneric(final T specific) {
            Validate.notNull((Object)specific, "specific object cannot be null");
            final Field field = ExactReflection.fromClass(this.genericClass, false).findField(specific.name());
            return Accessors.getFieldAccessor(field).get(null);
        }
        
        @Override
        public T getSpecific(final Object generic) {
            Validate.notNull(generic, "generic object cannot be null");
            return this.lookup.computeIfAbsent(generic, x -> {
                this.genericClass.getDeclaredFields();
                final Field[] array;
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final Field field = array[i];
                    try {
                        if (!field.isAccessible()) {
                            field.setAccessible(true);
                        }
                        if (field.get(null) == generic) {
                            return Enum.valueOf(this.specificClass, field.getName().toUpperCase());
                        }
                    }
                    catch (final ReflectiveOperationException ex) {}
                }
                new IllegalArgumentException("Could not find ProtocolLib wrapper for " + generic);
                throw;
            });
        }
        
        @Override
        public Class<T> getSpecificType() {
            return this.specificClass;
        }
    }
    
    public static class IndexedEnumConverter<T extends Enum<T>> implements EquivalentConverter<T>
    {
        private final Class<T> specificClass;
        private final Class<?> genericClass;
        
        public IndexedEnumConverter(final Class<T> specificClass, final Class<?> genericClass) {
            this.specificClass = specificClass;
            this.genericClass = genericClass;
        }
        
        @Override
        public Object getGeneric(final T specific) {
            final int ordinal = specific.ordinal();
            for (final Object elem : this.genericClass.getEnumConstants()) {
                if (((Enum)elem).ordinal() == ordinal) {
                    return elem;
                }
            }
            return null;
        }
        
        @Override
        public T getSpecific(final Object generic) {
            final int ordinal = ((Enum)generic).ordinal();
            for (final T elem : this.specificClass.getEnumConstants()) {
                if (elem.ordinal() == ordinal) {
                    return elem;
                }
            }
            return null;
        }
        
        @Override
        public Class<T> getSpecificType() {
            return this.specificClass;
        }
    }
    
    public interface AliasedEnum
    {
        String[] getAliases();
    }
}
