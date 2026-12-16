// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import lonelibs.dev.lone.fastnbt.nms.nbt.NList;
import lonelibs.net.kyori.adventure.text.Component;
import lonelibs.net.kyori.adventure.text.ComponentLike;
import lonelibs.net.kyori.adventure.text.TranslatableComponent;
import org.bukkit.ChatColor;
import dev.lone.LoneLibs.chat.Comp;
import lonelibs.dev.lone.fastnbt.nms.nbt.NBTType;
import org.bukkit.event.player.PlayerItemDamageEvent;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerItemBreakEvent;
import org.bukkit.entity.Player;
import lonelibs.dev.lone.fastnbt.nms.nbt.NCompound;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import java.util.Optional;

public class eT extends eL
{
    public int vn;
    public int vo;
    public boolean vp;
    private Optional<Boolean> vq;
    
    public eT(final boolean b, final rd rd, final String s, final String s2, final Material material, final int n, final int n2, final boolean vp, final boolean b2) {
        super(b, rd, s, s2, material);
        this.vq = Optional.empty();
        this.vp = vp;
        this.s(n);
        this.t(n2);
        this.I(b2);
        this.hj();
    }
    
    public void b(final Boolean value) {
        if (value == null) {
            this.vq = Optional.empty();
        }
        else {
            this.vq = Optional.of(value);
        }
    }
    
    protected Optional<Boolean> hh() {
        return this.vq;
    }
    
    private void I(final boolean b) {
        this.un.setBoolean("Unbreakable", b);
        this.un.save();
    }
    
    public void s(final int vn) {
        this.un.getCompound("itemsadder").setInt("max_custom_durability", vn);
        this.un.save();
        this.vn = vn;
    }
    
    public void t(final int vo) {
        this.un.getCompound("itemsadder").setInt("custom_durability", vo);
        this.un.save();
        this.vo = vo;
    }
    
    public boolean hi() {
        return this.vp;
    }
    
    public void J(final boolean vp) {
        this.vp = vp;
    }
    
    public static int F(final ItemStack itemStack) {
        return a(new NItem(itemStack));
    }
    
    public static int a(final NItem nItem) {
        final NCompound compound = nItem.getCompound("itemsadder");
        if (compound == null) {
            return 0;
        }
        return compound.getInt("max_custom_durability");
    }
    
    public static void d(final ItemStack itemStack, final int n) {
        final NItem nItem = new NItem(itemStack);
        nItem.getOrAddCompound("itemsadder").setInt("max_custom_durability", n);
        nItem.save();
    }
    
    public static int G(final ItemStack itemStack) {
        return b(itemStack, false);
    }
    
    public static int b(final NItem nItem) {
        return a(nItem, false);
    }
    
    public static int b(final ItemStack itemStack, final boolean b) {
        return a(new NItem(itemStack), b);
    }
    
    public static int a(final NItem nItem, final boolean b) {
        final NCompound compound = nItem.getCompound("itemsadder");
        if (compound == null) {
            return b ? rm.ax(nItem.getItem()) : 0;
        }
        return compound.getInt("custom_durability");
    }
    
    public static void e(final ItemStack itemStack, final int n) {
        final NItem nItem = new NItem(itemStack);
        nItem.getOrAddCompound("itemsadder").setInt("custom_durability", n);
        nItem.save();
    }
    
    public static void f(final ItemStack itemStack, final int n) {
        final NItem nItem = new NItem(itemStack);
        final NCompound orAddCompound = nItem.getOrAddCompound("itemsadder");
        orAddCompound.setInt("custom_durability", orAddCompound.getInt("custom_durability") + n);
        nItem.save();
    }
    
    public static void g(final ItemStack itemStack, final int n) {
        f(itemStack, -n);
    }
    
