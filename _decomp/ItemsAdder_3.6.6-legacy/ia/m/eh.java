// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Color;
import org.bukkit.Material;

public class eH extends eT
{
    public final eQ tX;
    final boolean tY;
    private fa tZ;
    
    public static fa e(final eL el) {
        if (el instanceof eH) {
            return ((eH)el).gz();
        }
        return null;
    }
    
    public eH(final boolean b, final rd rd, final String s, final String s2, final Material material, final int n, final int n2, final boolean b2, final boolean b3, final Color color, final boolean ty) {
        super(b, rd, s, s2, material, n, n2, b2, b3);
        this.tX = g(material);
        this.tY = ty;
        this.setColor(color);
    }
    
    public boolean gy() {
        return this.tY;
    }
    
    public void setColor(final Color color) {
        rm.aI(this);
        if (color != null) {
            final LeatherArmorMeta itemMeta = (LeatherArmorMeta)this.getItemMeta();
            itemMeta.setColor(color);
            this.setItemMeta((ItemMeta)itemMeta);
        }
    }
    
    public int getColor() {
        return this.gE().getCompound("display").getInt("color");
    }
    
    public void a(final fa tz) {
        this.tZ = tz;
        this.setColor(tz.vA);
    }
    
    public fa gz() {
        return this.tZ;
    }
    
    public static Material a(final eQ eq) {
        if (eq != null) {
            switch (eI.ua[eq.ordinal()]) {
                case 1: {
                    return Material.LEATHER_HELMET;
                }
                case 2: {
                    return Material.LEATHER_CHESTPLATE;
                }
                case 3: {
                    return Material.LEATHER_LEGGINGS;
                }
                case 4: {
                    return Material.LEATHER_BOOTS;
                }
            }
        }
        return null;
    }
    
    public static eQ g(final Material material) {
        switch (eI.ub[material.ordinal()]) {
            case 1: {
                return eQ.CHEST;
            }
            case 2: {
                return eQ.LEGS;
            }
            case 3: {
                return eQ.FEET;
            }
            default: {
                return eQ.HEAD;
            }
        }
    }
}
