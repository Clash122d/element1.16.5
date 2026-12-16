// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21_2to1_21_4.rewriter;

import java.util.concurrent.ThreadLocalRandom;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.types.version.Types1_21_4;
import com.viaversion.viaversion.api.type.types.version.Types1_21_2;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPacket1_21_2;
import com.viaversion.viaversion.rewriter.ParticleRewriter;

public final class ParticleRewriter1_21_4 extends ParticleRewriter<ClientboundPacket1_21_2>
{
    public ParticleRewriter1_21_4(final Protocol<ClientboundPacket1_21_2, ?, ?, ?> protocol) {
        super(protocol, Types1_21_2.PARTICLE, Types1_21_4.PARTICLE);
    }
    
    @Override
    public void rewriteParticle(final UserConnection connection, final Particle particle) {
        super.rewriteParticle(connection, particle);
        final String identifier = this.protocol.getMappingData().getParticleMappings().mappedIdentifier(particle.id());
        if ("minecraft:trail".equals(identifier)) {
            particle.add(Types.VAR_INT, ThreadLocalRandom.current().nextInt(40) + 10);
        }
    }
}
