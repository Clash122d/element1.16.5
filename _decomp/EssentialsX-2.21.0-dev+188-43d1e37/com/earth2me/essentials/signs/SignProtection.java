// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import java.util.Locale;
import org.bukkit.block.Sign;
import org.bukkit.block.BlockFace;
import com.earth2me.essentials.utils.MaterialUtil;
import java.util.HashMap;
import net.ess3.api.MaxMoneyException;
import java.util.Iterator;
import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import java.util.Map;
import com.earth2me.essentials.ChargeException;
import org.bukkit.block.Block;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;
import com.earth2me.essentials.utils.EnumUtil;
import org.bukkit.Material;
import java.util.Set;

@Deprecated
public class SignProtection extends EssentialsSign
{
    private final transient Set<Material> protectedBlocks;
    
    public SignProtection() {
        super("Protection");
        this.protectedBlocks = EnumUtil.getAllMatching(Material.class, "CHEST", "FURNACE", "BURNING_FURNACE", "DISPENSER");
    }
    
    @Override
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        sign.setLine(3, "§4" + username);
        if (this.hasAdjacentBlock(sign.getBlock(), new Block[0])) {
            final SignProtectionState state = this.isBlockProtected(sign.getBlock(), player, username, true);
            if (state == SignProtectionState.NOSIGN || state == SignProtectionState.OWNER || player.isAuthorized("essentials.signs.protection.override")) {
                sign.setLine(3, "§1" + username);
                return true;
            }
        }
        player.sendTl("signProtectInvalidLocation", new Object[0]);
        return false;
    }
    
    @Override
    protected boolean onSignBreak(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException {
        final SignProtectionState state = this.checkProtectionSign(sign, player, username);
        return state == SignProtectionState.OWNER;
    }
    
    public boolean hasAdjacentBlock(final Block block, final Block... ignoredBlocks) {
        final Block[] adjacentBlocks;
        final Block[] faces = adjacentBlocks = this.getAdjacentBlocks(block);
        for (final Block b : adjacentBlocks) {
            for (final Block ignoredBlock : ignoredBlocks) {
                if (b.getLocation().equals((Object)ignoredBlock.getLocation())) {}
            }
            if (this.protectedBlocks.contains(b.getType())) {
                return true;
            }
        }
        return false;
    }
    
    private void checkIfSignsAreBroken(final Block block, final User player, final String username, final IEssentials ess) throws MaxMoneyException {
        final Map<Location, SignProtectionState> signs = this.getConnectedSigns(block, player, username, false);
        for (final Map.Entry<Location, SignProtectionState> entry : signs.entrySet()) {
            if (entry.getValue() != SignProtectionState.NOSIGN) {
                final Block sign = entry.getKey().getBlock();
                if (this.hasAdjacentBlock(sign, block)) {
                    continue;
                }
                block.setType(Material.AIR);
                final Trade trade = new Trade(new ItemStack(sign.getType(), 1), ess);
                trade.pay(player, Trade.OverflowType.DROP);
            }
        }
    }
    
    private Map<Location, SignProtectionState> getConnectedSigns(final Block block, final User user, final String username, final boolean secure) {
        final Map<Location, SignProtectionState> signs = new HashMap<Location, SignProtectionState>();
        this.getConnectedSigns(block, signs, user, username, secure ? 4 : 2);
        return signs;
    }
    
    private void getConnectedSigns(final Block block, final Map<Location, SignProtectionState> signs, final User user, final String username, final int depth) {
        final Block[] adjacentBlocks;
        final Block[] faces = adjacentBlocks = this.getAdjacentBlocks(block);
        for (final Block b : adjacentBlocks) {
            final Location loc = b.getLocation();
            if (!signs.containsKey(loc)) {
                final SignProtectionState check = this.checkProtectionSign(b, user, username);
                signs.put(loc, check);
                if (this.protectedBlocks.contains(b.getType()) && depth > 0) {
                    this.getConnectedSigns(b, signs, user, username, depth - 1);
                }
            }
        }
    }
    
    private SignProtectionState checkProtectionSign(final Block block, final User user, final String username) {
        if (MaterialUtil.isSign(block.getType())) {
            final BlockSign sign = new BlockSign(block);
            if (sign.getLine(0).equals(this.getSuccessName())) {
                return this.checkProtectionSign(sign, user, username);
            }
        }
        return SignProtectionState.NOSIGN;
    }
    
    private SignProtectionState checkProtectionSign(final ISign sign, final User user, final String username) {
        if (user == null || username == null) {
            return SignProtectionState.NOT_ALLOWED;
        }
        if (user.isAuthorized("essentials.signs.protection.override")) {
            return SignProtectionState.OWNER;
        }
        if (this.isOwner(user.getEssentials(), user, sign, 3, "§1")) {
            return SignProtectionState.OWNER;
        }
        for (int i = 1; i <= 2; ++i) {
            final String line = sign.getLine(i);
            if (line.startsWith("(") && line.endsWith(")") && user.inGroup(line.substring(1, line.length() - 1))) {
                return SignProtectionState.ALLOWED;
            }
            if (line.equalsIgnoreCase(username)) {
                return SignProtectionState.ALLOWED;
            }
        }
        return SignProtectionState.NOT_ALLOWED;
    }
    
    private Block[] getAdjacentBlocks(final Block block) {
        return new Block[] { block.getRelative(BlockFace.NORTH), block.getRelative(BlockFace.SOUTH), block.getRelative(BlockFace.EAST), block.getRelative(BlockFace.WEST), block.getRelative(BlockFace.DOWN), block.getRelative(BlockFace.UP) };
    }
    
    public SignProtectionState isBlockProtected(final Block block, final User user, final String username, final boolean secure) {
        final Map<Location, SignProtectionState> signs = this.getConnectedSigns(block, user, username, secure);
        SignProtectionState retstate = SignProtectionState.NOSIGN;
        for (final SignProtectionState state : signs.values()) {
            if (state == SignProtectionState.ALLOWED) {
                retstate = state;
            }
            else {
                if (state != SignProtectionState.NOT_ALLOWED || retstate == SignProtectionState.ALLOWED) {
                    continue;
                }
                retstate = state;
            }
        }
        if (!secure || retstate == SignProtectionState.NOSIGN) {
            for (final SignProtectionState state : signs.values()) {
                if (state == SignProtectionState.OWNER) {
                    return state;
                }
            }
        }
        return retstate;
    }
    
    public boolean isBlockProtected(final Block block) {
        final Block[] adjacentBlocks;
        final Block[] faces = adjacentBlocks = this.getAdjacentBlocks(block);
        for (final Block b : adjacentBlocks) {
            if (MaterialUtil.isSign(b.getType())) {
                final Sign sign = (Sign)b.getState();
                if (sign.getLine(0).equalsIgnoreCase("§1[Protection]")) {
                    return true;
                }
            }
            if (this.protectedBlocks.contains(b.getType())) {
                final Block[] adjacentBlocks2;
                final Block[] faceChest = adjacentBlocks2 = this.getAdjacentBlocks(b);
                for (final Block a : adjacentBlocks2) {
                    if (MaterialUtil.isSign(a.getType())) {
                        final Sign sign2 = (Sign)a.getState();
                        if (sign2.getLine(0).equalsIgnoreCase("§1[Protection]")) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public Set<Material> getBlocks() {
        return this.protectedBlocks;
    }
    
    @Override
    public boolean areHeavyEventRequired() {
        return true;
    }
    
    @Override
    protected boolean onBlockPlace(final Block block, final User player, final String username, final IEssentials ess) throws SignException {
        for (final Block adjBlock : this.getAdjacentBlocks(block)) {
            final SignProtectionState state = this.isBlockProtected(adjBlock, player, username, true);
            if ((state == SignProtectionState.ALLOWED || state == SignProtectionState.NOT_ALLOWED) && !player.isAuthorized("essentials.signs.protection.override")) {
                player.sendTl("noPlacePermission", block.getType().toString().toLowerCase(Locale.ENGLISH));
                return false;
            }
        }
        return true;
    }
    
    @Override
    protected boolean onBlockInteract(final Block block, final User player, final String username, final IEssentials ess) throws SignException {
        final SignProtectionState state = this.isBlockProtected(block, player, username, false);
        if (state == SignProtectionState.OWNER || state == SignProtectionState.NOSIGN || state == SignProtectionState.ALLOWED) {
            return true;
        }
        if (state == SignProtectionState.NOT_ALLOWED && player.isAuthorized("essentials.signs.protection.override")) {
            return true;
        }
        player.sendTl("noAccessPermission", block.getType().toString().toLowerCase(Locale.ENGLISH));
        return false;
    }
    
    @Override
    protected boolean onBlockBreak(final Block block, final User player, final String username, final IEssentials ess) throws SignException, MaxMoneyException {
        final SignProtectionState state = this.isBlockProtected(block, player, username, false);
        if (state == SignProtectionState.OWNER || state == SignProtectionState.NOSIGN) {
            this.checkIfSignsAreBroken(block, player, username, ess);
            return true;
        }
        if ((state == SignProtectionState.ALLOWED || state == SignProtectionState.NOT_ALLOWED) && player.isAuthorized("essentials.signs.protection.override")) {
            this.checkIfSignsAreBroken(block, player, username, ess);
            return true;
        }
        player.sendTl("noDestroyPermission", block.getType().toString().toLowerCase(Locale.ENGLISH));
        return false;
    }
    
    public boolean onBlockBreak(final Block block, final IEssentials ess) {
        final SignProtectionState state = this.isBlockProtected(block, null, null, false);
        return state == SignProtectionState.NOSIGN;
    }
    
    public boolean onBlockExplode(final Block block, final IEssentials ess) {
        final SignProtectionState state = this.isBlockProtected(block, null, null, false);
        return state == SignProtectionState.NOSIGN;
    }
    
    public boolean onBlockBurn(final Block block, final IEssentials ess) {
        final SignProtectionState state = this.isBlockProtected(block, null, null, false);
        return state == SignProtectionState.NOSIGN;
    }
    
    public boolean onBlockIgnite(final Block block, final IEssentials ess) {
        final SignProtectionState state = this.isBlockProtected(block, null, null, false);
        return state == SignProtectionState.NOSIGN;
    }
    
    public boolean onBlockPush(final Block block, final IEssentials ess) {
        final SignProtectionState state = this.isBlockProtected(block, null, null, false);
        return state == SignProtectionState.NOSIGN;
    }
    
    public enum SignProtectionState
    {
        NOT_ALLOWED, 
        ALLOWED, 
        NOSIGN, 
        OWNER;
    }
}
