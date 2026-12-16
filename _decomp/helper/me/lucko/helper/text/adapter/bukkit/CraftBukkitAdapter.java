// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.adapter.bukkit;

import me.lucko.helper.text.serializer.ComponentSerializers;
import java.util.Iterator;
import org.bukkit.entity.Player;
import me.lucko.helper.text.Component;
import org.bukkit.command.CommandSender;
import java.util.List;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.function.Function;
import java.util.Comparator;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.util.function.Predicate;
import com.google.gson.JsonDeserializer;
import java.util.Arrays;
import org.bukkit.Bukkit;

final class CraftBukkitAdapter implements Adapter
{
    private static final Binding REFLECTION_BINDINGS;
    
    private static Binding load() {
        try {
            final Class<?> server = Bukkit.getServer().getClass();
            if (!isCompatibleServer(server)) {
                throw new UnsupportedOperationException("Incompatible server version");
            }
            final String serverVersion = server.getPackage().getName().substring("org.bukkit.craftbukkit.".length());
            final Class<?> craftPlayerClass = craftBukkitClass(serverVersion, "entity.CraftPlayer");
            final Method getHandleMethod = craftPlayerClass.getMethod("getHandle", (Class<?>[])new Class[0]);
            final Class<?> entityPlayerClass = getHandleMethod.getReturnType();
            final Field playerConnectionField = entityPlayerClass.getField("playerConnection");
            final Class<?> playerConnectionClass = playerConnectionField.getType();
            final Class<?> packetClass = minecraftClass(serverVersion, "Packet");
            final Method sendPacketMethod = playerConnectionClass.getMethod("sendPacket", packetClass);
            final Class<?> baseComponentClass = minecraftClass(serverVersion, "IChatBaseComponent");
            final Class<?> chatPacketClass = minecraftClass(serverVersion, "PacketPlayOutChat");
            final Constructor<?> chatPacketConstructor = chatPacketClass.getConstructor(baseComponentClass);
            final Class<?> chatSerializerClass = Arrays.stream(baseComponentClass.getClasses()).filter(JsonDeserializer.class::isAssignableFrom).findAny().orElseGet(() -> {
                try {
                    return minecraftClass(serverVersion, "ChatSerializer");
                }
                catch (final ClassNotFoundException e2) {
                    throw new RuntimeException(e2);
                }
            });
            final Method serializeMethod = Arrays.stream(chatSerializerClass.getMethods()).filter(m -> Modifier.isStatic(m.getModifiers())).filter(m -> m.getReturnType().equals(baseComponentClass)).filter(m -> m.getParameterCount() == 1 && m.getParameterTypes()[0].equals(String.class)).min(Comparator.comparing((Function<? super Method, ? extends Comparable>)Method::getName)).orElseThrow(() -> new RuntimeException("Unable to find serialize method"));
            return new AliveBinding(getHandleMethod, playerConnectionField, sendPacketMethod, chatPacketConstructor, serializeMethod);
        }
        catch (final Throwable e) {
            return new DeadBinding();
        }
    }
    
    private static boolean isCompatibleServer(final Class<?> serverClass) {
        return serverClass.getPackage().getName().startsWith("org.bukkit.craftbukkit.") && serverClass.getSimpleName().equals("CraftServer") && !serverClass.getName().equals("org.bukkit.craftbukkit.CraftServer");
    }
    
    private static Class<?> craftBukkitClass(final String version, final String name) throws ClassNotFoundException {
        return Class.forName("org.bukkit.craftbukkit." + version + '.' + name);
    }
    
    private static Class<?> minecraftClass(final String version, final String name) throws ClassNotFoundException {
        return Class.forName("net.minecraft.server." + version + '.' + name);
    }
    
    @Override
    public void sendComponent(final List<? extends CommandSender> viewers, final Component component) {
        if (!CraftBukkitAdapter.REFLECTION_BINDINGS.valid()) {
            return;
        }
        Object packet = null;
        final Iterator<? extends CommandSender> iterator = viewers.iterator();
        while (iterator.hasNext()) {
            final CommandSender sender = (CommandSender)iterator.next();
            if (sender instanceof Player) {
                try {
                    final Player player = (Player)sender;
                    if (packet == null) {
                        packet = CraftBukkitAdapter.REFLECTION_BINDINGS.createPacket(component);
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
    
    static {
        REFLECTION_BINDINGS = load();
    }
    
    private abstract static class Binding
    {
        abstract boolean valid();
        
        abstract Object createPacket(final Component component);
        
        abstract void sendPacket(final Object packet, final Player player);
    }
    
    private static final class DeadBinding extends Binding
    {
        @Override
        boolean valid() {
            return false;
        }
        
        @Override
        Object createPacket(final Component component) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        void sendPacket(final Object packet, final Player player) {
            throw new UnsupportedOperationException();
        }
    }
    
    private static final class AliveBinding extends Binding
    {
        private final Method getHandleMethod;
        private final Field playerConnectionField;
        private final Method sendPacketMethod;
        private final Constructor<?> chatPacketConstructor;
        private final Method serializeMethod;
        
        AliveBinding(final Method getHandleMethod, final Field playerConnectionField, final Method sendPacketMethod, final Constructor<?> chatPacketConstructor, final Method serializeMethod) {
            this.getHandleMethod = getHandleMethod;
            this.playerConnectionField = playerConnectionField;
            this.sendPacketMethod = sendPacketMethod;
            this.chatPacketConstructor = chatPacketConstructor;
            this.serializeMethod = serializeMethod;
        }
        
        @Override
        boolean valid() {
            return true;
        }
        
        @Override
        Object createPacket(final Component component) {
            final String json = ComponentSerializers.JSON.serialize(component);
            try {
                return this.chatPacketConstructor.newInstance(this.serializeMethod.invoke(null, json));
            }
            catch (final Exception e) {
                throw new UnsupportedOperationException("An exception was encountered while creating a packet for a component", e);
            }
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
    }
}
