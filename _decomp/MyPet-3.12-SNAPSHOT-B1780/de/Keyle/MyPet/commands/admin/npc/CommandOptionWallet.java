// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin.npc;

import java.util.ArrayList;
import java.util.Collections;
import net.citizensnpcs.api.npc.NPC;
import de.Keyle.MyPet.util.hooks.VaultHook;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.WalletType;
import de.Keyle.MyPet.util.hooks.citizens.WalletTrait;
import org.bukkit.ChatColor;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.command.CommandSender;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionWallet implements CommandOptionTabCompleter
{
    private static List<String> walletTypeList;
    
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (args.length >= 1) {
            final NPC selectedNPC = CitizensAPI.getDefaultNPCSelector().getSelected(sender);
            if (selectedNPC == null) {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] No NPC seleced!");
                return true;
            }
            if (!selectedNPC.hasTrait((Class)WalletTrait.class)) {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] This NPC doesn't has the " + ChatColor.GOLD + "mypet-wallet" + ChatColor.RESET + " trait!");
                return true;
            }
            final WalletType newWalletType = WalletType.getByName(args[0]);
            if (newWalletType == null) {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] Invalid wallet type!");
                return true;
            }
            final WalletTrait trait = (WalletTrait)selectedNPC.getTrait((Class)WalletTrait.class);
            if (!MyPetApi.getHookHelper().isEconomyEnabled()) {
                if (newWalletType == WalletType.Bank || newWalletType == WalletType.Player) {
                    sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] You can not use the \"Player\" and \"Bank\" wallet types without an economy plugin installed!");
                    return true;
                }
            }
            else if (newWalletType == WalletType.Bank && !((VaultHook)MyPetApi.getHookHelper().getEconomy()).getEconomy().hasBankSupport()) {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] Your economy plugin doesn't has \"Banks\" support!");
                return true;
            }
            trait.setWalletType(newWalletType);
            if (args.length >= 2) {
                trait.setAccount(args[1]);
            }
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] wallet trait updated.");
        }
        return false;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length == 3) {
            return CommandOptionWallet.walletTypeList;
        }
        return Collections.emptyList();
    }
    
    static {
        CommandOptionWallet.walletTypeList = new ArrayList<String>();
        for (final WalletType walletType : WalletType.values()) {
            CommandOptionWallet.walletTypeList.add(walletType.name());
        }
    }
}
