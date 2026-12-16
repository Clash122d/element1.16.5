// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.commands.langhelper;

import java.util.Collection;
import java.util.Iterator;
import org.bukkit.block.Biome;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import java.util.logging.Level;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import java.util.ArrayList;
import ru.boomearo.langhelper.versions.LangType;
import java.util.Locale;
import java.util.List;
import org.bukkit.command.CommandSender;
import ru.boomearo.langhelper.managers.ConfigManager;
import ru.boomearo.langhelper.LangHelper;
import ru.boomearo.langhelper.versions.DefaultTranslateManager;
import ru.boomearo.langhelper.commands.CommandNodeBukkit;

public class CommandTestAll extends CommandNodeBukkit
{
    private final DefaultTranslateManager defaultTranslateManager;
    
    public CommandTestAll(final LangHelper plugin, final ConfigManager configManager, final DefaultTranslateManager defaultTranslateManager, final CommandNodeBukkit root) {
        super(plugin, configManager, root, "all", "langhelper.command.test.all");
        this.defaultTranslateManager = defaultTranslateManager;
    }
    
    @Override
    public List<String> getDescription(final CommandSender sender) {
        return List.of("/langhelper test all <language> <debug> §8-§6 test all languages");
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 2) {
            this.sendCurrentHelp(sender);
            return;
        }
        LangType type = null;
        try {
            type = LangType.valueOf(args[0].toUpperCase(Locale.ROOT));
        }
        catch (final Exception ex) {}
        if (type == null) {
            sender.sendMessage("Invalid language type!");
            return;
        }
        Boolean debug = null;
        try {
            debug = Boolean.parseBoolean(args[1]);
        }
        catch (final Exception ex2) {}
        if (debug == null) {
            sender.sendMessage("Expected argument true or false!");
            return;
        }
        sender.sendMessage("Checking translation " + type.name() + "..");
        final List<Material> failed = new ArrayList<Material>();
        final Material[] values = Material.values();
        for (int length = values.length, j = 0; j < length; ++j) {
            final Material mat = values[j];
            if (mat.isItem()) {
                try {
                    final String name = this.defaultTranslateManager.getItemName(new ItemStack(mat, 1), type);
                    if (name == null) {
                        failed.add(mat);
                    }
                    if (debug) {
                        sender.sendMessage(String.valueOf(mat) + " == " + name);
                    }
                }
                catch (final Exception e) {
                    sender.sendMessage("Error on item getting " + String.valueOf(mat) + ": " + e.getMessage());
                    this.plugin.getLogger().log(Level.SEVERE, "Failed to get item", e);
                }
            }
        }
        sender.sendMessage(failed.isEmpty() ? "All items are present in translation." : ("The following items are not translated: " + String.valueOf(failed)));
        final List<EntityType> failed2 = new ArrayList<EntityType>();
        final EntityType[] values2 = EntityType.values();
        for (int length2 = values2.length, k = 0; k < length2; ++k) {
            final EntityType en = values2[k];
            try {
                if (en != EntityType.UNKNOWN) {
                    final String name = this.defaultTranslateManager.getEntityName(en, type);
                    if (name == null) {
                        failed2.add(en);
                    }
                    if (debug) {
                        sender.sendMessage(String.valueOf(en) + " == " + name);
                    }
                }
            }
            catch (final Exception e) {
                sender.sendMessage("Error on entity getting " + String.valueOf(en) + ": " + e.getMessage());
                this.plugin.getLogger().log(Level.SEVERE, "Failed to get entity", e);
            }
        }
        sender.sendMessage(failed2.isEmpty() ? "All entities are present in the translation." : ("The following entities are not translated: " + String.valueOf(failed2)));
        final List<Enchantment> failed3 = new ArrayList<Enchantment>();
        final Enchantment[] values3 = Enchantment.values();
        for (int length3 = values3.length, l = 0; l < length3; ++l) {
            final Enchantment en2 = values3[l];
            try {
                final String name = this.defaultTranslateManager.getEnchantmentName(en2, type);
                if (name == null) {
                    failed3.add(en2);
                }
                if (debug) {
                    sender.sendMessage(String.valueOf(en2) + " == " + name);
                }
            }
            catch (final Exception e) {
                sender.sendMessage("Error on getting enchantment " + String.valueOf(en2) + ": " + e.getMessage());
                this.plugin.getLogger().log(Level.SEVERE, "Failed to get enchantment", e);
            }
        }
        sender.sendMessage(failed3.isEmpty() ? "All the enchantments are present in the translation." : ("The following enchantments are not translated: " + String.valueOf(failed3)));
        final List<Integer> failed4 = new ArrayList<Integer>();
        for (int i = 1; i <= 10; ++i) {
            try {
                final String name2 = this.defaultTranslateManager.getEnchantmentLevelName(i, type);
                if (name2 == null) {
                    failed4.add(i);
                }
                if (debug) {
                    sender.sendMessage(i + " == " + name2);
                }
            }
            catch (final Exception e2) {
                sender.sendMessage("Error on getting enchantment level " + i + ": " + e2.getMessage());
                this.plugin.getLogger().log(Level.SEVERE, "Failed to get enchantment level", e2);
            }
        }
        sender.sendMessage(failed4.isEmpty() ? "All levels of enchantment are present in the translation." : ("The following enchantment levels are not translated: " + String.valueOf(failed4)));
        final List<PotionEffectType> failed5 = new ArrayList<PotionEffectType>();
        final PotionEffectType[] values4 = PotionEffectType.values();
        for (int length4 = values4.length, n = 0; n < length4; ++n) {
            final PotionEffectType pet = values4[n];
            if (pet != null) {
                try {
                    final String name = this.defaultTranslateManager.getPotionEffectName(pet, type);
                    if (name == null) {
                        failed5.add(pet);
                    }
                    if (debug) {
                        sender.sendMessage(String.valueOf(pet) + " == " + name);
                    }
                }
                catch (final Exception e) {
                    sender.sendMessage("Error on getting potion " + String.valueOf(pet) + ": " + e.getMessage());
                    this.plugin.getLogger().log(Level.SEVERE, "Failed to get potion", e);
                }
            }
        }
        sender.sendMessage(failed5.isEmpty() ? "All potion effects are present in the translation." : ("The following potion effects have not been translated: " + String.valueOf(failed5)));
        final List<Biome> failed6 = new ArrayList<Biome>();
        final Biome[] values5 = Biome.values();
        for (int length5 = values5.length, n2 = 0; n2 < length5; ++n2) {
            final Biome b = values5[n2];
            try {
                final String name = this.defaultTranslateManager.getBiomeName(b, type);
                if (name == null) {
                    failed6.add(b);
                }
                if (debug) {
                    sender.sendMessage(String.valueOf(b) + " == " + name);
                }
            }
            catch (final Exception e) {
                sender.sendMessage("Error on getting biome " + String.valueOf(b) + ": " + e.getMessage());
                this.plugin.getLogger().log(Level.SEVERE, "Failed to get biome", e);
            }
        }
        sender.sendMessage(failed6.isEmpty() ? "All biomes are present in the translation." : ("The following biomes are not translated: " + String.valueOf(failed6)));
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
            for (final String type : List.of("true", "false")) {
                if (type.toLowerCase(Locale.ROOT).startsWith(search)) {
                    matches.add(type);
                }
            }
            return matches;
        }
        return List.of();
    }
}
