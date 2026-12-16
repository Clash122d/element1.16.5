// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.event;

import ru.anime.automine.automine.AutoMine;
import java.util.regex.Matcher;
import org.bukkit.inventory.ItemStack;
import java.util.regex.Pattern;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import ru.anime.automine.automine.TypeMine;
import org.bukkit.Location;
import ru.anime.automine.Main;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.Listener;

public class BreakBlock implements Listener
{
    @EventHandler
    public void onBlockBreak(final BlockBreakEvent event) {
        final Player player = event.getPlayer();
        final Location blockLocation = event.getBlock().getLocation();
        final Material brokenBlockType = event.getBlock().getType();
        Main.autoMines.forEach((value, key) -> {
            if (this.isInsideRectangle(blockLocation, new Location(key.getWorld(), key.getFirstPos().getX(), key.getFirstPos().getY(), key.getFirstPos().getZ()), new Location(key.getWorld(), key.getSecondPos().getX(), key.getSecondPos().getY(), key.getSecondPos().getZ()))) {
                final List<TypeMine> typeMine = key.getTypeMine();
                typeMine.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final TypeMine number = iterator.next();
                    number.getCustomDrop().forEach((key2, value2) -> {
                        if (key.getPresently() == number) {
                            this.customDrop(Material.matchMaterial(String.valueOf(key2)), value2, brokenBlockType, event, key2, player);
                        }
                    });
                }
            }
        });
    }
    
    private void customDrop(final Material material, final String string, final Material brokenBlockType, final BlockBreakEvent event, final Material key2, final Player player) {
        if (material != null) {
            final Pattern pattern = Pattern.compile("<(.*?)>");
            final Matcher matcher = pattern.matcher(string);
            String firstValue = null;
            String secondValue = null;
            if (matcher.find()) {
                firstValue = matcher.group(1);
            }
            if (matcher.find()) {
                secondValue = matcher.group(1);
            }
            if (firstValue != null && firstValue.equals("DROP")) {
                if (brokenBlockType == key2) {
                    event.setDropItems(false);
                    event.getBlock().getWorld().dropItemNaturally(event.getBlock().getLocation(), new ItemStack(Material.valueOf(secondValue)));
                }
            }
            else if (firstValue != null && firstValue.equals("GIVE") && brokenBlockType == key2) {
                event.setDropItems(false);
                final ItemStack itemStack = new ItemStack(Material.valueOf(secondValue));
                if (!player.getInventory().addItem(new ItemStack[] { itemStack }).isEmpty()) {
                    final Location location = player.getLocation();
                    location.getWorld().dropItemNaturally(location, itemStack);
                }
            }
        }
    }
    
    private boolean isInsideRectangle(final Location blockLocation, final Location corner1, final Location corner2) {
        final double xMin = Math.min(corner1.getX(), corner2.getX());
        final double xMax = Math.max(corner1.getX(), corner2.getX());
        final double yMin = Math.min(corner1.getY(), corner2.getY());
        final double yMax = Math.max(corner1.getY(), corner2.getY());
        final double zMin = Math.min(corner1.getZ(), corner2.getZ());
        final double zMax = Math.max(corner1.getZ(), corner2.getZ());
        final double blockX = blockLocation.getX();
        final double blockY = blockLocation.getY();
        final double blockZ = blockLocation.getZ();
        return blockX >= xMin && blockX <= xMax && blockY >= yMin && blockY <= yMax && blockZ >= zMin && blockZ <= zMax;
    }
}
