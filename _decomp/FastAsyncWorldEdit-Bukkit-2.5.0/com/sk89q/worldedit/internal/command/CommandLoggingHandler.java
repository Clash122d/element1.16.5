// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.command;

import java.util.logging.Handler;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.math.Vector3;
import java.util.Optional;
import com.sk89q.worldedit.IncompleteRegionException;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.entity.Player;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.enginehub.piston.exception.CommandException;
import com.sk89q.worldedit.world.World;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.command.util.Logging;
import org.enginehub.piston.CommandParameters;
import java.lang.reflect.Method;
import com.google.common.base.Preconditions;
import java.util.logging.Logger;
import com.sk89q.worldedit.WorldEdit;
import org.enginehub.piston.gen.CommandCallListener;

public class CommandLoggingHandler implements CommandCallListener, AutoCloseable
{
    private final WorldEdit worldEdit;
    private final Logger logger;
    
    public CommandLoggingHandler(final WorldEdit worldEdit, final Logger logger) {
        Preconditions.checkNotNull((Object)worldEdit);
        Preconditions.checkNotNull((Object)logger);
        this.worldEdit = worldEdit;
        this.logger = logger;
    }
    
    @Override
    public void beforeCall(final Method method, final CommandParameters parameters) {
        final Logging loggingAnnotation = method.getAnnotation(Logging.class);
        final StringBuilder builder = new StringBuilder();
        Logging.LogMode logMode;
        if (loggingAnnotation == null) {
            logMode = null;
        }
        else {
            logMode = loggingAnnotation.value();
        }
        final Optional<Actor> actorOpt = parameters.injectedValue((Key<Actor>)Key.of((Class<T>)Actor.class));
        if (!actorOpt.isPresent()) {
            return;
        }
        final Actor actor = actorOpt.get();
        World world;
        try {
            final Optional<World> worldOpt = parameters.injectedValue((Key<World>)Key.of((Class<T>)World.class));
            if (!worldOpt.isPresent()) {
                return;
            }
            world = worldOpt.get();
        }
        catch (final CommandException ex) {
            return;
        }
        builder.append("WorldEdit: ").append(actor.getName());
        builder.append(" (in \"").append(world.getName()).append("\")");
        builder.append(": ").append(parameters.getMetadata().getCalledName());
        builder.append(": ").append(Stream.concat((Stream<?>)Stream.of(parameters.getMetadata().getCalledName()), (Stream<?>)parameters.getMetadata().getArguments().stream()).collect((Collector<? super Object, ?, String>)Collectors.joining(" ")));
        if (logMode != null && actor instanceof Player) {
            final Player player = (Player)actor;
            Vector3 position = player.getLocation().toVector();
            final LocalSession session = this.worldEdit.getSessionManager().get(actor);
            switch (logMode) {
                case PLACEMENT: {
                    try {
                        position = session.getPlacementPosition(actor).toVector3();
                    }
                    catch (final IncompleteRegionException e) {
                        break;
                    }
                }
                case POSITION: {
                    builder.append(" - Position: ").append(position);
                    break;
                }
                case ALL: {
                    builder.append(" - Position: ").append(position);
                }
                case ORIENTATION_REGION: {
                    builder.append(" - Orientation: ").append(player.getCardinalDirection().name());
                }
                case REGION: {
                    try {
                        builder.append(" - Region: ").append(session.getSelection(world));
                    }
                    catch (final IncompleteRegionException e) {}
                    break;
                }
            }
        }
        this.logger.info(builder.toString());
    }
    
    @Override
    public void close() {
        for (final Handler h : this.logger.getHandlers()) {
            h.close();
        }
    }
}
