// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.enums;

import org.apache.logging.log4j.LogManager;
import main.java.me.dniym.utils.SpigotMethods;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import net.brcdev.shopgui.gui.gui.OpenGui;
import net.craftingstore.bukkit.inventory.CraftingStoreInventoryHolder;
import org.bukkit.inventory.InventoryView;
import main.java.me.dniym.utils.MagicHook;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.EntityType;
import java.nio.charset.UnsupportedCharsetException;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.Charset;
import org.bukkit.command.CommandSender;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Container;
import org.bukkit.Location;
import org.bukkit.inventory.BlockInventoryHolder;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.Inventory;
import org.bukkit.World;
import org.bukkit.ChatColor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.enchantments.Enchantment;
import main.java.me.dniym.utils.NBTStuff;
import org.bukkit.entity.Player;
import java.util.Iterator;
import java.util.HashMap;
import java.util.List;
import java.util.Collection;
import main.java.me.dniym.IllegalStack;
import java.util.HashSet;
import org.apache.logging.log4j.Logger;

public enum Protections
{
    DisableInWorlds(1, new String[0], "Disable In Worlds", (Object)"ALL", "Misc.DisableInWorlds", "Disables IllegalStack in the specified worlds.   Warning... this completely disables ALL protections in that world, meaning if a dupe exploit exists then it is up to you to make sure that players can not transfer items from a unprotected world, into a protected one!  Use at your own risk!", "", 0, false), 
    InGameNotifications(3, Boolean.valueOf(true), "In Game Notifications", (Object)"ALL", "Misc.InGameOffenseNotifications", "Send notifications to staff members in chat whenever an exploit is detected, this permission defaults to OP but can be granted by giving a player the: illegalstack.notify permission node. ", "", 0), 
    LogOffensesInSeparateFile(3, Boolean.valueOf(true), "Logging Offenses To File", (Object)3, "Misc.LogOffensesInSeparateFile", "Records all offenses and locations caught by IllegalStack into a separate file located in plugins/IllegalStack/OffenseLog.txt", "", 0), 
    PlayerOffenseNotifications(3, Boolean.valueOf(false), "Notify Nearby Players of Offenses", (Object)3, "Misc.NotifyNearbyPlayers", "Notify players in a 10 block radius of a offense or any that directly were caused by them", "", 0), 
    BreakExploitMachines(22, Boolean.valueOf(true), "Break Exploit Machines", (Object)"ALL", "Misc.BreakMachinesInsteadOfDroppingItems", "If this setting is set to FALSE, instead of removing pistons etc that are detected in an exploit, IllegalStack will break the block and drop the item instead.", "", 0), 
    ItemScanTimer(45, Integer.valueOf(10), "Item Scanner Timer Delay", (Object)"ALL", "Misc.ItemScanTimer", "Allows you to set the time (in ticks) between scans for bad items, this defaults to 10 ticks, (twice per second).  Increasing this value too much could result in items being missed adjust with caution.  NOTE:  If you adjust this value you MUST restart the server before the setting will be updated.", "", 0), 
    FixNegativeDurability(64, Boolean.valueOf(true), "Fix negative durability", (Object)"ALL", "Exploits.NegativeDurability", "Fixes durability on items that is zero or less.", "", 0), 
    PreventMinecartsInBoats(52, Boolean.valueOf(true), "Prevent Minecarts In Boats", (Object)"ALL", "Exploits.Other.PreventMinecartsInBoats", "Prevent players from putting minecarts into boats, creating the possibility for a dupe.", "", 0), 
    PreventBedrockDestruction(7, Boolean.valueOf(true), "Prevent Bedrock Destruction", (Object)"ALL", "Exploits.Other.PreventBedrockDestruction", "Prevent bedrock destruction via players blowing the heads off pistons with TNT", "", 0), 
    PreventEndPortalDestruction(51, Boolean.valueOf(true), "Prevent End Portal Destruction", (Object)"ALL", "Exploits.Other.PreventEndPortalDestruction", "Prevent players from using dispensers to break the end portal blocks.", "", 0), 
    PreventPortalTraps(48, Boolean.valueOf(true), "Prevent Nether Portal Traps", (Object)"ALL", "Exploits.NetherPortal.PreventPortalTrap", "Prevents players from entering a portal that has no valid exit, meaning if the player cant walk out of the portal the teleport is blocked and a message is sent.", "", 0), 
    BlockNonPlayersInNetherPortal(16, Boolean.valueOf(true), "Prevent Nether Portal Dupe", (Object)"ALL", "Exploits.PortalDupe.BlockNonPlayersInNetherPortal", "This setting prevents non player entities from travelling through a nether portal (typically horses and donkeys).  This exploit is used to duplicate the contents of a entities inventory by killing them just as they enter the portal, this setting also defeats sand / falling block dupers.", "", 0), 
    NetherWhiteList(16, new String[0], "Nether Portal Whitelist", (Object)16, "Exploits.PortalDupe.NetherWhiteList", "Add any entities you would like to be able to travel to the nether.   Be warned if the creature is able to pick up items or have an inventory players WILL be able to dupe on your server.", "", 0, false), 
    NetherWhiteListMode(16, Boolean.valueOf(true), "Whitelist Mode", (Object)16, "Exploits.PortalDupe.NetherWhiteListMode", "If TRUE this list is a whitelist, if FALSE this list is a blacklist.", "", 0), 
    BlockNonPlayersInEndPortal(17, Boolean.valueOf(true), "Prevent End Portal Dupe", (Object)"ALL", "Exploits.PortalDupe.BlockNonPlayersInEndPortal", "This setting prevents non player entities from travelling through the end portal (typically horses and donkeys).  This exploit is used to duplicate the contents of a entities inventory by killing them just as they enter the portal, this setting also defeats sand / falling block dupers.", "", 0), 
    EndWhiteList(17, new String[0], "End Portal Whitelist", (Object)17, "Exploits.PortalDupe.EndWhiteList", "Add any entities you would like to be able to travel to the end.   Be warned if the creature is able to pick up items or have an inventory players WILL be able to dupe on your server.", "", 0, false), 
    EndWhiteListMode(17, Boolean.valueOf(true), "Whitelist Mode", (Object)17, "Exploits.PortalDupe.EndWhiteListMode", "If TRUE this list is a whitelist, if FALSE this list is a blacklist.", "", 0), 
    NotifyBlockedPortalAttempts(17, Boolean.valueOf(false), "Notify Staff on Blocked Portal Attempts", (Object)17, "Exploits.PortalDupe.NotifyBlockedPortalAttempts", "Notify staff whenever a portal attempt is blocked, this option is OFF by default as sand duper setups can be very spammy.", "", 0), 
    PreventEndGatewayCrashExploit(49, Boolean.valueOf(true), "Prevent End Gateway Crash Exploit", (Object)"> 1.9", "Exploits.EndGateway.PreventEndGatewayCrashExploit", "Prevents players from riding entities through a end gateway, this can be used to crash the server.", "", 0), 
    PreventHoppersToUnloadedChunks(11, Boolean.valueOf(true), "Prevent Hopper Unload Exploit", (Object)"ALL", "Exploits.Other.PreventHoppersToUnloadedChunks", "Prevents a dupe glitch when two hoppers are used across a chunk border.", "", 0), 
    PreventMinecartGlitch(15, Boolean.valueOf(true), "Prevent Minecart Glitching", (Object)"ALL", "Exploits.MineCart.PreventMinecartGlitch", "Prevents players using pistons to push a block or push a mincart into a block, this exploit is typically used in collection systems.", "", 0), 
    MinecartBlockWhiteList(15, new String[0], "Allow Minecart Glitch Into", (Object)15, "Exploits.MineCart.MinecartBlockWhiteList", "Any block types (Materials) added here will be ignored if a minecart is glitched into them.", "", 0, false), 
    RemoveExistingGlitchedMinecarts(15, Boolean.valueOf(false), "Remove Old Glitched Minecarts", (Object)15, "Exploits.MineCart.RemoveExistingGlitchedMinecarts", "This setting will detect minecarts that have been previously glitched into a block, It is recommended to only turn this setting on if you know players have glitched minecarts in your worlds, once you're sure it's been removed turn this feature back off for performance reasons.", "", 0), 
    KickForAutoClickerFishing(31, Boolean.valueOf(true), "Prevent Auto Clicker Fishing", (Object)"ALL", "Exploits.Fishing.KickForAutoClickerFishing", "Detects autoclickers that spam fish using a block where the player spams the right mouse button (usually automatically) and fish are reeled in the instant they bite.", "", 0), 
    WatchForAutoFishMod(20, Boolean.valueOf(true), "Prevent Auto Fish Mods", (Object)"ALL", "Exploits.FishMod.WatchForAutoFishMod", "Detects automatic fishing mods that cast and reel in fish that mimic regular player fishing, this is not an instantaneous detection and does not detect auto main.java.me.dniym.fishing on the first attempt..", "", 0), 
    MaxFishAllowedBeforeKick(20, Integer.valueOf(5), "Max fish before kick", (Object)20, "Exploits.FishMod.MaxFishAllowedBeforeKick", "This is the number of fish a player is allowed to catch before they are kicked (once detected for auto fishing)", "", 0), 
    WarnPlayerThenKickInsteadOfNotify(20, Boolean.valueOf(false), "Notify Instead of Kick", (Object)20, "Exploits.FishMod.WarnPlayerThenKickInsteadOfNotify", "This setting defaults to false, and staff is notified when a player is suspected of using an auto fishing mod.  If set to true the player will be warned right before they're about to be kicked after the plugin has detected they are using an auto-me.dniym.fishing mod.", "", 0), 
    MaxFishToNotifyStaffThenBlock(20, Integer.valueOf(5), "Max fish before notify", (Object)20, "Exploits.FishMod.MaxFishToNotifyStaffThenBlock", "If Notify instead of kick is set to true, then staff will be notified once the plugin has detected a player using an auto fish mod after they catch this many fish.", "", 0), 
    PreventIndirectTNTPowerDupe(21, Boolean.valueOf(true), "Prevent Tnt Dupers", (Object)"ALL", "Exploits.TNTDupe.PreventIndirectTNTPowerDupe", "Prevents tnt duping methods that exploit an indirect power bug that causes tnt to ignite and fall away / be launched but leave an unlit block of tnt behind.", "", 0), 
    PreventProjectileExploit2(41, Boolean.valueOf(false), "Prevent Projectile Lag Exploit", (Object)"> 1.13", "Exploits.1_13_Exploits.Entities.PreventProjectileExploit2", "Prevents Projectiles such as arrows from getting trapped inside bubble columns, creating lag when lots of these items are floating and falling constantly.", "", 0), 
    ProjectileDespawnDelay(41, Integer.valueOf(22), "Projectile Despawn Delay", (Object)41, "Exploits.1_13_Exploits.Entities.ProjectileDespawnDelay", "Amount of seconds to wait to despawn projectiles (setting this value too low may cause arrows/snowballs to miss before they hit their target)", "", 0), 
    BlockPlayersAboveNether(29, Boolean.valueOf(true), "Block Players Above Nether", (Object)"ALL", "Exploits.Nether.BlockPlayersAboveNether", "Prevents players from teleporting / walking on top of the nether.", "", 0), 
    EnsureSafeTeleportLocationIfAboveCeiling(29, Boolean.valueOf(true), "Ensure Safe Teleport Below Ceiling", (Object)29, "Exploits.Nether.EnsureSafeTeleportLocationIfAboveCeiling", "Makes sure the player wont be teleported back into solid netherrack or mid-air if teleport back down from above the nether ceiling.", "", 0), 
    BlockBuildingAboveNether(29, Boolean.valueOf(true), "Block Building Above Nether", (Object)29, "Exploits.Nether.BlockBuildingAboveNether", "Prevents players from placing/breaking blocks when above the NehterYLevel setting.", "", 0), 
    KillPlayersBelowNether(29, Boolean.valueOf(false), "Kill Players Under Nether", (Object)29, "Exploits.Nether.KillPlayersBelowNether", "Kills players who fly under the nether floor.", "", 0), 
    NetherYLevel(29, Integer.valueOf(128), "Nether Y Level Override", (Object)29, "Exploits.Nether.NetherYLevel", "Adjust the Y Level of the nether, useful for custom world generators.", "", 0), 
    ExcludeNetherWorldFromHeightCheck(29, new String[0], "Exclude These Worlds From Height Check", (Object)29, "Exploits.Nether.ExcludeNetherWorldFromHeightCheck", "Adding a nether world here will exclude it from the height check..  This should only ever be used if you have a nether world that has a non vanilla nether ceiling height, eg maybe bSkyblockNether's.  This will ONLY affect a nether world, no effect if the world is not a nether!", "", 0, false), 
    RemoveBooksNotMatchingCharset(4, Boolean.valueOf(true), "Invalid Book Protection", (Object)"< 1.15", "Exploits.BookExploit.RemoveBooksNotMatchingCharset", "Automatically delete any written book that does not match the charset specified in the configuration (and if the author is NOT on the whitelist).  This exploit is used to create books full of garbage characters that will increase the size of a chunk past what the server will save.  It prevents a chunk from being properly saved and allows players to dupe.", "", 0), 
    ValidCharset(4, "US-ASCII", "Valid Charset", (Object)4, "Exploits.BookExploit.ValidCharset", "This is the currently set character set that IllegalStack compares sign and book text to, if you have book/sign protections enabled.   Any character that is NOT part of this charset is considered illegal and helps find exploited books and signs.  If you need to change this value a list of valid character sets can be found here: https://docs.oracle.com/javase/7/docs/technotes/guides/intl/encoding.doc.html", "", 0), 
    BookAuthorWhitelist(4, new String[0], "Book Author Whitelist", (Object)4, "Exploits.BookExploit.BookAuthorWhitelist", "Any player names added to this list will bypass all book creation restrictions.", "", 0, false), 
    PageCountThreshold(4, Integer.valueOf(5), "Page Count Threshold", (Object)4, "Exploits.BookExploit.PageCountThreshold", "Number of pages containing Illegal Characters that can be found per book before it is flagged as illegal", "", 0), 
    LimitNumberOfPages(4, Integer.valueOf(0), "Page Number Limit", (Object)4, "Exploits.BookExploit.LimitNumberOfPages", "Maximum number of pages a book can contain, if this is set to any number above ZERO then the book will be removed if it has more than the value set.  Eg setting this to 5 will remove any book with 6 or more pages regardless of the book's contents.", "", 0), 
    DestroyBadSignsonChunkLoad(5, Boolean.valueOf(false), "Destroy Bad Signs on Chunk Load", (Object)"ALL", "Exploits.SignExploit.DestroyBadSignsOnChunkLoad", "Check chunks when they're first loaded for signs that have non standard characters (usually from a hacked client) which are used to exploit the save state glitch like the book dupe, and to prevent players from being able to log in while in that chunk (sign banning)..   You should ONLY enable this protection if you know you have chunks with bad signs, as it will use resources checking every block for signs.", "", 0), 
    RemoveOverstackedItems(6, Boolean.valueOf(true), "Remove Overstacked Items", (Object)"ALL", "Exploits.OverStack.RemoveOverstackedItems", "Detects and removes items that have amounts larger than the vanilla stack size.", "", 0), 
    IllegalStackMode(6, Boolean.valueOf(true), "Whitelist Mode", (Object)6, "Exploits.OverStack.StackWhiteListMode", "If TRUE this list is a whitelist, if FALSE this list is a blacklist.", "", 0), 
    AllowStack(6, new String[] { "POTION" }, "Overstackable Items", (Object)6, "Exploits.OverStack.AllowStack", "Items added to this list can be larger than the vanilla stack sizes, ie Potions/Ender Pearls", "", 0, false), 
    PreventOverStackedItemInHoppers(6, Boolean.valueOf(true), "Remove Overstacked Items in Hoppers", (Object)6, "Exploits.OverStack.PreventOverStackedItemInHoppers", "Removes overstacked items if they are found inside hoppers, this can be turned off safely if you do not have players with large stored amounts of overstacked items... If off players can use hoppers to extract items from a large stack one by one.", "", 0), 
    FixOverstackedItemInstead(6, Boolean.valueOf(false), "Fix Illegal Stacks", (Object)6, "Exploits.OverStack.FixOverstackedItemInstead", "Instead of removing the entire stack, set the stack to the maximum stack size for that item type.", "", 0), 
    AllowStackForGroup(6, new String[0], "Overstackable Items Per Group", (Object)6, "Exploits.OverStack.GroupStack", "Items added to this list will be allowed for players with the IllegalStack.Overstack permission. (You can add a * here to allow players with this permission to overstack ANY item.", "", 0, false), 
    RemoveItemTypes(6, new String[0], "Remove items of Type", (Object)6, "Exploits.OverStack.RemoveItemsOfType", "Item types (eg STRUCTURE_BLOCK) added to this list will be removed if found in a players inventory, useful if players on your server have obtained blocks you do not wish for them to have such as Bedrock", "", 0, false), 
    FixIllegalEnchantmentLevels(25, Boolean.valueOf(false), "Fix Illegal Enchantment Levels", (Object)"ALL", "Exploits.Enchants.FixIllegalEnchants", "Will correct any enchantment level found that is larger than vanilla minecraft allows.", "", 0), 
    CustomEnchantOverride(25, new String[0], "Enchantment Override", (Object)25, "Exploits.Enchants.CustomEnchantOverride", "Allows for adjusting of a given enchantments max level.  Meaning if you add Sharpness.10 to this list then only items with sharpness 11 and above will be removed.  *NOTE* this has no other affect on other enchants.", "", 0, false), 
    EnchantedItemWhitelist(25, new String[0], "Item Whitelist", (Object)25, "Exploits.Enchants.EnchantedItemWhitelist", "Will skip fixing any item exactly matching the type,name and lore.", "", 2, false), 
    OnlyFunctionInWorlds(25, new String[0], "Worlds To Check", (Object)25, "Exploits.Enchants.OnlyFunctionInWorlds", "Will ONLY check for IllegalEnchantments in the worlds listed, if this list is empty all worlds are checked by default.", "", 2, false), 
    AllowBypass(25, Boolean.valueOf(false), "Allow Permission Bypass", (Object)25, "Exploits.Enchants.AllowBypass", "Will allow any player with the illegalstack.enchantbypass permission to bypass the enchantment level check (defaults to OP)..  Note if a player is given the item and does not have the permission it's enchantments will still be removed.", "", 2), 
    RemoveUnbreakableFlag(25, Boolean.valueOf(false), "Remove Unbreakable flag from items", (Object)25, "Exploits.Enchants.RemoveUnbreakableFlag", "Will remove the Unbreakable flag from items held by players (unless they have the bypass permission).", "", 0), 
    RemoveCustomAttributes(25, Boolean.valueOf(false), "Remove Custom Attribute Modifiers", (Object)25, "Exploits.Enchants.RemoveCustomAttributes", "Will remove ALL custom attributes found on items held by players (unless they have the bypass permission).  This is useful for getting rid of sticks with +1000 damage or insta death helmets that have been previously cheated in.  *NOTE*  If you're running < 1.13 this protection requires NbtAPI 2.1.0+ ", "", 2), 
    DestroyIllegallyEnchantedItemsInstead(25, Boolean.valueOf(false), "Destroy Items Instead of Fixing", (Object)25, "Exploits.Enchants.DestroyIllegallyEnchantedItemsInstead", "Instead of fixing the item destroy it instead", "", 0), 
    BlockLoopedDroppers(32, Boolean.valueOf(false), "Block Looped Droppers", (Object)"ALL", "Exploits.DropperDupe.BlockLoopedDroppers", "Prevent Dropper/Dispensers from feeding items back and forth", "", 0), 
    PreventRNGEnchant(34, Boolean.valueOf(true), "Prevent RNG Enchant", (Object)"> 1.9", "Exploits.RNGEnchant.PreventRNGEnchant", "Prevents an exploit that allowed players to crack the random enchantment seed, allowing them to pick exactly which enchantments they want on an item.", "", 0), 
    PreventLootingExploit(50, Boolean.valueOf(true), "Prevent Looting Exploit", (Object)"ALL", "Exploits.Looting.PreventLootingExploit", "Prevents an exploit that allows players to use ranged weapons such as bows or crossbows to enable looting by holding a looting sword in their offhand.", "", 0), 
    PreventVexTrapping(55, Boolean.valueOf(false), "Prevent Vex Trapping", (Object)"> 1.11", "UserRequested.Mobs.PreventVexTrapping", "Prevents vexes from getting trapped in minecarts/boats, typically used for raid farms.   User Requested feature.", "", 2), 
    PreventRecordDupe(61, Boolean.valueOf(true), "Prevent Record Dupe", (Object)"ALL", "Exploits.RecordDupe", "Prevents an exploit using tnt, a skeleton and a pit full of creepers, used to mass farm records all at once.", "", 0), 
    PreventRailDupe(8, Boolean.valueOf(true), "Destroy Rail / Carpet Dupers", (Object)"1.12/1.13/1.14/1.15/1.16/1.17/1.18/1.19/1.20", "Exploits.Other.PreventRailDupe", "Prevent redstone machines designed to dupe carpets and rails, these items are usually duped to provide infinite fuel for furnaces or to sell for in game money in shops.", "", 0), 
    PreventNestedShulkers(10, Boolean.valueOf(true), "Prevent Nested Shulker Boxes", (Object)"> 1.11", "Exploits.Other.PreventNestedShulkers", "Prevent players from putting shulker boxes inside other shulker boxes, this exploit leads to pretty much infinte storage.", "", 0), 
    DisableChestsOnMobs(27, Boolean.valueOf(true), "Disable Chests on Mobs", (Object)"< 1.16", "Exploits.Other.DisableChestsOnMobs", "Prevents players from using or adding chests to Llamas, Donkeys, Horses etc.  Used to prevent players with hacked clients from duping useing these creatures.", "", 0), 
    DisableRidingExploitableMobs(27, Boolean.valueOf(true), "Disable Riding/Taming of Mobs with chests", (Object)27, "Exploits.Other.DisableRidingExploitableMobs", "Prevents players from being able to ride or tame a creature that can be equipped with a chest.", "", 0), 
    PunishForChestsOnMobs(27, Boolean.valueOf(false), "Violently Punish Repeat Offenders", (Object)27, "Exploits.Other.PunishForChestsOnMobs", "Enabling this option will punish any player who attempts to place a chest on a chested animal, the animal will be destroyed, the player's inventory will be cleared and the player will be kicked from the server.", "", 0), 
    PreventInvalidPotions(35, Boolean.valueOf(true), "Prevent Invalid Potions", (Object)"> 1.11", "Exploits.Other.PreventInvalidPotions", "Prevents non-opped players from possessing invalid / uncraftable potions.  Typically these are used for malicious purposes on creative servers such as potions of instant death", "", 0), 
    PreventInfiniteElytraFlight(36, Boolean.valueOf(true), "Prevent Infinite Elytra Flight", (Object)"1.9, 1.10, 1.11, 1.12, 1.13, 1.14, 1.15, 1.16, 1.17", "Exploits.Other.PreventInvalidElytraFlight", "Prevents players from using a glitch that grants unlimited elytra flight time without rockets,  This exploit allows the player to ascend vertically starting at the max build height until they decide to start descending or their elytra breaks.", "", 0), 
    PreventItemSwapLagExploit(37, Boolean.valueOf(true), "Prevent Item Swap Lag Exploit", (Object)"> 1.9", "Exploits.Other.PreventItemSwapLagExploit", "Prevents players from spamming the server with held item swaps creating lag on the server.", "", 0), 
    PreventPearlGlassPhasing(38, Boolean.valueOf(true), "Prevent Enderpearl Glass Phasing", (Object)"> 1.9", "Exploits.Teleport.PearlPhasing", "Prevents players from using enderpearls to phase through glass blocks.", "", 0), 
    TeleportCorrectionNotify(38, Boolean.valueOf(false), "Notify of teleport corrections", (Object)38, "Exploit.Teleport.CorrectionNotify", "If set to true the plugin will notify staff whenever a correction to a teleport is made due to ender pearl phasing detection, this is off by default as it can be spammy.", "", 0), 
    PreventArmorStandLagMachine(39, Boolean.valueOf(true), "Prevent Armor Stand Lag Machine", (Object)"> 1.11", "Exploit.LagMachines.ArmorStand", "Prevents pistons from lifting armor stands straight up then dropping them down, typically used to construct lag machines.", "", 0), 
    PreventEndCrystalLagMachine(43, Boolean.valueOf(true), "Prevent End Crystal Lag Machine", (Object)"> 1.11", "Exploit.LagMachines.End Crystal", "Prevents pistons pushing end crystals into a huge pile, typically used to construct lag machines.", "", 0), 
    PreventCommandsInBed(47, Boolean.valueOf(true), "Prevent Commands While In Bed", (Object)"ALL", "Exploits.Other.PreventCommandsInBed", "Prevent players from being able to use main.java.me.dniym.commands while in bed.  This has been linked to a serious exploit where not all events fire properly while a player is in bed, one huge exploit with this is players can get any item out of a GUI if they can open it while sleeping.", "", 0), 
    PreventBedExplosions(56, Boolean.valueOf(true), "Prevent Bed Explosions", (Object)"ALL", "Exploits.Other.PreventBedExplosions", "Prevent players from using beds in the end/nether as cheap explosives for PVP and destroying blocks.", "", 0), 
    PreventSpawnEggsOnSpawners(59, Boolean.valueOf(true), "Prevent Using Spawn Eggs On Spawners", (Object)"> 1.13", "Misc.Spawners.PreventSpawnEggsOnSpawners", "Prevent non opped players from being able to use spawn eggs on spawners to change the spawned creature type.", "", 0), 
    BlockCMIShulkerStacking(10, Boolean.valueOf(true), "CMI Shulker Box Fix", (Object)"ALL", "Exploits.3rdParty.BlockCMIShulkerStacking", "The CMI plugin offers a feature that allows a shulker box to be opened without being placed.  Since this is not an actual shulker box it allows players to put shulkers inside shulkers without any exploit.  This setting prevents that behavior.", "", 0), 
    PreventItemFramePistonDupe(13, Boolean.valueOf(true), "Prevent Item Frame / Piston Dupe", (Object)"1.12", "Exploits.1_12_Exploits.PreventItemFramePistonDupe", "Prevents item frames from duping items when broken with pistons.", "", 0), 
    PreventRecipeDupe(9, Boolean.valueOf(true), "Prevent Recipe Book Dupe", (Object)"1.12", "Exploits.1_12_Exploits.PreventRecipeDupe", "This dupe was around when the recipe book was first introduced to minecraft, it involved dropping an item then spam crafting an item (like a crafting bench), would result in huge over stacks of items", "", 0), 
    PreventShulkerCrash(62, Boolean.valueOf(true), "Prevent 1.12 Shulker Crash", (Object)"1.12", "Exploits.ShulkerCrash", "Prevents players from using a dispenser to place a shulker above the max build height, crasing the server", "", 0), 
    PreventVillagerSwimExploit(18, Boolean.valueOf(true), "Prevent Villager Trade Swim Exploit", (Object)"1.13", "Exploits.1_13_Exploits.PreventVillagerSwimExploit", "Prevents players from exploiting a bug with the new villager trade mechanics that would cause them to constantly reduce their prices just by the player opening/closing the trade menu while the merchant was swimming.", "", 0), 
    PreventExcessiveFireworkExploit(32, Boolean.valueOf(true), "Prevent Firework from having an excessive number of effects", (Object)"1.13", "Exploits.1_13_Exploits.PreventExcessiveFireworkExploit", "Detects fireworks which have an excessive number of effects.", "", 0), 
    SilkTouchBookExploit(28, Boolean.valueOf(true), "Block Silk Touch Book Exploit", (Object)"1.14", "Exploits.1_14_Exploits.Misc.BlockSilkTouchBookExploit", "Prevents players from using a Silk Touch book (in hand) to break blocks as if they were using a silk touch tool.", "", 0), 
    PreventFoodDupe(31, Boolean.valueOf(true), "Prevent Food/Consumable Dupe Glitch", (Object)"1.14.4", "Exploits.1_14_Exploits.Misc.PreventFoodDupe", "Stops the 1.14.4 consumable / food dupe exploit.", "", 0), 
    PreventVibratingBlocks(40, Boolean.valueOf(true), "Prevent Vibrating Block Exploit", (Object)"1.14", "Exploits.1_14_Exploits.Entities.VibratingBlockExploit", "Prevents Falling blocks from getting trapped in a state where they constantly update causing crops to grow like a zero tick farm.", "", 0), 
    PreventPiglinDupe(57, Boolean.valueOf(true), "Prevent Piglin Dupe", (Object)"1.16 / 1.16.1 / 1.16.2", "Exploits.1_16_Exploits.Dupes.PreventPiglinDupe", "Prevents piglins from being abused to duplicate items while bartering (does not affect paper)", "", 0), 
    PreventShulkerCrash2(63, Boolean.valueOf(true), "Prevent Shulker Crash w/ Flint and steel", (Object)"1.16", "Exploits.ShulkerCrash2", "Prevents players from using a downward facing dispenser with flint and steel to crash the server.", "", 0), 
    VillagerTradeCheesing(19, Boolean.valueOf(true), "Prevent Villager Trade Cheesing", (Object)"1.14 / 1.15 / 1.16 / 1.17 / 1.18 / 1.19 / 1.20", "Exploits.1_14_Exploits.Traders.BlockVillagerTradeCheesing", "Prevents players from placing / breaking a villagers work station over and over which forces them to get new trades, typically people abuse this to make sure they get specific enchantments or items from a villager rather than it being a random mechanic.", "", 0), 
    VillagerRestockTime(19, Integer.valueOf(10), "Minimum Restock Time (Minutes)", (Object)19, "Exploits.1_14_Exploits.Traders.VillagerRestockTime", "Sets the minimum number of minutes that a villager is allowed to restock trades.. NOTE* This is in real life minutes, and any changes to the in game time will be ignored, meaning if players trade with a villager then go to sleep to advance the time, they will not normally restock the next morning.", "", 0), 
    ZombieVillagerTransformChance(19, Integer.valueOf(65), "Villager Zombification Chance", (Object)19, "Exploits.1_14_Exploits.Traders.ZombieVillagerTransformChance", "Allows you to lower the chance a Villager will become a Zombie Villager if infected.   This is 100% on Difficulty Hard in vanilla..  This allows players to infect/cure villagers over and over to cheapen their trades.   Setting this to a value less than 100 will cause such players to risk loosing the villager instead of being able to cheese the trades easily. **(Only really matters if your server difficulty is set to HARD)** *If set to zero this setting will totally prevent conversion.", "", 0), 
    PreventCactusDupe(12, Boolean.valueOf(true), "Prevent Zero Tick Exploits", (Object)"1.13 / 1.14 / 1.15", "Exploits.Other.PreventZeroTickExploit", "Breaks redstone machines that eploit a game mechanic that causes cacti and other growable blocks grow much faster than normal.", "", 0), 
    PreventTripwireDupe(46, Boolean.valueOf(true), "Prevent Tripwire Dupe", (Object)"1.15 / 1.16 / 1.17 / 1.18 / 1.19 / 1.20", "Exploits.1_15_Exploits.Dupes.PreventTripwireDupe", "Prevents players from using trapdoors to dupe tripwire hooks.", "", 0), 
    PreventStringDupe(46, Boolean.valueOf(true), "Prevent String Duping", (Object)46, "Exploits.1_15_Exploits.Dupes.PreventStringDupe", "Prevents water from being used to trigger a string duplication glitch.", "", 0), 
    PreventZombieItemPickup(14, Boolean.valueOf(false), "Prevent Item Pick By Zombies", (Object)"ALL", "UserRequested.Mobs.PreventZombieItemPickup", "Prevents zombies from picking up items normally, this was used to prevent the drowned dupe and is off by default, left in as it was requested by a user.", "", 2), 
    PreventCobbleGenerators(45, Boolean.valueOf(false), "Prevent Cobblestone Generators", (Object)"ALL", "UserRequested.Cobble.PreventCobbleGenerators", "Prevents lava and water from creating cobblestone when they flow into each other.", "", 2), 
    SpawnerReset(33, Boolean.valueOf(false), "Force Spawner Resets", (Object)"> 1.12", "UserRequested.Spawners.SpawnerReset", "Options for resetting spawners of a specific type", "", 2), 
    ResetSpawnersOfType(33, new String[0], "Force Spawner Reset on Mine", (Object)33, "UserRequested.Spawners.ResetSpawnersOfType", "Resets a spawner of a given <Entity_Type> to a pig spawner if mined, only really useful if you have a silk spawner plugin and some specific spawners in the world that you don't want to allow players to mine.", "", 2, false), 
    ResetSpawnersOfTypeOnSpawn(33, new String[0], "Reset Spawners On Spawn", (Object)33, "UserRequested.Spawners.ResetSpawnersOfTypeOnSpawn", "Resets a spawner of the listed <Entity_Type> to a pig spawner when it tries to spawn a creature.  Useful for eradicating villager/iron_golem/wither spawners if they got set up on your server.", "", 2, false), 
    RemoveItemsMatchingName(23, Boolean.valueOf(false), "Remove Items With Specific Names", (Object)"ALL", "UserRequested.ItemRemoval.RemoveItemsMatchingName", "If this setting is set to TRUE, any item matching the name will be destroyed, useful if you have items taken out of GUI's due to another plugins bug.   OFF by default (User Requested Feature)", "", 2), 
    ItemNamesToRemove(23, new String[0], "Item Names To Match", (Object)23, "UserRequested.ItemRemoval.ItemNamesToRemove", "Add item names to this list and if RemoveItemsMatchingName is true, they will be removed like an illegal stacked item would be.", "", 2, false), 
    ItemLoresToRemove(23, new String[0], "Item Lores To Match", (Object)23, "UserRequested.ItemRemoval.ItemLoresToRemove", "Add any lores that identify items you wish to have removed, such as if players were able to get items out of a shop plugin illegally and IllegalStack will remove these items once detected.", "", 2, false), 
    NameLoreStrictMatchMode(23, Boolean.valueOf(false), "Match lore | name exactly", (Object)23, "UserRequested.ItemRemoval.NameLoreStrictMatchMode", "If this value is true, then the item name or lore line must EXACTLY match including color codes, when set to false as long as the text is included in the lore or name a match will be detected.", "", 2), 
    BlockEnchantingInstead(23, Boolean.valueOf(false), "Block Enchants Instead", (Object)23, "UserRequested.ItemRemoval.BlockEnchantingInstead", "If this value is true then instead of removing the named/lore matched item prevent players from enchanting this item.", "", 2), 
    BlockRepairsInstead(23, Boolean.valueOf(false), "Block Repairs Instead", (Object)23, "UserRequested.ItemRemoval.BlockRepairsInstead", "If this value is true then instead of removing the named/lore matched item prevent players from repairing this item.", "", 2), 
    NotifyInsteadOfBlockExploits(26, new String[0], "Notify ONLY Instead Of Block", (Object)"ALL", "UserRequested.Misc.NotifyInsteadOfBlock", "Any protections added to this list will NOT be blocked, however notifications will still be sent.   Caution: This may produce a fair amount of spam for some protections", "", 2, false), 
    BlockBadItemsFromCreativeTab(30, Boolean.valueOf(false), "Block Bad Items From Creative Tab", (Object)"> 1.12", "UserRequested.Obscure.BlockBadItemsFromCreativeTab", "Prevents players from giving themselves items in a single player world with metadata into a server if they have access to GMC.   This exploit allows players to create items not normally obtainable through regular /GMC such as sticks that give 5000 health when held... NOTE: this fix requires ProtocolLib to be installed to work!", "", 2), 
    DestroyInvalidShulkers(31, Boolean.valueOf(false), "Destroy Client Crashing Shulkers", (Object)"> 1.11", "UserRequested.Obscure.HackedShulker.DestroyInvalidShulkers", "Destroys Shulker boxes created by hacked clients that are used to ban players (Book ban variation) **NOTE** Requires NBT API 2.0.0 (in all spigot versions) to work!!", "", 2), 
    CheckGroundForBadShulkerAtLogin(31, Boolean.valueOf(false), "Remove Bad Shulkers on Ground", (Object)31, "UserRequested.Obscure.HackedShulker.CheckGroundForBadShulkerAtLogin", "Removes any dropped shulker boxes in the world found when a player logs in that contain invalid client crashing data.  You should ONLY enable this protection if you know you have areas with bad shulkers in a chunk.  This protection will turn itself off each time the server restarts. **NOTE** Requires NBT API 2.0.0 to work!!", "", 2), 
    IgnoreAllHopperChecks(42, Boolean.valueOf(false), "Ignore ALL Hopper Checks", (Object)"ALL", "UserRequested.Obscure.HopperCheck.IgnoreAllHopperChecks", "Forces the plugin to Ignore any item or exploit involving a hopper.. WARNING this should only ever be enabled if you are absolutely sure you know what you are doing as it could open up the door to big problems with players being able to xfer duped items, or even allowing them to dupe in specific instances.  Please contact the plugin's author (dNiym) if you even THINK you need to turn this on.", "", 2), 
    RemoveAllRenamedItems(44, Boolean.valueOf(false), "Remove ALL renamed items", (Object)"ALL", "UserRequested.Obsure.Misc.RemoveAllRenamedItems", "Removes any item that has been renamed found on any user without the IllegalStack.RenameBypass permission.", "", 2), 
    DisableBookWriting(53, Boolean.valueOf(false), "Disable ALL Book Editing", (Object)"ALL", "Exploits.BookExploit.DisableBookWriting", "Disable ALL player book writing, any book and quill that is edited (by a player not on the BookAuthorWhiteList) will be removed and a message sent to the player.  This option is off by default and was a user requested feature.", "", 2), 
    PreventHeadInsideBlock(54, Boolean.valueOf(false), "PreventHeadInsideBlock", (Object)"ALL", "Exploits.MineCart.PreventHeadInsideBlocks", "Kicks a user off/out of a vehicle if they enter a block while inside a vehicle.", "", 2), 
    AlsoPreventHeadInside(54, new String[] { "COMPOSTER" }, "Also Prevent Players Heads Inside", (Object)54, "Exploits.Minecart.AlsoPreventHeadInside", "Breaks a block if a players head gets glitched into it, typically used for blocks that can be abused to xray.  EG leaves/composters", "", 2, false), 
    IgnoreAllShulkerPlaceChecks(58, Boolean.valueOf(false), "Ignore ALL Shulker Place Checks", (Object)"> 1.11", "UserRequested.Obscure.IgnoreAllShulkerPlaceChecks", "Forces the plugin to Ignore any shulker place event. This will disable removal of stacked items when a shulker is placed", "", 2), 
    DamagePlayersAboveNether(60, Boolean.valueOf(false), "Damage Players Above Nether", (Object)"ALL", "UserRequested.NetherDamage.DamagePlayersAboveNether", "If this option is enabled, players will be allowed on top of the nether however they will take damage over time as long as they remain on top of the nether.", "", 2), 
    AboveNetherDamageDelay(60, Integer.valueOf(2), "Damage Delay", (Object)60, "UserRequested.NetherDamage.DamageDelay", "Amount of time in seconds to apply damage to a player who is above the nether ceiling.", "", 2), 
    AboveNetherDamageAmount(60, Integer.valueOf(2), "Damage Amount", (Object)60, "UserRequested.NetherDamage.DamageAmount", "Amount of damage to give to a player who is above the nether ceiling.", "", 2);
    
