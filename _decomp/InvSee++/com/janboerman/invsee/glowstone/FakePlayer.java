// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import net.glowstone.io.PlayerDataService;
import net.glowstone.entity.meta.profile.GlowPlayerProfile;
import net.glowstone.net.GlowSession;
import net.glowstone.entity.GlowPlayer;

class FakePlayer extends GlowPlayer
{
    FakePlayer(final GlowSession session, final GlowPlayerProfile profile, final PlayerDataService.PlayerReader reader) {
        super(session, profile, reader);
    }
}
