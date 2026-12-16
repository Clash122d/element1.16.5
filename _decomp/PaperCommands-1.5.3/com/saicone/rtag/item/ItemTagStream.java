// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item;

import org.bukkit.Material;
import java.util.Iterator;
import com.saicone.rtag.util.ChatComponent;
import java.util.Map;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagCompound;
import com.saicone.rtag.util.ServerInstance;
import com.saicone.rtag.item.mirror.IComponentMirror;
import com.saicone.rtag.item.mirror.IBundleMirror;
import com.saicone.rtag.item.mirror.IEffectMirror;
import com.saicone.rtag.item.mirror.IContainerMirror;
import com.saicone.rtag.item.mirror.IEnchantMirror;
import com.saicone.rtag.item.mirror.IDisplayMirror;
import com.saicone.rtag.item.mirror.IMaterialMirror;
import com.saicone.rtag.item.mirror.IAttributeMirror;
import com.saicone.rtag.item.mirror.ISkullOwnerMirror;
import com.saicone.rtag.item.mirror.IPotionMirror;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import com.saicone.rtag.stream.TStream;

public class ItemTagStream extends TStream<ItemStack>
{
    public static final ItemTagStream INSTANCE;
    private final List<ItemMirror> mirror;
    private final float version;
    private final String versionKey;
    
    public static ItemTagStream ofVersion(final float minVersion, final float currentVersion) {
        return ofVersion(minVersion, currentVersion, "rtagDataVersion");
    }
    
    public static ItemTagStream ofVersion(final float minVersion, final float currentVersion, final String versionKey) {
        if (minVersion > currentVersion) {
            throw new IllegalArgumentException("The minimum supported version cannot be less than current server version");
        }
        final List<ItemMirror> mirrors = new ArrayList<ItemMirror>();
        final ItemTagStream instance = new ItemTagStream(mirrors, currentVersion, versionKey);
        if (minVersion <= 20.03f) {
            if (minVersion <= 20.01f) {
                mirrors.add(new IPotionMirror(minVersion < 9.0f));
            }
            if (minVersion < 16.0f) {
                mirrors.add(new ISkullOwnerMirror());
                mirrors.add(new IAttributeMirror());
            }
            mirrors.add(new IMaterialMirror());
            if (minVersion < 14.0f) {
                mirrors.add(new IDisplayMirror(minVersion < 13.0f));
            }
            if (minVersion < 13.0f || currentVersion < 13.0f) {
                mirrors.add(new IEnchantMirror(currentVersion));
            }
            if (currentVersion >= 9.0f) {
                mirrors.add(new IContainerMirror(instance, false));
                if (currentVersion >= 14.0f) {
                    mirrors.add(new IEffectMirror(currentVersion));
                    if (currentVersion >= 17.0f) {
                        mirrors.add(new IBundleMirror(instance, false));
                    }
                }
            }
            if (currentVersion >= 20.04f) {
                mirrors.add(new IComponentMirror());
            }
            else {
                mirrors.add(0, new IComponentMirror());
            }
        }
        else {
            mirrors.add(new IComponentMirror());
            mirrors.add(new IMaterialMirror());
            mirrors.add(new IContainerMirror(instance, true));
            mirrors.add(new IBundleMirror(instance, true));
        }
        return instance;
    }
    
    public ItemTagStream() {
        this(new ArrayList<ItemMirror>());
    }
    
    public ItemTagStream(final List<ItemMirror> mirror) {
        this(mirror, ServerInstance.VERSION, "rtagDataVersion");
    }
    
    public ItemTagStream(final List<ItemMirror> mirror, final float version, final String versionKey) {
        this.mirror = mirror;
        this.version = version;
        this.versionKey = versionKey;
    }
    
    public List<ItemMirror> getMirror() {
        return this.mirror;
    }
    
    public float getVersion() {
        return this.version;
    }
    
    public Float getVersion(final Object compound) {
        final Object version = TagBase.getValue(TagCompound.get(compound, this.getVersionKey()));
        if (version instanceof Number) {
            return ((Number)version).floatValue();
        }
        return ItemData.getItemVersion(compound);
    }
    
