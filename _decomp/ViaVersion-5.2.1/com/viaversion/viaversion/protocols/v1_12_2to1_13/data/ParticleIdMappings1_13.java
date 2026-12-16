// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.data;

import java.util.ArrayList;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.rewriter.WorldPacketRewriter1_13;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.Via;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import java.util.concurrent.ThreadLocalRandom;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import java.util.Arrays;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.viaversion.viaversion.api.minecraft.Particle;
import java.util.List;

public class ParticleIdMappings1_13
{
    private static final List<NewParticle> particles;
    
    public static Particle rewriteParticle(final int particleId, final Integer[] data) {
        if (particleId >= ParticleIdMappings1_13.particles.size()) {
            Protocol1_12_2To1_13.LOGGER.severe("Failed to transform particles with id " + particleId + " and data " + Arrays.toString(data));
            return null;
        }
        final NewParticle rewrite = ParticleIdMappings1_13.particles.get(particleId);
        return rewrite.handle(new Particle(rewrite.id()), data);
    }
    
    private static void add(final int newId) {
        ParticleIdMappings1_13.particles.add(new NewParticle(newId, null));
    }
    
    private static void add(final int newId, final ParticleDataHandler dataHandler) {
        ParticleIdMappings1_13.particles.add(new NewParticle(newId, dataHandler));
    }
    
    private static ParticleDataHandler reddustHandler() {
        return (particle, data) -> {
            particle.add(Types.FLOAT, randomBool() ? 1.0f : 0.0f);
            particle.add(Types.FLOAT, 0.0f);
            particle.add(Types.FLOAT, randomBool() ? 1.0f : 0.0f);
            particle.add(Types.FLOAT, 1.0f);
            return particle;
        };
    }
    
    private static boolean randomBool() {
        return ThreadLocalRandom.current().nextBoolean();
    }
    
    private static ParticleDataHandler iconcrackHandler() {
        return (particle, data) -> {
            DataItem item;
            if (data.length == 1) {
                item = new DataItem(data[0], (byte)1, (short)0, null);
            }
            else if (data.length == 2) {
                item = new DataItem(data[0], (byte)1, data[1].shortValue(), null);
            }
            else {
                return particle;
            }
            Via.getManager().getProtocolManager().getProtocol(Protocol1_12_2To1_13.class).getItemRewriter().handleItemToClient(null, item);
            particle.add(Types.ITEM1_13, item);
            return particle;
        };
    }
    
    private static ParticleDataHandler blockHandler() {
        return (particle, data) -> {
            final int value = data[0];
            final int combined = (value & 0xFFF) << 4 | (value >> 12 & 0xF);
            final int newId = WorldPacketRewriter1_13.toNewId(combined);
            particle.add(Types.VAR_INT, newId);
            return particle;
        };
    }
    
    static {
        particles = new ArrayList<NewParticle>();
        add(34);
        add(19);
        add(18);
        add(21);
        add(4);
        add(43);
        add(22);
        add(42);
        add(32);
        add(6);
        add(14);
        add(37);
        add(30);
        add(12);
        add(26);
        add(17);
        add(0);
        add(44);
        add(10);
        add(9);
        add(1);
        add(24);
        add(32);
        add(33);
        add(35);
        add(15);
        add(23);
        add(31);
        add(-1);
        add(5);
        add(11, reddustHandler());
        add(29);
        add(34);
        add(28);
        add(25);
        add(2);
        add(27, iconcrackHandler());
        add(3, blockHandler());
        add(3, blockHandler());
        add(36);
        add(-1);
        add(13);
        add(8);
        add(16);
        add(7);
        add(40);
        add(20, blockHandler());
        add(41);
        add(38);
    }
    
    record NewParticle(int id, ParticleDataHandler handler) {
        public Particle handle(final Particle particle, final Integer[] data) {
            if (this.handler != null) {
                return this.handler.handler(particle, data);
            }
            return particle;
        }
    }
    
    @FunctionalInterface
    interface ParticleDataHandler
    {
        Particle handler(final Particle p0, final Integer[] p1);
    }
}
