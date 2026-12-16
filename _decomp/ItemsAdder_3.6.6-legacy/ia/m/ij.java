// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.List;
import org.bukkit.Material;
import fr.mrmicky.fastinv.FastInv;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import java.util.Collection;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.inventory.ItemStack;
import java.util.UUID;
import java.util.HashMap;
import java.util.ArrayList;

public class iJ
{
    iH Eo;
    iK bR;
    private final eL Ez;
    eL EA;
    public ArrayList<fN> EB;
    boolean EC;
    public static aS ED;
    public static aS EE;
    public static aS EF;
    public static aS EG;
    public static aS EH;
    public final HashMap<UUID, Integer> EI;
    public static ItemStack EJ;
    public static ItemStack EK;
    public static ItemStack EL;
    public static ItemStack EM;
    public static ItemStack EN;
    public static ItemStack EO;
    public static ItemStack EP;
    public static ItemStack EQ;
    public static ItemStack ER;
    public static ItemStack ES;
    public static ItemStack ET;
    
    public iJ(final iK br, final iH eo, final eL ez, final boolean b) {
        this.EI = new HashMap<UUID, Integer>();
        this.Ez = ez;
        this.EC = !b;
        this.bR = br;
        this.Eo = eo;
        this.EA = ez.gC();
        final NItem nItem = new NItem((ItemStack)this.EA);
        nItem.setString("NamespacedID_debug", this.EA.getNamespacedID());
        nItem.save();
        if (R.eB && ez instanceof eT) {
            eT.a((eT)ez, nItem, true);
        }
    }
    
    public void js() {
        this.EB = new ArrayList<fN>(fP.a(this.Ez, true));
    }
    
    public eL jD() {
        return this.EA;
    }
    
