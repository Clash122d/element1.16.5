// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.input;

import com.sk89q.worldedit.IncompleteRegionException;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.extension.platform.Locatable;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.LocalSession;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.Extent;

public class ParserContext
{
    @Nullable
    private Extent extent;
    @Nullable
    private LocalSession session;
    @Nullable
    private World world;
    @Nullable
    private Actor actor;
    private boolean restricted;
    private boolean tryLegacy;
    private boolean preferringWildcard;
    private InjectedValueAccess injected;
    private int minY;
    private int maxY;
    
    public ParserContext() {
        this.restricted = true;
        this.tryLegacy = true;
        this.minY = Integer.MIN_VALUE;
        this.maxY = Integer.MAX_VALUE;
    }
    
    public ParserContext(final ParserContext other) {
        this.restricted = true;
        this.tryLegacy = true;
        this.minY = Integer.MIN_VALUE;
        this.maxY = Integer.MAX_VALUE;
        this.setExtent(other.getExtent());
        this.setSession(other.getSession());
        this.setWorld(other.getWorld());
        this.setActor(other.getActor());
        this.setRestricted(other.isRestricted());
        this.setPreferringWildcard(other.isPreferringWildcard());
        this.setTryLegacy(other.isTryingLegacy());
    }
    
    @Nullable
    public Extent getExtent() {
        return this.extent;
    }
    
    public void setExtent(@Nullable final Extent extent) {
        this.extent = extent;
    }
    
    @Nullable
    public LocalSession getSession() {
        return this.session;
    }
    
    public void setSession(@Nullable final LocalSession session) {
        this.session = session;
    }
    
    @Nullable
    public World getWorld() {
        return this.world;
    }
    
    public void setWorld(@Nullable final World world) {
        this.world = world;
        if (this.extent == null) {
            this.setExtent(world);
        }
    }
    
    @Nullable
    public Actor getActor() {
        return this.actor;
    }
    
    public void setActor(@Nullable final Actor actor) {
        this.actor = actor;
    }
    
    public Extent requireExtent() throws InputParseException {
        final Extent extent = this.getExtent();
        if (extent == null) {
            throw new InputParseException(Caption.of("worldedit.error.missing-extent", new Object[0]));
        }
        return extent;
    }
    
    public LocalSession requireSession() throws InputParseException {
        final LocalSession session = this.getSession();
        if (session == null) {
            throw new InputParseException(Caption.of("worldedit.error.missing-session", new Object[0]));
        }
        return session;
    }
    
    public World requireWorld() throws InputParseException {
        final World world = this.getWorld();
        if (world == null) {
            throw new InputParseException(Caption.of("worldedit.error.missing-world", new Object[0]));
        }
        return world;
    }
    
    public Actor requireActor() throws InputParseException {
        final Actor actor = this.getActor();
        if (actor == null) {
            throw new InputParseException(Caption.of("worldedit.error.missing-actor", new Object[0]));
        }
        return actor;
    }
    
    public boolean isRestricted() {
        return this.restricted;
    }
    
    public void setRestricted(final boolean restricted) {
        this.restricted = restricted;
    }
    
    public boolean isPreferringWildcard() {
        return this.preferringWildcard;
    }
    
    public void setPreferringWildcard(final boolean preferringWildcard) {
        this.preferringWildcard = preferringWildcard;
    }
    
    public void setTryLegacy(final boolean tryLegacy) {
        this.tryLegacy = tryLegacy;
    }
    
    public boolean isTryingLegacy() {
        return this.tryLegacy;
    }
    
    public void setInjected(final InjectedValueAccess injected) {
        this.injected = injected;
    }
    
    public InjectedValueAccess getInjected() {
        return this.injected;
    }
    
    public int getMinY() {
        if (this.minY != Integer.MIN_VALUE) {
            return this.minY;
        }
        Extent extent = null;
        if (this.actor instanceof final Locatable locatable) {
            extent = locatable.getExtent();
        }
        else if (this.world != null) {
            extent = this.world;
        }
        else if (this.extent != null) {
            extent = this.extent;
        }
        if (extent != null) {
            this.minY = extent.getMinY();
            this.maxY = extent.getMaxY();
        }
        else {
            this.minY = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMinY();
            this.maxY = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMaxY();
        }
        return this.minY;
    }
    
    public int getMaxY() {
        if (this.maxY != Integer.MAX_VALUE) {
            return this.maxY;
        }
        Extent extent = null;
        if (this.actor instanceof final Locatable locatable) {
            extent = locatable.getExtent();
        }
        else if (this.world != null) {
            extent = this.world;
        }
        else if (this.extent != null) {
            extent = this.extent;
        }
        if (extent != null) {
            this.minY = extent.getMinY();
            this.maxY = extent.getMaxY();
        }
        else {
            this.minY = 0;
            this.maxY = 255;
        }
        return this.maxY;
    }
    
    public Region getSelection() {
        if (this.session != null) {
            try {
                return this.session.getSelection();
            }
            catch (final IncompleteRegionException ex) {}
        }
        if (this.actor != null) {
            try {
                return this.actor.getSession().getSelection();
            }
            catch (final IncompleteRegionException ex2) {}
        }
        return null;
    }
}
