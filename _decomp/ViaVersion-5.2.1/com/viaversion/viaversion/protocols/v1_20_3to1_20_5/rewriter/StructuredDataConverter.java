// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.rewriter;

import com.viaversion.viaversion.api.minecraft.item.data.Unbreakable;
import com.viaversion.viaversion.api.minecraft.item.data.DyedColor;
import com.viaversion.viaversion.api.minecraft.item.data.WrittenBook;
import com.viaversion.viaversion.api.minecraft.item.data.LodestoneTracker;
import com.viaversion.viaversion.api.minecraft.item.data.Fireworks;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.minecraft.item.data.PotDecorations;
import com.viaversion.viaversion.api.minecraft.item.data.PotionContents;
import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrim;
import com.viaversion.viaversion.api.minecraft.item.data.BlockStateProperties;
import com.viaversion.viaversion.util.Unit;
import com.viaversion.viaversion.api.minecraft.item.data.ToolProperties;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Enchantments1_20_5;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap;
import com.viaversion.viaversion.api.minecraft.item.data.Enchantments;
import com.viaversion.viaversion.api.minecraft.data.StructuredData;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.item.data.StatePropertyMatcher;
import com.viaversion.viaversion.api.minecraft.item.data.BlockPredicate;
import com.viaversion.viaversion.api.minecraft.item.data.AdventureModePredicate;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.Protocol1_20_3To1_20_5;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.minecraft.item.data.ToolRule;
import com.viaversion.viaversion.api.minecraft.item.data.FoodProperties1_20_5;
import com.viaversion.viaversion.api.minecraft.item.data.BannerPatternLayer;
import com.viaversion.viaversion.api.minecraft.item.data.SuspiciousStewEffect;
import com.viaversion.viaversion.api.minecraft.item.data.PotionEffectData;
import com.viaversion.viaversion.api.minecraft.item.data.PotionEffect;
import com.viaversion.viaversion.api.minecraft.item.data.Bee;
import com.viaversion.viaversion.api.minecraft.GameProfile;
import com.viaversion.viaversion.api.minecraft.item.data.FireworkExplosion;
import com.viaversion.viaversion.api.minecraft.item.data.FilterableComponent;
import com.viaversion.viaversion.api.minecraft.item.data.FilterableString;
import java.util.Iterator;
import com.viaversion.viaversion.api.minecraft.item.data.AttributeModifiers1_20_5;
import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrimPattern;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrimMaterial;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage.ArmorTrimStorage;
import com.viaversion.viaversion.api.minecraft.item.data.BannerPattern;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.BannerPatterns1_20_5;
import java.util.Arrays;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage.BannerPatternStorage;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.PotionEffects1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Potions1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Instruments1_20_3;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.minecraft.item.data.Instrument1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.MapDecorations1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.EquipmentSlots1_20_5;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.viaversion.util.UUIDUtil;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Attributes1_20_5;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import java.util.List;
import com.viaversion.nbt.tag.ListTag;
import java.util.Collections;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.libs.fastutil.objects.Reference2ObjectOpenHashMap;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import java.util.Map;

public final class StructuredDataConverter
{
    static final int HIDE_ENCHANTMENTS = 1;
    static final int HIDE_ATTRIBUTES = 2;
    static final int HIDE_UNBREAKABLE = 4;
    static final int HIDE_CAN_DESTROY = 8;
    static final int HIDE_CAN_PLACE_ON = 16;
    static final int HIDE_ADDITIONAL = 32;
    static final int HIDE_DYE_COLOR = 64;
    static final int HIDE_ARMOR_TRIM = 128;
    private static final String BACKUP_TAG_KEY = "VV|DataComponents";
    private static final String ITEM_BACKUP_TAG_KEY = "VV|Id";
    private final Map<StructuredDataKey<?>, DataConverter<?>> rewriters;
    private final boolean backupInconvertibleData;
    
