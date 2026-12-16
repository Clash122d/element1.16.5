// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.user;

import java.util.Iterator;
import io.github.gonalez.znpcs.npc.NPCAction;
import org.bukkit.event.Event;
import io.github.gonalez.znpcs.npc.event.NPCInteractEvent;
import io.github.gonalez.znpcs.ServersNPC;
import io.github.gonalez.znpcs.npc.event.ClickType;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.github.gonalez.znpcs.npc.NPC;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.lang.reflect.InvocationTargetException;
import io.netty.channel.ChannelHandler;
import io.netty.channel.Channel;
import java.lang.reflect.Field;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import com.mojang.authlib.GameProfile;
import java.util.List;
import java.util.UUID;
import java.util.Map;

public class ZUser
{
    private static final String CHANNEL_NAME = "npc_interact";
    private static final int DEFAULT_DELAY = 1;
    private static final Map<UUID, ZUser> USER_MAP;
    private final Map<Integer, Long> lastClicked;
    private final List<EventService<?>> eventServices;
    private final UUID uuid;
    private final GameProfile gameProfile;
    private final Object playerConnection;
    private boolean hasPath;
    private long lastInteract;
    
    public ZUser(final UUID uuid) {
        this.hasPath = false;
        this.lastInteract = 0L;
        this.uuid = uuid;
        this.lastClicked = new HashMap<Integer, Long>();
        this.eventServices = new ArrayList<EventService<?>>();
        try {
            final Object playerHandle = CacheRegistry.GET_HANDLE_PLAYER_METHOD.load().invoke(this.toPlayer(), new Object[0]);
            this.gameProfile = (GameProfile)CacheRegistry.GET_PROFILE_METHOD.load().invoke(playerHandle, new Object[0]);
            final Field field = CacheRegistry.CHANNEL_FIELD.load();
            final Field field2 = CacheRegistry.NETWORK_MANAGER_FIELD.load();
            final Object value = CacheRegistry.PLAYER_CONNECTION_FIELD.load().get(playerHandle);
            this.playerConnection = value;
            final Channel channel = (Channel)field.get(field2.get(value));
            if (channel.pipeline().names().contains("npc_interact")) {
                channel.pipeline().remove("npc_interact");
            }
            channel.pipeline().addAfter("decoder", "npc_interact", (ChannelHandler)new ZNPCSocketDecoder());
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            throw new IllegalStateException("can't create player " + uuid.toString(), e.getCause());
        }
    }
    
    public UUID getUUID() {
        return this.uuid;
    }
    
    public GameProfile getGameProfile() {
        return this.gameProfile;
    }
    
    public Object getPlayerConnection() {
        return this.playerConnection;
    }
    
    public boolean isHasPath() {
        return this.hasPath;
    }
    
    public List<EventService<?>> getEventServices() {
        return this.eventServices;
    }
    
    public void setHasPath(final boolean hasPath) {
        this.hasPath = hasPath;
    }
    
    public Player toPlayer() {
        return Bukkit.getPlayer(this.uuid);
    }
    
    public static ZUser find(final UUID uuid) {
        return ZUser.USER_MAP.computeIfAbsent(uuid, ZUser::new);
    }
    
    public static ZUser find(final Player player) {
        return find(player.getUniqueId());
    }
    
    public static void unregister(final Player player) {
        final ZUser zUser = ZUser.USER_MAP.get(player.getUniqueId());
        if (zUser == null) {
            throw new IllegalStateException("can't find user " + player.getUniqueId());
        }
        ZUser.USER_MAP.remove(player.getUniqueId());
        NPC.all().stream().filter(npc -> npc.getViewers().contains(zUser)).forEach(npc -> npc.delete(zUser));
    }
    
    static {
        USER_MAP = new HashMap<UUID, ZUser>();
    }
    
    class ZNPCSocketDecoder extends MessageToMessageDecoder<Object>
    {
        protected void decode(final ChannelHandlerContext channelHandlerContext, final Object packet, final List<Object> out) throws Exception {
            out.add(packet);
            if (packet.getClass() == CacheRegistry.PACKET_PLAY_IN_USE_ENTITY_CLASS) {
                final long lastInteractNanos = System.nanoTime() - ZUser.this.lastInteract;
                if (ZUser.this.lastInteract != 0L && lastInteractNanos < 1000000000L) {
                    return;
                }
                final int entityId = CacheRegistry.PACKET_IN_USE_ENTITY_ID_FIELD.load().getInt(packet);
                final NPC npc = NPC.all().stream().filter(npc1 -> npc1.getEntityID() == entityId).findFirst().orElse(null);
                if (npc == null) {
                    return;
                }
                final ClickType clickName = ClickType.forName(npc.getPackets().getProxyInstance().getClickType(packet).toString());
                ZUser.this.lastInteract = System.nanoTime();
                ServersNPC.SCHEDULER.scheduleSyncDelayedTask(() -> {
                    Bukkit.getServer().getPluginManager().callEvent((Event)new NPCInteractEvent(ZUser.this.toPlayer(), clickName, npc));
                    final List<NPCAction> actions = npc.getNpcPojo().getClickActions();
                    if (actions != null && !actions.isEmpty()) {
                        actions.iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final NPCAction npcAction = iterator.next();
                            if (npcAction.getClickType() != ClickType.DEFAULT && clickName != npcAction.getClickType()) {
                                continue;
                            }
                            else {
                                if (npcAction.getDelay() > 0) {
                                    final int actionId = npc.getNpcPojo().getClickActions().indexOf(npcAction);
                                    if (ZUser.this.lastClicked.containsKey(actionId)) {
                                        final long lastClickNanos = System.nanoTime() - ZUser.this.lastClicked.get(actionId);
                                        if (lastClickNanos < npcAction.getFixedDelay()) {
                                            continue;
                                        }
                                    }
                                    ZUser.this.lastClicked.put(actionId, System.nanoTime());
                                }
                                npcAction.run(ZUser.this, npcAction.getAction());
                            }
                        }
                    }
                }, 1);
            }
        }
    }
}
