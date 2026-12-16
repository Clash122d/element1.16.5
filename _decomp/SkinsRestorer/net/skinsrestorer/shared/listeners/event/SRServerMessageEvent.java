// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.listeners.event;

import net.skinsrestorer.shared.subjects.SRPlayer;

public interface SRServerMessageEvent
{
    SRPlayer getPlayer();
    
    byte[] getData();
    
    String getChannel();
}
