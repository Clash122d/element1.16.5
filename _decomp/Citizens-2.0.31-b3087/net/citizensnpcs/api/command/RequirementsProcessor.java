// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command;

import net.citizensnpcs.api.command.exception.CommandException;
import java.util.Set;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.api.trait.trait.MobType;
import java.util.Collection;
import java.util.EnumSet;
import com.google.common.collect.Sets;
import org.bukkit.entity.EntityType;
import java.util.Arrays;
import net.citizensnpcs.api.trait.trait.Owner;
import net.citizensnpcs.api.command.exception.RequirementMissingException;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import java.lang.annotation.Annotation;

public class RequirementsProcessor implements CommandAnnotationProcessor
{
    @Override
    public Class<? extends Annotation> getAnnotationClass() {
        return Requirements.class;
    }
    
    @Override
    public void process(final CommandSender sender, final CommandContext context, final Annotation instance, final Object[] methodArgs) throws CommandException {
        final Requirements requirements = (Requirements)instance;
        NPC npc = (methodArgs.length >= 3 && methodArgs[2] instanceof NPC) ? ((NPC)methodArgs[2]) : null;
        final boolean canRedefineSelected = context.hasValueFlag("id") && sender.hasPermission("npc.select");
        String error = Messaging.tr("citizens.commands.requirements.must-have-selected", new Object[0]);
        if (canRedefineSelected) {
            npc = CitizensAPI.getNPCRegistry().getById(context.getFlagInteger("id"));
            if (methodArgs.length >= 3) {
                methodArgs[2] = npc;
            }
            if (npc == null) {
                error = error + ' ' + Messaging.tr("citizens.commands.id-not-found", context.getFlagInteger("id"));
            }
        }
        if (requirements.selected() && npc == null) {
            throw new RequirementMissingException(error);
        }
        if (requirements.ownership() && npc != null && !sender.hasPermission("citizens.admin") && !npc.getOrAddTrait(Owner.class).isOwnedBy(sender)) {
            throw new RequirementMissingException(Messaging.tr("citizens.commands.requirements.must-be-owner", new Object[0]));
        }
        if (npc == null) {
            return;
        }
        for (final Class<? extends Trait> clazz : requirements.traits()) {
            if (!npc.hasTrait(clazz)) {
                throw new RequirementMissingException(Messaging.tr("citizens.commands.requirements.missing-required-trait", clazz.getSimpleName()));
            }
        }
        Set<EntityType> types = Sets.newEnumSet((Iterable)Arrays.asList(requirements.types()), (Class)EntityType.class);
        if (types.contains(EntityType.UNKNOWN)) {
            types = EnumSet.allOf(EntityType.class);
        }
        types.removeAll(Sets.newHashSet((Object[])requirements.excludedTypes()));
        final EntityType type = npc.getOrAddTrait(MobType.class).getType();
        if (!types.contains(type)) {
            throw new RequirementMissingException(Messaging.tr("citizens.commands.requirements.disallowed-mobtype", type.name().toLowerCase().replace('_', ' ')));
        }
        if (requirements.livingEntity() && !type.isAlive()) {
            throw new RequirementMissingException(Messaging.tr("citizens.commands.requirements.living-entity", methodArgs));
        }
    }
}
