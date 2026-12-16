// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy.listeners;

import lombok.Generated;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.block.BlockFace;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.elementcraft.elementdummy.managers.DummyManager;
import ru.elementcraft.elementdummy.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final DummyManager dummyManager;
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerInteractEvent(final PlayerInteractEvent e) {
        final ItemStack itemStack = e.getItem();
        if (itemStack == null) {
            return;
        }
        if (!this.dummyManager.isDummyItem(itemStack)) {
            return;
        }
        e.setUseInteractedBlock(Event.Result.DENY);
        e.setUseItemInHand(Event.Result.DENY);
        if (e.getHand() != EquipmentSlot.HAND) {
            return;
        }
        if (e.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        final Block clickedBlock = e.getClickedBlock();
        if (clickedBlock == null) {
            return;
        }
        if (clickedBlock.getType().isTransparent()) {
            return;
        }
        final Player player = e.getPlayer();
        final Location location = clickedBlock.getRelative(BlockFace.UP).getLocation();
        final Vector direction = player.getLocation().toVector().subtract(location.toVector()).normalize();
        final float yaw = (float)Math.toDegrees(Math.atan2(-direction.getX(), direction.getZ()));
        location.setYaw(yaw);
        if (!((Configuration)this.configurationProvider.get()).getAllowedWorlds().contains(location.getWorld().getName())) {
            return;
        }
        if (!this.canBuild(player, location)) {
            player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDummyCreationInRegion());
            return;
        }
        final Configuration config = (Configuration)this.configurationProvider.get();
        String dummyName = DummyManager.getCOMPONENT_SERIALIZER().serialize(config.getNpcName().asComponent());
        final String defaultItemName = config.getItem().toItem().getItemMeta().getDisplayName();
        if (itemStack.hasItemMeta()) {
            final ItemMeta itemMeta = itemStack.getItemMeta();
            if (itemMeta.hasDisplayName() && !itemMeta.getDisplayName().equals(defaultItemName)) {
                dummyName = itemMeta.getDisplayName();
            }
        }
        try {
            this.dummyManager.createDummy(location, dummyName);
            itemStack.setAmount(itemStack.getAmount() - 1);
            player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDummyCreatedSuccessfully());
        }
        catch (final Exception ex) {
            player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDummyCreationFailed());
        }
    }
    
    private boolean canBuild(final Player player, final Location location) {
        final WorldGuardPlugin wgPlugin = WorldGuardPlugin.inst();
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        return query.testBuild(BukkitAdapter.adapt(location), wgPlugin.wrapPlayer(player), new StateFlag[0]);
    }
    
    @Generated
    public PlayerListener(final ConfigurationProvider<Configuration> configurationProvider, final DummyManager dummyManager) {
        this.configurationProvider = configurationProvider;
        this.dummyManager = dummyManager;
    }
}