    private static final Logger LOGGER;
    private Object defaultValue;
    private boolean enabled;
    private String txtValue;
    private int intValue;
    private HashSet<String> txtSet;
    private String serverVersion;
    private int protId;
    private int parentId;
    private boolean nukeApples;
    private String displayName;
    private String version;
    private String description;
    private String configPath;
    private String command;
    private boolean isList;
    private int catId;
    private boolean relevant;
    
    private Protections(final int id, final String[] array, final String dname, final Object ver, final String path, final String desc, final String cmd, final int catId, final boolean relevant) {
        this.defaultValue = null;
        this.enabled = false;
        this.txtValue = "";
        this.intValue = -1;
        this.txtSet = new HashSet<String>();
        this.serverVersion = "";
        this.protId = -1;
        this.parentId = 0;
        this.nukeApples = false;
        this.version = "";
        this.description = "";
        this.command = "";
        this.isList = false;
        this.catId = 0;
        this.relevant = false;
        this.defaultValue = new HashSet();
        for (final String value : array) {
            ((HashSet)this.defaultValue).add(value);
        }
        this.isList = true;
        this.setCatId(catId);
        this.setTxtSet(new HashSet<String>());
        for (final String s : array) {
            this.getTxtSet().add(s);
        }
        this.setBasics(id, ver, dname, desc, path, cmd);
    }
    