    private static void a(final Player player, final ItemStack itemStack, final boolean b, final int n, final boolean b2) {
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            return;
        }
        final int g = G(itemStack);
        if (g == 0 && b) {
            return;
        }
        if (b2 && a(player, itemStack, n)) {
            return;
        }
        f(itemStack, -n);
        final eT et = (eT)G.k().c(itemStack);
        if (g - n <= 0 && !b && et.hi()) {
            sf.a((Event)new PlayerItemBreakEvent(player, itemStack));
            rm.f(player, itemStack);
            rm.av(itemStack);
            if (itemStack.getType() != Material.AIR && itemStack.getAmount() > 0) {
                P(itemStack);
            }
        }
    }
    
    public static double H(final ItemStack itemStack) {
        return new NItem(itemStack).getOrAddCompound("itemsadder").getDouble("fake_durability");
    }
    
    public static void a(final ItemStack itemStack, final double n) {
        final NItem nItem = new NItem(itemStack);
        nItem.getOrAddCompound("itemsadder").setDouble("fake_durability", n);
        nItem.save();
    }
    
    public void f(final double n) {
        this.un.getOrAddCompound("itemsadder").setDouble("fake_durability", n);
        this.un.save();
    }
    
    public static void b(final ItemStack itemStack, final double n) {
        c(itemStack, -n);
    }
    
    public static void c(final ItemStack itemStack, final double n) {
        final NItem nItem = new NItem(itemStack);
        final NCompound orAddCompound = nItem.getOrAddCompound("itemsadder");
        orAddCompound.setDouble("fake_durability", orAddCompound.getInt("fake_durability") + n);
        nItem.save();
    }
    
    public static boolean I(final ItemStack itemStack) {
        if (itemStack.getType().getMaxDurability() <= 0) {
            return false;
        }
        if (!NItem.hasNBT(itemStack)) {
            return false;
        }
        final NCompound compound = new NItem(itemStack).getCompound("itemsadder");
        return compound != null && compound.hasKey("custom_durability");
    }
    
    public static boolean J(final ItemStack itemStack) {
        if (!I(itemStack)) {
            return rm.J(itemStack);
        }
        return G(itemStack) <= 0;
    }
    
    public static boolean K(final ItemStack itemStack) {
        if (!I(itemStack)) {
            return rm.ax(itemStack) < rm.ay(itemStack);
        }
        return G(itemStack) < F(itemStack);
    }
    
    public static boolean L(final ItemStack itemStack) {
        if (!I(itemStack)) {
            return rm.J(itemStack);
        }
        return G(itemStack) == 1;
    }
    
    public static boolean M(final ItemStack itemStack) {
        if (!I(itemStack)) {
            return rm.J(itemStack);
        }
        return G(itemStack) <= 1;
    }
    
    public static void c(final ItemStack itemStack, final boolean b) {
        N(itemStack);
        if (b) {
            R(itemStack);
        }
    }
    
    public static void N(final ItemStack itemStack) {
        e(itemStack, F(itemStack) * rm.ax(itemStack) / itemStack.getType().getMaxDurability());
        a(itemStack, (double)rm.ax(itemStack));
    }
    
    public static void O(final ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            return;
        }
        final int n = (int)(itemStack.getType().getMaxDurability() / (double)F(itemStack) * G(itemStack));
        if (F(itemStack) == G(itemStack)) {
            rm.l(itemStack, itemStack.getType().getMaxDurability());
        }
        else {
            rm.l(itemStack, n);
        }
        a(itemStack, (double)n);
    }
    
    public void hj() {
        final NItem ge = this.gE();
        final int a = a(ge);
        final int b = b(ge);
        final int n = (int)(this.getType().getMaxDurability() / (double)a * b);
        if (a == b) {
            rm.a(ge, this.getType().getMaxDurability());
        }
        else {
            rm.a(ge, n);
        }
        this.f(n);
    }
    
    public static void P(final ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            return;
        }
        final NItem nItem = new NItem(itemStack);
        final NCompound orAddCompound = nItem.getOrAddCompound("itemsadder");
        orAddCompound.setInt("custom_durability", orAddCompound.getInt("max_custom_durability"));
        orAddCompound.setDouble("fake_durability", (double)itemStack.getType().getMaxDurability());
        nItem.save();
        rm.az(itemStack);
    }
    
    public static ItemStack Q(final ItemStack itemStack) {
        P(itemStack);
        rm.az(itemStack);
        R(itemStack);
        return itemStack;
    }
    
    public static ItemStack h(final ItemStack itemStack, final int n) {
        if (I(itemStack)) {
            if (G(itemStack) >= F(itemStack)) {
                return null;
            }
            if (G(itemStack) + n > F(itemStack)) {
                P(itemStack);
                R(itemStack);
                O(itemStack);
                return itemStack;
            }
            c(itemStack, itemStack.getType().getMaxDurability() / F(itemStack) * (double)n);
            rm.l(itemStack, (int)H(itemStack));
            f(itemStack, n);
            if (itemStack != null) {
                R(itemStack);
                O(itemStack);
            }
        }
        else {
            rm.d(itemStack, n);
        }
        return itemStack;
    }
    
    public static ItemStack a(final ItemStack itemStack, final int n, final boolean b) {
        return a(itemStack, n, null, b, true);
    }
    
    public static void a(final int n, final Player player) {
        player.getInventory().setItemInMainHand(a(player.getInventory().getItemInMainHand(), n, player));
    }
    
    public static ItemStack a(final ItemStack itemStack, final int n, final Player player) {
        return a(itemStack, n, player, false, true);
    }
    
    public static ItemStack a(final ItemStack itemStack, final int n, final Player player, final boolean b) {
        return a(itemStack, n, player, false, b);
    }
    
    public static ItemStack a(final ItemStack itemStack, int n, final Player player, final boolean b, final boolean b2) {
        if (n == 0) {
            return itemStack;
        }
        if (!rm.ad(itemStack.getType())) {
            return itemStack;
        }
        final ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta.isUnbreakable()) {
            return itemStack;
        }
        if (itemMeta.hasEnchant(Enchantment.DURABILITY)) {
            for (int i = n; i > 0; --i) {
                if (rm.as(itemMeta.getEnchantLevel(Enchantment.DURABILITY))) {
                    --n;
                }
            }
        }
        if (n == 0) {
            return itemStack;
        }
        if (I(itemStack)) {
            final eT et = (eT)G.k().c(itemStack);
            if (et == null) {
                return itemStack;
            }
            if (J(itemStack) && !et.hi()) {
                return itemStack;
            }
            if (rm.ax(itemStack) == rm.ay(itemStack) && H(itemStack) < rm.ax(itemStack)) {
                P(itemStack);
                return itemStack;
            }
            final double n2 = itemStack.getType().getMaxDurability() / F(itemStack) * (double)n;
            a(player, itemStack, b, n, b2);
            if (itemStack.getType() == Material.AIR || itemStack.getAmount() == 0) {
                return itemStack;
            }
            b(itemStack, n2);
            rm.l(itemStack, (int)H(itemStack));
            O(itemStack);
            R(itemStack);
        }
        else {
            if (a(player, itemStack, n)) {
                return itemStack;
            }
            rm.k(itemStack, n);
            if (!b && rm.ax(itemStack) <= 0) {
                sf.a((Event)new PlayerItemBreakEvent(player, itemStack));
                rm.f(player, itemStack);
                rm.av(itemStack);
            }
        }
        return itemStack;
    }
    
    public static boolean a(final Player player, final ItemStack itemStack, final int n) {
        return player != null && !sf.a((Event)new PlayerItemDamageEvent(player, itemStack, n));
    }
    
    public static void a(final eT et) {
        a(et, et.un);
        et.gO();
    }
    
    public static void R(final ItemStack itemStack) {
        final NItem nItem = new NItem(itemStack);
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            return;
        }
        c(nItem);
    }
    
    public static void c(final NItem nItem) {
        a(null, nItem);
    }
    
    public static void a(final eT et, final NItem nItem) {
        a(et, nItem, false);
    }
    
    public static void a(eT b, final NItem nItem, final boolean b2) {
        final int b3 = b(nItem);
        if (b3 == -999 || rm.d(nItem)) {
            return;
        }
        boolean b4 = R.eC;
        if (b == null) {
            b = G.k().b(nItem.getItem());
        }
        if (b2) {
            b4 = true;
        }
        else if (b != null && b.hh().isPresent()) {
            b4 = b.hh().get();
        }
        if (b4) {
            final int a = a(nItem);
            final NList orAddList = nItem.getOrAddCompound("display").getOrAddList("Lore", NBTType.String);
            boolean b5 = false;
            if (R.cP) {
                for (int i = 0; i < orAddList.size(); ++i) {
                    if (ChatColor.stripColor(Comp.jsonToLegacy(orAddList.getString(i))).replaceAll("\\d", "").contains(R.cL)) {
                        orAddList.remove(i);
                        break;
                    }
                }
            }
            final TranslatableComponent args = ((TranslatableComponent)eL.uZ.vg).args(new ComponentLike[] { (ComponentLike)Component.text(b3), (ComponentLike)Component.text(a) });
            for (int j = 0; j < orAddList.size(); ++j) {
                if (orAddList.getString(j).contains(eL.uZ.vh)) {
                    b5 = true;
                    orAddList.setString(j, Comp.componentToJson((Component)args));
                    break;
                }
            }
            if (!b5) {
                orAddList.addString(Comp.componentToJson((Component)args));
            }
            nItem.save();
        }
        else if (nItem.hasKey("display") && nItem.getCompound("display").hasKey("Lore")) {
            final NList list = nItem.getCompound("display").getList("Lore", NBTType.String);
            if (R.cP) {
                for (int k = 0; k < list.size(); ++k) {
                    if (ChatColor.stripColor(Comp.jsonToLegacy(list.getString(k))).replaceAll("\\d", "").contains(R.cL)) {
                        list.remove(k);
                        nItem.save();
                        return;
                    }
                }
            }
            for (int l = 0; l < list.size(); ++l) {
                if (list.getString(l).contains(eL.uZ.vh)) {
                    list.remove(l);
                    nItem.save();
                    return;
                }
            }
        }
    }
}