    public String getVersionKey() {
        return this.versionKey;
    }
    
    @Override
    public Object extract(final ItemStack object) {
        final Object compound = ItemObject.save(ItemObject.asNMSCopy(object));
        try {
            this.onSave(compound);
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
        return compound;
    }
    
    @Override
    public ItemStack build(final Object compound) {
        try {
            this.onLoad(compound);
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
        return ItemObject.asBukkitCopy(ItemObject.newItem(compound));
    }
    
    public Map<String, Object> toReadableMap(final ItemStack item) {
        return this.parseMap(this.toMap(item), this.getVersion(), true);
    }
    
    public ItemStack fromReadableMap(final Map<String, Object> map) {
        if (map.containsKey(this.getVersionKey())) {
            return this.fromMap(this.parseMap(map, map.getOrDefault(this.getVersionKey(), this.getVersion()).floatValue(), false));
        }
        return this.fromMap(map);
    }
    
    private Map<String, Object> parseMap(final Map<String, Object> map, final float version, final boolean readable) {
        if (version < 13.0f) {
            return map;
        }
        final boolean useComponent = version >= 20.04f;
        Map<String, Object> components;
        if (useComponent) {
            components = map.get("components");
        }
        else {
            final Map<String, Object> tag = map.get("tag");
            if (tag == null) {
                return map;
            }
            components = tag.get("display");
        }
        if (components != null) {
            final String nameKey = useComponent ? "minecraft:custom_name" : "Name";
            final String name = components.get(nameKey);
            if (name != null) {
                components.put(nameKey, this.parseText(name, readable));
            }
            if (version >= 14.0f) {
                final List<String> lore = components.get(useComponent ? "minecraft:lore" : "Lore");
                if (lore != null) {
                    lore.replaceAll(line -> this.parseText(line, readable));
                }
            }
        }
        return map;
    }
    
    private String parseText(final String s, final boolean readable) {
        if (ChatComponent.isChatComponent(s)) {
            if (readable) {
                return ChatComponent.toString(s);
            }
        }
        else if (!readable) {
            return ChatComponent.toJson(s);
        }
        return s;
    }
    
    public void onSave(final Object compound) {
        if (compound != null) {
            TagCompound.set(compound, this.getVersionKey(), TagBase.newTag(this.getVersion()));
        }
    }
    
    public void onLoad(final Object compound) {
        final Float version = this.getVersion(compound);
        if (version != null && !this.versionMatches(version, this.getVersion())) {
            this.onLoad(compound, version, this.getVersion());
        }
    }
    
    public void onLoad(final Object compound, final float from, final float to) {
        final String id = (String)TagBase.getValue(TagCompound.get(compound, "id"));
        if (id == null) {
            return;
        }
        final Object components = TagCompound.get(compound, (from >= 20.04f) ? "components" : "tag");
        if (from > to) {
            if (components == null) {
                for (final ItemMirror item : this.mirror) {
                    item.downgrade(compound, id, from, to);
                }
            }
            else {
                for (final ItemMirror item : this.mirror) {
                    item.downgrade(compound, id, components, from, to);
                }
            }
        }
        else if (components == null) {
            for (final ItemMirror item : this.mirror) {
                item.upgrade(compound, id, from, to);
            }
        }
        else {
            for (final ItemMirror item : this.mirror) {
                item.upgrade(compound, id, components, from, to);
            }
        }
    }
    
    protected boolean versionMatches(final float from, final float to) {
        if (from < 19.02f && to < 19.02f) {
            return (int)from == (int)to;
        }
        return from == to;
    }
    
    @Override
    public String listToBase64(final List<ItemStack> items) {
        final List<ItemStack> filter = new ArrayList<ItemStack>();
        for (final ItemStack item : items) {
            if (item != null && item.getType() != Material.AIR) {
                filter.add(item);
            }
        }
        return super.listToBase64(filter);
    }
    
    static {
        INSTANCE = ofVersion(8.0f, ServerInstance.VERSION);
    }
}
