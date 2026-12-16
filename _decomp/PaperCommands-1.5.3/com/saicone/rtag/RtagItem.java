// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag;

import java.util.function.Function;
import java.util.function.Consumer;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import com.saicone.rtag.util.ChatComponent;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagList;
import com.saicone.rtag.util.EnchantmentTag;
import org.bukkit.Material;
import com.saicone.rtag.util.OptionalType;
import java.util.Map;
import com.saicone.rtag.data.ComponentType;
import org.jetbrains.annotations.ApiStatus;
import com.saicone.rtag.tag.TagCompound;
import com.saicone.rtag.item.ItemObject;
import com.saicone.rtag.util.ServerInstance;
import java.util.Optional;
import com.saicone.rtag.data.DataComponent;
import java.util.List;
import org.bukkit.inventory.ItemStack;

public class RtagItem extends RtagEditor<ItemStack, RtagItem>
{
    private static final List<String> HIDE_FLAGS;
    private final Object components;
    private transient DataComponent.Builder<Optional<?>> patch;
    private transient boolean edited;
    private transient boolean copied;
    
    public static RtagItem of(final ItemStack item) {
        return new RtagItem(item);
    }
    
    public static RtagItem of(final Rtag rtag, final ItemStack item) {
        return new RtagItem(rtag, item);
    }
    
    public RtagItem(final ItemStack item) {
        this(Rtag.INSTANCE, item);
    }
    
    public RtagItem(final Rtag rtag, final ItemStack item) {
        super(rtag, item);
        this.edited = false;
        this.copied = true;
        this.components = (ServerInstance.Release.COMPONENT ? DataComponent.Holder.getComponents(this.getLiteralObject()) : null);
    }
    
    public RtagItem(final Rtag rtag, final ItemStack item, final Object mcItem) {
        super(rtag, item, mcItem);
        this.edited = false;
        this.copied = true;
        this.components = (ServerInstance.Release.COMPONENT ? DataComponent.Holder.getComponents(mcItem) : null);
    }
    
    public RtagItem(final Rtag rtag, final ItemStack item, final Object mcItem, final Object tag) {
        super(rtag, item, mcItem, tag);
        this.edited = false;
        this.copied = true;
        this.components = (ServerInstance.Release.COMPONENT ? DataComponent.Holder.getComponents(mcItem) : null);
    }
    
    public ItemStack getItem() {
        return ((RtagEditor<ItemStack, EditorT>)this).getTypeObject();
    }
    
    @Override
    protected RtagItem getEditor() {
        return this;
    }
    
    @Override
    public Object getLiteralObject(final ItemStack item) {
        final ItemStack craftItem = ItemObject.getCraftStack(item);
        if (craftItem == null) {
            this.copied = true;
            return ItemObject.asNMSCopy(item);
        }
        this.copied = false;
        return ItemObject.getUncheckedHandle(craftItem);
    }
    
    public Object getLiteralTag() {
        return this.tag;
    }
    
    @Override
    public Object getTag() {
        if (!this.edited) {
            this.tag = ((this.tag == null) ? TagCompound.newTag() : TagCompound.clone(this.tag));
            this.edited = true;
        }
        return this.tag;
    }
    
    @Override
    public Object getTag(final Object item) {
        return ItemObject.getCustomDataTag(item);
    }
    
    @ApiStatus.Experimental
    public Object getComponents() {
        return this.components;
    }
    
    private DataComponent.Builder<Optional<?>> getPatch() {
        if (this.patch == null) {
            this.patch = DataComponent.Patch.builder();
        }
        return this.patch;
    }
    
    @Override
    public ItemStack load() {
        final Object literal = this.loadInto(this.getLiteralObject());
        if (this.copied) {
            ItemObject.loadHandle(((RtagEditor<ItemStack, EditorT>)this).getTypeObject(), literal);
        }
        return ((RtagEditor<ItemStack, EditorT>)this).getTypeObject();
    }
    
