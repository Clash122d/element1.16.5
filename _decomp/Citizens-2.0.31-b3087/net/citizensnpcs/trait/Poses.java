// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.util.DataKey;
import java.util.Iterator;
import net.citizensnpcs.api.command.exception.CommandException;
import org.bukkit.command.ConsoleCommandSender;
import net.citizensnpcs.api.util.Paginator;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.event.SpawnReason;
import org.bukkit.Location;
import com.google.common.collect.Maps;
import net.citizensnpcs.util.Pose;
import java.util.Map;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("poses")
public class Poses extends Trait
{
    @Persist
    private String defaultPose;
    private final Map<String, Pose> poses;
    
    public Poses() {
        super("poses");
        this.poses = Maps.newHashMap();
    }
    
    public boolean addPose(final String name, final Location location) {
        return this.addPose(name, location, false);
    }
    
    public boolean addPose(String name, final Location location, final boolean isDefault) {
        name = name.toLowerCase();
        final Pose newPose = new Pose(name, location.getPitch(), location.getYaw());
        if (this.poses.containsKey(name)) {
            return false;
        }
        this.poses.put(name, newPose);
        if (isDefault) {
            this.defaultPose = name;
        }
        return true;
    }
    
    private void assumePose(final float yaw, final float pitch) {
        if (!this.npc.isSpawned()) {
            this.npc.spawn(this.npc.getStoredLocation(), SpawnReason.COMMAND);
        }
        Util.setRotation(this.npc.getEntity(), yaw, pitch);
    }
    
    public void assumePose(final Location location) {
        this.assumePose(location.getYaw(), location.getPitch());
    }
    
    public void assumePose(final String flag) {
        if (flag == null) {
            return;
        }
        final Pose pose = this.poses.get(flag.toLowerCase());
        this.assumePose(pose.getYaw(), pose.getPitch());
    }
    
    public void describe(final CommandSender sender, final int page) throws CommandException {
        final Paginator paginator = new Paginator().header("Pose").console(sender instanceof ConsoleCommandSender);
        paginator.addLine("<green>ID  <yellow>Name  <red>Pitch/Yaw");
        int i = 0;
        for (final Pose pose : this.poses.values()) {
            final String line = "<green>" + i + "<yellow>  " + pose.getName() + "<red>  " + pose.getPitch() + " " + pose.getYaw();
            paginator.addLine(line);
            ++i;
        }
        if (!paginator.sendPage(sender, page)) {
            throw new CommandException("citizens.commands.page-missing", new Object[] { page });
        }
    }
    
    public Pose getPose(final String name) {
        return (name == null) ? null : this.poses.get(name.toLowerCase());
    }
    
    public boolean hasPose(final String pose) {
        return pose != null && this.poses.containsKey(pose.toLowerCase());
    }
    
    @Override
    public void load(final DataKey key) throws NPCLoadException {
        this.poses.clear();
        for (final DataKey sub : key.getRelative("list").getIntegerSubKeys()) {
            try {
                final String[] parts = sub.getString("").split(";");
                this.poses.put(parts[0].toLowerCase(), new Pose(parts[0], Float.valueOf(parts[1]), Float.valueOf(parts[2])));
            }
            catch (final NumberFormatException e) {
                Messaging.logTr("citizens.notifications.skipping-invalid-pose", sub.name(), e.getMessage());
            }
        }
    }
    
    public boolean removePose(final String pose) {
        return pose != null && this.poses.remove(pose.toLowerCase()) != null;
    }
    
    @Override
    public void run() {
        if (!this.hasPose(this.defaultPose) || this.npc.getNavigator().isNavigating()) {
            return;
        }
        if (this.npc.hasTrait(LookClose.class)) {
            final LookClose trait = this.npc.getOrAddTrait(LookClose.class);
            if (trait.isEnabled() && trait.canSeeTarget()) {
                return;
            }
        }
        this.assumePose(this.defaultPose);
    }
    
    @Override
    public void save(final DataKey key) {
        key.removeKey("list");
        int i = 0;
        for (final Pose pose : this.poses.values()) {
            key.setString("list." + i, pose.stringValue());
            ++i;
        }
    }
    
    public void setDefaultPose(final String pose) {
        this.defaultPose = pose;
    }
}
