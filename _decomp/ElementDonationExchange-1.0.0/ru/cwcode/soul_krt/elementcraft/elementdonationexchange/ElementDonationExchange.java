// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange;

import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.command.coin.executor.CoinTakeCommand;
import ru.cwcode.commands.arguments.basic.IntegerArg;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.command.coin.executor.CoinGiveCommand;
import ru.cwcode.commands.paperplatform.argument.PlayerArg;
import ru.cwcode.commands.Argument;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.command.coin.executor.CoinInfoCommand;
import ru.cwcode.commands.ArgumentSet;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.Command;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.command.exchange.executor.DonationExchangeCommand;
import net.luckperms.api.LuckPerms;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.refreshmenu.RefreshMenu;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import ru.cwcode.tkach.locale.paper.modern.MiniLocaleNew;
import ru.cwcode.tkach.minedi.extension.paper.PaperPlatform;

public final class ElementDonationExchange extends PaperPlatform
{
    public void onLoad() {
        MiniLocale.setInstance((MiniLocale)new MiniLocaleNew());
        super.onLoad();
    }
    
    public void onEnable() {
        this.diApplication.register((Object)RefreshMenu.getManager((JavaPlugin)this));
        this.diApplication.register((Object)Bukkit.getServicesManager().getRegistration((Class)Economy.class).getProvider(), (Class)Economy.class);
        this.diApplication.register((Object)Bukkit.getServicesManager().getRegistration((Class)LuckPerms.class).getProvider(), (Class)LuckPerms.class);
        super.onEnable();
        new Command("elementdonationexchange", "$elementdonationexchange.use", (AbstractExecutor)new DonationExchangeCommand()).subCommands(new Command[] { new Command("admin", "$elementdonationexchange.admin").subCommands(new Command[] { this.paperReload(), new Command("coin").subCommands(new Command[] { new Command("info").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new CoinInfoCommand(), new Argument[] { (Argument)new PlayerArg() }) }), new Command("give").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new CoinGiveCommand(), new Argument[] { (Argument)new PlayerArg(), (Argument)new IntegerArg("\u043a\u043e\u043b-\u0432\u043e").setMin(1) }) }), new Command("take").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new CoinTakeCommand(), new Argument[] { (Argument)new PlayerArg(), (Argument)new IntegerArg("\u043a\u043e\u043b-\u0432\u043e").setMin(1) }) }) }) }) }).register();
    }
    
    public void onDisable() {
        super.onDisable();
    }
}
