// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.adapter.bukkit;

import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.serializer.legacy.LegacyComponentSerializer;
import com.sk89q.worldedit.util.formatting.text.serializer.gson.GsonComponentSerializer;
import java.util.Iterator;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.bukkit.command.CommandSender;
import java.util.List;
import java.util.stream.Stream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.function.Function;
import java.util.Comparator;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.util.function.Predicate;
import java.util.Objects;
import com.google.gson.JsonDeserializer;
import java.util.Arrays;
import java.util.UUID;
import org.bukkit.Bukkit;

final class CraftBukkitAdapter implements Adapter
{
    private static final Binding REFLECTION_BINDINGS;
    private static final boolean ALIVE;
    
    private static Binding load() {
        try {
            final Class<?> server = Bukkit.getServer().getClass();
            if (!isCompatibleServer(server)) {
                throw new UnsupportedOperationException("Incompatible server version");
            }
            final String serverVersion = maybeVersion(server.getPackage().getName().substring("org.bukkit.craftbukkit".length()));
            final Class<?> craftPlayerClass = craftBukkitClass(serverVersion, "entity.CraftPlayer");
            final Method getHandleMethod = craftPlayerClass.getMethod("getHandle", (Class<?>[])new Class[0]);
            final Class<?> entityPlayerClass = getHandleMethod.getReturnType();
            final Field playerConnectionField = entityPlayerClass.getField("playerConnection");
            final Class<?> playerConnectionClass = playerConnectionField.getType();
            final Class<?> packetClass = minecraftClass(serverVersion, "Packet");
            final Method sendPacketMethod = playerConnectionClass.getMethod("sendPacket", packetClass);
            final Class<?> baseComponentClass = minecraftClass(serverVersion, "IChatBaseComponent");
            final Class<?> chatMessageTypeClass = optionalMinecraftClass(serverVersion, "ChatMessageType");
            final Object chatMessageTypeSystem = enumValue(chatMessageTypeClass, "SYSTEM", 1);
            final Class<?> chatPacketClass = minecraftClass(serverVersion, "PacketPlayOutChat");
            boolean longConstructor = false;
            Constructor<?> chatPacketConstructor;
            try {
                chatPacketConstructor = chatPacketClass.getConstructor(baseComponentClass);
            }
            catch (final NoSuchMethodException ex) {
                if (chatMessageTypeClass == null) {
                    throw ex;
                }
                longConstructor = true;
                chatPacketConstructor = chatPacketClass.getConstructor(baseComponentClass, chatMessageTypeClass, UUID.class);
            }
            final Constructor<?> legacyChatPacketConstructor = optionalConstructor(chatPacketClass, baseComponentClass, Byte.TYPE);
            final Class<?> titlePacketClass = optionalMinecraftClass(serverVersion, "PacketPlayOutTitle");
            Object titleActionActionBar;
            Constructor<?> titlePacketConstructor;
            if (titlePacketClass != null) {
                final Class<?> titlePacketClassAction = minecraftClass(serverVersion, "PacketPlayOutTitle$EnumTitleAction");
                titleActionActionBar = enumValue(titlePacketClassAction, "ACTIONBAR", Integer.MAX_VALUE);
                titlePacketConstructor = titlePacketClass.getConstructor(titlePacketClassAction, baseComponentClass);
            }
            else {
                titleActionActionBar = null;
                titlePacketConstructor = null;
            }
            final Stream<Class<?>> stream = Arrays.stream(baseComponentClass.getClasses());
            final Class<JsonDeserializer> obj = JsonDeserializer.class;
            Objects.requireNonNull(obj);
            final Class<?> chatSerializerClass = stream.filter(obj::isAssignableFrom).findAny().orElseGet(() -> {
                try {
                    return minecraftClass(serverVersion, "ChatSerializer");
                }
                catch (final ClassNotFoundException e2) {
                    throw new RuntimeException(e2);
                }
            });
            final Method serializeMethod = Arrays.stream(chatSerializerClass.getMethods()).filter(m -> Modifier.isStatic(m.getModifiers())).filter(m -> baseComponentClass.isAssignableFrom(m.getReturnType())).filter(m -> m.getParameterCount() == 1 && m.getParameterTypes()[0].equals(String.class)).min(Comparator.comparing((Function<? super Method, ? extends Comparable>)Method::getName)).orElseThrow(() -> new RuntimeException("Unable to find serialize method"));
            return new AliveBinding(getHandleMethod, playerConnectionField, sendPacketMethod, chatMessageTypeSystem, legacyChatPacketConstructor, chatPacketConstructor, titleActionActionBar, titlePacketConstructor, serializeMethod, longConstructor);
        }
        catch (final Throwable e) {
            return new DeadBinding();
        }
    }
    
