// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.session.storage;

import java.io.IOException;
import com.sk89q.worldedit.LocalSession;
import java.util.UUID;

public class VoidStore implements SessionStore
{
    @Override
    public LocalSession load(final UUID id) throws IOException {
        return new LocalSession();
    }
    
    @Override
    public void save(final UUID id, final LocalSession session) throws IOException {
    }
}