    public ItemStack loadCopy() {
        final Object copy = this.loadInto(ItemObject.copy(this.getLiteralObject()));
        if (this.copied) {
            return ItemObject.asBukkitCopy(copy);
        }
        return ItemObject.asCraftMirror(copy);
    }
    
    public <T> T loadInto(final T item) {
        if (this.edited) {
            ItemObject.setCustomDataTag(item, this.tag);
        }
        if (this.patch != null) {
            ItemObject.apply(item, this.patch.build());
        }
        return item;
    }
    
    @Override
    public void update(final Object object) {
        this.edited = false;
        super.update(object);
    }
    
    @ApiStatus.Experimental
    public boolean hasComponent(final Object type) {
        final Object componentType = ComponentType.of(type);
        if (this.patch != null && this.patch.has(componentType)) {
            return this.patch.get(componentType).isPresent();
        }
        return DataComponent.Map.has(this.components, componentType);
    }
    
    @Override
    public boolean set(final Object value) {
        if (value == null) {
            this.edited = true;
            this.tag = null;
            return true;
        }
        return super.set(value) && (this.edited = true);
    }
    
    @ApiStatus.Experimental
    public void setComponent(final Object type) {
        this.getPatch().set(ComponentType.of(type), Optional.of(Rtag.UNIT));
    }
    
    @ApiStatus.Experimental
    public void setComponent(final Object type, final Object value) {
        final Object parsed = ComponentType.parse(type, value).orElseThrow(() -> new RuntimeException("Cannot parse provided value into defined component type"));
        this.getPatch().set(ComponentType.of(type), Optional.of(parsed));
    }
    
    @ApiStatus.Experimental
    public void removeComponent(final Object type) {
        this.getPatch().remove(ComponentType.of(type));
    }
    
    @Override
    public Map<String, Object> get() {
        return (this.tag == null) ? Map.of() : super.get();
    }
    
    @Override
    public <V> V get(final Object... path) {
        return (this.tag == null) ? null : super.get(path);
    }
    
    @Override
    public OptionalType getOptional(final Object... path) {
        return (this.tag == null) ? OptionalType.EMPTY : super.getOptional(path);
    }
    
    @Override
    public Object getExact(final Object... path) {
        return (this.tag == null) ? null : super.getExact(path);
    }
    
