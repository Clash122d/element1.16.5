// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.Merchant;
import java.util.Collections;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.ChatColor;
import java.util.ArrayList;
import java.util.List;

public class bQ extends bS
{
    public final List<cX> nG;
    String nH;
    aS nI;
    aS nJ;
    int nK;
    String kA;
    
    public bQ(final eL el, final String nh) {
        super(el);
        this.nG = new ArrayList<cX>();
        this.nH = nh;
    }
    
    public String getPermission() {
        return this.kA;
    }
    
    public void az(final String ka) {
        this.kA = ka;
    }
    
    public void a(final aS ni) {
        this.nI = ni;
    }
    
    public void b(final aS nj) {
        this.nJ = nj;
    }
    
    public void l(final int nk) {
        this.nK = nk;
    }
    
    public void eB() {
        if (this.nI != null && this.nJ != null) {
            this.nH = ChatColor.WHITE + aW.c(this.nI.dg(), -117 + this.nJ.getWidth() / 2) + aW.c(this.nJ.dg(), -49);
        }
    }
    
    public void a(final String qd, final ItemStack itemStack, final ItemStack itemStack2, final ItemStack itemStack3) {
        final cX cx = new cX(itemStack, 10000);
        cx.setExperienceReward(true);
        cx.setVillagerExperience(1000);
        cx.qD = qd;
        cx.B(eL.isCustomItem(itemStack2));
        cx.addIngredient(itemStack2);
        if (itemStack3 != null) {
            cx.addIngredient(itemStack3);
        }
        this.nG.add(cx);
    }
    
    public void a(final String s, final ItemStack itemStack, final ItemStack itemStack2) {
        this.a(s, itemStack, itemStack2, null);
    }
    
    public void P(final Player player) {
        final Merchant merchant = Bukkit.createMerchant(this.nH);
        merchant.setRecipes((List)Collections.unmodifiableList((List<?>)this.nG));
        player.openMerchant(merchant, true);
    }
}
