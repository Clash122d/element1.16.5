// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.Block;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.entity.Entity;
import org.bukkit.ChatColor;
import org.apache.commons.lang.StringUtils;
import dev.lone.LoneLibs.nbt.nbtapi.NBTType;

public class fC implements fA
{
    String hG;
    Object xn;
    NBTType xo;
    
    public fC(final String hg, final Object xn, final String s) {
        this.hG = hg;
        this.xn = xn;
        final String s2 = "NBTTag" + StringUtils.capitalize(s.toLowerCase());
        try {
            this.xo = NBTType.valueOf(s2);
        }
        catch (final IllegalArgumentException ex) {
            ru.dU("Unknown metadata.type '" + s + "' for metadata of name '" + hg + "'." + ChatColor.GRAY + " Allowed: string, int, float, double, byte, short");
        }
    }
    
    public String getName() {
        return this.hG;
    }
    
    public Object hW() {
        return this.xn;
    }
    
    @Override
    public boolean J(final Entity entity) {
        return entity.hasMetadata(this.hG) && entity.getMetadata(this.hG).get(0).value().equals(this.xn);
    }
    
    @Override
    public boolean aJ(final Block block) {
        return false;
    }
}
