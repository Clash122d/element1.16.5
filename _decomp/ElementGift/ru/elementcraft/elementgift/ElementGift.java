// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift;

import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitPlayerArgument;
import org.bukkit.entity.Player;
import ru.elementcraft.elementgift.commands.ElementGiftCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementgift.config.ConfigurationWrapper;
import ru.elementcraft.elementgift.managers.GiftManager;
import ru.elementcraft.elementgift.managers.MenuManager;
import ru.elementcraft.elementgift.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementGift extends JavaPlugin
{
    private static ElementGift instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private MenuManager menuManager;
    private GiftManager giftManager;
    
    public void onEnable() {
        ElementGift.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        (this.menuManager = new MenuManager(this, this.configurationProvider)).load();
        this.giftManager = new GiftManager(this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementGiftCommand(this.configurationProvider, this.menuManager) }).argument((Class)Player.class, (OneArgument)new BukkitPlayerArgument(this.getServer(), (Object)((Configuration)this.configurationProvider.get()).getMessages().getPlayerNotFound())).resultHandler((Class)ComponentLike.class, (sender, invocation, value) -> sender.sendMessage(value)).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public MenuManager getMenuManager() {
        return this.menuManager;
    }
    
    @Generated
    public GiftManager getGiftManager() {
        return this.giftManager;
    }
    
    @Generated
    public static ElementGift getInstance() {
        return ElementGift.instance;
    }
}
