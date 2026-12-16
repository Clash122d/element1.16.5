// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.item.Items;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.GameProfileSerializer;
import net.minecraft.world.inventory.InventoryMerchant;
import net.minecraft.world.item.trading.IMerchant;
import net.minecraft.world.entity.player.PlayerInventory;
import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.inventory.MerchantInventory;
import org.bukkit.craftbukkit.v1_20_R1.inventory.CraftMerchant;
import net.minecraft.world.item.ItemStack;
import java.util.ArrayList;
import org.bukkit.craftbukkit.v1_20_R1.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_20_R1.inventory.CraftInventoryMerchant;
import java.util.Iterator;
import net.minecraft.world.item.trading.MerchantRecipe;
import net.minecraft.world.item.trading.MerchantRecipeList;
import net.minecraft.network.protocol.game.PacketPlayOutOpenWindowMerchant;
import com.comphenix.protocol.events.PacketEvent;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = oT.class, version = Version.v1_20_R1)
public class oX implements oT
{
    @Override
    public void o(final PacketEvent packetEvent) {
        if (((PacketPlayOutOpenWindowMerchant)packetEvent.getPacket().getHandle()).c().isEmpty()) {
            return;
        }
        packetEvent.setCancelled(true);
        rA.d(() -> {
            this.a(packetPlayOutOpenWindowMerchant, packetEvent2);
            if (list.size() != packetPlayOutOpenWindowMerchant.c().size()) {
                oV.Oi.put((Object)packetEvent2.getPlayer(), (Object)true);
            }
            ms.a(packetEvent2.getPlayer(), packetEvent2.getPacket(), false);
        });
    }
    
    public MerchantRecipeList a(final MerchantRecipeList list) {
        final MerchantRecipeList list2 = new MerchantRecipeList();
        final Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            list2.add((Object)new MerchantRecipe(((MerchantRecipe)iterator.next()).t()));
        }
        return list2;
    }
    
    private synchronized void a(final PacketPlayOutOpenWindowMerchant packetPlayOutOpenWindowMerchant, final PacketEvent packetEvent) {
        if (!(packetEvent.getPlayer().getOpenInventory().getTopInventory() instanceof CraftInventoryMerchant)) {
            return;
        }
        final MerchantRecipeList a = this.a(packetPlayOutOpenWindowMerchant.c());
        final Player player = packetEvent.getPlayer();
        final PlayerInventory fn = ((CraftPlayer)player).getHandle().fN();
        final ArrayList list = new ArrayList();
        for (final ItemStack itemStack : fn.getContents()) {
            if (this.a(itemStack)) {
                list.add(itemStack);
            }
        }
        final IMerchant merchant = ((CraftMerchant)((CraftInventoryMerchant)player.getOpenInventory().getTopInventory()).getMerchant()).getMerchant();
        final oU ou = (oU)oX.Oe.getIfPresent((Object)player);
        if (ou != null) {
            int n = 0;
            boolean b = false;
            final Iterator iterator2 = a.iterator();
            while (iterator2.hasNext()) {
                iterator2.next();
                if (n > ou.startIndex) {
                    iterator2.remove();
                    merchant.ga().remove(n);
                    b = true;
                }
                ++n;
            }
            if (b) {
                oX.Oe.invalidate((Object)player);
            }
            if (player.getOpenInventory().getTopInventory() instanceof MerchantInventory) {
                final InventoryMerchant inventory = ((CraftInventoryMerchant)player.getOpenInventory().getTopInventory()).getInventory();
                final ItemStack a2 = inventory.a(0);
                if (this.a(a2)) {
                    list.add(a2);
                }
                final ItemStack a3 = inventory.a(1);
                if (this.a(a3)) {
                    list.add(a3);
                }
            }
        }
        if (list.isEmpty()) {
            return;
        }
        final int n2 = a.size() - 1;
        final ArrayList list2 = new ArrayList();
        for (int i = 0; i < a.size(); ++i) {
            final MerchantRecipe merchantRecipe = (MerchantRecipe)a.get(i);
            final ItemStack a4 = merchantRecipe.a();
            final ItemStack c = merchantRecipe.c();
            ItemStack itemStack2 = null;
            ItemStack itemStack3 = null;
            for (final ItemStack itemStack4 : list) {
                if (this.b(a4, itemStack4) && !this.a(itemStack4, a4)) {
                    itemStack2 = itemStack4;
                }
                if (this.b(c, itemStack4) && !this.a(itemStack4, c)) {
                    itemStack3 = itemStack4;
                }
            }
            if (itemStack2 != null || itemStack3 != null) {
                final MerchantRecipe merchantRecipe2 = new MerchantRecipe(merchantRecipe.t());
                if (itemStack2 != null) {
                    (merchantRecipe2.a = itemStack2.p()).f(merchantRecipe.a.L());
                }
                if (itemStack3 != null) {
                    (merchantRecipe2.b = itemStack3.p()).f(merchantRecipe.b.L());
                }
                list2.add(merchantRecipe2);
            }
        }
        if (list2.isEmpty()) {
            return;
        }
        oX.Oe.put((Object)player, (Object)new oU(packetPlayOutOpenWindowMerchant.a(), n2));
        merchant.ga().addAll((Collection)list2);
        packetEvent.getPacket().getSpecificModifier((Class)MerchantRecipeList.class).write(0, (Object)a);
    }
    
    private boolean a(final ItemStack itemStack, final ItemStack itemStack2) {
        if (itemStack2.b() && itemStack.b()) {
            return true;
        }
        final ItemStack p2 = itemStack.p();
        if (p2.d().o()) {
            p2.b(p2.k());
        }
        return ItemStack.b(p2, itemStack2) && (!itemStack2.u() || (p2.u() && GameProfileSerializer.a((NBTBase)itemStack2.v(), (NBTBase)p2.v(), false)));
    }
    
    private boolean a(final ItemStack itemStack) {
        if (itemStack.d() == Items.a) {
            return false;
        }
        final NBTTagCompound v = itemStack.v();
        return v != null && v.e("itemsadder");
    }
    
    private boolean b(final ItemStack itemStack, final ItemStack itemStack2) {
        if (itemStack == null && itemStack2 == null) {
            return false;
        }
        if (itemStack == null || itemStack2 == null) {
            return false;
        }
        if (itemStack.d() == Items.a && itemStack2.d() == Items.a) {
            return false;
        }
        if (itemStack.k() != itemStack2.k()) {
            return false;
        }
        final NBTTagCompound v = itemStack.v();
        final NBTTagCompound v2 = itemStack2.v();
        if (v != null && v2 != null && v.e("itemsadder") && v2.e("itemsadder")) {
            final NBTTagCompound p2 = v.p("itemsadder");
            final NBTTagCompound p3 = v2.p("itemsadder");
            return p2.l("namespace").equals(p3.l("namespace")) && p2.l("id").equals(p3.l("id"));
        }
        return false;
    }
}
