// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument.location;

import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import java.util.Collections;
import ru.cwcode.commands.paperplatform.paper.PaperSender;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import org.bukkit.Bukkit;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import ru.cwcode.commands.Argument;

public class TargetXArg extends Argument
{
    private final LocationPart part;
    
    public TargetXArg(final LocationPart part) {
        this.part = part;
    }
    
    @Override
    public boolean valid(final String raw) {
        switch (this.part) {
            case X:
            case Y:
            case Z: {
                return NumbersUtils.isNumber(raw);
            }
            case PITCH: {
                final float pitch = Float.parseFloat(raw);
                return NumbersUtils.isNumber(raw) && pitch >= -90.0f && pitch <= 90.0f;
            }
            case YAW: {
                final float yaw = Float.parseFloat(raw);
                return NumbersUtils.isNumber(raw) && yaw >= 0.0f && yaw < 360.0f;
            }
            case WORLD: {
                return Bukkit.getWorld(raw) != null;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        if (sender instanceof PaperSender) {
            final Player player = ((PaperSender)sender).getPlayer();
            final Block targetBlock = player.getTargetBlockExact(100);
            Location targetLocation;
            if (targetBlock == null) {
                targetLocation = player.getLocation();
            }
            else {
                targetLocation = targetBlock.getLocation();
                targetLocation.setYaw(player.getLocation().getYaw());
                targetLocation.setPitch(player.getLocation().getPitch());
            }
            return this.part.getSuggestion(targetLocation);
        }
        return Collections.singletonList(this.part.name());
    }
    
    @Override
    public String argumentName() {
        return this.part.name();
    }
    
    @Override
    public Object map() {
        switch (this.part) {
            case X:
            case Y:
            case Z: {
                return this.toDouble();
            }
            case PITCH:
            case YAW: {
                return this.toFloat();
            }
            case WORLD: {
                return Bukkit.getWorld(this.part.name());
            }
            default: {
                throw new IllegalArgumentException("Unknown location part: " + String.valueOf(this.part));
            }
        }
    }
}
