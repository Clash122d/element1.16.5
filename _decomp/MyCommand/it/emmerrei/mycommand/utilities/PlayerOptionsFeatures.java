// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import org.bukkit.inventory.Merchant;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.MerchantRecipe;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.Particle;
import org.bukkit.Effect;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import it.emmerrei.mycommand.execute.types.BlockPattern;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.Main;
import java.util.logging.Logger;

public class PlayerOptionsFeatures
{
    static Logger log;
    
    static {
        PlayerOptionsFeatures.log = Main.instance.getLogger();
    }
    
    public static boolean Edit(final Player player, final String Value) {
        if (Value.split(":").length == 0) {
            player.sendMessage("Empty %PlayerOptions%");
            return false;
        }
        try {
            String Data = "";
            if (Value.split(":").length > 1) {
                Data = Value.split(":")[1];
                if (Data.startsWith(" ")) {
                    Data = Data.replaceFirst(" ", "");
                }
            }
            if (Value.split(":")[0].equalsIgnoreCase("undoPattern")) {
                BlockPattern.Undo(player);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setAllowFlight")) {
                player.setAllowFlight((boolean)Boolean.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setBanned")) {
                PlayerOptionsFeatures.log.info("[MyCMD] setBanned is deprecated and no longer working");
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setCanPickupItems")) {
                player.setCanPickupItems((boolean)Boolean.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setCustomNameVisible")) {
                player.setCustomNameVisible((boolean)Boolean.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setCustomName")) {
                Data = ReplaceVariables.Replace(player, Data, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.setCustomName(Data);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setDisplayName")) {
                Data = ReplaceVariables.Replace(player, Data, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.setDisplayName(Data);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setExhaustion")) {
                player.setExhaustion((float)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setExp")) {
                player.setExp((float)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setExpCooldown")) {
                player.setExpCooldown((int)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setFallDistance")) {
                player.setFallDistance((float)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setFireTicks")) {
                player.setFireTicks((int)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setFlying")) {
                player.setFlying((boolean)Boolean.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setFlySpeed")) {
                player.setFlySpeed((float)Float.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setWalkSpeed")) {
                player.setWalkSpeed((float)Float.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setGameMode")) {
                player.setGameMode(GameMode.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setHealth")) {
                player.setHealth((double)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setFoodLevel")) {
                player.setFoodLevel((int)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setLastDamage")) {
                player.setLastDamage((double)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setLevel")) {
                player.setLevel((int)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setMaxHealth")) {
                player.setMaxHealth((double)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setMaximumAir")) {
                player.setMaximumAir((int)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setNoDamageTicks")) {
                player.setNoDamageTicks((int)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setOp") && player.isOp()) {
                player.setOp((boolean)Boolean.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setPlayerListName")) {
                Data = ReplaceVariables.Replace(player, Data, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.setPlayerListName(Data);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setRemainingAir")) {
                player.setRemainingAir((int)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setSaturation")) {
                player.setSaturation((float)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setSneaking")) {
                player.setSneaking((boolean)Boolean.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setSprinting")) {
                player.setSprinting((boolean)Boolean.valueOf(Data));
            }
            if (Value.split(":")[0].equalsIgnoreCase("setTotalExperience")) {
                player.setTotalExperience((int)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setWhitelisted")) {
                player.setWhitelisted((boolean)Boolean.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("leaveVehicle")) {
                if (player.isInsideVehicle()) {
                    player.leaveVehicle();
                }
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("resetMaxHealth")) {
                player.resetMaxHealth();
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("closeInventory")) {
                player.closeInventory();
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("clearInventory")) {
                player.getInventory().clear();
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("giveExp")) {
                player.giveExp((int)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("giveExpLevels")) {
                player.giveExpLevels((int)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("damage")) {
                player.damage((double)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("sendHurtAnimation")) {
                player.sendHurtAnimation((float)Float.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("kickPlayer")) {
                Data = ReplaceVariables.Replace(player, Data, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.kickPlayer(Data);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("teleport")) {
                if (Value.split(":").length > 5) {
                    final Location Playerloc = new Location(Bukkit.getWorld(Data), (double)Double.valueOf(Value.split(":")[2]), (double)Double.valueOf(Value.split(":")[3]), (double)Double.valueOf(Value.split(":")[4]), (float)Float.valueOf(Value.split(":")[5]), (float)Float.valueOf(Value.split(":")[6]));
                    player.teleport(Playerloc);
                }
                else {
                    final Location Playerloc = new Location(Bukkit.getWorld(Data), (double)Double.valueOf(Value.split(":")[2]), (double)Double.valueOf(Value.split(":")[3]), (double)Double.valueOf(Value.split(":")[4]));
                    player.teleport(Playerloc);
                }
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setBedSpawnLocation")) {
                final Location Playerloc = new Location(Bukkit.getWorld(Data), (double)Double.valueOf(Value.split(":")[2]), (double)Double.valueOf(Value.split(":")[3]), (double)Double.valueOf(Value.split(":")[4]));
                player.setBedSpawnLocation(Playerloc);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setCompassTarget")) {
                final Location Playerloc = new Location(Bukkit.getWorld(Data), (double)Double.valueOf(Value.split(":")[2]), (double)Double.valueOf(Value.split(":")[3]), (double)Double.valueOf(Value.split(":")[4]));
                player.setCompassTarget(Playerloc);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setItemInHand")) {
                final ItemStack Item = CreateItemStack.Create(player, Data, Value);
                if (Main.FIX_FOR_VERY_OLDS_VERSION) {
                    player.getInventory().setItemInHand(Item);
                }
                else {
                    player.getInventory().setItemInMainHand(Item);
                }
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setItemInOffHand")) {
                final ItemStack Item = CreateItemStack.Create(player, Data, Value);
                player.getInventory().setItemInOffHand(Item);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setItemInHandDisplayedName")) {
                Data = ReplaceVariables.Replace(player, Data, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                ItemStack Item = new ItemStack(Material.AIR, 1);
                if (Main.FIX_FOR_VERY_OLDS_VERSION) {
                    Item = player.getInventory().getItemInHand();
                }
                else {
                    Item = player.getInventory().getItemInMainHand();
                }
                final ItemMeta im = Item.getItemMeta();
                im.setDisplayName(Data);
                Item.setItemMeta(im);
                if (Main.FIX_FOR_VERY_OLDS_VERSION) {
                    player.getInventory().setItemInHand(Item);
                }
                else {
                    player.getInventory().setItemInMainHand(Item);
                }
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setItemInHandLore")) {
                Data = ReplaceVariables.Replace(player, Data, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                final ArrayList<String> lores = new ArrayList<String>();
                String[] split;
                for (int length = (split = Data.split(";")).length, i = 0; i < length; ++i) {
                    final String s = split[i];
                    lores.add(s);
                }
                ItemStack Item2 = new ItemStack(Material.AIR, 1);
                if (Main.FIX_FOR_VERY_OLDS_VERSION) {
                    Item2 = player.getInventory().getItemInHand();
                }
                else {
                    Item2 = player.getInventory().getItemInMainHand();
                }
                final ItemMeta im2 = Item2.getItemMeta();
                im2.setLore((List)lores);
                Item2.setItemMeta(im2);
                if (Main.FIX_FOR_VERY_OLDS_VERSION) {
                    player.getInventory().setItemInHand(Item2);
                }
                else {
                    player.getInventory().setItemInMainHand(Item2);
                }
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("addEnchantment")) {
                int level = 1;
                try {
                    level = Integer.valueOf(Value.split(":")[3]);
                }
                catch (final Exception ex) {}
                player.getInventory().getItemInMainHand().addEnchantment(Enchantment.getByName(Data), level);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("removeEnchantment")) {
                player.getInventory().getItemInMainHand().removeEnchantment(Enchantment.getByName(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("addItem")) {
                final ItemStack Item = CreateItemStack.Create(player, Data, Value);
                player.getInventory().addItem(new ItemStack[] { Item });
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setCustomModelData")) {
                final ItemStack Item = player.getInventory().getItemInMainHand();
                final ItemMeta im = Item.getItemMeta();
                im.setCustomModelData(Integer.valueOf(Data));
                Item.setItemMeta(im);
                player.getInventory().setItemInMainHand(Item);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("removeItem")) {
                final ItemStack Item = CreateItemStack.Create(player, Data, Value);
                player.getInventory().remove(Item);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("withdrawItems")) {
                final String toSend = Value.replaceFirst("withdrawItems:", "");
                CreateItemStack.withdrawItems(player, toSend, "WITHDRAW");
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("deleteSingleItem")) {
                final String toSend = Value.replaceFirst("deleteSingleItem:", "");
                CreateItemStack.withdrawItems(player, toSend, "CLEAR");
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("deleteAllItems")) {
                final String toSend = Value.replaceFirst("deleteAllItems:", "");
                CreateItemStack.withdrawItems(player, toSend, "CLEAR_ALL");
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setBoots")) {
                final ItemStack Item = CreateItemStack.Create(player, Data, Value);
                player.getInventory().setBoots(Item);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setChestplate")) {
                final ItemStack Item = CreateItemStack.Create(player, Data, Value);
                player.getInventory().setChestplate(Item);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setHelmet")) {
                final ItemStack Item = CreateItemStack.Create(player, Data, Value);
                player.getInventory().setHelmet(Item);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setLeggings")) {
                final ItemStack Item = CreateItemStack.Create(player, Data, Value);
                player.getInventory().setLeggings(Item);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setHeldItemSlot")) {
                player.getInventory().setHeldItemSlot((int)Integer.valueOf(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setItemOnCursor")) {
                final ItemStack Item = CreateItemStack.Create(player, Data, Value);
                player.setItemOnCursor(Item);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("chat")) {
                Data = ReplaceVariables.Replace(player, Data, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.chat(Data);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("sendMessage")) {
                Data = ReplaceVariables.Replace(player, Data, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.sendMessage(Data);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("playSound")) {
                Float volume = 1.0f;
                try {
                    volume = Float.valueOf(Value.split(":")[2]);
                }
                catch (final Exception ex2) {}
                Byte data = 1;
                try {
                    data = Byte.valueOf(Value.split(":")[3]);
                }
                catch (final Exception ex3) {}
                player.playSound(player.getLocation(), Sound.valueOf(Data), (float)volume, (float)data);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("playEffect")) {
                final Effect e = Effect.valueOf(Data);
                int data2 = 0;
                try {
                    data2 = Integer.valueOf(Value.split(":")[2]);
                }
                catch (final Exception ex4) {}
                player.getWorld().playEffect(player.getLocation(), e, data2);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("spawnParticle")) {
                final Particle p = Particle.valueOf(Data);
                int data2 = 0;
                try {
                    data2 = Integer.valueOf(Value.split(":")[2]);
                }
                catch (final Exception ex5) {}
                player.getWorld().spawnParticle(p, player.getLocation(), data2);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("addPotionEffect")) {
                int ticks_duration = 100;
                try {
                    ticks_duration = Integer.valueOf(Value.split(":")[2]);
                }
                catch (final Exception ex6) {}
                int level2 = 0;
                try {
                    level2 = Integer.valueOf(Value.split(":")[3]);
                }
                catch (final Exception ex7) {}
                player.addPotionEffect(new PotionEffect(PotionEffectType.getByName(Data), ticks_duration, level2));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("removePotionEffect")) {
                player.removePotionEffect(PotionEffectType.getByName(Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("addScoreboardTag")) {
                player.addScoreboardTag(Data);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("removeScoreboardTag")) {
                player.removeScoreboardTag(Data);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("openInventory")) {
                player.openInventory(Bukkit.createInventory((InventoryHolder)player, InventoryType.CHEST, Data));
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("openMerchant")) {
                final Merchant merchant = Bukkit.createMerchant("Merchant");
                final List<MerchantRecipe> merchantRecipes = new ArrayList<MerchantRecipe>();
                final ItemStack Item3 = CreateItemStack.Create(player, Data, Value);
                final MerchantRecipe recipe = new MerchantRecipe(Item3, 10000);
                recipe.setExperienceReward(false);
                recipe.addIngredient(new ItemStack(Material.EMERALD, 1));
                merchantRecipes.add(recipe);
                merchant.setRecipes((List)merchantRecipes);
                player.openMerchant(merchant, true);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("openWorkbench")) {
                player.openWorkbench(player.getLocation(), true);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("openEnchanting")) {
                player.openEnchanting(player.getLocation(), true);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setCursorOpenInventory")) {
                final ItemStack Item = CreateItemStack.Create(player, Data, Value);
                player.getOpenInventory().setCursor(Item);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("spawnFirework")) {
                Misc.spawnRandomFirework(player);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("spawnCustomFirework")) {
                Misc.spawnCustomFirework(player, Data);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("compassTracker")) {
                Misc.TrackingCompass(player, 200);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setPlayerListFooter")) {
                player.setPlayerListFooter(Data);
                return true;
            }
            if (Value.split(":")[0].equalsIgnoreCase("setPlayerListHeader")) {
                player.setPlayerListHeader(Data);
                return true;
            }
            PlayerOptionsFeatures.log.info("No method found with " + Value.split(":")[0] + " name");
        }
        catch (final NumberFormatException e2) {
            PlayerOptionsFeatures.log.info("An error occurred while parsing " + Value + " function. (NumberFormatException)");
        }
        catch (final IllegalArgumentException e3) {
            PlayerOptionsFeatures.log.info("An error occurred while parsing " + Value + " function. (IllegalArgumentException)");
        }
        return false;
    }
}
