// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import java.util.Set;
import com.google.common.collect.Sets;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.serializer.legacy.LegacyComponentSerializer;
import com.sk89q.worldedit.registry.Registry;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import java.util.function.Consumer;
import com.sk89q.worldguard.protection.flags.registry.FlagConflictException;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldedit.world.gamemode.GameMode;
import com.sk89q.worldedit.world.weather.WeatherType;
import com.sk89q.worldedit.world.entity.EntityType;
import java.util.List;

public final class Flags
{
    private static final List<String> INBUILT_FLAGS_LIST;
    public static final List<String> INBUILT_FLAGS;
    public static final StateFlag PASSTHROUGH;
    public static final SetFlag<String> NONPLAYER_PROTECTION_DOMAINS;
    public static final StateFlag BUILD;
    public static final StateFlag BLOCK_BREAK;
    public static final StateFlag BLOCK_PLACE;
    public static final StateFlag USE;
    public static final StateFlag INTERACT;
    public static final StateFlag DAMAGE_ANIMALS;
    public static final StateFlag PVP;
    public static final StateFlag SLEEP;
    public static final StateFlag RESPAWN_ANCHORS;
    public static final StateFlag TNT;
    public static final StateFlag CHEST_ACCESS;
    public static final StateFlag PLACE_VEHICLE;
    public static final StateFlag DESTROY_VEHICLE;
    public static final StateFlag LIGHTER;
    public static final StateFlag RIDE;
    public static final StateFlag POTION_SPLASH;
    public static final StateFlag ITEM_FRAME_ROTATE;
    public static final StateFlag TRAMPLE_BLOCKS;
    public static final StateFlag FIREWORK_DAMAGE;
    public static final StateFlag USE_ANVIL;
    public static final StateFlag ITEM_PICKUP;
    public static final StateFlag ITEM_DROP;
    public static final StateFlag EXP_DROPS;
    public static final StateFlag MOB_DAMAGE;
    public static final StateFlag CREEPER_EXPLOSION;
    public static final StateFlag ENDERDRAGON_BLOCK_DAMAGE;
    public static final StateFlag GHAST_FIREBALL;
    public static final StateFlag OTHER_EXPLOSION;
    public static final StateFlag WITHER_DAMAGE;
    public static final StateFlag ENDER_BUILD;
    public static final StateFlag SNOWMAN_TRAILS;
    public static final StateFlag RAVAGER_RAVAGE;
    public static final StateFlag ENTITY_PAINTING_DESTROY;
    public static final StateFlag ENTITY_ITEM_FRAME_DESTROY;
    public static final StateFlag MOB_SPAWNING;
    public static final SetFlag<EntityType> DENY_SPAWN;
    public static final StateFlag PISTONS;
    public static final StateFlag FIRE_SPREAD;
    public static final StateFlag LAVA_FIRE;
    public static final StateFlag LIGHTNING;
    public static final StateFlag SNOW_FALL;
    public static final StateFlag SNOW_MELT;
    public static final StateFlag ICE_FORM;
    public static final StateFlag ICE_MELT;
    public static final StateFlag FROSTED_ICE_MELT;
    public static final StateFlag FROSTED_ICE_FORM;
    public static final StateFlag MUSHROOMS;
    public static final StateFlag LEAF_DECAY;
    public static final StateFlag GRASS_SPREAD;
    public static final StateFlag MYCELIUM_SPREAD;
    public static final StateFlag VINE_GROWTH;
    public static final StateFlag CROP_GROWTH;
    public static final StateFlag SOIL_DRY;
    public static final StateFlag CORAL_FADE;
    public static final StateFlag WATER_FLOW;
    public static final StateFlag LAVA_FLOW;
    public static final RegistryFlag<WeatherType> WEATHER_LOCK;
    public static final StringFlag TIME_LOCK;
    public static final StateFlag SEND_CHAT;
    public static final StateFlag RECEIVE_CHAT;
    public static final SetFlag<String> BLOCKED_CMDS;
    public static final SetFlag<String> ALLOWED_CMDS;
    public static final LocationFlag TELE_LOC;
    public static final LocationFlag SPAWN_LOC;
    @Deprecated
    public static final StringFlag TELE_MESSAGE;
    public static final StateFlag INVINCIBILITY;
    public static final StateFlag FALL_DAMAGE;
    public static final StateFlag HEALTH_REGEN;
    public static final StateFlag HUNGER_DRAIN;
    public static final StateFlag ENTRY;
    public static final StateFlag EXIT;
    public static final BooleanFlag EXIT_OVERRIDE;
    public static final StateFlag EXIT_VIA_TELEPORT;
    public static final StateFlag ENDERPEARL;
    public static final StateFlag CHORUS_TELEPORT;
    @Deprecated
    public static final StringFlag GREET_MESSAGE;
    @Deprecated
    public static final StringFlag FAREWELL_MESSAGE;
    @Deprecated
    public static final StringFlag GREET_TITLE;
    @Deprecated
    public static final StringFlag FAREWELL_TITLE;
    public static final BooleanFlag NOTIFY_ENTER;
    public static final BooleanFlag NOTIFY_LEAVE;
    public static final RegistryFlag<GameMode> GAME_MODE;
    private static final Number[] DELAY_VALUES;
    private static final Number[] VITALS_VALUES;
    private static final Number[] VITALS_MINS;
    private static final Number[] VITALS_MAXS;
    public static final IntegerFlag HEAL_DELAY;
    public static final IntegerFlag HEAL_AMOUNT;
    public static final DoubleFlag MIN_HEAL;
    public static final DoubleFlag MAX_HEAL;
    public static final IntegerFlag FEED_DELAY;
    public static final IntegerFlag FEED_AMOUNT;
    public static final IntegerFlag MIN_FOOD;
    public static final IntegerFlag MAX_FOOD;
    @Deprecated
    public static final StringFlag DENY_MESSAGE;
    @Deprecated
    public static final StringFlag ENTRY_DENY_MESSAGE;
    @Deprecated
    public static final StringFlag EXIT_DENY_MESSAGE;
    
