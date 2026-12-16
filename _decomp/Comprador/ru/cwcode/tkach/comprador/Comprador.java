// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador;

import ru.cwcode.tkach.comprador.commands.executor.RefreshHotProducts;
import ru.cwcode.tkach.comprador.commands.executor.UpdateHotProducts;
import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.tkach.comprador.commands.argument.CategoryArg;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.Argument;
import ru.cwcode.tkach.comprador.commands.executor.BuyerOpen;
import ru.cwcode.commands.ArgumentSet;
import ru.cwcode.commands.Command;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.refreshmenu.RefreshMenu;
import ru.cwcode.tkach.comprador.db.DatabaseConnection;
import ru.cwcode.tkach.minedi.extension.paper.PaperPlatform;

public final class Comprador extends PaperPlatform
{
    public void onEnable() {
        this.diApplication.register((Object)new DatabaseConnection(this.getDataFolder().toPath().resolve("database.properties")));
        this.diApplication.register((Object)RefreshMenu.getManager((JavaPlugin)this));
        this.diApplication.register((Object)Bukkit.getServicesManager().getRegistration((Class)Economy.class).getProvider(), (Class)Economy.class);
        super.onEnable();
        new Command("buyer").aliases(new String[] { "seller" }).subCommands(new Command[] { this.paperReload() }).arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new BuyerOpen(false), new Argument[0]).blockForNonPlayers(), new ArgumentSet((AbstractExecutor)new BuyerOpen(true), new Argument[] { new CategoryArg() }).blockForNonPlayers(), new ArgumentSet((AbstractExecutor)new BuyerOpen(true), new ExactStringArg("hot"), new Argument[0]).blockForNonPlayers(), new ArgumentSet((AbstractExecutor)new UpdateHotProducts(), new ExactStringArg("updateHotProducts"), new Argument[0]).blockForNonPlayers(), new ArgumentSet((AbstractExecutor)new RefreshHotProducts(), new ExactStringArg("refreshHotProducts"), new Argument[0]).blockForNonPlayers() }).register();
    }
}
