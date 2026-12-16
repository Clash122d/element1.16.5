// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.adapter.bukkit;

import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonSerializer;
import com.sk89q.worldedit.util.formatting.text.serializer.legacy.LegacyComponentSerializer;
import net.md_5.bungee.api.chat.BaseComponent;
import org.bukkit.entity.Player;
import java.util.function.BiConsumer;
import net.md_5.bungee.api.ChatMessageType;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.bukkit.command.CommandSender;
import com.google.gson.internal.Excluder;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.lang.reflect.Field;
import com.google.gson.reflect.TypeToken;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.Collection;
import com.google.gson.TypeAdapterFactory;
import java.util.ArrayList;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.serializer.gson.GsonComponentSerializer;
import com.google.gson.GsonBuilder;
import com.google.gson.Gson;
import net.md_5.bungee.chat.ComponentSerializer;

final class SpigotAdapter implements Adapter
{
    private static final boolean BOUND;
    
    private static boolean bind() {
        try {
            final Field gsonField = field(ComponentSerializer.class, "gson");
            final Field factoriesField = field(Gson.class, "factories");
            final Field builderFactoriesField = field(GsonBuilder.class, "factories");
            final Field builderHierarchyFactoriesField = field(GsonBuilder.class, "hierarchyFactories");
            final Gson gson = (Gson)gsonField.get(null);
            final GsonBuilder builder = GsonComponentSerializer.populate(new GsonBuilder());
            final List<TypeAdapterFactory> existingFactories = (List<TypeAdapterFactory>)factoriesField.get(gson);
            final List<TypeAdapterFactory> newFactories = new ArrayList<TypeAdapterFactory>();
            newFactories.addAll((Collection<? extends TypeAdapterFactory>)builderFactoriesField.get(builder));
            Collections.reverse(newFactories);
            newFactories.addAll((Collection<? extends TypeAdapterFactory>)builderHierarchyFactoriesField.get(builder));
            final List<TypeAdapterFactory> modifiedFactories = new ArrayList<TypeAdapterFactory>(existingFactories);
            final int index = findExcluderIndex(modifiedFactories);
            for (final TypeAdapterFactory newFactory : Lists.reverse((List)newFactories)) {
                modifiedFactories.add(index, newFactory);
            }
            Class<?> treeTypeAdapterClass;
            try {
                treeTypeAdapterClass = Class.forName("com.google.gson.internal.bind.TreeTypeAdapter");
            }
            catch (final ClassNotFoundException e) {
                treeTypeAdapterClass = Class.forName("com.google.gson.TreeTypeAdapter");
            }
            final Method newFactoryWithMatchRawTypeMethod = treeTypeAdapterClass.getMethod("newFactoryWithMatchRawType", TypeToken.class, Object.class);
            final TypeAdapterFactory adapterComponentFactory = (TypeAdapterFactory)newFactoryWithMatchRawTypeMethod.invoke(null, TypeToken.get((Class)AdapterComponent.class), new Serializer());
            modifiedFactories.add(index, adapterComponentFactory);
            factoriesField.set(gson, modifiedFactories);
            return true;
        }
        catch (final Throwable e2) {
            return false;
        }
    }
    
    private static Field field(final Class<?> klass, final String name) throws NoSuchFieldException {
        final Field field = klass.getDeclaredField(name);
        field.setAccessible(true);
        return field;
    }
    
    private static int findExcluderIndex(final List<TypeAdapterFactory> factories) {
        for (int i = 0, size = factories.size(); i < size; ++i) {
            final TypeAdapterFactory factory = factories.get(i);
            if (factory instanceof Excluder) {
                return i + 1;
            }
        }
        return 0;
    }
    
    @Override
    public void sendMessage(final List<? extends CommandSender> viewers, final Component component) {
        if (!SpigotAdapter.BOUND) {
            return;
        }
        send(viewers, component, (viewer, components) -> viewer.spigot().sendMessage(components));
    }
    
    @Override
    public void sendActionBar(final List<? extends CommandSender> viewers, final Component component) {
        if (!SpigotAdapter.BOUND) {
            return;
        }
        send(viewers, component, (viewer, components) -> viewer.spigot().sendMessage(ChatMessageType.ACTION_BAR, components));
    }
    
    private static void send(final List<? extends CommandSender> viewers, final Component component, final BiConsumer<Player, BaseComponent[]> consumer) {
        if (!SpigotAdapter.BOUND) {
            return;
        }
        final BaseComponent[] components = { new AdapterComponent(component) };
        final Iterator<? extends CommandSender> it = viewers.iterator();
        while (it.hasNext()) {
            final CommandSender viewer = (CommandSender)it.next();
            if (viewer instanceof Player) {
                try {
                    consumer.accept((Player)viewer, components);
                    it.remove();
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    static BaseComponent[] toBungeeCord(final Component component) {
        if (SpigotAdapter.BOUND) {
            return new BaseComponent[] { new AdapterComponent(component) };
        }
        return ComponentSerializer.parse(GsonComponentSerializer.INSTANCE.serialize(component));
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
        
        public String toLegacyText() {
            return LegacyComponentSerializer.legacy().serialize(this.component);
        }
    }
    
    public static class Serializer implements JsonSerializer<AdapterComponent>
    {
        public JsonElement serialize(final AdapterComponent src, final Type typeOfSrc, final JsonSerializationContext context) {
            return context.serialize((Object)src.component);
        }
    }
}
