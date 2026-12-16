// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.claimcommand;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.Region;
import wgextender.VaultIntegration;
import java.math.BigInteger;
import com.sk89q.worldedit.IncompleteRegionException;
import wgextender.utils.WEUtils;
import org.bukkit.entity.Player;
import wgextender.Config;

public class BlockLimits
{
    public ProcessedClaimInfo processClaimInfo(final Config config, final Player player) {
        final ProcessedClaimInfo info = new ProcessedClaimInfo();
        Region psel;
        try {
            psel = WEUtils.getSelection(player);
        }
        catch (final IncompleteRegionException e) {
            return info;
        }
        final BlockVector3 min = psel.getMinimumPoint();
        final BlockVector3 max = psel.getMaximumPoint();
        BigInteger size = BigInteger.ONE;
        size = size.multiply(BigInteger.valueOf(max.getBlockX()).subtract(BigInteger.valueOf(min.getBlockX())).add(BigInteger.ONE));
        size = size.multiply(BigInteger.valueOf(max.getBlockZ()).subtract(BigInteger.valueOf(min.getBlockZ())).add(BigInteger.ONE));
        size = size.multiply(BigInteger.valueOf(max.getBlockY()).subtract(BigInteger.valueOf(min.getBlockY())).add(BigInteger.ONE));
        if (size.compareTo(BigInteger.valueOf(2147483647L)) > 0) {
            info.disallow();
            info.setInfo(size, BigInteger.valueOf(-1L));
            return info;
        }
        if (config.claimBlockLimitsEnabled) {
            if (player.hasPermission("worldguard.region.unlimited")) {
                return info;
            }
            final String[] pgroups = VaultIntegration.getInstance().getPermissions().getPlayerGroups(player);
            if (pgroups.length == 0) {
                return info;
            }
            int maxblocks = 0;
            for (String pgroup : pgroups) {
                pgroup = pgroup.toLowerCase();
                if (config.claimBlockLimins.containsKey(pgroup)) {
                    maxblocks = Math.max(maxblocks, config.claimBlockLimins.get(pgroup));
                }
            }
            final BigInteger maxblocksi = BigInteger.valueOf(maxblocks);
            if (size.compareTo(maxblocksi) > 0) {
                info.disallow();
                info.setInfo(size, maxblocksi);
                return info;
            }
        }
        return info;
    }
    
    protected static class ProcessedClaimInfo
    {
        private boolean claimAllowed;
        private BigInteger size;
        private BigInteger maxsize;
        
        protected ProcessedClaimInfo() {
            this.claimAllowed = true;
        }
        
        public void disallow() {
            this.claimAllowed = false;
        }
        
        public boolean isClaimAllowed() {
            return this.claimAllowed;
        }
        
        public void setInfo(final BigInteger claimed, final BigInteger max) {
            this.size = claimed;
            this.maxsize = max;
        }
        
        public String getClaimedSize() {
            return this.size.toString();
        }
        
        public String getMaxSize() {
            return this.maxsize.toString();
        }
    }
}
