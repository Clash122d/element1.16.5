// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.rewriter;

import com.viaversion.viaversion.util.SerializerVersion;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.DyeColors;
import com.viaversion.viaversion.util.Key;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.BannerPatterns1_20_5;
import com.viaversion.viaversion.api.minecraft.item.data.BannerPattern;
import com.viaversion.viaversion.api.minecraft.GlobalBlockPosition;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.minecraft.item.data.PotionEffectData;
import com.viaversion.viaversion.api.minecraft.item.data.Bee;
import com.viaversion.viaversion.api.minecraft.item.data.BlockStateProperties;
import com.viaversion.viaversion.api.minecraft.item.data.PotDecorations;
import com.viaversion.viaversion.api.minecraft.item.data.BannerPatternLayer;
import com.viaversion.viaversion.util.UUIDUtil;
import com.viaversion.viaversion.api.minecraft.GameProfile;
import com.viaversion.viaversion.api.minecraft.item.data.Fireworks;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.viaversion.api.minecraft.item.data.FireworkExplosion;
import com.viaversion.viaversion.api.minecraft.item.data.LodestoneTracker;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Instruments1_20_3;
import com.viaversion.viaversion.api.minecraft.item.data.Instrument1_20_5;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrimPattern;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.ArmorMaterials1_20_5;
import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrimMaterial;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage.ArmorTrimStorage;
import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrim;
import com.viaversion.viaversion.api.minecraft.item.data.FilterableComponent;
import com.viaversion.viaversion.api.minecraft.item.data.WrittenBook;
import com.viaversion.viaversion.api.minecraft.item.data.FilterableString;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.PotionEffects1_20_5;
import com.viaversion.viaversion.api.minecraft.item.data.SuspiciousStewEffect;
import com.viaversion.viaversion.api.minecraft.item.data.PotionEffect;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Potions1_20_5;
import com.viaversion.viaversion.api.minecraft.item.data.PotionContents;
import com.viaversion.viaversion.api.minecraft.item.data.DyedColor;
import com.viaversion.viaversion.api.minecraft.item.data.ToolRule;
import com.viaversion.viaversion.api.minecraft.item.data.ToolProperties;
import com.viaversion.viaversion.api.minecraft.item.data.FoodProperties1_20_5;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.viaversion.util.Unit;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.EquipmentSlots1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Attributes1_20_5;
import com.viaversion.viaversion.api.minecraft.item.data.AttributeModifiers1_20_5;
import com.viaversion.viaversion.util.Either;
import com.viaversion.viaversion.api.minecraft.item.data.StatePropertyMatcher;
import com.viaversion.viaversion.api.minecraft.item.data.BlockPredicate;
import com.viaversion.viaversion.api.minecraft.item.data.AdventureModePredicate;
import com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Enchantments1_20_5;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap;
import com.viaversion.viaversion.api.minecraft.item.data.Enchantments;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.api.minecraft.item.data.Unbreakable;
import com.viaversion.nbt.tag.IntTag;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import com.viaversion.viaversion.api.minecraft.data.StructuredData;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.Protocol1_20_3To1_20_5;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.libs.fastutil.objects.Reference2ObjectOpenHashMap;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.types.item.StructuredDataType;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import java.util.Map;
import com.viaversion.viaversion.rewriter.ComponentRewriter;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class ComponentRewriter1_20_5<C extends ClientboundPacketType> extends ComponentRewriter<C>
{
    protected final Map<StructuredDataKey<?>, ConverterPair<?>> converters;
    protected final StructuredDataType structuredDataType;
    
    public ComponentRewriter1_20_5(final Protocol<C, ?, ?, ?> protocol, final StructuredDataType structuredDataType) {
        super(protocol, ReadType.NBT);
        this.converters = new Reference2ObjectOpenHashMap<StructuredDataKey<?>, ConverterPair<?>>();
        this.structuredDataType = structuredDataType;
        this.register(StructuredDataKey.CUSTOM_DATA, this::convertCustomData);
        this.register(StructuredDataKey.MAX_STACK_SIZE, this::convertMaxStackSize);
        this.register(StructuredDataKey.MAX_DAMAGE, this::convertMaxDamage);
        this.register(StructuredDataKey.DAMAGE, this::convertDamage);
        this.register(StructuredDataKey.UNBREAKABLE, this::convertUnbreakable);
        this.register(StructuredDataKey.CUSTOM_NAME, this::convertCustomName);
        this.register(StructuredDataKey.ITEM_NAME, this::convertItemName);
        this.register(StructuredDataKey.LORE, this::convertLore);
        this.register(StructuredDataKey.RARITY, this::convertRarity);
        this.register(StructuredDataKey.ENCHANTMENTS, this::convertEnchantments);
        this.register(StructuredDataKey.CAN_PLACE_ON, this::convertCanPlaceOn);
        this.register(StructuredDataKey.CAN_BREAK, this::convertCanBreak);
        this.register(StructuredDataKey.ATTRIBUTE_MODIFIERS1_20_5, this::convertAttributeModifiers);
        this.register(StructuredDataKey.CUSTOM_MODEL_DATA1_20_5, this::convertCustomModelData);
        this.register(StructuredDataKey.HIDE_ADDITIONAL_TOOLTIP, this::convertHideAdditionalTooltip);
        this.register(StructuredDataKey.HIDE_TOOLTIP, this::convertHideTooltip);
        this.register(StructuredDataKey.REPAIR_COST, this::convertRepairCost);
        this.register(StructuredDataKey.ENCHANTMENT_GLINT_OVERRIDE, this::convertEnchantmentGlintOverride);
        this.registerEmpty(StructuredDataKey.CREATIVE_SLOT_LOCK);
        this.register(StructuredDataKey.INTANGIBLE_PROJECTILE, this::convertIntangibleProjectile);
        this.register(StructuredDataKey.FOOD1_20_5, this::convertFood);
        this.register(StructuredDataKey.FIRE_RESISTANT, this::convertFireResistant);
        this.register(StructuredDataKey.TOOL, this::convertTool);
        this.register(StructuredDataKey.STORED_ENCHANTMENTS, this::convertStoredEnchantments);
        this.register(StructuredDataKey.DYED_COLOR, this::convertDyedColor);
        this.register(StructuredDataKey.MAP_COLOR, this::convertMapColor);
        this.register(StructuredDataKey.MAP_ID, this::convertMapId);
        this.register(StructuredDataKey.MAP_DECORATIONS, this::convertMapDecorations);
        this.registerEmpty(StructuredDataKey.MAP_POST_PROCESSING);
        this.register(StructuredDataKey.CHARGED_PROJECTILES1_20_5, this::convertChargedProjectiles);
        this.register(StructuredDataKey.BUNDLE_CONTENTS1_20_5, this::convertBundleContents);
        this.register(StructuredDataKey.POTION_CONTENTS1_20_5, this::convertPotionContents);
        this.register(StructuredDataKey.SUSPICIOUS_STEW_EFFECTS, this::convertSuspiciousStewEffects);
        this.register(StructuredDataKey.WRITABLE_BOOK_CONTENT, this::convertWritableBookContent);
        this.register(StructuredDataKey.WRITTEN_BOOK_CONTENT, this::convertWrittenBookContent);
        this.register(StructuredDataKey.TRIM1_20_5, this::convertTrim);
        this.register(StructuredDataKey.DEBUG_STICK_STATE, this::convertDebugStickRate);
        this.register(StructuredDataKey.ENTITY_DATA, this::convertEntityData);
        this.register(StructuredDataKey.BUCKET_ENTITY_DATA, this::convertBucketEntityData);
        this.register(StructuredDataKey.BLOCK_ENTITY_DATA, this::convertBlockEntityData);
        this.register(StructuredDataKey.INSTRUMENT1_20_5, this::convertInstrument);
        this.register(StructuredDataKey.OMINOUS_BOTTLE_AMPLIFIER, this::convertOminousBottleAmplifier);
        this.register(StructuredDataKey.RECIPES, this::convertRecipes);
        this.register(StructuredDataKey.LODESTONE_TRACKER, this::convertLodestoneTracker);
        this.register(StructuredDataKey.FIREWORK_EXPLOSION, this::convertFireworkExplosion);
        this.register(StructuredDataKey.FIREWORKS, this::convertFireworks);
        this.register(StructuredDataKey.PROFILE, this::convertProfile);
        this.register(StructuredDataKey.NOTE_BLOCK_SOUND, this::convertNoteBlockSound);
        this.register(StructuredDataKey.BANNER_PATTERNS, this::convertBannerPatterns);
        this.register(StructuredDataKey.BASE_COLOR, this::convertBaseColor);
        this.register(StructuredDataKey.POT_DECORATIONS, this::convertPotDecorations);
        this.register(StructuredDataKey.CONTAINER1_20_5, this::convertContainer);
        this.register(StructuredDataKey.BLOCK_STATE, this::convertBlockState);
        this.register(StructuredDataKey.BEES, this::convertBees);
        this.register(StructuredDataKey.LOCK, this::convertLock);
        this.register(StructuredDataKey.CONTAINER_LOOT, this::convertContainerLoot);
    }
    
    @Override
    protected void handleHoverEvent(final UserConnection connection, final CompoundTag hoverEventTag) {
        super.handleHoverEvent(connection, hoverEventTag);
        final StringTag actionTag = hoverEventTag.getStringTag("action");
        if (actionTag == null) {
            return;
        }
        if (actionTag.getValue().equals("show_entity")) {
            final CompoundTag contentsTag = hoverEventTag.getCompoundTag("contents");
            if (contentsTag == null) {
                return;
            }
            if (this.protocol.getMappingData().getEntityMappings().mappedId(contentsTag.getString("type")) == -1) {
                contentsTag.put("type", new StringTag("pig"));
            }
        }
    }
    
    @Override
    protected void handleShowItem(final UserConnection connection, final CompoundTag itemTag, final CompoundTag componentsTag) {
        super.handleShowItem(connection, itemTag, componentsTag);
        final StringTag idTag = itemTag.getStringTag("id");
        if (idTag == null) {
            return;
        }
        int itemId = Protocol1_20_3To1_20_5.MAPPINGS.getFullItemMappings().id(idTag.getValue());
        if (itemId == -1) {
            itemId = 1;
        }
        final StringTag tag = (StringTag)itemTag.remove("tag");
        CompoundTag tagTag;
        try {
            tagTag = ((tag != null) ? ((CompoundTag)this.inputSerializerVersion().toTag(tag.getValue())) : null);
        }
        catch (final Exception e) {
            if (!Via.getConfig().isSuppressConversionWarnings()) {
                this.protocol.getLogger().log(Level.WARNING, "Error reading NBT in show_item: " + itemTag, (Throwable)e);
            }
            return;
        }
        final Item dataItem = new DataItem();
        dataItem.setIdentifier(itemId);
        if (tagTag != null) {
            dataItem.setTag(tagTag);
        }
        final Item structuredItem = this.protocol.getItemRewriter().handleItemToClient(connection, dataItem);
        if (structuredItem.amount() < 1) {
            structuredItem.setAmount(1);
        }
        if (structuredItem.identifier() != 0) {
            final String identifier = this.mappedIdentifier(structuredItem.identifier());
            if (identifier != null) {
                itemTag.putString("id", identifier);
            }
        }
        else {
            itemTag.putString("id", "minecraft:stone");
        }
        final Map<StructuredDataKey<?>, StructuredData<?>> data = structuredItem.dataContainer().data();
        if (!data.isEmpty()) {
            CompoundTag components;
            try {
                components = this.toTag(connection, data, false);
            }
            catch (final Exception e2) {
                if (!Via.getConfig().isSuppressConversionWarnings()) {
                    this.protocol.getLogger().log(Level.WARNING, "Error writing components in show_item!", e2);
                }
                return;
            }
            itemTag.put("components", components);
        }
    }
    
    public CompoundTag toTag(final UserConnection connection, final Map<StructuredDataKey<?>, StructuredData<?>> data, final boolean empty) {
        final CompoundTag tag = new CompoundTag();
        for (Map.Entry<StructuredDataKey<?>, StructuredData<?>> entry : data.entrySet()) {
            final StructuredDataKey<?> key = entry.getKey();
            final String identifier = key.identifier();
            final ConverterPair converter = this.converters.get(key);
            if (converter == null) {
                Via.getPlatform().getLogger().severe("No converter found for data component: " + identifier);
            }
            else {
                final StructuredData<?> value = entry.getValue();
                if (value.isEmpty()) {
                    if (!empty) {
                        throw new IllegalArgumentException("Empty structured data: " + identifier);
                    }
                    tag.put("!" + identifier, (Tag)new CompoundTag());
                }
                else {
                    final Tag valueTag = converter.dataConverter.convert(connection, (T)value.value());
                    if (valueTag == null) {
                        continue;
                    }
                    tag.put(identifier, valueTag);
                }
            }
        }
        return tag;
    }
    
    public List<StructuredData<?>> toData(final CompoundTag tag) {
        final List<StructuredData<?>> list = new ArrayList<StructuredData<?>>();
        for (final Map.Entry<String, Tag> entry : tag.entrySet()) {
            final StructuredData<?> data = this.readFromTag(entry.getKey(), entry.getValue());
            list.add(data);
        }
        return list;
    }
    
    public StructuredData<?> readFromTag(final String identifier, final Tag tag) {
        final int id = this.protocol.getMappingData().getDataComponentSerializerMappings().mappedId(identifier);
        Preconditions.checkArgument(id != -1, "Unknown data component: %s", new Object[] { identifier });
        final StructuredDataKey<?> key = this.structuredDataType.key(id);
        return this.readFromTag(key, id, tag);
    }
    
    protected <T> StructuredData<T> readFromTag(final StructuredDataKey<T> key, final int id, final Tag tag) {
        final TagConverter<T> converter = this.tagConverter(key);
        Preconditions.checkNotNull((Object)converter, "No converter found for: %s", new Object[] { key });
        return StructuredData.of(key, converter.convert(tag), id);
    }
    
    private String mappedIdentifier(final int id) {
        return Protocol1_20_3To1_20_5.MAPPINGS.getFullItemMappings().mappedIdentifier(id);
    }
    
    protected CompoundTag convertCustomData(final CompoundTag value) {
        return value;
    }
    
    protected IntTag convertMaxStackSize(final Integer value) {
        return this.convertIntRange(value, 1, 99);
    }
    
    protected IntTag convertMaxDamage(final Integer value) {
        return this.convertPositiveInt(value);
    }
    
    protected IntTag convertDamage(final Integer value) {
        return this.convertNonNegativeInt(value);
    }
    
    protected CompoundTag convertUnbreakable(final Unbreakable value) {
        final CompoundTag tag = new CompoundTag();
        if (!value.showInTooltip()) {
            tag.putBoolean("show_in_tooltip", false);
        }
        return tag;
    }
    
    protected StringTag convertCustomName(final Tag value) {
        return this.convertComponent(value);
    }
    
    protected StringTag convertItemName(final Tag value) {
        return this.convertComponent(value);
    }
    
    protected ListTag<StringTag> convertLore(final Tag[] value) {
        return this.convertComponents(value, 256);
    }
    
    protected StringTag convertRarity(final Integer value) {
        return this.convertEnumEntry(value, "common", "uncommon", "rare", "epic");
    }
    
    protected CompoundTag convertEnchantments(final Enchantments value) {
        final CompoundTag tag = new CompoundTag();
        final CompoundTag levels = new CompoundTag();
        for (final Int2IntMap.Entry entry : value.enchantments().int2IntEntrySet()) {
            final int level = this.checkIntRange(0, 255, entry.getIntValue());
            levels.putInt(Enchantments1_20_5.idToKey(entry.getIntKey()), level);
        }
        tag.put("levels", levels);
        if (!value.showInTooltip()) {
            tag.putBoolean("show_in_tooltip", false);
        }
        return tag;
    }
    
    protected CompoundTag convertCanPlaceOn(final AdventureModePredicate value) {
        return this.convertBlockPredicate(value);
    }
    
    protected CompoundTag convertCanBreak(final AdventureModePredicate value) {
        return this.convertBlockPredicate(value);
    }
    
    protected CompoundTag convertBlockPredicate(final AdventureModePredicate value) {
        final CompoundTag tag = new CompoundTag();
        final ListTag<CompoundTag> predicates = new ListTag<CompoundTag>(CompoundTag.class);
        for (final BlockPredicate predicate : value.predicates()) {
            final CompoundTag predicateTag = new CompoundTag();
            if (predicate.holderSet() != null) {
                this.convertHolderSet(predicateTag, "blocks", predicate.holderSet());
            }
            if (predicate.propertyMatchers() != null) {
                predicateTag.put("state", this.createState(predicate));
            }
            if (predicate.tag() != null) {
                predicateTag.put("nbt", predicate.tag());
            }
            predicates.add(predicateTag);
        }
        tag.put("predicates", predicates);
        if (!value.showInTooltip()) {
            tag.putBoolean("show_in_tooltip", false);
        }
        return tag;
    }
    
    protected CompoundTag createState(final BlockPredicate predicate) {
        final CompoundTag state = new CompoundTag();
        for (final StatePropertyMatcher matcher : predicate.propertyMatchers()) {
            final Either<String, StatePropertyMatcher.RangedMatcher> match = matcher.matcher();
            if (match.isLeft()) {
                state.putString(matcher.name(), match.left());
            }
            else {
                final StatePropertyMatcher.RangedMatcher range = match.right();
                final CompoundTag rangeTag = new CompoundTag();
                if (range.minValue() != null) {
                    rangeTag.putString("min", range.minValue());
                }
                if (range.maxValue() != null) {
                    rangeTag.putString("max", range.maxValue());
                }
                state.put(matcher.name(), rangeTag);
            }
        }
        return state;
    }
    
    protected CompoundTag convertAttributeModifiers(final AttributeModifiers1_20_5 value) {
        final CompoundTag tag = new CompoundTag();
        final ListTag<CompoundTag> modifiers = new ListTag<CompoundTag>(CompoundTag.class);
        for (final AttributeModifiers1_20_5.AttributeModifier modifier : value.modifiers()) {
            final CompoundTag modifierTag = new CompoundTag();
            final String type = Attributes1_20_5.idToKey(modifier.attribute());
            if (type == null) {
                throw new IllegalArgumentException("Unknown attribute type: " + modifier.attribute());
            }
            modifierTag.putString("type", type);
            this.convertModifierData(modifierTag, modifier.modifier());
            if (modifier.slotType() != 0) {
                final String slotType = EquipmentSlots1_20_5.idToKey(modifier.slotType());
                Preconditions.checkNotNull((Object)slotType, "Unknown slot type %s", new Object[] { modifier.slotType() });
                modifierTag.putString("slot", slotType);
            }
            modifiers.add(modifierTag);
        }
        tag.put("modifiers", modifiers);
        if (!value.showInTooltip()) {
            tag.putBoolean("show_in_tooltip", false);
        }
        return tag;
    }
    
    protected IntTag convertCustomModelData(final Integer value) {
        return new IntTag(value);
    }
    
    protected CompoundTag convertHideAdditionalTooltip(final Unit value) {
        return this.convertUnit();
    }
    
    protected CompoundTag convertHideTooltip(final Unit value) {
        return this.convertUnit();
    }
    
    protected IntTag convertRepairCost(final Integer value) {
        return this.convertIntRange(value, 0, Integer.MAX_VALUE);
    }
    
    protected ByteTag convertEnchantmentGlintOverride(final Boolean value) {
        return new ByteTag(value);
    }
    
    protected CompoundTag convertIntangibleProjectile(final Tag value) {
        return this.convertUnit();
    }
    
    protected CompoundTag convertFood(final FoodProperties1_20_5 value) {
        final CompoundTag tag = new CompoundTag();
        tag.put("nutrition", this.convertNonNegativeInt(value.nutrition()));
        tag.putFloat("saturation", value.saturationModifier());
        if (value.canAlwaysEat()) {
            tag.putBoolean("can_always_eat", true);
        }
        if (value.eatSeconds() != 1.6f) {
            tag.put("eat_seconds", this.convertPositiveFloat(value.eatSeconds()));
        }
        if (value.possibleEffects().length > 0) {
            final ListTag<CompoundTag> effects = new ListTag<CompoundTag>(CompoundTag.class);
            for (final FoodProperties1_20_5.FoodEffect foodEffect : value.possibleEffects()) {
                final CompoundTag effectTag = new CompoundTag();
                final CompoundTag potionEffectTag = new CompoundTag();
                this.convertPotionEffect(potionEffectTag, foodEffect.effect());
                effectTag.put("effect", potionEffectTag);
                if (foodEffect.probability() != 1.0f) {
                    effectTag.putFloat("probability", foodEffect.probability());
                }
            }
            tag.put("effects", effects);
        }
        return tag;
    }
    
    protected CompoundTag convertFireResistant(final Unit value) {
        return this.convertUnit();
    }
    
    protected CompoundTag convertTool(final ToolProperties value) {
        final CompoundTag tag = new CompoundTag();
        final ListTag<CompoundTag> rules = new ListTag<CompoundTag>(CompoundTag.class);
        for (final ToolRule rule : value.rules()) {
            final CompoundTag ruleTag = new CompoundTag();
            this.convertHolderSet(ruleTag, "blocks", rule.blocks());
            if (rule.speed() != null) {
                ruleTag.putFloat("speed", rule.speed());
            }
            if (rule.correctForDrops() != null) {
                ruleTag.putBoolean("correct_for_drops", rule.correctForDrops());
            }
            rules.add(ruleTag);
        }
        tag.put("rules", rules);
        if (value.defaultMiningSpeed() != 1.0f) {
            tag.putFloat("default_mining_speed", value.defaultMiningSpeed());
        }
        if (value.damagePerBlock() != 1) {
            tag.put("damage_per_block", this.convertNonNegativeInt(value.damagePerBlock()));
        }
        return tag;
    }
    
    protected CompoundTag convertStoredEnchantments(final Enchantments value) {
        return this.convertEnchantments(value);
    }
    
    protected CompoundTag convertDyedColor(final DyedColor value) {
        final CompoundTag tag = new CompoundTag();
        tag.putInt("rgb", value.rgb());
        if (!value.showInTooltip()) {
            tag.putBoolean("show_in_tooltip", false);
        }
        return tag;
    }
    
    protected IntTag convertMapColor(final Integer value) {
        return new IntTag(value);
    }
    
    protected IntTag convertMapId(final Integer value) {
        return new IntTag(value);
    }
    
    protected CompoundTag convertMapDecorations(final CompoundTag value) {
        return value;
    }
    
    protected ListTag<CompoundTag> convertChargedProjectiles(final UserConnection connection, final Item[] value) {
        return this.convertItemArray(connection, value);
    }
    
    protected ListTag<CompoundTag> convertBundleContents(final UserConnection connection, final Item[] value) {
        return this.convertItemArray(connection, value);
    }
    
    protected CompoundTag convertPotionContents(final PotionContents value) {
        final CompoundTag tag = new CompoundTag();
        if (value.potion() != null) {
            final String potion = Potions1_20_5.idToKey(value.potion());
            if (potion != null) {
                tag.putString("potion", potion);
            }
        }
        if (value.customColor() != null) {
            tag.putInt("custom_color", value.customColor());
        }
        final ListTag<CompoundTag> customEffects = new ListTag<CompoundTag>(CompoundTag.class);
        for (final PotionEffect effect : value.customEffects()) {
            final CompoundTag effectTag = new CompoundTag();
            this.convertPotionEffect(effectTag, effect);
            customEffects.add(effectTag);
        }
        tag.put("custom_effects", customEffects);
        if (value.customName() != null) {
            tag.putString("custom_name", value.customName());
        }
        return tag;
    }
    
    protected ListTag<CompoundTag> convertSuspiciousStewEffects(final SuspiciousStewEffect[] value) {
        final ListTag<CompoundTag> tag = new ListTag<CompoundTag>(CompoundTag.class);
        for (final SuspiciousStewEffect effect : value) {
            final CompoundTag effectTag = new CompoundTag();
            final String id = PotionEffects1_20_5.idToKey(effect.mobEffect());
            if (id != null) {
                effectTag.putString("id", id);
            }
            if (effect.duration() != 160) {
                effectTag.putInt("duration", effect.duration());
            }
            tag.add(effectTag);
        }
        return tag;
    }
    
    protected CompoundTag convertWritableBookContent(final FilterableString[] value) {
        final CompoundTag tag = new CompoundTag();
        if (value == null) {
            return tag;
        }
        if (value.length > 100) {
            throw new IllegalArgumentException("Too many pages: " + value.length);
        }
        final ListTag<CompoundTag> pagesTag = new ListTag<CompoundTag>(CompoundTag.class);
        for (final FilterableString page : value) {
            final CompoundTag pageTag = new CompoundTag();
            this.convertFilterableString(pageTag, page, 1024);
            pagesTag.add(pageTag);
        }
        tag.put("pages", pagesTag);
        return tag;
    }
    
    protected CompoundTag convertWrittenBookContent(final WrittenBook value) {
        final CompoundTag tag = new CompoundTag();
        final CompoundTag title = new CompoundTag();
        this.convertFilterableString(title, value.title(), 32);
        tag.put("title", title);
        tag.putString("author", value.author());
        if (value.generation() != 0) {
            tag.put("generation", this.convertIntRange(value.generation(), 0, 3));
        }
        final ListTag<CompoundTag> pagesTag = new ListTag<CompoundTag>(CompoundTag.class);
        for (final FilterableComponent page : value.pages()) {
            final CompoundTag pageTag = new CompoundTag();
            this.convertFilterableComponent(pageTag, page);
            pagesTag.add(pageTag);
        }
        if (!pagesTag.isEmpty()) {
            tag.put("pages", pagesTag);
        }
        if (value.resolved()) {
            tag.putBoolean("resolved", true);
        }
        return tag;
    }
    
    protected CompoundTag convertTrim(final UserConnection connection, final ArmorTrim value) {
        final CompoundTag tag = new CompoundTag();
        final Holder<ArmorTrimMaterial> material = value.material();
        final ArmorTrimStorage trimStorage = connection.get(ArmorTrimStorage.class);
        if (material.hasId()) {
            final String trimMaterial = trimStorage.trimMaterials().idToKey(material.id());
            tag.putString("material", trimMaterial);
        }
        else {
            final ArmorTrimMaterial armorTrimMaterial = material.value();
            final CompoundTag materialTag = new CompoundTag();
            final String ingredient = Protocol1_20_3To1_20_5.MAPPINGS.getFullItemMappings().identifier(armorTrimMaterial.itemId());
            if (ingredient == null) {
                throw new IllegalArgumentException("Unknown item: " + armorTrimMaterial.itemId());
            }
            final CompoundTag overrideArmorMaterialsTag = new CompoundTag();
            for (final Map.Entry<String, String> entry : armorTrimMaterial.overrideArmorMaterials().entrySet()) {
                final String materialKey = ArmorMaterials1_20_5.idToKey(Integer.parseInt(entry.getKey()));
                if (materialKey != null) {
                    overrideArmorMaterialsTag.putString(materialKey, entry.getValue());
                }
            }
            materialTag.putString("asset_name", armorTrimMaterial.assetName());
            materialTag.putString("ingredient", ingredient);
            materialTag.putFloat("item_model_index", armorTrimMaterial.itemModelIndex());
            materialTag.put("override_armor_materials", overrideArmorMaterialsTag);
            materialTag.put("description", armorTrimMaterial.description());
            tag.put("material", materialTag);
        }
        final Holder<ArmorTrimPattern> pattern = value.pattern();
        if (pattern.hasId()) {
            tag.putString("pattern", trimStorage.trimPatterns().idToKey(pattern.id()));
        }
        else {
            final ArmorTrimPattern armorTrimPattern = pattern.value();
            final CompoundTag patternTag = new CompoundTag();
            final String templateItem = Protocol1_20_3To1_20_5.MAPPINGS.getFullItemMappings().identifier(armorTrimPattern.itemId());
            if (templateItem == null) {
                throw new IllegalArgumentException("Unknown item: " + armorTrimPattern.itemId());
            }
            patternTag.put("asset_id", this.convertIdentifier(armorTrimPattern.assetName()));
            patternTag.putString("template_item", templateItem);
            patternTag.put("description", armorTrimPattern.description());
            if (armorTrimPattern.decal()) {
                patternTag.putBoolean("decal", true);
            }
            tag.put("pattern", patternTag);
        }
        if (!value.showInTooltip()) {
            tag.putBoolean("show_in_tooltip", false);
        }
        return tag;
    }
    
    protected CompoundTag convertDebugStickRate(final CompoundTag value) {
        return value;
    }
    
    protected CompoundTag convertEntityData(final CompoundTag value) {
        return this.convertNbtWithId(value);
    }
    
    protected CompoundTag convertBucketEntityData(final CompoundTag value) {
        return this.convertNbt(value);
    }
    
    protected CompoundTag convertBlockEntityData(final CompoundTag value) {
        return this.convertNbtWithId(value);
    }
    
    protected Tag convertInstrument(final Holder<Instrument1_20_5> value) {
        if (value.hasId()) {
            return new StringTag(Instruments1_20_3.idToKey(value.id()));
        }
        final Instrument1_20_5 instrument = value.value();
        final CompoundTag tag = new CompoundTag();
        final Holder<SoundEvent> sound = instrument.soundEvent();
        if (sound.hasId()) {
            tag.putString("sound_event", Protocol1_20_3To1_20_5.MAPPINGS.soundName(sound.id()));
        }
        else {
            final SoundEvent soundEvent = sound.value();
            final CompoundTag soundEventTag = new CompoundTag();
            soundEventTag.put("sound_id", this.convertIdentifier(soundEvent.identifier()));
            if (soundEvent.fixedRange() != null) {
                soundEventTag.putFloat("range", soundEvent.fixedRange());
            }
        }
        tag.put("use_duration", this.convertPositiveInt(instrument.useDuration()));
        tag.put("range", this.convertPositiveFloat(instrument.range()));
        return tag;
    }
    
    protected IntTag convertOminousBottleAmplifier(final Integer value) {
        return this.convertIntRange(value, 0, 4);
    }
    
    protected Tag convertRecipes(final Tag value) {
        return value;
    }
    
    protected CompoundTag convertLodestoneTracker(final LodestoneTracker value) {
        final CompoundTag tag = new CompoundTag();
        if (value.position() != null) {
            this.convertGlobalPos(tag, value.position());
        }
        if (!value.tracked()) {
            tag.putBoolean("tracked", false);
        }
        return tag;
    }
    
    protected CompoundTag convertFireworkExplosion(final FireworkExplosion value) {
        final CompoundTag tag = new CompoundTag();
        tag.put("shape", this.convertEnumEntry(value.shape(), "small_ball", "large_ball", "star", "creeper", "burst"));
        if (value.colors().length > 0) {
            tag.put("colors", new IntArrayTag(value.colors()));
        }
        if (value.fadeColors().length > 0) {
            tag.put("fade_colors", new IntArrayTag(value.fadeColors()));
        }
        if (value.hasTrail()) {
            tag.putBoolean("trail", true);
        }
        if (value.hasTwinkle()) {
            tag.putBoolean("twinkle", true);
        }
        return tag;
    }
    
    protected CompoundTag convertFireworks(final Fireworks value) {
        final CompoundTag tag = new CompoundTag();
        if (value.flightDuration() != 0) {
            tag.put("flight_duration", this.convertUnsignedByte((byte)value.flightDuration()));
        }
        final ListTag<CompoundTag> explosions = new ListTag<CompoundTag>(CompoundTag.class);
        if (value.explosions().length > 256) {
            throw new IllegalArgumentException("Too many explosions: " + value.explosions().length);
        }
        for (final FireworkExplosion explosion : value.explosions()) {
            explosions.add(this.convertFireworkExplosion(explosion));
        }
        tag.put("explosions", explosions);
        return tag;
    }
    
    protected CompoundTag convertProfile(final GameProfile value) {
        final CompoundTag tag = new CompoundTag();
        if (value.name() != null) {
            tag.putString("name", value.name());
        }
        if (value.id() != null) {
            tag.put("id", new IntArrayTag(UUIDUtil.toIntArray(value.id())));
        }
        if (value.properties().length > 0) {
            this.convertProperties(tag, value.properties());
        }
        return tag;
    }
    
    protected StringTag convertNoteBlockSound(final String value) {
        return this.convertIdentifier(value);
    }
    
    protected ListTag<CompoundTag> convertBannerPatterns(final BannerPatternLayer[] value) {
        final ListTag<CompoundTag> tag = new ListTag<CompoundTag>(CompoundTag.class);
        for (final BannerPatternLayer layer : value) {
            final CompoundTag layerTag = new CompoundTag();
            this.convertBannerPattern(layerTag, layer.pattern());
            layerTag.put("color", this.convertDyeColor(layer.dyeColor()));
            tag.add(layerTag);
        }
        return tag;
    }
    
    protected StringTag convertBaseColor(final Integer value) {
        return this.convertDyeColor(value);
    }
    
    protected ListTag<StringTag> convertPotDecorations(final PotDecorations value) {
        final ListTag<StringTag> tag = new ListTag<StringTag>(StringTag.class);
        for (final int decoration : value.itemIds()) {
            final String identifier = this.mappedIdentifier(decoration);
            if (identifier == null) {
                throw new IllegalArgumentException("Unknown item: " + decoration);
            }
            tag.add(new StringTag(identifier));
        }
        return tag;
    }
    
    protected ListTag<CompoundTag> convertContainer(final UserConnection connection, final Item[] value) {
        final ListTag<CompoundTag> tag = new ListTag<CompoundTag>(CompoundTag.class);
        final ListTag<CompoundTag> items = this.convertItemArray(connection, value);
        for (int i = 0; i < items.size(); ++i) {
            final CompoundTag itemTag = new CompoundTag();
            itemTag.putInt("slot", i);
            itemTag.put("item", items.get(i));
            tag.add(itemTag);
        }
        return tag;
    }
    
    protected CompoundTag convertBlockState(final BlockStateProperties value) {
        final CompoundTag tag = new CompoundTag();
        for (final Map.Entry<String, String> entry : value.properties().entrySet()) {
            tag.putString(entry.getKey(), entry.getValue());
        }
        return tag;
    }
    
    protected ListTag<CompoundTag> convertBees(final Bee[] value) {
        final ListTag<CompoundTag> tag = new ListTag<CompoundTag>(CompoundTag.class);
        for (final Bee bee : value) {
            final CompoundTag beeTag = new CompoundTag();
            if (!bee.entityData().isEmpty()) {
                beeTag.put("entity_data", this.convertNbt(bee.entityData()));
            }
            beeTag.putInt("ticks_in_hive", bee.ticksInHive());
            beeTag.putInt("min_ticks_in_hive", bee.minTicksInHive());
        }
        return tag;
    }
    
    protected StringTag convertLock(final Tag value) {
        return (StringTag)value;
    }
    
    protected CompoundTag convertContainerLoot(final CompoundTag value) {
        return value;
    }
    
    protected void convertModifierData(final CompoundTag tag, final AttributeModifiers1_20_5.ModifierData data) {
        tag.put("uuid", new IntArrayTag(UUIDUtil.toIntArray(data.uuid())));
        tag.putString("name", data.name());
        tag.putDouble("amount", data.amount());
        tag.putString("operation", BlockItemPacketRewriter1_20_5.ATTRIBUTE_OPERATIONS[data.operation()]);
    }
    
    protected void convertPotionEffect(final CompoundTag tag, final PotionEffect effect) {
        final String id = PotionEffects1_20_5.idToKey(effect.effect());
        if (id == null) {
            throw new IllegalArgumentException("Unknown potion effect: " + effect.effect());
        }
        tag.putString("id", id);
        this.convertPotionEffectData(tag, effect.effectData());
    }
    
    protected void convertPotionEffectData(final CompoundTag tag, final PotionEffectData data) {
        if (data.amplifier() != 0) {
            tag.putInt("amplifier", data.amplifier());
        }
        if (data.duration() != 0) {
            tag.putInt("duration", data.duration());
        }
        if (data.ambient()) {
            tag.putBoolean("ambient", true);
        }
        if (!data.showParticles()) {
            tag.putBoolean("show_particles", false);
        }
        tag.putBoolean("show_icon", data.showIcon());
        if (data.hiddenEffect() != null) {
            final CompoundTag hiddenEffect = new CompoundTag();
            this.convertPotionEffectData(hiddenEffect, data.hiddenEffect());
            tag.put("hidden_effect", hiddenEffect);
        }
    }
    
    protected void convertHolderSet(final CompoundTag tag, final String name, final HolderSet set) {
        if (set.hasTagKey()) {
            tag.putString(name, set.tagKey());
        }
        else {
            final ListTag<StringTag> identifiers = new ListTag<StringTag>(StringTag.class);
            for (final int id : set.ids()) {
                final String identifier = Protocol1_20_3To1_20_5.MAPPINGS.blockName(id);
                if (identifier != null) {
                    identifiers.add(new StringTag(identifier));
                }
            }
            tag.put(name, identifiers);
        }
    }
    
    protected ListTag<CompoundTag> convertItemArray(final UserConnection connection, final Item[] value) {
        final ListTag<CompoundTag> tag = new ListTag<CompoundTag>(CompoundTag.class);
        for (final Item item : value) {
            final CompoundTag itemTag = new CompoundTag();
            this.convertItem(connection, itemTag, item);
            tag.add(itemTag);
        }
        return tag;
    }
    
    protected void convertItem(final UserConnection connection, final CompoundTag tag, final Item item) {
        final String identifier = this.mappedIdentifier(item.identifier());
        if (identifier == null) {
            throw new IllegalArgumentException("Unknown item: " + item.identifier());
        }
        tag.putString("id", identifier);
        try {
            tag.put("count", this.convertPositiveInt(item.amount()));
        }
        catch (final IllegalArgumentException ignored) {
            tag.putInt("count", 1);
        }
        final Map<StructuredDataKey<?>, StructuredData<?>> components = item.dataContainer().data();
        tag.put("components", this.toTag(connection, components, true));
    }
    
    protected void convertFilterableString(final CompoundTag tag, final FilterableString string, final int max) {
        tag.put("raw", this.convertString(string.raw(), 0, max));
        if (string.filtered() != null) {
            tag.put("filtered", this.convertString(string.filtered(), 0, max));
        }
    }
    
    protected void convertFilterableComponent(final CompoundTag tag, final FilterableComponent component) {
        tag.put("raw", this.convertComponent(component.raw()));
        if (component.filtered() != null) {
            tag.put("filtered", this.convertComponent(component.filtered()));
        }
    }
    
    protected void convertGlobalPos(final CompoundTag tag, final GlobalBlockPosition position) {
        final CompoundTag posTag = new CompoundTag();
        posTag.putString("dimension", position.dimension());
        posTag.put("pos", new IntArrayTag(new int[] { position.x(), position.y(), position.z() }));
        tag.put("target", posTag);
    }
    
    protected void convertProperties(final CompoundTag tag, final GameProfile.Property[] properties) {
        final ListTag<CompoundTag> propertiesTag = new ListTag<CompoundTag>(CompoundTag.class);
        for (final GameProfile.Property property : properties) {
            final CompoundTag propertyTag = new CompoundTag();
            propertyTag.putString("name", property.name());
            propertyTag.putString("value", property.value());
            if (property.signature() != null) {
                propertyTag.putString("signature", property.signature());
            }
            propertiesTag.add(propertyTag);
        }
        tag.put("properties", propertiesTag);
    }
    
    protected void convertBannerPattern(final CompoundTag tag, final Holder<BannerPattern> pattern) {
        if (pattern.hasId()) {
            tag.putString("pattern", BannerPatterns1_20_5.idToKey(pattern.id()));
            return;
        }
        final BannerPattern bannerPattern = pattern.value();
        final CompoundTag patternTag = new CompoundTag();
        patternTag.put("asset_id", this.convertIdentifier(bannerPattern.assetId()));
        patternTag.putString("translation_key", bannerPattern.translationKey());
        tag.put("pattern", patternTag);
    }
    
    protected IntTag convertPositiveInt(final Integer value) {
        return this.convertIntRange(value, 1, Integer.MAX_VALUE);
    }
    
    protected IntTag convertNonNegativeInt(final Integer value) {
        return this.convertIntRange(value, 0, Integer.MAX_VALUE);
    }
    
    protected IntTag convertIntRange(final Integer value, final int min, final int max) {
        return new IntTag(this.checkIntRange(min, max, value));
    }
    
    protected FloatTag convertPositiveFloat(final Float value) {
        return this.convertFloatRange(value, 0.0f, Float.MAX_VALUE);
    }
    
    protected FloatTag convertFloatRange(final Float value, final float min, final float max) {
        return new FloatTag(this.checkFloatRange(min, max, value));
    }
    
    protected StringTag convertString(final String value, final int min, final int max) {
        return new StringTag(this.checkStringRange(min, max, value));
    }
    
    protected ByteTag convertUnsignedByte(final byte value) {
        if (value > 255) {
            throw new IllegalArgumentException("Value out of range: " + value);
        }
        return new ByteTag(value);
    }
    
    protected StringTag convertComponent(final Tag value) {
        return this.convertComponent(value, Integer.MAX_VALUE);
    }
    
    protected StringTag convertComponent(final Tag value, final int max) {
        final String json = this.outputSerializerVersion().toString(this.outputSerializerVersion().toComponent(value));
        return new StringTag(this.checkStringRange(0, max, json));
    }
    
    protected ListTag<StringTag> convertComponents(final Tag[] value, final int maxLength) {
        this.checkIntRange(0, maxLength, value.length);
        final ListTag<StringTag> listTag = new ListTag<StringTag>(StringTag.class);
        for (final Tag tag : value) {
            final String json = this.outputSerializerVersion().toString(this.outputSerializerVersion().toComponent(tag));
            listTag.add(new StringTag(json));
        }
        return listTag;
    }
    
    protected StringTag convertEnumEntry(final Integer value, final String... values) {
        Preconditions.checkArgument(value >= 0 && value < values.length, "Enum value out of range: " + value);
        return new StringTag(values[value]);
    }
    
    protected CompoundTag convertUnit() {
        return new CompoundTag();
    }
    
    protected CompoundTag convertNbt(final CompoundTag tag) {
        return tag;
    }
    
    protected CompoundTag convertNbtWithId(final CompoundTag tag) {
        if (tag.getStringTag("id") == null) {
            throw new IllegalArgumentException("Missing id tag in nbt: " + tag);
        }
        return tag;
    }
    
    protected StringTag convertIdentifier(final String value) {
        if (!Key.isValid(value)) {
            throw new IllegalArgumentException("Invalid identifier: " + value);
        }
        return new StringTag(value);
    }
    
    protected StringTag convertDyeColor(final Integer value) {
        return new StringTag(DyeColors.colorById(value));
    }
    
    protected int checkIntRange(final int min, final int max, final int value) {
        Preconditions.checkArgument(value >= min && value <= max, "Value out of range: " + value);
        return value;
    }
    
    protected float checkFloatRange(final float min, final float max, final float value) {
        Preconditions.checkArgument(value >= min && value <= max, "Value out of range: " + value);
        return value;
    }
    
    protected String checkStringRange(final int min, final int max, final String value) {
        final int length = value.length();
        Preconditions.checkArgument(length >= min && length <= max, "Value out of range: " + value);
        return value;
    }
    
    protected <T> void registerEmpty(final StructuredDataKey<T> key) {
        this.converters.put(key, new ConverterPair<Object>(null, null));
    }
    
    protected <T> void register(final StructuredDataKey<T> key, final DataConverter<T> dataConverter) {
        this.converters.put(key, new ConverterPair<Object>((DataConverter<Object>)dataConverter, null));
    }
    
    protected <T> void register(final StructuredDataKey<T> key, final SimpleDataConverter<T> dataConverter) {
        final DataConverter<T> converter = ($, value) -> dataConverter.convert(value);
        this.converters.put(key, new ConverterPair<Object>((DataConverter<Object>)converter, null));
    }
    
    protected <T> void register(final StructuredDataKey<T> key, final DataConverter<T> dataConverter, final TagConverter<T> tagConverter) {
        this.converters.put(key, new ConverterPair<Object>((DataConverter<Object>)dataConverter, (TagConverter<Object>)tagConverter));
    }
    
    protected <T> DataConverter<T> dataConverter(final StructuredDataKey<T> key) {
        final ConverterPair<T> converters = (ConverterPair<T>)this.converters.get(key);
        return (converters != null) ? converters.dataConverter : null;
    }
    
    protected <T> TagConverter<T> tagConverter(final StructuredDataKey<T> key) {
        final ConverterPair<T> converters = (ConverterPair<T>)this.converters.get(key);
        return (converters != null) ? converters.tagConverter : null;
    }
    
    @Override
    protected SerializerVersion inputSerializerVersion() {
        return SerializerVersion.V1_20_3;
    }
    
    @Override
    protected SerializerVersion outputSerializerVersion() {
        return SerializerVersion.V1_20_5;
    }
    
    record ConverterPair<T>(DataConverter<T> dataConverter, TagConverter<T> tagConverter) {}
    
    @FunctionalInterface
    protected interface SimpleDataConverter<T>
    {
        Tag convert(final T p0);
    }
    
    @FunctionalInterface
    protected interface DataConverter<T>
    {
        Tag convert(final UserConnection p0, final T p1);
    }
    
    @FunctionalInterface
    protected interface TagConverter<T>
    {
        T convert(final Tag p0);
    }
}
