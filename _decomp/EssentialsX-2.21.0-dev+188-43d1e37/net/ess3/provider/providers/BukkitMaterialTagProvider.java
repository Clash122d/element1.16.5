// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import java.lang.reflect.Field;
import org.bukkit.Keyed;
import java.util.HashMap;
import org.bukkit.Material;
import org.bukkit.Tag;
import java.util.Map;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.MaterialTagProvider;

@ProviderData(description = "Bukkit Material Tag Provider")
public class BukkitMaterialTagProvider implements MaterialTagProvider
{
    private final Map<String, Tag<Material>> stringToTagMap;
    
    public BukkitMaterialTagProvider() {
        this.stringToTagMap = new HashMap<String, Tag<Material>>();
    }
    
    @Override
    public boolean tagExists(final String tagName) {
        return tagName != null && this.getTag(tagName) != null;
    }
    
    @Override
    public boolean isTagged(final String tagName, final Material material) {
        if (tagName == null || material == null) {
            return false;
        }
        final Tag<Material> tag = this.getTag(tagName);
        return tag != null && tag.isTagged((Keyed)material);
    }
    
    private Tag<Material> getTag(String tagName) {
        if (tagName == null) {
            return null;
        }
        tagName = tagName.toUpperCase();
        if (!this.stringToTagMap.containsKey(tagName)) {
            try {
                final Field field = Tag.class.getDeclaredField(tagName.toUpperCase());
                this.stringToTagMap.put(tagName, (Tag<Material>)field.get(null));
            }
            catch (final NoSuchFieldException | IllegalAccessException | ClassCastException e) {
                this.stringToTagMap.put(tagName, null);
            }
        }
        return this.stringToTagMap.get(tagName);
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Class.forName("org.bukkit.Tag");
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
}
