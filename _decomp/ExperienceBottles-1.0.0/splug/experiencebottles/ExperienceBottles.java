// 
// Decompiled by Procyon v0.6.0
// 

package splug.experiencebottles;

import splug.experiencebottles.listeners.PlayerInteractListener;
import splug.slib.commands.AbstractCommand;
import splug.experiencebottles.commands.experiencebottle.ExpBottle;
import splug.experiencebottles.general.ExpBottlesManager;
import splug.experiencebottles.config.Config;
import splug.slib.commands.CommandManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class ExperienceBottles extends JavaPlugin
{
    private final CommandManager<ExperienceBottles> cmdManager;
    private Config cfg;
    private final ExpBottlesManager manager;
    
    public ExperienceBottles() {
        this.cmdManager = new CommandManager<ExperienceBottles>();
        this.manager = new ExpBottlesManager();
    }
    
    public void onEnable() {
        this.cfg = new Config(this);
        this.cmdManager.register(new ExpBottle(this));
        new PlayerInteractListener(this).registerEvents();
    }
    
    public void onDisable() {
    }
    
    public CommandManager<ExperienceBottles> getCmdManager() {
        return this.cmdManager;
    }
    
    public Config getCfg() {
        return this.cfg;
    }
    
    public ExpBottlesManager getManager() {
        return this.manager;
    }
}