    private Protections(final int id, final Integer intVal, final String dname, final Object ver, final String path, final String desc, final String cmd, final int catId) {
        this.defaultValue = null;
        this.enabled = false;
        this.txtValue = "";
        this.intValue = -1;
        this.txtSet = new HashSet<String>();
        this.serverVersion = "";
        this.protId = -1;
        this.parentId = 0;
        this.nukeApples = false;
        this.version = "";
        this.description = "";
        this.command = "";
        this.isList = false;
        this.catId = 0;
        this.relevant = false;
        this.defaultValue = intVal;
        this.setCatId(catId);
        this.setIntValue(intVal);
        this.setBasics(id, ver, dname, desc, path, cmd);
    }
    
    private Protections(final int id, final Boolean value, final String dname, final Object ver, final String path, final String desc, final String cmd, final int catId) {
        this.defaultValue = null;
        this.enabled = false;
        this.txtValue = "";
        this.intValue = -1;
        this.txtSet = new HashSet<String>();
        this.serverVersion = "";
        this.protId = -1;
        this.parentId = 0;
        this.nukeApples = false;
        this.version = "";
        this.description = "";
        this.command = "";
        this.isList = false;
        this.catId = 0;
        this.relevant = false;
        this.setDefaultValue(this.defaultValue = value);
        this.setCatId(catId);
        this.enabled = value;
        this.setBasics(id, ver, dname, desc, path, cmd);
    }
    