    public void a(final iJ ij, final iI ii, final Player player) {
        if (this.EC) {
            return;
        }
        int intValue;
        if (!this.EI.containsKey(player.getUniqueId())) {
            this.EI.put(player.getUniqueId(), 0);
            intValue = 0;
        }
        else {
            intValue = this.EI.get(player.getUniqueId());
        }
        final fN fn = this.EB.get(intValue);
        final iO ad = this.bR.ad(fn.ik());
        final int cn = this.Eo.Eh.EU.cN("settings.crafting_preview.title_position_pixels");
        String s = this.Eo.Eh.EU.cT("settings.crafting_preview.title_color") + rm.aG(fn.ik());
        final int l = this.Eo.Eh.EU.l("settings.cut_titles_with_length_grether_than", 25);
        if (s.length() > l) {
            s = s.substring(0, l) + "...";
        }
        aS as = null;
        int n = 0;
        if (fn instanceof gc) {
            if (fn.io()) {
                as = iJ.EE;
                n = this.Eo.Eh.EU.cN("settings.crafting_preview.craft_font_image.x_position_pixels");
            }
            else {
                as = iJ.ED;
                n = this.Eo.Eh.EU.l("settings.crafting_preview.no_recipe_font_image.x_position_pixels", this.Eo.Eh.EU.cN("settings.crafting_preview.craft_font_image.x_position_pixels"));
            }
        }
        else if (fn instanceof fW) {
            as = iJ.EF;
            n = this.Eo.Eh.EU.cN("settings.crafting_preview.cook_font_image.x_position_pixels");
        }
        else if (fn instanceof fT) {
            as = iJ.EG;
            n = this.Eo.Eh.EU.cN("settings.crafting_preview.anvil_repair_font_image.x_position_pixels");
        }
        else if (fn instanceof gv) {
            as = iJ.EH;
            n = this.Eo.Eh.EU.cN("settings.crafting_preview.smithing_font_image.x_position_pixels");
        }
        String s2;
        if (as != null) {
            s2 = ChatColor.WHITE + aW.c(as.dg(), n) + aW.c(s, -as.getWidth() + cn);
        }
        else {
            ru.dU("GUI error: can't find font_image for recipe GUI. Check ia_gui.yml file.");
            s2 = " ";
        }
        final FastInv fastInv = new FastInv(54, s2);
        if (fn instanceof gc) {
            final gc gc = (gc)fn;
            if (!gc.yF) {
                for (int i = 0; i < gc.iH().length; ++i) {
                    final String s3 = gc.iH()[i];
                    int n2 = 0;
                    for (int j = 0; j < s3.length(); ++j) {
                        final ItemStack b = gc.b(s3.charAt(j));
                        if (b != null && !b.getType().isAir()) {
                            if (gc.yG != null && gc.yG.yV && j == 0) {
                                ++n2;
                            }
                            fastInv.setItem(n2 + 1 + i * 9, b, inventoryClickEvent -> this.a(inventoryClickEvent.getCurrentItem(), ii2, this, player2));
                        }
                        ++n2;
                    }
                }
            }
            else {
                final List<ga> ie = gc.iE();
                int k = 0;
                int n3 = 0;
                while (k < ie.size()) {
                    for (int n4 = 0; n4 < 3 && k < ie.size(); ++k, ++n4) {
                        fastInv.setItem(n4 + 1 + n3 * 9, ie.get(k).getItem(), inventoryClickEvent2 -> this.a(inventoryClickEvent2.getCurrentItem(), ii3, this, player3));
                    }
                    ++n3;
                }
            }
            if (!gc.io()) {
                fastInv.setItem(13, fn.ik());
            }
            else {
                fastInv.setItem(16, fn.ik(), inventoryClickEvent3 -> this.a(inventoryClickEvent3.getCurrentItem(), ii4, this, player4));
            }
        }
        else if (fn instanceof fW) {
            final fW fw = (fW)fn;
            fastInv.setItem(2, fw.iw().getItem(), inventoryClickEvent4 -> this.a(inventoryClickEvent4.getCurrentItem(), ii5, this, player5));
            fastInv.setItem(20, new ItemStack(Material.COAL));
            fastInv.setItem(10, new ItemStack(fw.iz()));
            fastInv.setItem(14, fn.ik(), inventoryClickEvent5 -> this.a(inventoryClickEvent5.getCurrentItem(), ii6, this, player6));
        }
        else if (fn instanceof fT) {
            final fT ft = (fT)fn;
            fastInv.setItem(10, ft.it(), inventoryClickEvent6 -> this.a(inventoryClickEvent6.getCurrentItem(), ii7, this, player7));
            fastInv.setItem(13, ft.iu(), inventoryClickEvent7 -> this.a(inventoryClickEvent7.getCurrentItem(), ii8, this, player8));
            fastInv.setItem(16, fn.ik(), inventoryClickEvent8 -> this.a(inventoryClickEvent8.getCurrentItem(), ii9, this, player9));
        }
        else if (fn instanceof gv) {
            final gv gv = (gv)fn;
            fastInv.setItem(10, gv.za.getItem(), inventoryClickEvent9 -> this.a(inventoryClickEvent9.getCurrentItem(), ii10, this, player10));
            fastInv.setItem(13, gv.zb.getItem(), inventoryClickEvent10 -> this.a(inventoryClickEvent10.getCurrentItem(), ii11, this, player11));
            fastInv.setItem(16, fn.ik(), inventoryClickEvent11 -> this.a(inventoryClickEvent11.getCurrentItem(), ii12, this, player12));
        }
        if (ad != null) {
            int n5 = 37;
            if (ad.Fy.size() > 0) {
                final ItemStack clone = iJ.EJ.clone();
                if (iY.FY) {
                    rm.e(clone, ad.Fz);
                }
                else {
                    rm.d(clone, ad.Fy);
                }
                fastInv.setItem(n5, clone);
                ++n5;
            }
            if (ad.Fs.size() > 0) {
                final ItemStack clone2 = iJ.EK.clone();
                rm.d(clone2, ad.Fs);
                fastInv.setItem(n5, clone2);
                ++n5;
            }
            if (ad.Ft.size() > 0) {
                final ItemStack clone3 = iJ.EL.clone();
                rm.d(clone3, ad.Ft);
                fastInv.setItem(n5, clone3);
                ++n5;
            }
            if (ad.Fu.size() > 0) {
                final ItemStack clone4 = iJ.EM.clone();
                rm.d(clone4, ad.Fu);
                fastInv.setItem(n5, clone4);
                ++n5;
            }
            if (ad.Fv.size() > 0) {
                final ItemStack clone5 = iJ.EN.clone();
                rm.d(clone5, ad.Fv);
                fastInv.setItem(n5, clone5);
                ++n5;
            }
            if (ad.Fw.size() > 0) {
                final ItemStack clone6 = iJ.EO.clone();
                if (iY.FY) {
                    rm.e(clone6, ad.Fx);
                }
                else {
                    rm.d(clone6, ad.Fw);
                }
                fastInv.setItem(n5, clone6);
                ++n5;
            }
            if (ad.FA.size() > 0) {
                final ItemStack clone7 = iJ.EP.clone();
                rm.d(clone7, ad.FA);
                fastInv.setItem(n5, clone7);
                ++n5;
            }
            if (ad.FB.size() > 0) {
                final ItemStack clone8 = iJ.EQ.clone();
                rm.d(clone8, ad.FB);
                fastInv.setItem(n5, clone8);
                ++n5;
            }
        }
        fastInv.setItem(49, iK.EY, p3 -> {
            if (ij2 != null) {
                ij2.a(null, ii13, player13);
            }
            else if (ii13 != null) {
                ii13.h(player13, (boolean)(0 != 0));
            }
            else {
                player13.closeInventory();
            }
            return;
        });
        if (intValue > 0) {
            fastInv.setItem(52, iJ.ES, p3 -> {
                this.aH(player14);
                this.a(ij3, ii14, player14);
                return;
            });
        }
        if (intValue < this.EB.size() - 1) {
            fastInv.setItem(53, iJ.ET, p3 -> {
                this.aI(player15);
                this.a(ij4, ii15, player15);
                return;
            });
        }
        if (player.hasPermission("ia.admin.iaget")) {
            fastInv.setItem(fn.io() ? 34 : 31, iJ.ER, p2 -> {
                if (fn2.hK()) {
                    rm.d(player16, G.k().c(fn2.il()));
                }
                else {
                    rm.d(player16, fn2.ik());
                }
                return;
            });
        }
        fastInv.open(player);
        player.setCompassTarget(player.getLocation());
    }
    
    void a(final ItemStack itemStack, final iI ii, final iJ ij, final Player player) {
        if (eL.isCustomItem(itemStack)) {
            this.Eo.Ee.get(eL.r(itemStack)).a(ij, ii, player);
        }
    }
    
    void aH(final Player player) {
        if (this.EI.containsKey(player.getUniqueId())) {
            final int intValue = this.EI.get(player.getUniqueId());
            if (intValue - 1 >= 0) {
                this.EI.put(player.getUniqueId(), intValue - 1);
            }
        }
        else {
            this.EI.put(player.getUniqueId(), 0);
        }
    }
    
    void aI(final Player player) {
        if (this.EI.containsKey(player.getUniqueId())) {
            final int intValue = this.EI.get(player.getUniqueId());
            if (intValue < this.EB.size() - 1) {
                this.EI.put(player.getUniqueId(), intValue + 1);
            }
        }
        else {
            this.EI.put(player.getUniqueId(), 0);
        }
    }
}
