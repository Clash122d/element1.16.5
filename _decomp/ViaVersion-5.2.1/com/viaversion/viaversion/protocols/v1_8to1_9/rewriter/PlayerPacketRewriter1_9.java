// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_8to1_9.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.MovementTracker;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.protocols.v1_8to1_9.provider.MainHandProvider;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.provider.CompressionProvider;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.ClientWorld1_9;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.protocols.v1_8to1_9.provider.CommandBlockProvider;
import com.viaversion.viaversion.api.minecraft.GameMode;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_9;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.EntityTracker1_9;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_8;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;

public class PlayerPacketRewriter1_9
{
    public static void register(final Protocol1_8To1_9 protocol) {
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.CHAT, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING, Protocol1_8To1_9.STRING_TO_JSON);
                this.map((Type<Object>)Types.BYTE);
                this.handler(wrapper -> {
                    final JsonObject obj = wrapper.get((Type<JsonObject>)Types.COMPONENT, 0);
                    if (obj.get("translate") != null && obj.get("translate").getAsString().equals("gameMode.changed")) {
                        final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                        final String gameMode = tracker.getGameMode().text();
                        final JsonObject gameModeObject = new JsonObject();
                        gameModeObject.addProperty("text", gameMode);
                        gameModeObject.addProperty("color", "gray");
                        gameModeObject.addProperty("italic", true);
                        final JsonArray array = new JsonArray();
                        array.add(gameModeObject);
                        obj.add("with", array);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.TAB_LIST, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING, Protocol1_8To1_9.STRING_TO_JSON);
                this.map(Types.STRING, Protocol1_8To1_9.STRING_TO_JSON);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.DISCONNECT, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING, Protocol1_8To1_9.STRING_TO_JSON);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.SET_TITLES, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int action = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (action == 0 || action == 1) {
                        Protocol1_8To1_9.STRING_TO_JSON.write(wrapper, wrapper.read(Types.STRING));
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.PLAYER_POSITION, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.BYTE);
                this.create(Types.VAR_INT, 0);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.SET_PLAYER_TEAM, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map((Type<Object>)Types.BYTE);
                this.handler(wrapper -> {
                    final byte mode = wrapper.get((Type<Byte>)Types.BYTE, 0);
                    if (mode == 0 || mode == 2) {
                        wrapper.passthrough(Types.STRING);
                        wrapper.passthrough(Types.STRING);
                        wrapper.passthrough(Types.STRING);
                        wrapper.passthrough((Type<Object>)Types.BYTE);
                        wrapper.passthrough(Types.STRING);
                        wrapper.write(Types.STRING, Via.getConfig().isPreventCollision() ? "never" : "");
                        wrapper.passthrough((Type<Object>)Types.BYTE);
                    }
                    if (mode == 0 || mode == 3 || mode == 4) {
                        final String[] players = wrapper.passthrough(Types.STRING_ARRAY);
                        final EntityTracker1_9 entityTracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                        final String myName = wrapper.user().getProtocolInfo().getUsername();
                        final String teamName = wrapper.get(Types.STRING, 0);
                        final String[] array;
                        int i = 0;
                        for (int length = array.length; i < length; ++i) {
                            final String player = array[i];
                            if (entityTracker.isAutoTeam() && player.equalsIgnoreCase(myName)) {
                                if (mode == 4) {
                                    wrapper.send(Protocol1_8To1_9.class);
                                    wrapper.cancel();
                                    entityTracker.sendTeamPacket(true, true);
                                    entityTracker.setCurrentTeam("viaversion");
                                }
                                else {
                                    entityTracker.sendTeamPacket(false, true);
                                    entityTracker.setCurrentTeam(teamName);
                                }
                            }
                        }
                    }
                    if (mode == 1) {
                        final EntityTracker1_9 entityTracker2 = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                        final String teamName2 = wrapper.get(Types.STRING, 0);
                        if (entityTracker2.isAutoTeam() && teamName2.equals(entityTracker2.getCurrentTeam())) {
                            wrapper.send(Protocol1_8To1_9.class);
                            wrapper.cancel();
                            entityTracker2.sendTeamPacket(true, true);
                            entityTracker2.setCurrentTeam("viaversion");
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final int entityId = wrapper.get((Type<Integer>)Types.INT, 0);
                    final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    tracker.addEntity(entityId, EntityTypes1_9.EntityType.PLAYER);
                    tracker.setClientEntityId(entityId);
                    return;
                });
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.STRING);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(wrapper -> {
                    final EntityTracker1_9 tracker2 = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    final short gamemodeId = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                    final short gamemodeId2 = (short)(gamemodeId & 0xFFFFFFF7);
                    tracker2.setGameMode(GameMode.getById(gamemodeId2));
                    return;
                });
                this.handler(wrapper -> {
                    final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_8To1_9.class);
                    final int dimensionId = wrapper.get((Type<Byte>)Types.BYTE, 0);
                    clientWorld.setEnvironment(dimensionId);
                    return;
                });
                this.handler(wrapper -> {
                    final CommandBlockProvider provider = Via.getManager().getProviders().get(CommandBlockProvider.class);
                    provider.sendPermission(wrapper.user());
                    return;
                });
                this.handler(wrapper -> {
                    final EntityTracker1_9 entityTracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    if (Via.getConfig().isAutoTeam()) {
                        entityTracker.setAutoTeam(true);
                        wrapper.send(Protocol1_8To1_9.class);
                        wrapper.cancel();
                        entityTracker.sendTeamPacket(true, true);
                        entityTracker.setCurrentTeam("viaversion");
                    }
                    else {
                        entityTracker.setAutoTeam(false);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.PLAYER_INFO, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int action = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    for (int count = wrapper.get((Type<Integer>)Types.VAR_INT, 1), i = 0; i < count; ++i) {
                        wrapper.passthrough(Types.UUID);
                        if (action == 0) {
                            wrapper.passthrough(Types.STRING);
                            for (int properties = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < properties; ++j) {
                                wrapper.passthrough(Types.STRING);
                                wrapper.passthrough(Types.STRING);
                                wrapper.passthrough(Types.OPTIONAL_STRING);
                            }
                            wrapper.passthrough((Type<Object>)Types.VAR_INT);
                            wrapper.passthrough((Type<Object>)Types.VAR_INT);
                            final String displayName = wrapper.read(Types.OPTIONAL_STRING);
                            wrapper.write(Types.OPTIONAL_COMPONENT, (displayName != null) ? Protocol1_8To1_9.STRING_TO_JSON.transform(wrapper, displayName) : null);
                        }
                        else if (action == 1 || action == 2) {
                            wrapper.passthrough((Type<Object>)Types.VAR_INT);
                        }
                        else if (action == 3) {
                            final String displayName2 = wrapper.read(Types.OPTIONAL_STRING);
                            wrapper.write(Types.OPTIONAL_COMPONENT, (displayName2 != null) ? Protocol1_8To1_9.STRING_TO_JSON.transform(wrapper, displayName2) : null);
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.CUSTOM_PAYLOAD, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handlerSoftFail(wrapper -> {
                    final Object val$protocol = protocol;
                    final String name = wrapper.get(Types.STRING, 0);
                    if (name.equals("MC|BOpen")) {
                        wrapper.write(Types.VAR_INT, 0);
                    }
                    else if (name.equals("MC|TrList")) {
                        protocol.getItemRewriter().handleTradeList(wrapper);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.RESPAWN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    final CommandBlockProvider provider = Via.getManager().getProviders().get(CommandBlockProvider.class);
                    provider.sendPermission(wrapper.user());
                    final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    final int gamemode = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                    tracker.setGameMode(GameMode.getById(gamemode));
                    final ClientWorld1_9 clientWorld = wrapper.user().getClientWorld(Protocol1_8To1_9.class);
                    final int dimensionId = wrapper.get((Type<Integer>)Types.INT, 0);
                    if (clientWorld.setEnvironment(dimensionId)) {
                        tracker.clearEntities();
                        clientWorld.getLoadedChunks().clear();
                        provider.unloadChunks(wrapper.user());
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.GAME_EVENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.FLOAT);
                this.handler(wrapper -> {
                    final short reason = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                    if (reason == 3) {
                        final int gamemode = wrapper.get((Type<Float>)Types.FLOAT, 0).intValue();
                        final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                        tracker.setGameMode(GameMode.getById(gamemode));
                    }
                    else if (reason == 4) {
                        wrapper.set(Types.FLOAT, 0, 1.0f);
                    }
                });
            }
        });
        ((Protocol<ClientboundPackets1_8, ClientboundPackets1_9, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.SET_COMPRESSION, null, wrapper -> {
            wrapper.cancel();
            final CompressionProvider provider = Via.getManager().getProviders().get(CompressionProvider.class);
            provider.handlePlayCompression(wrapper.user(), wrapper.read((Type<Integer>)Types.VAR_INT));
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.COMMAND_SUGGESTION, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.read(Types.BOOLEAN);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.CLIENT_INFORMATION, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map((Type<Object>)Types.BYTE);
                this.map(Types.VAR_INT, Types.BYTE);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.handler(wrapper -> {
                    final int hand = wrapper.read((Type<Integer>)Types.VAR_INT);
                    if (Via.getConfig().isLeftHandedHandling() && hand == 0) {
                        wrapper.set(Types.UNSIGNED_BYTE, 0, (short)(wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0) | 0x80));
                    }
                    wrapper.sendToServer(Protocol1_8To1_9.class);
                    wrapper.cancel();
                    Via.getManager().getProviders().get(MainHandProvider.class).setMainHand(wrapper.user(), hand);
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.SWING, new PacketHandlers() {
            public void register() {
                this.read(Types.VAR_INT);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).cancelServerbound(ServerboundPackets1_9.ACCEPT_TELEPORTATION);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).cancelServerbound(ServerboundPackets1_9.MOVE_VEHICLE);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).cancelServerbound(ServerboundPackets1_9.PADDLE_BOAT);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.CUSTOM_PAYLOAD, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    final String name = wrapper.get(Types.STRING, 0);
                    if (name.equals("MC|BSign")) {
                        final Item item = wrapper.passthrough(Types.ITEM1_8);
                        if (item != null) {
                            item.setIdentifier(387);
                            final CompoundTag tag = item.tag();
                            final ListTag<StringTag> pages = tag.getListTag("pages", StringTag.class);
                            if (pages == null) {
                                return;
                            }
                            else {
                                for (int i = 0; i < pages.size(); ++i) {
                                    final StringTag pageTag = pages.get(i);
                                    final String value = pageTag.getValue();
                                    pageTag.setValue(ComponentUtil.plainToJson(value).toString());
                                }
                            }
                        }
                    }
                    if (name.equals("MC|AutoCmd")) {
                        wrapper.set(Types.STRING, 0, "MC|AdvCdm");
                        wrapper.write(Types.BYTE, (Byte)0);
                        wrapper.passthrough((Type<Object>)Types.INT);
                        wrapper.passthrough((Type<Object>)Types.INT);
                        wrapper.passthrough((Type<Object>)Types.INT);
                        wrapper.passthrough(Types.STRING);
                        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                        wrapper.clearInputBuffer();
                    }
                    if (name.equals("MC|AdvCmd")) {
                        wrapper.set(Types.STRING, 0, "MC|AdvCdm");
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.CLIENT_COMMAND, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int action = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (action == 2) {
                        final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                        if (tracker.isBlocking()) {
                            if (!Via.getConfig().isShowShieldWhenSwordInHand()) {
                                tracker.setSecondHand(null);
                            }
                            tracker.setBlocking(false);
                        }
                    }
                });
            }
        });
        final PacketHandler onGroundHandler = wrapper -> {
            final MovementTracker tracker = wrapper.user().get(MovementTracker.class);
            tracker.incrementIdlePacket();
            tracker.setGround(wrapper.get((Type<Boolean>)Types.BOOLEAN, 0));
            return;
        };
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.MOVE_PLAYER_POS, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(onGroundHandler);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.MOVE_PLAYER_POS_ROT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(onGroundHandler);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.MOVE_PLAYER_ROT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(onGroundHandler);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.MOVE_PLAYER_STATUS_ONLY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(onGroundHandler);
            }
        });
    }
}
