// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeItemStack;
import net.minecraft.network.PacketDataSerializer;
import io.netty.buffer.Unpooled;
import net.minecraft.world.item.crafting.ShapedRecipes;
import net.minecraft.world.item.crafting.ShapelessRecipes;
import java.util.Iterator;
import com.comphenix.protocol.events.PacketContainer;
import net.minecraft.world.item.crafting.IRecipe;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.ArrayList;
import net.minecraft.network.protocol.game.PacketPlayOutRecipeUpdate;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;

class nZ extends PacketAdapter
{
    final /* synthetic */ nY Nl;
    
    nZ(final nY nl, final Plugin plugin, final ListenerPriority listenerPriority, final PacketType... array) {
        this.Nl = nl;
        super(plugin, listenerPriority, array);
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        final PacketContainer packet = packetEvent.getPacket();
        packetEvent.getPlayer();
        final long pd = rT.pD();
        final PacketPlayOutRecipeUpdate packetPlayOutRecipeUpdate = (PacketPlayOutRecipeUpdate)packet.getHandle();
        final ArrayList list = new ArrayList();
        final AtomicInteger atomicInteger = new AtomicInteger();
        for (final IRecipe recipe : packetPlayOutRecipeUpdate.b()) {
            if (recipe.f().b().startsWith(nH.Mx)) {
                continue;
            }
            if (R.dh) {
                if (this.Nl.MK.containsKey(recipe.f())) {
                    list.add(this.Nl.MK.get(recipe.f()));
                }
                else {
                    final IRecipe a = this.a(recipe, atomicInteger);
                    list.add(a);
                    this.Nl.MK.put(a.f(), a);
                }
            }
            else {
                list.add(recipe);
            }
        }
        packet.getModifier().write(0, (Object)list);
        if (R.cY) {
            ru.dV("Cleaned " + list.size() + " recipes.");
            ru.dV("Cleaned " + atomicInteger.get() + " NBT.");
            ru.dV("Time " + (System.currentTimeMillis() - pd) + " ms.");
        }
    }
    
    private IRecipe a(final IRecipe recipe, final AtomicInteger atomicInteger) {
        if (recipe instanceof ShapelessRecipes || recipe instanceof ShapedRecipes) {
            final PacketDataSerializer packetDataSerializer = new PacketDataSerializer(Unpooled.buffer());
            final RecipeSerializer t_ = recipe.T_();
            t_.a(packetDataSerializer, recipe);
            final IRecipe a = t_.a(recipe.f(), packetDataSerializer);
            final Iterator iterator = a.a().iterator();
            while (iterator.hasNext()) {
                for (final ItemStack itemStack : iterator.next().a()) {
                    if (itemStack.t() != null) {
                        final NBTTagCompound p2 = itemStack.t().p("display");
                        if (p2 != null) {
                            p2.r("Lore");
                        }
                        itemStack.t().r("AttributeModifiers");
                        itemStack.t().r("PublicBukkitValues");
                        itemStack.t().r("itemsadder");
                        atomicInteger.incrementAndGet();
                    }
                }
            }
            return a;
        }
        return recipe;
    }
}
