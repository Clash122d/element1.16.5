// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.yaml.bukkit;

import be.dieterblancke.configuration.json.JsonSection;
import be.dieterblancke.configuration.yaml.YamlSection;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.Location;
import org.bukkit.block.banner.Pattern;
import org.bukkit.FireworkEffect;
import org.bukkit.potion.PotionEffect;
import org.bukkit.Color;
import org.bukkit.inventory.ItemStack;
import org.bukkit.OfflinePlayer;
import org.bukkit.util.Vector;
import be.dieterblancke.configuration.api.ISection;
import be.dieterblancke.configuration.api.ISpigotSection;

public class SpigotSection implements ISpigotSection
{
    private final ISection parent;
    
    public SpigotSection(final ISection parent) {
        this.parent = parent;
    }
    
    @Override
    public boolean isVector(final String path) {
        final Object object = this.parent.get(path);
        return object instanceof Vector;
    }
    
    @Override
    public Vector getVector(final String path) {
        return this.parent.get(path);
    }
    
    @Override
    public Vector getVector(final String path, final Vector def) {
        final Vector result = this.getVector(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isOfflinePlayer(final String path) {
        final Object object = this.parent.get(path);
        return object instanceof OfflinePlayer;
    }
    
    @Override
    public OfflinePlayer getOfflinePlayer(final String path) {
        return this.parent.get(path);
    }
    
    @Override
    public OfflinePlayer getOfflinePlayer(final String path, final OfflinePlayer def) {
        final OfflinePlayer result = this.getOfflinePlayer(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isItemStack(final String path) {
        final Object object = this.parent.get(path);
        return object instanceof ItemStack;
    }
    
    @Override
    public ItemStack getItemStack(final String path) {
        return this.parent.get(path);
    }
    
    @Override
    public ItemStack getItemStack(final String path, final ItemStack def) {
        final ItemStack result = this.getItemStack(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isColor(final String path) {
        final Object object = this.parent.get(path);
        return object instanceof Color;
    }
    
    @Override
    public Color getColor(final String path) {
        return this.parent.get(path);
    }
    
    @Override
    public Color getColor(final String path, final Color def) {
        final Color result = this.getColor(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isPotionEffect(final String path) {
        final Object object = this.parent.get(path);
        return object instanceof PotionEffect;
    }
    
    @Override
    public PotionEffect getPotionEffect(final String path) {
        return this.parent.get(path);
    }
    
    @Override
    public PotionEffect getPotionEffect(final String path, final PotionEffect def) {
        final PotionEffect result = this.getPotionEffect(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isFireworkEffect(final String path) {
        final Object object = this.parent.get(path);
        return object instanceof FireworkEffect;
    }
    
    @Override
    public FireworkEffect getFireworkEffect(final String path) {
        return this.parent.get(path);
    }
    
    @Override
    public FireworkEffect getFireworkEffect(final String path, final FireworkEffect def) {
        final FireworkEffect result = this.getFireworkEffect(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isPattern(final String path) {
        final Object object = this.parent.get(path);
        return object instanceof Pattern;
    }
    
    @Override
    public Pattern getPattern(final String path) {
        return this.parent.get(path);
    }
    
    @Override
    public Pattern getPattern(final String path, final Pattern def) {
        final Pattern result = this.getPattern(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isLocation(final String path) {
        final Object object = this.parent.get(path);
        return object instanceof Location;
    }
    
    @Override
    public Location getLocation(final String path) {
        return this.parent.get(path);
    }
    
    @Override
    public Location getLocation(final String path, final Location def) {
        final Location result = this.getLocation(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isAttributeModifier(final String path) {
        final Object object = this.parent.get(path);
        return object instanceof AttributeModifier;
    }
    
    @Override
    public AttributeModifier getAttributeModifier(final String path) {
        return this.parent.get(path);
    }
    
    @Override
    public AttributeModifier getAttributeModifier(final String path, final AttributeModifier def) {
        final AttributeModifier result = this.getAttributeModifier(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    private void update(final String path, final Object value, final boolean overwrite) {
        if (this.parent instanceof YamlSection) {
            ((YamlSection)this.parent).update(path, value, overwrite);
        }
        else {
            ((JsonSection)this.parent).update(path, value, overwrite);
        }
    }
}
