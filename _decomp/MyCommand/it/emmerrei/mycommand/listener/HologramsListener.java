// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.utilities.SignAndBlockCooldowns;
import java.util.List;
import java.util.HashMap;
import it.emmerrei.mycommand.utilities.HolographicFeatures;
import org.bukkit.entity.ArmorStand;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class HologramsListener implements Listener
{
    static Main plugin;
    static Logger log;
    
    static {
        HologramsListener.log = Logger.getLogger("Minecraft");
    }
    
    public HologramsListener(final Main plugin) {
        ItemsListener.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerInteractEntity(final PlayerInteractAtEntityEvent event) {
        if (event.getRightClicked() instanceof ArmorStand) {
            final Player player = event.getPlayer();
            final String world_name = player.getWorld().getName();
            final int ent_id = event.getRightClicked().getEntityId();
            if (HolographicFeatures.fixed_entity_ids.containsKey(world_name)) {
                for (final String holoname : HolographicFeatures.fixed_entity_ids.get(world_name).keySet()) {
                    if (((List)HolographicFeatures.fixed_entity_ids.get(world_name).get(holoname)).contains(ent_id)) {
                        if (SignAndBlockCooldowns.isOnHologramCooldown.contains(player)) {
                            player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + Language.HOLOGRAM_DELAY, SignAndBlockCooldowns.HOLOGRAMS_SEC));
                            return;
                        }
                        if (Main.instance.hologram_database.isSet(String.valueOf(holoname) + ".commands")) {
                            final List<String> commands = Main.instance.hologram_database.getStringList(String.valueOf(holoname) + ".commands");
                            ExecuteByType Type = ExecuteByType.PLAYER;
                            if (Main.instance.hologram_database.isSet(String.valueOf(holoname) + ".run_mode") && Main.instance.hologram_database.getString(String.valueOf(holoname) + ".run_mode").equalsIgnoreCase("CONSOLE")) {
                                Type = ExecuteByType.CONSOLE;
                            }
                            if (SignAndBlockCooldowns.HOLOGRAMS_SEC != 0) {
                                SignAndBlockCooldowns.AddHologramCooldown(player);
                            }
                            EventCommandExecuter.Execute(player, commands, Type, EventCommandExecuter.RunningFromEvent.HOLOGRAMS);
                            return;
                        }
                        continue;
                    }
                }
            }
        }
    }
}