    private Protections(final int id, final String setting, final String dname, final Object ver, final String path, final String desc, final String cmd, final int catId) {
        this.defaultValue = null;
        this.enabled = false;
        this.txtValue = "";
        this.intValue = -1;
        this.txtSet = new HashSet<String>();
        this.serverVersion = "";
        this.protId = -1;
        this.parentId = 0;
        this.nukeApples = false;
        this.version = "";
        this.description = "";
        this.command = "";
        this.isList = false;
        this.catId = 0;
        this.relevant = false;
        this.defaultValue = setting;
        this.setCatId(catId);
        this.setTxtValue(setting);
        this.setBasics(id, ver, dname, desc, path, cmd);
    }
    
    public static Protections getProtection(final String enumName) {
        for (final Protections p : values()) {
            if (p.name().equalsIgnoreCase(enumName)) {
                return p;
            }
            if (p.getConfigPath().contains(enumName)) {
                return p;
            }
        }
        return null;
    }
    
    public static void update() {
        for (final Protections p : values()) {
            if (p.isList) {
                final List<String> cVal = IllegalStack.getPlugin().getConfig().getStringList(p.getConfigPath());
                p.txtSet.clear();
                p.txtSet.addAll((Collection<?>)cVal);
            }
            else if (p.intValue >= 0) {
                p.intValue = IllegalStack.getPlugin().getConfig().getInt(p.getConfigPath());
            }
            else if (p.txtValue != null && !p.txtValue.isEmpty()) {
                p.txtValue = IllegalStack.getPlugin().getConfig().getString(p.getConfigPath());
            }
            else {
                p.enabled = IllegalStack.getPlugin().getConfig().getBoolean(p.getConfigPath());
            }
            if ((p == Protections.DestroyBadSignsonChunkLoad || p == Protections.RemoveExistingGlitchedMinecarts || p == Protections.CheckGroundForBadShulkerAtLogin) && p.enabled) {
                Protections.LOGGER.warn("You have the protection {} set to TRUE in your configuration.  This protection is intended to be a temporary setting and should not be left enabled!  Doing so causes IllegalStack to check all chunks whenever they are loaded which can create un-needed server load, and potentially cause other server issues.", (Object)p.configPath);
                IllegalStack.getPlugin().getConfig().set(p.getConfigPath(), (Object)false);
            }
        }
    }
    
