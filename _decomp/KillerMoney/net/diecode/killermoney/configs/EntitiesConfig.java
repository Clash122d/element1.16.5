// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.configs;

import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import java.util.Set;
import net.diecode.killermoney.objects.PlayerWorldProperties;
import net.diecode.killermoney.objects.WorldProperties;
import net.diecode.killermoney.objects.CashTransferProperties;
import net.diecode.killermoney.objects.CExpProperties;
import net.diecode.killermoney.objects.CItemProperties;
import net.diecode.killermoney.objects.CItem;
import net.diecode.killermoney.objects.CCommandProperties;
import net.diecode.killermoney.objects.CCommand;
import net.diecode.killermoney.objects.MoneyProperties;
import net.diecode.killermoney.enums.DivisionMethod;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import net.diecode.killermoney.enums.RunMethod;
import net.diecode.killermoney.objects.EntityProperties;
import org.bukkit.entity.EntityType;
import net.diecode.killermoney.Utils;
import net.diecode.killermoney.Logger;
import net.diecode.killermoney.managers.EntityManager;

public class EntitiesConfig extends SuperConfig
{
    private static EntitiesConfig instance;
    
    public EntitiesConfig(final String fileName) {
        super(fileName);
        EntitiesConfig.instance = this;
    }
    
    @Override
    public void load() {
        this.reload();
        EntityManager.getEntityProperties().clear();
        if (this.getConfig().getConfigurationSection("") == null) {
            Logger.warning("entities.yml is empty. Please fix it.");
            return;
        }
        final Set<String> entitySet = this.getConfig().getConfigurationSection("").getKeys(false);
        for (String entity : entitySet) {
            if (!Utils.inEntityEnum(entity)) {
                Logger.warning("Unknown entity type: " + entity + ". Ignoring...");
            }
            else if (this.getConfig().getConfigurationSection(entity) == null) {
                Logger.warning("World setup is not found at " + entity + " entity. Ignoring...");
            }
            else {
                final EntityType entityType = EntityType.valueOf(entity.toUpperCase());
                final Set<String> worldSet = this.getConfig().getConfigurationSection(entity).getKeys(false);
                final String entityNameField = "EntityName";
                worldSet.remove(entityNameField);
                final String entityName = this.getConfig().getString(entity + "." + entityNameField, entityType.name());
                final EntityProperties entityProperties = EntityManager.getEntityProperties().getOrDefault(entityType, new EntityProperties(entityType, entityName));
                RunMethod globalRM = RunMethod.ALL;
                for (String world : worldSet) {
                    final ArrayList<String> worlds = new ArrayList<String>();
                    MoneyProperties moneyProperties = null;
                    CCommandProperties cCommandProperties = null;
                    CItemProperties cItemProperties = null;
                    CExpProperties cExpProperties = null;
                    CashTransferProperties cashTransferProperties = null;
                    if (world.equalsIgnoreCase("*")) {
                        worlds.add("*");
                    }
                    else if (world.contains(",")) {
                        final String tmpWorld = world.replaceAll("\\s", "");
                        final String[] split;
                        final String[] splittedWorlds = split = tmpWorld.split(",");
                        for (int length = split.length, i = 0; i < length; ++i) {
                            final String w = split[i];
                            if (Bukkit.getWorld(w) != null) {
                                worlds.add(w);
                            }
                            else {
                                Logger.warning("World is not found: " + w + ". Ignoring...");
                            }
                        }
                    }
                    else if (Bukkit.getWorld(world) != null) {
                        worlds.add(world);
                    }
                    else {
                        Logger.warning("World is not found: " + world + ". Ignoring...");
                    }
                    if (worlds.isEmpty()) {
                        continue;
                    }
                    if (this.getConfig().isSet(entity + "." + world + ".Run-method")) {
                        final String rm = this.getConfig().getString(entity + "." + world + ".Run-method");
                        if (Utils.inRunMethodEnum(rm)) {
                            globalRM = RunMethod.valueOf(rm.toUpperCase());
                        }
                        else {
                            Logger.warning("Invalid \"Run-method\" option at " + entity + " in " + world + " section: " + rm + ". Using default value: \"ALL\"");
                        }
                    }
                    boolean enabled = false;
                    double chance = 0.0;
                    if (this.getConfig().isSet(entity + "." + world + ".Money")) {
                        enabled = true;
                        chance = 100.0;
                        double minMoney = 0.0;
                        double maxMoney = 0.0;
                        double minSpawnerMoney = 0.0;
                        double maxSpawnerMoney = 0.0;
                        String permission = null;
                        int limit = 0;
                        DivisionMethod divisionMethod = DivisionMethod.LAST_HIT;
                        if (this.getConfig().isSet(entity + "." + world + ".Money.Enabled")) {
                            enabled = this.getConfig().getBoolean(entity + "." + world + ".Money.Enabled");
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Money.Chance")) {
                            chance = Utils.cleanChanceString(this.getConfig().getString(entity + "." + world + ".Money.Chance"));
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Money.Value")) {
                            final String moneyValue = this.getConfig().getString(entity + "." + world + ".Money.Value").replaceAll("\\s", "");
                            if (moneyValue.contains("?")) {
                                final String[] splittedValue = moneyValue.split("\\?");
                                minMoney = Double.valueOf(splittedValue[0]);
                                maxMoney = Double.valueOf(splittedValue[1]);
                            }
                            else {
                                minMoney = Double.valueOf(moneyValue);
                                maxMoney = Double.valueOf(moneyValue);
                            }
                            minSpawnerMoney = minMoney;
                            maxSpawnerMoney = maxMoney;
                        }
                        else {
                            Logger.warning("Missing money value at " + entity + " entity. Money reward disabled.");
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Money.spawner_value")) {
                            final String moneyValue = this.getConfig().getString(entity + "." + world + ".Money.spawner_value").replaceAll("\\s", "");
                            if (moneyValue.contains("?")) {
                                final String[] splittedValue = moneyValue.split("\\?");
                                minSpawnerMoney = Double.valueOf(splittedValue[0]);
                                maxSpawnerMoney = Double.valueOf(splittedValue[1]);
                            }
                            else {
                                minSpawnerMoney = Double.valueOf(moneyValue);
                                maxSpawnerMoney = Double.valueOf(moneyValue);
                            }
                        }
                        else {
                            Logger.warning("Missing money value at " + entity + " entity. Money reward disabled.");
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Money.Permission")) {
                            permission = this.getConfig().getString(entity + "." + world + ".Money.Permission");
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Money.Limit")) {
                            limit = this.getConfig().getInt(entity + "." + world + ".Money.Limit");
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Money.Division-method")) {
                            final String div = this.getConfig().getString(entity + "." + world + ".Money.Division-method");
                            if (Utils.inDivisionEnum(div)) {
                                divisionMethod = DivisionMethod.valueOf(div.toUpperCase());
                            }
                            else {
                                Logger.warning("Invalid \"Division-method\" option at " + entity + " in " + world + " section: " + div + ". Using default value: \"LAST_HIT\"");
                            }
                        }
                        if (minMoney != 0.0 || maxMoney != 0.0 || minSpawnerMoney != 0.0 || maxSpawnerMoney != 0.0) {
                            moneyProperties = new MoneyProperties(entityType, chance, minMoney, maxMoney, minSpawnerMoney, maxSpawnerMoney, permission, limit, divisionMethod, enabled);
                        }
                    }
                    if (this.getConfig().isSet(entity + "." + world + ".Custom-commands")) {
                        enabled = true;
                        RunMethod localRM = RunMethod.ALL;
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-commands.Enabled")) {
                            enabled = this.getConfig().getBoolean(entity + "." + world + ".Custom-commands.Enabled");
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-commands.Run-method")) {
                            final String rm2 = this.getConfig().getString(entity + "." + world + ".Custom-commands.Run-method");
                            if (Utils.inRunMethodEnum(rm2)) {
                                localRM = RunMethod.valueOf(rm2.toUpperCase());
                            }
                            else {
                                Logger.warning("Invalid \"Run-method\" option at " + entity + " in " + world + ", \"Custom-command\" section: " + rm2 + ". Using default value: \"ALL\"");
                            }
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-commands.Commands")) {
                            final Set<String> numberSet = this.getConfig().getConfigurationSection(entity + "." + world + ".Custom-commands.Commands").getKeys(false);
                            final ArrayList<CCommand> commands = new ArrayList<CCommand>();
                            for (String num : numberSet) {
                                String permission2 = null;
                                double chance2 = 100.0;
                                int limit2 = 0;
                                if (this.getConfig().isSet(entity + "." + world + ".Custom-commands.Commands." + num + ".Command")) {
                                    final String command = this.getConfig().getString(entity + "." + world + ".Custom-commands.Commands." + num + ".Command");
                                    if (this.getConfig().isSet(entity + "." + world + ".Custom-commands.Commands." + num + ".Permission")) {
                                        permission2 = this.getConfig().getString(entity + "." + world + ".Custom-commands.Commands." + num + ".Permission");
                                    }
                                    if (this.getConfig().isSet(entity + "." + world + ".Custom-commands.Commands." + num + ".Chance")) {
                                        chance2 = Utils.cleanChanceString(this.getConfig().getString(entity + "." + world + ".Custom-commands.Commands." + num + ".Chance"));
                                    }
                                    if (this.getConfig().isSet(entity + "." + world + ".Custom-commands.Commands." + num + ".Limit")) {
                                        limit2 = this.getConfig().getInt(entity + "." + world + ".Custom-commands.Commands." + num + ".Limit");
                                    }
                                    final CCommand cCommand = new CCommand(command, permission2, chance2, limit2);
                                    commands.add(cCommand);
                                }
                                else {
                                    Logger.warning("Missing command value at " + entity + " entity. ID: \"" + num + "\". Command disabled.");
                                }
                            }
                            if (!commands.isEmpty()) {
                                cCommandProperties = new CCommandProperties(localRM, commands, enabled);
                            }
                        }
                        else {
                            Logger.warning("Missing commands at " + entity + " entity. Custom commands feature disabled.");
                        }
                    }
                    if (this.getConfig().isSet(entity + "." + world + ".Custom-item-drop")) {
                        enabled = true;
                        boolean keepItem = true;
                        RunMethod localRM2 = RunMethod.ALL;
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-item-drop.Enabled")) {
                            enabled = this.getConfig().getBoolean(entity + "." + world + ".Custom-item-drop.Enabled");
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-item-drop.Keep-default-items")) {
                            keepItem = this.getConfig().getBoolean(entity + "." + world + ".Custom-item-drop.Keep-default-items");
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-item-drop.Run-method")) {
                            final String rm3 = this.getConfig().getString(entity + "." + world + ".Custom-item-drop.Run-method");
                            if (Utils.inRunMethodEnum(rm3)) {
                                localRM2 = RunMethod.valueOf(rm3.toUpperCase());
                            }
                            else {
                                Logger.warning("Invalid \"Run-method\" option at " + entity + " in " + world + ", \"Custom-item-drop\" section: " + rm3 + ". Using default value: \"ALL\"");
                            }
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-item-drop.Items")) {
                            final Set<String> numberSet2 = this.getConfig().getConfigurationSection(entity + "." + world + ".Custom-item-drop.Items").getKeys(false);
                            final ArrayList<CItem> items = new ArrayList<CItem>();
                            for (String num2 : numberSet2) {
                                int minAmount = 0;
                                int maxAmount = 0;
                                double chance3 = 100.0;
                                String permission3 = null;
                                int limit3 = 0;
                                if (this.getConfig().isSet(entity + "." + world + ".Custom-item-drop.Items." + num2 + ".ItemStack")) {
                                    final ItemStack itemStack = this.getConfig().getItemStack(entity + "." + world + ".Custom-item-drop.Items." + num2 + ".ItemStack");
                                    if (this.getConfig().isSet(entity + "." + world + ".Custom-item-drop.Items." + num2 + ".Random-amount")) {
                                        final String amountValue = this.getConfig().getString(entity + "." + world + ".Custom-item-drop.Items." + num2 + ".Random-amount").replaceAll("\\s", "");
                                        if (amountValue.contains("?")) {
                                            final String[] splittedValue = amountValue.split("\\?");
                                            minAmount = Integer.valueOf(splittedValue[0]);
                                            maxAmount = Integer.valueOf(splittedValue[1]);
                                        }
                                        else {
                                            minAmount = Integer.valueOf(amountValue);
                                            maxAmount = Integer.valueOf(amountValue);
                                        }
                                        if (minAmount < 1) {
                                            minAmount = 1;
                                        }
                                        if (maxAmount > 64) {
                                            maxAmount = 64;
                                        }
                                    }
                                    if (this.getConfig().isSet(entity + "." + world + ".Custom-item-drop.Items." + num2 + ".Permission")) {
                                        permission3 = this.getConfig().getString(entity + "." + world + ".Custom-item-drop.Items." + num2 + ".Permission");
                                    }
                                    if (this.getConfig().isSet(entity + "." + world + ".Custom-item-drop.Items." + num2 + ".Chance")) {
                                        chance3 = Utils.cleanChanceString(this.getConfig().getString(entity + "." + world + ".Custom-item-drop.Items." + num2 + ".Chance"));
                                    }
                                    if (this.getConfig().isSet(entity + "." + world + ".Custom-item-drop.Items." + num2 + ".Limit")) {
                                        limit3 = this.getConfig().getInt(entity + "." + world + ".Custom-item-drop.Items." + num2 + ".Limit");
                                    }
                                    final CItem cItem = new CItem(itemStack, minAmount, maxAmount, chance3, permission3, limit3);
                                    items.add(cItem);
                                }
                                else {
                                    Logger.warning("Missing ItemStack value at " + entity + " entity. ID: \"" + num2 + "\". Item drop disabled.");
                                }
                            }
                            if (!items.isEmpty()) {
                                cItemProperties = new CItemProperties(keepItem, localRM2, items, enabled);
                            }
                        }
                        else {
                            Logger.warning("Missing commands at " + entity + " entity. Custom commands feature disabled.");
                        }
                    }
                    if (this.getConfig().isSet(entity + "." + world + ".Custom-exp-drop")) {
                        enabled = true;
                        chance = 100.0;
                        int minAmount2 = 0;
                        int maxAmount2 = 0;
                        String permission4 = null;
                        int limit4 = 0;
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-exp-drop.Enabled")) {
                            enabled = this.getConfig().getBoolean(entity + "." + world + ".Custom-exp-drop.Enabled");
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-exp-drop.Value")) {
                            final String value = this.getConfig().getString(entity + "." + world + ".Custom-exp-drop.Value").replaceAll("\\s", "");
                            if (value.contains("?")) {
                                final String[] splittedValue2 = value.split("\\?");
                                minAmount2 = Integer.valueOf(splittedValue2[0]);
                                maxAmount2 = Integer.valueOf(splittedValue2[1]);
                            }
                            else {
                                minAmount2 = Integer.valueOf(value);
                                maxAmount2 = Integer.valueOf(value);
                            }
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-exp-drop.Chance")) {
                            chance = Utils.cleanChanceString(this.getConfig().getString(entity + "." + world + ".Custom-exp-drop.Chance"));
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-exp-drop.Permission")) {
                            permission4 = this.getConfig().getString(entity + "." + world + ".Custom-exp-drop.Permission");
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Custom-exp-drop.Limit")) {
                            limit4 = this.getConfig().getInt(entity + "." + world + ".Custom-exp-drop.Limit");
                        }
                        cExpProperties = new CExpProperties(minAmount2, maxAmount2, chance, permission4, limit4, enabled);
                    }
                    if (entityType == EntityType.PLAYER) {
                        enabled = true;
                        int maxAmount3 = 0;
                        double chance4 = 100.0;
                        String permission5 = null;
                        int limit5 = 0;
                        DivisionMethod divisionMethod2 = DivisionMethod.LAST_HIT;
                        if (this.getConfig().isSet(entity + "." + world + ".Cash-transfer.Enabled")) {
                            enabled = this.getConfig().getBoolean(entity + "." + world + ".Cash-transfer.Enabled");
                        }
                        if (this.getConfig().isSet(entity + "." + world + ".Cash-transfer")) {
                            if (!this.getConfig().isSet(entity + "." + world + ".Cash-transfer.Percent")) {
                                Logger.warning("Missing percent value in cash transfer option. Cash transfer disabled.");
                            }
                            else {
                                double percent = Utils.cleanChanceString(this.getConfig().getString(entity + "." + world + ".Cash-transfer.Percent"));
                                if (percent < 0.0) {
                                    percent = 0.0;
                                }
                                else if (percent > 100.0) {
                                    percent = 100.0;
                                }
                                if (this.getConfig().isSet(entity + "." + world + ".Cash-transfer.Max-amount")) {
                                    maxAmount3 = this.getConfig().getInt(entity + "." + world + ".Cash-transfer.Max-amount");
                                }
                                if (this.getConfig().isSet(entity + "." + world + ".Cash-transfer.Chance")) {
                                    chance4 = Utils.cleanChanceString(this.getConfig().getString(entity + "." + world + ".Cash-transfer.Chance"));
                                }
                                if (this.getConfig().isSet(entity + "." + world + ".Cash-transfer.Permission")) {
                                    permission5 = this.getConfig().getString(entity + "." + world + ".Cash-transfer.Permission");
                                }
                                if (this.getConfig().isSet(entity + "." + world + ".Cash-transfer.Limit")) {
                                    limit5 = this.getConfig().getInt(entity + "." + world + ".Cash-transfer.Limit");
                                }
                                if (this.getConfig().isSet(entity + "." + world + ".Cash-transfer.Division-method")) {
                                    final String div2 = this.getConfig().getString(entity + "." + world + ".Cash-transfer.Division-method");
                                    if (Utils.inDivisionEnum(div2)) {
                                        divisionMethod2 = DivisionMethod.valueOf(div2.toUpperCase());
                                    }
                                    else {
                                        Logger.warning("Invalid \"Division-method\" option at " + entity + " in " + world + " section: " + div2 + ". Using default value: \"LAST_HIT\"");
                                    }
                                }
                                if (percent > 0.0) {
                                    cashTransferProperties = new CashTransferProperties(percent, maxAmount3, chance4, permission5, limit5, divisionMethod2, enabled);
                                }
                            }
                        }
                    }
                    WorldProperties worldProperties;
                    if (entityType != EntityType.PLAYER) {
                        worldProperties = new WorldProperties(worlds, moneyProperties, cCommandProperties, cItemProperties, cExpProperties);
                    }
                    else {
                        worldProperties = new PlayerWorldProperties(worlds, moneyProperties, cCommandProperties, cItemProperties, cashTransferProperties, cExpProperties);
                    }
                    entityProperties.getWorldProperties().add(worldProperties);
                }
                EntityManager.getEntityProperties().put(entityType, entityProperties);
            }
        }
    }
    
    public static EntitiesConfig getInstance() {
        return EntitiesConfig.instance;
    }
}