    private static boolean isCompatibleServer(final Class<?> serverClass) {
        return serverClass.getPackage().getName().startsWith("org.bukkit.craftbukkit") && serverClass.getSimpleName().equals("CraftServer");
    }
    
    private static Class<?> craftBukkitClass(final String version, final String name) throws ClassNotFoundException {
        return Class.forName("org.bukkit.craftbukkit." + version + name);
    }
    
    private static Class<?> minecraftClass(final String version, final String name) throws ClassNotFoundException {
        return Class.forName("net.minecraft.server." + version + name);
    }
    
    private static String maybeVersion(final String version) {
        if (version.isEmpty()) {
            return "";
        }
        if (version.charAt(0) == '.') {
            return version.substring(1) + '.';
        }
        throw new IllegalArgumentException("Unknown version " + version);
    }
    
    private static Class<?> optionalMinecraftClass(final String version, final String name) {
        try {
            return minecraftClass(version, name);
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
    }
    
    @Override
    public void sendMessage(final List<? extends CommandSender> viewers, final Component component) {
        if (!CraftBukkitAdapter.ALIVE) {
            return;
        }
        final Binding reflection_BINDINGS = CraftBukkitAdapter.REFLECTION_BINDINGS;
        Objects.requireNonNull(reflection_BINDINGS);
        send(viewers, component, reflection_BINDINGS::createMessagePacket);
    }
    
    @Override
    public void sendActionBar(final List<? extends CommandSender> viewers, final Component component) {
        if (!CraftBukkitAdapter.ALIVE) {
            return;
        }
        final Binding reflection_BINDINGS = CraftBukkitAdapter.REFLECTION_BINDINGS;
        Objects.requireNonNull(reflection_BINDINGS);
        send(viewers, component, reflection_BINDINGS::createActionBarPacket);
    }
    
    private static void send(final List<? extends CommandSender> viewers, final Component component, final Function<Component, Object> function) {
        Object packet = null;
        final Iterator<? extends CommandSender> iterator = viewers.iterator();
        while (iterator.hasNext()) {
            final CommandSender sender = (CommandSender)iterator.next();
            if (sender instanceof Player) {
                try {
                    final Player player = (Player)sender;
                    if (packet == null) {
                        packet = function.apply(component);
                    }
                    CraftBukkitAdapter.REFLECTION_BINDINGS.sendPacket(packet, player);
                    iterator.remove();
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    private static Object enumValue(final Class<?> klass, final String name, final int ordinal) {
        if (klass == null) {
            return null;
        }
        if (!Enum.class.isAssignableFrom(klass)) {
            return null;
        }
        try {
            return Enum.valueOf((Class<Object>)klass.asSubclass(Enum.class), name);
        }
        catch (final IllegalArgumentException ex) {
            final Object[] constants = (Object[])klass.getEnumConstants();
            if (constants.length > ordinal) {
                return constants[ordinal];
            }
            return null;
        }
    }
    
    private static <T> Constructor<T> optionalConstructor(final Class<T> klass, final Class<?>... args) {
        if (klass == null) {
            return null;
        }
        try {
            return klass.getConstructor(args);
        }
        catch (final NoSuchMethodException e) {
            return null;
        }
    }
    
    static {
        REFLECTION_BINDINGS = load();
        ALIVE = CraftBukkitAdapter.REFLECTION_BINDINGS.valid();
    }
    
    private abstract static class Binding
    {
        abstract boolean valid();
        
        abstract Object createMessagePacket(final Component component);
        
        abstract Object createActionBarPacket(final Component component);
        
        abstract void sendPacket(final Object packet, final Player player);
    }
    
    private static final class DeadBinding extends Binding
    {
        @Override
        boolean valid() {
            return false;
        }
        
        @Override
        Object createMessagePacket(final Component component) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        Object createActionBarPacket(final Component component) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        void sendPacket(final Object packet, final Player player) {
            throw new UnsupportedOperationException();
        }
    }
    
    private static final class AliveBinding extends Binding
    {
        private static final UUID NIL_UUID;
        private static final byte LEGACY_CHAT_MESSAGE_TYPE_ACTION_BAR = 2;
        private final Method getHandleMethod;
        private final Field playerConnectionField;
        private final Method sendPacketMethod;
        private final Object chatMessageTypeSystem;
        private final Constructor<?> legacyChatPacketConstructor;
        private final Constructor<?> chatPacketConstructor;
        private final Object titlePacketActionActionBar;
        private final Constructor<?> titlePacketConstructor;
        private final boolean canMakeTitle;
        private final Method serializeMethod;
        private final boolean longChatPacketConstructor;
        
        AliveBinding(final Method getHandleMethod, final Field playerConnectionField, final Method sendPacketMethod, final Object chatMessageTypeSystem, final Constructor<?> legacyChatPacketConstructor, final Constructor<?> chatPacketConstructor, final Object titlePacketActionActionBar, final Constructor<?> titlePacketConstructor, final Method serializeMethod, final boolean longChatPacketConstructor) {
            this.getHandleMethod = getHandleMethod;
            this.playerConnectionField = playerConnectionField;
            this.sendPacketMethod = sendPacketMethod;
            this.chatMessageTypeSystem = chatMessageTypeSystem;
            this.legacyChatPacketConstructor = legacyChatPacketConstructor;
            this.chatPacketConstructor = chatPacketConstructor;
            this.titlePacketConstructor = titlePacketConstructor;
            this.titlePacketActionActionBar = titlePacketActionActionBar;
            this.canMakeTitle = (this.titlePacketConstructor != null && this.titlePacketActionActionBar != null);
            this.serializeMethod = serializeMethod;
            this.longChatPacketConstructor = longChatPacketConstructor;
        }
        
        @Override
        boolean valid() {
            return true;
        }
        
        @Override
        Object createMessagePacket(final Component component) {
            final String json = GsonComponentSerializer.INSTANCE.serialize(component);
            try {
                final Object mc = this.serializeMethod.invoke(null, json);
                if (this.longChatPacketConstructor) {
                    return this.chatPacketConstructor.newInstance(mc, this.chatMessageTypeSystem, AliveBinding.NIL_UUID);
                }
                return this.chatPacketConstructor.newInstance(mc);
            }
            catch (final Exception e) {
                throw new UnsupportedOperationException("An exception was encountered while creating a packet for a component", e);
            }
        }
        
        @Override
        Object createActionBarPacket(final Component component) {
            if (this.canMakeTitle) {
                try {
                    final String json = GsonComponentSerializer.INSTANCE.serialize(component);
                    return this.titlePacketConstructor.newInstance(this.titlePacketActionActionBar, this.serializeMethod.invoke(null, json));
                }
                catch (final Exception e) {
                    throw new UnsupportedOperationException("An exception was encountered while creating a packet for a component", e);
                }
            }
            if (this.legacyChatPacketConstructor != null) {
                final String legacy = LegacyComponentSerializer.legacy().serialize(component);
                final String json2 = GsonComponentSerializer.INSTANCE.serialize((Component)TextComponent.of(legacy));
                try {
                    return this.legacyChatPacketConstructor.newInstance(this.serializeMethod.invoke(null, json2), 2);
                }
                catch (final Exception e2) {
                    throw new UnsupportedOperationException("An exception was encountered while creating a packet for a component", e2);
                }
            }
            return this.createMessagePacket(component);
        }
        
        @Override
        void sendPacket(final Object packet, final Player player) {
            try {
                final Object connection = this.playerConnectionField.get(this.getHandleMethod.invoke(player, new Object[0]));
                this.sendPacketMethod.invoke(connection, packet);
            }
            catch (final Exception e) {
                throw new UnsupportedOperationException("An exception was encountered while sending a packet for a component", e);
            }
        }
        
        static {
            NIL_UUID = new UUID(0L, 0L);
        }
    }
}