    public static Protections findByConfig(final String key) {
        for (final Protections p : values()) {
            if (p.getConfigPath().equals(key)) {
                return p;
            }
        }
        return null;
    }
    
    public static Protections getParentByChild(final Protections child) {
        for (final Protections p : values()) {
            if (p.getProtId() == child.getParentId()) {
                return p;
            }
        }
        return null;
    }
    
    public static HashMap<Protections, Boolean> getRelevantTo(final String ver) {
        final HashMap<Protections, Boolean> relevant = new HashMap<Protections, Boolean>();
        for (final Protections p : values()) {
            if (p.getCommand().isEmpty()) {
                if (p.isRelevantToVersion(ver)) {
                    relevant.put(p, true);
                    for (final Protections child : p.getChildren()) {
                        relevant.put(child, true);
                    }
                }
                else if (!p.version.isEmpty()) {
                    relevant.put(p, false);
                    for (final Protections child : p.getChildren()) {
                        relevant.put(child, false);
                    }
                }
            }
        }
        return relevant;
    }
    
    public static void fixEnchants(final Player player) {
        final ItemStack itemStack = player.getInventory().getItemInMainHand();
        NBTStuff.checkForBadCustomData(itemStack, player, true);
        if (itemStack == null) {
            player.sendMessage(Msg.StaffNoItem.getValue());
            return;
        }
        if (itemStack.getEnchantments().isEmpty()) {
            player.sendMessage(Msg.StaffNoEnchants.getValue());
            return;
        }
        final HashSet<Enchantment> replace = new HashSet<Enchantment>();
        for (final Enchantment enchantment : itemStack.getEnchantments().keySet()) {
            if (itemStack.getEnchantmentLevel(enchantment) > enchantment.getMaxLevel()) {
                if (enchantment.canEnchantItem(itemStack)) {
                    player.sendMessage(Msg.IllegalEnchantLevel.getValue(player, itemStack, enchantment));
                }
                else {
                    player.sendMessage(Msg.IllegalEnchantType.getValue(player, itemStack, enchantment));
                }
                replace.add(enchantment);
            }
            else {
                if (enchantment.canEnchantItem(itemStack)) {
                    continue;
                }
                replace.add(enchantment);
                player.sendMessage(Msg.IllegalEnchantType.getValue(player, itemStack, enchantment));
            }
        }
        for (final Enchantment removeEnchantment : replace) {
            itemStack.removeEnchantment(removeEnchantment);
            if (removeEnchantment.canEnchantItem(itemStack)) {
                itemStack.addEnchantment(removeEnchantment, removeEnchantment.getMaxLevel());
                player.sendMessage(Msg.StaffEnchantFixed.getValue(player, itemStack, removeEnchantment));
            }
        }
        if (replace.isEmpty()) {
            player.sendMessage(Msg.StaffEnchantNotFixed.getValue());
        }
    }
    
