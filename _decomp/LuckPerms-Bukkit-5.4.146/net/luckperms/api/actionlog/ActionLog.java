// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.actionlog;

import java.util.UUID;
import java.util.SortedSet;

@Deprecated
public interface ActionLog
{
    SortedSet<Action> getContent();
    
    SortedSet<Action> getContent(final UUID p0);
    
    SortedSet<Action> getUserHistory(final UUID p0);
    
    SortedSet<Action> getGroupHistory(final String p0);
    
    SortedSet<Action> getTrackHistory(final String p0);
}