    public StructuredDataConverter(final boolean backupInconvertibleData) {
        this.rewriters = new Reference2ObjectOpenHashMap<StructuredDataKey<?>, DataConverter<?>>();
        this.backupInconvertibleData = backupInconvertibleData;
        this.register(StructuredDataKey.CUSTOM_DATA, (data, tag) -> {});
        this.register(StructuredDataKey.DAMAGE, (data, tag) -> tag.putInt("Damage", data));
        this.register(StructuredDataKey.UNBREAKABLE, (data, tag) -> {
            tag.putBoolean("Unbreakable", true);
            if (!data.showInTooltip()) {
                this.putHideFlag(tag, 4);
            }
            return;
        });
        this.register(StructuredDataKey.CUSTOM_NAME, (data, tag) -> getDisplayTag(tag).putString("Name", ComponentUtil.tagToJsonString(data)));
        this.register(StructuredDataKey.ITEM_NAME, (data, tag) -> {
            final CompoundTag displayTag = getDisplayTag(tag);
            if (!displayTag.contains("Name")) {
                final CompoundTag name = new CompoundTag();
                name.putBoolean("italic", false);
                name.putString("text", "");
                name.put("extra", new ListTag<Object>(Collections.singletonList(data)));
                displayTag.putString("Name", ComponentUtil.tagToJsonString(name));
            }
            return;
        });
        this.register(StructuredDataKey.LORE, (data, tag) -> {
            final ListTag<StringTag> lore = new ListTag<StringTag>(StringTag.class);
            int i = 0;
            for (int length = data.length; i < length; ++i) {
                final Tag loreEntry = data[i];
                lore.add(new StringTag(ComponentUtil.tagToJsonString(loreEntry)));
            }
            getDisplayTag(tag).put("Lore", lore);
            return;
        });
        this.register(StructuredDataKey.ENCHANTMENTS, (data, tag) -> this.convertEnchantments(data, tag, false));
        this.register(StructuredDataKey.STORED_ENCHANTMENTS, (data, tag) -> this.convertEnchantments(data, tag, true));
        this.register(StructuredDataKey.ATTRIBUTE_MODIFIERS1_20_5, (data, tag) -> {
            final ListTag<CompoundTag> modifiers = new ListTag<CompoundTag>(CompoundTag.class);
            for (int j = 0; j < data.modifiers().length; ++j) {
                final AttributeModifiers1_20_5.AttributeModifier modifier = data.modifiers()[j];
                final String identifier = Attributes1_20_5.idToKey(modifier.attribute());
                if (identifier != null) {
                    final CompoundTag modifierTag = new CompoundTag();
                    modifierTag.put("UUID", new IntArrayTag(UUIDUtil.toIntArray(modifier.modifier().uuid())));
                    modifierTag.putString("AttributeName", identifier.equals("generic.jump_strength") ? "horse.jump_strength" : identifier);
                    modifierTag.putString("Name", modifier.modifier().name());
                    modifierTag.putDouble("Amount", modifier.modifier().amount());
                    if (modifier.slotType() != 0) {
                        modifierTag.putString("Slot", EquipmentSlots1_20_5.idToKey(modifier.slotType()));
                    }
                    modifierTag.putInt("Operation", modifier.modifier().operation());
                    modifiers.add(modifierTag);
                }
            }
            tag.put("AttributeModifiers", modifiers);
            if (!data.showInTooltip()) {
                this.putHideFlag(tag, 2);
            }
            return;
        });
        this.register(StructuredDataKey.CUSTOM_MODEL_DATA1_20_5, (data, tag) -> tag.putInt("CustomModelData", data));
        this.register(StructuredDataKey.HIDE_ADDITIONAL_TOOLTIP, (data, tag) -> this.putHideFlag(tag, 32));
        this.register(StructuredDataKey.REPAIR_COST, (data, tag) -> tag.putInt("RepairCost", data));
        this.register(StructuredDataKey.DYED_COLOR, (data, tag) -> {
            getDisplayTag(tag).putInt("color", data.rgb());
            if (!data.showInTooltip()) {
                this.putHideFlag(tag, 64);
            }
            return;
        });
        this.register(StructuredDataKey.MAP_COLOR, (data, tag) -> getDisplayTag(tag).putInt("MapColor", data));
        this.register(StructuredDataKey.MAP_ID, (data, tag) -> tag.putInt("map", data));
        this.register(StructuredDataKey.MAP_DECORATIONS, (data, tag) -> {
            final ListTag<CompoundTag> decorations = new ListTag<CompoundTag>(CompoundTag.class);
            data.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<String, Tag> entry = iterator.next();
                final CompoundTag decorationTag = entry.getValue();
                final int id = MapDecorations1_20_5.keyToId(decorationTag.getString("type"));
                if (id == -1) {
                    continue;
                }
                else {
                    final CompoundTag convertedDecoration = new CompoundTag();
                    convertedDecoration.putString("id", entry.getKey());
                    convertedDecoration.putInt("type", id);
                    convertedDecoration.putDouble("x", decorationTag.getDouble("x"));
                    convertedDecoration.putDouble("z", decorationTag.getDouble("z"));
                    convertedDecoration.putFloat("rot", decorationTag.getFloat("rotation"));
                    decorations.add(convertedDecoration);
                }
            }
            tag.put("Decorations", decorations);
            return;
        });
        this.register(StructuredDataKey.WRITABLE_BOOK_CONTENT, (data, tag) -> {
            final ListTag<StringTag> pages = new ListTag<StringTag>(StringTag.class);
            final CompoundTag filteredPages = new CompoundTag();
            for (int k = 0; k < data.length; ++k) {
                final FilterableString page = data[k];
                pages.add(new StringTag(page.raw()));
                if (page.filtered() != null) {
                    filteredPages.putString(Integer.toString(k), page.filtered());
                }
            }
            tag.put("pages", pages);
            tag.put("filtered_pages", filteredPages);
            return;
        });
        this.register(StructuredDataKey.WRITTEN_BOOK_CONTENT, (data, tag) -> {
            final ListTag<StringTag> pages2 = new ListTag<StringTag>(StringTag.class);
            final CompoundTag filteredPages2 = new CompoundTag();
            for (int l = 0; l < data.pages().length; ++l) {
                final FilterableComponent page2 = data.pages()[l];
                pages2.add(new StringTag(ComponentUtil.tagToJsonString(page2.raw())));
                if (page2.filtered() != null) {
                    filteredPages2.putString(Integer.toString(l), ComponentUtil.tagToJsonString(page2.filtered()));
                }
            }
            tag.put("pages", pages2);
            tag.put("filtered_pages", filteredPages2);
            tag.putString("author", data.author());
            tag.putInt("generation", data.generation());
            tag.putBoolean("resolved", data.resolved());
            tag.putString("title", data.title().raw());
            if (data.title().filtered() != null) {
                tag.putString("filtered_title", data.title().filtered());
            }
            return;
        });
        this.register(StructuredDataKey.BASE_COLOR, (data, tag) -> getBlockEntityTag(tag).putInt("Base", data));
        this.register(StructuredDataKey.CHARGED_PROJECTILES1_20_5, (connection, data, tag) -> {
            this.convertItemList(connection, data, tag, "ChargedProjectiles");
            if (data.length != 0) {
                tag.putBoolean("Charged", true);
            }
            return;
        });
        this.register(StructuredDataKey.BUNDLE_CONTENTS1_20_5, (connection, data, tag) -> this.convertItemList(connection, data, tag, "Items"));
        this.register(StructuredDataKey.LODESTONE_TRACKER, (data, tag) -> {
            tag.putBoolean("LodestoneTracked", data.tracked());
            if (data.position() != null) {
                final CompoundTag positionTag = new CompoundTag();
                positionTag.putInt("X", data.position().x());
                positionTag.putInt("Y", data.position().y());
                positionTag.putInt("Z", data.position().z());
                tag.put("LodestonePos", positionTag);
                tag.putString("LodestoneDimension", data.position().dimension());
            }
            else {
                tag.putString("LodestoneDimension", "viaversion:viaversion");
            }
            return;
        });
        this.register(StructuredDataKey.FIREWORKS, (data, tag) -> {
            final CompoundTag fireworksTag = new CompoundTag();
            fireworksTag.putByte("Flight", (byte)data.flightDuration());
            tag.put("Fireworks", fireworksTag);
            if (data.explosions().length > 0) {
                final ListTag<CompoundTag> explosionsTag = new ListTag<CompoundTag>(CompoundTag.class);
                data.explosions();
                final FireworkExplosion[] array;
                int n = 0;
                for (int length2 = array.length; n < length2; ++n) {
                    final FireworkExplosion explosion = array[n];
                    explosionsTag.add(this.convertExplosion(explosion));
                }
                fireworksTag.put("Explosions", explosionsTag);
            }
            return;
        });
        this.register(StructuredDataKey.FIREWORK_EXPLOSION, (data, tag) -> tag.put("Explosion", this.convertExplosion(data)));
        this.register(StructuredDataKey.PROFILE, (data, tag) -> {
            if (data.name() != null && data.id() == null && data.properties().length == 0) {
                tag.putString("SkullOwner", data.name());
                return;
            }
            else {
                final CompoundTag profileTag = new CompoundTag();
                tag.put("SkullOwner", profileTag);
                if (data.name() != null) {
                    profileTag.putString("Name", data.name());
                }
                if (data.id() != null) {
                    profileTag.put("Id", new IntArrayTag(UUIDUtil.toIntArray(data.id())));
                }
                final CompoundTag propertiesTag = new CompoundTag();
                data.properties();
                final GameProfile.Property[] array2;
                int n2 = 0;
                for (int length3 = array2.length; n2 < length3; ++n2) {
                    final GameProfile.Property property = array2[n2];
                    final ListTag<CompoundTag> values = new ListTag<CompoundTag>(CompoundTag.class);
                    final CompoundTag propertyTag = new CompoundTag();
                    propertyTag.putString("Value", property.value());
                    if (property.signature() != null) {
                        propertyTag.putString("Signature", property.signature());
                    }
                    values.add(propertyTag);
                    propertiesTag.put(property.name(), values);
                }
                profileTag.put("Properties", propertiesTag);
                return;
            }
        });
        this.register(StructuredDataKey.INSTRUMENT1_20_5, (data, tag) -> {
            if (!data.hasId()) {
                if (backupInconvertibleData) {
                    final CompoundTag backupTag = new CompoundTag();
                    final Instrument1_20_5 instrument = data.value();
                    if (instrument.soundEvent().hasId()) {
                        backupTag.putInt("sound_event", instrument.soundEvent().id());
                    }
                    else {
                        final CompoundTag soundEventTag = new CompoundTag();
                        final SoundEvent soundEvent = instrument.soundEvent().value();
                        soundEventTag.putString("identifier", soundEvent.identifier());
                        if (soundEvent.fixedRange() != null) {
                            soundEventTag.putFloat("fixed_range", soundEvent.fixedRange());
                        }
                        backupTag.put("sound_event", soundEventTag);
                    }
                    backupTag.putInt("use_duration", instrument.useDuration());
                    backupTag.putFloat("range", instrument.range());
                    getBackupTag(tag).put("instrument", backupTag);
                }
                return;
            }
            else {
                final String identifier2 = Instruments1_20_3.idToKey(data.id());
                if (identifier2 != null) {
                    tag.putString("instrument", identifier2);
                }
                return;
            }
        });
        this.register(StructuredDataKey.BEES, (data, tag) -> {
            final ListTag<CompoundTag> bees = new ListTag<CompoundTag>(CompoundTag.class);
            int n3 = 0;
            for (int length4 = data.length; n3 < length4; ++n3) {
                final Bee bee = data[n3];
                final CompoundTag beeTag = new CompoundTag();
                beeTag.put("EntityData", bee.entityData());
                beeTag.putInt("TicksInHive", bee.ticksInHive());
                beeTag.putInt("MinOccupationTicks", bee.minTicksInHive());
                bees.add(beeTag);
            }
            this.getBlockEntityTag(tag, "beehive").put("Bees", bees);
            return;
        });
        this.register(StructuredDataKey.LOCK, (data, tag) -> getBlockEntityTag(tag).put("Lock", data));
        this.register(StructuredDataKey.NOTE_BLOCK_SOUND, (data, tag) -> this.getBlockEntityTag(tag, "player_head").putString("note_block_sound", data));
        this.register(StructuredDataKey.POT_DECORATIONS, (data, tag) -> {
            IntArrayTag originalSherds = null;
            final ListTag<StringTag> sherds = new ListTag<StringTag>(StringTag.class);
            data.itemIds();
            final int[] array3;
            int n4 = 0;
            for (int length5 = array3.length; n4 < length5; ++n4) {
                final int id2 = array3[n4];
                final String name2 = this.toMappedItemName(id2);
                if (name2.isEmpty()) {
                    if (backupInconvertibleData && originalSherds == null) {
                        originalSherds = new IntArrayTag(data.itemIds());
                    }
                }
                else {
                    sherds.add(new StringTag(name2));
                }
            }
            if (originalSherds != null) {
                getBackupTag(tag).put("pot_decorations", originalSherds);
            }
            this.getBlockEntityTag(tag, "decorated_pot").put("sherds", sherds);
            return;
        });
        this.register(StructuredDataKey.CREATIVE_SLOT_LOCK, (data, tag) -> tag.put("CustomCreativeLock", new CompoundTag()));
        this.register(StructuredDataKey.DEBUG_STICK_STATE, (data, tag) -> tag.put("DebugProperty", data));
        this.register(StructuredDataKey.RECIPES, (data, tag) -> tag.put("Recipes", data));
        this.register(StructuredDataKey.ENTITY_DATA, (data, tag) -> tag.put("EntityTag", data));
        this.register(StructuredDataKey.BUCKET_ENTITY_DATA, (data, tag) -> {
            final String[] mob_TAGS = BlockItemPacketRewriter1_20_5.MOB_TAGS;
            int n5 = 0;
            for (int length6 = mob_TAGS.length; n5 < length6; ++n5) {
                final String mobTagName = mob_TAGS[n5];
                if (data.contains(mobTagName)) {
                    tag.put(mobTagName, data.get(mobTagName));
                }
            }
            return;
        });
        this.register(StructuredDataKey.BLOCK_ENTITY_DATA, (data, tag) -> {
            final CompoundTag blockEntityTag = tag.getCompoundTag("BlockEntityTag");
            if (blockEntityTag != null) {
                blockEntityTag.putAll(data);
            }
            else {
                tag.put("BlockEntityTag", data);
            }
            return;
        });
        this.register(StructuredDataKey.CONTAINER_LOOT, (data, tag) -> {
            final Tag lootTable = data.get("loot_table");
            if (lootTable != null) {
                getBlockEntityTag(tag).put("LootTable", lootTable);
            }
            final Tag lootTableSeed = data.get("loot_table_seed");
            if (lootTableSeed != null) {
                getBlockEntityTag(tag).put("LootTableSeed", lootTableSeed);
            }
            return;
        });
        this.register(StructuredDataKey.ENCHANTMENT_GLINT_OVERRIDE, (data, tag) -> {
            if (backupInconvertibleData) {
                getBackupTag(tag).putBoolean("enchantment_glint_override", data);
            }
            if (!data) {
                return;
            }
            else {
                ListTag<CompoundTag> enchantmentsTag = tag.getListTag("Enchantments", CompoundTag.class);
                if (enchantmentsTag == null) {
                    enchantmentsTag = new ListTag<CompoundTag>(CompoundTag.class);
                    tag.put("Enchantments", enchantmentsTag);
                }
                else if (!enchantmentsTag.isEmpty()) {
                    return;
                }
                final CompoundTag invalidEnchantment = new CompoundTag();
                invalidEnchantment.putString("id", "");
                enchantmentsTag.add(invalidEnchantment);
                return;
            }
        });
        this.register(StructuredDataKey.POTION_CONTENTS1_20_5, (data, tag) -> {
            if (data.potion() != null) {
                final String potion = Potions1_20_5.idToKey(data.potion());
                if (potion != null) {
                    tag.putString("Potion", potion);
                }
            }
            if (data.customColor() != null) {
                tag.putInt("CustomPotionColor", data.customColor());
            }
            final ListTag<CompoundTag> customPotionEffectsTag = new ListTag<CompoundTag>(CompoundTag.class);
            data.customEffects();
            final PotionEffect[] array4;
            int n6 = 0;
            for (int length7 = array4.length; n6 < length7; ++n6) {
                final PotionEffect effect = array4[n6];
                final CompoundTag effectTag = new CompoundTag();
                final String id3 = PotionEffects1_20_5.idToKey(effect.effect());
                if (id3 != null) {
                    effectTag.putString("id", id3);
                }
                final PotionEffectData details = effect.effectData();
                effectTag.putByte("amplifier", (byte)details.amplifier());
                effectTag.putInt("duration", details.duration());
                effectTag.putBoolean("ambient", details.ambient());
                effectTag.putBoolean("show_particles", details.showParticles());
                effectTag.putBoolean("show_icon", details.showIcon());
                customPotionEffectsTag.add(effectTag);
            }
            tag.put("custom_potion_effects", customPotionEffectsTag);
            return;
        });
        this.register(StructuredDataKey.SUSPICIOUS_STEW_EFFECTS, (data, tag) -> {
            final ListTag<CompoundTag> effectsTag = new ListTag<CompoundTag>(CompoundTag.class);
            int n7 = 0;
            for (int length8 = data.length; n7 < length8; ++n7) {
                final SuspiciousStewEffect effect2 = data[n7];
                final CompoundTag effectTag2 = new CompoundTag();
                final String id4 = PotionEffects1_20_5.idToKey(effect2.mobEffect());
                if (id4 != null) {
                    effectTag2.putString("id", id4);
                }
                effectTag2.putInt("duration", effect2.duration());
                effectsTag.add(effectTag2);
            }
            tag.put("effects", effectsTag);
            return;
        });
        this.register(StructuredDataKey.BANNER_PATTERNS, (connection, data, tag) -> {
            final BannerPatternStorage patternStorage = connection.get(BannerPatternStorage.class);
            BannerPatternLayer layer = null;
            if (backupInconvertibleData && Arrays.stream(data).anyMatch(layer -> {
                if (layer.pattern().isDirect()) {
                    return true;
                }
                else {
                    final int id6 = layer.pattern().id();
                    final String identifier3 = (patternStorage != null) ? patternStorage.pattern(id6) : BannerPatterns1_20_5.idToKey(id6);
                    return identifier3 == null || identifier3.equals("flow") || identifier3.equals("guster");
                }
            })) {
                final ListTag<CompoundTag> originalPatterns = new ListTag<CompoundTag>(CompoundTag.class);
                int n8 = 0;
                for (int length9 = data.length; n8 < length9; ++n8) {
                    layer = data[n8];
                    final CompoundTag layerTag = new CompoundTag();
                    if (layer.pattern().isDirect()) {
                        final CompoundTag patternTag = new CompoundTag();
                        final BannerPattern pattern = layer.pattern().value();
                        patternTag.putString("asset_id", pattern.assetId());
                        patternTag.putString("translation_key", pattern.translationKey());
                        layerTag.put("pattern", patternTag);
                    }
                    else {
                        layerTag.putInt("pattern", layer.pattern().id());
                    }
                    layerTag.putInt("dye_color", layer.dyeColor());
                    originalPatterns.add(layerTag);
                }
                getBackupTag(tag).put("banner_patterns", originalPatterns);
            }
            final ListTag<CompoundTag> patternsTag = new ListTag<CompoundTag>(CompoundTag.class);
            int n9 = 0;
            for (int length10 = data.length; n9 < length10; ++n9) {
                final BannerPatternLayer layer2 = data[n9];
                if (!layer2.pattern().isDirect()) {
                    final int id5 = layer2.pattern().id();
                    final String key = (patternStorage != null) ? patternStorage.pattern(id5) : BannerPatterns1_20_5.idToKey(id5);
                    if (key != null) {
                        final String compactKey = BannerPatterns1_20_5.fullIdToCompact(key);
                        if (compactKey != null) {
                            final CompoundTag patternTag2 = new CompoundTag();
                            patternTag2.putString("Pattern", compactKey);
                            patternTag2.putInt("Color", layer2.dyeColor());
                            patternsTag.add(patternTag2);
                        }
                    }
                }
            }
            this.getBlockEntityTag(tag, "banner").put("Patterns", patternsTag);
            return;
        });
        this.register(StructuredDataKey.CONTAINER1_20_5, (connection, data, tag) -> this.convertItemList(connection, data, getBlockEntityTag(tag), "Items"));
        this.register(StructuredDataKey.CAN_PLACE_ON, (data, tag) -> this.convertBlockPredicates(tag, data, "CanPlaceOn", 16));
        this.register(StructuredDataKey.CAN_BREAK, (data, tag) -> this.convertBlockPredicates(tag, data, "CanDestroy", 8));
        this.register(StructuredDataKey.MAP_POST_PROCESSING, (data, tag) -> {
            if (data == null) {
                return;
            }
            else {
                if (data == 0) {
                    tag.putBoolean("map_to_lock", true);
                }
                else if (data == 1) {
                    tag.putInt("map_scale_direction", 1);
                }
                return;
            }
        });
        this.register(StructuredDataKey.TRIM1_20_5, (connection, data, tag) -> {
            final CompoundTag trimTag = new CompoundTag();
            final ArmorTrimStorage trimStorage = connection.get(ArmorTrimStorage.class);
            if (data.material().isDirect()) {
                final CompoundTag materialTag = new CompoundTag();
                final ArmorTrimMaterial material = data.material().value();
                materialTag.putString("asset_name", material.assetName());
                final String ingredientName = this.toMappedItemName(material.itemId());
                if (backupInconvertibleData && ingredientName.isEmpty()) {
                    getBackupTag(materialTag).putInt("VV|Id", material.itemId());
                }
                materialTag.putString("ingredient", ingredientName);
                materialTag.put("item_model_index", new FloatTag(material.itemModelIndex()));
                final CompoundTag overrideArmorMaterials = new CompoundTag();
                if (!material.overrideArmorMaterials().isEmpty()) {
                    material.overrideArmorMaterials().entrySet().iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final Map.Entry<String, String> entry2 = iterator2.next();
                        overrideArmorMaterials.put(entry2.getKey(), new StringTag(entry2.getValue()));
                    }
                    materialTag.put("override_armor_materials", overrideArmorMaterials);
                }
                materialTag.put("description", material.description());
                trimTag.put("material", materialTag);
            }
            else {
                final String oldKey = trimStorage.trimMaterials().idToKey(data.material().id());
                if (oldKey != null) {
                    trimTag.putString("material", oldKey);
                }
            }
            if (data.pattern().isDirect()) {
                final CompoundTag patternTag3 = new CompoundTag();
                final ArmorTrimPattern pattern2 = data.pattern().value();
                patternTag3.putString("assetId", pattern2.assetName());
                final String itemName = this.toMappedItemName(pattern2.itemId());
                if (backupInconvertibleData && itemName.isEmpty()) {
                    getBackupTag(patternTag3).putInt("VV|Id", pattern2.itemId());
                }
                patternTag3.putString("templateItem", itemName);
                patternTag3.put("description", pattern2.description());
                patternTag3.putBoolean("decal", pattern2.decal());
                trimTag.put("pattern", patternTag3);
            }
            else {
                final String oldKey2 = trimStorage.trimPatterns().idToKey(data.pattern().id());
                if (oldKey2 != null) {
                    trimTag.putString("pattern", oldKey2);
                }
            }
            tag.put("Trim", trimTag);
            if (!data.showInTooltip()) {
                this.putHideFlag(tag, 128);
            }
            return;
        });
        this.register(StructuredDataKey.BLOCK_STATE, (data, tag) -> {
            final CompoundTag blockStateTag = new CompoundTag();
            tag.put("BlockStateTag", blockStateTag);
            data.properties().entrySet().iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                final Map.Entry<String, String> entry3 = iterator3.next();
                blockStateTag.putString(entry3.getKey(), entry3.getValue());
            }
            return;
        });
        this.register(StructuredDataKey.HIDE_TOOLTIP, (data, tag) -> {
            this.putHideFlag(tag, 255);
            if (backupInconvertibleData) {
                getBackupTag(tag).putBoolean("hide_tooltip", true);
            }
            return;
        });
        this.register(StructuredDataKey.INTANGIBLE_PROJECTILE, (data, tag) -> {
            if (backupInconvertibleData) {
                getBackupTag(tag).put("intangible_projectile", data);
            }
            return;
        });
        this.register(StructuredDataKey.MAX_STACK_SIZE, (data, tag) -> {
            if (backupInconvertibleData) {
                getBackupTag(tag).putInt("max_stack_size", data);
            }
            return;
        });
        this.register(StructuredDataKey.MAX_DAMAGE, (data, tag) -> {
            if (backupInconvertibleData) {
                getBackupTag(tag).putInt("max_damage", data);
            }
            return;
        });
        this.register(StructuredDataKey.RARITY, (data, tag) -> {
            if (backupInconvertibleData) {
                getBackupTag(tag).putInt("rarity", data);
            }
            return;
        });
        this.register(StructuredDataKey.FOOD1_20_5, (data, tag) -> {
            if (backupInconvertibleData) {
                final CompoundTag backupTag2 = new CompoundTag();
                backupTag2.putInt("nutrition", data.nutrition());
                backupTag2.putFloat("saturation_modifier", data.saturationModifier());
                backupTag2.putBoolean("can_always_eat", data.canAlwaysEat());
                backupTag2.putFloat("eat_seconds", data.eatSeconds());
                final ListTag<CompoundTag> possibleEffectsTag = new ListTag<CompoundTag>(CompoundTag.class);
                data.possibleEffects();
                final FoodProperties1_20_5.FoodEffect[] array5;
                int n10 = 0;
                for (int length11 = array5.length; n10 < length11; ++n10) {
                    final FoodProperties1_20_5.FoodEffect effect3 = array5[n10];
                    final CompoundTag effectTag3 = new CompoundTag();
                    final PotionEffect potionEffect = effect3.effect();
                    final CompoundTag potionEffectTag = new CompoundTag();
                    potionEffectTag.putInt("effect", potionEffect.effect());
                    potionEffectTag.put("effect_data", this.convertPotionEffectData(potionEffect.effectData()));
                    effectTag3.putFloat("probability", effect3.probability());
                    effectTag3.put("effect", potionEffectTag);
                    possibleEffectsTag.add(effectTag3);
                }
                backupTag2.put("possible_effects", possibleEffectsTag);
                getBackupTag(tag).put("food", backupTag2);
            }
            return;
        });
        this.register(StructuredDataKey.FIRE_RESISTANT, (data, tag) -> {
            if (backupInconvertibleData) {
                getBackupTag(tag).putBoolean("fire_resistant", true);
            }
            return;
        });
        this.register(StructuredDataKey.TOOL, (data, tag) -> {
            if (backupInconvertibleData) {
                final CompoundTag backupTag3 = new CompoundTag();
                final ListTag<CompoundTag> rulesTag = new ListTag<CompoundTag>(CompoundTag.class);
                data.rules();
                final ToolRule[] array6;
                int n11 = 0;
                for (int length12 = array6.length; n11 < length12; ++n11) {
                    final ToolRule rule = array6[n11];
                    final CompoundTag ruleTag = new CompoundTag();
                    final HolderSet set = rule.blocks();
                    if (set.hasTagKey()) {
                        ruleTag.putString("blocks", set.tagKey());
                    }
                    else {
                        ruleTag.put("blocks", new IntArrayTag(set.ids()));
                    }
                    if (rule.speed() != null) {
                        ruleTag.putFloat("speed", rule.speed());
                    }
                    if (rule.correctForDrops() != null) {
                        ruleTag.putBoolean("correct_for_drops", rule.correctForDrops());
                    }
                    rulesTag.add(ruleTag);
                }
                backupTag3.put("rules", rulesTag);
                backupTag3.putFloat("default_mining_speed", data.defaultMiningSpeed());
                backupTag3.putInt("damage_per_block", data.damagePerBlock());
                getBackupTag(tag).put("tool", backupTag3);
            }
            return;
        });
        this.register(StructuredDataKey.OMINOUS_BOTTLE_AMPLIFIER, (data, tag) -> {
            if (backupInconvertibleData) {
                getBackupTag(tag).putInt("ominous_bottle_amplifier", data);
            }
        });
    }
    
    private int unmappedItemId(final int id) {
        return Protocol1_20_3To1_20_5.MAPPINGS.getOldItemId(id);
    }
    
    private String toMappedItemName(final int id) {
        final int mappedId = this.unmappedItemId(id);
        return (mappedId != -1) ? Protocol1_20_3To1_20_5.MAPPINGS.getFullItemMappings().identifier(mappedId) : "";
    }
    
    private static CompoundTag getBlockEntityTag(final CompoundTag tag) {
        return getOrCreate(tag, "BlockEntityTag");
    }
    
    private CompoundTag getBlockEntityTag(final CompoundTag tag, final String blockEntity) {
        final CompoundTag blockEntityTag = getOrCreate(tag, "BlockEntityTag");
        if (!blockEntityTag.contains("id")) {
            blockEntityTag.putString("id", blockEntity);
        }
        return blockEntityTag;
    }
    
    private static CompoundTag getDisplayTag(final CompoundTag tag) {
        return getOrCreate(tag, "display");
    }
    
    private static CompoundTag getBackupTag(final CompoundTag tag) {
        return getOrCreate(tag, "VV|DataComponents");
    }
    
    private static CompoundTag getOrCreate(final CompoundTag tag, final String key) {
        CompoundTag subTag = tag.getCompoundTag(key);
        if (subTag == null) {
            subTag = new CompoundTag();
            tag.put(key, subTag);
        }
        return subTag;
    }
    
    public static CompoundTag removeBackupTag(final CompoundTag tag) {
        final CompoundTag backupTag = tag.getCompoundTag("VV|DataComponents");
        if (backupTag != null) {
            tag.remove("VV|DataComponents");
        }
        return backupTag;
    }
    
    static int removeItemBackupTag(final CompoundTag tag, final int unmappedId) {
        final IntTag itemBackupTag = tag.getIntTag("VV|Id");
        if (itemBackupTag != null) {
            tag.remove("VV|Id");
            return itemBackupTag.asInt();
        }
        return unmappedId;
    }
    
    private void convertBlockPredicates(final CompoundTag tag, final AdventureModePredicate data, final String key, final int hideFlag) {
        final ListTag<StringTag> predicatedListTag = new ListTag<StringTag>(StringTag.class);
        final BlockPredicate[] predicates = data.predicates();
        for (int length = predicates.length, i = 0; i < length; ++i) {
            final BlockPredicate predicate = predicates[i];
            final HolderSet holders = predicate.holderSet();
            if (holders == null) {
                if (this.backupInconvertibleData) {}
            }
            else if (holders.hasTagKey()) {
                final String tagKey = "#" + holders.tagKey();
                predicatedListTag.add(this.serializeBlockPredicate(predicate, tagKey));
            }
            else {
                for (final int id : holders.ids()) {
                    final String name = Protocol1_20_3To1_20_5.MAPPINGS.blockName(id);
                    if (name == null) {
                        if (this.backupInconvertibleData) {}
                    }
                    else {
                        predicatedListTag.add(this.serializeBlockPredicate(predicate, name));
                    }
                }
            }
        }
        tag.put(key, predicatedListTag);
        if (!data.showInTooltip()) {
            this.putHideFlag(tag, hideFlag);
        }
    }
    
    private StringTag serializeBlockPredicate(final BlockPredicate predicate, final String identifier) {
        final StringBuilder builder = new StringBuilder(identifier);
        if (predicate.propertyMatchers() != null) {
            for (final StatePropertyMatcher matcher : predicate.propertyMatchers()) {
                if (matcher.matcher().isLeft()) {
                    builder.append(matcher.name()).append('=');
                    builder.append(matcher.matcher().left());
                }
            }
        }
        if (predicate.tag() != null) {
            builder.append(predicate.tag());
        }
        return new StringTag(builder.toString());
    }
    
    private CompoundTag convertExplosion(final FireworkExplosion explosion) {
        final CompoundTag explosionTag = new CompoundTag();
        explosionTag.putInt("Type", explosion.shape());
        explosionTag.put("Colors", new IntArrayTag(explosion.colors().clone()));
        explosionTag.put("FadeColors", new IntArrayTag(explosion.fadeColors().clone()));
        explosionTag.putBoolean("Trail", explosion.hasTrail());
        explosionTag.putBoolean("Flicker", explosion.hasTwinkle());
        return explosionTag;
    }
    
    private CompoundTag convertPotionEffectData(final PotionEffectData data) {
        final CompoundTag effectDataTag = new CompoundTag();
        effectDataTag.putInt("amplifier", data.amplifier());
        effectDataTag.putInt("duration", data.duration());
        effectDataTag.putBoolean("ambient", data.ambient());
        effectDataTag.putBoolean("show_particles", data.showParticles());
        effectDataTag.putBoolean("show_icon", data.showIcon());
        if (data.hiddenEffect() != null) {
            effectDataTag.put("hidden_effect", this.convertPotionEffectData(data.hiddenEffect()));
        }
        return effectDataTag;
    }
    
    private void convertItemList(final UserConnection connection, final Item[] items, final CompoundTag tag, final String key) {
        final ListTag<CompoundTag> itemsTag = new ListTag<CompoundTag>(CompoundTag.class);
        for (int i = 0; i < items.length; ++i) {
            final Item item = items[i];
            final CompoundTag savedItem = this.itemToTag(connection, item);
            if (this.backupInconvertibleData) {
                savedItem.putByte("Slot", (byte)i);
            }
            itemsTag.add(savedItem);
        }
        tag.put(key, itemsTag);
    }
    
    private CompoundTag itemToTag(final UserConnection connection, final Item item) {
        final CompoundTag savedItem = new CompoundTag();
        if (item != null) {
            final String name = this.toMappedItemName(item.identifier());
            savedItem.putString("id", name);
            if (this.backupInconvertibleData && name.isEmpty()) {
                savedItem.putInt("VV|Id", item.identifier());
            }
            savedItem.putByte("Count", (byte)item.amount());
            final CompoundTag itemTag = new CompoundTag();
            for (final StructuredData<?> data : item.dataContainer().data().values()) {
                this.writeToTag(connection, data, itemTag);
            }
            savedItem.put("tag", itemTag);
        }
        else {
            savedItem.putString("id", "air");
        }
        return savedItem;
    }
    
    private void convertEnchantments(final Enchantments data, final CompoundTag tag, final boolean storedEnchantments) {
        final ListTag<CompoundTag> enchantments = new ListTag<CompoundTag>(CompoundTag.class);
        for (final Int2IntMap.Entry entry : data.enchantments().int2IntEntrySet()) {
            final int enchantmentId = entry.getIntKey();
            String identifier = Enchantments1_20_5.idToKey(enchantmentId);
            if (identifier == null) {
                continue;
            }
            if (identifier.equals("density") || identifier.equals("breach")) {
                continue;
            }
            if (identifier.equals("wind_burst")) {
                continue;
            }
            if (identifier.equals("sweeping_edge")) {
                identifier = "sweeping";
            }
            final CompoundTag enchantment = new CompoundTag();
            enchantment.putString("id", identifier);
            enchantment.putShort("lvl", (short)entry.getIntValue());
            enchantments.add(enchantment);
        }
        tag.put(storedEnchantments ? "StoredEnchantments" : "Enchantments", enchantments);
        if (!data.showInTooltip()) {
            this.putHideFlag(tag, storedEnchantments ? 32 : 1);
        }
    }
    
    private void putHideFlag(final CompoundTag tag, final int value) {
        tag.putInt("HideFlags", tag.getInt("HideFlags") | value);
    }
    
    public <T> void writeToTag(final UserConnection connection, final StructuredData<T> data, final CompoundTag tag) {
        if (data.isEmpty()) {
            return;
        }
        final DataConverter<T> converter = (DataConverter<T>)this.rewriters.get(data.key());
        Preconditions.checkNotNull((Object)converter, "No converter for %s found", new Object[] { data.key() });
        converter.convert(connection, data.value(), tag);
    }
    
    private <T> void register(final StructuredDataKey<T> key, final DataConverter<T> converter) {
        this.rewriters.put(key, converter);
    }
    
    private <T> void register(final StructuredDataKey<T> key, final SimpleDataConverter<T> converter) {
        final DataConverter<T> c = (connection, data, tag) -> converter.convert(data, tag);
        this.rewriters.put(key, c);
    }
    
    public boolean backupInconvertibleData() {
        return this.backupInconvertibleData;
    }
    
    @FunctionalInterface
    interface SimpleDataConverter<T>
    {
        void convert(final T p0, final CompoundTag p1);
    }
    
    @FunctionalInterface
    interface DataConverter<T>
    {
        void convert(final UserConnection p0, final T p1, final CompoundTag p2);
    }
}
