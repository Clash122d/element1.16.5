// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.v1_15_R1.NBTTagCompound;
import net.minecraft.server.v1_15_R1.ItemStack;
import net.minecraft.server.v1_15_R1.RecipeSerializer;
import net.minecraft.server.v1_15_R1.RecipeItemStack;
import net.minecraft.server.v1_15_R1.PacketDataSerializer;
import io.netty.buffer.Unpooled;
import net.minecraft.server.v1_15_R1.ShapedRecipes;
import net.minecraft.server.v1_15_R1.ShapelessRecipes;
import java.util.Iterator;
import com.comphenix.protocol.events.PacketContainer;
import net.minecraft.server.v1_15_R1.IRecipe;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.ArrayList;
import java.util.List;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;

class nN extends PacketAdapter
{
    final /* synthetic */ nM MX;
    
    nN(final nM mx, final Plugin plugin, final ListenerPriority listenerPriority, final PacketType... array) {
        this.MX = mx;
        super(plugin, listenerPriority, array);
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        final PacketContainer packet = packetEvent.getPacket();
        final long pd = rT.pD();
        final List list = (List)packetEvent.getPacket().getModifier().readSafely(0);
        final ArrayList list2 = new ArrayList();
        final AtomicInteger atomicInteger = new AtomicInteger();
        for (final IRecipe recipe : list) {
            if (recipe.getKey().getNamespace().startsWith(nH.Mx)) {
                continue;
            }
            if (R.dh) {
                if (this.MX.MK.containsKey(recipe.getKey())) {
                    list2.add(this.MX.MK.get(recipe.getKey()));
                }
                else {
                    final IRecipe a = this.a(recipe, atomicInteger);
                    list2.add(a);
                    this.MX.MK.put(a.getKey(), a);
                }
            }
            else {
                list2.add(recipe);
            }
        }
        packet.getModifier().write(0, (Object)list2);
        if (R.cY) {
            ru.dV("Cleaned " + list.size() + " recipes.");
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
            for (final RecipeItemStack recipeItemStack : a.a()) {
                recipeItemStack.buildChoices();
                for (final ItemStack itemStack : recipeItemStack.choices) {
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
