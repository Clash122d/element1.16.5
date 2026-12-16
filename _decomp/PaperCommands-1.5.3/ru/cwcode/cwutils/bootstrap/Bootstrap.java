// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.bootstrap;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.CompletableFuture;
import org.bukkit.plugin.java.JavaPlugin;

public class Bootstrap extends JavaPlugin
{
    CompletableFuture<Void> loadTask;
    
    public void onLoad() {
        this.loadTask = this.asyncTask();
    }
    
    public void onEnable() {
        try {
            if (this.loadTask != null) {
                this.loadTask.get();
            }
            this.loadTask = null;
        }
        catch (final InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
        this.onPostEnable();
    }
    
    public void onPostEnable() {
    }
    
    protected CompletableFuture<Void> asyncTask() {
        return null;
    }
}
