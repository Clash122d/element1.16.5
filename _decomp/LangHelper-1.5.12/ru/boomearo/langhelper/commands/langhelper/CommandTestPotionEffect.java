// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.commands.langhelper;

import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import org.bukkit.potion.PotionEffectType;
import ru.boomearo.langhelper.versions.LangType;
import java.util.Locale;
import java.util.List;
import org.bukkit.command.CommandSender;
import ru.boomearo.langhelper.managers.ConfigManager;
import ru.boomearo.langhelper.LangHelper;
import ru.boomearo.langhelper.versions.DefaultTranslateManager;
import ru.boomearo.langhelper.commands.CommandNodeBukkit;

public class CommandTestPotionEffect extends CommandNodeBukkit
{
    private final DefaultTranslateManager defaultTranslateManager;
    
    public CommandTestPotionEffect(final LangHelper plugin, final ConfigManager configManager, final DefaultTranslateManager defaultTranslateManager, final CommandNodeBukkit root) {
        super(plugin, configManager, root, "potioneffect", "langhelper.command.test.potioneffect");
        this.defaultTranslateManager = defaultTranslateManager;
    }
    
    @Override
    public List<String> getDescription(final CommandSender sender) {
        return List.of("/langhelper test potioneffect <language> <potion> §8-§6 test potion effect");
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 2) {
            this.sendCurrentHelp(sender);
            return;
        }
        LangType laType = null;
        try {
            laType = LangType.valueOf(args[0].toUpperCase(Locale.ROOT));
        }
        catch (final Exception ex) {}
        if (laType == null) {
            sender.sendMessage("Invalid language!");
            return;
        }
        PotionEffectType efType = null;
        try {
            efType = PotionEffectType.getByName(args[1].toUpperCase(Locale.ROOT));
        }
        catch (final Exception ex2) {}
        if (efType == null) {
            sender.sendMessage("Invalid potion!");
            return;
        }
        sender.sendMessage("Potion: " + this.defaultTranslateManager.getPotionEffectName(efType, laType));
    }
    
    @Override
    public List<String> onSuggest(final CommandSender sender, final String[] args) {
        if (args.length == 1) {
            final List<String> matches = new ArrayList<String>();
            final String search = args[0].toLowerCase(Locale.ROOT);
            for (final LangType lt : this.defaultTranslateManager.getAllTranslateLang()) {
                if (lt.name().toLowerCase(Locale.ROOT).startsWith(search)) {
                    matches.add(lt.name().toLowerCase(Locale.ROOT));
                }
            }
            return matches;
        }
        if (args.length == 2) {
            final List<String> matches = new ArrayList<String>();
            final String search = args[1].toLowerCase(Locale.ROOT);
            for (final PotionEffectType pet : PotionEffectType.values()) {
                if (pet != null) {
                    if (pet.getName().toLowerCase(Locale.ROOT).startsWith(search)) {
                        matches.add(pet.getName());
                    }
                }
            }
            return matches;
        }
        return List.of();
    }
}