    private Flags() {
    }
    
    private static <T extends Flag<?>> T register(final T flag) throws FlagConflictException {
        WorldGuard.getInstance().getFlagRegistry().register(flag);
        Flags.INBUILT_FLAGS_LIST.add(flag.getName());
        return flag;
    }
    
    private static <T extends Flag<?>> T register(final T flag, final Consumer<T> cfg) throws FlagConflictException {
        final T f = register(flag);
        cfg.accept(f);
        return f;
    }
    
    public static Flag<?> fuzzyMatchFlag(final FlagRegistry flagRegistry, final String id) {
        final String compId = id.replace("-", "");
        for (final Flag<?> flag : flagRegistry) {
            if (flag.getName().replace("-", "").equalsIgnoreCase(compId)) {
                return flag;
            }
        }
        return null;
    }
    
    public static void registerAll() {
    }
    
    static {
        INBUILT_FLAGS_LIST = new ArrayList<String>();
        INBUILT_FLAGS = Collections.unmodifiableList((List<? extends String>)Flags.INBUILT_FLAGS_LIST);
        PASSTHROUGH = register(new StateFlag("passthrough", false));
        NONPLAYER_PROTECTION_DOMAINS = register(new SetFlag<String>("nonplayer-protection-domains", new StringFlag(null)));
        BUILD = register(new BuildFlag("build", true));
        BLOCK_BREAK = register(new StateFlag("block-break", false));
        BLOCK_PLACE = register(new StateFlag("block-place", false));
        USE = register(new StateFlag("use", false));
        INTERACT = register(new StateFlag("interact", false));
        DAMAGE_ANIMALS = register(new StateFlag("damage-animals", false));
        PVP = register(new StateFlag("pvp", false));
        SLEEP = register(new StateFlag("sleep", false));
        RESPAWN_ANCHORS = register(new StateFlag("respawn-anchors", false));
        TNT = register(new StateFlag("tnt", false));
        CHEST_ACCESS = register(new StateFlag("chest-access", false));
        PLACE_VEHICLE = register(new StateFlag("vehicle-place", false));
        DESTROY_VEHICLE = register(new StateFlag("vehicle-destroy", false));
        LIGHTER = register(new StateFlag("lighter", false));
        RIDE = register(new StateFlag("ride", false));
        POTION_SPLASH = register(new StateFlag("potion-splash", false));
        ITEM_FRAME_ROTATE = register(new StateFlag("item-frame-rotation", false));
        TRAMPLE_BLOCKS = register(new StateFlag("block-trampling", false));
        FIREWORK_DAMAGE = register(new StateFlag("firework-damage", false));
        USE_ANVIL = register(new StateFlag("use-anvil", false));
        ITEM_PICKUP = register(new StateFlag("item-pickup", true));
        ITEM_DROP = register(new StateFlag("item-drop", true));
        EXP_DROPS = register(new StateFlag("exp-drops", true));
        MOB_DAMAGE = register(new StateFlag("mob-damage", true));
        CREEPER_EXPLOSION = register(new StateFlag("creeper-explosion", true));
        ENDERDRAGON_BLOCK_DAMAGE = register(new StateFlag("enderdragon-block-damage", true));
        GHAST_FIREBALL = register(new StateFlag("ghast-fireball", true));
        OTHER_EXPLOSION = register(new StateFlag("other-explosion", true));
        WITHER_DAMAGE = register(new StateFlag("wither-damage", true));
        ENDER_BUILD = register(new StateFlag("enderman-grief", true));
        SNOWMAN_TRAILS = register(new StateFlag("snowman-trails", true));
        RAVAGER_RAVAGE = register(new StateFlag("ravager-grief", true));
        ENTITY_PAINTING_DESTROY = register(new StateFlag("entity-painting-destroy", true));
        ENTITY_ITEM_FRAME_DESTROY = register(new StateFlag("entity-item-frame-destroy", true));
        MOB_SPAWNING = register(new StateFlag("mob-spawning", true));
        DENY_SPAWN = register(new SetFlag<EntityType>("deny-spawn", new RegistryFlag<EntityType>(null, (com.sk89q.worldedit.registry.Registry<EntityType>)EntityType.REGISTRY)));
        PISTONS = register(new StateFlag("pistons", true));
        FIRE_SPREAD = register(new StateFlag("fire-spread", true));
        LAVA_FIRE = register(new StateFlag("lava-fire", true));
        LIGHTNING = register(new StateFlag("lightning", true));
        SNOW_FALL = register(new StateFlag("snow-fall", true));
        SNOW_MELT = register(new StateFlag("snow-melt", true));
        ICE_FORM = register(new StateFlag("ice-form", true));
        ICE_MELT = register(new StateFlag("ice-melt", true));
        FROSTED_ICE_MELT = register(new StateFlag("frosted-ice-melt", true));
        FROSTED_ICE_FORM = register(new StateFlag("frosted-ice-form", false));
        MUSHROOMS = register(new StateFlag("mushroom-growth", true));
        LEAF_DECAY = register(new StateFlag("leaf-decay", true));
        GRASS_SPREAD = register(new StateFlag("grass-growth", true));
        MYCELIUM_SPREAD = register(new StateFlag("mycelium-spread", true));
        VINE_GROWTH = register(new StateFlag("vine-growth", true));
        CROP_GROWTH = register(new StateFlag("crop-growth", true));
        SOIL_DRY = register(new StateFlag("soil-dry", true));
        CORAL_FADE = register(new StateFlag("coral-fade", true));
        WATER_FLOW = register(new StateFlag("water-flow", true));
        LAVA_FLOW = register(new StateFlag("lava-flow", true));
        WEATHER_LOCK = register(new RegistryFlag<WeatherType>("weather-lock", (com.sk89q.worldedit.registry.Registry<WeatherType>)WeatherType.REGISTRY));
        TIME_LOCK = register(new StringFlag("time-lock"));
        SEND_CHAT = register(new StateFlag("send-chat", true));
        RECEIVE_CHAT = register(new StateFlag("receive-chat", true));
        BLOCKED_CMDS = register(new SetFlag<String>("blocked-cmds", new CommandStringFlag(null)));
        ALLOWED_CMDS = register(new SetFlag<String>("allowed-cmds", new CommandStringFlag(null)));
        TELE_LOC = register(new LocationFlag("teleport"));
        SPAWN_LOC = register(new LocationFlag("spawn", RegionGroup.MEMBERS));
        TELE_MESSAGE = register(new StringFlag("teleport-message", LegacyComponentSerializer.INSTANCE.serialize(TextComponent.of("").append((Component)TextComponent.of("\u0412\u044b \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u044b \u0432 \u0440\u0435\u0433\u0438\u043e\u043d '%id%'.", TextColor.LIGHT_PURPLE)))));
        INVINCIBILITY = register(new StateFlag("invincible", false));
        FALL_DAMAGE = register(new StateFlag("fall-damage", true));
        HEALTH_REGEN = register(new StateFlag("natural-health-regen", true));
        HUNGER_DRAIN = register(new StateFlag("natural-hunger-drain", true));
        ENTRY = register(new StateFlag("entry", true, RegionGroup.NON_MEMBERS));
        EXIT = register(new StateFlag("exit", true, RegionGroup.NON_MEMBERS));
        EXIT_OVERRIDE = register(new BooleanFlag("exit-override"));
        EXIT_VIA_TELEPORT = register(new StateFlag("exit-via-teleport", true));
        ENDERPEARL = register(new StateFlag("enderpearl", true));
        CHORUS_TELEPORT = register(new StateFlag("chorus-fruit-teleport", true));
        GREET_MESSAGE = register(new StringFlag("greeting"));
        FAREWELL_MESSAGE = register(new StringFlag("farewell"));
        GREET_TITLE = register(new StringFlag("greeting-title"));
        FAREWELL_TITLE = register(new StringFlag("farewell-title"));
        NOTIFY_ENTER = register(new BooleanFlag("notify-enter"));
        NOTIFY_LEAVE = register(new BooleanFlag("notify-leave"));
        GAME_MODE = register(new RegistryFlag<GameMode>("game-mode", (com.sk89q.worldedit.registry.Registry<GameMode>)GameMode.REGISTRY));
        DELAY_VALUES = new Number[] { 0, 1, 5 };
        VITALS_VALUES = new Number[] { 0, 5, 10, 20 };
        VITALS_MINS = new Number[] { 0, 10 };
        VITALS_MAXS = new Number[] { 10, 20 };
        HEAL_DELAY = register(new IntegerFlag("heal-delay"), f -> f.setSuggestedValues(Flags.DELAY_VALUES));
        HEAL_AMOUNT = register(new IntegerFlag("heal-amount"), f -> f.setSuggestedValues(Flags.VITALS_VALUES));
        MIN_HEAL = register(new DoubleFlag("heal-min-health"), f -> f.setSuggestedValues(Flags.VITALS_MINS));
        MAX_HEAL = register(new DoubleFlag("heal-max-health"), f -> f.setSuggestedValues(Flags.VITALS_MAXS));
        FEED_DELAY = register(new IntegerFlag("feed-delay"), f -> f.setSuggestedValues(Flags.DELAY_VALUES));
        FEED_AMOUNT = register(new IntegerFlag("feed-amount"), f -> f.setSuggestedValues(Flags.VITALS_VALUES));
        MIN_FOOD = register(new IntegerFlag("feed-min-hunger"), f -> f.setSuggestedValues(Flags.VITALS_MINS));
        MAX_FOOD = register(new IntegerFlag("feed-max-hunger"), f -> f.setSuggestedValues(Flags.VITALS_MAXS));
        DENY_MESSAGE = register(new StringFlag("deny-message", LegacyComponentSerializer.INSTANCE.serialize(((TextComponent)TextComponent.of("").append((Component)TextComponent.of("\u042d\u0439!", TextColor.RED, (Set)Sets.newHashSet((Object[])new TextDecoration[] { TextDecoration.BOLD })))).append((Component)TextComponent.of(" \u0418\u0437\u0432\u0438\u043d\u0438\u0442\u0435, \u043d\u043e \u0432\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 %what% \u0437\u0434\u0435\u0441\u044c.", TextColor.GRAY)))));
        ENTRY_DENY_MESSAGE = register(new StringFlag("entry-deny-message", LegacyComponentSerializer.INSTANCE.serialize(((TextComponent)TextComponent.of("").append((Component)TextComponent.of("\u042d\u0439!", TextColor.RED, (Set)Sets.newHashSet((Object[])new TextDecoration[] { TextDecoration.BOLD })))).append((Component)TextComponent.of(" \u0412\u0430\u043c \u043d\u0435\u043b\u044c\u0437\u044f \u0432\u0445\u043e\u0434\u0438\u0442\u044c \u0432 \u044d\u0442\u0443 \u0437\u043e\u043d\u0443.", TextColor.GRAY)))));
        EXIT_DENY_MESSAGE = register(new StringFlag("exit-deny-message", LegacyComponentSerializer.INSTANCE.serialize(((TextComponent)TextComponent.of("").append((Component)TextComponent.of("\u042d\u0439!", TextColor.RED, (Set)Sets.newHashSet((Object[])new TextDecoration[] { TextDecoration.BOLD })))).append((Component)TextComponent.of(" \u0412\u0430\u043c \u043d\u0435\u043b\u044c\u0437\u044f \u043f\u043e\u043a\u0438\u0434\u0430\u0442\u044c \u044d\u0442\u0443 \u0437\u043e\u043d\u0443.", TextColor.GRAY)))));
    }
}
