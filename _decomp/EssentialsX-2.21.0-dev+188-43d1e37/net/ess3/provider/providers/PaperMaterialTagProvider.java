// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import java.lang.reflect.Field;
import com.destroystokyo.paper.MaterialTags;
import org.bukkit.Keyed;
import java.util.HashMap;
import com.destroystokyo.paper.MaterialSetTag;
import org.bukkit.Material;
import org.bukkit.Tag;
import java.util.Map;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.MaterialTagProvider;

@ProviderData(description = "Paper Material Tag Provider", weight = 1)
public class PaperMaterialTagProvider implements MaterialTagProvider
{
    private final Map<String, Tag<Material>> bukkitTagMap;
    private final Map<String, MaterialSetTag> paperTagMap;
    
    public PaperMaterialTagProvider() {
        this.bukkitTagMap = new HashMap<String, Tag<Material>>();
        this.paperTagMap = new HashMap<String, MaterialSetTag>();
    }
    
    @Override
    public boolean tagExists(final String tagName) {
        return tagName != null && (this.getBukkitTag(tagName) != null || this.getPaperTag(tagName) != null);
    }
    
    @Override
    public boolean isTagged(final String tagName, final Material material) {
        if (tagName == null) {
            return false;
        }
        if (this.getBukkitTag(tagName) != null) {
            return this.getBukkitTag(tagName).isTagged((Keyed)material);
        }
        return this.getPaperTag(tagName) != null && this.getPaperTag(tagName).isTagged(material);
    }
    
    private MaterialSetTag getPaperTag(String tagName) {
        if (tagName == null) {
            return null;
        }
        tagName = tagName.toUpperCase();
        if (!this.paperTagMap.containsKey(tagName)) {
            try {
                final Field field = MaterialTags.class.getDeclaredField(tagName.toUpperCase());
                this.paperTagMap.put(tagName, (MaterialSetTag)field.get(null));
            }
            catch (final NoSuchFieldException | IllegalAccessException | ClassCastException e) {
                this.paperTagMap.put(tagName, null);
            }
        }
        return this.paperTagMap.get(tagName);
    }
    
    private Tag<Material> getBukkitTag(String tagName) {
        if (tagName == null) {
            return null;
        }
        tagName = tagName.toUpperCase();
        if (!this.bukkitTagMap.containsKey(tagName)) {
            try {
                final Field field = Tag.class.getDeclaredField(tagName.toUpperCase());
                this.bukkitTagMap.put(tagName, (Tag<Material>)field.get(null));
            }
            catch (final NoSuchFieldException | IllegalAccessException | ClassCastException e) {
                this.bukkitTagMap.put(tagName, null);
            }
        }
        return this.bukkitTagMap.get(tagName);
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Class.forName("org.bukkit.Tag");
            Class.forName("com.destroystokyo.paper.MaterialTags");
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
}
