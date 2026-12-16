// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.scripting;

import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.WorldEdit;

public abstract class CraftScriptEnvironment
{
    protected WorldEdit controller;
    protected Player player;
    protected LocalConfiguration config;
    protected LocalSession session;
    protected Platform server;
    
    public CraftScriptEnvironment(final WorldEdit controller, final Platform server, final LocalConfiguration config, final LocalSession session, final Player player) {
        this.controller = controller;
        this.player = player;
        this.config = config;
        this.server = server;
        this.session = session;
    }
}
