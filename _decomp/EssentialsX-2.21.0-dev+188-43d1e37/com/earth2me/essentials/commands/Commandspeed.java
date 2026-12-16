// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Arrays;
import java.util.Collections;
import com.earth2me.essentials.utils.FloatUtil;
import java.util.Iterator;
import org.bukkit.entity.Player;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.User;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;
import java.util.List;

public class Commandspeed extends EssentialsCommand
{
    private static final List<String> types;
    private static final List<String> speeds;
    
    public Commandspeed() {
        super("speed");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        this.speedOtherPlayers(server, sender, this.isFlyMode(args[0]), true, this.getMoveSpeed(args[1]), args[2]);
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        final boolean isBypass = user.isAuthorized("essentials.speed.bypass");
        boolean isFly;
        float speed;
        if (args.length == 1) {
            isFly = this.flyPermCheck(user, user.getBase().isFlying());
            speed = this.getMoveSpeed(args[0]);
        }
        else {
            isFly = this.flyPermCheck(user, this.isFlyMode(args[0]));
            speed = this.getMoveSpeed(args[1]);
            if (args.length > 2 && user.isAuthorized("essentials.speed.others")) {
                if (args[2].trim().length() < 2) {
                    throw new PlayerNotFoundException();
                }
                this.speedOtherPlayers(server, user.getSource(), isFly, isBypass, speed, args[2]);
                return;
            }
        }
        if (isFly) {
            user.getBase().setFlySpeed(this.getRealMoveSpeed(speed, true, isBypass));
            user.sendTl("moveSpeed", AdventureUtil.parsed(user.playerTl("flying", new Object[0])), speed, user.getDisplayName());
            return;
        }
        user.getBase().setWalkSpeed(this.getRealMoveSpeed(speed, false, isBypass));
        user.sendTl("moveSpeed", AdventureUtil.parsed(user.playerTl("walking", new Object[0])), speed, user.getDisplayName());
    }
    
    private void speedOtherPlayers(final Server server, final CommandSource sender, final boolean isFly, final boolean isBypass, final float speed, final String name) throws PlayerNotFoundException {
        final boolean skipHidden = sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).canInteractVanished();
        boolean foundUser = false;
        final List<Player> matchedPlayers = server.matchPlayer(name);
        for (final Player matchPlayer : matchedPlayers) {
            final User player = this.ess.getUser(matchPlayer);
            if (skipHidden && player.isHidden(sender.getPlayer()) && player.isHiddenFrom(sender.getPlayer())) {
                continue;
            }
            foundUser = true;
            if (isFly) {
                matchPlayer.setFlySpeed(this.getRealMoveSpeed(speed, true, isBypass));
                sender.sendTl("moveSpeed", AdventureUtil.parsed(sender.tl("flying", new Object[0])), speed, matchPlayer.getDisplayName());
            }
            else {
                matchPlayer.setWalkSpeed(this.getRealMoveSpeed(speed, false, isBypass));
                sender.sendTl("moveSpeed", AdventureUtil.parsed(sender.tl("walking", new Object[0])), speed, matchPlayer.getDisplayName());
            }
        }
        if (!foundUser) {
            throw new PlayerNotFoundException();
        }
    }
    
    private Boolean flyPermCheck(final User user, final boolean input) {
        final boolean canFly = user.isAuthorized("essentials.speed.fly");
        final boolean canWalk = user.isAuthorized("essentials.speed.walk");
        if ((input && canFly) || (!input && canWalk) || (!canFly && !canWalk)) {
            return input;
        }
        return !canWalk;
    }
    
    private boolean isFlyMode(final String modeString) throws NotEnoughArgumentsException {
        boolean isFlyMode;
        if (modeString.contains("fly") || modeString.equalsIgnoreCase("f")) {
            isFlyMode = true;
        }
        else {
            if (!modeString.contains("walk") && !modeString.contains("run") && !modeString.equalsIgnoreCase("w") && !modeString.equalsIgnoreCase("r")) {
                throw new NotEnoughArgumentsException();
            }
            isFlyMode = false;
        }
        return isFlyMode;
    }
    
    private float getMoveSpeed(final String moveSpeed) throws NotEnoughArgumentsException {
        float userSpeed;
        try {
            userSpeed = FloatUtil.parseFloat(moveSpeed);
            if (userSpeed > 10.0f) {
                userSpeed = 10.0f;
            }
            else if (userSpeed < 1.0E-4f) {
                userSpeed = 1.0E-4f;
            }
        }
        catch (final NumberFormatException e) {
            throw new NotEnoughArgumentsException();
        }
        return userSpeed;
    }
    
    private float getRealMoveSpeed(final float userSpeed, final boolean isFly, final boolean isBypass) {
        final float defaultSpeed = isFly ? 0.1f : 0.2f;
        float maxSpeed = 1.0f;
        if (!isBypass) {
            maxSpeed = (float)(isFly ? this.ess.getSettings().getMaxFlySpeed() : this.ess.getSettings().getMaxWalkSpeed());
        }
        if (userSpeed < 1.0f) {
            return defaultSpeed * userSpeed;
        }
        final float ratio = (userSpeed - 1.0f) / 9.0f * (maxSpeed - defaultSpeed);
        return ratio + defaultSpeed;
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Commandspeed.types;
        }
        if (args.length == 2) {
            return Commandspeed.speeds;
        }
        if (args.length == 3 && sender.isAuthorized("essentials.speed.others")) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
    
    static {
        types = Arrays.asList("walk", "fly", "1", "1.5", "1.75", "2");
        speeds = Arrays.asList("1", "1.5", "1.75", "2");
    }
}
