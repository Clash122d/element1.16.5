// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Iterator;
import java.util.Collections;
import java.util.Arrays;
import java.util.ArrayList;
import com.projectkorra.projectkorra.Element;
import java.time.Duration;
import org.bukkit.Statistic;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class BindCommand extends PKCommand
{
    private final String abilityDoesntExist;
    private final String wrongNumber;
    private final String loadingInfo;
    private final String toggledElementOff;
    private final String noElement;
    private final String noElementAE;
    private final String unbindable;
    private final String noElements;
    private final String timeNoElementMessage;
    private final String timeNoElementAir;
    private final String timeNoElementEarth;
    private final String timeNoElementWater;
    private final String timeNoElementFire;
    
    public BindCommand() {
        super("bind", "/bending bind <Ability> [Slot]", ConfigManager.languageConfig.get().getString("Commands.Bind.Description"), new String[] { "bind", "b" });
        this.abilityDoesntExist = ConfigManager.languageConfig.get().getString("Commands.Bind.AbilityDoesntExist");
        this.wrongNumber = ConfigManager.languageConfig.get().getString("Commands.Bind.WrongNumber");
        this.loadingInfo = ConfigManager.languageConfig.get().getString("Commands.Bind.LoadingInfo");
        this.toggledElementOff = ConfigManager.languageConfig.get().getString("Commands.Bind.ElementToggledOff");
        this.noElement = ConfigManager.languageConfig.get().getString("Commands.Bind.NoElement");
        this.noElementAE = ConfigManager.languageConfig.get().getString("Commands.Bind.NoElementAE");
        this.unbindable = ConfigManager.languageConfig.get().getString("Commands.Bind.Unbindable");
        this.noElements = ConfigManager.languageConfig.get().getString("Commands.Bind.NoElements");
        this.timeNoElementMessage = ConfigManager.languageConfig.get().getString("Commands.Bind.TimeNoElement.Message");
        this.timeNoElementAir = ConfigManager.languageConfig.get().getString("Commands.Bind.TimeNoElement.Element.Air");
        this.timeNoElementEarth = ConfigManager.languageConfig.get().getString("Commands.Bind.TimeNoElement.Element.Earth");
        this.timeNoElementWater = ConfigManager.languageConfig.get().getString("Commands.Bind.TimeNoElement.Element.Water");
        this.timeNoElementFire = ConfigManager.languageConfig.get().getString("Commands.Bind.TimeNoElement.Element.Fire");
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 1, 2) || !this.isPlayer(sender)) {
            return;
        }
        final CoreAbility coreAbil = CoreAbility.getAbility(args.get(0));
        if (coreAbil == null || !coreAbil.isEnabled()) {
            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.abilityDoesntExist.replace("{ability}", args.get(0)));
            return;
        }
        if (coreAbil instanceof PassiveAbility || coreAbil instanceof ComboAbility || coreAbil.isHiddenAbility()) {
            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.unbindable.replace("{ability}", args.get(0)));
            return;
        }
        if (args.size() == 1) {
            this.bind(sender, args.get(0), ((Player)sender).getInventory().getHeldItemSlot() + 1);
        }
        if (args.size() == 2) {
            try {
                this.bind(sender, args.get(0), Integer.parseInt(args.get(1)));
            }
            catch (final NumberFormatException ex) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.wrongNumber);
            }
        }
    }
    
    private void bind(final CommandSender sender, final String ability, final int slot) {
        if (!(sender instanceof Player)) {
            return;
        }
        final Player player = (Player)sender;
        if (slot < 1 || slot > 9) {
            GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + this.wrongNumber);
            return;
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + this.loadingInfo);
            return;
        }
        if (!bPlayer.hasElements()) {
            GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + this.noElements);
            return;
        }
        final CoreAbility coreAbil = CoreAbility.getAbility(ability);
        if (coreAbil != null && bPlayer.canBind(coreAbil)) {
            if (!bPlayer.isElementToggled(coreAbil.getElement())) {
                GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + this.toggledElementOff);
            }
            GeneralMethods.bindAbility(player, coreAbil.getName(), slot);
            return;
        }
        final int playTime = player.getStatistic(Statistic.PLAY_ONE_MINUTE) * 60 * 1000;
        if (playTime < Duration.ofMinutes(30L).toMillis()) {
            final List<Element> elements = bPlayer.getElements();
            String elementName = this.timeNoElementAir;
            if (elements.contains(Element.EARTH)) {
                elementName = this.timeNoElementEarth;
            }
            else if (elements.contains(Element.WATER)) {
                elementName = this.timeNoElementWater;
            }
            else if (elements.contains(Element.FIRE)) {
                elementName = this.timeNoElementFire;
            }
            GeneralMethods.sendBrandingMessage(sender, this.timeNoElementMessage.replace("{ELEMENT}", elementName));
            return;
        }
        if (coreAbil != null && coreAbil.getElement() != Element.AVATAR && !bPlayer.hasElement(coreAbil.getElement())) {
            GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + (("AEIOUaeiou".indexOf(coreAbil.getElement().getName().charAt(0)) > -1) ? this.noElementAE : this.noElement).replace((CharSequence)"{element}", coreAbil.getElement().getName() + coreAbil.getElement().getType().getBender()));
        }
        else {
            GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + super.noPermissionMessage);
        }
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (args.size() >= 2 || !sender.hasPermission("bending.command.bind") || !(sender instanceof Player)) {
            return new ArrayList<String>();
        }
        List<String> abilities = new ArrayList<String>();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(sender.getName());
        if (args.isEmpty()) {
            if (bPlayer != null) {
                for (final CoreAbility coreAbil : CoreAbility.getAbilities()) {
                    if (!coreAbil.isHiddenAbility() && bPlayer.canBind(coreAbil) && !(coreAbil instanceof PassiveAbility) && !(coreAbil instanceof ComboAbility) && !abilities.contains(coreAbil.getName())) {
                        abilities.add(coreAbil.getName());
                    }
                }
            }
        }
        else {
            abilities = Arrays.asList("123456789".split(""));
        }
        Collections.sort(abilities);
        return abilities;
    }
}
