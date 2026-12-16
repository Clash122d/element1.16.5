// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.server.v1_15_R1.Recipes;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftPlayer;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.Optional;
import java.util.Iterator;
import net.minecraft.server.v1_15_R1.CraftingManager;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.craftbukkit.v1_15_R1.util.CraftNamespacedKey;
import net.minecraft.server.v1_15_R1.MinecraftServer;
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
import net.minecraft.server.v1_15_R1.IRecipe;
import net.minecraft.server.v1_15_R1.MinecraftKey;

@iS(type = nH.class, version = Version.v1_15_R1)
public class nM extends nH<MinecraftKey, IRecipe<?>> implements U
{
    @Override
    public void register() {
        this.MA = new nN(this, (Plugin)this.My, ListenerPriority.NORMAL, new PacketType[] { PacketType$Play$Server.RECIPE_UPDATE });
        this.MB = new nO(this, (Plugin)this.My, ListenerPriority.LOWEST, new PacketType[] { PacketType$Play$Server.RECIPES });
        this.MC = new nP(this, new PacketAdapter$AdapterParameteters().plugin((Plugin)this.My).listenerPriority(ListenerPriority.NORMAL).types(new PacketType[] { PacketType$Play$Client.AUTO_RECIPE, PacketType$Play$Server.AUTO_RECIPE }));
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
            final Optional a = craftingManager.a(CraftNamespacedKey.toMinecraft((NamespacedKey)iterator.next()));
            final LinkedList obj = list;
            Objects.requireNonNull(obj);
            a.ifPresent(obj::add);
        }
        return list;
    }
    
    @Override
    public Object b(final NamespacedKey namespacedKey) {
        return MinecraftServer.getServer().getCraftingManager().a(CraftNamespacedKey.toMinecraft(namespacedKey)).orElse(null);
    }
    
    @Override
    public Object c(final NamespacedKey namespacedKey) {
        return MinecraftKey.a(namespacedKey.toString());
    }
    
    @Override
    public void b(final Player player, final List list) {
        ((CraftPlayer)player).getHandle().discoverRecipes((Collection)list);
    }
    
    @Override
    public void la() {
        try {
            final Object2ObjectLinkedOpenHashMap object2ObjectLinkedOpenHashMap = MinecraftServer.getServer().getCraftingManager().recipes.get(Recipes.CRAFTING);
            final IRecipe recipe = (IRecipe)object2ObjectLinkedOpenHashMap.get(object2ObjectLinkedOpenHashMap.firstKey());
            object2ObjectLinkedOpenHashMap.removeFirst();
            object2ObjectLinkedOpenHashMap.put((Object)recipe.getKey(), (Object)recipe);
        }
        catch (final NoClassDefFoundError noClassDefFoundError) {
            final org.bukkit.craftbukkit.libs.it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap object2ObjectLinkedOpenHashMap2 = MinecraftServer.getServer().getCraftingManager().recipes.get(Recipes.CRAFTING);
            final IRecipe recipe2 = (IRecipe)object2ObjectLinkedOpenHashMap2.get(object2ObjectLinkedOpenHashMap2.firstKey());
            object2ObjectLinkedOpenHashMap2.removeFirst();
            object2ObjectLinkedOpenHashMap2.put((Object)recipe2.getKey(), (Object)recipe2);
        }
    }
    
    @Override
    public void ld() {
        final Iterator iterator = MinecraftServer.getServer().getCraftingManager().recipes.values().iterator();
        while (iterator.hasNext()) {
            ((Map)iterator.next()).entrySet().removeIf(entry -> entry.getKey().getNamespace().startsWith(nH.Mx));
        }
    }
}
