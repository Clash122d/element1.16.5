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

class nV extends PacketAdapter
{
    final /* synthetic */ nU Ni;
    
    nV(final nU ni, final Plugin plugin, final ListenerPriority listenerPriority, final PacketType... array) {
        this.Ni = ni;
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
            if (recipe.getKey().getNamespace().startsWith(nH.Mx)) {
                continue;
            }
            if (R.dh) {
                if (this.Ni.MK.containsKey(recipe.getKey())) {
                    list.add(this.Ni.MK.get(recipe.getKey()));
                }
                else {
                    final IRecipe a = this.a(recipe, atomicInteger);
                    list.add(a);
                    this.Ni.MK.put(a.getKey(), a);
                }
            }
            else {
                list.add(recipe);
            }
        }
        packet.getModifier().write(0, (Object)list);
        if (R.cY) {
            ru.dV("Cleaned " + packetPlayOutRecipeUpdate.b().size() + " recipes.");
            ru.dV("Cleaned " + atomicInteger.get() + " NBT.");
            ru.dV("Time " + (System.currentTimeMillis() - pd) + " ms.");
        }
    }
    
    private IRecipe a(final IRecipe recipe, final AtomicInteger atomicInteger) {
        if (recipe instanceof ShapelessRecipes || recipe instanceof ShapedRecipes) {
            final PacketDataSerializer packetDataSerializer = new PacketDataSerializer(Unpooled.buffer());
            final RecipeSerializer recipeSerializer = recipe.getRecipeSerializer();
            recipeSerializer.a(packetDataSerializer, recipe);
            final IRecipe a = recipeSerializer.a(recipe.getKey(), packetDataSerializer);
            final Iterator iterator = a.a().iterator();
            while (iterator.hasNext()) {
                for (final ItemStack itemStack : iterator.next().a()) {
                    if (itemStack.getTag() != null) {
                        final NBTTagCompound compound = itemStack.getTag().getCompound("display");
                        if (compound != null) {
                            compound.remove("Lore");
                        }
                        itemStack.getTag().remove("AttributeModifiers");
                        itemStack.getTag().remove("PublicBukkitValues");
                        itemStack.getTag().remove("itemsadder");
                        atomicInteger.incrementAndGet();
                    }
                }
            }
            return a;
        }
        return recipe;
    }
}
