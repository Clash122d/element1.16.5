// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.ProtectionPlugins;

import dev.lone.itemsadder.api.Events.CustomBlockInteractEvent;
import org.bukkit.event.Event$Result;
import com.sk89q.worldguard.protection.flags.StateFlag;
import ia.m.R;
import org.bukkit.block.Block;
import ia.m.rs;
import ia.m.eL;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.player.PlayerInteractEvent;
import dev.lone.itemsadder.Core.OtherPlugins.ProtectionPlugins.Plugins.FlagResult;
import dev.lone.itemsadder.Core.OtherPlugins.ProtectionPlugins.Plugins.Flags;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.plugin.Plugin;

public class ProtectionPlugins
{
    public static boolean registered;
    static boolean hasWorldGuard;
    
    public static void register(final Plugin plugin) {
        if (ProtectionPlugins.registered) {
            return;
        }
        ProtectionPlugins.registered = true;
        try {
            Class.forName("com.sk89q.worldguard.WorldGuard");
            ProtectionPlugins.hasWorldGuard = true;
            WorldGuardFlagsManager.registerFlags();
        }
        catch (final ClassNotFoundException ex) {}
    }
    
    public static boolean canSitOnFurniture(final PlayerInteractAtEntityEvent playerInteractAtEntityEvent) {
        return canSitOnFurniture(playerInteractAtEntityEvent.getPlayer(), playerInteractAtEntityEvent.getRightClicked(), (Cancellable)playerInteractAtEntityEvent);
    }
    
    public static boolean canSitOnFurniture(final Player player, final Entity entity, final Cancellable cancellable) {
        if (ProtectionPlugins.hasWorldGuard) {
            final FlagResult testEntityFlag = WorldGuardFlagsManager.testEntityFlag(Flags.FURNITURE_SIT, player, entity);
            if (testEntityFlag == FlagResult.ALLOW) {
                return true;
            }
            if (testEntityFlag == FlagResult.DENY) {
                return false;
            }
            if (testEntityFlag == FlagResult.BYPASS) {
                return true;
            }
            if (testEntityFlag == FlagResult.NO_REGION && cancellable.isCancelled()) {
                return false;
            }
        }
        return !cancellable.isCancelled();
    }
    
    public static boolean canMoveItemToCampfire(final PlayerInteractEvent playerInteractEvent) {
        if (ProtectionPlugins.hasWorldGuard) {
            final FlagResult testBlockFlag = WorldGuardFlagsManager.testBlockFlag(Flags.MOVE_ITEM_TO_CAMPFIRE, playerInteractEvent.getPlayer(), playerInteractEvent.getClickedBlock());
            if (testBlockFlag == FlagResult.ALLOW) {
                return true;
            }
            if (testBlockFlag == FlagResult.DENY) {
                return false;
            }
            if (testBlockFlag == FlagResult.BYPASS) {
                return true;
            }
            if (testBlockFlag == FlagResult.NO_REGION) {
                return true;
            }
        }
        return true;
    }
    
    public static boolean canRemoveItemToCampfire(final PlayerInteractEvent playerInteractEvent) {
        if (ProtectionPlugins.hasWorldGuard) {
            final FlagResult testBlockFlag = WorldGuardFlagsManager.testBlockFlag(Flags.REMOVE_ITEM_FROM_CAMPFIRE, playerInteractEvent.getPlayer(), playerInteractEvent.getClickedBlock());
            if (testBlockFlag == FlagResult.ALLOW) {
                return true;
            }
            if (testBlockFlag == FlagResult.DENY) {
                return false;
            }
            if (testBlockFlag == FlagResult.BYPASS) {
                return true;
            }
            if (testBlockFlag == FlagResult.NO_REGION) {
                return true;
            }
        }
        return true;
    }
    
