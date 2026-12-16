// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.nms;

import java.lang.reflect.Field;
import eu.decentsoftware.holograms.api.utils.reflect.ReflectionUtil;
import com.google.common.collect.Maps;
import lombok.Generated;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import io.netty.channel.Channel;
import io.netty.channel.ChannelPipeline;
import org.bukkit.entity.Player;
import eu.decentsoftware.holograms.api.nms.versions.NMS_1_17;
import eu.decentsoftware.holograms.api.nms.versions.NMS_1_9;
import eu.decentsoftware.holograms.api.nms.versions.NMS_1_8;
import eu.decentsoftware.holograms.api.utils.reflect.Version;
import eu.decentsoftware.holograms.api.utils.reflect.ReflectField;
import eu.decentsoftware.holograms.api.utils.reflect.ReflectMethod;
import eu.decentsoftware.holograms.api.utils.objects.Pair;
import java.util.Map;

public abstract class NMS
{
    protected static final Map<String, Pair<Integer, Float>> mapEntityTypes;
    protected static final Class<?> PACKET_CLASS;
    protected static final ReflectMethod CRAFT_PLAYER_GET_HANDLE_METHOD;
    protected static final ReflectMethod PLAYER_CONNECTION_SEND_PACKET_METHOD;
    protected static ReflectField<?> ENTITY_PLAYER_CONNECTION_FIELD;
    protected static ReflectField<?> PLAYER_CONNECTION_NETWORK_MANAGER_FIELD;
    protected static ReflectField<?> NETWORK_MANAGER_CHANNEL_FIELD;
    private static NMS instance;
    
    public static void init() {
        if (Version.before(9)) {
            NMS.instance = new NMS_1_8();
        }
        else if (Version.before(17)) {
            NMS.instance = new NMS_1_9();
        }
        else {
            NMS.instance = new NMS_1_17();
        }
    }
    
    protected Object getPlayerConnection(final Player player) {
        final Object entityPlayer = NMS.CRAFT_PLAYER_GET_HANDLE_METHOD.invoke(player, new Object[0]);
        return NMS.ENTITY_PLAYER_CONNECTION_FIELD.getValue(entityPlayer);
    }
    
    public void sendPacket(final Player player, final Object packet) {
        if (packet == null || !NMS.PACKET_CLASS.isAssignableFrom(packet.getClass())) {
            return;
        }
        final Object playerConnection = this.getPlayerConnection(player);
        NMS.PLAYER_CONNECTION_SEND_PACKET_METHOD.invoke(playerConnection, packet);
    }
    
    public ChannelPipeline getPipeline(final Player player) {
        final Object playerConnection = this.getPlayerConnection(player);
        final Object networkManager = NMS.PLAYER_CONNECTION_NETWORK_MANAGER_FIELD.getValue(playerConnection);
        final Channel channel = (Channel)NMS.NETWORK_MANAGER_CHANNEL_FIELD.getValue(networkManager);
        return channel.pipeline();
    }
    
    public int getEntityTypeId(final EntityType type) {
        if (type == null) {
            return -1;
        }
        final String name = type.name();
        if (NMS.mapEntityTypes.containsKey(name)) {
            return (int)NMS.mapEntityTypes.get(name).getKey();
        }
        return -1;
    }
    
    public float getEntityHeight(final EntityType type) {
        if (type == null) {
            return 0.0f;
        }
        final String name = type.name();
        if (NMS.mapEntityTypes.containsKey(name)) {
            return (float)NMS.mapEntityTypes.get(name).getValue();
        }
        return 0.0f;
    }
    
    public abstract int getFreeEntityId();
    
    public abstract void showFakeEntity(final Player p0, final Location p1, final EntityType p2, final int p3);
    
    public abstract void showFakeEntityLiving(final Player p0, final Location p1, final EntityType p2, final int p3);
    
    public abstract void showFakeEntityArmorStand(final Player p0, final Location p1, final int p2, final boolean p3, final boolean p4, final boolean p5);
    
    public abstract void showFakeEntityItem(final Player p0, final Location p1, final ItemStack p2, final int p3);
    
    public abstract void updateFakeEntityCustomName(final Player p0, final String p1, final int p2);
    
    public abstract void updateFakeEntityItem(final Player p0, final ItemStack p1, final int p2);
    
    public abstract void teleportFakeEntity(final Player p0, final Location p1, final int p2);
    
    public abstract void helmetFakeEntity(final Player p0, final ItemStack p1, final int p2);
    
