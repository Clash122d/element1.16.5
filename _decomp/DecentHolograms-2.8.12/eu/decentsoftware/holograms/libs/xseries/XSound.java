// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries;

import java.util.Random;
import org.bukkit.SoundCategory;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import java.util.function.Function;
import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import org.bukkit.Note;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.Instrument;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import com.google.common.base.Enums;
import java.util.Locale;
import com.google.common.base.Strings;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.bukkit.Sound;
import java.util.regex.Pattern;

public enum XSound
{
    AMBIENT_BASALT_DELTAS_ADDITIONS(new String[0]), 
    AMBIENT_BASALT_DELTAS_LOOP(new String[0]), 
    AMBIENT_BASALT_DELTAS_MOOD(new String[0]), 
    AMBIENT_CAVE(new String[] { "AMBIENCE_CAVE" }), 
    AMBIENT_CRIMSON_FOREST_ADDITIONS(new String[0]), 
    AMBIENT_CRIMSON_FOREST_LOOP(new String[0]), 
    AMBIENT_CRIMSON_FOREST_MOOD(new String[0]), 
    AMBIENT_NETHER_WASTES_ADDITIONS(new String[0]), 
    AMBIENT_NETHER_WASTES_LOOP(new String[0]), 
    AMBIENT_NETHER_WASTES_MOOD(new String[0]), 
    AMBIENT_SOUL_SAND_VALLEY_ADDITIONS(new String[0]), 
    AMBIENT_SOUL_SAND_VALLEY_LOOP(new String[0]), 
    AMBIENT_SOUL_SAND_VALLEY_MOOD(new String[0]), 
    AMBIENT_UNDERWATER_ENTER(new String[0]), 
    AMBIENT_UNDERWATER_EXIT(new String[0]), 
    AMBIENT_UNDERWATER_LOOP(new String[] { "AMBIENT_UNDERWATER_EXIT" }), 
    AMBIENT_UNDERWATER_LOOP_ADDITIONS(new String[] { "AMBIENT_UNDERWATER_EXIT" }), 
    AMBIENT_UNDERWATER_LOOP_ADDITIONS_RARE(new String[] { "AMBIENT_UNDERWATER_EXIT" }), 
    AMBIENT_UNDERWATER_LOOP_ADDITIONS_ULTRA_RARE(new String[] { "AMBIENT_UNDERWATER_EXIT" }), 
    AMBIENT_WARPED_FOREST_ADDITIONS(new String[0]), 
    AMBIENT_WARPED_FOREST_LOOP(new String[0]), 
    AMBIENT_WARPED_FOREST_MOOD(new String[0]), 
    BLOCK_AMETHYST_BLOCK_BREAK(new String[0]), 
    BLOCK_AMETHYST_BLOCK_CHIME(new String[0]), 
    BLOCK_AMETHYST_BLOCK_FALL(new String[0]), 
    BLOCK_AMETHYST_BLOCK_HIT(new String[0]), 
    BLOCK_AMETHYST_BLOCK_PLACE(new String[0]), 
    BLOCK_AMETHYST_BLOCK_RESONATE(new String[0]), 
    BLOCK_AMETHYST_BLOCK_STEP(new String[0]), 
    BLOCK_AMETHYST_CLUSTER_BREAK(new String[0]), 
    BLOCK_AMETHYST_CLUSTER_FALL(new String[0]), 
    BLOCK_AMETHYST_CLUSTER_HIT(new String[0]), 
    BLOCK_AMETHYST_CLUSTER_PLACE(new String[0]), 
    BLOCK_AMETHYST_CLUSTER_STEP(new String[0]), 
    BLOCK_ANCIENT_DEBRIS_BREAK(new String[0]), 
    BLOCK_ANCIENT_DEBRIS_FALL(new String[0]), 
    BLOCK_ANCIENT_DEBRIS_HIT(new String[0]), 
    BLOCK_ANCIENT_DEBRIS_PLACE(new String[0]), 
    BLOCK_ANCIENT_DEBRIS_STEP(new String[0]), 
    BLOCK_ANVIL_BREAK(new String[] { "ANVIL_BREAK" }), 
    BLOCK_ANVIL_DESTROY(new String[0]), 
    BLOCK_ANVIL_FALL(new String[0]), 
    BLOCK_ANVIL_HIT(new String[] { "BLOCK_ANVIL_FALL" }), 
    BLOCK_ANVIL_LAND(new String[] { "ANVIL_LAND" }), 
    BLOCK_ANVIL_PLACE(new String[] { "BLOCK_ANVIL_FALL" }), 
    BLOCK_ANVIL_STEP(new String[] { "BLOCK_ANVIL_FALL" }), 
    BLOCK_ANVIL_USE(new String[] { "ANVIL_USE" }), 
    BLOCK_AZALEA_BREAK(new String[0]), 
    BLOCK_AZALEA_FALL(new String[0]), 
    BLOCK_AZALEA_HIT(new String[0]), 
    BLOCK_AZALEA_LEAVES_BREAK(new String[0]), 
    BLOCK_AZALEA_LEAVES_FALL(new String[0]), 
    BLOCK_AZALEA_LEAVES_HIT(new String[0]), 
    BLOCK_AZALEA_LEAVES_PLACE(new String[0]), 
    BLOCK_AZALEA_LEAVES_STEP(new String[0]), 
    BLOCK_AZALEA_PLACE(new String[0]), 
    BLOCK_AZALEA_STEP(new String[0]), 
    BLOCK_BAMBOO_BREAK(new String[0]), 
    BLOCK_BAMBOO_FALL(new String[0]), 
    BLOCK_BAMBOO_HIT(new String[0]), 
    BLOCK_BAMBOO_PLACE(new String[0]), 
    BLOCK_BAMBOO_SAPLING_BREAK(new String[0]), 
    BLOCK_BAMBOO_SAPLING_HIT(new String[0]), 
    BLOCK_BAMBOO_SAPLING_PLACE(new String[0]), 
    BLOCK_BAMBOO_STEP(new String[0]), 
    BLOCK_BAMBOO_WOOD_BREAK(new String[0]), 
    BLOCK_BAMBOO_WOOD_BUTTON_CLICK_OFF(new String[0]), 
    BLOCK_BAMBOO_WOOD_BUTTON_CLICK_ON(new String[0]), 
    BLOCK_BAMBOO_WOOD_DOOR_CLOSE(new String[0]), 
    BLOCK_BAMBOO_WOOD_DOOR_OPEN(new String[0]), 
    BLOCK_BAMBOO_WOOD_FALL(new String[0]), 
    BLOCK_BAMBOO_WOOD_FENCE_GATE_CLOSE(new String[0]), 
    BLOCK_BAMBOO_WOOD_FENCE_GATE_OPEN(new String[0]), 
    BLOCK_BAMBOO_WOOD_HANGING_SIGN_BREAK(new String[0]), 
    BLOCK_BAMBOO_WOOD_HANGING_SIGN_FALL(new String[0]), 
    BLOCK_BAMBOO_WOOD_HANGING_SIGN_HIT(new String[0]), 
    BLOCK_BAMBOO_WOOD_HANGING_SIGN_PLACE(new String[0]), 
    BLOCK_BAMBOO_WOOD_HANGING_SIGN_STEP(new String[0]), 
    BLOCK_BAMBOO_WOOD_HIT(new String[0]), 
    BLOCK_BAMBOO_WOOD_PLACE(new String[0]), 
    BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF(new String[0]), 
    BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON(new String[0]), 
    BLOCK_BAMBOO_WOOD_STEP(new String[0]), 
    BLOCK_BAMBOO_WOOD_TRAPDOOR_CLOSE(new String[0]), 
    BLOCK_BAMBOO_WOOD_TRAPDOOR_OPEN(new String[0]), 
    BLOCK_BARREL_CLOSE(new String[0]), 
    BLOCK_BARREL_OPEN(new String[0]), 
    BLOCK_BASALT_BREAK(new String[0]), 
    BLOCK_BASALT_FALL(new String[0]), 
    BLOCK_BASALT_HIT(new String[0]), 
    BLOCK_BASALT_PLACE(new String[0]), 
    BLOCK_BASALT_STEP(new String[0]), 
    BLOCK_BEACON_ACTIVATE(new String[0]), 
    BLOCK_BEACON_AMBIENT(new String[0]), 
    BLOCK_BEACON_DEACTIVATE(new String[] { "BLOCK_BEACON_AMBIENT" }), 
    BLOCK_BEACON_POWER_SELECT(new String[] { "BLOCK_BEACON_AMBIENT" }), 
    BLOCK_BEEHIVE_DRIP(new String[0]), 
    BLOCK_BEEHIVE_ENTER(new String[0]), 
    BLOCK_BEEHIVE_EXIT(new String[0]), 
    BLOCK_BEEHIVE_SHEAR(new String[0]), 
    BLOCK_BEEHIVE_WORK(new String[0]), 
    BLOCK_BELL_RESONATE(new String[0]), 
    BLOCK_BELL_USE(new String[0]), 
    BLOCK_BIG_DRIPLEAF_BREAK(new String[0]), 
    BLOCK_BIG_DRIPLEAF_FALL(new String[0]), 
    BLOCK_BIG_DRIPLEAF_HIT(new String[0]), 
    BLOCK_BIG_DRIPLEAF_PLACE(new String[0]), 
    BLOCK_BIG_DRIPLEAF_STEP(new String[0]), 
    BLOCK_BIG_DRIPLEAF_TILT_DOWN(new String[0]), 
    BLOCK_BIG_DRIPLEAF_TILT_UP(new String[0]), 
    BLOCK_BLASTFURNACE_FIRE_CRACKLE(new String[0]), 
    BLOCK_BONE_BLOCK_BREAK(new String[0]), 
    BLOCK_BONE_BLOCK_FALL(new String[0]), 
    BLOCK_BONE_BLOCK_HIT(new String[0]), 
    BLOCK_BONE_BLOCK_PLACE(new String[0]), 
    BLOCK_BONE_BLOCK_STEP(new String[0]), 
    BLOCK_BREWING_STAND_BREW(new String[0]), 
    BLOCK_BUBBLE_COLUMN_BUBBLE_POP(new String[0]), 
    BLOCK_BUBBLE_COLUMN_UPWARDS_AMBIENT(new String[0]), 
    BLOCK_BUBBLE_COLUMN_UPWARDS_INSIDE(new String[0]), 
    BLOCK_BUBBLE_COLUMN_WHIRLPOOL_AMBIENT(new String[0]), 
    BLOCK_BUBBLE_COLUMN_WHIRLPOOL_INSIDE(new String[0]), 
    BLOCK_CAKE_ADD_CANDLE(new String[0]), 
    BLOCK_CALCITE_BREAK(new String[0]), 
    BLOCK_CALCITE_FALL(new String[0]), 
    BLOCK_CALCITE_HIT(new String[0]), 
    BLOCK_CALCITE_PLACE(new String[0]), 
    BLOCK_CALCITE_STEP(new String[0]), 
    BLOCK_CAMPFIRE_CRACKLE(new String[0]), 
    BLOCK_CANDLE_AMBIENT(new String[0]), 
    BLOCK_CANDLE_BREAK(new String[0]), 
    BLOCK_CANDLE_EXTINGUISH(new String[0]), 
    BLOCK_CANDLE_FALL(new String[0]), 
    BLOCK_CANDLE_HIT(new String[0]), 
    BLOCK_CANDLE_PLACE(new String[0]), 
    BLOCK_CANDLE_STEP(new String[0]), 
    BLOCK_CAVE_VINES_BREAK(new String[0]), 
    BLOCK_CAVE_VINES_FALL(new String[0]), 
    BLOCK_CAVE_VINES_HIT(new String[0]), 
    BLOCK_CAVE_VINES_PICK_BERRIES(new String[0]), 
    BLOCK_CAVE_VINES_PLACE(new String[0]), 
    BLOCK_CAVE_VINES_STEP(new String[0]), 
    BLOCK_CHAIN_BREAK(new String[0]), 
    BLOCK_CHAIN_FALL(new String[0]), 
    BLOCK_CHAIN_HIT(new String[0]), 
    BLOCK_CHAIN_PLACE(new String[0]), 
    BLOCK_CHAIN_STEP(new String[0]), 
    BLOCK_CHERRY_LEAVES_BREAK(new String[0]), 
    BLOCK_CHERRY_LEAVES_FALL(new String[0]), 
    BLOCK_CHERRY_LEAVES_HIT(new String[0]), 
    BLOCK_CHERRY_LEAVES_PLACE(new String[0]), 
    BLOCK_CHERRY_LEAVES_STEP(new String[0]), 
    BLOCK_CHERRY_SAPLING_BREAK(new String[0]), 
    BLOCK_CHERRY_SAPLING_FALL(new String[0]), 
    BLOCK_CHERRY_SAPLING_HIT(new String[0]), 
    BLOCK_CHERRY_SAPLING_PLACE(new String[0]), 
    BLOCK_CHERRY_SAPLING_STEP(new String[0]), 
    BLOCK_CHERRY_WOOD_BREAK(new String[0]), 
    BLOCK_CHERRY_WOOD_BUTTON_CLICK_OFF(new String[0]), 
    BLOCK_CHERRY_WOOD_BUTTON_CLICK_ON(new String[0]), 
    BLOCK_CHERRY_WOOD_DOOR_CLOSE(new String[0]), 
    BLOCK_CHERRY_WOOD_DOOR_OPEN(new String[0]), 
    BLOCK_CHERRY_WOOD_FALL(new String[0]), 
    BLOCK_CHERRY_WOOD_FENCE_GATE_CLOSE(new String[0]), 
    BLOCK_CHERRY_WOOD_FENCE_GATE_OPEN(new String[0]), 
    BLOCK_CHERRY_WOOD_HANGING_SIGN_BREAK(new String[0]), 
    BLOCK_CHERRY_WOOD_HANGING_SIGN_FALL(new String[0]), 
    BLOCK_CHERRY_WOOD_HANGING_SIGN_HIT(new String[0]), 
    BLOCK_CHERRY_WOOD_HANGING_SIGN_PLACE(new String[0]), 
    BLOCK_CHERRY_WOOD_HANGING_SIGN_STEP(new String[0]), 
    BLOCK_CHERRY_WOOD_HIT(new String[0]), 
    BLOCK_CHERRY_WOOD_PLACE(new String[0]), 
    BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF(new String[0]), 
    BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON(new String[0]), 
    BLOCK_CHERRY_WOOD_STEP(new String[0]), 
    BLOCK_CHERRY_WOOD_TRAPDOOR_CLOSE(new String[0]), 
    BLOCK_CHERRY_WOOD_TRAPDOOR_OPEN(new String[0]), 
    BLOCK_CHEST_CLOSE(new String[] { "CHEST_CLOSE", "ENTITY_CHEST_CLOSE" }), 
    BLOCK_CHEST_LOCKED(new String[0]), 
    BLOCK_CHEST_OPEN(new String[] { "CHEST_OPEN", "ENTITY_CHEST_OPEN" }), 
    BLOCK_CHISELED_BOOKSHELF_BREAK(new String[0]), 
    BLOCK_CHISELED_BOOKSHELF_FALL(new String[0]), 
    BLOCK_CHISELED_BOOKSHELF_HIT(new String[0]), 
    BLOCK_CHISELED_BOOKSHELF_INSERT(new String[0]), 
    BLOCK_CHISELED_BOOKSHELF_INSERT_ENCHANTED(new String[0]), 
    BLOCK_CHISELED_BOOKSHELF_PICKUP(new String[0]), 
    BLOCK_CHISELED_BOOKSHELF_PICKUP_ENCHANTED(new String[0]), 
    BLOCK_CHISELED_BOOKSHELF_PLACE(new String[0]), 
    BLOCK_CHISELED_BOOKSHELF_STEP(new String[0]), 
    BLOCK_CHORUS_FLOWER_DEATH(new String[0]), 
    BLOCK_CHORUS_FLOWER_GROW(new String[0]), 
    BLOCK_COMPARATOR_CLICK(new String[0]), 
    BLOCK_COMPOSTER_EMPTY(new String[0]), 
    BLOCK_COMPOSTER_FILL(new String[0]), 
    BLOCK_COMPOSTER_FILL_SUCCESS(new String[0]), 
    BLOCK_COMPOSTER_READY(new String[0]), 
    BLOCK_CONDUIT_ACTIVATE(new String[0]), 
    BLOCK_CONDUIT_AMBIENT(new String[0]), 
    BLOCK_CONDUIT_AMBIENT_SHORT(new String[0]), 
    BLOCK_CONDUIT_ATTACK_TARGET(new String[0]), 
    BLOCK_CONDUIT_DEACTIVATE(new String[0]), 
    BLOCK_COPPER_BREAK(new String[0]), 
    BLOCK_COPPER_BULB_BREAK(new String[0]), 
    BLOCK_COPPER_BULB_FALL(new String[0]), 
    BLOCK_COPPER_BULB_HIT(new String[0]), 
    BLOCK_COPPER_BULB_PLACE(new String[0]), 
    BLOCK_COPPER_BULB_STEP(new String[0]), 
    BLOCK_COPPER_BULB_TURN_OFF(new String[0]), 
    BLOCK_COPPER_BULB_TURN_ON(new String[0]), 
    BLOCK_COPPER_DOOR_CLOSE(new String[0]), 
    BLOCK_COPPER_DOOR_OPEN(new String[0]), 
    BLOCK_COPPER_FALL(new String[0]), 
    BLOCK_COPPER_GRATE_BREAK(new String[0]), 
    BLOCK_COPPER_GRATE_FALL(new String[0]), 
    BLOCK_COPPER_GRATE_HIT(new String[0]), 
    BLOCK_COPPER_GRATE_PLACE(new String[0]), 
    BLOCK_COPPER_GRATE_STEP(new String[0]), 
    BLOCK_COPPER_HIT(new String[0]), 
    BLOCK_COPPER_PLACE(new String[0]), 
    BLOCK_COPPER_STEP(new String[0]), 
    BLOCK_COPPER_TRAPDOOR_CLOSE(new String[0]), 
    BLOCK_COPPER_TRAPDOOR_OPEN(new String[0]), 
    BLOCK_CORAL_BLOCK_BREAK(new String[0]), 
    BLOCK_CORAL_BLOCK_FALL(new String[0]), 
    BLOCK_CORAL_BLOCK_HIT(new String[0]), 
    BLOCK_CORAL_BLOCK_PLACE(new String[0]), 
    BLOCK_CORAL_BLOCK_STEP(new String[0]), 
    BLOCK_CRAFTER_CRAFT(new String[0]), 
    BLOCK_CRAFTER_FAIL(new String[0]), 
    BLOCK_CROP_BREAK(new String[0]), 
    BLOCK_DECORATED_POT_BREAK(new String[0]), 
    BLOCK_DECORATED_POT_FALL(new String[0]), 
    BLOCK_DECORATED_POT_HIT(new String[0]), 
    BLOCK_DECORATED_POT_INSERT(new String[0]), 
    BLOCK_DECORATED_POT_INSERT_FAIL(new String[0]), 
    BLOCK_DECORATED_POT_PLACE(new String[0]), 
    BLOCK_DECORATED_POT_SHATTER(new String[0]), 
    BLOCK_DECORATED_POT_STEP(new String[0]), 
    BLOCK_DEEPSLATE_BREAK(new String[0]), 
    BLOCK_DEEPSLATE_BRICKS_BREAK(new String[0]), 
    BLOCK_DEEPSLATE_BRICKS_FALL(new String[0]), 
    BLOCK_DEEPSLATE_BRICKS_HIT(new String[0]), 
    BLOCK_DEEPSLATE_BRICKS_PLACE(new String[0]), 
    BLOCK_DEEPSLATE_BRICKS_STEP(new String[0]), 
    BLOCK_DEEPSLATE_FALL(new String[0]), 
    BLOCK_DEEPSLATE_HIT(new String[0]), 
    BLOCK_DEEPSLATE_PLACE(new String[0]), 
    BLOCK_DEEPSLATE_STEP(new String[0]), 
    BLOCK_DEEPSLATE_TILES_BREAK(new String[0]), 
    BLOCK_DEEPSLATE_TILES_FALL(new String[0]), 
    BLOCK_DEEPSLATE_TILES_HIT(new String[0]), 
    BLOCK_DEEPSLATE_TILES_PLACE(new String[0]), 
    BLOCK_DEEPSLATE_TILES_STEP(new String[0]), 
    BLOCK_DISPENSER_DISPENSE(new String[0]), 
    BLOCK_DISPENSER_FAIL(new String[0]), 
    BLOCK_DISPENSER_LAUNCH(new String[0]), 
    BLOCK_DRIPSTONE_BLOCK_BREAK(new String[0]), 
    BLOCK_DRIPSTONE_BLOCK_FALL(new String[0]), 
    BLOCK_DRIPSTONE_BLOCK_HIT(new String[0]), 
    BLOCK_DRIPSTONE_BLOCK_PLACE(new String[0]), 
    BLOCK_DRIPSTONE_BLOCK_STEP(new String[0]), 
    BLOCK_ENCHANTMENT_TABLE_USE(new String[0]), 
    BLOCK_ENDER_CHEST_CLOSE(new String[0]), 
    BLOCK_ENDER_CHEST_OPEN(new String[0]), 
    BLOCK_END_GATEWAY_SPAWN(new String[0]), 
    BLOCK_END_PORTAL_FRAME_FILL(new String[0]), 
    BLOCK_END_PORTAL_SPAWN(new String[0]), 
    BLOCK_FENCE_GATE_CLOSE(new String[0]), 
    BLOCK_FENCE_GATE_OPEN(new String[0]), 
    BLOCK_FIRE_AMBIENT(new String[] { "FIRE" }), 
    BLOCK_FIRE_EXTINGUISH(new String[] { "FIZZ" }), 
    BLOCK_FLOWERING_AZALEA_BREAK(new String[0]), 
    BLOCK_FLOWERING_AZALEA_FALL(new String[0]), 
    BLOCK_FLOWERING_AZALEA_HIT(new String[0]), 
    BLOCK_FLOWERING_AZALEA_PLACE(new String[0]), 
    BLOCK_FLOWERING_AZALEA_STEP(new String[0]), 
    BLOCK_FROGLIGHT_BREAK(new String[0]), 
    BLOCK_FROGLIGHT_FALL(new String[0]), 
    BLOCK_FROGLIGHT_HIT(new String[0]), 
    BLOCK_FROGLIGHT_PLACE(new String[0]), 
    BLOCK_FROGLIGHT_STEP(new String[0]), 
    BLOCK_FROGSPAWN_BREAK(new String[0]), 
    BLOCK_FROGSPAWN_FALL(new String[0]), 
    BLOCK_FROGSPAWN_HATCH(new String[0]), 
    BLOCK_FROGSPAWN_HIT(new String[0]), 
    BLOCK_FROGSPAWN_PLACE(new String[0]), 
    BLOCK_FROGSPAWN_STEP(new String[0]), 
    BLOCK_FUNGUS_BREAK(new String[0]), 
    BLOCK_FUNGUS_FALL(new String[0]), 
    BLOCK_FUNGUS_HIT(new String[0]), 
    BLOCK_FUNGUS_PLACE(new String[0]), 
    BLOCK_FUNGUS_STEP(new String[0]), 
    BLOCK_FURNACE_FIRE_CRACKLE(new String[0]), 
    BLOCK_GILDED_BLACKSTONE_BREAK(new String[0]), 
    BLOCK_GILDED_BLACKSTONE_FALL(new String[0]), 
    BLOCK_GILDED_BLACKSTONE_HIT(new String[0]), 
    BLOCK_GILDED_BLACKSTONE_PLACE(new String[0]), 
    BLOCK_GILDED_BLACKSTONE_STEP(new String[0]), 
    BLOCK_GLASS_BREAK(new String[] { "GLASS" }), 
    BLOCK_GLASS_FALL(new String[0]), 
    BLOCK_GLASS_HIT(new String[0]), 
    BLOCK_GLASS_PLACE(new String[0]), 
    BLOCK_GLASS_STEP(new String[0]), 
    BLOCK_GRASS_BREAK(new String[] { "DIG_GRASS" }), 
    BLOCK_GRASS_FALL(new String[0]), 
    BLOCK_GRASS_HIT(new String[0]), 
    BLOCK_GRASS_PLACE(new String[0]), 
    BLOCK_GRASS_STEP(new String[] { "STEP_GRASS" }), 
    BLOCK_GRAVEL_BREAK(new String[] { "DIG_GRAVEL" }), 
    BLOCK_GRAVEL_FALL(new String[0]), 
    BLOCK_GRAVEL_HIT(new String[0]), 
    BLOCK_GRAVEL_PLACE(new String[0]), 
    BLOCK_GRAVEL_STEP(new String[] { "STEP_GRAVEL" }), 
    BLOCK_GRINDSTONE_USE(new String[0]), 
    BLOCK_GROWING_PLANT_CROP(new String[0]), 
    BLOCK_HANGING_ROOTS_BREAK(new String[0]), 
    BLOCK_HANGING_ROOTS_FALL(new String[0]), 
    BLOCK_HANGING_ROOTS_HIT(new String[0]), 
    BLOCK_HANGING_ROOTS_PLACE(new String[0]), 
    BLOCK_HANGING_ROOTS_STEP(new String[0]), 
    BLOCK_HANGING_SIGN_BREAK(new String[0]), 
    BLOCK_HANGING_SIGN_FALL(new String[0]), 
    BLOCK_HANGING_SIGN_HIT(new String[0]), 
    BLOCK_HANGING_SIGN_PLACE(new String[0]), 
    BLOCK_HANGING_SIGN_STEP(new String[0]), 
    BLOCK_HANGING_SIGN_WAXED_INTERACT_FAIL(new String[0]), 
    BLOCK_HONEY_BLOCK_BREAK(new String[0]), 
    BLOCK_HONEY_BLOCK_FALL(new String[0]), 
    BLOCK_HONEY_BLOCK_HIT(new String[0]), 
    BLOCK_HONEY_BLOCK_PLACE(new String[0]), 
    BLOCK_HONEY_BLOCK_SLIDE(new String[0]), 
    BLOCK_HONEY_BLOCK_STEP(new String[0]), 
    BLOCK_IRON_DOOR_CLOSE(new String[0]), 
    BLOCK_IRON_DOOR_OPEN(new String[0]), 
    BLOCK_IRON_TRAPDOOR_CLOSE(new String[0]), 
    BLOCK_IRON_TRAPDOOR_OPEN(new String[0]), 
    BLOCK_LADDER_BREAK(new String[0]), 
    BLOCK_LADDER_FALL(new String[0]), 
    BLOCK_LADDER_HIT(new String[0]), 
    BLOCK_LADDER_PLACE(new String[0]), 
    BLOCK_LADDER_STEP(new String[] { "STEP_LADDER" }), 
    BLOCK_LANTERN_BREAK(new String[0]), 
    BLOCK_LANTERN_FALL(new String[0]), 
    BLOCK_LANTERN_HIT(new String[0]), 
    BLOCK_LANTERN_PLACE(new String[0]), 
    BLOCK_LANTERN_STEP(new String[0]), 
    BLOCK_LARGE_AMETHYST_BUD_BREAK(new String[0]), 
    BLOCK_LARGE_AMETHYST_BUD_PLACE(new String[0]), 
    BLOCK_LAVA_AMBIENT(new String[] { "LAVA" }), 
    BLOCK_LAVA_EXTINGUISH(new String[0]), 
    BLOCK_LAVA_POP(new String[] { "LAVA_POP" }), 
    BLOCK_LEVER_CLICK(new String[0]), 
    BLOCK_LILY_PAD_PLACE(new String[] { "BLOCK_WATERLILY_PLACE" }), 
    BLOCK_LODESTONE_BREAK(new String[0]), 
    BLOCK_LODESTONE_FALL(new String[0]), 
    BLOCK_LODESTONE_HIT(new String[0]), 
    BLOCK_LODESTONE_PLACE(new String[0]), 
    BLOCK_LODESTONE_STEP(new String[0]), 
    BLOCK_MANGROVE_ROOTS_BREAK(new String[0]), 
    BLOCK_MANGROVE_ROOTS_FALL(new String[0]), 
    BLOCK_MANGROVE_ROOTS_HIT(new String[0]), 
    BLOCK_MANGROVE_ROOTS_PLACE(new String[0]), 
    BLOCK_MANGROVE_ROOTS_STEP(new String[0]), 
    BLOCK_MEDIUM_AMETHYST_BUD_BREAK(new String[0]), 
    BLOCK_MEDIUM_AMETHYST_BUD_PLACE(new String[0]), 
    BLOCK_METAL_BREAK(new String[0]), 
    BLOCK_METAL_FALL(new String[0]), 
    BLOCK_METAL_HIT(new String[0]), 
    BLOCK_METAL_PLACE(new String[0]), 
    BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF(new String[] { "BLOCK_METAL_PRESSUREPLATE_CLICK_OFF" }), 
    BLOCK_METAL_PRESSURE_PLATE_CLICK_ON(new String[] { "BLOCK_METAL_PRESSUREPLATE_CLICK_ON" }), 
    BLOCK_METAL_STEP(new String[0]), 
    BLOCK_MOSS_BREAK(new String[0]), 
    BLOCK_MOSS_CARPET_BREAK(new String[0]), 
    BLOCK_MOSS_CARPET_FALL(new String[0]), 
    BLOCK_MOSS_CARPET_HIT(new String[0]), 
    BLOCK_MOSS_CARPET_PLACE(new String[0]), 
    BLOCK_MOSS_CARPET_STEP(new String[0]), 
    BLOCK_MOSS_FALL(new String[0]), 
    BLOCK_MOSS_HIT(new String[0]), 
    BLOCK_MOSS_PLACE(new String[0]), 
    BLOCK_MOSS_STEP(new String[0]), 
    BLOCK_MUDDY_MANGROVE_ROOTS_BREAK(new String[0]), 
    BLOCK_MUDDY_MANGROVE_ROOTS_FALL(new String[0]), 
    BLOCK_MUDDY_MANGROVE_ROOTS_HIT(new String[0]), 
    BLOCK_MUDDY_MANGROVE_ROOTS_PLACE(new String[0]), 
    BLOCK_MUDDY_MANGROVE_ROOTS_STEP(new String[0]), 
    BLOCK_MUD_BREAK(new String[0]), 
    BLOCK_MUD_BRICKS_BREAK(new String[0]), 
    BLOCK_MUD_BRICKS_FALL(new String[0]), 
    BLOCK_MUD_BRICKS_HIT(new String[0]), 
    BLOCK_MUD_BRICKS_PLACE(new String[0]), 
    BLOCK_MUD_BRICKS_STEP(new String[0]), 
    BLOCK_MUD_FALL(new String[0]), 
    BLOCK_MUD_HIT(new String[0]), 
    BLOCK_MUD_PLACE(new String[0]), 
    BLOCK_MUD_STEP(new String[0]), 
    BLOCK_NETHERITE_BLOCK_BREAK(new String[0]), 
    BLOCK_NETHERITE_BLOCK_FALL(new String[0]), 
    BLOCK_NETHERITE_BLOCK_HIT(new String[0]), 
    BLOCK_NETHERITE_BLOCK_PLACE(new String[0]), 
    BLOCK_NETHERITE_BLOCK_STEP(new String[0]), 
    BLOCK_NETHERRACK_BREAK(new String[0]), 
    BLOCK_NETHERRACK_FALL(new String[0]), 
    BLOCK_NETHERRACK_HIT(new String[0]), 
    BLOCK_NETHERRACK_PLACE(new String[0]), 
    BLOCK_NETHERRACK_STEP(new String[0]), 
    BLOCK_NETHER_BRICKS_BREAK(new String[0]), 
    BLOCK_NETHER_BRICKS_FALL(new String[0]), 
    BLOCK_NETHER_BRICKS_HIT(new String[0]), 
    BLOCK_NETHER_BRICKS_PLACE(new String[0]), 
    BLOCK_NETHER_BRICKS_STEP(new String[0]), 
    BLOCK_NETHER_GOLD_ORE_BREAK(new String[0]), 
    BLOCK_NETHER_GOLD_ORE_FALL(new String[0]), 
    BLOCK_NETHER_GOLD_ORE_HIT(new String[0]), 
    BLOCK_NETHER_GOLD_ORE_PLACE(new String[0]), 
    BLOCK_NETHER_GOLD_ORE_STEP(new String[0]), 
    BLOCK_NETHER_ORE_BREAK(new String[0]), 
    BLOCK_NETHER_ORE_FALL(new String[0]), 
    BLOCK_NETHER_ORE_HIT(new String[0]), 
    BLOCK_NETHER_ORE_PLACE(new String[0]), 
    BLOCK_NETHER_ORE_STEP(new String[0]), 
    BLOCK_NETHER_SPROUTS_BREAK(new String[0]), 
    BLOCK_NETHER_SPROUTS_FALL(new String[0]), 
    BLOCK_NETHER_SPROUTS_HIT(new String[0]), 
    BLOCK_NETHER_SPROUTS_PLACE(new String[0]), 
    BLOCK_NETHER_SPROUTS_STEP(new String[0]), 
    BLOCK_NETHER_WART_BREAK(new String[0]), 
    BLOCK_NETHER_WOOD_BREAK(new String[0]), 
    BLOCK_NETHER_WOOD_BUTTON_CLICK_OFF(new String[0]), 
    BLOCK_NETHER_WOOD_BUTTON_CLICK_ON(new String[0]), 
    BLOCK_NETHER_WOOD_DOOR_CLOSE(new String[0]), 
    BLOCK_NETHER_WOOD_DOOR_OPEN(new String[0]), 
    BLOCK_NETHER_WOOD_FALL(new String[0]), 
    BLOCK_NETHER_WOOD_FENCE_GATE_CLOSE(new String[0]), 
    BLOCK_NETHER_WOOD_FENCE_GATE_OPEN(new String[0]), 
    BLOCK_NETHER_WOOD_HANGING_SIGN_BREAK(new String[0]), 
    BLOCK_NETHER_WOOD_HANGING_SIGN_FALL(new String[0]), 
    BLOCK_NETHER_WOOD_HANGING_SIGN_HIT(new String[0]), 
    BLOCK_NETHER_WOOD_HANGING_SIGN_PLACE(new String[0]), 
    BLOCK_NETHER_WOOD_HANGING_SIGN_STEP(new String[0]), 
    BLOCK_NETHER_WOOD_HIT(new String[0]), 
    BLOCK_NETHER_WOOD_PLACE(new String[0]), 
    BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_OFF(new String[0]), 
    BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_ON(new String[0]), 
    BLOCK_NETHER_WOOD_STEP(new String[0]), 
    BLOCK_NETHER_WOOD_TRAPDOOR_CLOSE(new String[0]), 
    BLOCK_NETHER_WOOD_TRAPDOOR_OPEN(new String[0]), 
    BLOCK_NOTE_BLOCK_BANJO(new String[0]), 
    BLOCK_NOTE_BLOCK_BASEDRUM(new String[] { "NOTE_BASS_DRUM", "BLOCK_NOTE_BASEDRUM" }), 
    BLOCK_NOTE_BLOCK_BASS(new String[] { "NOTE_BASS", "BLOCK_NOTE_BASS" }), 
    BLOCK_NOTE_BLOCK_BELL(new String[] { "BLOCK_NOTE_BELL" }), 
    BLOCK_NOTE_BLOCK_BIT(new String[0]), 
    BLOCK_NOTE_BLOCK_CHIME(new String[] { "BLOCK_NOTE_CHIME" }), 
    BLOCK_NOTE_BLOCK_COW_BELL(new String[0]), 
    BLOCK_NOTE_BLOCK_DIDGERIDOO(new String[0]), 
    BLOCK_NOTE_BLOCK_FLUTE(new String[] { "BLOCK_NOTE_FLUTE" }), 
    BLOCK_NOTE_BLOCK_GUITAR(new String[] { "NOTE_BASS_GUITAR", "BLOCK_NOTE_GUITAR" }), 
    BLOCK_NOTE_BLOCK_HARP(new String[] { "NOTE_PIANO", "BLOCK_NOTE_HARP" }), 
    BLOCK_NOTE_BLOCK_HAT(new String[] { "NOTE_STICKS", "BLOCK_NOTE_HAT" }), 
    BLOCK_NOTE_BLOCK_IMITATE_CREEPER(new String[0]), 
    BLOCK_NOTE_BLOCK_IMITATE_ENDER_DRAGON(new String[0]), 
    BLOCK_NOTE_BLOCK_IMITATE_PIGLIN(new String[0]), 
    BLOCK_NOTE_BLOCK_IMITATE_SKELETON(new String[0]), 
    BLOCK_NOTE_BLOCK_IMITATE_WITHER_SKELETON(new String[0]), 
    BLOCK_NOTE_BLOCK_IMITATE_ZOMBIE(new String[0]), 
    BLOCK_NOTE_BLOCK_IRON_XYLOPHONE(new String[0]), 
    BLOCK_NOTE_BLOCK_PLING(new String[] { "NOTE_PLING", "BLOCK_NOTE_PLING" }), 
    BLOCK_NOTE_BLOCK_SNARE(new String[] { "NOTE_SNARE_DRUM", "BLOCK_NOTE_SNARE" }), 
    BLOCK_NOTE_BLOCK_XYLOPHONE(new String[] { "BLOCK_NOTE_XYLOPHONE" }), 
    BLOCK_NYLIUM_BREAK(new String[0]), 
    BLOCK_NYLIUM_FALL(new String[0]), 
    BLOCK_NYLIUM_HIT(new String[0]), 
    BLOCK_NYLIUM_PLACE(new String[0]), 
    BLOCK_NYLIUM_STEP(new String[0]), 
    BLOCK_PACKED_MUD_BREAK(new String[0]), 
    BLOCK_PACKED_MUD_FALL(new String[0]), 
    BLOCK_PACKED_MUD_HIT(new String[0]), 
    BLOCK_PACKED_MUD_PLACE(new String[0]), 
    BLOCK_PACKED_MUD_STEP(new String[0]), 
    BLOCK_PINK_PETALS_BREAK(new String[0]), 
    BLOCK_PINK_PETALS_FALL(new String[0]), 
    BLOCK_PINK_PETALS_HIT(new String[0]), 
    BLOCK_PINK_PETALS_PLACE(new String[0]), 
    BLOCK_PINK_PETALS_STEP(new String[0]), 
    BLOCK_PISTON_CONTRACT(new String[] { "PISTON_RETRACT" }), 
    BLOCK_PISTON_EXTEND(new String[] { "PISTON_EXTEND" }), 
    BLOCK_POINTED_DRIPSTONE_BREAK(new String[0]), 
    BLOCK_POINTED_DRIPSTONE_DRIP_LAVA(new String[0]), 
    BLOCK_POINTED_DRIPSTONE_DRIP_LAVA_INTO_CAULDRON(new String[0]), 
    BLOCK_POINTED_DRIPSTONE_DRIP_WATER(new String[0]), 
    BLOCK_POINTED_DRIPSTONE_DRIP_WATER_INTO_CAULDRON(new String[0]), 
    BLOCK_POINTED_DRIPSTONE_FALL(new String[0]), 
    BLOCK_POINTED_DRIPSTONE_HIT(new String[0]), 
    BLOCK_POINTED_DRIPSTONE_LAND(new String[0]), 
    BLOCK_POINTED_DRIPSTONE_PLACE(new String[0]), 
    BLOCK_POINTED_DRIPSTONE_STEP(new String[0]), 
    BLOCK_POLISHED_DEEPSLATE_BREAK(new String[0]), 
    BLOCK_POLISHED_DEEPSLATE_FALL(new String[0]), 
    BLOCK_POLISHED_DEEPSLATE_HIT(new String[0]), 
    BLOCK_POLISHED_DEEPSLATE_PLACE(new String[0]), 
    BLOCK_POLISHED_DEEPSLATE_STEP(new String[0]), 
    BLOCK_POLISHED_TUFF_BREAK(new String[0]), 
    BLOCK_POLISHED_TUFF_FALL(new String[0]), 
    BLOCK_POLISHED_TUFF_HIT(new String[0]), 
    BLOCK_POLISHED_TUFF_PLACE(new String[0]), 
    BLOCK_POLISHED_TUFF_STEP(new String[0]), 
    BLOCK_PORTAL_AMBIENT(new String[] { "PORTAL" }), 
    BLOCK_PORTAL_TRAVEL(new String[] { "PORTAL_TRAVEL" }), 
    BLOCK_PORTAL_TRIGGER(new String[] { "PORTAL_TRIGGER" }), 
    BLOCK_POWDER_SNOW_BREAK(new String[0]), 
    BLOCK_POWDER_SNOW_FALL(new String[0]), 
    BLOCK_POWDER_SNOW_HIT(new String[0]), 
    BLOCK_POWDER_SNOW_PLACE(new String[0]), 
    BLOCK_POWDER_SNOW_STEP(new String[0]), 
    BLOCK_PUMPKIN_CARVE(new String[0]), 
    BLOCK_REDSTONE_TORCH_BURNOUT(new String[0]), 
    BLOCK_RESPAWN_ANCHOR_AMBIENT(new String[0]), 
    BLOCK_RESPAWN_ANCHOR_CHARGE(new String[0]), 
    BLOCK_RESPAWN_ANCHOR_DEPLETE(new String[0]), 
    BLOCK_RESPAWN_ANCHOR_SET_SPAWN(new String[0]), 
    BLOCK_ROOTED_DIRT_BREAK(new String[0]), 
    BLOCK_ROOTED_DIRT_FALL(new String[0]), 
    BLOCK_ROOTED_DIRT_HIT(new String[0]), 
    BLOCK_ROOTED_DIRT_PLACE(new String[0]), 
    BLOCK_ROOTED_DIRT_STEP(new String[0]), 
    BLOCK_ROOTS_BREAK(new String[0]), 
    BLOCK_ROOTS_FALL(new String[0]), 
    BLOCK_ROOTS_HIT(new String[0]), 
    BLOCK_ROOTS_PLACE(new String[0]), 
    BLOCK_ROOTS_STEP(new String[0]), 
    BLOCK_SAND_BREAK(new String[] { "DIG_SAND" }), 
    BLOCK_SAND_FALL(new String[0]), 
    BLOCK_SAND_HIT(new String[0]), 
    BLOCK_SAND_PLACE(new String[0]), 
    BLOCK_SAND_STEP(new String[] { "STEP_SAND" }), 
    BLOCK_SCAFFOLDING_BREAK(new String[0]), 
    BLOCK_SCAFFOLDING_FALL(new String[0]), 
    BLOCK_SCAFFOLDING_HIT(new String[0]), 
    BLOCK_SCAFFOLDING_PLACE(new String[0]), 
    BLOCK_SCAFFOLDING_STEP(new String[0]), 
    BLOCK_SCULK_BREAK(new String[0]), 
    BLOCK_SCULK_CATALYST_BLOOM(new String[0]), 
    BLOCK_SCULK_CATALYST_BREAK(new String[0]), 
    BLOCK_SCULK_CATALYST_FALL(new String[0]), 
    BLOCK_SCULK_CATALYST_HIT(new String[0]), 
    BLOCK_SCULK_CATALYST_PLACE(new String[0]), 
    BLOCK_SCULK_CATALYST_STEP(new String[0]), 
    BLOCK_SCULK_CHARGE(new String[0]), 
    BLOCK_SCULK_FALL(new String[0]), 
    BLOCK_SCULK_HIT(new String[0]), 
    BLOCK_SCULK_PLACE(new String[0]), 
    BLOCK_SCULK_SENSOR_BREAK(new String[0]), 
    BLOCK_SCULK_SENSOR_CLICKING(new String[0]), 
    BLOCK_SCULK_SENSOR_CLICKING_STOP(new String[0]), 
    BLOCK_SCULK_SENSOR_FALL(new String[0]), 
    BLOCK_SCULK_SENSOR_HIT(new String[0]), 
    BLOCK_SCULK_SENSOR_PLACE(new String[0]), 
    BLOCK_SCULK_SENSOR_STEP(new String[0]), 
    BLOCK_SCULK_SHRIEKER_BREAK(new String[0]), 
    BLOCK_SCULK_SHRIEKER_FALL(new String[0]), 
    BLOCK_SCULK_SHRIEKER_HIT(new String[0]), 
    BLOCK_SCULK_SHRIEKER_PLACE(new String[0]), 
    BLOCK_SCULK_SHRIEKER_SHRIEK(new String[0]), 
    BLOCK_SCULK_SHRIEKER_STEP(new String[0]), 
    BLOCK_SCULK_SPREAD(new String[0]), 
    BLOCK_SCULK_STEP(new String[0]), 
    BLOCK_SCULK_VEIN_BREAK(new String[0]), 
    BLOCK_SCULK_VEIN_FALL(new String[0]), 
    BLOCK_SCULK_VEIN_HIT(new String[0]), 
    BLOCK_SCULK_VEIN_PLACE(new String[0]), 
    BLOCK_SCULK_VEIN_STEP(new String[0]), 
    BLOCK_SHROOMLIGHT_BREAK(new String[0]), 
    BLOCK_SHROOMLIGHT_FALL(new String[0]), 
    BLOCK_SHROOMLIGHT_HIT(new String[0]), 
    BLOCK_SHROOMLIGHT_PLACE(new String[0]), 
    BLOCK_SHROOMLIGHT_STEP(new String[0]), 
    BLOCK_SHULKER_BOX_CLOSE(new String[0]), 
    BLOCK_SHULKER_BOX_OPEN(new String[0]), 
    BLOCK_SIGN_WAXED_INTERACT_FAIL(new String[0]), 
    BLOCK_SLIME_BLOCK_BREAK(new String[] { "BLOCK_SLIME_BREAK" }), 
    BLOCK_SLIME_BLOCK_FALL(new String[] { "BLOCK_SLIME_FALL" }), 
    BLOCK_SLIME_BLOCK_HIT(new String[] { "BLOCK_SLIME_HIT" }), 
    BLOCK_SLIME_BLOCK_PLACE(new String[] { "BLOCK_SLIME_PLACE" }), 
    BLOCK_SLIME_BLOCK_STEP(new String[] { "BLOCK_SLIME_STEP" }), 
    BLOCK_SMALL_AMETHYST_BUD_BREAK(new String[0]), 
    BLOCK_SMALL_AMETHYST_BUD_PLACE(new String[0]), 
    BLOCK_SMALL_DRIPLEAF_BREAK(new String[0]), 
    BLOCK_SMALL_DRIPLEAF_FALL(new String[0]), 
    BLOCK_SMALL_DRIPLEAF_HIT(new String[0]), 
    BLOCK_SMALL_DRIPLEAF_PLACE(new String[0]), 
    BLOCK_SMALL_DRIPLEAF_STEP(new String[0]), 
    BLOCK_SMITHING_TABLE_USE(new String[0]), 
    BLOCK_SMOKER_SMOKE(new String[0]), 
    BLOCK_SNIFFER_EGG_CRACK(new String[0]), 
    BLOCK_SNIFFER_EGG_HATCH(new String[0]), 
    BLOCK_SNIFFER_EGG_PLOP(new String[0]), 
    BLOCK_SNOW_BREAK(new String[] { "DIG_SNOW" }), 
    BLOCK_SNOW_FALL(new String[0]), 
    BLOCK_SNOW_HIT(new String[0]), 
    BLOCK_SNOW_PLACE(new String[0]), 
    BLOCK_SNOW_STEP(new String[] { "STEP_SNOW" }), 
    BLOCK_SOUL_SAND_BREAK(new String[0]), 
    BLOCK_SOUL_SAND_FALL(new String[0]), 
    BLOCK_SOUL_SAND_HIT(new String[0]), 
    BLOCK_SOUL_SAND_PLACE(new String[0]), 
    BLOCK_SOUL_SAND_STEP(new String[0]), 
    BLOCK_SOUL_SOIL_BREAK(new String[0]), 
    BLOCK_SOUL_SOIL_FALL(new String[0]), 
    BLOCK_SOUL_SOIL_HIT(new String[0]), 
    BLOCK_SOUL_SOIL_PLACE(new String[0]), 
    BLOCK_SOUL_SOIL_STEP(new String[0]), 
    BLOCK_SPONGE_ABSORB(new String[0]), 
    BLOCK_SPONGE_BREAK(new String[0]), 
    BLOCK_SPONGE_FALL(new String[0]), 
    BLOCK_SPONGE_HIT(new String[0]), 
    BLOCK_SPONGE_PLACE(new String[0]), 
    BLOCK_SPONGE_STEP(new String[0]), 
    BLOCK_SPORE_BLOSSOM_BREAK(new String[0]), 
    BLOCK_SPORE_BLOSSOM_FALL(new String[0]), 
    BLOCK_SPORE_BLOSSOM_HIT(new String[0]), 
    BLOCK_SPORE_BLOSSOM_PLACE(new String[0]), 
    BLOCK_SPORE_BLOSSOM_STEP(new String[0]), 
    BLOCK_STEM_BREAK(new String[0]), 
    BLOCK_STEM_FALL(new String[0]), 
    BLOCK_STEM_HIT(new String[0]), 
    BLOCK_STEM_PLACE(new String[0]), 
    BLOCK_STEM_STEP(new String[0]), 
    BLOCK_STONE_BREAK(new String[] { "DIG_STONE" }), 
    BLOCK_STONE_BUTTON_CLICK_OFF(new String[0]), 
    BLOCK_STONE_BUTTON_CLICK_ON(new String[0]), 
    BLOCK_STONE_FALL(new String[0]), 
    BLOCK_STONE_HIT(new String[0]), 
    BLOCK_STONE_PLACE(new String[0]), 
    BLOCK_STONE_PRESSURE_PLATE_CLICK_OFF(new String[] { "BLOCK_STONE_PRESSUREPLATE_CLICK_OFF" }), 
    BLOCK_STONE_PRESSURE_PLATE_CLICK_ON(new String[] { "BLOCK_STONE_PRESSUREPLATE_CLICK_ON" }), 
    BLOCK_STONE_STEP(new String[] { "STEP_STONE" }), 
    BLOCK_SUSPICIOUS_GRAVEL_BREAK(new String[0]), 
    BLOCK_SUSPICIOUS_GRAVEL_FALL(new String[0]), 
    BLOCK_SUSPICIOUS_GRAVEL_HIT(new String[0]), 
    BLOCK_SUSPICIOUS_GRAVEL_PLACE(new String[0]), 
    BLOCK_SUSPICIOUS_GRAVEL_STEP(new String[0]), 
    BLOCK_SUSPICIOUS_SAND_BREAK(new String[0]), 
    BLOCK_SUSPICIOUS_SAND_FALL(new String[0]), 
    BLOCK_SUSPICIOUS_SAND_HIT(new String[0]), 
    BLOCK_SUSPICIOUS_SAND_PLACE(new String[0]), 
    BLOCK_SUSPICIOUS_SAND_STEP(new String[0]), 
    BLOCK_SWEET_BERRY_BUSH_BREAK(new String[0]), 
    BLOCK_SWEET_BERRY_BUSH_PICK_BERRIES(new String[] { "ITEM_SWEET_BERRIES_PICK_FROM_BUSH" }), 
    BLOCK_SWEET_BERRY_BUSH_PLACE(new String[0]), 
    BLOCK_TRIAL_SPAWNER_AMBIENT(new String[0]), 
    BLOCK_TRIAL_SPAWNER_BREAK(new String[0]), 
    BLOCK_TRIAL_SPAWNER_CLOSE_SHUTTER(new String[0]), 
    BLOCK_TRIAL_SPAWNER_DETECT_PLAYER(new String[0]), 
    BLOCK_TRIAL_SPAWNER_EJECT_ITEM(new String[0]), 
    BLOCK_TRIAL_SPAWNER_FALL(new String[0]), 
    BLOCK_TRIAL_SPAWNER_HIT(new String[0]), 
    BLOCK_TRIAL_SPAWNER_OPEN_SHUTTER(new String[0]), 
    BLOCK_TRIAL_SPAWNER_PLACE(new String[0]), 
    BLOCK_TRIAL_SPAWNER_SPAWN_MOB(new String[0]), 
    BLOCK_TRIAL_SPAWNER_STEP(new String[0]), 
    BLOCK_TRIPWIRE_ATTACH(new String[0]), 
    BLOCK_TRIPWIRE_CLICK_OFF(new String[0]), 
    BLOCK_TRIPWIRE_CLICK_ON(new String[0]), 
    BLOCK_TRIPWIRE_DETACH(new String[0]), 
    BLOCK_TUFF_BREAK(new String[0]), 
    BLOCK_TUFF_BRICKS_BREAK(new String[0]), 
    BLOCK_TUFF_BRICKS_FALL(new String[0]), 
    BLOCK_TUFF_BRICKS_HIT(new String[0]), 
    BLOCK_TUFF_BRICKS_PLACE(new String[0]), 
    BLOCK_TUFF_BRICKS_STEP(new String[0]), 
    BLOCK_TUFF_FALL(new String[0]), 
    BLOCK_TUFF_HIT(new String[0]), 
    BLOCK_TUFF_PLACE(new String[0]), 
    BLOCK_TUFF_STEP(new String[0]), 
    BLOCK_VINE_BREAK(new String[0]), 
    BLOCK_VINE_FALL(new String[0]), 
    BLOCK_VINE_HIT(new String[0]), 
    BLOCK_VINE_PLACE(new String[0]), 
    BLOCK_VINE_STEP(new String[0]), 
    BLOCK_WART_BLOCK_BREAK(new String[0]), 
    BLOCK_WART_BLOCK_FALL(new String[0]), 
    BLOCK_WART_BLOCK_HIT(new String[0]), 
    BLOCK_WART_BLOCK_PLACE(new String[0]), 
    BLOCK_WART_BLOCK_STEP(new String[0]), 
    BLOCK_WATER_AMBIENT(new String[] { "WATER" }), 
    BLOCK_WEEPING_VINES_BREAK(new String[0]), 
    BLOCK_WEEPING_VINES_FALL(new String[0]), 
    BLOCK_WEEPING_VINES_HIT(new String[0]), 
    BLOCK_WEEPING_VINES_PLACE(new String[0]), 
    BLOCK_WEEPING_VINES_STEP(new String[0]), 
    BLOCK_WET_GRASS_BREAK(new String[0]), 
    BLOCK_WET_GRASS_FALL(new String[0]), 
    BLOCK_WET_GRASS_HIT(new String[0]), 
    BLOCK_WET_GRASS_PLACE(new String[] { "BLOCK_WET_GRASS_HIT" }), 
    BLOCK_WET_GRASS_STEP(new String[] { "BLOCK_WET_GRASS_HIT" }), 
    BLOCK_WET_SPONGE_BREAK(new String[0]), 
    BLOCK_WET_SPONGE_FALL(new String[0]), 
    BLOCK_WET_SPONGE_HIT(new String[0]), 
    BLOCK_WET_SPONGE_PLACE(new String[0]), 
    BLOCK_WET_SPONGE_STEP(new String[0]), 
    BLOCK_WOODEN_BUTTON_CLICK_OFF(new String[] { "WOOD_CLICK", "BLOCK_WOOD_BUTTON_CLICK_OFF" }), 
    BLOCK_WOODEN_BUTTON_CLICK_ON(new String[] { "WOOD_CLICK", "BLOCK_WOOD_BUTTON_CLICK_ON" }), 
    BLOCK_WOODEN_DOOR_CLOSE(new String[] { "DOOR_CLOSE" }), 
    BLOCK_WOODEN_DOOR_OPEN(new String[] { "DOOR_OPEN" }), 
    BLOCK_WOODEN_PRESSURE_PLATE_CLICK_OFF(new String[] { "BLOCK_WOOD_PRESSUREPLATE_CLICK_OFF" }), 
    BLOCK_WOODEN_PRESSURE_PLATE_CLICK_ON(new String[] { "BLOCK_WOOD_PRESSUREPLATE_CLICK_ON" }), 
    BLOCK_WOODEN_TRAPDOOR_CLOSE(new String[0]), 
    BLOCK_WOODEN_TRAPDOOR_OPEN(new String[0]), 
    BLOCK_WOOD_BREAK(new String[] { "DIG_WOOD" }), 
    BLOCK_WOOD_FALL(new String[0]), 
    BLOCK_WOOD_HIT(new String[0]), 
    BLOCK_WOOD_PLACE(new String[0]), 
    BLOCK_WOOD_STEP(new String[] { "STEP_WOOD" }), 
    BLOCK_WOOL_BREAK(new String[] { "DIG_WOOL", "BLOCK_CLOTH_BREAK" }), 
    BLOCK_WOOL_FALL(new String[0]), 
    BLOCK_WOOL_HIT(new String[] { "BLOCK_WOOL_FALL" }), 
    BLOCK_WOOL_PLACE(new String[] { "BLOCK_WOOL_FALL" }), 
    BLOCK_WOOL_STEP(new String[] { "STEP_WOOL", "BLOCK_CLOTH_STEP" }), 
    ENCHANT_THORNS_HIT(new String[0]), 
    ENTITY_ALLAY_AMBIENT_WITHOUT_ITEM(new String[0]), 
    ENTITY_ALLAY_AMBIENT_WITH_ITEM(new String[0]), 
    ENTITY_ALLAY_DEATH(new String[0]), 
    ENTITY_ALLAY_HURT(new String[0]), 
    ENTITY_ALLAY_ITEM_GIVEN(new String[0]), 
    ENTITY_ALLAY_ITEM_TAKEN(new String[0]), 
    ENTITY_ALLAY_ITEM_THROWN(new String[0]), 
    ENTITY_ARMOR_STAND_BREAK(new String[] { "ENTITY_ARMORSTAND_BREAK" }), 
    ENTITY_ARMOR_STAND_FALL(new String[] { "ENTITY_ARMORSTAND_FALL" }), 
    ENTITY_ARMOR_STAND_HIT(new String[] { "ENTITY_ARMORSTAND_HIT" }), 
    ENTITY_ARMOR_STAND_PLACE(new String[] { "ENTITY_ARMORSTAND_PLACE" }), 
    ENTITY_ARROW_HIT(new String[] { "ARROW_HIT" }), 
    ENTITY_ARROW_HIT_PLAYER(new String[] { "SUCCESSFUL_HIT" }), 
    ENTITY_ARROW_SHOOT(new String[] { "SHOOT_ARROW" }), 
    ENTITY_AXOLOTL_ATTACK(new String[0]), 
    ENTITY_AXOLOTL_DEATH(new String[0]), 
    ENTITY_AXOLOTL_HURT(new String[0]), 
    ENTITY_AXOLOTL_IDLE_AIR(new String[0]), 
    ENTITY_AXOLOTL_IDLE_WATER(new String[0]), 
    ENTITY_AXOLOTL_SPLASH(new String[0]), 
    ENTITY_AXOLOTL_SWIM(new String[0]), 
    ENTITY_BAT_AMBIENT(new String[] { "BAT_IDLE" }), 
    ENTITY_BAT_DEATH(new String[] { "BAT_DEATH" }), 
    ENTITY_BAT_HURT(new String[] { "BAT_HURT" }), 
    ENTITY_BAT_LOOP(new String[] { "BAT_LOOP" }), 
    ENTITY_BAT_TAKEOFF(new String[] { "BAT_TAKEOFF" }), 
    ENTITY_BEE_DEATH(new String[0]), 
    ENTITY_BEE_HURT(new String[0]), 
    ENTITY_BEE_LOOP(new String[0]), 
    ENTITY_BEE_LOOP_AGGRESSIVE(new String[0]), 
    ENTITY_BEE_POLLINATE(new String[0]), 
    ENTITY_BEE_STING(new String[0]), 
    ENTITY_BLAZE_AMBIENT(new String[] { "BLAZE_BREATH" }), 
    ENTITY_BLAZE_BURN(new String[0]), 
    ENTITY_BLAZE_DEATH(new String[] { "BLAZE_DEATH" }), 
    ENTITY_BLAZE_HURT(new String[] { "BLAZE_HIT" }), 
    ENTITY_BLAZE_SHOOT(new String[0]), 
    ENTITY_BOAT_PADDLE_LAND(new String[0]), 
    ENTITY_BOAT_PADDLE_WATER(new String[0]), 
    ENTITY_BREEZE_DEATH(new String[0]), 
    ENTITY_BREEZE_HURT(new String[0]), 
    ENTITY_BREEZE_IDLE_AIR(new String[0]), 
    ENTITY_BREEZE_IDLE_GROUND(new String[0]), 
    ENTITY_BREEZE_INHALE(new String[0]), 
    ENTITY_BREEZE_JUMP(new String[0]), 
    ENTITY_BREEZE_LAND(new String[0]), 
    ENTITY_BREEZE_SHOOT(new String[0]), 
    ENTITY_BREEZE_SLIDE(new String[0]), 
    ENTITY_CAMEL_AMBIENT(new String[0]), 
    ENTITY_CAMEL_DASH(new String[0]), 
    ENTITY_CAMEL_DASH_READY(new String[0]), 
    ENTITY_CAMEL_DEATH(new String[0]), 
    ENTITY_CAMEL_EAT(new String[0]), 
    ENTITY_CAMEL_HURT(new String[0]), 
    ENTITY_CAMEL_SADDLE(new String[0]), 
    ENTITY_CAMEL_SIT(new String[0]), 
    ENTITY_CAMEL_STAND(new String[0]), 
    ENTITY_CAMEL_STEP(new String[0]), 
    ENTITY_CAMEL_STEP_SAND(new String[0]), 
    ENTITY_CAT_AMBIENT(new String[] { "CAT_MEOW" }), 
    ENTITY_CAT_BEG_FOR_FOOD(new String[0]), 
    ENTITY_CAT_DEATH(new String[0]), 
    ENTITY_CAT_EAT(new String[0]), 
    ENTITY_CAT_HISS(new String[] { "CAT_HISS" }), 
    ENTITY_CAT_HURT(new String[] { "CAT_HIT" }), 
    ENTITY_CAT_PURR(new String[] { "CAT_PURR" }), 
    ENTITY_CAT_PURREOW(new String[] { "CAT_PURREOW" }), 
    ENTITY_CAT_STRAY_AMBIENT(new String[0]), 
    ENTITY_CHICKEN_AMBIENT(new String[] { "CHICKEN_IDLE" }), 
    ENTITY_CHICKEN_DEATH(new String[0]), 
    ENTITY_CHICKEN_EGG(new String[] { "CHICKEN_EGG_POP" }), 
    ENTITY_CHICKEN_HURT(new String[] { "CHICKEN_HURT" }), 
    ENTITY_CHICKEN_STEP(new String[] { "CHICKEN_WALK" }), 
    ENTITY_COD_AMBIENT(new String[0]), 
    ENTITY_COD_DEATH(new String[0]), 
    ENTITY_COD_FLOP(new String[0]), 
    ENTITY_COD_HURT(new String[0]), 
    ENTITY_COW_AMBIENT(new String[] { "COW_IDLE" }), 
    ENTITY_COW_DEATH(new String[0]), 
    ENTITY_COW_HURT(new String[] { "COW_HURT" }), 
    ENTITY_COW_MILK(new String[0]), 
    ENTITY_COW_STEP(new String[] { "COW_WALK" }), 
    ENTITY_CREEPER_DEATH(new String[] { "CREEPER_DEATH" }), 
    ENTITY_CREEPER_HURT(new String[0]), 
    ENTITY_CREEPER_PRIMED(new String[] { "CREEPER_HISS" }), 
    ENTITY_DOLPHIN_AMBIENT(new String[0]), 
    ENTITY_DOLPHIN_AMBIENT_WATER(new String[0]), 
    ENTITY_DOLPHIN_ATTACK(new String[0]), 
    ENTITY_DOLPHIN_DEATH(new String[0]), 
    ENTITY_DOLPHIN_EAT(new String[0]), 
    ENTITY_DOLPHIN_HURT(new String[0]), 
    ENTITY_DOLPHIN_JUMP(new String[0]), 
    ENTITY_DOLPHIN_PLAY(new String[0]), 
    ENTITY_DOLPHIN_SPLASH(new String[0]), 
    ENTITY_DOLPHIN_SWIM(new String[0]), 
    ENTITY_DONKEY_AMBIENT(new String[] { "DONKEY_IDLE" }), 
    ENTITY_DONKEY_ANGRY(new String[] { "DONKEY_ANGRY" }), 
    ENTITY_DONKEY_CHEST(new String[0]), 
    ENTITY_DONKEY_DEATH(new String[] { "DONKEY_DEATH" }), 
    ENTITY_DONKEY_EAT(new String[0]), 
    ENTITY_DONKEY_HURT(new String[] { "DONKEY_HIT" }), 
    ENTITY_DRAGON_FIREBALL_EXPLODE(new String[] { "ENTITY_ENDERDRAGON_FIREBALL_EXPLODE" }), 
    ENTITY_DROWNED_AMBIENT(new String[0]), 
    ENTITY_DROWNED_AMBIENT_WATER(new String[0]), 
    ENTITY_DROWNED_DEATH(new String[0]), 
    ENTITY_DROWNED_DEATH_WATER(new String[0]), 
    ENTITY_DROWNED_HURT(new String[0]), 
    ENTITY_DROWNED_HURT_WATER(new String[0]), 
    ENTITY_DROWNED_SHOOT(new String[0]), 
    ENTITY_DROWNED_STEP(new String[0]), 
    ENTITY_DROWNED_SWIM(new String[0]), 
    ENTITY_EGG_THROW(new String[0]), 
    ENTITY_ELDER_GUARDIAN_AMBIENT(new String[0]), 
    ENTITY_ELDER_GUARDIAN_AMBIENT_LAND(new String[0]), 
    ENTITY_ELDER_GUARDIAN_CURSE(new String[0]), 
    ENTITY_ELDER_GUARDIAN_DEATH(new String[0]), 
    ENTITY_ELDER_GUARDIAN_DEATH_LAND(new String[0]), 
    ENTITY_ELDER_GUARDIAN_FLOP(new String[0]), 
    ENTITY_ELDER_GUARDIAN_HURT(new String[0]), 
    ENTITY_ELDER_GUARDIAN_HURT_LAND(new String[0]), 
    ENTITY_ENDERMAN_AMBIENT(new String[] { "ENDERMAN_IDLE", "ENTITY_ENDERMEN_AMBIENT" }), 
    ENTITY_ENDERMAN_DEATH(new String[] { "ENDERMAN_DEATH", "ENTITY_ENDERMEN_DEATH" }), 
    ENTITY_ENDERMAN_HURT(new String[] { "ENDERMAN_HIT", "ENTITY_ENDERMEN_HURT" }), 
    ENTITY_ENDERMAN_SCREAM(new String[] { "ENDERMAN_SCREAM", "ENTITY_ENDERMEN_SCREAM" }), 
    ENTITY_ENDERMAN_STARE(new String[] { "ENDERMAN_STARE", "ENTITY_ENDERMEN_STARE" }), 
    ENTITY_ENDERMAN_TELEPORT(new String[] { "ENDERMAN_TELEPORT", "ENTITY_ENDERMEN_TELEPORT" }), 
    ENTITY_ENDERMITE_AMBIENT(new String[0]), 
    ENTITY_ENDERMITE_DEATH(new String[0]), 
    ENTITY_ENDERMITE_HURT(new String[0]), 
    ENTITY_ENDERMITE_STEP(new String[0]), 
    ENTITY_ENDER_DRAGON_AMBIENT(new String[] { "ENDERDRAGON_WINGS", "ENTITY_ENDERDRAGON_AMBIENT" }), 
    ENTITY_ENDER_DRAGON_DEATH(new String[] { "ENDERDRAGON_DEATH", "ENTITY_ENDERDRAGON_DEATH" }), 
    ENTITY_ENDER_DRAGON_FLAP(new String[] { "ENDERDRAGON_WINGS", "ENTITY_ENDERDRAGON_FLAP" }), 
    ENTITY_ENDER_DRAGON_GROWL(new String[] { "ENDERDRAGON_GROWL", "ENTITY_ENDERDRAGON_GROWL" }), 
    ENTITY_ENDER_DRAGON_HURT(new String[] { "ENDERDRAGON_HIT", "ENTITY_ENDERDRAGON_HURT" }), 
    ENTITY_ENDER_DRAGON_SHOOT(new String[] { "ENTITY_ENDERDRAGON_SHOOT" }), 
    ENTITY_ENDER_EYE_DEATH(new String[0]), 
    ENTITY_ENDER_EYE_LAUNCH(new String[] { "ENTITY_ENDER_EYE_DEATH", "ENTITY_ENDEREYE_DEATH" }), 
    ENTITY_ENDER_PEARL_THROW(new String[] { "ENTITY_ENDERPEARL_THROW" }), 
    ENTITY_EVOKER_AMBIENT(new String[] { "ENTITY_EVOCATION_ILLAGER_AMBIENT" }), 
    ENTITY_EVOKER_CAST_SPELL(new String[] { "ENTITY_EVOCATION_ILLAGER_CAST_SPELL" }), 
    ENTITY_EVOKER_CELEBRATE(new String[0]), 
    ENTITY_EVOKER_DEATH(new String[] { "ENTITY_EVOCATION_ILLAGER_DEATH" }), 
    ENTITY_EVOKER_FANGS_ATTACK(new String[] { "ENTITY_EVOCATION_FANGS_ATTACK" }), 
    ENTITY_EVOKER_HURT(new String[] { "ENTITY_EVOCATION_ILLAGER_HURT" }), 
    ENTITY_EVOKER_PREPARE_ATTACK(new String[] { "ENTITY_EVOCATION_ILLAGER_PREPARE_ATTACK" }), 
    ENTITY_EVOKER_PREPARE_SUMMON(new String[] { "ENTITY_EVOCATION_ILLAGER_PREPARE_SUMMON" }), 
    ENTITY_EVOKER_PREPARE_WOLOLO(new String[] { "ENTITY_EVOCATION_ILLAGER_PREPARE_WOLOLO" }), 
    ENTITY_EXPERIENCE_BOTTLE_THROW(new String[0]), 
    ENTITY_EXPERIENCE_ORB_PICKUP(new String[] { "ORB_PICKUP" }), 
    ENTITY_FIREWORK_ROCKET_BLAST(new String[] { "FIREWORK_BLAST", "ENTITY_FIREWORK_BLAST" }), 
    ENTITY_FIREWORK_ROCKET_BLAST_FAR(new String[] { "FIREWORK_BLAST2", "ENTITY_FIREWORK_BLAST_FAR" }), 
    ENTITY_FIREWORK_ROCKET_LARGE_BLAST(new String[] { "FIREWORK_LARGE_BLAST", "ENTITY_FIREWORK_LARGE_BLAST" }), 
    ENTITY_FIREWORK_ROCKET_LARGE_BLAST_FAR(new String[] { "FIREWORK_LARGE_BLAST2", "ENTITY_FIREWORK_LARGE_BLAST_FAR" }), 
    ENTITY_FIREWORK_ROCKET_LAUNCH(new String[] { "FIREWORK_LAUNCH", "ENTITY_FIREWORK_LAUNCH" }), 
    ENTITY_FIREWORK_ROCKET_SHOOT(new String[0]), 
    ENTITY_FIREWORK_ROCKET_TWINKLE(new String[] { "FIREWORK_TWINKLE", "ENTITY_FIREWORK_TWINKLE" }), 
    ENTITY_FIREWORK_ROCKET_TWINKLE_FAR(new String[] { "FIREWORK_TWINKLE2", "ENTITY_FIREWORK_TWINKLE_FAR" }), 
    ENTITY_FISHING_BOBBER_RETRIEVE(new String[0]), 
    ENTITY_FISHING_BOBBER_SPLASH(new String[] { "SPLASH2", "ENTITY_BOBBER_SPLASH" }), 
    ENTITY_FISHING_BOBBER_THROW(new String[] { "ENTITY_BOBBER_THROW" }), 
    ENTITY_FISH_SWIM(new String[0]), 
    ENTITY_FOX_AGGRO(new String[0]), 
    ENTITY_FOX_AMBIENT(new String[0]), 
    ENTITY_FOX_BITE(new String[0]), 
    ENTITY_FOX_DEATH(new String[0]), 
    ENTITY_FOX_EAT(new String[0]), 
    ENTITY_FOX_HURT(new String[0]), 
    ENTITY_FOX_SCREECH(new String[0]), 
    ENTITY_FOX_SLEEP(new String[0]), 
    ENTITY_FOX_SNIFF(new String[0]), 
    ENTITY_FOX_SPIT(new String[0]), 
    ENTITY_FOX_TELEPORT(new String[0]), 
    ENTITY_FROG_AMBIENT(new String[0]), 
    ENTITY_FROG_DEATH(new String[0]), 
    ENTITY_FROG_EAT(new String[0]), 
    ENTITY_FROG_HURT(new String[0]), 
    ENTITY_FROG_LAY_SPAWN(new String[0]), 
    ENTITY_FROG_LONG_JUMP(new String[0]), 
    ENTITY_FROG_STEP(new String[0]), 
    ENTITY_FROG_TONGUE(new String[0]), 
    ENTITY_GENERIC_BIG_FALL(new String[] { "FALL_BIG" }), 
    ENTITY_GENERIC_BURN(new String[0]), 
    ENTITY_GENERIC_DEATH(new String[0]), 
    ENTITY_GENERIC_DRINK(new String[] { "DRINK" }), 
    ENTITY_GENERIC_EAT(new String[] { "EAT" }), 
    ENTITY_GENERIC_EXPLODE(new String[] { "EXPLODE" }), 
    ENTITY_GENERIC_EXTINGUISH_FIRE(new String[0]), 
    ENTITY_GENERIC_HURT(new String[0]), 
    ENTITY_GENERIC_SMALL_FALL(new String[] { "FALL_SMALL" }), 
    ENTITY_GENERIC_SPLASH(new String[] { "SPLASH" }), 
    ENTITY_GENERIC_SWIM(new String[] { "SWIM" }), 
    BLOCK_COBWEB_BREAK(new String[0]), 
    BLOCK_COBWEB_FALL(new String[0]), 
    BLOCK_COBWEB_HIT(new String[0]), 
    BLOCK_COBWEB_PLACE(new String[0]), 
    BLOCK_COBWEB_STEP(new String[0]), 
    BLOCK_HEAVY_CORE_BREAK(new String[0]), 
    BLOCK_HEAVY_CORE_FALL(new String[0]), 
    BLOCK_HEAVY_CORE_HIT(new String[0]), 
    BLOCK_HEAVY_CORE_PLACE(new String[0]), 
    BLOCK_HEAVY_CORE_STEP(new String[0]), 
    BLOCK_TRIAL_SPAWNER_ABOUT_TO_SPAWN_ITEM(new String[0]), 
    BLOCK_TRIAL_SPAWNER_AMBIENT_CHARGED(new String[0]), 
    BLOCK_TRIAL_SPAWNER_CHARGE_ACTIVATE(new String[0]), 
    BLOCK_TRIAL_SPAWNER_SPAWN_ITEM(new String[0]), 
    BLOCK_TRIAL_SPAWNER_SPAWN_ITEM_BEGIN(new String[0]), 
    BLOCK_VAULT_ACTIVATE(new String[0]), 
    BLOCK_VAULT_AMBIENT(new String[0]), 
    BLOCK_VAULT_BREAK(new String[0]), 
    BLOCK_VAULT_CLOSE_SHUTTER(new String[0]), 
    BLOCK_VAULT_DEACTIVATE(new String[0]), 
    BLOCK_VAULT_EJECT_ITEM(new String[0]), 
    BLOCK_VAULT_FALL(new String[0]), 
    BLOCK_VAULT_HIT(new String[0]), 
    BLOCK_VAULT_INSERT_ITEM(new String[0]), 
    BLOCK_VAULT_INSERT_ITEM_FAIL(new String[0]), 
    BLOCK_VAULT_OPEN_SHUTTER(new String[0]), 
    BLOCK_VAULT_PLACE(new String[0]), 
    BLOCK_VAULT_STEP(new String[0]), 
    BLOCK_WET_SPONGE_DRIES(new String[0]), 
    ENTITY_ARMADILLO_AMBIENT(new String[0]), 
    ENTITY_ARMADILLO_BRUSH(new String[0]), 
    ENTITY_ARMADILLO_DEATH(new String[0]), 
    ENTITY_ARMADILLO_EAT(new String[0]), 
    ENTITY_ARMADILLO_HURT(new String[0]), 
    ENTITY_ARMADILLO_HURT_REDUCED(new String[0]), 
    ENTITY_ARMADILLO_LAND(new String[0]), 
    ENTITY_ARMADILLO_PEEK(new String[0]), 
    ENTITY_ARMADILLO_ROLL(new String[0]), 
    ENTITY_ARMADILLO_SCUTE_DROP(new String[0]), 
    ENTITY_ARMADILLO_STEP(new String[0]), 
    ENTITY_ARMADILLO_UNROLL_FINISH(new String[0]), 
    ENTITY_ARMADILLO_UNROLL_START(new String[0]), 
    ENTITY_BOGGED_AMBIENT(new String[0]), 
    ENTITY_BOGGED_DEATH(new String[0]), 
    ENTITY_BOGGED_HURT(new String[0]), 
    ENTITY_BOGGED_SHEAR(new String[0]), 
    ENTITY_BOGGED_STEP(new String[0]), 
    ENTITY_BREEZE_CHARGE(new String[0]), 
    ENTITY_BREEZE_DEFLECT(new String[0]), 
    ENTITY_BREEZE_WHIRL(new String[0]), 
    ENTITY_BREEZE_WIND_BURST(new String[0]), 
    ENTITY_DONKEY_JUMP(new String[0]), 
    ENTITY_MULE_JUMP(new String[0]), 
    ENTITY_PARROT_IMITATE_BOGGED(new String[0]), 
    ENTITY_WIND_CHARGE_THROW(new String[0]), 
    ENTITY_WIND_CHARGE_WIND_BURST(new String[] { "ENTITY_GENERIC_WIND_BURST" }), 
    EVENT_MOB_EFFECT_BAD_OMEN(new String[0]), 
    EVENT_MOB_EFFECT_RAID_OMEN(new String[0]), 
    EVENT_MOB_EFFECT_TRIAL_OMEN(new String[0]), 
    ITEM_ARMOR_EQUIP_WOLF(new String[0]), 
    ITEM_ARMOR_UNEQUIP_WOLF(new String[0]), 
    ITEM_MACE_SMASH_AIR(new String[0]), 
    ITEM_MACE_SMASH_GROUND(new String[0]), 
    ITEM_MACE_SMASH_GROUND_HEAVY(new String[0]), 
    ITEM_OMINOUS_BOTTLE_DISPOSE(new String[0]), 
    ITEM_WOLF_ARMOR_BREAK(new String[0]), 
    ITEM_WOLF_ARMOR_CRACK(new String[0]), 
    ITEM_WOLF_ARMOR_DAMAGE(new String[0]), 
    ITEM_WOLF_ARMOR_REPAIR(new String[0]), 
    ENTITY_GHAST_AMBIENT(new String[] { "GHAST_MOAN" }), 
    ENTITY_GHAST_DEATH(new String[] { "GHAST_DEATH" }), 
    ENTITY_GHAST_HURT(new String[] { "GHAST_SCREAM2" }), 
    ENTITY_GHAST_SCREAM(new String[] { "GHAST_SCREAM" }), 
    ENTITY_GHAST_SHOOT(new String[] { "GHAST_FIREBALL" }), 
    ENTITY_GHAST_WARN(new String[] { "GHAST_CHARGE" }), 
    ENTITY_GLOW_ITEM_FRAME_ADD_ITEM(new String[0]), 
    ENTITY_GLOW_ITEM_FRAME_BREAK(new String[0]), 
    ENTITY_GLOW_ITEM_FRAME_PLACE(new String[0]), 
    ENTITY_GLOW_ITEM_FRAME_REMOVE_ITEM(new String[0]), 
    ENTITY_GLOW_ITEM_FRAME_ROTATE_ITEM(new String[0]), 
    ENTITY_GLOW_SQUID_AMBIENT(new String[0]), 
    ENTITY_GLOW_SQUID_DEATH(new String[0]), 
    ENTITY_GLOW_SQUID_HURT(new String[0]), 
    ENTITY_GLOW_SQUID_SQUIRT(new String[0]), 
    ENTITY_GOAT_AMBIENT(new String[0]), 
    ENTITY_GOAT_DEATH(new String[0]), 
    ENTITY_GOAT_EAT(new String[0]), 
    ENTITY_GOAT_HORN_BREAK(new String[0]), 
    ENTITY_GOAT_HURT(new String[0]), 
    ENTITY_GOAT_LONG_JUMP(new String[0]), 
    ENTITY_GOAT_MILK(new String[0]), 
    ENTITY_GOAT_PREPARE_RAM(new String[0]), 
    ENTITY_GOAT_RAM_IMPACT(new String[0]), 
    ENTITY_GOAT_SCREAMING_AMBIENT(new String[0]), 
    ENTITY_GOAT_SCREAMING_DEATH(new String[0]), 
    ENTITY_GOAT_SCREAMING_EAT(new String[0]), 
    ENTITY_GOAT_SCREAMING_HORN_BREAK(new String[0]), 
    ENTITY_GOAT_SCREAMING_HURT(new String[0]), 
    ENTITY_GOAT_SCREAMING_LONG_JUMP(new String[0]), 
    ENTITY_GOAT_SCREAMING_MILK(new String[0]), 
    ENTITY_GOAT_SCREAMING_PREPARE_RAM(new String[0]), 
    ENTITY_GOAT_SCREAMING_RAM_IMPACT(new String[0]), 
    ENTITY_GOAT_STEP(new String[0]), 
    ENTITY_GUARDIAN_AMBIENT(new String[0]), 
    ENTITY_GUARDIAN_AMBIENT_LAND(new String[0]), 
    ENTITY_GUARDIAN_ATTACK(new String[0]), 
    ENTITY_GUARDIAN_DEATH(new String[0]), 
    ENTITY_GUARDIAN_DEATH_LAND(new String[0]), 
    ENTITY_GUARDIAN_FLOP(new String[0]), 
    ENTITY_GUARDIAN_HURT(new String[0]), 
    ENTITY_GUARDIAN_HURT_LAND(new String[0]), 
    ENTITY_HOGLIN_AMBIENT(new String[0]), 
    ENTITY_HOGLIN_ANGRY(new String[0]), 
    ENTITY_HOGLIN_ATTACK(new String[0]), 
    ENTITY_HOGLIN_CONVERTED_TO_ZOMBIFIED(new String[0]), 
    ENTITY_HOGLIN_DEATH(new String[0]), 
    ENTITY_HOGLIN_HURT(new String[0]), 
    ENTITY_HOGLIN_RETREAT(new String[0]), 
    ENTITY_HOGLIN_STEP(new String[0]), 
    ENTITY_HORSE_AMBIENT(new String[] { "HORSE_IDLE" }), 
    ENTITY_HORSE_ANGRY(new String[] { "HORSE_ANGRY" }), 
    ENTITY_HORSE_ARMOR(new String[] { "HORSE_ARMOR" }), 
    ENTITY_HORSE_BREATHE(new String[] { "HORSE_BREATHE" }), 
    ENTITY_HORSE_DEATH(new String[] { "HORSE_DEATH" }), 
    ENTITY_HORSE_EAT(new String[0]), 
    ENTITY_HORSE_GALLOP(new String[] { "HORSE_GALLOP" }), 
    ENTITY_HORSE_HURT(new String[] { "HORSE_HIT" }), 
    ENTITY_HORSE_JUMP(new String[] { "HORSE_JUMP" }), 
    ENTITY_HORSE_LAND(new String[] { "HORSE_LAND" }), 
    ENTITY_HORSE_SADDLE(new String[] { "HORSE_SADDLE" }), 
    ENTITY_HORSE_STEP(new String[] { "HORSE_SOFT" }), 
    ENTITY_HORSE_STEP_WOOD(new String[] { "HORSE_WOOD" }), 
    ENTITY_HOSTILE_BIG_FALL(new String[] { "FALL_BIG" }), 
    ENTITY_HOSTILE_DEATH(new String[0]), 
    ENTITY_HOSTILE_HURT(new String[0]), 
    ENTITY_HOSTILE_SMALL_FALL(new String[] { "FALL_SMALL" }), 
    ENTITY_HOSTILE_SPLASH(new String[] { "SPLASH" }), 
    ENTITY_HOSTILE_SWIM(new String[] { "SWIM" }), 
    ENTITY_HUSK_AMBIENT(new String[0]), 
    ENTITY_HUSK_CONVERTED_TO_ZOMBIE(new String[0]), 
    ENTITY_HUSK_DEATH(new String[0]), 
    ENTITY_HUSK_HURT(new String[0]), 
    ENTITY_HUSK_STEP(new String[0]), 
    ENTITY_ILLUSIONER_AMBIENT(new String[] { "ENTITY_ILLUSION_ILLAGER_AMBIENT" }), 
    ENTITY_ILLUSIONER_CAST_SPELL(new String[] { "ENTITY_ILLUSION_ILLAGER_CAST_SPELL" }), 
    ENTITY_ILLUSIONER_DEATH(new String[] { "ENTITY_ILLUSIONER_CAST_DEATH", "ENTITY_ILLUSION_ILLAGER_DEATH" }), 
    ENTITY_ILLUSIONER_HURT(new String[] { "ENTITY_ILLUSION_ILLAGER_HURT" }), 
    ENTITY_ILLUSIONER_MIRROR_MOVE(new String[] { "ENTITY_ILLUSION_ILLAGER_MIRROR_MOVE" }), 
    ENTITY_ILLUSIONER_PREPARE_BLINDNESS(new String[] { "ENTITY_ILLUSION_ILLAGER_PREPARE_BLINDNESS" }), 
    ENTITY_ILLUSIONER_PREPARE_MIRROR(new String[] { "ENTITY_ILLUSION_ILLAGER_PREPARE_MIRROR" }), 
    ENTITY_IRON_GOLEM_ATTACK(new String[] { "IRONGOLEM_THROW", "ENTITY_IRONGOLEM_ATTACK" }), 
    ENTITY_IRON_GOLEM_DAMAGE(new String[0]), 
    ENTITY_IRON_GOLEM_DEATH(new String[] { "IRONGOLEM_DEATH", "ENTITY_IRONGOLEM_DEATH" }), 
    ENTITY_IRON_GOLEM_HURT(new String[] { "IRONGOLEM_HIT", "ENTITY_IRONGOLEM_HURT" }), 
    ENTITY_IRON_GOLEM_REPAIR(new String[0]), 
    ENTITY_IRON_GOLEM_STEP(new String[] { "IRONGOLEM_WALK", "ENTITY_IRONGOLEM_STEP" }), 
    ENTITY_ITEM_BREAK(new String[] { "ITEM_BREAK" }), 
    ENTITY_ITEM_FRAME_ADD_ITEM(new String[] { "ENTITY_ITEMFRAME_ADD_ITEM" }), 
    ENTITY_ITEM_FRAME_BREAK(new String[] { "ENTITY_ITEMFRAME_BREAK" }), 
    ENTITY_ITEM_FRAME_PLACE(new String[] { "ENTITY_ITEMFRAME_PLACE" }), 
    ENTITY_ITEM_FRAME_REMOVE_ITEM(new String[] { "ENTITY_ITEMFRAME_REMOVE_ITEM" }), 
    ENTITY_ITEM_FRAME_ROTATE_ITEM(new String[] { "ENTITY_ITEMFRAME_ROTATE_ITEM" }), 
    ENTITY_ITEM_PICKUP(new String[] { "ITEM_PICKUP" }), 
    ENTITY_LEASH_KNOT_BREAK(new String[] { "ENTITY_LEASHKNOT_BREAK" }), 
    ENTITY_LEASH_KNOT_PLACE(new String[] { "ENTITY_LEASHKNOT_PLACE" }), 
    ENTITY_LIGHTNING_BOLT_IMPACT(new String[] { "AMBIENCE_THUNDER", "ENTITY_LIGHTNING_IMPACT" }), 
    ENTITY_LIGHTNING_BOLT_THUNDER(new String[] { "AMBIENCE_THUNDER", "ENTITY_LIGHTNING_THUNDER" }), 
    ENTITY_LINGERING_POTION_THROW(new String[0]), 
    ENTITY_LLAMA_AMBIENT(new String[0]), 
    ENTITY_LLAMA_ANGRY(new String[0]), 
    ENTITY_LLAMA_CHEST(new String[0]), 
    ENTITY_LLAMA_DEATH(new String[0]), 
    ENTITY_LLAMA_EAT(new String[0]), 
    ENTITY_LLAMA_HURT(new String[0]), 
    ENTITY_LLAMA_SPIT(new String[0]), 
    ENTITY_LLAMA_STEP(new String[0]), 
    ENTITY_LLAMA_SWAG(new String[0]), 
    ENTITY_MAGMA_CUBE_DEATH(new String[] { "ENTITY_MAGMACUBE_DEATH" }), 
    ENTITY_MAGMA_CUBE_DEATH_SMALL(new String[] { "ENTITY_SMALL_MAGMACUBE_DEATH" }), 
    ENTITY_MAGMA_CUBE_HURT(new String[] { "ENTITY_MAGMACUBE_HURT" }), 
    ENTITY_MAGMA_CUBE_HURT_SMALL(new String[] { "ENTITY_SMALL_MAGMACUBE_HURT" }), 
    ENTITY_MAGMA_CUBE_JUMP(new String[] { "MAGMACUBE_JUMP", "ENTITY_MAGMACUBE_JUMP" }), 
    ENTITY_MAGMA_CUBE_SQUISH(new String[] { "MAGMACUBE_WALK", "ENTITY_MAGMACUBE_SQUISH" }), 
    ENTITY_MAGMA_CUBE_SQUISH_SMALL(new String[] { "MAGMACUBE_WALK2", "ENTITY_SMALL_MAGMACUBE_SQUISH" }), 
    ENTITY_MINECART_INSIDE(new String[] { "MINECART_INSIDE" }), 
    ENTITY_MINECART_INSIDE_UNDERWATER(new String[0]), 
    ENTITY_MINECART_RIDING(new String[] { "MINECART_BASE" }), 
    ENTITY_MOOSHROOM_CONVERT(new String[0]), 
    ENTITY_MOOSHROOM_EAT(new String[0]), 
    ENTITY_MOOSHROOM_MILK(new String[0]), 
    ENTITY_MOOSHROOM_SHEAR(new String[0]), 
    ENTITY_MOOSHROOM_SUSPICIOUS_MILK(new String[0]), 
    ENTITY_MULE_AMBIENT(new String[0]), 
    ENTITY_MULE_ANGRY(new String[0]), 
    ENTITY_MULE_CHEST(new String[] { "ENTITY_MULE_AMBIENT" }), 
    ENTITY_MULE_DEATH(new String[] { "ENTITY_MULE_AMBIENT" }), 
    ENTITY_MULE_EAT(new String[0]), 
    ENTITY_MULE_HURT(new String[] { "ENTITY_MULE_AMBIENT" }), 
    ENTITY_OCELOT_AMBIENT(new String[0]), 
    ENTITY_OCELOT_DEATH(new String[0]), 
    ENTITY_OCELOT_HURT(new String[0]), 
    ENTITY_PAINTING_BREAK(new String[0]), 
    ENTITY_PAINTING_PLACE(new String[0]), 
    ENTITY_PANDA_AGGRESSIVE_AMBIENT(new String[0]), 
    ENTITY_PANDA_AMBIENT(new String[0]), 
    ENTITY_PANDA_BITE(new String[0]), 
    ENTITY_PANDA_CANT_BREED(new String[0]), 
    ENTITY_PANDA_DEATH(new String[0]), 
    ENTITY_PANDA_EAT(new String[0]), 
    ENTITY_PANDA_HURT(new String[0]), 
    ENTITY_PANDA_PRE_SNEEZE(new String[0]), 
    ENTITY_PANDA_SNEEZE(new String[0]), 
    ENTITY_PANDA_STEP(new String[0]), 
    ENTITY_PANDA_WORRIED_AMBIENT(new String[0]), 
    ENTITY_PARROT_AMBIENT(new String[0]), 
    ENTITY_PARROT_DEATH(new String[0]), 
    ENTITY_PARROT_EAT(new String[0]), 
    ENTITY_PARROT_FLY(new String[0]), 
    ENTITY_PARROT_HURT(new String[0]), 
    ENTITY_PARROT_IMITATE_BLAZE(new String[0]), 
    ENTITY_PARROT_IMITATE_BREEZE(new String[0]), 
    ENTITY_PARROT_IMITATE_CREEPER(new String[0]), 
    ENTITY_PARROT_IMITATE_DROWNED(new String[0]), 
    ENTITY_PARROT_IMITATE_ELDER_GUARDIAN(new String[0]), 
    ENTITY_PARROT_IMITATE_ENDERMAN(new String[0]), 
    ENTITY_PARROT_IMITATE_ENDERMITE(new String[0]), 
    ENTITY_PARROT_IMITATE_ENDER_DRAGON(new String[0]), 
    ENTITY_PARROT_IMITATE_EVOKER(new String[0]), 
    ENTITY_PARROT_IMITATE_GHAST(new String[0]), 
    ENTITY_PARROT_IMITATE_GUARDIAN(new String[0]), 
    ENTITY_PARROT_IMITATE_HOGLIN(new String[0]), 
    ENTITY_PARROT_IMITATE_HUSK(new String[0]), 
    ENTITY_PARROT_IMITATE_ILLUSIONER(new String[0]), 
    ENTITY_PARROT_IMITATE_MAGMA_CUBE(new String[0]), 
    ENTITY_PARROT_IMITATE_PHANTOM(new String[0]), 
    ENTITY_PARROT_IMITATE_PIGLIN(new String[0]), 
    ENTITY_PARROT_IMITATE_PIGLIN_BRUTE(new String[0]), 
    ENTITY_PARROT_IMITATE_PILLAGER(new String[0]), 
    ENTITY_PARROT_IMITATE_POLAR_BEAR(new String[0]), 
    ENTITY_PARROT_IMITATE_RAVAGER(new String[0]), 
    ENTITY_PARROT_IMITATE_SHULKER(new String[0]), 
    ENTITY_PARROT_IMITATE_SILVERFISH(new String[0]), 
    ENTITY_PARROT_IMITATE_SKELETON(new String[0]), 
    ENTITY_PARROT_IMITATE_SLIME(new String[0]), 
    ENTITY_PARROT_IMITATE_SPIDER(new String[0]), 
    ENTITY_PARROT_IMITATE_STRAY(new String[0]), 
    ENTITY_PARROT_IMITATE_VEX(new String[0]), 
    ENTITY_PARROT_IMITATE_VINDICATOR(new String[0]), 
    ENTITY_PARROT_IMITATE_WARDEN(new String[0]), 
    ENTITY_PARROT_IMITATE_WITCH(new String[0]), 
    ENTITY_PARROT_IMITATE_WITHER(new String[0]), 
    ENTITY_PARROT_IMITATE_WITHER_SKELETON(new String[0]), 
    ENTITY_PARROT_IMITATE_WOLF(new String[0]), 
    ENTITY_PARROT_IMITATE_ZOGLIN(new String[0]), 
    ENTITY_PARROT_IMITATE_ZOMBIE(new String[0]), 
    ENTITY_PARROT_IMITATE_ZOMBIE_VILLAGER(new String[0]), 
    ENTITY_PARROT_STEP(new String[0]), 
    ENTITY_PHANTOM_AMBIENT(new String[0]), 
    ENTITY_PHANTOM_BITE(new String[0]), 
    ENTITY_PHANTOM_DEATH(new String[0]), 
    ENTITY_PHANTOM_FLAP(new String[0]), 
    ENTITY_PHANTOM_HURT(new String[0]), 
    ENTITY_PHANTOM_SWOOP(new String[0]), 
    ENTITY_PIGLIN_ADMIRING_ITEM(new String[0]), 
    ENTITY_PIGLIN_AMBIENT(new String[0]), 
    ENTITY_PIGLIN_ANGRY(new String[0]), 
    ENTITY_PIGLIN_BRUTE_AMBIENT(new String[0]), 
    ENTITY_PIGLIN_BRUTE_ANGRY(new String[0]), 
    ENTITY_PIGLIN_BRUTE_CONVERTED_TO_ZOMBIFIED(new String[0]), 
    ENTITY_PIGLIN_BRUTE_DEATH(new String[0]), 
    ENTITY_PIGLIN_BRUTE_HURT(new String[0]), 
    ENTITY_PIGLIN_BRUTE_STEP(new String[0]), 
    ENTITY_PIGLIN_CELEBRATE(new String[0]), 
    ENTITY_PIGLIN_CONVERTED_TO_ZOMBIFIED(new String[0]), 
    ENTITY_PIGLIN_DEATH(new String[0]), 
    ENTITY_PIGLIN_HURT(new String[0]), 
    ENTITY_PIGLIN_JEALOUS(new String[0]), 
    ENTITY_PIGLIN_RETREAT(new String[0]), 
    ENTITY_PIGLIN_STEP(new String[0]), 
    ENTITY_PIG_AMBIENT(new String[] { "PIG_IDLE" }), 
    ENTITY_PIG_DEATH(new String[] { "PIG_DEATH" }), 
    ENTITY_PIG_HURT(new String[0]), 
    ENTITY_PIG_SADDLE(new String[] { "ENTITY_PIG_HURT" }), 
    ENTITY_PIG_STEP(new String[] { "PIG_WALK" }), 
    ENTITY_PILLAGER_AMBIENT(new String[0]), 
    ENTITY_PILLAGER_CELEBRATE(new String[0]), 
    ENTITY_PILLAGER_DEATH(new String[0]), 
    ENTITY_PILLAGER_HURT(new String[0]), 
    ENTITY_PLAYER_ATTACK_CRIT(new String[0]), 
    ENTITY_PLAYER_ATTACK_KNOCKBACK(new String[0]), 
    ENTITY_PLAYER_ATTACK_NODAMAGE(new String[0]), 
    ENTITY_PLAYER_ATTACK_STRONG(new String[] { "SUCCESSFUL_HIT" }), 
    ENTITY_PLAYER_ATTACK_SWEEP(new String[0]), 
    ENTITY_PLAYER_ATTACK_WEAK(new String[0]), 
    ENTITY_PLAYER_BIG_FALL(new String[] { "FALL_BIG" }), 
    ENTITY_PLAYER_BREATH(new String[0]), 
    ENTITY_PLAYER_BURP(new String[] { "BURP" }), 
    ENTITY_PLAYER_DEATH(new String[0]), 
    ENTITY_PLAYER_HURT(new String[] { "HURT_FLESH" }), 
    ENTITY_PLAYER_HURT_DROWN(new String[0]), 
    ENTITY_PLAYER_HURT_FREEZE(new String[0]), 
    ENTITY_PLAYER_HURT_ON_FIRE(new String[0]), 
    ENTITY_PLAYER_HURT_SWEET_BERRY_BUSH(new String[0]), 
    ENTITY_PLAYER_LEVELUP(new String[] { "LEVEL_UP" }), 
    ENTITY_PLAYER_SMALL_FALL(new String[] { "FALL_SMALL" }), 
    ENTITY_PLAYER_SPLASH(new String[] { "SLASH" }), 
    ENTITY_PLAYER_SPLASH_HIGH_SPEED(new String[] { "SPLASH" }), 
    ENTITY_PLAYER_SWIM(new String[] { "SWIM" }), 
    ENTITY_PLAYER_TELEPORT(new String[0]), 
    ENTITY_POLAR_BEAR_AMBIENT(new String[0]), 
    ENTITY_POLAR_BEAR_AMBIENT_BABY(new String[] { "ENTITY_POLAR_BEAR_BABY_AMBIENT" }), 
    ENTITY_POLAR_BEAR_DEATH(new String[0]), 
    ENTITY_POLAR_BEAR_HURT(new String[0]), 
    ENTITY_POLAR_BEAR_STEP(new String[0]), 
    ENTITY_POLAR_BEAR_WARNING(new String[0]), 
    ENTITY_PUFFER_FISH_AMBIENT(new String[0]), 
    ENTITY_PUFFER_FISH_BLOW_OUT(new String[0]), 
    ENTITY_PUFFER_FISH_BLOW_UP(new String[0]), 
    ENTITY_PUFFER_FISH_DEATH(new String[0]), 
    ENTITY_PUFFER_FISH_FLOP(new String[0]), 
    ENTITY_PUFFER_FISH_HURT(new String[0]), 
    ENTITY_PUFFER_FISH_STING(new String[0]), 
    ENTITY_RABBIT_AMBIENT(new String[0]), 
    ENTITY_RABBIT_ATTACK(new String[0]), 
    ENTITY_RABBIT_DEATH(new String[0]), 
    ENTITY_RABBIT_HURT(new String[0]), 
    ENTITY_RABBIT_JUMP(new String[0]), 
    ENTITY_RAVAGER_AMBIENT(new String[0]), 
    ENTITY_RAVAGER_ATTACK(new String[0]), 
    ENTITY_RAVAGER_CELEBRATE(new String[0]), 
    ENTITY_RAVAGER_DEATH(new String[0]), 
    ENTITY_RAVAGER_HURT(new String[0]), 
    ENTITY_RAVAGER_ROAR(new String[0]), 
    ENTITY_RAVAGER_STEP(new String[0]), 
    ENTITY_RAVAGER_STUNNED(new String[0]), 
    ENTITY_SALMON_AMBIENT(new String[0]), 
    ENTITY_SALMON_DEATH(new String[0]), 
    ENTITY_SALMON_FLOP(new String[0]), 
    ENTITY_SALMON_HURT(new String[] { "ENTITY_SALMON_FLOP" }), 
    ENTITY_SHEEP_AMBIENT(new String[] { "SHEEP_IDLE" }), 
    ENTITY_SHEEP_DEATH(new String[0]), 
    ENTITY_SHEEP_HURT(new String[0]), 
    ENTITY_SHEEP_SHEAR(new String[] { "SHEEP_SHEAR" }), 
    ENTITY_SHEEP_STEP(new String[] { "SHEEP_WALK" }), 
    ENTITY_SHULKER_AMBIENT(new String[0]), 
    ENTITY_SHULKER_BULLET_HIT(new String[0]), 
    ENTITY_SHULKER_BULLET_HURT(new String[0]), 
    ENTITY_SHULKER_CLOSE(new String[0]), 
    ENTITY_SHULKER_DEATH(new String[0]), 
    ENTITY_SHULKER_HURT(new String[0]), 
    ENTITY_SHULKER_HURT_CLOSED(new String[0]), 
    ENTITY_SHULKER_OPEN(new String[0]), 
    ENTITY_SHULKER_SHOOT(new String[0]), 
    ENTITY_SHULKER_TELEPORT(new String[0]), 
    ENTITY_SILVERFISH_AMBIENT(new String[] { "SILVERFISH_IDLE" }), 
    ENTITY_SILVERFISH_DEATH(new String[] { "SILVERFISH_KILL" }), 
    ENTITY_SILVERFISH_HURT(new String[] { "SILVERFISH_HIT" }), 
    ENTITY_SILVERFISH_STEP(new String[] { "SILVERFISH_WALK" }), 
    ENTITY_SKELETON_AMBIENT(new String[] { "SKELETON_IDLE" }), 
    ENTITY_SKELETON_CONVERTED_TO_STRAY(new String[0]), 
    ENTITY_SKELETON_DEATH(new String[] { "SKELETON_DEATH" }), 
    ENTITY_SKELETON_HORSE_AMBIENT(new String[] { "HORSE_SKELETON_IDLE" }), 
    ENTITY_SKELETON_HORSE_AMBIENT_WATER(new String[0]), 
    ENTITY_SKELETON_HORSE_DEATH(new String[] { "HORSE_SKELETON_DEATH" }), 
    ENTITY_SKELETON_HORSE_GALLOP_WATER(new String[0]), 
    ENTITY_SKELETON_HORSE_HURT(new String[] { "HORSE_SKELETON_HIT" }), 
    ENTITY_SKELETON_HORSE_JUMP_WATER(new String[0]), 
    ENTITY_SKELETON_HORSE_STEP_WATER(new String[0]), 
    ENTITY_SKELETON_HORSE_SWIM(new String[0]), 
    ENTITY_SKELETON_HURT(new String[] { "SKELETON_HURT" }), 
    ENTITY_SKELETON_SHOOT(new String[0]), 
    ENTITY_SKELETON_STEP(new String[] { "SKELETON_WALK" }), 
    ENTITY_SLIME_ATTACK(new String[] { "SLIME_ATTACK" }), 
    ENTITY_SLIME_DEATH(new String[0]), 
    ENTITY_SLIME_DEATH_SMALL(new String[0]), 
    ENTITY_SLIME_HURT(new String[0]), 
    ENTITY_SLIME_HURT_SMALL(new String[] { "ENTITY_SMALL_SLIME_HURT" }), 
    ENTITY_SLIME_JUMP(new String[] { "SLIME_WALK" }), 
    ENTITY_SLIME_JUMP_SMALL(new String[] { "SLIME_WALK2", "ENTITY_SMALL_SLIME_SQUISH" }), 
    ENTITY_SLIME_SQUISH(new String[] { "SLIME_WALK2" }), 
    ENTITY_SLIME_SQUISH_SMALL(new String[] { "ENTITY_SMALL_SLIME_SQUISH" }), 
    ENTITY_SNIFFER_DEATH(new String[0]), 
    ENTITY_SNIFFER_DIGGING(new String[0]), 
    ENTITY_SNIFFER_DIGGING_STOP(new String[0]), 
    ENTITY_SNIFFER_DROP_SEED(new String[0]), 
    ENTITY_SNIFFER_EAT(new String[0]), 
    ENTITY_SNIFFER_HAPPY(new String[0]), 
    ENTITY_SNIFFER_HURT(new String[0]), 
    ENTITY_SNIFFER_IDLE(new String[0]), 
    ENTITY_SNIFFER_SCENTING(new String[0]), 
    ENTITY_SNIFFER_SEARCHING(new String[0]), 
    ENTITY_SNIFFER_SNIFFING(new String[0]), 
    ENTITY_SNIFFER_STEP(new String[0]), 
    ENTITY_SNOWBALL_THROW(new String[0]), 
    ENTITY_SNOW_GOLEM_AMBIENT(new String[] { "ENTITY_SNOWMAN_AMBIENT" }), 
    ENTITY_SNOW_GOLEM_DEATH(new String[] { "ENTITY_SNOWMAN_DEATH" }), 
    ENTITY_SNOW_GOLEM_HURT(new String[] { "ENTITY_SNOWMAN_HURT" }), 
    ENTITY_SNOW_GOLEM_SHEAR(new String[0]), 
    ENTITY_SNOW_GOLEM_SHOOT(new String[] { "ENTITY_SNOWMAN_SHOOT" }), 
    ENTITY_SPIDER_AMBIENT(new String[] { "SPIDER_IDLE" }), 
    ENTITY_SPIDER_DEATH(new String[] { "SPIDER_DEATH" }), 
    ENTITY_SPIDER_HURT(new String[0]), 
    ENTITY_SPIDER_STEP(new String[] { "SPIDER_WALK" }), 
    ENTITY_SPLASH_POTION_BREAK(new String[0]), 
    ENTITY_SPLASH_POTION_THROW(new String[0]), 
    ENTITY_SQUID_AMBIENT(new String[0]), 
    ENTITY_SQUID_DEATH(new String[0]), 
    ENTITY_SQUID_HURT(new String[0]), 
    ENTITY_SQUID_SQUIRT(new String[0]), 
    ENTITY_STRAY_AMBIENT(new String[0]), 
    ENTITY_STRAY_DEATH(new String[0]), 
    ENTITY_STRAY_HURT(new String[0]), 
    ENTITY_STRAY_STEP(new String[0]), 
    ENTITY_STRIDER_AMBIENT(new String[0]), 
    ENTITY_STRIDER_DEATH(new String[0]), 
    ENTITY_STRIDER_EAT(new String[0]), 
    ENTITY_STRIDER_HAPPY(new String[0]), 
    ENTITY_STRIDER_HURT(new String[0]), 
    ENTITY_STRIDER_RETREAT(new String[0]), 
    ENTITY_STRIDER_SADDLE(new String[0]), 
    ENTITY_STRIDER_STEP(new String[0]), 
    ENTITY_STRIDER_STEP_LAVA(new String[0]), 
    ENTITY_TADPOLE_DEATH(new String[0]), 
    ENTITY_TADPOLE_FLOP(new String[0]), 
    ENTITY_TADPOLE_GROW_UP(new String[0]), 
    ENTITY_TADPOLE_HURT(new String[0]), 
    ENTITY_TNT_PRIMED(new String[] { "FUSE" }), 
    ENTITY_TROPICAL_FISH_AMBIENT(new String[0]), 
    ENTITY_TROPICAL_FISH_DEATH(new String[0]), 
    ENTITY_TROPICAL_FISH_FLOP(new String[] { "ENTITY_TROPICAL_FISH_DEATH" }), 
    ENTITY_TROPICAL_FISH_HURT(new String[0]), 
    ENTITY_TURTLE_AMBIENT_LAND(new String[0]), 
    ENTITY_TURTLE_DEATH(new String[0]), 
    ENTITY_TURTLE_DEATH_BABY(new String[0]), 
    ENTITY_TURTLE_EGG_BREAK(new String[0]), 
    ENTITY_TURTLE_EGG_CRACK(new String[0]), 
    ENTITY_TURTLE_EGG_HATCH(new String[0]), 
    ENTITY_TURTLE_HURT(new String[0]), 
    ENTITY_TURTLE_HURT_BABY(new String[0]), 
    ENTITY_TURTLE_LAY_EGG(new String[0]), 
    ENTITY_TURTLE_SHAMBLE(new String[0]), 
    ENTITY_TURTLE_SHAMBLE_BABY(new String[0]), 
    ENTITY_TURTLE_SWIM(new String[0]), 
    ENTITY_VEX_AMBIENT(new String[0]), 
    ENTITY_VEX_CHARGE(new String[0]), 
    ENTITY_VEX_DEATH(new String[0]), 
    ENTITY_VEX_HURT(new String[0]), 
    ENTITY_VILLAGER_AMBIENT(new String[] { "VILLAGER_IDLE" }), 
    ENTITY_VILLAGER_CELEBRATE(new String[0]), 
    ENTITY_VILLAGER_DEATH(new String[] { "VILLAGER_DEATH" }), 
    ENTITY_VILLAGER_HURT(new String[] { "VILLAGER_HIT" }), 
    ENTITY_VILLAGER_NO(new String[] { "VILLAGER_NO" }), 
    ENTITY_VILLAGER_TRADE(new String[] { "VILLAGER_HAGGLE", "ENTITY_VILLAGER_TRADING" }), 
    ENTITY_VILLAGER_WORK_ARMORER(new String[0]), 
    ENTITY_VILLAGER_WORK_BUTCHER(new String[0]), 
    ENTITY_VILLAGER_WORK_CARTOGRAPHER(new String[0]), 
    ENTITY_VILLAGER_WORK_CLERIC(new String[0]), 
    ENTITY_VILLAGER_WORK_FARMER(new String[0]), 
    ENTITY_VILLAGER_WORK_FISHERMAN(new String[0]), 
    ENTITY_VILLAGER_WORK_FLETCHER(new String[0]), 
    ENTITY_VILLAGER_WORK_LEATHERWORKER(new String[0]), 
    ENTITY_VILLAGER_WORK_LIBRARIAN(new String[0]), 
    ENTITY_VILLAGER_WORK_MASON(new String[0]), 
    ENTITY_VILLAGER_WORK_SHEPHERD(new String[0]), 
    ENTITY_VILLAGER_WORK_TOOLSMITH(new String[0]), 
    ENTITY_VILLAGER_WORK_WEAPONSMITH(new String[0]), 
    ENTITY_VILLAGER_YES(new String[] { "VILLAGER_YES" }), 
    ENTITY_VINDICATOR_AMBIENT(new String[] { "ENTITY_VINDICATION_ILLAGER_AMBIENT" }), 
    ENTITY_VINDICATOR_CELEBRATE(new String[0]), 
    ENTITY_VINDICATOR_DEATH(new String[] { "ENTITY_VINDICATION_ILLAGER_DEATH" }), 
    ENTITY_VINDICATOR_HURT(new String[] { "ENTITY_VINDICATION_ILLAGER_HURT" }), 
    ENTITY_WANDERING_TRADER_AMBIENT(new String[0]), 
    ENTITY_WANDERING_TRADER_DEATH(new String[0]), 
    ENTITY_WANDERING_TRADER_DISAPPEARED(new String[0]), 
    ENTITY_WANDERING_TRADER_DRINK_MILK(new String[0]), 
    ENTITY_WANDERING_TRADER_DRINK_POTION(new String[0]), 
    ENTITY_WANDERING_TRADER_HURT(new String[0]), 
    ENTITY_WANDERING_TRADER_NO(new String[0]), 
    ENTITY_WANDERING_TRADER_REAPPEARED(new String[0]), 
    ENTITY_WANDERING_TRADER_TRADE(new String[0]), 
    ENTITY_WANDERING_TRADER_YES(new String[0]), 
    ENTITY_WARDEN_AGITATED(new String[0]), 
    ENTITY_WARDEN_AMBIENT(new String[0]), 
    ENTITY_WARDEN_ANGRY(new String[0]), 
    ENTITY_WARDEN_ATTACK_IMPACT(new String[0]), 
    ENTITY_WARDEN_DEATH(new String[0]), 
    ENTITY_WARDEN_DIG(new String[0]), 
    ENTITY_WARDEN_EMERGE(new String[0]), 
    ENTITY_WARDEN_HEARTBEAT(new String[0]), 
    ENTITY_WARDEN_HURT(new String[0]), 
    ENTITY_WARDEN_LISTENING(new String[0]), 
    ENTITY_WARDEN_LISTENING_ANGRY(new String[0]), 
    ENTITY_WARDEN_NEARBY_CLOSE(new String[0]), 
    ENTITY_WARDEN_NEARBY_CLOSER(new String[0]), 
    ENTITY_WARDEN_NEARBY_CLOSEST(new String[0]), 
    ENTITY_WARDEN_ROAR(new String[0]), 
    ENTITY_WARDEN_SNIFF(new String[0]), 
    ENTITY_WARDEN_SONIC_BOOM(new String[0]), 
    ENTITY_WARDEN_SONIC_CHARGE(new String[0]), 
    ENTITY_WARDEN_STEP(new String[0]), 
    ENTITY_WARDEN_TENDRIL_CLICKS(new String[0]), 
    ENTITY_WITCH_AMBIENT(new String[0]), 
    ENTITY_WITCH_CELEBRATE(new String[0]), 
    ENTITY_WITCH_DEATH(new String[0]), 
    ENTITY_WITCH_DRINK(new String[0]), 
    ENTITY_WITCH_HURT(new String[0]), 
    ENTITY_WITCH_THROW(new String[0]), 
    ENTITY_WITHER_AMBIENT(new String[] { "WITHER_IDLE" }), 
    ENTITY_WITHER_BREAK_BLOCK(new String[0]), 
    ENTITY_WITHER_DEATH(new String[] { "WITHER_DEATH" }), 
    ENTITY_WITHER_HURT(new String[] { "WITHER_HURT" }), 
    ENTITY_WITHER_SHOOT(new String[] { "WITHER_SHOOT" }), 
    ENTITY_WITHER_SKELETON_AMBIENT(new String[0]), 
    ENTITY_WITHER_SKELETON_DEATH(new String[0]), 
    ENTITY_WITHER_SKELETON_HURT(new String[0]), 
    ENTITY_WITHER_SKELETON_STEP(new String[0]), 
    ENTITY_WITHER_SPAWN(new String[] { "WITHER_SPAWN" }), 
    ENTITY_WOLF_AMBIENT(new String[] { "WOLF_BARK" }), 
    ENTITY_WOLF_DEATH(new String[] { "WOLF_DEATH" }), 
    ENTITY_WOLF_GROWL(new String[] { "WOLF_GROWL" }), 
    ENTITY_WOLF_HOWL(new String[] { "WOLF_HOWL" }), 
    ENTITY_WOLF_HURT(new String[] { "WOLF_HURT" }), 
    ENTITY_WOLF_PANT(new String[] { "WOLF_PANT" }), 
    ENTITY_WOLF_SHAKE(new String[] { "WOLF_SHAKE" }), 
    ENTITY_WOLF_STEP(new String[] { "WOLF_WALK" }), 
    ENTITY_WOLF_WHINE(new String[] { "WOLF_WHINE" }), 
    ENTITY_ZOGLIN_AMBIENT(new String[0]), 
    ENTITY_ZOGLIN_ANGRY(new String[0]), 
    ENTITY_ZOGLIN_ATTACK(new String[0]), 
    ENTITY_ZOGLIN_DEATH(new String[0]), 
    ENTITY_ZOGLIN_HURT(new String[0]), 
    ENTITY_ZOGLIN_STEP(new String[0]), 
    ENTITY_ZOMBIE_AMBIENT(new String[] { "ZOMBIE_IDLE" }), 
    ENTITY_ZOMBIE_ATTACK_IRON_DOOR(new String[] { "ZOMBIE_METAL" }), 
    ENTITY_ZOMBIE_ATTACK_WOODEN_DOOR(new String[] { "ZOMBIE_WOOD", "ENTITY_ZOMBIE_ATTACK_DOOR_WOOD" }), 
    ENTITY_ZOMBIE_BREAK_WOODEN_DOOR(new String[] { "ZOMBIE_WOODBREAK", "ENTITY_ZOMBIE_BREAK_DOOR_WOOD" }), 
    ENTITY_ZOMBIE_CONVERTED_TO_DROWNED(new String[0]), 
    ENTITY_ZOMBIE_DEATH(new String[] { "ZOMBIE_DEATH" }), 
    ENTITY_ZOMBIE_DESTROY_EGG(new String[0]), 
    ENTITY_ZOMBIE_HORSE_AMBIENT(new String[] { "HORSE_ZOMBIE_IDLE" }), 
    ENTITY_ZOMBIE_HORSE_DEATH(new String[] { "HORSE_ZOMBIE_DEATH" }), 
    ENTITY_ZOMBIE_HORSE_HURT(new String[] { "HORSE_ZOMBIE_HIT" }), 
    ENTITY_ZOMBIE_HURT(new String[] { "ZOMBIE_HURT" }), 
    ENTITY_ZOMBIE_INFECT(new String[] { "ZOMBIE_INFECT" }), 
    ENTITY_ZOMBIE_STEP(new String[] { "ZOMBIE_WALK" }), 
    ENTITY_ZOMBIE_VILLAGER_AMBIENT(new String[0]), 
    ENTITY_ZOMBIE_VILLAGER_CONVERTED(new String[] { "ZOMBIE_UNFECT" }), 
    ENTITY_ZOMBIE_VILLAGER_CURE(new String[] { "ZOMBIE_REMEDY" }), 
    ENTITY_ZOMBIE_VILLAGER_DEATH(new String[0]), 
    ENTITY_ZOMBIE_VILLAGER_HURT(new String[0]), 
    ENTITY_ZOMBIE_VILLAGER_STEP(new String[0]), 
    ENTITY_ZOMBIFIED_PIGLIN_AMBIENT(new String[] { "ZOMBIE_PIG_IDLE", "ENTITY_ZOMBIE_PIG_AMBIENT", "ENTITY_ZOMBIE_PIGMAN_AMBIENT" }), 
    ENTITY_ZOMBIFIED_PIGLIN_ANGRY(new String[] { "ZOMBIE_PIG_ANGRY", "ENTITY_ZOMBIE_PIG_ANGRY", "ENTITY_ZOMBIE_PIGMAN_ANGRY" }), 
    ENTITY_ZOMBIFIED_PIGLIN_DEATH(new String[] { "ZOMBIE_PIG_DEATH", "ENTITY_ZOMBIE_PIG_DEATH", "ENTITY_ZOMBIE_PIGMAN_DEATH" }), 
    ENTITY_ZOMBIFIED_PIGLIN_HURT(new String[] { "ZOMBIE_PIG_HURT", "ENTITY_ZOMBIE_PIG_HURT", "ENTITY_ZOMBIE_PIGMAN_HURT" }), 
    EVENT_RAID_HORN(new String[0]), 
    INTENTIONALLY_EMPTY(new String[0]), 
    ITEM_ARMOR_EQUIP_CHAIN(new String[0]), 
    ITEM_ARMOR_EQUIP_DIAMOND(new String[0]), 
    ITEM_ARMOR_EQUIP_ELYTRA(new String[0]), 
    ITEM_ARMOR_EQUIP_GENERIC(new String[0]), 
    ITEM_ARMOR_EQUIP_GOLD(new String[0]), 
    ITEM_ARMOR_EQUIP_IRON(new String[0]), 
    ITEM_ARMOR_EQUIP_LEATHER(new String[0]), 
    ITEM_ARMOR_EQUIP_NETHERITE(new String[0]), 
    ITEM_ARMOR_EQUIP_TURTLE(new String[0]), 
    ITEM_AXE_SCRAPE(new String[0]), 
    ITEM_AXE_STRIP(new String[0]), 
    ITEM_AXE_WAX_OFF(new String[0]), 
    ITEM_BONE_MEAL_USE(new String[0]), 
    ITEM_BOOK_PAGE_TURN(new String[0]), 
    ITEM_BOOK_PUT(new String[0]), 
    ITEM_BOTTLE_EMPTY(new String[0]), 
    ITEM_BOTTLE_FILL(new String[0]), 
    ITEM_BOTTLE_FILL_DRAGONBREATH(new String[0]), 
    ITEM_BRUSH_BRUSHING(new String[0]), 
    ITEM_BRUSH_BRUSHING_GENERIC(new String[0]), 
    ITEM_BRUSH_BRUSHING_GRAVEL(new String[0]), 
    ITEM_BRUSH_BRUSHING_GRAVEL_COMPLETE(new String[0]), 
    ITEM_BRUSH_BRUSHING_SAND(new String[0]), 
    ITEM_BRUSH_BRUSHING_SAND_COMPLETE(new String[0]), 
    ITEM_BRUSH_BRUSH_SAND_COMPLETED(new String[0]), 
    ITEM_BUCKET_EMPTY(new String[0]), 
    ITEM_BUCKET_EMPTY_AXOLOTL(new String[0]), 
    ITEM_BUCKET_EMPTY_FISH(new String[0]), 
    ITEM_BUCKET_EMPTY_LAVA(new String[0]), 
    ITEM_BUCKET_EMPTY_POWDER_SNOW(new String[0]), 
    ITEM_BUCKET_EMPTY_TADPOLE(new String[0]), 
    ITEM_BUCKET_FILL(new String[0]), 
    ITEM_BUCKET_FILL_AXOLOTL(new String[0]), 
    ITEM_BUCKET_FILL_FISH(new String[0]), 
    ITEM_BUCKET_FILL_LAVA(new String[0]), 
    ITEM_BUCKET_FILL_POWDER_SNOW(new String[0]), 
    ITEM_BUCKET_FILL_TADPOLE(new String[0]), 
    ITEM_BUNDLE_DROP_CONTENTS(new String[0]), 
    ITEM_BUNDLE_INSERT(new String[0]), 
    ITEM_BUNDLE_REMOVE_ONE(new String[0]), 
    ITEM_CHORUS_FRUIT_TELEPORT(new String[0]), 
    ITEM_CROP_PLANT(new String[0]), 
    ITEM_CROSSBOW_HIT(new String[0]), 
    ITEM_CROSSBOW_LOADING_END(new String[0]), 
    ITEM_CROSSBOW_LOADING_MIDDLE(new String[0]), 
    ITEM_CROSSBOW_LOADING_START(new String[0]), 
    ITEM_CROSSBOW_QUICK_CHARGE_1(new String[0]), 
    ITEM_CROSSBOW_QUICK_CHARGE_2(new String[0]), 
    ITEM_CROSSBOW_QUICK_CHARGE_3(new String[0]), 
    ITEM_CROSSBOW_SHOOT(new String[0]), 
    ITEM_DYE_USE(new String[0]), 
    ITEM_ELYTRA_FLYING(new String[0]), 
    ITEM_FIRECHARGE_USE(new String[0]), 
    ITEM_FLINTANDSTEEL_USE(new String[] { "FIRE_IGNITE" }), 
    ITEM_GLOW_INK_SAC_USE(new String[0]), 
    ITEM_GOAT_HORN_PLAY(new String[0]), 
    ITEM_GOAT_HORN_SOUND_0(new String[0]), 
    ITEM_GOAT_HORN_SOUND_1(new String[0]), 
    ITEM_GOAT_HORN_SOUND_2(new String[0]), 
    ITEM_GOAT_HORN_SOUND_3(new String[0]), 
    ITEM_GOAT_HORN_SOUND_4(new String[0]), 
    ITEM_GOAT_HORN_SOUND_5(new String[0]), 
    ITEM_GOAT_HORN_SOUND_6(new String[0]), 
    ITEM_GOAT_HORN_SOUND_7(new String[0]), 
    ITEM_HOE_TILL(new String[0]), 
    ITEM_HONEYCOMB_WAX_ON(new String[0]), 
    ITEM_HONEY_BOTTLE_DRINK(new String[0]), 
    ITEM_INK_SAC_USE(new String[0]), 
    ITEM_LODESTONE_COMPASS_LOCK(new String[0]), 
    ITEM_NETHER_WART_PLANT(new String[0]), 
    ITEM_SHIELD_BLOCK(new String[0]), 
    ITEM_SHIELD_BREAK(new String[0]), 
    ITEM_SHOVEL_FLATTEN(new String[0]), 
    ITEM_SPYGLASS_STOP_USING(new String[0]), 
    ITEM_SPYGLASS_USE(new String[0]), 
    ITEM_TOTEM_USE(new String[0]), 
    ITEM_TRIDENT_HIT(new String[0]), 
    ITEM_TRIDENT_HIT_GROUND(new String[0]), 
    ITEM_TRIDENT_RETURN(new String[0]), 
    ITEM_TRIDENT_RIPTIDE_1(new String[0]), 
    ITEM_TRIDENT_RIPTIDE_2(new String[] { "ITEM_TRIDENT_RIPTIDE_1" }), 
    ITEM_TRIDENT_RIPTIDE_3(new String[] { "ITEM_TRIDENT_RIPTIDE_1" }), 
    ITEM_TRIDENT_THROW(new String[0]), 
    ITEM_TRIDENT_THUNDER(new String[0]), 
    MUSIC_CREATIVE(new String[0]), 
    MUSIC_CREDITS(new String[0]), 
    MUSIC_DISC_11(new String[] { "RECORD_11" }), 
    MUSIC_DISC_13(new String[] { "RECORD_13" }), 
    MUSIC_DISC_5(new String[0]), 
    MUSIC_DISC_BLOCKS(new String[] { "RECORD_BLOCKS" }), 
    MUSIC_DISC_CAT(new String[] { "RECORD_CAT" }), 
    MUSIC_DISC_CHIRP(new String[] { "RECORD_CHIRP" }), 
    MUSIC_DISC_FAR(new String[] { "RECORD_FAR" }), 
    MUSIC_DISC_MALL(new String[] { "RECORD_MALL" }), 
    MUSIC_DISC_MELLOHI(new String[] { "RECORD_MELLOHI" }), 
    MUSIC_DISC_OTHERSIDE(new String[0]), 
    MUSIC_DISC_PIGSTEP(new String[0]), 
    MUSIC_DISC_RELIC(new String[0]), 
    MUSIC_DISC_STAL(new String[] { "RECORD_STAL" }), 
    MUSIC_DISC_STRAD(new String[] { "RECORD_STRAD" }), 
    MUSIC_DISC_WAIT(new String[] { "RECORD_WAIT" }), 
    MUSIC_DISC_WARD(new String[] { "RECORD_WARD" }), 
    MUSIC_DRAGON(new String[0]), 
    MUSIC_END(new String[0]), 
    MUSIC_GAME(new String[0]), 
    MUSIC_MENU(new String[0]), 
    MUSIC_NETHER_BASALT_DELTAS(new String[] { "MUSIC_NETHER" }), 
    MUSIC_NETHER_CRIMSON_FOREST(new String[0]), 
    MUSIC_NETHER_NETHER_WASTES(new String[0]), 
    MUSIC_NETHER_SOUL_SAND_VALLEY(new String[0]), 
    MUSIC_NETHER_WARPED_FOREST(new String[0]), 
    MUSIC_OVERWORLD_BADLANDS(new String[0]), 
    MUSIC_OVERWORLD_BAMBOO_JUNGLE(new String[0]), 
    MUSIC_OVERWORLD_CHERRY_GROVE(new String[0]), 
    MUSIC_OVERWORLD_DEEP_DARK(new String[0]), 
    MUSIC_OVERWORLD_DESERT(new String[0]), 
    MUSIC_OVERWORLD_DRIPSTONE_CAVES(new String[0]), 
    MUSIC_OVERWORLD_FLOWER_FOREST(new String[0]), 
    MUSIC_OVERWORLD_FOREST(new String[0]), 
    MUSIC_OVERWORLD_FROZEN_PEAKS(new String[0]), 
    MUSIC_OVERWORLD_GROVE(new String[0]), 
    MUSIC_OVERWORLD_JAGGED_PEAKS(new String[0]), 
    MUSIC_OVERWORLD_JUNGLE(new String[0]), 
    MUSIC_OVERWORLD_JUNGLE_AND_FOREST(new String[0]), 
    MUSIC_OVERWORLD_LUSH_CAVES(new String[0]), 
    MUSIC_OVERWORLD_MEADOW(new String[0]), 
    MUSIC_OVERWORLD_OLD_GROWTH_TAIGA(new String[0]), 
    MUSIC_OVERWORLD_SNOWY_SLOPES(new String[0]), 
    MUSIC_OVERWORLD_SPARSE_JUNGLE(new String[0]), 
    MUSIC_OVERWORLD_STONY_PEAKS(new String[0]), 
    MUSIC_OVERWORLD_SWAMP(new String[0]), 
    MUSIC_UNDER_WATER(new String[0]), 
    PARTICLE_SOUL_ESCAPE(new String[0]), 
    UI_BUTTON_CLICK(new String[] { "CLICK" }), 
    UI_CARTOGRAPHY_TABLE_TAKE_RESULT(new String[0]), 
    UI_LOOM_SELECT_PATTERN(new String[0]), 
    UI_LOOM_TAKE_RESULT(new String[0]), 
    UI_STONECUTTER_SELECT_RECIPE(new String[0]), 
    UI_STONECUTTER_TAKE_RESULT(new String[0]), 
    UI_TOAST_CHALLENGE_COMPLETE(new String[0]), 
    UI_TOAST_IN(new String[0]), 
    UI_TOAST_OUT(new String[0]), 
    WEATHER_RAIN(new String[] { "AMBIENCE_RAIN" }), 
    WEATHER_RAIN_ABOVE(new String[0]);
    
