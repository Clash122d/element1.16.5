// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.template;

import com.viaversion.viaversion.api.data.MappingDataBase;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypeMap;
import com.viaversion.viaversion.api.protocol.packet.State;
import java.util.Map;
import com.viaversion.viaversion.api.protocol.packet.provider.SimplePacketTypesProvider;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundConfigurationPackets1_20_5;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.packet.ServerboundPackets1_21_4;
import com.viaversion.viaversion.util.ProtocolUtil;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypesProvider;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_4;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.rewriter.AttributeRewriter;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundConfigurationPackets1_21;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPackets1_21_2;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.types.version.Types1_21_4;
import com.viaversion.viaversion.rewriter.ComponentRewriter;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.packet.ServerboundPacket1_21_4;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPacket1_21_2;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

final class Protocol1_99To_98 extends AbstractProtocol<ClientboundPacket1_21_2, ClientboundPacket1_21_2, ServerboundPacket1_21_4, ServerboundPacket1_21_4>
{
    public static final MappingData MAPPINGS;
    private final EntityPacketRewriter1_99 entityRewriter;
    private final BlockItemPacketRewriter1_99 itemRewriter;
    private final ParticleRewriter<ClientboundPacket1_21_2> particleRewriter;
    private final TagRewriter<ClientboundPacket1_21_2> tagRewriter;
    private final ComponentRewriter<ClientboundPacket1_21_2> componentRewriter;
    
    public Protocol1_99To_98() {
        super(ClientboundPacket1_21_2.class, ClientboundPacket1_21_2.class, ServerboundPacket1_21_4.class, ServerboundPacket1_21_4.class);
        this.entityRewriter = new EntityPacketRewriter1_99(this);
        this.itemRewriter = new BlockItemPacketRewriter1_99(this);
        this.particleRewriter = new ParticleRewriter<ClientboundPacket1_21_2>(this, Types1_21_4.PARTICLE);
        this.tagRewriter = new TagRewriter<ClientboundPacket1_21_2>(this);
        this.componentRewriter = new ComponentRewriter1_99(this);
    }
    
    @Override
    protected void registerPackets() {
        super.registerPackets();
        this.tagRewriter.registerGeneric(ClientboundPackets1_21_2.UPDATE_TAGS);
        this.tagRewriter.registerGeneric(ClientboundConfigurationPackets1_21.UPDATE_TAGS);
        this.componentRewriter.registerOpenScreen(ClientboundPackets1_21_2.OPEN_SCREEN);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_21_2.SET_ACTION_BAR_TEXT);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_21_2.SET_TITLE_TEXT);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_21_2.SET_SUBTITLE_TEXT);
        this.componentRewriter.registerBossEvent(ClientboundPackets1_21_2.BOSS_EVENT);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_21_2.DISCONNECT);
        this.componentRewriter.registerTabList(ClientboundPackets1_21_2.TAB_LIST);
        this.componentRewriter.registerPlayerCombatKill1_20(ClientboundPackets1_21_2.PLAYER_COMBAT_KILL);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_21_2.SYSTEM_CHAT);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_21_2.DISGUISED_CHAT);
        this.componentRewriter.registerPlayerInfoUpdate1_21_4(ClientboundPackets1_21_2.PLAYER_INFO_UPDATE);
        this.componentRewriter.registerPing();
        this.particleRewriter.registerLevelParticles1_20_5(ClientboundPackets1_21_2.LEVEL_PARTICLES);
        this.particleRewriter.registerExplode1_21_2(ClientboundPackets1_21_2.EXPLODE);
        final SoundRewriter<ClientboundPacket1_21_2> soundRewriter = new SoundRewriter<ClientboundPacket1_21_2>(this);
        soundRewriter.registerSound1_19_3(ClientboundPackets1_21_2.SOUND);
        soundRewriter.registerSound1_19_3(ClientboundPackets1_21_2.SOUND_ENTITY);
        new StatisticsRewriter<ClientboundPackets1_21_2>((Protocol<ClientboundPackets1_21_2, ?, ?, ?>)this).register(ClientboundPackets1_21_2.AWARD_STATS);
        new AttributeRewriter<ClientboundPackets1_21_2>((Protocol<ClientboundPackets1_21_2, ?, ?, ?>)this).register1_21(ClientboundPackets1_21_2.UPDATE_ATTRIBUTES);
    }
    
    @Override
    protected void onMappingDataLoaded() {
        super.onMappingDataLoaded();
    }
    
    @Override
    public void init(final UserConnection connection) {
        this.addEntityTracker(connection, new EntityTrackerBase(connection, EntityTypes1_21_4.PLAYER));
    }
    
    @Override
    public MappingData getMappingData() {
        return Protocol1_99To_98.MAPPINGS;
    }
    
    @Override
    public EntityPacketRewriter1_99 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public BlockItemPacketRewriter1_99 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter<ClientboundPacket1_21_2> getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPacket1_21_2> getTagRewriter() {
        return this.tagRewriter;
    }
    
    @Override
    public ComponentRewriter<ClientboundPacket1_21_2> getComponentRewriter() {
        return this.componentRewriter;
    }
    
    @Override
    protected PacketTypesProvider<ClientboundPacket1_21_2, ClientboundPacket1_21_2, ServerboundPacket1_21_4, ServerboundPacket1_21_4> createPacketTypesProvider() {
        return new SimplePacketTypesProvider<ClientboundPacket1_21_2, ClientboundPacket1_21_2, ServerboundPacket1_21_4, ServerboundPacket1_21_4>((Map<State, PacketTypeMap<ClientboundPacket1_21_2>>)ProtocolUtil.packetTypeMap(this.unmappedClientboundPacketType, ClientboundPackets1_21_2.class, ClientboundConfigurationPackets1_21.class), (Map<State, PacketTypeMap<ClientboundPacket1_21_2>>)ProtocolUtil.packetTypeMap(this.mappedClientboundPacketType, ClientboundPackets1_21_2.class, ClientboundConfigurationPackets1_21.class), (Map<State, PacketTypeMap<ServerboundPacket1_21_4>>)ProtocolUtil.packetTypeMap(this.mappedServerboundPacketType, ServerboundPackets1_21_4.class, ServerboundConfigurationPackets1_20_5.class), (Map<State, PacketTypeMap<ServerboundPacket1_21_4>>)ProtocolUtil.packetTypeMap((Class<SU>)this.unmappedServerboundPacketType, ServerboundPackets1_21_4.class, ServerboundConfigurationPackets1_20_5.class));
    }
    
    static {
        MAPPINGS = new MappingDataBase("1.98", "1.99");
    }
}