    public Object getConfigValue() {
        if (this.isList) {
            return this.getTxtSet();
        }
        if (this.txtValue != null && !this.txtValue.isEmpty()) {
            return this.txtValue;
        }
        if (this.intValue != -1) {
            return this.intValue;
        }
        return this.enabled;
    }
    
    public Object getDefaultValue() {
        if (this.defaultValue instanceof HashSet) {
            return this.defaultValue;
        }
        if (this.defaultValue instanceof String) {
            return this.defaultValue;
        }
        if (this.defaultValue instanceof Integer) {
            return this.defaultValue;
        }
        return this.defaultValue;
    }
    
    public void setDefaultValue(final Object defaultValue) {
        this.defaultValue = defaultValue;
    }
    
    public String findValue() {
        String retVal = "[ ]";
        if (this.isList) {
            retVal = "[";
            for (final String v : this.getTxtSet()) {
                retVal = retVal + v + ", ";
            }
            if (this.getTxtSet().isEmpty()) {
                retVal += "NONE SET";
            }
            retVal = retVal.trim() + "]";
        }
        else if (this.intValue != -1) {
            retVal = "" + this.intValue;
        }
        else if (!this.txtValue.isEmpty()) {
            retVal = this.txtValue;
        }
        else if (this.enabled) {
            retVal = ChatColor.GREEN + " ENABLED ";
        }
        else if (!this.enabled) {
            retVal = ChatColor.DARK_RED + "DISABLED ";
        }
        return retVal;
    }
    
    private void setBasics(final int id, final Object ver, final String dname, final String desc, final String path, final String cmd) {
        if (ver instanceof String) {
            this.setVersion((String)ver);
        }
        else {
            this.setParentId((int)ver);
        }
        this.setDisplayName(dname);
        this.setDescription(desc);
        this.setConfigPath(path);
        this.protId = id;
        this.setCommand(cmd);
        this.relevant = this.isRelevantToVersion(this.getServerVersion());
    }
    
    public boolean isEnabled(final Object obj) {
        final World wld = this.getWorldFromObj(obj);
        return this.isEnabled() && (wld == null || !this.isDisabledInWorld(wld));
    }
    
    World getWorldFromObj(final Object obj) {
        if (obj instanceof World) {
            return (World)obj;
        }
        if (obj instanceof Player) {
            return ((Player)obj).getWorld();
        }
        if (obj instanceof Inventory) {
            final Inventory inv = (Inventory)obj;
            final Location loc = inv.getLocation();
            if (loc == null) {
                if (!inv.getViewers().isEmpty()) {
                    if (inv.getViewers().get(0).getLocation() != null) {
                        return inv.getViewers().get(0).getWorld();
                    }
                }
                else {
                    if (inv.getHolder() instanceof Player) {
                        final Player p = (Player)inv.getHolder();
                        if (p != null) {
                            return p.getWorld();
                        }
                    }
                    if (inv.getHolder() instanceof BlockInventoryHolder) {
                        final BlockInventoryHolder bi = (BlockInventoryHolder)inv.getHolder();
                        if (bi != null) {
                            final Block b = bi.getBlock();
                            return b.getWorld();
                        }
                    }
                }
                return null;
            }
            return ((Inventory)obj).getLocation().getWorld();
        }
        else {
            if (obj instanceof Location) {
                return ((Location)obj).getWorld();
            }
            if (obj instanceof Container) {
                return ((Container)obj).getWorld();
            }
            return null;
        }
    }
    
    public boolean isDisabledInWorld(final World wld) {
        return Protections.DisableInWorlds.isWhitelisted(wld.getName());
    }
    
    @Deprecated
    public boolean isEnabled() {
        if (this.getVersion().isEmpty()) {
            return this.enabled;
        }
        return this.relevant && this.enabled;
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    private String getServerVersion() {
        if (this.serverVersion == "") {
            String version = IllegalStack.getPlugin().getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3];
            version = IllegalStack.getString(version);
            if (version.equalsIgnoreCase("v1_15_R1")) {
                version = IllegalStack.getPlugin().getServer().getVersion().split(" ")[2];
                if (version.contains(" ")) {
                    version = version.replace(")", "");
                    version = version.replace(".", "_");
                    final String[] ver = version.split("_");
                    version = "v" + ver[0] + "_" + ver[1] + "_R" + ver[2];
                }
            }
            this.serverVersion = version;
        }
        return this.serverVersion;
    }
    
    public boolean notifyOnly() {
        return Protections.NotifyInsteadOfBlockExploits.getTxtSet().contains(this.name());
    }
    
    public String getVersion() {
        return this.version;
    }
    
    public void setVersion(final String version) {
        this.version = version;
    }
    
    public boolean isRelevantToVersion(String serverVersion) {
        if (serverVersion.contains("_")) {
            serverVersion = serverVersion.replace("_", ".");
        }
        if (this.getVersion().isEmpty()) {
            return false;
        }
        if (this.getVersion().contains("< 1.20")) {
            return !serverVersion.contains("1.20");
        }
        if (this.getVersion().contains("< 1.19")) {
            return !serverVersion.contains("1.19") && !serverVersion.contains("1.20");
        }
        if (this.getVersion().contains("< 1.18")) {
            return !serverVersion.contains("1.18") && !serverVersion.contains("1.18") && !serverVersion.contains("1.19") && !serverVersion.contains("1.20");
        }
        if (this.getVersion().contains("< 1.17")) {
            return !serverVersion.contains("1.17") && !serverVersion.contains("1.16") && !serverVersion.contains("1.17") && !serverVersion.contains("1.18") && !serverVersion.contains("1.19") && !serverVersion.contains("1.20");
        }
        if (this.getVersion().contains("< 1.16")) {
            return !serverVersion.contains("1.16") && !serverVersion.contains("1.17") && !serverVersion.contains("1.18") && !serverVersion.contains("1.19") && !serverVersion.contains("1.20");
        }
        if (this.getVersion().contains("< 1.15")) {
            return !serverVersion.contains("1.15") && !serverVersion.contains("1.16") && !serverVersion.contains("1.17") && !serverVersion.contains("1.18") && !serverVersion.contains("1.19") && !serverVersion.contains("1.20");
        }
        if (this.getVersion().equalsIgnoreCase("1.14.4") && !serverVersion.contains("1.14.R4")) {
            return false;
        }
        if (this.getVersion().equalsIgnoreCase("1.14.3") && !serverVersion.contains("1.14.R3")) {
            return false;
        }
        if (this.getVersion().contains("ALL")) {
            return true;
        }
        if (this.getVersion().equalsIgnoreCase("1.20") && serverVersion.contains("1.20")) {
            return true;
        }
        if (this.getVersion().equalsIgnoreCase("1.19") && serverVersion.contains("1.19")) {
            return true;
        }
        if (this.getVersion().equalsIgnoreCase("1.18") && serverVersion.contains("1.18")) {
            return true;
        }
        if (this.getVersion().equalsIgnoreCase("1.17") && serverVersion.contains("1.17")) {
            return true;
        }
        if (this.getVersion().equalsIgnoreCase("1.16") && serverVersion.contains("1.16")) {
            return true;
        }
        if (this.getVersion().equalsIgnoreCase("1.15") && serverVersion.contains("1.15")) {
            return true;
        }
        if (this.getVersion().equalsIgnoreCase("1.14") && serverVersion.contains("1.14")) {
            return true;
        }
        if (this.getVersion().contains("1.14") && serverVersion.contains("1.14")) {
            return true;
        }
        if (this.getVersion().contains("1.15") && serverVersion.contains("1.15")) {
            return true;
        }
        if (this.getVersion().contains("1.16") && serverVersion.contains("1.16")) {
            return true;
        }
        if (this.getVersion().contains("1.17") && serverVersion.contains("1.17")) {
            return true;
        }
        if (this.getVersion().contains("1.18") && serverVersion.contains("1.18")) {
            return true;
        }
        if (this.getVersion().contains("1.19") && serverVersion.contains("1.19")) {
            return true;
        }
        if (this.getVersion().contains("1.20") && serverVersion.contains("1.20")) {
            return true;
        }
        if (this.getVersion().contains("> 1.12") && (serverVersion.contains("1.20") || serverVersion.contains("1.19") || serverVersion.contains("1.18") || serverVersion.contains("1.17") || serverVersion.contains("1.16") || serverVersion.contains("1.15") || serverVersion.contains("1.14") || serverVersion.contains("1.13") || serverVersion.contains("1.12"))) {
            return true;
        }
        if (this.getVersion().contains("> 1.9") && (serverVersion.contains("1.20") || serverVersion.contains("1.19") || serverVersion.contains("1.18") || serverVersion.contains("1.17") || serverVersion.contains("1.16") || serverVersion.contains("1.15") || serverVersion.contains("1.14") || serverVersion.contains("1.13") || serverVersion.contains("1.12") || serverVersion.contains("1.11") || this.serverVersion.contains("1.10") || this.serverVersion.contains("1.9"))) {
            return true;
        }
        if (this.getVersion().contains("> 1.11") && (serverVersion.contains("1.20") || serverVersion.contains("1.19") || serverVersion.contains("1.18") || serverVersion.contains("1.17") || serverVersion.contains("1.16") || serverVersion.contains("1.15") || serverVersion.contains("1.14") || serverVersion.contains("1.13") || serverVersion.contains("1.12") || serverVersion.contains("1.11"))) {
            return true;
        }
        if (this.getVersion().contains("1.12") && serverVersion.contains("1.12")) {
            return true;
        }
        if (this.getVersion().contains("1.13") && serverVersion.contains("1.13")) {
            return true;
        }
        if (this.getVersion().contains("> 1.13")) {
            return Material.matchMaterial("CAVE_AIR") != null;
        }
        return this.getVersion().contains("< 1.13") && Material.matchMaterial("CAVE_AIR") == null;
    }
    