    public static final XSound[] VALUES;
    public static final float DEFAULT_VOLUME = 1.0f;
    public static final float DEFAULT_PITCH = 1.0f;
    private static final Pattern VALID_SOUND_KEY;
    @Nullable
    private final Sound sound;
    
    private XSound(final String[] legacies) {
        Sound bukkitSound = Data.BUKKIT_NAMES.get(this.name());
        if (bukkitSound == null) {
            for (final String legacy : legacies) {
                bukkitSound = Data.BUKKIT_NAMES.get(legacy);
                if (bukkitSound != null) {
                    break;
                }
            }
        }
        this.sound = bukkitSound;
        Data.NAMES.put(this.name(), this);
        for (final String legacy : legacies) {
            Data.NAMES.putIfAbsent(legacy, this);
        }
    }
    
    @Nonnull
    private static String format(@Nonnull final String name) {
        final int len = name.length();
        final char[] chs = new char[len];
        int count = 0;
        boolean appendUnderline = false;
        for (int i = 0; i < len; ++i) {
            final char ch = name.charAt(i);
            if (!appendUnderline && count != 0 && (ch == '-' || ch == ' ' || ch == '_') && chs[count] != '_') {
                appendUnderline = true;
            }
            else {
                boolean number = false;
                if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || (number = (ch >= '0' && ch <= '9'))) {
                    if (appendUnderline) {
                        chs[count++] = '_';
                        appendUnderline = false;
                    }
                    if (number) {
                        chs[count++] = ch;
                    }
                    else {
                        chs[count++] = (char)(ch & '_');
                    }
                }
            }
        }
        return new String(chs, 0, count);
    }
    
    @Nonnull
    public static Optional<XSound> matchXSound(@Nonnull final String sound) {
        if (sound == null || sound.isEmpty()) {
            throw new IllegalArgumentException("Cannot match XSound of a null or empty sound name");
        }
        return Optional.ofNullable((XSound)Data.NAMES.get(format(sound)));
    }
    
    @Nonnull
    public static XSound matchXSound(@Nonnull final Sound sound) {
        Objects.requireNonNull(sound, "Cannot match XSound of a null sound");
        return Objects.requireNonNull((XSound)Data.NAMES.get(sound.name()), () -> "Unsupported sound: " + sound.name());
    }
    
    private static List<String> split(@Nonnull final String str, final char separatorChar) {
        final List<String> list = new ArrayList<String>(4);
        boolean match = false;
        boolean lastMatch = false;
        final int len = str.length();
        int start = 0;
        for (int i = 0; i < len; ++i) {
            if (str.charAt(i) == separatorChar) {
                if (match) {
                    list.add(str.substring(start, i));
                    match = false;
                    lastMatch = true;
                }
                start = i + 1;
            }
            else {
                lastMatch = false;
                match = true;
            }
        }
        if (match || lastMatch) {
            list.add(str.substring(start, len));
        }
        return list;
    }
    
    @Nullable
    public static Record play(@Nullable final String sound, final Consumer<SoundPlayer> soundPlayer) {
        Record record;
        try {
            record = parse(sound);
        }
        catch (final Throwable ex) {
            return null;
        }
        if (record == null) {
            return null;
        }
        final SoundPlayer player = record.soundPlayer();
        soundPlayer.accept(player);
        player.play();
        return record;
    }
    
    @Nullable
    public static Record parse(@Nullable final String sound) {
        if (Strings.isNullOrEmpty(sound) || sound.equalsIgnoreCase("none")) {
            return null;
        }
        final List<String> split = split(sound.replace(" ", ""), ',');
        final Record record = new Record();
        String name = split.get(0);
        if (name.charAt(0) == '~') {
            name = name.substring(1);
            record.publicSound(true);
        }
        else {
            record.publicSound(false);
        }
        if (name.isEmpty()) {
            throw new IllegalArgumentException("No sound name specified: " + sound);
        }
        final int atIndex = name.indexOf(64);
        String soundName;
        if (atIndex != -1) {
            final String category = name.substring(0, atIndex);
            soundName = name.substring(atIndex + 1);
            final Category soundCategory = (Category)Enums.getIfPresent((Class)Category.class, category.toUpperCase(Locale.ENGLISH)).orNull();
            if (soundCategory == null) {
                throw new IllegalArgumentException("Unknown sound category '" + category + "' in: " + sound);
            }
            record.inCategory(soundCategory);
        }
        else {
            soundName = name;
        }
        if (soundName.isEmpty()) {
            throw new IllegalArgumentException("No sound name specified: " + name);
        }
        final Optional<XSound> soundType = matchXSound(soundName);
        if (!soundType.isPresent()) {
            if (soundName.indexOf(58) == -1) {
                throw new IllegalArgumentException("Unknown sound: " + name);
            }
            soundName = soundName.toLowerCase(Locale.ENGLISH);
            if (!XSound.VALID_SOUND_KEY.matcher(soundName).matches()) {
                throw new IllegalArgumentException("Unknown sound '" + soundName + "', invalid namespace characters: " + name);
            }
            record.withSound(soundName);
        }
        else {
            record.withSound(soundType.get());
        }
        try {
            if (split.size() > 1) {
                record.withVolume(Float.parseFloat(split.get(1)));
            }
        }
        catch (final NumberFormatException ex) {
            throw new NumberFormatException("Invalid number '" + split.get(1) + "' for sound volume '" + sound + '\'');
        }
        try {
            if (split.size() > 2) {
                record.withPitch(Float.parseFloat(split.get(2)));
            }
        }
        catch (final NumberFormatException ex) {
            throw new NumberFormatException("Invalid number '" + split.get(2) + "' for sound pitch '" + sound + '\'');
        }
        try {
            if (split.size() > 3) {
                record.withSeed(Long.parseLong(split.get(3)));
            }
        }
        catch (final NumberFormatException ex) {
            throw new NumberFormatException("Invalid number '" + split.get(3) + "' for sound seed '" + sound + '\'');
        }
        return record;
    }
    
    public static void stopMusic(@Nonnull final Player player) {
        Objects.requireNonNull(player, "Cannot stop playing musics from null player");
        final XSound[] array;
        final XSound[] musics = array = new XSound[] { XSound.MUSIC_CREATIVE, XSound.MUSIC_CREDITS, XSound.MUSIC_DISC_11, XSound.MUSIC_DISC_13, XSound.MUSIC_DISC_BLOCKS, XSound.MUSIC_DISC_CAT, XSound.MUSIC_DISC_CHIRP, XSound.MUSIC_DISC_FAR, XSound.MUSIC_DISC_MALL, XSound.MUSIC_DISC_MELLOHI, XSound.MUSIC_DISC_STAL, XSound.MUSIC_DISC_STRAD, XSound.MUSIC_DISC_WAIT, XSound.MUSIC_DISC_WARD, XSound.MUSIC_DRAGON, XSound.MUSIC_END, XSound.MUSIC_GAME, XSound.MUSIC_MENU, XSound.MUSIC_NETHER_BASALT_DELTAS, XSound.MUSIC_UNDER_WATER, XSound.MUSIC_NETHER_CRIMSON_FOREST, XSound.MUSIC_NETHER_WARPED_FOREST };
        for (final XSound music : array) {
            final Sound sound = music.parseSound();
            if (sound != null) {
                player.stopSound(sound);
            }
        }
    }
    
    @Nonnull
    public static BukkitTask playAscendingNote(@Nonnull final Plugin plugin, @Nonnull final Player player, @Nonnull final Entity playTo, @Nonnull final Instrument instrument, final int ascendLevel, final int delay) {
        Objects.requireNonNull(player, "Cannot play note from null player");
        Objects.requireNonNull(playTo, "Cannot play note to null entity");
        if (ascendLevel <= 0) {
            throw new IllegalArgumentException("Note ascend level cannot be lower than 1");
        }
        if (ascendLevel > 7) {
            throw new IllegalArgumentException("Note ascend level cannot be greater than 7");
        }
        if (delay <= 0) {
            throw new IllegalArgumentException("Delay ticks must be at least 1");
        }
        return new BukkitRunnable() {
            int repeating = ascendLevel;
            
            public void run() {
                player.playNote(playTo.getLocation(), instrument, Note.natural(1, Note.Tone.values()[ascendLevel - this.repeating]));
                if (this.repeating-- == 0) {
                    this.cancel();
                }
            }
        }.runTaskTimerAsynchronously(plugin, 0L, (long)delay);
    }
    
    @Override
    public String toString() {
        return Arrays.stream(this.name().split("_")).map(t -> t.charAt(0) + t.substring(1).toLowerCase()).collect((Collector<? super Object, ?, String>)Collectors.joining(" "));
    }
    
    @Nullable
    public Sound parseSound() {
        return this.sound;
    }
    
    public boolean isSupported() {
        return this.parseSound() != null;
    }
    
    @Nullable
    public XSound or(@Nullable final XSound alternateSound) {
        return this.isSupported() ? this : alternateSound;
    }
    
    @Nonnull
    @Deprecated
    public BukkitTask playRepeatedly(@Nonnull final Plugin plugin, @Nonnull final Entity entity, final float volume, final float pitch, final int repeat, final int delay) {
        return this.playRepeatedly(plugin, Collections.singleton(entity), volume, pitch, repeat, delay);
    }
    
    @Nonnull
    @Deprecated
    public BukkitTask playRepeatedly(@Nonnull final Plugin plugin, @Nonnull final Iterable<? extends Entity> entities, final float volume, final float pitch, final int repeat, final int delay) {
        Objects.requireNonNull(plugin, "Cannot play repeating sound from null plugin");
        Objects.requireNonNull(entities, "Cannot play repeating sound at null locations");
        if (repeat <= 0) {
            throw new IllegalArgumentException("Cannot repeat playing sound " + repeat + " times");
        }
        if (delay <= 0) {
            throw new IllegalArgumentException("Delay ticks must be at least 1");
        }
        return new BukkitRunnable() {
            int repeating = repeat;
            
            public void run() {
                for (final Entity entity : entities) {
                    XSound.this.play(entity.getLocation(), volume, pitch);
                }
                if (this.repeating-- == 0) {
                    this.cancel();
                }
            }
        }.runTaskTimer(plugin, 0L, (long)delay);
    }
    
    public void stopSound(@Nonnull final Player player) {
        Objects.requireNonNull(player, "Cannot stop playing sound from null player");
        final Sound sound = this.parseSound();
        if (sound != null) {
            player.stopSound(sound);
        }
    }
    
    @Nullable
    @Deprecated
    public static Record play(@Nonnull final Location location, @Nullable final String sound) {
        Objects.requireNonNull(location, "Cannot play sound to null location");
        return play(sound, x -> x.atLocation(location));
    }
    
    public void play(@Nonnull final Entity entity) {
        Objects.requireNonNull(entity, "Cannot play sound for null entity");
        final SoundPlayer soundPlayer = this.record().soundPlayer();
        if (entity instanceof Player) {
            soundPlayer.forPlayers((Player)entity);
        }
        else if (entity instanceof LivingEntity) {
            soundPlayer.atLocation(((LivingEntity)entity).getEyeLocation());
        }
        else {
            soundPlayer.atLocation(entity.getLocation());
        }
        soundPlayer.play();
    }
    
    @Deprecated
    public void play(@Nonnull final Entity entity, final float volume, final float pitch) {
        Objects.requireNonNull(entity, "Cannot play sound to a null entity");
        if (entity instanceof Player) {
            final Sound sound = this.parseSound();
            if (sound != null) {
                ((Player)entity).playSound(entity.getLocation(), sound, volume, pitch);
            }
        }
        else {
            this.play(entity.getLocation(), volume, pitch);
        }
    }
    
    public void play(@Nonnull final Location location) {
        Objects.requireNonNull(location, "Cannot play sound at null location");
        this.record().soundPlayer().atLocation(location).play();
    }
    
    @Deprecated
    public void play(@Nonnull final Location location, final float volume, final float pitch) {
        Objects.requireNonNull(location, "Cannot play sound to null location");
        final Sound sound = this.parseSound();
        if (sound != null) {
            location.getWorld().playSound(location, sound, volume, pitch);
        }
    }
    
    public Record record() {
        return new Record().withSound(this);
    }
    
    static {
        VALUES = values();
        VALID_SOUND_KEY = Pattern.compile("(?<namespace>[a-z0-9._-]+):(?<key>[a-z0-9/._-]+)");
    }
    
    public enum Category
    {
        MASTER, 
        MUSIC, 
        RECORDS, 
        WEATHER, 
        BLOCKS, 
        HOSTILE, 
        NEUTRAL, 
        PLAYERS, 
        AMBIENT, 
        VOICE;
        
        private final Object bukkitObject;
        
        public boolean isSupported() {
            return this.bukkitObject != null;
        }
        
        private static <T> T cast(final Object any) {
            return (T)any;
        }
        
        private Category() {
            Object sc = null;
            try {
                sc = Enums.getIfPresent((Class)cast(Class.forName("org.bukkit.SoundCategory")), this.name()).orNull();
            }
            catch (final ClassNotFoundException ex) {}
            this.bukkitObject = sc;
        }
        
        public Object getBukkitObject() {
            return this.bukkitObject;
        }
    }
    
    private static final class Data
    {
        private static final WeakHashMap<String, Sound> BUKKIT_NAMES;
        private static final Map<String, XSound> NAMES;
        
        static {
            BUKKIT_NAMES = new WeakHashMap<String, Sound>();
            NAMES = new HashMap<String, XSound>();
            for (final Sound sound : Sound.values()) {
                Data.BUKKIT_NAMES.put(sound.name(), sound);
            }
        }
    }
    
    public static class SoundPlayer
    {
        private static final byte SUPPORTED_METHOD_LEVEL;
        public Record record;
        public Set<UUID> players;
        public Set<UUID> heard;
        @Nullable
        public Location location;
        
        public SoundPlayer(final Record record) {
            this.players = new HashSet<UUID>(10);
            this.heard = new HashSet<UUID>();
            this.withRecord(record);
        }
        
        public SoundPlayer withRecord(final Record record) {
            this.record = Objects.requireNonNull(record, "Cannot play a null record");
            return this;
        }
        
        public SoundPlayer forPlayers(@Nullable final Player... players) {
            this.players.clear();
            if (players != null && players.length > 0) {
                this.players.addAll(Arrays.stream(players).map((Function<? super Player, ?>)Entity::getUniqueId).collect((Collector<? super Object, ?, Collection<? extends UUID>>)Collectors.toSet()));
            }
            return this;
        }
        
        public SoundPlayer atLocation(@Nullable final Location location) {
            this.location = location;
            return this;
        }
        
        public SoundPlayer forPlayers(@Nullable final Collection<Player> players) {
            this.players.clear();
            this.players.addAll(players.stream().map((Function<? super Player, ?>)Entity::getUniqueId).collect((Collector<? super Object, ?, Collection<? extends UUID>>)Collectors.toList()));
            return this;
        }
        
        public Collection<Player> getHearingPlayers() {
            if (this.record.publicSound || this.players.isEmpty()) {
                Location loc;
                if (this.location == null) {
                    if (this.players.size() != 1) {
                        throw new IllegalStateException("Cannot play public sound when no location is specified: " + this);
                    }
                    final Player player = Bukkit.getPlayer((UUID)this.players.iterator().next());
                    if (player == null) {
                        return new ArrayList<Player>();
                    }
                    loc = player.getEyeLocation();
                }
                else {
                    loc = this.location;
                }
                return getHearingPlayers(loc, this.record.volume);
            }
            return toOnlinePlayers(this.players, Collectors.toList());
        }
        
        public static Collection<Player> getHearingPlayers(final Location location, double volume) {
            volume = ((volume > 1.0) ? (16.0 * volume) : 16.0);
            final double powerVolume = volume * volume;
            final List<Player> playersInWorld = location.getWorld().getPlayers();
            final List<Player> hearing = new ArrayList<Player>(playersInWorld.size());
            final double x = location.getX();
            final double y = location.getY();
            final double z = location.getZ();
            for (final Player player : playersInWorld) {
                final Location loc = player.getLocation();
                final double deltaX = x - loc.getX();
                final double deltaY = y - loc.getY();
                final double deltaZ = z - loc.getZ();
                final double length = deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ;
                if (length < powerVolume) {
                    hearing.add(player);
                }
            }
            return hearing;
        }
        
        public void play() {
            Location loc;
            if (this.location == null) {
                if (this.players.size() != 1) {
                    throw new IllegalStateException("Cannot play sound when there is no location available");
                }
                final UUID first = this.players.iterator().next();
                final Player player = Bukkit.getPlayer(first);
                if (player == null) {
                    return;
                }
                loc = player.getEyeLocation();
            }
            else {
                loc = this.location;
            }
            this.play(loc);
        }
        
        public void play(@Nonnull final Location updatedLocation) {
            final Collection<Player> hearing = this.getHearingPlayers();
            this.heard = hearing.stream().map((Function<? super Player, ?>)Entity::getUniqueId).collect((Collector<? super Object, ?, Set<UUID>>)Collectors.toSet());
            if (hearing.isEmpty()) {
                return;
            }
            this.play(hearing, updatedLocation);
        }
        
        private static <A, R> R toOnlinePlayers(final Collection<UUID> players, final Collector<Player, A, R> collector) {
            return players.stream().map((Function<? super UUID, ?>)Bukkit::getPlayer).filter(Objects::nonNull).collect((Collector<? super Object, A, R>)collector);
        }
        
        public void play(final Collection<Player> players, @Nonnull final Location updatedLocation) {
            Objects.requireNonNull(updatedLocation, "Cannot play sound at null location");
            final Sound objSound = (this.record.sound instanceof XSound) ? ((XSound)this.record.sound).parseSound() : null;
            final String strSound = (this.record.sound instanceof String) ? ((String)this.record.sound) : null;
            for (final Player player : players) {
                switch (SoundPlayer.SUPPORTED_METHOD_LEVEL) {
                    case 3: {
                        if (objSound != null) {
                            player.playSound(updatedLocation, objSound, (SoundCategory)this.record.category.getBukkitObject(), this.record.volume, this.record.pitch, this.record.generateSeed());
                            continue;
                        }
                        player.playSound(updatedLocation, strSound, (SoundCategory)this.record.category.getBukkitObject(), this.record.volume, this.record.pitch, this.record.generateSeed());
                        continue;
                    }
                    case 2: {
                        if (objSound != null) {
                            player.playSound(updatedLocation, objSound, (SoundCategory)this.record.category.getBukkitObject(), this.record.volume, this.record.pitch);
                            continue;
                        }
                        player.playSound(updatedLocation, strSound, (SoundCategory)this.record.category.getBukkitObject(), this.record.volume, this.record.pitch);
                        continue;
                    }
                    case 1: {
                        if (objSound != null) {
                            player.playSound(updatedLocation, objSound, this.record.volume, this.record.pitch);
                            continue;
                        }
                        player.playSound(updatedLocation, strSound, this.record.volume, this.record.pitch);
                        continue;
                    }
                    default: {
                        throw new IllegalStateException("Unknown format: " + SoundPlayer.SUPPORTED_METHOD_LEVEL);
                    }
                }
            }
        }
        
        public void stopSound() {
            if (this.heard == null || this.heard.isEmpty()) {
                return;
            }
            final List<Player> heardOnline = toOnlinePlayers(this.heard, Collectors.toList());
            heardOnline.forEach(x -> {
                if (this.record.sound instanceof XSound) {
                    x.stopSound(((XSound)this.record.sound).parseSound());
                }
                else {
                    x.stopSound((String)this.record.sound);
                }
            });
        }
        
        static {
            byte level;
            try {
                Player.class.getDeclaredMethod("playSound", Location.class, String.class, SoundCategory.class, Float.TYPE, Float.TYPE, Long.TYPE);
                level = 3;
            }
            catch (final Throwable e) {
                try {
                    Player.class.getDeclaredMethod("playSound", Location.class, String.class, SoundCategory.class, Float.TYPE, Float.TYPE);
                    level = 2;
                }
                catch (final Throwable ee) {
                    try {
                        Player.class.getDeclaredMethod("playSound", Location.class, Sound.class, Float.TYPE, Float.TYPE);
                        level = 1;
                    }
                    catch (final Throwable eee) {
                        throw new RuntimeException("None of sound methods are supported", eee);
                    }
                }
            }
            SUPPORTED_METHOD_LEVEL = level;
        }
    }
    
    public static class Record implements Cloneable
    {
        private static final Random RANDOM;
        private Object sound;
        @Nonnull
        private Category category;
        @Nullable
        private Long seed;
        private float volume;
        private float pitch;
        private boolean publicSound;
        
        public Record() {
            this.category = Category.MASTER;
            this.volume = 1.0f;
            this.pitch = 1.0f;
        }
        
        @Nullable
        public Long getSeed() {
            return this.seed;
        }
        
        public Object getSound() {
            return this.sound;
        }
        
        @Nonnull
        public Category getCategory() {
            return this.category;
        }
        
        public float getVolume() {
            return this.volume;
        }
        
        public float getPitch() {
            return this.pitch;
        }
        
        public Record inCategory(final Category category) {
            this.category = Objects.requireNonNull(category, "Sound category cannot be null");
            return this;
        }
        
        public SoundPlayer soundPlayer() {
            return new SoundPlayer(this);
        }
        
        public Record withSound(@Nonnull final XSound sound) {
            Objects.requireNonNull(sound, "Cannot play a null sound");
            this.sound = sound;
            return this;
        }
        
        public Record withSound(@Nonnull String sound) {
            Objects.requireNonNull(sound, "Cannot play a null sound");
            sound = sound.toLowerCase(Locale.ENGLISH);
            if (sound.indexOf(58) < 0) {
                throw new IllegalArgumentException("Raw sound name doesn't contain both namespace and key: " + sound);
            }
            this.sound = sound;
            return this;
        }
        
        public long generateSeed() {
            return (this.seed == null) ? Record.RANDOM.nextLong() : this.seed;
        }
        
        public Record withVolume(final float volume) {
            this.volume = volume;
            return this;
        }
        
        public Record publicSound(final boolean publicSound) {
            this.publicSound = publicSound;
            return this;
        }
        
        public Record withPitch(final float pitch) {
            this.pitch = pitch;
            return this;
        }
        
        public Record withSeed(final Long seed) {
            this.seed = seed;
            return this;
        }
        
        public String rebuild() {
            String str = "";
            if (this.publicSound) {
                str += "~";
            }
            if (this.category != Category.MASTER) {
                str += this.category.name();
            }
            str = str + this.sound + ", " + this.volume + ", " + this.pitch;
            if (this.seed != null) {
                str = str + ", " + this.seed;
            }
            return str;
        }
        
        @Override
        public String toString() {
            return "Record{sound=" + this.sound + ", category=" + this.category + ", seed=" + this.seed + ", volume=" + this.volume + ", pitch=" + this.pitch + ", publicSound=" + this.publicSound + '}';
        }
        
        public Record clone() {
            final Record record = new Record();
            record.sound = this.sound;
            record.volume = this.volume;
            record.pitch = this.pitch;
            record.publicSound = this.publicSound;
            record.seed = this.seed;
            return record;
        }
        
        static {
            RANDOM = new Random();
        }
    }
}
