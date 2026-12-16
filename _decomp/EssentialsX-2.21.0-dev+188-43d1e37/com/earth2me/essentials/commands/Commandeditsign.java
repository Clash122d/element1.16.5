// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import org.bukkit.util.Vector;
import org.bukkit.block.data.type.WallHangingSign;
import org.bukkit.block.data.type.HangingSign;
import org.bukkit.block.data.type.WallSign;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.block.sign.Side;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import org.bukkit.ChatColor;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.FormatUtil;
import net.ess3.api.TranslatableException;
import org.bukkit.block.Sign;
import com.earth2me.essentials.utils.NumberUtil;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandeditsign extends EssentialsCommand
{
    public Commandeditsign() {
        super("editsign");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0 || (args.length > 1 && !NumberUtil.isInt(args[1]))) {
            throw new NotEnoughArgumentsException();
        }
        final Block target = user.getTargetBlock(5);
        if (!(target.getState() instanceof Sign)) {
            throw new TranslatableException("editsignCommandTarget", new Object[0]);
        }
        final ModifiableSign sign = this.wrapSign((Sign)target.getState(), user);
        try {
            if (args[0].equalsIgnoreCase("set") && args.length > 2) {
                final String[] existingLines = sign.getLines();
                final int line = Integer.parseInt(args[1]) - 1;
                final String text = FormatUtil.formatString(user, "essentials.editsign", EssentialsCommand.getFinalArg(args, 2)).trim();
                if (ChatColor.stripColor(text).length() > 15 && !user.isAuthorized("essentials.editsign.unlimited")) {
                    throw new TranslatableException("editsignCommandLimit", new Object[0]);
                }
                existingLines[line] = text;
                if (this.callSignEvent(sign, user.getBase(), existingLines)) {
                    return;
                }
                user.sendTl("editsignCommandSetSuccess", line + 1, text);
            }
            else if (args[0].equalsIgnoreCase("clear")) {
                if (args.length == 1) {
                    final String[] existingLines = sign.getLines();
                    for (int i = 0; i < 4; ++i) {
                        existingLines[i] = "";
                    }
                    if (this.callSignEvent(sign, user.getBase(), existingLines)) {
                        return;
                    }
                    user.sendTl("editsignCommandClear", new Object[0]);
                }
                else {
                    final String[] existingLines = sign.getLines();
                    final int line = Integer.parseInt(args[1]) - 1;
                    existingLines[line] = "";
                    if (this.callSignEvent(sign, user.getBase(), existingLines)) {
                        return;
                    }
                    user.sendTl("editsignCommandClearLine", line + 1);
                }
            }
            else if (args[0].equalsIgnoreCase("copy")) {
                final int line2 = (args.length == 1) ? -1 : (Integer.parseInt(args[1]) - 1);
                if (line2 == -1) {
                    for (int i = 0; i < 4; ++i) {
                        user.getSignCopy().set(i, FormatUtil.unformatString(user, "essentials.editsign", sign.getLine(i)));
                    }
                    user.sendTl("editsignCopy", commandLabel);
                }
                else {
                    user.getSignCopy().set(line2, FormatUtil.unformatString(user, "essentials.editsign", sign.getLine(line2)));
                    user.sendTl("editsignCopyLine", line2 + 1, commandLabel);
                }
            }
            else {
                if (!args[0].equalsIgnoreCase("paste")) {
                    throw new NotEnoughArgumentsException();
                }
                final int line2 = (args.length == 1) ? -1 : (Integer.parseInt(args[1]) - 1);
                final String[] existingLines2 = sign.getLines();
                if (line2 == -1) {
                    for (int j = 0; j < 4; ++j) {
                        existingLines2[j] = FormatUtil.formatString(user, "essentials.editsign", user.getSignCopy().get(j));
                    }
                    user.sendTl("editsignPaste", commandLabel);
                }
                else {
                    existingLines2[line2] = FormatUtil.formatString(user, "essentials.editsign", user.getSignCopy().get(line2));
                    user.sendTl("editsignPasteLine", line2 + 1, commandLabel);
                }
                this.callSignEvent(sign, user.getBase(), existingLines2);
            }
        }
        catch (final IndexOutOfBoundsException e) {
            throw new TranslatableException(e, "editsignCommandNoLine", new Object[0]);
        }
    }
    
    private boolean callSignEvent(final ModifiableSign sign, final Player player, final String[] lines) {
        SignChangeEvent event;
        if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_20_1_R01)) {
            if (sign.isWaxed() && !player.hasPermission("essentials.editsign.waxed.exempt")) {
                return true;
            }
            event = new SignChangeEvent(sign.getBlock(), player, lines, sign.isFront() ? Side.FRONT : Side.BACK);
        }
        else {
            event = new SignChangeEvent(sign.getBlock(), player, lines);
        }
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().info("SignChangeEvent canceled for /editsign execution by " + player.getName());
            }
            return true;
        }
        for (int i = 0; i < 4; ++i) {
            sign.setLine(i, lines[i]);
        }
        sign.update();
        return false;
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Lists.newArrayList((Object[])new String[] { "set", "clear", "copy", "paste" });
        }
        if (args.length == 2) {
            return Lists.newArrayList((Object[])new String[] { "1", "2", "3", "4" });
        }
        if (args.length != 3 || !args[0].equalsIgnoreCase("set") || !NumberUtil.isPositiveInt(args[1])) {
            return Collections.emptyList();
        }
        final int line = Integer.parseInt(args[1]);
        final Block target = user.getTargetBlock(5);
        if (target.getState() instanceof Sign && line <= 4) {
            final ModifiableSign sign = this.wrapSign((Sign)target.getState(), user);
            return Lists.newArrayList((Object[])new String[] { FormatUtil.unformatString(user, "essentials.editsign", sign.getLine(line - 1)) });
        }
        return Collections.emptyList();
    }
    
    private ModifiableSign wrapSign(final Sign sign, final User user) {
        if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_20_1_R01)) {
            final Vector eyeLocLessSign = user.getBase().getEyeLocation().toVector().subtract(sign.getLocation().add(0.5, 0.5, 0.5).toVector());
            final BlockData signBlockData = sign.getBlockData();
            BlockFace signDirection;
            if (signBlockData instanceof org.bukkit.block.data.type.Sign) {
                signDirection = ((org.bukkit.block.data.type.Sign)signBlockData).getRotation();
            }
            else if (signBlockData instanceof WallSign) {
                signDirection = ((WallSign)signBlockData).getFacing();
            }
            else if (signBlockData instanceof HangingSign) {
                signDirection = ((HangingSign)signBlockData).getRotation();
            }
            else {
                if (!(signBlockData instanceof WallHangingSign)) {
                    throw new IllegalStateException("Unknown block data for sign: " + signBlockData.getClass());
                }
                signDirection = ((WallHangingSign)signBlockData).getFacing();
            }
            final Side side = (eyeLocLessSign.dot(signDirection.getDirection()) > 0.0) ? Side.FRONT : Side.BACK;
            return new ModifiableSign(sign) {
                @Override
                String[] getLines() {
                    return this.sign.getSide(side).getLines();
                }
                
                @Override
                String getLine(final int line) {
                    return this.sign.getSide(side).getLine(line);
                }
                
                @Override
                void setLine(final int line, final String text) {
                    this.sign.getSide(side).setLine(line, text);
                }
                
                @Override
                boolean isFront() {
                    return side == Side.FRONT;
                }
                
                @Override
                boolean isWaxed() {
                    return this.sign.isWaxed();
                }
            };
        }
        return new ModifiableSign(sign) {
            @Override
            String[] getLines() {
                return this.sign.getLines();
            }
            
            @Override
            String getLine(final int line) {
                return this.sign.getLine(line);
            }
            
            @Override
            void setLine(final int line, final String text) {
                this.sign.setLine(line, text);
            }
            
            @Override
            boolean isFront() {
                return true;
            }
            
            @Override
            boolean isWaxed() {
                return false;
            }
        };
    }
    
    private abstract static class ModifiableSign
    {
        protected final Sign sign;
        
        protected ModifiableSign(final Sign sign) {
            this.sign = sign;
        }
        
        abstract String getLine(final int line);
        
        abstract String[] getLines();
        
        abstract void setLine(final int line, final String text);
        
        abstract boolean isFront();
        
        abstract boolean isWaxed();
        
        Block getBlock() {
            return this.sign.getBlock();
        }
        
        void update() {
            this.sign.update();
        }
    }
}