    public boolean isVersionSpecific(final String serverVersion) {
        if (this.version.isEmpty()) {
            return false;
        }
        if (this.getVersion().equals("1.20") && serverVersion.contains("v1_20")) {
            return true;
        }
        if (this.getVersion().equals("1.19") && serverVersion.contains("v1_19")) {
            return true;
        }
        if (this.getVersion().equals("1.18") && serverVersion.contains("v1_18")) {
            return true;
        }
        if (this.getVersion().equals("1.17") && serverVersion.contains("v1_17")) {
            return true;
        }
        if (this.getVersion().equals("1.16") && serverVersion.contains("v1_16")) {
            return true;
        }
        if (this.getVersion().equals("1.15")) {
            return serverVersion.contains("v1_15_R1") || serverVersion.contains("v1_15_R2");
        }
        if (this.getVersion().equals("1.14.4")) {
            return serverVersion.contains("v1_14_R4");
        }
        if (this.getVersion().equals("1.14.3")) {
            return serverVersion.contains("v1_14_R3");
        }
        return (serverVersion.contains("v1_20") && this.getVersion().contains("1.20")) || (serverVersion.contains("v1_19") && this.getVersion().contains("1.19")) || (serverVersion.contains("v1_18") && this.getVersion().contains("1.18")) || (serverVersion.contains("v1_17") && this.getVersion().contains("1.17")) || (serverVersion.contains("v1_16") && this.getVersion().contains("1.16")) || (serverVersion.contains("v1_15") && this.getVersion().contains("1.15")) || (serverVersion.contains("v1_14") && this.getVersion().contains("1.14")) || (serverVersion.contains("v1_13") && this.getVersion().contains("1.13")) || (serverVersion.contains("v1_12") && this.getVersion().contains("1.12")) || (serverVersion.contains("v1_11") && this.getVersion().contains("1.11")) || (serverVersion.contains("v1_10") && this.getVersion().contains("1.10")) || (serverVersion.contains("v1_9") && this.getVersion().contains("1.9")) || (serverVersion.contains("v1_8") && this.getVersion().contains("1.8"));
    }
    
    public String getConfigPath() {
        return this.configPath;
    }
    
    public void setConfigPath(final String configPath) {
        this.configPath = configPath;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String description) {
        this.description = description;
    }
    
    public String getDisplayName() {
        return this.displayName;
    }
    
    public void setDisplayName(final String displayName) {
        this.displayName = displayName;
    }
    
    public int getParentId() {
        return this.parentId;
    }
    
    public void setParentId(final int parentId) {
        this.parentId = parentId;
    }
    
    public int getIntValue() {
        return this.intValue;
    }
    
    public void setIntValue(final int intValue) {
        this.intValue = intValue;
    }
    
    public String getTxtValue() {
        return this.txtValue;
    }
    
    public void setTxtValue(final String txtValue) {
        this.txtValue = txtValue;
    }
    
    public int getProtId() {
        return this.protId;
    }
    