    public static boolean canSitOnVehicle(final PlayerInteractAtEntityEvent playerInteractAtEntityEvent, final ItemStack itemStack) {
        final String z = eL.z(itemStack);
        if (z != null && z.equals(playerInteractAtEntityEvent.getPlayer().getUniqueId().toString())) {
            if (ProtectionPlugins.hasWorldGuard) {
                final FlagResult testEntityFlag = WorldGuardFlagsManager.testEntityFlag(Flags.VEHICLE_PERSONAL_SIT, playerInteractAtEntityEvent.getPlayer(), playerInteractAtEntityEvent.getRightClicked());
                if (testEntityFlag == FlagResult.ALLOW) {
                    return true;
                }
                if (testEntityFlag == FlagResult.DENY) {
                    return false;
                }
                if (testEntityFlag == FlagResult.BYPASS) {
                    return true;
                }
                if (testEntityFlag == FlagResult.NO_REGION) {
                    return !playerInteractAtEntityEvent.isCancelled();
                }
            }
        }
        else if (ProtectionPlugins.hasWorldGuard) {
            final FlagResult testEntityFlag2 = WorldGuardFlagsManager.testEntityFlag(Flags.VEHICLE_SIT, playerInteractAtEntityEvent.getPlayer(), playerInteractAtEntityEvent.getRightClicked());
            if (testEntityFlag2 == FlagResult.ALLOW) {
                return true;
            }
            if (testEntityFlag2 == FlagResult.DENY) {
                return false;
            }
            if (testEntityFlag2 == FlagResult.BYPASS) {
                return true;
            }
            if (testEntityFlag2 == FlagResult.NO_REGION) {
                return !playerInteractAtEntityEvent.isCancelled();
            }
        }
        return true;
    }
    
    public static boolean canRemoveVehicle(final Player player, final Entity entity, final ItemStack itemStack) {
        final String z = eL.z(itemStack);
        if (z != null && z.equals(player.getUniqueId().toString())) {
            if (ProtectionPlugins.hasWorldGuard) {
                final FlagResult testEntityFlag = WorldGuardFlagsManager.testEntityFlag(Flags.VEHICLE_PERSONAL_REMOVE, player, entity);
                if (testEntityFlag == FlagResult.ALLOW) {
                    return true;
                }
                if (testEntityFlag == FlagResult.DENY) {
                    return false;
                }
                if (testEntityFlag == FlagResult.BYPASS) {
                    return true;
                }
                if (testEntityFlag == FlagResult.NO_REGION) {
                    return true;
                }
            }
        }
        else if (ProtectionPlugins.hasWorldGuard) {
            final FlagResult testEntityFlag2 = WorldGuardFlagsManager.testEntityFlag(Flags.VEHICLE_REMOVE, player, entity);
            if (testEntityFlag2 == FlagResult.ALLOW) {
                return true;
            }
            if (testEntityFlag2 == FlagResult.DENY) {
                return false;
            }
            if (testEntityFlag2 == FlagResult.BYPASS) {
                return true;
            }
            if (testEntityFlag2 == FlagResult.NO_REGION) {
                return true;
            }
        }
        return rs.b((Entity)player, entity);
    }
    
    public static boolean canPlaceVehicle(final Player player, final Block block) {
        if (ProtectionPlugins.hasWorldGuard) {
            final FlagResult testBlockFlag = WorldGuardFlagsManager.testBlockFlag(Flags.VEHICLE_PLACE, player, block);
            if (testBlockFlag == FlagResult.ALLOW) {
                return true;
            }
            if (testBlockFlag == FlagResult.DENY) {
                return false;
            }
            if (testBlockFlag == FlagResult.BYPASS) {
                return true;
            }
            if (testBlockFlag == FlagResult.NO_REGION) {
                return true;
            }
        }
        return rs.b(block, player);
    }
    
    public static boolean canInteract_placedBlock(final PlayerInteractEvent playerInteractEvent) {
        return canInteract_block(playerInteractEvent, Flags.PLACED_BLOCK_INTERACT);
    }
    
    public static boolean canInteract_tradeMachineBlock(final PlayerInteractEvent playerInteractEvent) {
        return canInteract_block(playerInteractEvent, Flags.TRADE_MACHINES_USE);
    }
    
    public static boolean canInteract_tradeMachineArmorstand(final Player player, final Entity entity, final boolean b) {
        return canInteract_entity(player, entity, Flags.TRADE_MACHINES_USE, b);
    }
    
    public static boolean canInteract_tradeMachineArmorstand(final PlayerInteractAtEntityEvent playerInteractAtEntityEvent) {
        return canInteract_entity(playerInteractAtEntityEvent, Flags.TRADE_MACHINES_USE);
    }
    
    public static boolean canInteract_placedArmorStand(final Player player, final Entity entity, final boolean b) {
        return canInteract_entity(player, entity, Flags.PLACED_FURNITURE_INTERACT, b) && (!R.dY || canInteract_entity(player, entity, Flags.PLACED_ARMORSTAND_INTERACT, b));
    }
    
