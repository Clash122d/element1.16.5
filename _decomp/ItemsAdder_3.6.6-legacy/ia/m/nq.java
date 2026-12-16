// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.craftbukkit.libs.it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.minecraft.server.v1_16_R3.Recipes;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.Optional;
import java.util.Iterator;
import net.minecraft.server.v1_16_R3.CraftingManager;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.craftbukkit.v1_16_R3.util.CraftNamespacedKey;
import net.minecraft.server.v1_16_R3.MinecraftServer;
import java.util.LinkedList;
import org.bukkit.NamespacedKey;
import java.util.Collection;
import com.comphenix.protocol.PacketType$Play$Client;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import java.lang.reflect.Method;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.server.v1_16_R3.IRecipe;
import net.minecraft.server.v1_16_R3.MinecraftKey;

@iS(type = nH.class, version = Version.v1_16_R3)
public class nQ extends nH<MinecraftKey, IRecipe<?>> implements U
{
    private static Class<?> Na;
    private static Method Nb;
    private static Method Nc;
    private static Method Nd;
    private static Method Ne;
    
    @Override
    public void register() {
        this.MA = new nR(this, (Plugin)this.My, ListenerPriority.NORMAL, new PacketType[] { PacketType$Play$Server.RECIPE_UPDATE });
        this.MB = new nS(this, (Plugin)this.My, ListenerPriority.LOWEST, new PacketType[] { PacketType$Play$Server.RECIPES });
        this.MC = new nT(this, new PacketAdapter$AdapterParameteters().plugin((Plugin)this.My).listenerPriority(ListenerPriority.NORMAL).types(new PacketType[] { PacketType$Play$Client.AUTO_RECIPE, PacketType$Play$Server.AUTO_RECIPE }));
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
        return MinecraftKey.a(namespacedKey.toString());
    }
    
    @Override
    public void b(final Player player, final List list) {
        ((CraftPlayer)player).getHandle().discoverRecipes((Collection)list);
    }
    
    @Override
    public void la() {
        final Object2ObjectLinkedOpenHashMap value = MinecraftServer.getServer().getCraftingManager().recipes.get(Recipes.CRAFTING);
        if (nQ.Na != null) {
            try {
                final IRecipe recipe = (IRecipe)nQ.Nb.invoke(value, nQ.Nc.invoke(value, new Object[0]));
                nQ.Nd.invoke(value, new Object[0]);
                nQ.Ne.invoke(value, recipe.getKey(), recipe);
            }
            catch (final Throwable t) {
                ru.a("Error handling Object2ObjectLinkedOpenHashMap recipe logic. Try to update your server to the latest 1.16.5 version.", t);
            }
        }
        else {
            final Object2ObjectLinkedOpenHashMap object2ObjectLinkedOpenHashMap = value;
            final IRecipe recipe2 = (IRecipe)object2ObjectLinkedOpenHashMap.get(object2ObjectLinkedOpenHashMap.firstKey());
            object2ObjectLinkedOpenHashMap.removeFirst();
            object2ObjectLinkedOpenHashMap.put((Object)recipe2.getKey(), (Object)recipe2);
        }
    }
    
    @Override
    public void ld() {
        final Iterator iterator = MinecraftServer.getServer().getCraftingManager().recipes.values().iterator();
        while (iterator.hasNext()) {
            ((Map)iterator.next()).entrySet().removeIf(entry -> entry.getKey().getNamespace().startsWith(nH.Mx));
        }
    }
    
    static {
        nQ.Na = null;
        try {
            nQ.Na = Class.forName("it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap");
        }
        catch (final Throwable t) {}
        if (nQ.Na != null) {
            try {
                nQ.Nb = nQ.Na.getMethod("get", Object.class);
                nQ.Nc = nQ.Na.getMethod("firstKey", (Class<?>[])new Class[0]);
                nQ.Nd = nQ.Na.getMethod("removeFirst", (Class<?>[])new Class[0]);
                nQ.Ne = nQ.Na.getMethod("put", Object.class, Object.class);
            }
            catch (final Throwable t2) {
                ru.a("Error handling Object2ObjectLinkedOpenHashMap recipe logic. Try to update your server to the latest 1.16.5 version.", t2);
            }
        }
    }
}
