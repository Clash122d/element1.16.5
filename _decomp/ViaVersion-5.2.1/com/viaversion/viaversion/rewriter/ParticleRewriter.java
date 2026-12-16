// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.data.ParticleMappings;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class ParticleRewriter<C extends ClientboundPacketType> implements com.viaversion.viaversion.api.rewriter.ParticleRewriter
{
    protected final Protocol<C, ?, ?, ?> protocol;
    private final Type<Particle> particleType;
    private final Type<Particle> mappedParticleType;
    
    public ParticleRewriter(final Protocol<C, ?, ?, ?> protocol) {
        this(protocol, null);
    }
    
    public ParticleRewriter(final Protocol<C, ?, ?, ?> protocol, final Type<Particle> particleType) {
        this.protocol = protocol;
        this.particleType = particleType;
        this.mappedParticleType = particleType;
    }
    
    public ParticleRewriter(final Protocol<C, ?, ?, ?> protocol, final Type<Particle> particleType, final Type<Particle> mappedParticleType) {
        this.protocol = protocol;
        this.particleType = particleType;
        this.mappedParticleType = mappedParticleType;
    }
    
    public void registerLevelParticles1_13(final C packetType, final Type<?> coordType) {
        this.protocol.registerClientbound(packetType, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map(coordType);
                this.map(coordType);
                this.map(coordType);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.INT);
                this.handler(ParticleRewriter.this.levelParticlesHandler1_13(Types.INT));
            }
        });
    }
    
    public void registerLevelParticles1_19(final C packetType) {
        this.protocol.registerClientbound(packetType, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.INT);
                this.handler(ParticleRewriter.this.levelParticlesHandler1_13(Types.VAR_INT));
            }
        });
    }
    
    public PacketHandler levelParticlesHandler1_13(final Type<Integer> idType) {
        return wrapper -> {
            final int id = wrapper.get((Type<Integer>)idType, 0);
            if (id != -1) {
                final ParticleMappings mappings = this.protocol.getMappingData().getParticleMappings();
                if (mappings.isBlockParticle(id)) {
                    final int data = wrapper.read((Type<Integer>)Types.VAR_INT);
                    wrapper.write(Types.VAR_INT, this.protocol.getMappingData().getNewBlockStateId(data));
                }
                else if (mappings.isItemParticle(id)) {
                    final ItemRewriter<?> itemRewriter = this.protocol.getItemRewriter();
                    final Item item = wrapper.read(itemRewriter.itemType());
                    wrapper.write(itemRewriter.mappedItemType(), itemRewriter.handleItemToClient(wrapper.user(), item));
                }
                final int mappedId = this.protocol.getMappingData().getNewParticleId(id);
                if (mappedId != id) {
                    wrapper.set(idType, 0, mappedId);
                }
            }
        };
    }
    
    public void registerLevelParticles1_20_5(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.INT);
            final Particle particle = wrapper.passthroughAndMap(this.particleType, this.mappedParticleType);
            this.rewriteParticle(wrapper.user(), particle);
        });
    }
    
    public void registerLevelParticles1_21_4(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.INT);
            final Particle particle = wrapper.passthroughAndMap(this.particleType, this.mappedParticleType);
            this.rewriteParticle(wrapper.user(), particle);
        });
    }
    
    public void registerExplode1_20_5(final C packetType) {
        final SoundRewriter<C> soundRewriter = new SoundRewriter<C>(this.protocol);
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            for (int blocks = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < blocks; ++i) {
                wrapper.passthrough((Type<Object>)Types.BYTE);
                wrapper.passthrough((Type<Object>)Types.BYTE);
                wrapper.passthrough((Type<Object>)Types.BYTE);
            }
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            final Particle smallExplosionParticle = wrapper.passthroughAndMap(this.particleType, this.mappedParticleType);
            final Particle largeExplosionParticle = wrapper.passthroughAndMap(this.particleType, this.mappedParticleType);
            this.rewriteParticle(wrapper.user(), smallExplosionParticle);
            this.rewriteParticle(wrapper.user(), largeExplosionParticle);
            soundRewriter.soundHolderHandler().handle(wrapper);
        });
    }
    
    public void registerExplode1_21_2(final C packetType) {
        final SoundRewriter<C> soundRewriter = new SoundRewriter<C>(this.protocol);
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                wrapper.passthrough((Type<Object>)Types.DOUBLE);
                wrapper.passthrough((Type<Object>)Types.DOUBLE);
                wrapper.passthrough((Type<Object>)Types.DOUBLE);
            }
            final Particle explosionParticle = wrapper.read(this.particleType);
            wrapper.write(this.mappedParticleType, explosionParticle);
            this.rewriteParticle(wrapper.user(), explosionParticle);
            soundRewriter.soundHolderHandler().handle(wrapper);
        });
    }
    
    @Override
    public void rewriteParticle(final UserConnection connection, final Particle particle) {
        final ParticleMappings mappings = this.protocol.getMappingData().getParticleMappings();
        final ItemRewriter<?> itemRewriter = this.protocol.getItemRewriter();
        final int id = particle.id();
        if (mappings.isBlockParticle(id)) {
            final Particle.ParticleData<Integer> data = particle.getArgument(0);
            data.setValue(this.protocol.getMappingData().getNewBlockStateId(data.getValue()));
        }
        else if (mappings.isItemParticle(id) && itemRewriter != null) {
            final Particle.ParticleData<Item> data2 = particle.getArgument(0);
            final Item item = itemRewriter.handleItemToClient(connection, data2.getValue());
            if (itemRewriter.mappedItemType() != null && itemRewriter.itemType() != itemRewriter.mappedItemType()) {
                particle.set(0, itemRewriter.mappedItemType(), item);
            }
            else {
                data2.setValue(item);
            }
        }
        particle.setId(this.protocol.getMappingData().getNewParticleId(id));
    }
}
