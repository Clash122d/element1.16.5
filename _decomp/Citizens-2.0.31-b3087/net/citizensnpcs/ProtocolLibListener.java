// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs;

import org.bukkit.entity.Entity;
import net.citizensnpcs.npc.ai.NPCHolder;
import com.comphenix.protocol.reflect.FieldAccessException;
import com.comphenix.protocol.reflect.StructureModifier;
import java.util.Set;
import com.comphenix.protocol.wrappers.EnumWrappers;
import net.citizensnpcs.trait.RotationTrait;
import com.comphenix.protocol.wrappers.WrappedSignedProperty;
import com.mojang.authlib.properties.Property;
import java.util.Collection;
import com.mojang.authlib.GameProfile;
import com.google.common.collect.Iterables;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import com.comphenix.protocol.wrappers.WrappedGameProfile;
import net.citizensnpcs.trait.MirrorTrait;
import net.citizensnpcs.api.CitizensAPI;
import com.comphenix.protocol.wrappers.PlayerInfoData;
import net.citizensnpcs.util.NMS;
import com.comphenix.protocol.events.PacketListener;
import java.util.Iterator;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.wrappers.WrappedDataValue;
import java.util.Optional;
import net.citizensnpcs.api.util.Messaging;
import com.comphenix.protocol.wrappers.WrappedWatchableObject;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.function.Function;
import net.citizensnpcs.api.npc.NPC;
import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;

public class ProtocolLibListener
{
    private final Class<?> flagsClass;
    private final ProtocolManager manager;
    private final Citizens plugin;
    private static boolean LOGGED_ERROR;
    