    @ApiStatus.Experimental
    public Object getComponent(final Object type) {
        final Object componentType = ComponentType.of(type);
        if (this.patch != null && this.patch.has(componentType)) {
            return this.patch.get(componentType).orElse(null);
        }
        return DataComponent.Map.get(this.components, componentType);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public boolean hasHideFlags(final int... hideFlags) {
        if (ServerInstance.Release.COMPONENT) {
            for (final int ordinal : hideFlags) {
                if (ordinal < 0 || ordinal >= RtagItem.HIDE_FLAGS.size()) {
                    return false;
                }
                if (ordinal == 5 && this.getItem().getType() != Material.ENCHANTED_BOOK) {
                    if (!this.hasComponent("minecraft:hide_additional_tooltip")) {
                        return false;
                    }
                }
                else {
                    final String name = RtagItem.HIDE_FLAGS.get(ordinal);
                    final Object component = DataComponent.Map.get(this.components, ComponentType.of(name));
                    if (component == null) {
                        return false;
                    }
                    final Map<String, Object> map = ComponentType.encodeJava(name, component).orElse(null);
                    if (map == null || !Boolean.FALSE.equals(map.get("show_in_tooltip"))) {
                        return false;
                    }
                }
            }
            return true;
        }
        return this.hasEnum(hideFlags, new Object[] { "HideFlags" });
    }
    
    public boolean hasEnchantment(final Object enchant) {
        if (ServerInstance.Release.COMPONENT) {
            final EnchantmentTag tag = EnchantmentTag.of(enchant);
            return tag != null && this.getItem().containsEnchantment(tag.getEnchantment());
        }
        return this.getEnchantment(enchant) != null;
    }
    
    public void fixSerialization() {
        if (ServerInstance.MAJOR_VERSION < 14) {
            return;
        }
        if (ServerInstance.Release.COMPONENT) {
            return;
        }
        final Object tag = this.getExact("display", "Lore");
        if (tag != null) {
            final List<Object> lore = TagList.getValue(tag);
            for (int i = 0; i < lore.size(); ++i) {
                final String line = (String)TagBase.getValue(lore.get(i));
                if (ChatComponent.isChatComponent(line)) {
                    lore.set(i, TagBase.newTag(ChatComponent.toJson(ChatComponent.toString(line))));
                }
            }
        }
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public boolean addHideFlags(final int... hideFlags) {
        if (ServerInstance.Release.COMPONENT) {
            boolean result = false;
            for (final int ordinal : hideFlags) {
                if (ordinal >= 0) {
                    if (ordinal < RtagItem.HIDE_FLAGS.size()) {
                        if (ordinal == 5 && this.getItem().getType() != Material.ENCHANTED_BOOK) {
                            result = true;
                            this.setComponent("minecraft:hide_additional_tooltip");
                        }
                        else {
                            final String name = RtagItem.HIDE_FLAGS.get(ordinal);
                            final Object component = DataComponent.Map.get(this.components, ComponentType.of(name));
                            if (component == null) {
                                result = true;
                                this.setComponent(name, Map.of("show_in_tooltip", false));
                            }
                            else {
                                Map<String, Object> map = ComponentType.encodeJava(name, component).orElse(null);
                                if (map != null) {
                                    if (!Boolean.FALSE.equals(map.get("show_in_tooltip"))) {
                                        result = true;
                                        map = new HashMap<String, Object>(map);
                                        map.put("show_in_tooltip", false);
                                        this.setComponent(name, map);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return result;
        }
        return this.addEnum(hideFlags, new Object[] { "HideFlags" });
    }
    
    public boolean addEnchantment(final Object enchant, final int level) {
        final EnchantmentTag tag = EnchantmentTag.of(enchant);
        if (tag == null) {
            return false;
        }
        if (ServerInstance.Release.COMPONENT) {
            this.getItem().addUnsafeEnchantment(tag.getEnchantment(), level);
            return true;
        }
        final Object enchantment = this.getEnchantment(tag);
        if (enchantment == null) {
            return this.add(Map.of("id", tag.getKey(), "lvl", level), EnchantmentTag.getEnchantmentKey(((RtagEditor<ItemStack, EditorT>)this).getTypeObject()));
        }
        TagCompound.set(enchantment, "lvl", TagBase.newTag(level));
        return true;
    }
    
    public boolean setUnbreakable(final boolean unbreakable) {
        if (ServerInstance.Release.COMPONENT) {
            this.setComponent("minecraft:unbreakable", Map.of());
            return true;
        }
        return this.set(unbreakable, "Unbreakable");
    }
    
    public boolean setCustomModelData(final Integer model) {
        if (ServerInstance.Release.COMPONENT) {
            if (model == null) {
                this.removeComponent("minecraft:custom_model_data");
            }
            else {
                this.setComponent("minecraft:custom_model_data", model);
            }
            return true;
        }
        return this.set(model, "CustomModelData");
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public boolean setHideFlags(final int... hideFlags) {
        if (!ServerInstance.Release.COMPONENT) {
            return this.setEnum(hideFlags, new Object[] { "HideFlags" });
        }
        final boolean result = this.addHideFlags(hideFlags);
        final Set<Integer> toRemove = new HashSet<Integer>(Set.of(0, 1, 2, 3, 4, 5, 6, 7));
        for (final int ordinal : hideFlags) {
            toRemove.remove(ordinal);
        }
        if (toRemove.isEmpty()) {
            return result;
        }
        final int[] flags = new int[toRemove.size()];
        int index = 0;
        for (final Integer ordinal2 : toRemove) {
            flags[index] = ordinal2;
            ++index;
        }
        return this.removeHideFlags(flags) || result;
    }
    
    public boolean setRepairCost(final int cost) {
        if (ServerInstance.Release.COMPONENT) {
            DataComponent.MapPatch.set(this.components, ComponentType.of("minecraft:repair_cost"), cost);
            return true;
        }
        return this.set(cost, "RepairCost");
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public boolean removeHideFlags(final int... hideFlags) {
        if (ServerInstance.Release.COMPONENT) {
            boolean result = false;
            for (final int ordinal : hideFlags) {
                if (ordinal >= 0) {
                    if (ordinal < RtagItem.HIDE_FLAGS.size()) {
                        if (ordinal == 5 && this.getItem().getType() != Material.ENCHANTED_BOOK) {
                            result = (result || this.hasComponent("minecraft:hide_additional_tooltip"));
                            this.removeComponent("minecraft:hide_additional_tooltip");
                        }
                        else {
                            final String name = RtagItem.HIDE_FLAGS.get(ordinal);
                            final Object component = DataComponent.Map.get(this.components, ComponentType.of(name));
                            if (component != null) {
                                Map<String, Object> map = ComponentType.encodeJava(name, component).orElse(null);
                                if (map != null && Boolean.FALSE.equals(map.get("show_in_tooltip"))) {
                                    result = true;
                                    if (map.size() == 1) {
                                        this.removeComponent(name);
                                    }
                                    else {
                                        map = new HashMap<String, Object>(map);
                                        map.put("show_in_tooltip", true);
                                        this.setComponent(name, map);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return result;
        }
        return this.removeEnum(hideFlags, new Object[] { "HideFlags" });
    }
    
    public int removeEnchantment(final EnchantmentTag enchant) {
        final EnchantmentTag tag = EnchantmentTag.of(enchant);
        if (tag == null) {
            return 0;
        }
        if (ServerInstance.Release.COMPONENT) {
            return this.getItem().removeEnchantment(tag.getEnchantment());
        }
        final String enchantmentKey = EnchantmentTag.getEnchantmentKey(((RtagEditor<ItemStack, EditorT>)this).getTypeObject());
        final Object enchantments = this.getExact(enchantmentKey);
        if (enchantments == null) {
            return 0;
        }
        final List<Object> list = TagList.getValue(enchantments);
        if (list.isEmpty()) {
            return 0;
        }
        int index = -1;
        int level = 0;
        for (int i = 0; i < list.size(); ++i) {
            final Object o = list.get(i);
            if (tag.compareKey(TagBase.getValue(TagCompound.get(o, "id")))) {
                index = i;
                level = Integer.parseInt(String.valueOf(TagBase.getValue(TagCompound.get(o, "lvl"))));
                break;
            }
        }
        if (index < 0) {
            return 0;
        }
        if (list.size() == 1) {
            this.remove(enchantmentKey);
        }
        else {
            final List<Object> listCopy = new ArrayList<Object>();
            for (int j = 0; j < list.size(); ++j) {
                if (index != j) {
                    listCopy.add(list.get(j));
                }
            }
            this.set(listCopy, enchantmentKey);
        }
        return level;
    }
    
    public Integer getCustomModelData() {
        if (ServerInstance.Release.COMPONENT) {
            return ComponentType.encodeJava("minecraft:custom_model_data", this.getComponent("minecraft:custom_model_data")).orElse(null);
        }
        return this.get("CustomModelData");
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public Set<Integer> getHideFlags() {
        if (ServerInstance.Release.COMPONENT) {
            final Set<Integer> hideFlags = new HashSet<Integer>();
            if (this.getItem().hasItemMeta()) {
                for (final ItemFlag flag : this.getItem().getItemMeta().getItemFlags()) {
                    hideFlags.add(flag.ordinal());
                }
            }
            return hideFlags;
        }
        return this.getOptional("HideFlags").asOrdinalSet(8);
    }
    
    public int getRepairCost() {
        if (ServerInstance.Release.COMPONENT) {
            return (int)DataComponent.Map.get(this.components, ComponentType.of("minecraft:repair_cost"));
        }
        return this.getOptional("RepairCost").or(0);
    }
    
    public Object getEnchantment(final Object enchant) {
        final EnchantmentTag tag = EnchantmentTag.of(enchant);
        if (tag == null) {
            return null;
        }
        if (ServerInstance.Release.COMPONENT) {
            final int level = this.getItem().getEnchantmentLevel(tag.getEnchantment());
            if (level > 0) {
                return TagCompound.newTag(RtagMirror.INSTANCE, Map.of("id", tag.getKey(), "lvl", level));
            }
        }
        else {
            final Object enchantments = this.getExact(EnchantmentTag.getEnchantmentKey(((RtagEditor<ItemStack, EditorT>)this).getTypeObject()));
            if (enchantments != null) {
                for (final Object o : TagList.getValue(enchantments)) {
                    if (tag.compareKey(TagBase.getValue(TagCompound.get(o, "id")))) {
                        return o;
                    }
                }
            }
        }
        return null;
    }
    
    public int getEnchantmentLevel(final Object enchant) {
        if (ServerInstance.Release.COMPONENT) {
            final EnchantmentTag tag = EnchantmentTag.of(enchant);
            if (tag == null) {
                return 0;
            }
            return this.getItem().getEnchantmentLevel(tag.getEnchantment());
        }
        else {
            final Object enchantment = this.getEnchantment(enchant);
            if (enchantment == null) {
                return 0;
            }
            final Object lvl = TagBase.getValue(TagCompound.get(enchantment, "lvl"));
            return (lvl == null) ? -1 : Integer.parseInt(String.valueOf(lvl));
        }
    }
    
    public Map<EnchantmentTag, Integer> getEnchantments() {
        final Map<EnchantmentTag, Integer> enchants = new HashMap<EnchantmentTag, Integer>();
        if (ServerInstance.Release.COMPONENT) {
            for (final Map.Entry<Enchantment, Integer> entry : this.getItem().getEnchantments().entrySet()) {
                enchants.put(EnchantmentTag.of(entry.getKey()), entry.getValue());
            }
            return enchants;
        }
        final Object enchantments = this.getExact(EnchantmentTag.getEnchantmentKey(((RtagEditor<ItemStack, EditorT>)this).getTypeObject()));
        if (enchantments == null) {
            return enchants;
        }
        for (final EnchantmentTag value : EnchantmentTag.VALUES) {
            for (final Object o : TagList.getValue(enchantments)) {
                if (value.compareKey(TagBase.getValue(TagCompound.get(o, "id")))) {
                    enchants.put(value, Integer.parseInt(String.valueOf(TagBase.getValue(TagCompound.get(o, "lvl")))));
                }
            }
        }
        return enchants;
    }
    
    public boolean isUnbreakable() {
        if (ServerInstance.Release.COMPONENT) {
            return DataComponent.Map.has(this.components, ComponentType.of("minecraft:unbreakable"));
        }
        return this.getOptional("Unbreakable").asBoolean(false);
    }
    
    public static <T extends ItemStack> T edit(final T item, final Consumer<RtagItem> consumer) {
        return edit(Rtag.INSTANCE, item, consumer);
    }
    
    public static <T extends ItemStack, R> R edit(final T item, final Function<RtagItem, R> function) {
        return edit(Rtag.INSTANCE, item, function);
    }
    
    public static <T extends ItemStack> T edit(final Rtag rtag, final T item, final Consumer<RtagItem> consumer) {
        ((RtagEditor<T, RtagItem>)new RtagItem(rtag, item)).edit(consumer).load();
        return item;
    }
    
    public static <T extends ItemStack, R> R edit(final Rtag rtag, final T item, final Function<RtagItem, R> function) {
        return function.apply(new RtagItem(rtag, item));
    }
    
    static {
        HIDE_FLAGS = List.of("minecraft:enchantments", "minecraft:attribute_modifiers", "minecraft:unbreakable", "minecraft:can_break", "minecraft:can_place_on", "minecraft:stored_enchantments", "minecraft:dyed_color", "minecraft:trim");
    }
}
