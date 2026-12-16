// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13;

import com.google.common.collect.Sets;
import java.util.HashMap;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.List;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.StatisticMappings1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.StatisticData;
import java.util.ArrayList;
import com.viaversion.viaversion.util.IdAndData;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.rewriter.ComponentRewriter;
import com.viaversion.viaversion.util.ChatColorUtil;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.PlayerLookTargetProvider;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.PaintingProvider;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.BlockEntityProvider;
import com.viaversion.viaversion.api.platform.providers.ViaProviders;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.storage.BlockStorage;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.storage.TabCompleteTracker;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_13;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.storage.BlockConnectionStorage;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.providers.BlockConnectionProvider;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.providers.PacketBlockConnectionProvider;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.type.types.version.Types1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.BlockIdData;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.ConnectionData;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import java.util.Iterator;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.RecipeData;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.rewriter.ComponentRewriter1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.rewriter.ItemPacketRewriter1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.rewriter.EntityPacketRewriter1_13;
import java.util.Set;
import java.util.Map;
import com.viaversion.viaversion.util.ProtocolLogger;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.MappingData1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ServerboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_12to1_12_1.packet.ServerboundPackets1_12_1;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_12to1_12_1.packet.ClientboundPackets1_12_1;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class Protocol1_12_2To1_13 extends AbstractProtocol<ClientboundPackets1_12_1, ClientboundPackets1_13, ServerboundPackets1_12_1, ServerboundPackets1_13>
{
    public static final MappingData1_13 MAPPINGS;
    public static final ProtocolLogger LOGGER;
    private static final Map<Character, Character> SCOREBOARD_TEAM_NAME_REWRITE;
    private static final Set<Character> FORMATTING_CODES;
    private final EntityPacketRewriter1_13 entityRewriter;
    private final ItemPacketRewriter1_13 itemRewriter;
    private final ComponentRewriter1_13<ClientboundPackets1_12_1> componentRewriter;
    public static final PacketHandler POS_TO_3_INT;
    public static final PacketHandler SEND_DECLARE_COMMANDS_AND_TAGS;
    
    public Protocol1_12_2To1_13() {
        super(ClientboundPackets1_12_1.class, ClientboundPackets1_13.class, ServerboundPackets1_12_1.class, ServerboundPackets1_13.class);
        this.entityRewriter = new EntityPacketRewriter1_13(this);
        this.itemRewriter = new ItemPacketRewriter1_13(this);
        this.componentRewriter = new ComponentRewriter1_13<ClientboundPackets1_12_1>(this);
    }
    
    @Override
    protected void registerPackets() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   com/viaversion/viaversion/api/protocol/AbstractProtocol.registerPackets:()V
        //     4: aload_0         /* this */
        //     5: invokestatic    com/viaversion/viaversion/protocols/v1_12_2to1_13/rewriter/WorldPacketRewriter1_13.register:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //     8: aload_0         /* this */
        //     9: getstatic       com/viaversion/viaversion/api/protocol/packet/State.LOGIN:Lcom/viaversion/viaversion/api/protocol/packet/State;
        //    12: getstatic       com/viaversion/viaversion/protocols/base/ClientboundLoginPackets.LOGIN_DISCONNECT:Lcom/viaversion/viaversion/protocols/base/ClientboundLoginPackets;
        //    15: aload_0         /* this */
        //    16: invokedynamic   BootstrapMethod #0, handle:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //    21: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/State;Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //    24: aload_0         /* this */
        //    25: getstatic       com/viaversion/viaversion/api/protocol/packet/State.STATUS:Lcom/viaversion/viaversion/api/protocol/packet/State;
        //    28: getstatic       com/viaversion/viaversion/protocols/base/ClientboundStatusPackets.STATUS_RESPONSE:Lcom/viaversion/viaversion/protocols/base/ClientboundStatusPackets;
        //    31: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$1;
        //    34: dup            
        //    35: aload_0         /* this */
        //    36: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$1.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //    39: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/State;Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //    42: aload_0         /* this */
        //    43: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.AWARD_STATS:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //    46: invokedynamic   BootstrapMethod #1, handle:()Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //    51: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //    54: aload_0         /* this */
        //    55: getfield        com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.componentRewriter:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/rewriter/ComponentRewriter1_13;
        //    58: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.BOSS_EVENT:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //    61: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/rewriter/ComponentRewriter1_13.registerBossEvent:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    64: aload_0         /* this */
        //    65: getfield        com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.componentRewriter:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/rewriter/ComponentRewriter1_13;
        //    68: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.CHAT:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //    71: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/rewriter/ComponentRewriter1_13.registerComponentPacket:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //    74: aload_0         /* this */
        //    75: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.COMMAND_SUGGESTIONS:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //    78: invokedynamic   BootstrapMethod #2, handle:()Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //    83: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //    86: aload_0         /* this */
        //    87: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.OPEN_SCREEN:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //    90: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$2;
        //    93: dup            
        //    94: aload_0         /* this */
        //    95: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$2.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //    98: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   101: aload_0         /* this */
        //   102: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.COOLDOWN:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   105: invokedynamic   BootstrapMethod #3, handle:()Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //   110: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   113: aload_0         /* this */
        //   114: getfield        com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.componentRewriter:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/rewriter/ComponentRewriter1_13;
        //   117: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.DISCONNECT:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   120: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/rewriter/ComponentRewriter1_13.registerComponentPacket:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //   123: aload_0         /* this */
        //   124: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.LEVEL_EVENT:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   127: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$3;
        //   130: dup            
        //   131: aload_0         /* this */
        //   132: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$3.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   135: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   138: aload_0         /* this */
        //   139: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.PLACE_GHOST_RECIPE:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   142: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$4;
        //   145: dup            
        //   146: aload_0         /* this */
        //   147: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$4.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   150: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   153: aload_0         /* this */
        //   154: getfield        com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.componentRewriter:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/rewriter/ComponentRewriter1_13;
        //   157: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.PLAYER_COMBAT:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   160: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/rewriter/ComponentRewriter1_13.registerPlayerCombat:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //   163: aload_0         /* this */
        //   164: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.MAP_ITEM_DATA:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   167: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$5;
        //   170: dup            
        //   171: aload_0         /* this */
        //   172: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$5.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   175: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   178: aload_0         /* this */
        //   179: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.RECIPE:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   182: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$6;
        //   185: dup            
        //   186: aload_0         /* this */
        //   187: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$6.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   190: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   193: aload_0         /* this */
        //   194: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.SET_OBJECTIVE:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   197: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$7;
        //   200: dup            
        //   201: aload_0         /* this */
        //   202: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$7.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   205: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   208: aload_0         /* this */
        //   209: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.SET_PLAYER_TEAM:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   212: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$8;
        //   215: dup            
        //   216: aload_0         /* this */
        //   217: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$8.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   220: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   223: aload_0         /* this */
        //   224: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.SET_SCORE:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   227: aload_0         /* this */
        //   228: invokedynamic   BootstrapMethod #4, handle:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //   233: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   236: aload_0         /* this */
        //   237: getfield        com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.componentRewriter:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/rewriter/ComponentRewriter1_13;
        //   240: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.SET_TITLES:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   243: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/rewriter/ComponentRewriter1_13.registerTitle:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //   246: new             Lcom/viaversion/viaversion/rewriter/SoundRewriter;
        //   249: dup            
        //   250: aload_0         /* this */
        //   251: invokespecial   com/viaversion/viaversion/rewriter/SoundRewriter.<init>:(Lcom/viaversion/viaversion/api/protocol/Protocol;)V
        //   254: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.SOUND:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   257: invokevirtual   com/viaversion/viaversion/rewriter/SoundRewriter.registerSound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;)V
        //   260: aload_0         /* this */
        //   261: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.TAB_LIST:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   264: aload_0         /* this */
        //   265: invokedynamic   BootstrapMethod #5, handle:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //   270: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   273: aload_0         /* this */
        //   274: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1.UPDATE_ADVANCEMENTS:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ClientboundPackets1_12_1;
        //   277: aload_0         /* this */
        //   278: invokedynamic   BootstrapMethod #6, handle:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //   283: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerClientbound:(Lcom/viaversion/viaversion/api/protocol/packet/ClientboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   286: aload_0         /* this */
        //   287: getstatic       com/viaversion/viaversion/api/protocol/packet/State.LOGIN:Lcom/viaversion/viaversion/api/protocol/packet/State;
        //   290: getstatic       com/viaversion/viaversion/protocols/base/ServerboundLoginPackets.CUSTOM_QUERY_ANSWER:Lcom/viaversion/viaversion/protocols/base/ServerboundLoginPackets;
        //   293: invokevirtual   com/viaversion/viaversion/protocols/base/ServerboundLoginPackets.getId:()I
        //   296: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.cancelServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/State;I)V
        //   299: aload_0         /* this */
        //   300: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.BLOCK_ENTITY_TAG_QUERY:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   303: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.cancelServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;)V
        //   306: aload_0         /* this */
        //   307: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.COMMAND_SUGGESTION:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   310: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$9;
        //   313: dup            
        //   314: aload_0         /* this */
        //   315: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$9.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   318: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   321: aload_0         /* this */
        //   322: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.EDIT_BOOK:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   325: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1.CUSTOM_PAYLOAD:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1;
        //   328: aload_0         /* this */
        //   329: invokedynamic   BootstrapMethod #7, handle:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //   334: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   337: aload_0         /* this */
        //   338: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.ENTITY_TAG_QUERY:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   341: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.cancelServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;)V
        //   344: aload_0         /* this */
        //   345: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.PICK_ITEM:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   348: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1.CUSTOM_PAYLOAD:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1;
        //   351: invokedynamic   BootstrapMethod #8, handle:()Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //   356: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   359: aload_0         /* this */
        //   360: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.PLACE_RECIPE:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   363: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$10;
        //   366: dup            
        //   367: aload_0         /* this */
        //   368: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$10.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   371: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   374: aload_0         /* this */
        //   375: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.RECIPE_BOOK_UPDATE:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   378: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$11;
        //   381: dup            
        //   382: aload_0         /* this */
        //   383: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$11.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   386: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   389: aload_0         /* this */
        //   390: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.RENAME_ITEM:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   393: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1.CUSTOM_PAYLOAD:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1;
        //   396: invokedynamic   BootstrapMethod #9, handle:()Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;
        //   401: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   404: aload_0         /* this */
        //   405: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.SELECT_TRADE:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   408: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1.CUSTOM_PAYLOAD:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1;
        //   411: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$12;
        //   414: dup            
        //   415: aload_0         /* this */
        //   416: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$12.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   419: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   422: aload_0         /* this */
        //   423: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.SET_BEACON:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   426: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1.CUSTOM_PAYLOAD:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1;
        //   429: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$13;
        //   432: dup            
        //   433: aload_0         /* this */
        //   434: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$13.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   437: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   440: aload_0         /* this */
        //   441: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.SET_COMMAND_BLOCK:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   444: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1.CUSTOM_PAYLOAD:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1;
        //   447: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$14;
        //   450: dup            
        //   451: aload_0         /* this */
        //   452: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$14.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   455: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   458: aload_0         /* this */
        //   459: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.SET_COMMAND_MINECART:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   462: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1.CUSTOM_PAYLOAD:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1;
        //   465: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$15;
        //   468: dup            
        //   469: aload_0         /* this */
        //   470: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$15.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   473: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   476: aload_0         /* this */
        //   477: getstatic       com/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13.SET_STRUCTURE_BLOCK:Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/packet/ServerboundPackets1_13;
        //   480: getstatic       com/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1.CUSTOM_PAYLOAD:Lcom/viaversion/viaversion/protocols/v1_12to1_12_1/packet/ServerboundPackets1_12_1;
        //   483: new             Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$16;
        //   486: dup            
        //   487: aload_0         /* this */
        //   488: invokespecial   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13$16.<init>:(Lcom/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13;)V
        //   491: invokevirtual   com/viaversion/viaversion/protocols/v1_12_2to1_13/Protocol1_12_2To1_13.registerServerbound:(Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/packet/ServerboundPacketType;Lcom/viaversion/viaversion/api/protocol/remapper/PacketHandler;)V
        //   494: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private void writeDeclareRecipes(final PacketWrapper recipesPacket) {
        recipesPacket.write(Types.VAR_INT, RecipeData.recipes.size());
        for (final Map.Entry<String, RecipeData.Recipe> entry : RecipeData.recipes.entrySet()) {
            final RecipeData.Recipe recipe = entry.getValue();
            recipesPacket.write(Types.STRING, entry.getKey());
            recipesPacket.write(Types.STRING, recipe.type());
            final String type = recipe.type();
            switch (type) {
                case "crafting_shapeless": {
                    recipesPacket.write(Types.STRING, recipe.group());
                    recipesPacket.write(Types.VAR_INT, recipe.ingredients().length);
                    for (final Item[] ingredient : recipe.ingredients()) {
                        final Item[] clone = new Item[ingredient.length];
                        for (int i = 0; i < ingredient.length; ++i) {
                            if (ingredient[i] != null) {
                                clone[i] = ingredient[i].copy();
                            }
                        }
                        recipesPacket.write(Types.ITEM1_13_ARRAY, clone);
                    }
                    recipesPacket.write(Types.ITEM1_13, recipe.result().copy());
                    continue;
                }
                case "crafting_shaped": {
                    recipesPacket.write(Types.VAR_INT, recipe.width());
                    recipesPacket.write(Types.VAR_INT, recipe.height());
                    recipesPacket.write(Types.STRING, recipe.group());
                    for (final Item[] ingredient : recipe.ingredients()) {
                        final Item[] clone = new Item[ingredient.length];
                        for (int i = 0; i < ingredient.length; ++i) {
                            if (ingredient[i] != null) {
                                clone[i] = ingredient[i].copy();
                            }
                        }
                        recipesPacket.write(Types.ITEM1_13_ARRAY, clone);
                    }
                    recipesPacket.write(Types.ITEM1_13, recipe.result().copy());
                    continue;
                }
                case "smelting": {
                    recipesPacket.write(Types.STRING, recipe.group());
                    final Item[] ingredient2 = new Item[recipe.ingredient().length];
                    for (int j = 0; j < ingredient2.length; ++j) {
                        if (recipe.ingredient()[j] != null) {
                            ingredient2[j] = recipe.ingredient()[j].copy();
                        }
                    }
                    recipesPacket.write(Types.ITEM1_13_ARRAY, ingredient2);
                    recipesPacket.write(Types.ITEM1_13, recipe.result().copy());
                    recipesPacket.write(Types.FLOAT, recipe.experience());
                    recipesPacket.write(Types.VAR_INT, recipe.cookingTime());
                    continue;
                }
            }
        }
    }
    
    @Override
    protected void onMappingDataLoaded() {
        ConnectionData.init();
        RecipeData.init();
        BlockIdData.init();
        Types1_13.PARTICLE.rawFiller().reader(3, ParticleType.Readers.BLOCK).reader(20, ParticleType.Readers.DUST).reader(11, ParticleType.Readers.DUST).reader(27, ParticleType.Readers.ITEM1_13);
        if (Via.getConfig().isServersideBlockConnections() && Via.getManager().getProviders().get(BlockConnectionProvider.class) instanceof PacketBlockConnectionProvider) {
            BlockConnectionStorage.init();
        }
        super.onMappingDataLoaded();
    }
    
    @Override
    public void init(final UserConnection userConnection) {
        userConnection.addEntityTracker(this.getClass(), new EntityTrackerBase(userConnection, EntityTypes1_13.EntityType.PLAYER));
        userConnection.addClientWorld(this.getClass(), new ClientWorld());
        userConnection.put(new TabCompleteTracker());
        userConnection.put(new BlockStorage());
        if (Via.getConfig().isServersideBlockConnections() && Via.getManager().getProviders().get(BlockConnectionProvider.class) instanceof PacketBlockConnectionProvider) {
            userConnection.put(new BlockConnectionStorage());
        }
    }
    
    @Override
    public void register(final ViaProviders providers) {
        providers.register(BlockEntityProvider.class, new BlockEntityProvider());
        providers.register(PaintingProvider.class, new PaintingProvider());
        providers.register(PlayerLookTargetProvider.class, new PlayerLookTargetProvider());
    }
    
    public char getLastColorChar(final String input) {
        final int length = input.length();
        for (int index = length - 1; index > -1; --index) {
            final char section = input.charAt(index);
            if (section == '§' && index < length - 1) {
                final char c = input.charAt(index + 1);
                if (ChatColorUtil.isColorCode(c) && !Protocol1_12_2To1_13.FORMATTING_CODES.contains(c)) {
                    return c;
                }
            }
        }
        return 'r';
    }
    
    protected String rewriteTeamMemberName(String name) {
        if (ChatColorUtil.stripColor(name).isEmpty()) {
            final StringBuilder newName = new StringBuilder();
            for (int i = 1; i < name.length(); i += 2) {
                final char colorChar = name.charAt(i);
                Character rewrite = Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.get(colorChar);
                if (rewrite == null) {
                    rewrite = colorChar;
                }
                newName.append('§').append(rewrite);
            }
            name = newName.toString();
        }
        return name;
    }
    
    @Override
    public MappingData1_13 getMappingData() {
        return Protocol1_12_2To1_13.MAPPINGS;
    }
    
    @Override
    public ProtocolLogger getLogger() {
        return Protocol1_12_2To1_13.LOGGER;
    }
    
    @Override
    public EntityPacketRewriter1_13 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public ItemPacketRewriter1_13 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ComponentRewriter1_13 getComponentRewriter() {
        return this.componentRewriter;
    }
    
    static {
        MAPPINGS = new MappingData1_13();
        LOGGER = new ProtocolLogger(Protocol1_12_2To1_13.class);
        SCOREBOARD_TEAM_NAME_REWRITE = new HashMap<Character, Character>();
        FORMATTING_CODES = Sets.newHashSet((Object[])new Character[] { 'k', 'l', 'm', 'n', 'o', 'r' });
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('0', 'g');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('1', 'h');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('2', 'i');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('3', 'j');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('4', 'p');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('5', 'q');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('6', 's');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('7', 't');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('8', 'u');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('9', 'v');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('a', 'w');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('b', 'x');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('c', 'y');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('d', 'z');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('e', '!');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('f', '?');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('k', '#');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('l', '(');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('m', ')');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('n', ':');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('o', ';');
        Protocol1_12_2To1_13.SCOREBOARD_TEAM_NAME_REWRITE.put('r', '/');
        POS_TO_3_INT = (wrapper -> {
            final BlockPosition position = wrapper.read(Types.BLOCK_POSITION1_8);
            wrapper.write(Types.INT, position.x());
            wrapper.write(Types.INT, position.y());
            wrapper.write(Types.INT, position.z());
            return;
        });
        SEND_DECLARE_COMMANDS_AND_TAGS = (w -> {
            w.create(ClientboundPackets1_13.COMMANDS, wrapper -> {
                wrapper.write(Types.VAR_INT, 2);
                wrapper.write(Types.BYTE, (Byte)0);
                wrapper.write(Types.VAR_INT_ARRAY_PRIMITIVE, new int[] { 1 });
                wrapper.write(Types.BYTE, (Byte)22);
                wrapper.write(Types.VAR_INT_ARRAY_PRIMITIVE, new int[0]);
                wrapper.write(Types.STRING, "args");
                wrapper.write(Types.STRING, "brigadier:string");
                wrapper.write(Types.VAR_INT, 2);
                wrapper.write(Types.STRING, "minecraft:ask_server");
                wrapper.write(Types.VAR_INT, 0);
                return;
            }).scheduleSend(Protocol1_12_2To1_13.class);
            final PacketWrapper tagsPacket = w.create(ClientboundPackets1_13.UPDATE_TAGS, wrapper -> {
                wrapper.write(Types.VAR_INT, Protocol1_12_2To1_13.MAPPINGS.getBlockTags().size());
                Protocol1_12_2To1_13.MAPPINGS.getBlockTags().entrySet().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Map.Entry<String, int[]> tag = iterator.next();
                    wrapper.write(Types.STRING, tag.getKey());
                    wrapper.write(Types.VAR_INT_ARRAY_PRIMITIVE, tag.getValue().clone());
                }
                wrapper.write(Types.VAR_INT, Protocol1_12_2To1_13.MAPPINGS.getItemTags().size());
                Protocol1_12_2To1_13.MAPPINGS.getItemTags().entrySet().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final Map.Entry<String, int[]> tag2 = iterator2.next();
                    wrapper.write(Types.STRING, tag2.getKey());
                    wrapper.write(Types.VAR_INT_ARRAY_PRIMITIVE, tag2.getValue().clone());
                }
                wrapper.write(Types.VAR_INT, Protocol1_12_2To1_13.MAPPINGS.getFluidTags().size());
                Protocol1_12_2To1_13.MAPPINGS.getFluidTags().entrySet().iterator();
                final Iterator iterator3;
                while (iterator3.hasNext()) {
                    final Map.Entry<String, int[]> tag3 = iterator3.next();
                    wrapper.write(Types.STRING, tag3.getKey());
                    wrapper.write(Types.VAR_INT_ARRAY_PRIMITIVE, tag3.getValue().clone());
                }
                return;
            });
            if (w.user().getProtocolInfo().protocolVersion().newerThanOrEqualTo(ProtocolVersion.v1_20_5)) {
                tagsPacket.send(Protocol1_12_2To1_13.class);
            }
            else {
                tagsPacket.scheduleSend(Protocol1_12_2To1_13.class);
            }
        });
    }
}
