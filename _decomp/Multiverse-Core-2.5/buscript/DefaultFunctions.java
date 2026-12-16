// 
// Decompiled by Procyon v0.6.0
// 

package buscript;

import buscript.util.TimeTools;
import java.io.File;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.mozilla.javascript.ScriptableObject;

class DefaultFunctions extends ScriptableObject
{
    private Buscript buscript;
    
    DefaultFunctions(final Buscript buscript) {
        this.buscript = buscript;
    }
    
    @Override
    public String getClassName() {
        return "Buscript";
    }
    
    public void broadcast(final String message) {
        this.buscript.getPlugin().getServer().broadcastMessage(this.buscript.stringReplace(message));
    }
    
    public void broadcastPerm(final String message, final String permission) {
        this.buscript.getPlugin().getServer().broadcast(this.buscript.stringReplace(message), permission);
    }
    
    public void command(final String command) {
        this.buscript.getPlugin().getServer().dispatchCommand((CommandSender)this.buscript.getPlugin().getServer().getConsoleSender(), this.buscript.stringReplace(command));
    }
    
    public void commandSpoof(final String name, final String command) {
        final Player player = this.buscript.getPlugin().getServer().getPlayerExact(this.buscript.stringReplace(name));
        if (player != null) {
            this.buscript.getPlugin().getServer().dispatchCommand((CommandSender)player, this.buscript.stringReplace(command));
        }
    }
    
    public void message(final String name, final String message) {
        final Player player = this.buscript.getPlugin().getServer().getPlayerExact(this.buscript.stringReplace(name));
        if (player != null) {
            player.sendMessage(this.buscript.stringReplace(message));
        }
    }
    
    public boolean hasPerm(final String name, final String permission) {
        final Player player = this.buscript.getPlugin().getServer().getPlayerExact(this.buscript.stringReplace(name));
        return player != null && player.hasPermission(permission);
    }
    
    public boolean hasPermOffline(final String world, final String player, final String permission) {
        if (this.buscript.getPermissions() != null) {
            return this.buscript.getPermissions().has(world, this.buscript.stringReplace(player), permission);
        }
        throw new IllegalStateException("Vault must be installed to use hasPermOffline(world, player, perm)!");
    }
    
    public void addPerm(final String world, final String player, final String permission) {
        if (this.buscript.getPermissions() != null) {
            this.buscript.getPermissions().playerAdd(world, this.buscript.stringReplace(player), permission);
            return;
        }
        throw new IllegalStateException("Vault must be installed to use addPerm(world, player, perm)!");
    }
    
    public void removePerm(final String world, final String player, final String permission) {
        if (this.buscript.getPermissions() != null) {
            this.buscript.getPermissions().playerRemove(world, this.buscript.stringReplace(player), permission);
            return;
        }
        throw new IllegalStateException("Vault must be installed to use removePerm(world, player, perm)!");
    }
    
    public boolean hasMoney(final String player, final Double money) {
        if (this.buscript.getEconomy() != null) {
            return this.buscript.getEconomy().has(this.buscript.stringReplace(player), (double)money);
        }
        throw new IllegalStateException("Vault must be installed to use hasMoney(player, money)!");
    }
    
    public boolean addMoney(final String player, final Double money) {
        if (this.buscript.getEconomy() != null) {
            return this.buscript.getEconomy().depositPlayer(this.buscript.stringReplace(player), (double)money).transactionSuccess();
        }
        throw new IllegalStateException("Vault must be installed to use addMoney(player, money)!");
    }
    
    public boolean removeMoney(final String player, final Double money) {
        if (this.buscript.getEconomy() != null) {
            return this.buscript.getEconomy().withdrawPlayer(this.buscript.stringReplace(player), (double)money).transactionSuccess();
        }
        throw new IllegalStateException("Vault must be installed to use removeMoney(player, money)!");
    }
    
    public boolean isOnline(final String name) {
        return this.buscript.getPlugin().getServer().getPlayerExact(this.buscript.stringReplace(name)) != null;
    }
    
    public void run(final String script) {
        this.buscript.executeScript(new File(this.buscript.getScriptFolder(), this.buscript.stringReplace(script)));
    }
    
    public void runTarget(final String script, final String target) {
        this.buscript.executeScript(new File(this.buscript.getScriptFolder(), this.buscript.stringReplace(script)), this.buscript.stringReplace(target));
    }
    
    public void runLater(final String script, final String delay) {
        final long d = TimeTools.fromShortForm(delay);
        this.buscript.scheduleScript(new File(this.buscript.getScriptFolder(), this.buscript.stringReplace(script)), d * 1000L);
    }
    
    public void runLaterTarget(final String script, final String delay, final String target) {
        final long d = TimeTools.fromShortForm(delay);
        this.buscript.scheduleScript(new File(this.buscript.getScriptFolder(), this.buscript.stringReplace(script)), this.buscript.stringReplace(target), d * 1000L);
    }
    
    public void clearScripts(final String target) {
        this.buscript.clearScheduledScripts(target);
    }
    
    public String stringReplace(final String string) {
        return this.buscript.stringReplace(string);
    }
    
    public void registerEvent(final String event, final String priority, final String script) {
        this.buscript.registerEventScript(event, priority, new File(this.buscript.getScriptFolder(), script));
    }
}
