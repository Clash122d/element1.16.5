// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import java.util.function.Consumer;
import fr.neatmonster.nocheatplus.hooks.NCPHookManager;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.entity.EntityType;
import fr.neatmonster.nocheatplus.checks.access.IViolationInfo;
import org.bukkit.entity.Player;
import fr.neatmonster.nocheatplus.checks.CheckType;
import fr.neatmonster.nocheatplus.hooks.NCPHook;
import java.util.ArrayList;
import java.util.List;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

@PluginHookName("NoCheatPlus")
public class NoCheatPlusHook implements PluginHook
{
    List<Integer> hookIds;
    
    public NoCheatPlusHook() {
        this.hookIds = new ArrayList<Integer>();
    }
    
    @Override
    public boolean onEnable() {
        final NCPHook hook = (NCPHook)new NCPHook() {
            public String getHookName() {
                return "MyPet";
            }
            
            public String getHookVersion() {
                return "1.1";
            }
            
            public boolean onCheckFailure(final CheckType checkType, final Player player, final IViolationInfo iViolationInfo) {
                final String name = checkType.name();
                switch (name) {
                    case "MOVING_VEHICLE_ENVELOPE":
                    case "MOVING_MOREPACKETS":
                    case "MOVING_VEHICLE_MOREPACKETS": {
                        if (!player.isInsideVehicle()) {
                            break;
                        }
                        if (player.getVehicle().getType() == EntityType.ARMOR_STAND && player.getVehicle().isInsideVehicle()) {
                            return player.getVehicle().getVehicle() instanceof MyPetBukkitEntity;
                        }
                        return player.getVehicle() instanceof MyPetBukkitEntity;
                    }
                }
                return false;
            }
        };
        try {
            CheckType.valueOf("MOVING_VEHICLE_ENVELOPE");
            this.hookIds.add(NCPHookManager.addHook(CheckType.MOVING_VEHICLE_ENVELOPE, hook));
        }
        catch (final IllegalArgumentException e) {
            return false;
        }
        try {
            CheckType.valueOf("MOVING_VEHICLE_ENVELOPE");
            this.hookIds.add(NCPHookManager.addHook(CheckType.MOVING_VEHICLE_MOREPACKETS, hook));
        }
        catch (final IllegalArgumentException e) {
            return false;
        }
        try {
            CheckType.valueOf("MOVING_MOREPACKETS");
            this.hookIds.add(NCPHookManager.addHook(CheckType.MOVING_MOREPACKETS, hook));
        }
        catch (final IllegalArgumentException e) {
            return false;
        }
        return this.hookIds.size() > 0;
    }
    
    @Override
    public void onDisable() {
        this.hookIds.forEach(NCPHookManager::removeHook);
    }
}
