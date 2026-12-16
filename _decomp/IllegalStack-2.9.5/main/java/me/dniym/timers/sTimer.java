// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.timers;

import org.apache.logging.log4j.LogManager;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.HashSet;
import org.bukkit.plugin.Plugin;
import main.java.me.dniym.utils.Scheduler;
import org.bukkit.Material;
import main.java.me.dniym.enums.Msg;
import main.java.me.dniym.listeners.fListener;
import net.md_5.bungee.api.ChatColor;
import java.nio.charset.Charset;
import org.bukkit.block.Sign;
import main.java.me.dniym.IllegalStack;
import main.java.me.dniym.enums.Protections;
import org.apache.logging.log4j.Logger;
import org.bukkit.block.BlockState;
import java.util.Set;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.util.Map;

public class sTimer implements Runnable
{
    private static final Map<Block, Player> signBlock;
    private static final Set<BlockState[]> entList;
    private static final Set<String> checkedChunks;
    private static final Logger LOGGER;
    private static long signCheck;
    private static long chunkScan;
    private static boolean scanChunks;
    
    public sTimer() {
        if (Protections.DestroyBadSignsonChunkLoad.isEnabled()) {
            sTimer.scanChunks = true;
        }
    }
    
    public static long getSignCheck() {
        return sTimer.signCheck;
    }
    
    public static void setSignCheck(final long signCheck) {
        sTimer.signCheck = signCheck;
    }
    
    public static void checkSign(final Block block, final Player player) {
        sTimer.signBlock.put(block, player);
        if (sTimer.signCheck == -1L) {
            sTimer.signCheck = System.currentTimeMillis() + 4000L;
        }
    }
    
    public static void checkChunk(final String chunkID, final BlockState[] tileEntities) {
        if (!sTimer.checkedChunks.contains(chunkID)) {
            sTimer.entList.add(tileEntities);
            sTimer.checkedChunks.add(chunkID);
        }
    }
    
    @Override
    public void run() {
        if (!Protections.DestroyBadSignsonChunkLoad.isEnabled() || Protections.DestroyBadSignsonChunkLoad.notifyOnly()) {
            return;
        }
        if (getSignCheck() != -1L && System.currentTimeMillis() >= getSignCheck()) {
            for (final Block b : sTimer.signBlock.keySet()) {
                Scheduler.executeOrScheduleSync((Plugin)IllegalStack.getPlugin(), () -> {
                    final BlockState st2 = b.getState();
                    if (st2 instanceof Sign) {
                        final Sign sign2 = (Sign)st2;
                        boolean illegal = false;
                        sign2.getLines();
                        final String[] array2;
                        int k = 0;
                        for (int length3 = array2.length; k < length3; ++k) {
                            final String line2 = array2[k];
                            if (!Charset.forName(Protections.ValidCharset.getTxtValue()).newEncoder().canEncode(ChatColor.stripColor(line2))) {
                                illegal = true;
                                sTimer.LOGGER.info("Found a sign with illegal chars: line with invalid text was: {} @ {}", (Object)line2, (Object)sign2.getLocation().toString());
                            }
                        }
                        final Player p = sTimer.signBlock.get(sign2.getBlock());
                        if (illegal) {
                            if (p != null) {
                                fListener.getLog().append2(Msg.SignRemovedOnPlace.getValue(sign2.getLocation(), sTimer.signBlock.get(b).getName()));
                            }
                            sign2.getBlock().setType(Material.AIR);
                            p.kickPlayer(Msg.SignKickPlayerMsg.getValue());
                        }
                    }
                    return;
                }, b.getLocation());
            }
            sTimer.signBlock.clear();
            setSignCheck(-1L);
        }
        if (System.currentTimeMillis() >= sTimer.chunkScan && sTimer.scanChunks) {
            final HashSet<Block> found = new HashSet<Block>();
            for (final BlockState[] array : sTimer.entList) {
                final BlockState[] bs = array;
                for (final BlockState st : array) {
                    if (st instanceof Sign) {
                        final Sign sign = (Sign)st;
                        for (final String line : sign.getLines()) {
                            if (!Charset.forName(Protections.ValidCharset.getTxtValue()).newEncoder().canEncode(ChatColor.stripColor(line))) {
                                Scheduler.executeOrScheduleSync((Plugin)IllegalStack.getPlugin(), () -> sign.getBlock().setType(Material.AIR), sign.getLocation());
                                found.add(sign.getBlock());
                            }
                        }
                    }
                }
            }
            if (!found.isEmpty()) {
                for (final Block b2 : found) {
                    fListener.getLog().append2(Msg.SignRemoved.getValue(b2.getLocation(), ""));
                }
            }
            sTimer.chunkScan = System.currentTimeMillis() + 5000L;
            sTimer.entList.clear();
        }
    }
    
    static {
        signBlock = new ConcurrentHashMap<Block, Player>();
        entList = ConcurrentHashMap.newKeySet();
        checkedChunks = ConcurrentHashMap.newKeySet();
        LOGGER = LogManager.getLogger("IllegalStack/" + sTimer.class.getSimpleName());
        sTimer.signCheck = 0L;
        sTimer.chunkScan = 0L;
        sTimer.scanChunks = false;
    }
}
