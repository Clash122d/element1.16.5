// 
// Decompiled by Procyon v0.6.0
// 

package wgextender;

import lombok.Generated;
import org.bukkit.Bukkit;
import java.util.logging.Level;
import com.sk89q.worldguard.protection.flags.Flag;
import wgextender.features.flags.FlagRegistration;
import wgextender.features.extendedwand.WEWandCommandWrapper;
import wgextender.features.claimcommand.WGRegionCommandWrapper;
import wgextender.features.regionprotect.ownormembased.ChorusFruitFlagHandler;
import wgextender.features.extendedwand.WEWandListener;
import wgextender.features.regionprotect.regionbased.Explode;
import wgextender.features.regionprotect.regionbased.BlockBurn;
import wgextender.features.regionprotect.regionbased.FireSpread;
import wgextender.features.regionprotect.regionbased.LiquidFlow;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import wgextender.features.regionprotect.ownormembased.RestrictCommands;
import org.bukkit.command.CommandExecutor;
import wgextender.commands.Commands;
import wgextender.features.flags.OldPVPNoBowFlag;
import wgextender.features.flags.OldPVPNoShieldBlockFlag;
import wgextender.features.flags.OldPVPAttackSpeedFlag;
import wgextender.features.flags.ChorusFruitUseFlag;
import wgextender.features.custom.OldPVPFlagsHandler;
import wgextender.features.regionprotect.ownormembased.PvPHandlingListener;
import org.bukkit.plugin.java.JavaPlugin;

public class WGExtender extends JavaPlugin
{
    private static WGExtender instance;
    private PvPHandlingListener pvplistener;
    private OldPVPFlagsHandler oldpvphandler;
    
    public WGExtender() {
        WGExtender.instance = this;
    }
    
    public void onEnable() {
        VaultIntegration.getInstance().hook();
        ChorusFruitUseFlag.assignInstance();
        OldPVPAttackSpeedFlag.assignInstance();
        OldPVPNoShieldBlockFlag.assignInstance();
        OldPVPNoBowFlag.assignInstance();
        final Config config = new Config(this);
        config.loadConfig();
        this.getCommand("wgex").setExecutor((CommandExecutor)new Commands(config));
        this.getServer().getPluginManager().registerEvents((Listener)new RestrictCommands(config), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new LiquidFlow(config), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new FireSpread(config), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new BlockBurn(config), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new Explode(config), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new WEWandListener(), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new ChorusFruitFlagHandler(), (Plugin)this);
        try {
            WGRegionCommandWrapper.inject(config);
            WEWandCommandWrapper.inject(config);
            FlagRegistration.registerFlag((Flag<?>)ChorusFruitUseFlag.getInstance());
            FlagRegistration.registerFlag((Flag<?>)OldPVPAttackSpeedFlag.getInstance());
            FlagRegistration.registerFlag((Flag<?>)OldPVPNoShieldBlockFlag.getInstance());
            FlagRegistration.registerFlag((Flag<?>)OldPVPNoBowFlag.getInstance());
            (this.pvplistener = new PvPHandlingListener(config)).inject();
            (this.oldpvphandler = new OldPVPFlagsHandler()).start();
        }
        catch (final Throwable t) {
            this.getLogger().log(Level.SEVERE, "Unable to inject, shutting down", t);
            t.printStackTrace();
            Bukkit.shutdown();
        }
    }
    
    public void onDisable() {
        try {
            WEWandCommandWrapper.uninject();
            WGRegionCommandWrapper.uninject();
            this.pvplistener.uninject();
            this.oldpvphandler.stop();
        }
        catch (final Throwable t) {
            this.getLogger().log(Level.SEVERE, "Unable to uninject, shutting down", t);
            Bukkit.shutdown();
        }
    }
    
    @Generated
    public static WGExtender getInstance() {
        return WGExtender.instance;
    }
}
