// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.automine;

import org.bukkit.Material;
import ru.anime.automine.util.Pair;
import java.util.List;
import java.util.Iterator;
import org.bukkit.OfflinePlayer;
import ru.anime.automine.util.Hex;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import java.util.Random;
import org.bukkit.World;
import org.bukkit.util.Vector;

public class FullAutoMine
{
    public static void fillBlocks(final Vector min, final Vector max, final World world, final TypeMine typeMine) {
        final int x1 = Math.min(min.getBlockX(), max.getBlockX());
        final int y1 = Math.min(min.getBlockY(), max.getBlockY());
        final int z1 = Math.min(min.getBlockZ(), max.getBlockZ());
        final int x2 = Math.max(min.getBlockX(), max.getBlockX());
        final int y2 = Math.max(min.getBlockY(), max.getBlockY());
        final int z2 = Math.max(min.getBlockZ(), max.getBlockZ());
        final Random random = new Random();
        AutoMine.teleportPlayer(min, max, world);
        for (int x3 = x1; x3 <= x2; ++x3) {
            for (int y3 = y1; y3 <= y2; ++y3) {
                for (int z3 = z1; z3 <= z2; ++z3) {
                    final Location currentLocation = new Location(world, (double)x3, (double)y3, (double)z3);
                    currentLocation.getBlock().setType(getRandomBlockType(random, typeMine.getBlockList()));
                }
            }
        }
        if (!typeMine.getUpdate_message().isEmpty()) {
            for (final Player player : Bukkit.getOnlinePlayers()) {
                for (final String element : typeMine.getUpdate_message()) {
                    final String msg = Hex.setPlaceholders(null, element);
                    player.sendMessage(Hex.hex(msg));
                }
            }
        }
    }
    
    private static Material getRandomBlockType(final Random random, final List<Pair<Float, String>> blockList) {
        Pair<Float, String> pair2 = null;
    Block_2:
        while (true) {
            float totalProbability = 0.0f;
            for (final Pair<Float, String> pair : blockList) {
                totalProbability += pair.getKey();
            }
            final float randomValue = random.nextFloat() * totalProbability;
            float cumulativeProbability = 0.0f;
            final Iterator<Pair<Float, String>> iterator2 = blockList.iterator();
            while (iterator2.hasNext()) {
                pair2 = iterator2.next();
                cumulativeProbability += pair2.getKey();
                if (randomValue <= cumulativeProbability) {
                    break Block_2;
                }
            }
        }
        return Material.getMaterial((String)pair2.getValue());
    }
}
