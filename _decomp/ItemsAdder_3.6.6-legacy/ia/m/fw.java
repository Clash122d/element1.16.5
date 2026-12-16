// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.Block;
import org.bukkit.inventory.CookingRecipe;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;

public class fW extends fN
{
    final fV yg;
    final float yh;
    final int yi;
    Material yj;
    
    public fW(final rd rd, final String s, final String s2, final ItemStack itemStack, final fV yg, final float yh, final int yi) {
        super(rd, s, s2, itemStack);
        this.yg = yg;
        this.yh = yh;
        this.yi = yi;
        this.yj = Material.FURNACE;
        this.xK = 1;
    }
    
    public fW(final ItemStack itemStack) {
        super(itemStack);
        this.yg = null;
        this.yh = -1.0f;
        this.yi = -1;
        this.xK = 1;
    }
    
    @Override
    public boolean io() {
        return this.yg != null && this.yg.yf.getType() != Material.AIR;
    }
    
    public void a(final CookingRecipe<?> cookingRecipe) {
        if (this.il() != null) {
            cookingRecipe.setGroup(this.il().uz);
        }
        else {
            cookingRecipe.setGroup(this.ik().getType().toString());
        }
    }
    
    public fV iw() {
        return this.yg;
    }
    
    public float ix() {
        return this.yh;
    }
    
    public int iy() {
        return this.yi;
    }
    
    public boolean Y(final ItemStack itemStack) {
        if (eL.isCustomItem(this.yg.getItem())) {
            if (!eL.isCustomItem(itemStack)) {
                return false;
            }
            if (!eL.a(this.yg.getItem(), itemStack)) {
                return false;
            }
        }
        else {
            try {
                if (eL.isCustomItem(itemStack)) {
                    return false;
                }
                if ((this.yg.getItem() != null || this.yg.getItem().getType() != Material.AIR) && itemStack == null) {
                    return false;
                }
                if (this.yg.getItem().getType() != itemStack.getType()) {
                    return false;
                }
            }
            catch (final Exception ex) {}
        }
        return true;
    }
    
    public Material iz() {
        return this.yj;
    }
    
    public void q(final Material yj) {
        this.yj = yj;
    }
    
    public boolean aL(final Block block) {
        return this.yj.equals((Object)block.getType());
    }
}
