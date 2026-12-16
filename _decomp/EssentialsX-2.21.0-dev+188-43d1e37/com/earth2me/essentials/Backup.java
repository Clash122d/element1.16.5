// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.io.IOException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.logging.Level;
import org.bukkit.command.CommandSender;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import net.ess3.api.IEssentials;
import org.bukkit.Server;

public class Backup implements Runnable
{
    private final transient Server server;
    private final transient IEssentials ess;
    private final AtomicBoolean pendingShutdown;
    private transient boolean running;
    private transient int taskId;
    private transient boolean active;
    private transient CompletableFuture<Object> taskLock;
    
    public Backup(final IEssentials ess) {
        this.pendingShutdown = new AtomicBoolean(false);
        this.running = false;
        this.taskId = -1;
        this.active = false;
        this.taskLock = null;
        this.ess = ess;
        this.server = ess.getServer();
        if (!ess.getOnlinePlayers().isEmpty() || ess.getSettings().isAlwaysRunBackup()) {
            ess.runTaskAsynchronously(this::startTask);
        }
    }
    
    public void onPlayerJoin() {
        this.startTask();
    }
    
    public synchronized void stopTask() {
        this.running = false;
        if (this.taskId != -1) {
            this.server.getScheduler().cancelTask(this.taskId);
        }
        this.taskId = -1;
    }
    
    private synchronized void startTask() {
        if (!this.running) {
            final long interval = this.ess.getSettings().getBackupInterval() * 1200L;
            if (interval < 1200L) {
                return;
            }
            this.taskId = this.ess.scheduleSyncRepeatingTask(this, interval, interval);
            this.running = true;
        }
    }
    
    public CompletableFuture<Object> getTaskLock() {
        return this.taskLock;
    }
    
    public void setPendingShutdown(final boolean shutdown) {
        this.pendingShutdown.set(shutdown);
    }
    
    @Override
    public void run() {
        if (this.active) {
            return;
        }
        final String command = this.ess.getSettings().getBackupCommand();
        if (command == null || "".equals(command)) {
            return;
        }
        this.active = true;
        this.taskLock = new CompletableFuture<Object>();
        if ("save-all".equalsIgnoreCase(command)) {
            final CommandSender cs = (CommandSender)this.server.getConsoleSender();
            this.server.dispatchCommand(cs, "save-all");
            this.active = false;
            this.taskLock.complete(new Object());
            return;
        }
        this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("backupStarted", new Object[0])));
        final CommandSender cs = (CommandSender)this.server.getConsoleSender();
        this.server.dispatchCommand(cs, "save-all");
        this.server.dispatchCommand(cs, "save-off");
        class BackupEnableSaveTask implements Runnable
        {
            @Override
            public void run() {
                Backup.this.server.dispatchCommand(cs, "save-on");
                if (!Backup.this.ess.getSettings().isAlwaysRunBackup() && Backup.this.ess.getOnlinePlayers().isEmpty()) {
                    Backup.this.stopTask();
                }
                Backup.this.active = false;
                Backup.this.taskLock.complete(new Object());
                Backup.this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("backupFinished", new Object[0])));
            }
        }
        this.ess.runTaskAsynchronously(() -> {
            try {
                final ProcessBuilder childBuilder = new ProcessBuilder(command.split(" "));
                childBuilder.redirectErrorStream(true);
                childBuilder.directory(this.ess.getDataFolder().getParentFile().getParentFile());
                final Process child = childBuilder.start();
                this.ess.runTaskAsynchronously(() -> {
                    try {
                        new BufferedReader(new InputStreamReader(child.getInputStream()));
                        final BufferedReader bufferedReader;
                        try (final BufferedReader reader = bufferedReader) {
                            String line;
                            do {
                                line = reader.readLine();
                                if (line != null) {
                                    this.ess.getLogger().log(Level.INFO, line);
                                }
                            } while (line != null);
                        }
                    }
                    catch (final IOException ex2) {
                        this.ess.getLogger().log(Level.SEVERE, "An error occurred while reading backup child process", ex2);
                    }
                    return;
                });
                child.waitFor();
            }
            catch (final InterruptedException | IOException ex) {
                this.ess.getLogger().log(Level.SEVERE, "An error occurred while building the backup child process", ex);
            }
            finally {
                if (!this.pendingShutdown.get()) {
                    this.ess.scheduleSyncDelayedTask(new BackupEnableSaveTask());
                }
            }
        });
    }
}
