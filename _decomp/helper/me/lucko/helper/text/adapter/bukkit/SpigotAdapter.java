// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.adapter.bukkit;

import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonSerializer;
import java.util.Iterator;
import org.bukkit.entity.Player;
import net.md_5.bungee.api.chat.BaseComponent;
import org.bukkit.command.CommandSender;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import com.google.gson.reflect.TypeToken;
import me.lucko.helper.text.serializer.GsonComponentSerializer;
import me.lucko.helper.text.Component;
import java.util.Collection;
import com.google.gson.TypeAdapterFactory;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;
import net.md_5.bungee.chat.ComponentSerializer;

final class SpigotAdapter implements Adapter
{
    private static final boolean BOUND;
    
    private static boolean bind() {
        try {
            final Field gsonField = ComponentSerializer.class.getDeclaredField("gson");
            gsonField.setAccessible(true);
            final Gson gson = (Gson)gsonField.get(null);
            final Field factoriesField = Gson.class.getDeclaredField("factories");
            factoriesField.setAccessible(true);
            final List<TypeAdapterFactory> factories = (List<TypeAdapterFactory>)factoriesField.get(gson);
            final List<TypeAdapterFactory> modifiedFactories = new ArrayList<TypeAdapterFactory>(factories);
            Class<?> treeTypeAdapterClass;
            try {
                treeTypeAdapterClass = Class.forName("com.google.gson.internal.bind.TreeTypeAdapter");
            }
            catch (final ClassNotFoundException e) {
                treeTypeAdapterClass = Class.forName("com.google.gson.TreeTypeAdapter");
            }
            final Method newTypeHierarchyFactoryMethod = treeTypeAdapterClass.getMethod("newTypeHierarchyFactory", Class.class, Object.class);
            final TypeAdapterFactory factory1 = (TypeAdapterFactory)newTypeHierarchyFactoryMethod.invoke(null, Component.class, new GsonComponentSerializer());
            modifiedFactories.add(0, factory1);
            final Method newFactoryWithMatchRawTypeMethod = treeTypeAdapterClass.getMethod("newFactoryWithMatchRawType", TypeToken.class, Object.class);
            final TypeAdapterFactory factory2 = (TypeAdapterFactory)newFactoryWithMatchRawTypeMethod.invoke(null, TypeToken.get((Class)AdapterComponent.class), new Serializer());
            modifiedFactories.add(0, factory2);
            factoriesField.set(gson, modifiedFactories);
            return true;
        }
        catch (final Throwable e2) {
            return false;
        }
    }
    
    @Override
    public void sendComponent(final List<? extends CommandSender> viewers, final Component component) {
        if (!SpigotAdapter.BOUND) {
            return;
        }
        final BaseComponent[] components = { new AdapterComponent(component) };
        final Iterator<? extends CommandSender> it = viewers.iterator();
        while (it.hasNext()) {
            final CommandSender viewer = (CommandSender)it.next();
            if (viewer instanceof Player) {
                try {
                    final Player player = (Player)viewer;
                    player.spigot().sendMessage(components);
                    it.remove();
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    static {
        BOUND = bind();
    }
    
    public static final class AdapterComponent extends BaseComponent
    {
        private final Component component;
        
        AdapterComponent(final Component component) {
            this.component = component;
        }
        
        public BaseComponent duplicate() {
            return this;
        }
    }
    
    public static class Serializer implements JsonSerializer<AdapterComponent>
    {
        public JsonElement serialize(final AdapterComponent src, final Type typeOfSrc, final JsonSerializationContext context) {
            return context.serialize((Object)src.component);
        }
    }
}
