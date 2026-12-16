// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.exception.CommandUsageException;
import net.citizensnpcs.api.command.Arg;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import java.util.Iterator;
import org.bukkit.Bukkit;
import org.bukkit.entity.Warden;
import org.bukkit.entity.Entity;
import com.google.common.collect.Maps;
import java.util.UUID;
import java.util.Map;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("wardentrait")
public class WardenTrait extends Trait
{
    private final Map<UUID, Integer> anger;
    
    public WardenTrait() {
        super("wardentrait");
        this.anger = Maps.newHashMap();
    }
    
    private void addAnger(final Entity entity, final int anger) {
        this.anger.put(entity.getUniqueId(), anger);
    }
    
    @Override
    public void run() {
        if (this.npc.isSpawned() && this.npc.getEntity() instanceof Warden) {
            final Warden warden = (Warden)this.npc.getEntity();
            for (final Map.Entry<UUID, Integer> entry : this.anger.entrySet()) {
                warden.setAnger(Bukkit.getEntity((UUID)entry.getKey()), (int)entry.getValue());
            }
        }
    }
    
    @Command(aliases = { "npc" }, usage = "warden anger [entity uuid/player name] [anger]", desc = "Sets warden modifiers", modifiers = { "warden" }, min = 1, max = 4, permission = "citizens.npc.warden")
    @Requirements(selected = true, ownership = true, types = { EntityType.WARDEN })
    public static void Warden(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(value = 1, completions = { "anger" }) final String command, @Arg(2) final String player, @Arg(3) final Integer anger) throws CommandException {
        final WardenTrait trait = npc.getOrAddTrait(WardenTrait.class);
        final String output = "";
        if (command.equalsIgnoreCase("anger")) {
            if (anger == null) {
                throw new CommandUsageException();
            }
            Entity entity = null;
            try {
                final UUID uuid = UUID.fromString(player);
                entity = Bukkit.getEntity(uuid);
            }
            catch (final IllegalArgumentException iae) {
                entity = (Entity)Bukkit.getOfflinePlayer(player).getPlayer();
            }
            if (entity != null) {
                trait.addAnger(entity, anger);
            }
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
            return;
        }
        throw new CommandUsageException();
    }
}
