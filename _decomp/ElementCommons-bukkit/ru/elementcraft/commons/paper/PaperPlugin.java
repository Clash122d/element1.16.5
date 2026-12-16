// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper;

import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.universal.bootstrap.Bootstrap;
import kotlin.Metadata;
import org.bukkit.plugin.java.JavaPlugin;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001c
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010
                                                   \u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J
                                                   \u0010\u000f\u001a\u0004\u0018\u00010\u0005H$R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0084\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007"\u0004\b\b\u0010	¨\u0006\u0010""" }, d2 = { "Lru/elementcraft/commons/paper/PaperPlugin;", "Lorg/bukkit/plugin/java/JavaPlugin;", "<init>", "()V", "bootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "getBootstrap", "()Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "setBootstrap", "(Lru/elementcraft/commons/universal/bootstrap/Bootstrap;)V", "preLoad", "", "onLoad", "onEnable", "onDisable", "createBootstrap", "paper" })
public abstract class PaperPlugin extends JavaPlugin
{
    @Nullable
    private Bootstrap bootstrap;
    
    @Nullable
    protected final Bootstrap getBootstrap() {
        return this.bootstrap;
    }
    
    protected final void setBootstrap(@Nullable final Bootstrap <set-?>) {
        this.bootstrap = <set-?>;
    }
    
    public void preLoad() {
    }
    
    public void onLoad() {
        this.preLoad();
        this.bootstrap = this.createBootstrap();
    }
    
    public void onEnable() {
        final Bootstrap bootstrap = this.bootstrap;
        if (bootstrap != null) {
            bootstrap.enable();
        }
    }
    
    public void onDisable() {
        final Bootstrap bootstrap = this.bootstrap;
        if (bootstrap != null) {
            bootstrap.disable();
        }
    }
    
    @Nullable
    protected abstract Bootstrap createBootstrap();
}
