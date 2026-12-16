// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.items;

import java.util.Objects;
import org.bukkit.potion.PotionType;
import com.earth2me.essentials.utils.EnumUtil;
import java.util.Collection;
import com.earth2me.essentials.utils.MaterialUtil;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Material;
import net.ess3.provider.PersistentDataProvider;
import net.ess3.provider.SpawnerItemProvider;
import org.bukkit.inventory.meta.Damageable;
import net.ess3.provider.PotionMetaProvider;
import org.bukkit.inventory.meta.PotionMeta;
import net.ess3.api.TranslatableException;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.HashSet;
import java.util.HashMap;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.ManagedFile;
import java.util.Set;
import java.util.Map;
import com.google.gson.Gson;

public class FlatItemDb extends AbstractItemDb
{
    private static final Gson gson;
    private final transient Map<String, ItemData> items;
    private final transient Map<String, String> itemAliases;
    private final transient Set<String> allAliases;
    private transient ManagedFile file;
    
    public FlatItemDb(final IEssentials ess) {
        super(ess);
        this.items = new HashMap<String, ItemData>();
        this.itemAliases = new HashMap<String, String>();
        this.allAliases = new HashSet<String>();
        this.file = null;
    }
    
    @Override
    public void reloadConfig() {
        if (this.file == null) {
            this.file = new ManagedFile("items.json", this.ess);
        }
        this.rebuild();
        this.ess.getLogger().info(String.format("Loaded %s items from items.json.", this.listNames().size()));
    }
    
    private void rebuild() {
        this.reset();
        final String json = this.file.getLines().stream().filter(line -> !line.startsWith("#")).collect((Collector<? super Object, ?, String>)Collectors.joining());
        this.loadJSON(String.join("\n", json));
        this.ready = true;
    }
    
    private void reset() {
        this.ready = false;
        this.items.clear();
        this.itemAliases.clear();
        this.allAliases.clear();
    }
    
    private void loadJSON(final String source) {
        final JsonObject map = new JsonParser().parse(source).getAsJsonObject();
        for (final Map.Entry<String, JsonElement> entry : map.entrySet()) {
            final String key = entry.getKey();
            final JsonElement element = entry.getValue();
            boolean valid = false;
            if (element.isJsonObject()) {
                final ItemData data = (ItemData)FlatItemDb.gson.fromJson(element, (Class)ItemData.class);
                this.items.put(key, data);
                valid = true;
            }
            else {
                try {
                    final String target = element.getAsString();
                    this.itemAliases.put(key, target);
                    valid = true;
                }
                catch (final Exception ex) {}
            }
            if (valid) {
                this.allAliases.add(key);
            }
            else {
                this.ess.getLogger().warning(String.format("Failed to add item: \"%s\": %s", key, element.toString()));
            }
        }
    }
    
    @Override
    public ItemStack get(String id, final boolean useResolvers) throws Exception {
        if (useResolvers) {
            final ItemStack resolved = this.tryResolverDeserialize(id);
            if (resolved != null) {
                return resolved;
            }
        }
        id = id.toLowerCase();
        final String[] split = id.split("(?<!^minecraft):");
        final ItemData data = this.getByName(split[0]);
        if (data == null) {
            throw new TranslatableException("unknownItemName", new Object[] { id });
        }
        final Material material = data.getMaterial();
        if (!material.isItem()) {
            throw new TranslatableException("unableToSpawnItem", new Object[] { id });
        }
        final ItemStack stack = new ItemStack(material);
        stack.setAmount(material.getMaxStackSize());
        final ItemData.EssentialPotionData potionData = data.getPotionData();
        if (potionData != null && stack.getItemMeta() instanceof PotionMeta) {
            this.ess.provider(PotionMetaProvider.class).setBasePotionType(stack, potionData.getType(), potionData.isExtended(), potionData.isUpgraded());
        }
        final ItemMeta meta = stack.getItemMeta();
        if (split.length > 1 && meta instanceof Damageable) {
            final Damageable damageMeta = (Damageable)meta;
            damageMeta.setDamage(Integer.parseInt(split[1]));
        }
        stack.setItemMeta(meta);
        final EntityType entity = data.getEntity();
        if (entity != null && material.toString().contains("SPAWNER")) {
            this.ess.provider(SpawnerItemProvider.class).setEntityType(stack, entity);
            this.ess.provider(PersistentDataProvider.class).set(stack, "convert", "true");
        }
        return stack;
    }
    
    private ItemData getByName(String name) {
        name = name.toLowerCase();
        if (this.items.containsKey(name)) {
            return this.items.get(name);
        }
        if (this.itemAliases.containsKey(name)) {
            return this.items.get(this.itemAliases.get(name));
        }
        return null;
    }
    
