// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.session.storage;

import java.io.IOException;
import com.sk89q.worldedit.LocalSession;
import java.util.UUID;

public interface SessionStore
{
    LocalSession load(final UUID id) throws IOException;
    
    void save(final UUID id, final LocalSession session) throws IOException;
}
