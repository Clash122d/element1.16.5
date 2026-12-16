// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.session.request;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.util.Collection;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.LocalSession;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.World;
import java.util.Map;

public final class Request
{
    private static final ThreadLocal<Request> threadLocal;
    private static final Map<Thread, Request> requests;
    @Nullable
    private World world;
    @Nullable
    private LocalSession session;
    @Nullable
    private EditSession editSession;
    private boolean valid;
    @Nullable
    private Actor actor;
    @Nullable
    private Extent extent;
    
    private Request() {
        Request.requests.put(Thread.currentThread(), this);
    }
    
    public static Collection<Request> getAll() {
        return Request.requests.values();
    }
    
    @Nullable
    public World getWorld() {
        return this.world;
    }
    
    public void setWorld(@Nullable final World world) {
        this.world = world;
    }
    
    public void setExtent(@Nullable final Extent extent) {
        this.extent = extent;
    }
    
    @Nullable
    public Extent getExtent() {
        if (this.extent != null) {
            return this.extent;
        }
        if (this.editSession != null) {
            return this.editSession;
        }
        if (this.world != null) {
            return this.world;
        }
        return null;
    }
    
    @Nullable
    public Actor getActor() {
        return this.actor;
    }
    
    public void setActor(@Nullable final Actor actor) {
        this.actor = actor;
    }
    
    @Nullable
    public LocalSession getSession() {
        return this.session;
    }
    
    public void setSession(@Nullable final LocalSession session) {
        this.session = session;
    }
    
    @Nullable
    public EditSession getEditSession() {
        return this.editSession;
    }
    
    public void setEditSession(@Nullable final EditSession editSession) {
        this.editSession = editSession;
    }
    
    public static Request request() {
        return Request.threadLocal.get();
    }
    
    public static void reset() {
        request().invalidate();
        Request.threadLocal.remove();
        Request.requests.remove(Thread.currentThread());
    }
    
    public boolean isValid() {
        return this.valid;
    }
    
    private void invalidate() {
        this.valid = false;
    }
    
    static {
        threadLocal = ThreadLocal.withInitial((Supplier<? extends Request>)Request::new);
        requests = new ConcurrentHashMap<Thread, Request>();
    }
}