    public static boolean canInteract_placedArmorStand(final PlayerInteractAtEntityEvent playerInteractAtEntityEvent) {
        return canInteract_entity(playerInteractAtEntityEvent, Flags.PLACED_FURNITURE_INTERACT) && (!R.dY || canInteract_entity(playerInteractAtEntityEvent, Flags.PLACED_ARMORSTAND_INTERACT));
    }
    
    public static boolean canInteract_placedItemFrame(final Player player, final Entity entity, final boolean b) {
        return canInteract_entity(player, entity, Flags.PLACED_FURNITURE_INTERACT, b) && (!R.dY || canInteract_entity(player, entity, Flags.PLACED_ITEMFRAME_INTERACT, b));
    }
    
    public static boolean canInteract_placedItemFrame(final PlayerInteractAtEntityEvent playerInteractAtEntityEvent) {
        return canInteract_entity(playerInteractAtEntityEvent, Flags.PLACED_FURNITURE_INTERACT) && (!R.dY || canInteract_entity(playerInteractAtEntityEvent, Flags.PLACED_ITEMFRAME_INTERACT));
    }
    
    private static boolean canInteract_block(final PlayerInteractEvent playerInteractEvent, final StateFlag stateFlag) {
        if (ProtectionPlugins.hasWorldGuard) {
            final FlagResult testBlockFlag = WorldGuardFlagsManager.testBlockFlag(stateFlag, playerInteractEvent.getPlayer(), playerInteractEvent.getClickedBlock());
            if (testBlockFlag == FlagResult.ALLOW) {
                return true;
            }
            if (testBlockFlag == FlagResult.DENY) {
                return false;
            }
            if (testBlockFlag == FlagResult.BYPASS) {
                return true;
            }
            if (testBlockFlag == FlagResult.NO_REGION) {
                return playerInteractEvent.useInteractedBlock() != Event$Result.DENY;
            }
        }
        return playerInteractEvent.useInteractedBlock() != Event$Result.DENY;
    }
    
    public static boolean canInteract_tradeMachineBlock(final CustomBlockInteractEvent customBlockInteractEvent) {
        if (ProtectionPlugins.hasWorldGuard) {
            final FlagResult testBlockFlag = WorldGuardFlagsManager.testBlockFlag(Flags.TRADE_MACHINES_USE, customBlockInteractEvent.getPlayer(), customBlockInteractEvent.getBlockClicked());
            if (testBlockFlag == FlagResult.ALLOW) {
                return true;
            }
            if (testBlockFlag == FlagResult.DENY) {
                return false;
            }
            if (testBlockFlag == FlagResult.BYPASS) {
                return true;
            }
            if (testBlockFlag == FlagResult.NO_REGION) {
                return !customBlockInteractEvent.isCancelled();
            }
        }
        return !customBlockInteractEvent.isCancelled();
    }
    
    private static boolean canInteract_entity(final PlayerInteractAtEntityEvent playerInteractAtEntityEvent, final StateFlag stateFlag) {
        if (ProtectionPlugins.hasWorldGuard) {
            final FlagResult testEntityFlag = WorldGuardFlagsManager.testEntityFlag(stateFlag, playerInteractAtEntityEvent.getPlayer(), playerInteractAtEntityEvent.getRightClicked());
            if (testEntityFlag == FlagResult.ALLOW) {
                return true;
            }
            if (testEntityFlag == FlagResult.DENY) {
                return false;
            }
            if (testEntityFlag == FlagResult.BYPASS) {
                return true;
            }
            if (testEntityFlag == FlagResult.NO_REGION) {
                return !playerInteractAtEntityEvent.isCancelled();
            }
        }
        return !playerInteractAtEntityEvent.isCancelled();
    }
    
    private static boolean canInteract_entity(final Player player, final Entity entity, final StateFlag stateFlag, final boolean b) {
        if (ProtectionPlugins.hasWorldGuard) {
            final FlagResult testEntityFlag = WorldGuardFlagsManager.testEntityFlag(stateFlag, player, entity);
            if (testEntityFlag == FlagResult.ALLOW) {
                return true;
            }
            if (testEntityFlag == FlagResult.DENY) {
                return false;
            }
            if (testEntityFlag == FlagResult.BYPASS) {
                return true;
            }
            if (testEntityFlag == FlagResult.NO_REGION) {
                return !b;
            }
        }
        return !b;
    }
    
    public static boolean hasAnyProcetionPlugin() {
        return ProtectionPlugins.hasWorldGuard;
    }
}