    public void setProtId(final int protId) {
        this.protId = protId;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public void setCommand(final String command) {
        this.command = command;
    }
    
    public void toggleProtection() {
        this.enabled = !this.enabled;
    }
    
    public boolean isList() {
        return this.isList;
    }
    
    public void setList(final boolean isList) {
        this.isList = isList;
    }
    
    public boolean remTxtSet(final String value, final CommandSender sender) {
        for (final String v : this.getTxtSet()) {
            if (v.equalsIgnoreCase(value.trim())) {
                sender.sendMessage(ChatColor.GREEN + "Successfully removed " + value + " from " + this.name());
                this.getTxtSet().remove(value.trim());
                return true;
            }
        }
        sender.sendMessage(ChatColor.RED + value + " was not in the list of items for " + this.name() + " please make sure you spelled it correctly! ");
        return false;
    }
    
    public boolean setTxtValue(final String value, final CommandSender sender) {
        sender.sendMessage(ChatColor.GREEN + "Successfully updated " + this.name() + " to: " + value);
        this.txtValue = value;
        return true;
    }
    
    public boolean addTxtSet(final String value, final CommandSender sender) {
        if (sender != null) {
            sender.sendMessage(ChatColor.GREEN + "Successfully added " + value + " to " + this.name());
        }
        this.getTxtSet().add(value.trim());
        return true;
    }
    
    public boolean addIntValue(final int value, final CommandSender sender) {
        sender.sendMessage(ChatColor.GREEN + "Successfully set the value of " + this.name() + " to " + value);
        this.intValue = value;
        return true;
    }
    
    public boolean validate(final String value, final CommandSender sender) {
        if (this == Protections.AlsoPreventHeadInside) {
            return this.addTxtSet(value, sender);
        }
        if (this == Protections.BookAuthorWhitelist) {
            final OfflinePlayer op = IllegalStack.getPlugin().getServer().getOfflinePlayer(value);
            if (op == null || !op.hasPlayedBefore()) {
                sender.sendMessage(ChatColor.RED + "Sorry! " + value + " does not appear to have ever joined the server!");
                return false;
            }
            return this.addTxtSet(value, sender);
        }
        else if (this == Protections.CustomEnchantOverride) {
            if (!value.contains(".")) {
                sender.sendMessage(ChatColor.RED + "Command Usage:   /istack  value add CustomEnchantOverride <ENCHANTMENT.LEVEL>");
                return false;
            }
            final String[] val = value.split("\\.");
            if (val.length < 2) {
                sender.sendMessage(ChatColor.RED + "Command Usage:   /istack  value add CustomEnchantOverride <ENCHANTMENT.LEVEL>");
                return false;
            }
            final Enchantment enc = Enchantment.getByName(val[0]);
            if (enc == null) {
                String vals = "";
                for (final Enchantment en : Enchantment.values()) {
                    vals = vals + en.getName() + ", ";
                }
                sender.sendMessage(ChatColor.RED + "You must specify a valid minecraft enchantment.   Valid enchants are: " + ChatColor.DARK_GRAY + vals);
                return false;
            }
            try {
                Integer.parseInt(val[1]);
            }
            catch (final NumberFormatException ex) {
                sender.sendMessage(ChatColor.RED + "You must specify number as a valid level..   " + val[1] + " is not a number!");
                return false;
            }
            return this.addTxtSet(value, sender);
        }
        else {
            if (this == Protections.ValidCharset) {
                try {
                    if (Charset.forName(value.trim()).newEncoder().canEncode(ChatColor.stripColor(value))) {
                        return this.setTxtValue(value.trim(), sender);
                    }
                    Protections.LOGGER.error("Could not encode? {}", (Object)value);
                }
                catch (final IllegalCharsetNameException ex2) {
                    sender.sendMessage(ChatColor.RED + "Sorry! " + value + " does not appear to be a valid charset!  For a list of valid character sets please see: https://docs.oracle.com/javase/7/docs/api/java/nio/charset/CharsetEncoder.html");
                    return false;
                }
                catch (final UnsupportedCharsetException ex3) {
                    sender.sendMessage(ChatColor.RED + "Sorry! " + value + " does not appear be a supported charset!  For a list of valid character sets please see: https://docs.oracle.com/javase/7/docs/api/java/nio/charset/CharsetEncoder.html");
                    return false;
                }
            }
            if (this == Protections.ItemNamesToRemove || this == Protections.ItemLoresToRemove) {
                return this.addTxtSet(ChatColor.translateAlternateColorCodes('&', value), sender);
            }
            if (this == Protections.EnchantedItemWhitelist) {
                return this.addTxtSet(value, sender);
            }
            if (this == Protections.NotifyInsteadOfBlockExploits) {
                final Protections p = getProtection(value.trim());
                if (p != null) {
                    return this.addTxtSet(value, sender);
                }
                final StringBuilder vals2 = new StringBuilder();
                for (final Protections pa : values()) {
                    if (pa.findValue().contains("ENABLED") && pa.relevant) {
                        vals2.append(pa.name()).append(" ,");
                    }
                }
                sender.sendMessage(ChatColor.DARK_RED + "Sorry! " + value + " does not appear to be a valid Protection name, please use one of these values: " + ChatColor.GRAY + (Object)vals2);
                return false;
            }
            else {
                if (this == Protections.ResetSpawnersOfType || this == Protections.NetherWhiteList || this == Protections.EndWhiteList || this == Protections.ResetSpawnersOfTypeOnSpawn) {
                    final EntityType et = null;
                    final StringBuilder types = new StringBuilder();
                    for (final EntityType e : EntityType.values()) {
                        if (e.name().equalsIgnoreCase(value)) {
                            return this.addTxtSet(value, sender);
                        }
                        types.append(e.name()).append(", ");
                    }
                    sender.sendMessage(ChatColor.DARK_RED + "Sorry! " + value + " does not appear to be a valid Entity Type!");
                    sender.sendMessage(ChatColor.DARK_AQUA + "Valid Entity Types Are: " + ChatColor.GRAY + (Object)types);
                    return false;
                }
                if (this == Protections.AllowStack || this == Protections.MinecartBlockWhiteList || this == Protections.AllowStackForGroup || this == Protections.RemoveItemTypes) {
                    if (this == Protections.AllowStackForGroup && value.equals("*")) {
                        return this.addTxtSet(value, sender);
                    }
                    final Material m = Material.matchMaterial(value);
                    if (m == null) {
                        int id = -1;
                        int data = 0;
                        if (value.contains(":")) {
                            final String[] magicNumber = value.split(":");
                            try {
                                id = Integer.parseInt(magicNumber[0]);
                                data = Integer.parseInt(magicNumber[1]);
                                return this.addTxtSet(value, sender);
                            }
                            catch (final NumberFormatException ignored) {
                                sender.sendMessage(ChatColor.DARK_RED + "When using data values, you must use the numeric value for both the itemid and the data.. EG:  397:3");
                                return false;
                            }
                        }
                        sender.sendMessage(ChatColor.DARK_RED + "Sorry! " + value + " does not appear to be a valid Item Type!");
                        return false;
                    }
                    return this.addTxtSet(value, sender);
                }
                else {
                    if (this != Protections.OnlyFunctionInWorlds && this != Protections.DisableInWorlds && this != Protections.ExcludeNetherWorldFromHeightCheck) {
                        Label_1471: {
                            if (this != Protections.ProjectileDespawnDelay && this != Protections.LimitNumberOfPages && this != Protections.NetherYLevel && this != Protections.VillagerRestockTime && this != Protections.ZombieVillagerTransformChance && this != Protections.PageCountThreshold && this != Protections.MaxFishAllowedBeforeKick && this != Protections.MaxFishToNotifyStaffThenBlock && this != Protections.AboveNetherDamageDelay) {
                                if (this != Protections.AboveNetherDamageAmount) {
                                    break Label_1471;
                                }
                            }
                            try {
                                final int intCheck = Integer.parseInt(value.trim());
                                if (intCheck < 0) {
                                    sender.sendMessage(ChatColor.RED + "Sorry! the value of this protection can NOT be less than zero.");
                                    return false;
                                }
                                if (this == Protections.AboveNetherDamageAmount && intCheck < 1) {
                                    sender.sendMessage(ChatColor.DARK_RED + "The minimum value for this protection must be greater than 1.");
                                    return false;
                                }
                                if ((this == Protections.ProjectileDespawnDelay || this == Protections.AboveNetherDamageDelay) && intCheck < 1) {
                                    sender.sendMessage(ChatColor.DARK_RED + "The minimum value for this protection must be greater than 1 second.");
                                    return false;
                                }
                                if (this == Protections.ZombieVillagerTransformChance && (intCheck < 0 || intCheck > 100)) {
                                    sender.sendMessage(ChatColor.DARK_RED + "Sorry! the value of this protection must be between 1 and 100.");
                                    return false;
                                }
                                return this.addIntValue(intCheck, sender);
                            }
                            catch (final NumberFormatException ex4) {
                                sender.sendMessage(ChatColor.RED + "Sorry! " + value + " must be a whole number for " + this.name());
                                return false;
                            }
                        }
                        Protections.LOGGER.error("Protection {} had no validation steps.. Unable to verify user input: please report to dNiym.", (Object)this.name());
                        return false;
                    }
                    final World w = IllegalStack.getPlugin().getServer().getWorld(value.trim());
                    if (w == null) {
                        sender.sendMessage(ChatColor.DARK_RED + "Sorry! " + value + " does not appear to be a valid world name!");
                        return false;
                    }
                    return this.addTxtSet(value, sender);
                }
            }
        }
    }
    
    public HashMap<String, Boolean> getLoreNameList() {
        final HashMap<String, Boolean> target = new HashMap<String, Boolean>();
        if (this == Protections.RemoveItemsMatchingName) {
            for (final String s : Protections.ItemLoresToRemove.getTxtSet()) {
                target.put(s, true);
            }
            for (final String s : Protections.ItemNamesToRemove.getTxtSet()) {
                target.put(s, false);
            }
        }
        return target;
    }
    
    public HashSet<String> getTxtSet() {
        return this.txtSet;
    }
    
    public void setTxtSet(final HashSet<String> txtSet) {
        this.txtSet = txtSet;
    }
    
    public boolean isWhitelisted(final String name) {
        return this.isWhitelisted(name, null);
    }
    
    public boolean isWhitelisted(final EntityType et) {
        if (this == Protections.ResetSpawnersOfTypeOnSpawn && et != null) {
            for (final String s : Protections.ResetSpawnersOfTypeOnSpawn.getTxtSet()) {
                if (s.contains("*") || s.toLowerCase().contains(et.name().toLowerCase())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean isWhitelisted(final String name, final Player player) {
        if (this == Protections.RemoveItemTypes && player != null && player.hasPermission("illegalstack.removeitemsoftypebypass")) {
            return true;
        }
        if (this == Protections.AllowStack && player != null && (player.hasPermission("illegalstack.overstack") || player.isOp())) {
            for (final String s : Protections.AllowStackForGroup.getTxtSet()) {
                if (s.contains("*")) {
                    return true;
                }
            }
        }
        for (final String s : this.txtSet) {
            if (s.equalsIgnoreCase(name.trim())) {
                return true;
            }
        }
        return false;
    }
    
    public boolean loreNameMatch(final ItemMeta itemMeta) {
        final HashMap<String, Boolean> target = Protections.RemoveItemsMatchingName.getLoreNameList();
        boolean found = false;
        for (final String s : target.keySet()) {
            if (target.get(s) && itemMeta.hasLore()) {
                for (final String line : itemMeta.getLore()) {
                    if (Protections.NameLoreStrictMatchMode.isEnabled()) {
                        if (!line.equals(s)) {
                            continue;
                        }
                        found = true;
                    }
                    else {
                        if (!ChatColor.stripColor(line).contains(s)) {
                            continue;
                        }
                        found = true;
                    }
                }
            }
            else if (Protections.NameLoreStrictMatchMode.isEnabled()) {
                if (!itemMeta.hasDisplayName() || !itemMeta.getDisplayName().equals(s)) {
                    continue;
                }
                found = true;
            }
            else {
                if (!itemMeta.hasDisplayName() || !ChatColor.stripColor(itemMeta.getDisplayName()).contains(s)) {
                    continue;
                }
                found = true;
            }
        }
        return found;
    }
    
    public boolean isWhitelisted(final Material type) {
        for (final String s : this.getTxtSet()) {
            final Material m = Material.matchMaterial(s);
            if (m != null && type == m) {
                return true;
            }
            if (m == null && type.name().contains(s.trim())) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isWhitelisted(final ItemStack is) {
        if (this == Protections.RemoveItemTypes && IllegalStack.hasIds()) {
            int id = -1;
            int data = 0;
            for (final String s : this.getTxtSet()) {
                if (s.contains(":")) {
                    final String[] splStr = s.split(":");
                    try {
                        id = Integer.parseInt(splStr[0]);
                        data = Integer.parseInt(splStr[1]);
                    }
                    catch (final NumberFormatException ex) {}
                }
            }
            if (id == is.getType().getId() && data == is.getDurability()) {
                return true;
            }
        }
        if (this == Protections.RemoveItemTypes && this.nukeApples && !is.getEnchantments().isEmpty() && is.getType() == Material.matchMaterial("GOLDEN_APPLE")) {
            return true;
        }
        if (this != Protections.RemoveItemTypes && IllegalStack.isHasMagicPlugin() && MagicHook.isMagicItem(is)) {
            return true;
        }
        for (final String s2 : this.getTxtSet()) {
            final Material m = Material.matchMaterial(s2);
            if (m != null && is.getType() == m) {
                return true;
            }
            if (is.serialize().toString().equalsIgnoreCase(s2)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isThirdPartyInventory(final InventoryView inv) {
        if (IllegalStack.getPlugin().getServer().getPluginManager().getPlugin("CraftingStore") != null && inv.getTopInventory().getHolder() instanceof CraftingStoreInventoryHolder) {
            return true;
        }
        if (IllegalStack.getPlugin().getServer().getPluginManager().getPlugin("DynamicShop") != null) {
            final String name = "TRADE_TITLE";
            if (inv.getTitle().equals(name)) {
                return true;
            }
        }
        return IllegalStack.getPlugin().getServer().getPluginManager().getPlugin("ShopGUIPlus") != null && inv.getTopInventory().getHolder() instanceof OpenGui;
    }
    
    public int getCatId() {
        return this.catId;
    }
    
    public void setCatId(final int catId) {
        this.catId = catId;
    }
    
    public HashSet<Protections> getChildren() {
        final HashSet<Protections> children = new HashSet<Protections>();
        for (final Protections p : values()) {
            if (p.getParentId() == this.protId) {
                children.add(p);
            }
        }
        return children;
    }
    
    public boolean isAllowedEnchant(final Enchantment en, final int lvl) {
        for (final String s : this.getTxtSet()) {
            final String[] val = s.split("\\.");
            if (val.length < 2) {
                Protections.LOGGER.error("Unable to translate an enchantment/level from the {} path please check the config.yml!", (Object)this.getConfigPath());
                return false;
            }
            final Enchantment ench = Enchantment.getByName(val[0]);
            final int level = Integer.parseInt(val[1]);
            if (ench == null) {
                Protections.LOGGER.error("Unable to locate enchantment: {} please check your config.yml at section: {} and verify that you are using a valid enchantment.", (Object)val[0], (Object)this.getConfigPath());
                return false;
            }
            if (en != ench) {
                continue;
            }
            return lvl <= level;
        }
        return false;
    }
    
    public boolean isNukeApples() {
        return this.nukeApples;
    }
    
    public void setNukeApples(final boolean nukeApples) {
        this.nukeApples = nukeApples;
    }
    
    public boolean isThirdPartyObject(final Entity entity) {
        return entity instanceof LivingEntity && SpigotMethods.isNPC((LivingEntity)entity);
    }
    
    static {
        LOGGER = LogManager.getLogger("IllegalStack/" + Protections.class.getSimpleName());
    }
}