    public ProtocolLibListener(final Citizens plugin) {
        this.plugin = plugin;
        this.manager = ProtocolLibrary.getProtocolManager();
        this.flagsClass = MinecraftReflection.getMinecraftClass("RelativeMovement", new String[] { "world.entity.RelativeMovement", "EnumPlayerTeleportFlags", "PacketPlayOutPosition$EnumPlayerTeleportFlags", "network.protocol.game.PacketPlayOutPosition$EnumPlayerTeleportFlags" });
        this.manager.addPacketListener((PacketListener)new PacketAdapter(plugin, ListenerPriority.HIGHEST, new PacketType[] { PacketType.Play.Server.ENTITY_METADATA }) {
            public void onPacketSending(final PacketEvent event) {
                final NPC npc = ProtocolLibListener.this.getNPCFromPacket(event);
                if (npc == null || !npc.data().has(NPC.Metadata.HOLOGRAM_LINE_SUPPLIER)) {
                    return;
                }
                final Function<Player, String> hvs = npc.data().get(NPC.Metadata.HOLOGRAM_LINE_SUPPLIER);
                final int version = ProtocolLibListener.this.manager.getProtocolVersion(event.getPlayer());
                final PacketContainer packet = event.getPacket();
                if (version < 761) {
                    final List<WrappedWatchableObject> wwo = (List<WrappedWatchableObject>)packet.getWatchableCollectionModifier().readSafely(0);
                    if (wwo == null) {
                        return;
                    }
                    boolean delta = false;
                    final String text = hvs.apply(event.getPlayer());
                    for (final WrappedWatchableObject wo : wwo) {
                        if (wo.getIndex() != 2) {
                            continue;
                        }
                        if (version <= 340) {
                            wo.setValue((Object)text);
                        }
                        else {
                            wo.setValue((Object)Optional.of(Messaging.minecraftComponentFromRawMessage(text)));
                        }
                        delta = true;
                        break;
                    }
                    if (delta) {
                        packet.getWatchableCollectionModifier().write(0, (Object)wwo);
                    }
                }
                else {
                    final List<WrappedDataValue> wdvs = (List<WrappedDataValue>)packet.getDataValueCollectionModifier().readSafely(0);
                    if (wdvs == null) {
                        return;
                    }
                    final boolean delta = false;
                    final String text = hvs.apply(event.getPlayer());
                    for (final WrappedDataValue wdv : wdvs) {
                        if (wdv.getIndex() != 2) {
                            continue;
                        }
                        wdv.setValue((Object)Optional.of(Messaging.minecraftComponentFromRawMessage(text)));
                        break;
                    }
                    if (delta) {
                        packet.getDataValueCollectionModifier().write(0, (Object)wdvs);
                    }
                }
            }
        });
        this.manager.addPacketListener((PacketListener)new PacketAdapter(plugin, ListenerPriority.HIGHEST, new PacketType[] { PacketType.Play.Server.PLAYER_INFO }) {
            public void onPacketSending(final PacketEvent event) {
                final int version = ProtocolLibListener.this.manager.getProtocolVersion(event.getPlayer());
                if (version >= 761) {
                    NMS.onPlayerInfoAdd(event.getPlayer(), event.getPacket().getHandle());
                    return;
                }
                final List<PlayerInfoData> list = (List<PlayerInfoData>)event.getPacket().getPlayerInfoDataLists().readSafely(0);
                if (list == null) {
                    return;
                }
                boolean changed = false;
                for (int i = 0; i < list.size(); ++i) {
                    final PlayerInfoData info = list.get(i);
                    if (info != null) {
                        final NPC npc = CitizensAPI.getNPCRegistry().getByUniqueIdGlobal(info.getProfile().getUUID());
                        if (npc != null) {
                            if (npc.isSpawned()) {
                                final MirrorTrait trait = npc.getTraitNullable(MirrorTrait.class);
                                if (trait != null) {
                                    if (trait.isMirroring(event.getPlayer())) {
                                        final GameProfile profile = NMS.getProfile(event.getPlayer());
                                        if (trait.mirrorName()) {
                                            list.set(i, new PlayerInfoData(WrappedGameProfile.fromPlayer(event.getPlayer()).withId(info.getProfile().getId()), info.getLatency(), info.getGameMode(), WrappedChatComponent.fromText(event.getPlayer().getDisplayName())));
                                        }
                                        else {
                                            final Collection<Property> textures = profile.getProperties().get((Object)"textures");
                                            if (textures != null) {
                                                if (textures.size() != 0) {
                                                    info.getProfile().getProperties().clear();
                                                    for (final String key : profile.getProperties().keySet()) {
                                                        info.getProfile().getProperties().putAll((Object)key, Iterables.transform((Iterable)profile.getProperties().get((Object)key), skin -> new WrappedSignedProperty(skin.getName(), skin.getValue(), skin.getSignature())));
                                                    }
                                                    changed = true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (changed) {
                    event.getPacket().getPlayerInfoDataLists().write(0, (Object)list);
                }
            }
        });
        this.manager.addPacketListener((PacketListener)new PacketAdapter(plugin, ListenerPriority.MONITOR, new PacketType[] { PacketType.Play.Server.ENTITY_HEAD_ROTATION, PacketType.Play.Server.ENTITY_LOOK }) {
            public void onPacketSending(final PacketEvent event) {
                final NPC npc = ProtocolLibListener.this.getNPCFromPacket(event);
                if (npc == null) {
                    return;
                }
                final RotationTrait trait = npc.getTraitNullable(RotationTrait.class);
                if (trait == null) {
                    return;
                }
                final RotationTrait.PacketRotationSession session = trait.getPacketSession(event.getPlayer());
                if (session == null || !session.isActive()) {
                    return;
                }
                final PacketContainer packet = event.getPacket();
                final PacketType type = event.getPacketType();
                if (type == PacketType.Play.Server.ENTITY_HEAD_ROTATION) {
                    packet.getBytes().write(0, (Object)degToByte(session.getHeadYaw()));
                }
                else if (type == PacketType.Play.Server.ENTITY_LOOK) {
                    packet.getBytes().write(0, (Object)degToByte(session.getBodyYaw()));
                    packet.getBytes().write(1, (Object)degToByte(session.getPitch()));
                }
                else if (type == PacketType.Play.Server.ENTITY_MOVE_LOOK || type == PacketType.Play.Server.REL_ENTITY_MOVE_LOOK) {
                    packet.getBytes().write(0, (Object)degToByte(session.getBodyYaw()));
                    packet.getBytes().write(1, (Object)degToByte(session.getPitch()));
                }
                else if (type == PacketType.Play.Server.POSITION) {
                    final StructureModifier<Set<PlayerTeleportFlag>> flagsModifier = (StructureModifier<Set<PlayerTeleportFlag>>)packet.getSets(EnumWrappers.getGenericConverter(ProtocolLibListener.this.flagsClass, (Class)PlayerTeleportFlag.class));
                    final Set<PlayerTeleportFlag> rel = (Set<PlayerTeleportFlag>)flagsModifier.read(0);
                    rel.remove(PlayerTeleportFlag.ZYAW);
                    rel.remove(PlayerTeleportFlag.ZPITCH);
                    flagsModifier.write(0, (Object)rel);
                    packet.getFloat().write(0, (Object)session.getBodyYaw());
                    packet.getFloat().write(1, (Object)session.getPitch());
                }
                session.onPacketOverwritten();
            }
        });
    }
    
    private NPC getNPCFromPacket(final PacketEvent event) {
        final PacketContainer packet = event.getPacket();
        Entity entity = null;
        try {
            final Integer id = (Integer)packet.getIntegers().readSafely(0);
            if (id == null) {
                return null;
            }
            entity = this.manager.getEntityFromID(event.getPlayer().getWorld(), (int)id);
        }
        catch (final FieldAccessException | IllegalArgumentException ex) {
            if (!ProtocolLibListener.LOGGED_ERROR) {
                Messaging.severe("Error retrieving entity from ID: ProtocolLib error? Suppressing further exceptions unless debugging.");
                ex.printStackTrace();
                ProtocolLibListener.LOGGED_ERROR = true;
            }
            else if (Messaging.isDebugging()) {
                ex.printStackTrace();
            }
            return null;
        }
        return (entity instanceof NPCHolder) ? ((NPCHolder)entity).getNPC() : null;
    }
    
    private static byte degToByte(final float in) {
        return (byte)(in * 256.0f / 360.0f);
    }
    
    static {
        ProtocolLibListener.LOGGED_ERROR = false;
    }
    
    public enum PlayerTeleportFlag
    {
        X, 
        Y, 
        Z, 
        ZPITCH, 
        ZYAW;
    }
}