    @Override
    public List<String> nameList(final ItemStack item) {
        final List<String> names = new ArrayList<String>();
        final String primaryName = this.name(item);
        names.add(primaryName);
        for (final Map.Entry<String, String> entry : this.itemAliases.entrySet()) {
            if (entry.getValue().equalsIgnoreCase(primaryName)) {
                names.add(entry.getKey());
            }
        }
        return names;
    }
    
    @Override
    public String name(final ItemStack item) {
        final ItemData data = this.lookup(item);
        for (final Map.Entry<String, ItemData> entry : this.items.entrySet()) {
            if (entry.getValue().equals(data)) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    @Deprecated
    @Override
    public int getLegacyId(final Material material) {
        throw new UnsupportedOperationException("Legacy IDs aren't supported on this version.");
    }
    
    private ItemData lookup(final ItemStack is) {
        final Material type = is.getType();
        if (MaterialUtil.isPotion(type) && is.getItemMeta() instanceof PotionMeta) {
            final PotionMetaProvider provider = this.ess.provider(PotionMetaProvider.class);
            return new ItemData(type, new ItemData.EssentialPotionData(provider.getBasePotionType(is), provider.isUpgraded(is), provider.isExtended(is)));
        }
        if (type.toString().contains("SPAWNER")) {
            final EntityType entity = this.ess.provider(SpawnerItemProvider.class).getEntityType(is);
            return new ItemData(type, entity);
        }
        return new ItemData(type);
    }
    
    @Override
    public Collection<String> listNames() {
        final Set<String> names = new HashSet<String>(this.allAliases);
        names.addAll(this.getResolverNames());
        return names;
    }
    
    static {
        gson = new Gson();
    }
    
    public static class ItemData
    {
        private Material material;
        private String[] fallbacks;
        private EssentialPotionData potionData;
        private EntityType entity;
        
        ItemData(final Material material) {
            this.fallbacks = null;
            this.potionData = null;
            this.entity = null;
            this.material = material;
        }
        
        ItemData(final Material material, final EssentialPotionData potionData) {
            this.fallbacks = null;
            this.potionData = null;
            this.entity = null;
            this.material = material;
            this.potionData = potionData;
        }
        
        ItemData(final Material material, final EntityType entity) {
            this.fallbacks = null;
            this.potionData = null;
            this.entity = null;
            this.material = material;
            this.entity = entity;
        }
        
        @Override
        public int hashCode() {
            return 31 * this.material.hashCode() ^ this.potionData.hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == null) {
                return false;
            }
            if (!(o instanceof ItemData)) {
                return false;
            }
            final ItemData that = (ItemData)o;
            return this.getMaterial() == that.getMaterial() && this.potionDataEquals(that) && this.entityEquals(that);
        }
        
        public Material getMaterial() {
            if (this.material == null && this.fallbacks != null) {
                this.material = EnumUtil.getMaterial(this.fallbacks);
                this.fallbacks = null;
            }
            return this.material;
        }
        
        public EssentialPotionData getPotionData() {
            return this.potionData;
        }
        
        public EntityType getEntity() {
            return this.entity;
        }
        
        private boolean potionDataEquals(final ItemData o) {
            return (this.potionData == null && o.getPotionData() == null) || (this.potionData != null && o.getPotionData() != null && this.potionData.equals(o.getPotionData()));
        }
        
        private boolean entityEquals(final ItemData o) {
            return (this.entity == null && o.getEntity() == null) || (this.entity != null && o.getEntity() != null && this.entity.equals((Object)o.getEntity()));
        }
        
        public static class EssentialPotionData
        {
            private PotionType type;
            private String fallbackType;
            private final boolean upgraded;
            private final boolean extended;
            
            EssentialPotionData(final PotionType type, final boolean upgraded, final boolean extended) {
                this.type = type;
                this.upgraded = upgraded;
                this.extended = extended;
            }
            
            public PotionType getType() {
                if (this.type == null && this.fallbackType != null) {
                    this.type = EnumUtil.valueOf(PotionType.class, this.fallbackType);
                    this.fallbackType = null;
                }
                return this.type;
            }
            
            public boolean isUpgraded() {
                return this.upgraded;
            }
            
            public boolean isExtended() {
                return this.extended;
            }
            
            @Override
            public boolean equals(final Object o) {
                if (this == o) {
                    return true;
                }
                if (o == null || this.getClass() != o.getClass()) {
                    return false;
                }
                final EssentialPotionData that = (EssentialPotionData)o;
                return this.upgraded == that.upgraded && this.extended == that.extended && this.getType() == that.getType();
            }
            
            @Override
            public int hashCode() {
                return Objects.hash(this.getType(), this.upgraded, this.extended);
            }
        }
    }
}
