// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.speech;

import org.bukkit.entity.Entity;

public interface Talkable extends Comparable<Object>
{
    Entity getEntity();
    
    String getName();
    
    void talkNear(final SpeechContext p0, final String p1);
    
    void talkTo(final SpeechContext p0, final String p1);
}
