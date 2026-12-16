// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.api;

import org.bukkit.attribute.AttributeModifier;
import org.bukkit.Location;
import org.bukkit.block.banner.Pattern;
import org.bukkit.FireworkEffect;
import org.bukkit.potion.PotionEffect;
import org.bukkit.Color;
import org.bukkit.inventory.ItemStack;
import org.bukkit.OfflinePlayer;
import org.bukkit.util.Vector;

public interface ISpigotSection
{
    boolean isVector(final String p0);
    
    Vector getVector(final String p0);
    
    Vector getVector(final String p0, final Vector p1);
    
    boolean isOfflinePlayer(final String p0);
    
    OfflinePlayer getOfflinePlayer(final String p0);
    
    OfflinePlayer getOfflinePlayer(final String p0, final OfflinePlayer p1);
    
    boolean isItemStack(final String p0);
    
    ItemStack getItemStack(final String p0);
    
    ItemStack getItemStack(final String p0, final ItemStack p1);
    
    boolean isColor(final String p0);
    
    Color getColor(final String p0);
    
    Color getColor(final String p0, final Color p1);
    
    boolean isPotionEffect(final String p0);
    
    PotionEffect getPotionEffect(final String p0);
    
    PotionEffect getPotionEffect(final String p0, final PotionEffect p1);
    
    boolean isFireworkEffect(final String p0);
    
    FireworkEffect getFireworkEffect(final String p0);
    
    FireworkEffect getFireworkEffect(final String p0, final FireworkEffect p1);
    
    boolean isPattern(final String p0);
    
    Pattern getPattern(final String p0);
    
    Pattern getPattern(final String p0, final Pattern p1);
    
    boolean isLocation(final String p0);
    
    Location getLocation(final String p0);
    
    Location getLocation(final String p0, final Location p1);
    
    boolean isAttributeModifier(final String p0);
    
    AttributeModifier getAttributeModifier(final String p0);
    
    AttributeModifier getAttributeModifier(final String p0, final AttributeModifier p1);
}
