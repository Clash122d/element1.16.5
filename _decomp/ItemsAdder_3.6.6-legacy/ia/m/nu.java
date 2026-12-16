// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import java.util.HashMap;
import java.util.Map;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.minecraft.world.item.crafting.Recipes;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.Optional;
import java.util.Iterator;
import net.minecraft.world.item.crafting.CraftingManager;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.craftbukkit.v1_17_R1.util.CraftNamespacedKey;
import net.minecraft.server.MinecraftServer;
import java.util.LinkedList;
import org.bukkit.NamespacedKey;
import java.util.Collection;
import com.comphenix.protocol.PacketType$Play$Client;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.world.item.crafting.IRecipe;
import net.minecraft.resources.MinecraftKey;

@iS(type = nH.class, version = Version.v1_17_R1)
public class nU extends nH<MinecraftKey, IRecipe<?>> implements U
{
    @Override
    public void register() {
        this.MA = new nV(this, (Plugin)this.My, ListenerPriority.NORMAL, new PacketType[] { PacketType$Play$Server.RECIPE_UPDATE });
        this.MB = new nW(this, (Plugin)this.My, ListenerPriority.LOWEST, new PacketType[] { PacketType$Play$Server.RECIPES });
        this.MC = new nX(this, new PacketAdapter$AdapterParameteters().plugin((Plugin)this.My).listenerPriority(ListenerPriority.NORMAL).types(new PacketType[] { PacketType$Play$Client.AUTO_RECIPE, PacketType$Play$Server.AUTO_RECIPE }));
        this.lb();
    }
    
    @Override
    public void unregister() {
        super.unregister();
        this.lc();
    }
    
    @Override
    public LinkedList b(final Collection<NamespacedKey> collection) {
        final LinkedList list = new LinkedList();
        final CraftingManager craftingManager = MinecraftServer.getServer().getCraftingManager();
        final Iterator<NamespacedKey> iterator = collection.iterator();
        while (iterator.hasNext()) {
            final Optional recipe = craftingManager.getRecipe(CraftNamespacedKey.toMinecraft((NamespacedKey)iterator.next()));
            final LinkedList obj = list;
            Objects.requireNonNull(obj);
            recipe.ifPresent(obj::add);
        }
        return list;
    }
    
    @Override
    public Object b(final NamespacedKey namespacedKey) {
        return MinecraftServer.getServer().getCraftingManager().getRecipe(CraftNamespacedKey.toMinecraft(namespacedKey)).orElse(null);
    }
    
    @Override
    public Object c(final NamespacedKey namespacedKey) {
        return new MinecraftKey(namespacedKey.toString());
    }
    
    @Override
    public void b(final Player player, final List list) {
        ((CraftPlayer)player).getHandle().discoverRecipes((Collection)list);
    }
    
    @Override
    public void la() {
        final Object2ObjectLinkedOpenHashMap value = MinecraftServer.getServer().getCraftingManager().c.get(Recipes.a);
        final IRecipe recipe = (IRecipe)value.get(value.firstKey());
        value.removeFirst();
        value.put((Object)recipe.getKey(), (Object)recipe);
    }
    
    @Override
    public void ld() {
        final Iterator iterator = MinecraftServer.getServer().getCraftingManager().c.values().iterator();
        while (iterator.hasNext()) {
            ((Object2ObjectLinkedOpenHashMap)iterator.next()).entrySet().removeIf(entry -> entry.getKey().getNamespace().startsWith(nH.Mx));
        }
    }
}
