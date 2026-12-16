// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.HumanEntity;
import dev.lone.itemsadder.a;
import fr.mrmicky.fastinv.FastInv;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import java.util.List;
import dev.lone.itemsadder.Main;
import org.bukkit.ChatColor;
import java.util.UUID;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import org.bukkit.inventory.ItemStack;

public class iI
{
    public static aS Ek;
    public static int El;
    public static int Em;
    static final int En = 45;
    final iH Eo;
    public aS Eg;
    boolean Ep;
    boolean Eq;
    ItemStack Er;
    String hG;
    String nH;
    String kA;
    final ArrayList<iJ> Es;
    final Map<String, iJ> Et;
    public final HashMap<UUID, Integer> Eu;
    int Ej;
    private int Ev;
    private int Ew;
    public String Ex;
    public String Ey;
    
    public iI(final iH eo, final ItemStack itemStack, final String hg, final String s, final String ex, final String ey) {
        this.Es = new ArrayList<iJ>();
        this.Et = new HashMap<String, iJ>();
        this.Eu = new HashMap<UUID, Integer>();
        this.Eo = eo;
        this.Ex = ex;
        this.Ey = ey;
        this.hG = hg;
        this.ac(itemStack);
        this.nH = eo.Eh.EU.cT("settings.category_view.title_color") + s;
        final int l = eo.Eh.EU.l("settings.cut_titles_with_length_grether_than", 25);
        if (this.nH.length() > l) {
            this.nH = this.nH.substring(0, l) + "...";
        }
        this.h(null, -1);
    }
    
    private String jx() {
        String nh = this.nH;
        if (this.Eg == null) {
            ru.dU(ChatColor.RED + "GUI error: can't find font_image. Check ia_gui.yml, attribute: " + ChatColor.AQUA + "settings.category_view.font_image.name");
        }
        else {
            nh = ChatColor.WHITE + aW.c(this.Eg.dg(), this.Ev) + aW.c(this.nH, -this.Eg.getWidth() + this.Ew);
        }
        return nh;
    }
    
    public boolean jy() {
        return this.Eq;
    }
    
    public void jz() {
        if (this.Er.getItemMeta().hasLore()) {
            return;
        }
        final ArrayList list = new ArrayList();
        list.add(Main.Ax.dR("items-count").replace((CharSequence)"{count}", "" + this.Es.size()));
        rm.d(this.Er, list);
    }
    
    public boolean jA() {
        return this.Ep;
    }
    
    public void R(final boolean ep) {
        this.Ep = ep;
    }
    
    public ItemStack jB() {
        return this.Er;
    }
    
    public void ac(final ItemStack er) {
        if (this.Eq) {
            return;
        }
        if (er == null || er.getType() == Material.AIR || er.getAmount() == 0) {
            this.Er = new ItemStack(Material.STONE);
            this.Eq = false;
        }
        else {
            this.Er = er;
            this.Eq = true;
        }
        rm.g(this.Er = iK.ae(this.Er), ChatColor.WHITE + this.hG);
    }
    
    public ArrayList<iJ> jC() {
        return this.Es;
    }
    
    public void a(final String s, final iJ e) {
        this.Es.add(e);
        this.Et.put(s, e);
    }
    
    public void bH(final String s) {
        this.Es.remove(this.Et.get(s));
        this.Et.remove(s);
    }
    
    public String getPermission() {
        return this.kA;
    }
    
    public void az(final String ka) {
        this.kA = ka;
    }
    
    public void h(final Player player, final boolean b) {
        int intValue;
        if (!this.Eu.containsKey(player.getUniqueId())) {
            this.Eu.put(player.getUniqueId(), 0);
            intValue = 0;
        }
        else {
            intValue = this.Eu.get(player.getUniqueId());
        }
        final int n = intValue * 45;
        this.Ej = rL.b((float)this.Es.size(), 45.0f);
        final FastInv fastInv = new FastInv(54, this.jx());
        for (int index = n; index < n + 45 && index < this.Es.size(); ++index) {
            final int index2 = index;
            if (this.Es.get(index) != null) {
                if (this.Es.get(index).jD() != null) {
                    final String gu = this.Es.get(index).jD().gU();
                    if (gu == null || a.a((HumanEntity)player, gu)) {
                        fastInv.addItem((ItemStack)this.Es.get(index2).jD(), inventoryClickEvent -> {
                            if (inventoryClickEvent.isShiftClick()) {
                                if (a.a((CommandSender)player2, "ia.admin.iaget")) {
                                    G.k().c(inventoryClickEvent.getCurrentItem());
                                    final eL el;
                                    if (el != null) {
                                        el.clone();
                                        final ItemStack itemStack;
                                        itemStack.setAmount(1);
                                        rm.d(player2, itemStack);
                                    }
                                }
                            }
                            else {
                                this.Es.get(index3).a(null, this, (Player)inventoryClickEvent.getWhoClicked());
                            }
                            return;
                        });
                    }
                }
            }
        }
        if (!b) {
            fastInv.setItem(49, iK.EY, p1 -> this.Eo.aG(player3));
        }
        if (intValue > 0) {
            fastInv.setItem(52, iK.EZ, p2 -> {
                this.aH(player4);
                this.h(player4, b2);
                return;
            });
        }
        if (intValue + 1 < this.Ej) {
            fastInv.setItem(53, iK.Fa, p2 -> {
                this.aI(player5);
                this.h(player5, b3);
                return;
            });
        }
        fastInv.open(player);
    }
    
    void aH(final Player player) {
        if (this.Eu.containsKey(player.getUniqueId())) {
            final int intValue = this.Eu.get(player.getUniqueId());
            if (intValue - 1 >= 0) {
                this.Eu.put(player.getUniqueId(), intValue - 1);
            }
        }
        else {
            this.Eu.put(player.getUniqueId(), 0);
        }
    }
    
    void aI(final Player player) {
        if (this.Eu.containsKey(player.getUniqueId())) {
            final int intValue = this.Eu.get(player.getUniqueId());
            if (intValue * 45 < this.Es.size() - 1) {
                this.Eu.put(player.getUniqueId(), intValue + 1);
            }
        }
        else {
            this.Eu.put(player.getUniqueId(), 0);
        }
    }
    
    public boolean bI(final String s) {
        return this.Et.containsKey(s);
    }
    
    public void h(final String key, final int ev) {
        if (key == null) {
            this.Eg = iI.Ek;
        }
        else {
            this.Eg = G.k().aT.ki.get(key);
        }
        if (ev == -1) {
            this.Ev = iI.Em;
        }
        else {
            this.Ev = ev;
        }
    }
    
    public void B(final int ew) {
        if (ew == -1) {
            this.Ew = iI.El;
        }
        else {
            this.Ew = ew;
        }
    }
}