    public abstract void attachFakeEntity(final Player p0, final int p1, final int p2);
    
    public abstract void hideFakeEntities(final Player p0, final int... p1);
    
    @Generated
    public static NMS getInstance() {
        return NMS.instance;
    }
    
    static {
        mapEntityTypes = Maps.newHashMap();
        Class<?> playerConnectionClass;
        Class<?> craftPlayerClass;
        if (Version.afterOrEqual(17)) {
            final Class<?> entityPlayerClass = ReflectionUtil.getNMClass("server.level.EntityPlayer");
            playerConnectionClass = ReflectionUtil.getNMClass("server.network.PlayerConnection");
            craftPlayerClass = ReflectionUtil.getObcClass("entity.CraftPlayer");
            final Class<?> networkManagerClass = ReflectionUtil.getNMClass("network.NetworkManager");
            PACKET_CLASS = ReflectionUtil.getNMClass("network.protocol.Packet");
            for (final Field field : entityPlayerClass.getDeclaredFields()) {
                if (field.getType().isAssignableFrom(playerConnectionClass)) {
                    NMS.ENTITY_PLAYER_CONNECTION_FIELD = new ReflectField<Object>(entityPlayerClass, field.getName());
                    break;
                }
            }
            if (Version.afterOrEqual(Version.v1_20_R2)) {
                final Class<?> playerConnectionParentClass = ReflectionUtil.getNMClass("server.network.ServerCommonPacketListenerImpl");
                for (final Field field2 : playerConnectionParentClass.getDeclaredFields()) {
                    if (field2.getType().isAssignableFrom(networkManagerClass)) {
                        NMS.PLAYER_CONNECTION_NETWORK_MANAGER_FIELD = new ReflectField<Object>(field2);
                        break;
                    }
                }
            }
            else {
                for (final Field field : playerConnectionClass.getDeclaredFields()) {
                    if (field.getType().isAssignableFrom(networkManagerClass)) {
                        NMS.PLAYER_CONNECTION_NETWORK_MANAGER_FIELD = new ReflectField<Object>(field);
                        break;
                    }
                }
            }
            for (final Field field : networkManagerClass.getDeclaredFields()) {
                if (field.getType().isAssignableFrom(Channel.class)) {
                    NMS.NETWORK_MANAGER_CHANNEL_FIELD = new ReflectField<Object>(field);
                    break;
                }
            }
        }
        else {
            final Class<?> entityPlayerClass = ReflectionUtil.getNMSClass("EntityPlayer");
            playerConnectionClass = ReflectionUtil.getNMSClass("PlayerConnection");
            craftPlayerClass = ReflectionUtil.getObcClass("entity.CraftPlayer");
            final Class<?> networkManagerClass = ReflectionUtil.getNMSClass("NetworkManager");
            PACKET_CLASS = ReflectionUtil.getNMSClass("Packet");
            NMS.ENTITY_PLAYER_CONNECTION_FIELD = new ReflectField<Object>(entityPlayerClass, "playerConnection");
            NMS.PLAYER_CONNECTION_NETWORK_MANAGER_FIELD = new ReflectField<Object>(playerConnectionClass, "networkManager");
            NMS.NETWORK_MANAGER_CHANNEL_FIELD = new ReflectField<Object>(networkManagerClass, "channel");
        }
        CRAFT_PLAYER_GET_HANDLE_METHOD = new ReflectMethod(craftPlayerClass, "getHandle", (Class<?>[])new Class[0]);
        if (Version.afterOrEqual(Version.v1_20_R2)) {
            PLAYER_CONNECTION_SEND_PACKET_METHOD = new ReflectMethod(playerConnectionClass, "b", (Class<?>[])new Class[] { NMS.PACKET_CLASS });
        }
        else if (Version.afterOrEqual(18)) {
            PLAYER_CONNECTION_SEND_PACKET_METHOD = new ReflectMethod(playerConnectionClass, "a", (Class<?>[])new Class[] { NMS.PACKET_CLASS });
        }
        else {
            PLAYER_CONNECTION_SEND_PACKET_METHOD = new ReflectMethod(playerConnectionClass, "sendPacket", (Class<?>[])new Class[] { NMS.PACKET_CLASS });
        }
        if (Version.beforeOrEqual(12)) {
            NMS.mapEntityTypes.put("BAT", new Pair<Integer, Float>(65, 0.9f));
            NMS.mapEntityTypes.put("BLAZE", new Pair<Integer, Float>(61, 1.8f));
            NMS.mapEntityTypes.put("CAVE_SPIDER", new Pair<Integer, Float>(59, 0.5f));
            NMS.mapEntityTypes.put("CHICKEN", new Pair<Integer, Float>(93, 0.7f));
            NMS.mapEntityTypes.put("COW", new Pair<Integer, Float>(92, 1.4f));
            NMS.mapEntityTypes.put("CREEPER", new Pair<Integer, Float>(50, 1.7f));
            NMS.mapEntityTypes.put("DONKEY", new Pair<Integer, Float>(31, 1.39648f));
            NMS.mapEntityTypes.put("ELDER_GUARDIAN", new Pair<Integer, Float>(4, 2.9f));
            NMS.mapEntityTypes.put("ENDER_DRAGON", new Pair<Integer, Float>(63, 8.0f));
            NMS.mapEntityTypes.put("ENDERMAN", new Pair<Integer, Float>(58, 2.9f));
            NMS.mapEntityTypes.put("ENDERMITE", new Pair<Integer, Float>(67, 0.3f));
            NMS.mapEntityTypes.put("EVOKER", new Pair<Integer, Float>(34, 1.95f));
            NMS.mapEntityTypes.put("HORSE", new Pair<Integer, Float>(100, 1.6f));
            NMS.mapEntityTypes.put("HUSK", new Pair<Integer, Float>(23, 1.95f));
            NMS.mapEntityTypes.put("ILLUSIONER", new Pair<Integer, Float>(37, 1.95f));
            NMS.mapEntityTypes.put("LLAMA", new Pair<Integer, Float>(103, 1.87f));
            NMS.mapEntityTypes.put("MAGMA_CUBE", new Pair<Integer, Float>(62, 0.51000005f));
            NMS.mapEntityTypes.put("MULE", new Pair<Integer, Float>(32, 1.6f));
            NMS.mapEntityTypes.put("MUSHROOM_COW", new Pair<Integer, Float>(96, 1.4f));
            NMS.mapEntityTypes.put("OCELOT", new Pair<Integer, Float>(98, 0.7f));
            NMS.mapEntityTypes.put("PARROT", new Pair<Integer, Float>(105, 0.9f));
            NMS.mapEntityTypes.put("PIG", new Pair<Integer, Float>(90, 0.9f));
            NMS.mapEntityTypes.put("PIG_ZOMBIE", new Pair<Integer, Float>(57, 1.8f));
            NMS.mapEntityTypes.put("POLAR_BEAR", new Pair<Integer, Float>(102, 1.4f));
            NMS.mapEntityTypes.put("RABBIT", new Pair<Integer, Float>(101, 0.5f));
            NMS.mapEntityTypes.put("SHEEP", new Pair<Integer, Float>(91, 1.3f));
            NMS.mapEntityTypes.put("SILVERFISH", new Pair<Integer, Float>(60, 0.3f));
            NMS.mapEntityTypes.put("SKELETON", new Pair<Integer, Float>(51, 1.99f));
            NMS.mapEntityTypes.put("SKELETON_HORSE", new Pair<Integer, Float>(28, 1.6f));
            NMS.mapEntityTypes.put("SLIME", new Pair<Integer, Float>(55, 0.51000005f));
            NMS.mapEntityTypes.put("SNOWMAN", new Pair<Integer, Float>(97, 1.9f));
            NMS.mapEntityTypes.put("GUARDIAN", new Pair<Integer, Float>(68, 0.85f));
            NMS.mapEntityTypes.put("SPIDER", new Pair<Integer, Float>(52, 0.9f));
            NMS.mapEntityTypes.put("SQUID", new Pair<Integer, Float>(94, 1.8f));
            NMS.mapEntityTypes.put("STRAY", new Pair<Integer, Float>(6, 1.99f));
            NMS.mapEntityTypes.put("VEX", new Pair<Integer, Float>(35, 0.95f));
            NMS.mapEntityTypes.put("VILLAGER", new Pair<Integer, Float>(120, 1.95f));
            NMS.mapEntityTypes.put("IRON_GOLEM", new Pair<Integer, Float>(99, 2.7f));
            NMS.mapEntityTypes.put("VINDICATOR", new Pair<Integer, Float>(36, 1.95f));
            NMS.mapEntityTypes.put("WITCH", new Pair<Integer, Float>(66, 1.95f));
            NMS.mapEntityTypes.put("WITHER", new Pair<Integer, Float>(64, 3.5f));
            NMS.mapEntityTypes.put("WITHER_SKELETON", new Pair<Integer, Float>(5, 2.4f));
            NMS.mapEntityTypes.put("WOLF", new Pair<Integer, Float>(95, 0.85f));
            NMS.mapEntityTypes.put("ZOMBIE", new Pair<Integer, Float>(54, 1.95f));
            NMS.mapEntityTypes.put("ZOMBIE_HORSE", new Pair<Integer, Float>(29, 1.6f));
            NMS.mapEntityTypes.put("ZOMBIE_VILLAGER", new Pair<Integer, Float>(27, 1.95f));
            NMS.mapEntityTypes.put("ENDER_CRYSTAL", new Pair<Integer, Float>(200, 2.0f));
            NMS.mapEntityTypes.put("ARROW", new Pair<Integer, Float>(10, 0.5f));
            NMS.mapEntityTypes.put("SNOWBALL", new Pair<Integer, Float>(11, 0.25f));
            NMS.mapEntityTypes.put("EGG", new Pair<Integer, Float>(7, 0.25f));
            NMS.mapEntityTypes.put("FIREBALL", new Pair<Integer, Float>(12, 1.0f));
            NMS.mapEntityTypes.put("SMALL_FIREBALL", new Pair<Integer, Float>(13, 0.3125f));
            NMS.mapEntityTypes.put("ENDER_PEARL", new Pair<Integer, Float>(14, 0.25f));
            NMS.mapEntityTypes.put("ENDER_SIGNAL", new Pair<Integer, Float>(15, 0.25f));
            NMS.mapEntityTypes.put("FIREWORK", new Pair<Integer, Float>(22, 0.25f));
        }
        else {
            NMS.mapEntityTypes.put("BAT", new Pair<Integer, Float>(3, 0.9f));
            NMS.mapEntityTypes.put("BLAZE", new Pair<Integer, Float>(4, 1.8f));
            NMS.mapEntityTypes.put("CAVE_SPIDER", new Pair<Integer, Float>(6, 0.5f));
            NMS.mapEntityTypes.put("CHICKEN", new Pair<Integer, Float>(7, 0.7f));
            NMS.mapEntityTypes.put("COD", new Pair<Integer, Float>(8, 0.3f));
            NMS.mapEntityTypes.put("COW", new Pair<Integer, Float>(9, 1.4f));
            NMS.mapEntityTypes.put("CREEPER", new Pair<Integer, Float>(10, 1.7f));
            NMS.mapEntityTypes.put("DONKEY", new Pair<Integer, Float>(11, 1.39648f));
            NMS.mapEntityTypes.put("DOLPHIN", new Pair<Integer, Float>(12, 0.6f));
            NMS.mapEntityTypes.put("DROWNED", new Pair<Integer, Float>(14, 1.95f));
            NMS.mapEntityTypes.put("ELDER_GUARDIAN", new Pair<Integer, Float>(15, 2.9f));
            NMS.mapEntityTypes.put("ENDER_DRAGON", new Pair<Integer, Float>(17, 8.0f));
            NMS.mapEntityTypes.put("ENDERMAN", new Pair<Integer, Float>(18, 2.9f));
            NMS.mapEntityTypes.put("ENDERMITE", new Pair<Integer, Float>(19, 0.3f));
            NMS.mapEntityTypes.put("EVOKER", new Pair<Integer, Float>(21, 1.95f));
            NMS.mapEntityTypes.put("HORSE", new Pair<Integer, Float>(28, 1.6f));
            NMS.mapEntityTypes.put("HUSK", new Pair<Integer, Float>(30, 1.95f));
            NMS.mapEntityTypes.put("ILLUSIONER", new Pair<Integer, Float>(31, 1.95f));
            NMS.mapEntityTypes.put("LLAMA", new Pair<Integer, Float>(36, 1.87f));
            NMS.mapEntityTypes.put("MAGMA_CUBE", new Pair<Integer, Float>(38, 0.51000005f));
            NMS.mapEntityTypes.put("MULE", new Pair<Integer, Float>(46, 1.6f));
            NMS.mapEntityTypes.put("MUSHROOM_COW", new Pair<Integer, Float>(47, 1.4f));
            NMS.mapEntityTypes.put("OCELOT", new Pair<Integer, Float>(48, 0.7f));
            NMS.mapEntityTypes.put("PARROT", new Pair<Integer, Float>(50, 0.9f));
            NMS.mapEntityTypes.put("PIG", new Pair<Integer, Float>(51, 0.9f));
            NMS.mapEntityTypes.put("PUFFERFISH", new Pair<Integer, Float>(52, 0.7f));
            NMS.mapEntityTypes.put("PIG_ZOMBIE", new Pair<Integer, Float>(53, 1.8f));
            NMS.mapEntityTypes.put("POLAR_BEAR", new Pair<Integer, Float>(54, 1.4f));
            NMS.mapEntityTypes.put("RABBIT", new Pair<Integer, Float>(56, 0.5f));
            NMS.mapEntityTypes.put("SALMON", new Pair<Integer, Float>(57, 0.4f));
            NMS.mapEntityTypes.put("SHEEP", new Pair<Integer, Float>(58, 1.3f));
            NMS.mapEntityTypes.put("SILVERFISH", new Pair<Integer, Float>(61, 0.3f));
            NMS.mapEntityTypes.put("SKELETON", new Pair<Integer, Float>(62, 1.99f));
            NMS.mapEntityTypes.put("SKELETON_HORSE", new Pair<Integer, Float>(63, 1.6f));
            NMS.mapEntityTypes.put("SLIME", new Pair<Integer, Float>(64, 0.51000005f));
            NMS.mapEntityTypes.put("SNOWMAN", new Pair<Integer, Float>(66, 1.9f));
            NMS.mapEntityTypes.put("GUARDIAN", new Pair<Integer, Float>(68, 0.85f));
            NMS.mapEntityTypes.put("SPIDER", new Pair<Integer, Float>(69, 0.9f));
            NMS.mapEntityTypes.put("SQUID", new Pair<Integer, Float>(70, 1.8f));
            NMS.mapEntityTypes.put("STRAY", new Pair<Integer, Float>(71, 1.99f));
            NMS.mapEntityTypes.put("TROPICAL_FISH", new Pair<Integer, Float>(72, 0.4f));
            NMS.mapEntityTypes.put("TURTLE", new Pair<Integer, Float>(73, 0.4f));
            NMS.mapEntityTypes.put("VEX", new Pair<Integer, Float>(78, 0.95f));
            NMS.mapEntityTypes.put("VILLAGER", new Pair<Integer, Float>(79, 1.95f));
            NMS.mapEntityTypes.put("IRON_GOLEM", new Pair<Integer, Float>(80, 2.7f));
            NMS.mapEntityTypes.put("VINDICATOR", new Pair<Integer, Float>(81, 1.95f));
            NMS.mapEntityTypes.put("WITCH", new Pair<Integer, Float>(82, 1.95f));
            NMS.mapEntityTypes.put("WITHER", new Pair<Integer, Float>(83, 3.5f));
            NMS.mapEntityTypes.put("WITHER_SKELETON", new Pair<Integer, Float>(84, 2.4f));
            NMS.mapEntityTypes.put("WOLF", new Pair<Integer, Float>(86, 0.85f));
            NMS.mapEntityTypes.put("ZOMBIE", new Pair<Integer, Float>(87, 1.95f));
            NMS.mapEntityTypes.put("ZOMBIE_HORSE", new Pair<Integer, Float>(88, 1.6f));
            NMS.mapEntityTypes.put("ZOMBIE_VILLAGER", new Pair<Integer, Float>(89, 1.95f));
            NMS.mapEntityTypes.put("PHANTOM", new Pair<Integer, Float>(90, 0.5f));
            NMS.mapEntityTypes.put("ENDER_CRYSTAL", new Pair<Integer, Float>(51, 2.0f));
            NMS.mapEntityTypes.put("ARROW", new Pair<Integer, Float>(60, 0.5f));
            NMS.mapEntityTypes.put("SNOWBALL", new Pair<Integer, Float>(61, 0.25f));
            NMS.mapEntityTypes.put("EGG", new Pair<Integer, Float>(62, 0.25f));
            NMS.mapEntityTypes.put("FIREBALL", new Pair<Integer, Float>(63, 1.0f));
            NMS.mapEntityTypes.put("SMALL_FIREBALL", new Pair<Integer, Float>(64, 0.3125f));
            NMS.mapEntityTypes.put("ENDER_PEARL", new Pair<Integer, Float>(65, 0.25f));
            NMS.mapEntityTypes.put("ENDER_SIGNAL", new Pair<Integer, Float>(72, 0.25f));
            NMS.mapEntityTypes.put("FIREWORK", new Pair<Integer, Float>(76, 0.25f));
        }
    }
}
