// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.rewriter;

import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.connection.UserConnection;

public interface ParticleRewriter
{
    void rewriteParticle(final UserConnection p0, final Particle p1);
}
