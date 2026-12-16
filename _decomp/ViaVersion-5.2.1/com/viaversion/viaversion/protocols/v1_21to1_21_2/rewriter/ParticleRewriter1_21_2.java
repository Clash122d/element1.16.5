// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21to1_21_2.rewriter;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.types.version.Types1_21_2;
import com.viaversion.viaversion.api.type.types.version.Types1_21;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundPacket1_21;
import com.viaversion.viaversion.rewriter.ParticleRewriter;

public final class ParticleRewriter1_21_2 extends ParticleRewriter<ClientboundPacket1_21>
{
    public ParticleRewriter1_21_2(final Protocol<ClientboundPacket1_21, ?, ?, ?> protocol) {
        super(protocol, Types1_21.PARTICLE, Types1_21_2.PARTICLE);
    }
    
    private void floatsToARGB(final Particle particle, final int fromIndex) {
        final Particle.ParticleData<Float> r = particle.removeArgument(fromIndex);
        final Particle.ParticleData<Float> g = particle.removeArgument(fromIndex);
        final Particle.ParticleData<Float> b = particle.removeArgument(fromIndex);
        final int rgb = 0xFF000000 | (int)(r.getValue() * 255.0f) << 16 | (int)(g.getValue() * 255.0f) << 8 | (int)(b.getValue() * 255.0f);
        particle.add(fromIndex, Types.INT, rgb);
    }
    
    @Override
    public void rewriteParticle(final UserConnection connection, final Particle particle) {
        super.rewriteParticle(connection, particle);
        final String identifier = this.protocol.getMappingData().getParticleMappings().mappedIdentifier(particle.id());
        if ("minecraft:dust_color_transition".equals(identifier)) {
            this.floatsToARGB(particle, 0);
            this.floatsToARGB(particle, 1);
        }
        else if ("minecraft:dust".equals(identifier)) {
            this.floatsToARGB(particle, 0);
        }
    }
}
