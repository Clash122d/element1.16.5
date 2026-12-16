// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.commands.langhelper;

import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import org.bukkit.entity.EntityType;
import ru.boomearo.langhelper.versions.LangType;
import java.util.Locale;
import java.util.List;
import org.bukkit.command.CommandSender;
import ru.boomearo.langhelper.managers.ConfigManager;
import ru.boomearo.langhelper.LangHelper;
import ru.boomearo.langhelper.versions.DefaultTranslateManager;
import ru.boomearo.langhelper.commands.CommandNodeBukkit;

public class CommandTestEntity extends CommandNodeBukkit
{
    private final DefaultTranslateManager defaultTranslateManager;
    
    public CommandTestEntity(final LangHelper plugin, final ConfigManager configManager, final DefaultTranslateManager defaultTranslateManager, final CommandNodeBukkit root) {
        super(plugin, configManager, root, "entity", "langhelper.command.test.entity");
        this.defaultTranslateManager = defaultTranslateManager;
    }
    
    @Override
    public List<String> getDescription(final CommandSender sender) {
        return List.of("/langhelper test entity <language> <type> §8-§6 test entity type");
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
        EntityType enType = null;
        try {
            enType = EntityType.valueOf(args[1].toUpperCase(Locale.ROOT));
        }
        catch (final Exception ex2) {}
        if (enType == null) {
            sender.sendMessage("Invalid entity type!");
            return;
        }
        sender.sendMessage("Entity: " + this.defaultTranslateManager.getEntityName(enType, laType));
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
            for (final EntityType et : EntityType.values()) {
                if (et.name().toLowerCase(Locale.ROOT).startsWith(search)) {
                    matches.add(et.name());
                }
            }
            return matches;
        }
        return List.of();
    }
}
