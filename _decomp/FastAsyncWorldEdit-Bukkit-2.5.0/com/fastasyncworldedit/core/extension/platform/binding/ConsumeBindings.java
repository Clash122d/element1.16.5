// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.platform.binding;

import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extension.input.NoMatchException;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BlockType;
import com.fastasyncworldedit.core.util.image.ImageUtil;
import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.util.Identifiable;
import java.util.UUID;
import com.sk89q.worldedit.command.util.annotation.Preload;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.exception.StopExecutionException;
import com.sk89q.worldedit.command.util.annotation.Confirm;
import com.sk89q.worldedit.internal.expression.Expression;
import com.sk89q.worldedit.internal.annotation.Selection;
import com.sk89q.worldedit.regions.Region;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.command.util.annotation.Time;
import com.fastasyncworldedit.core.util.MainUtil;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.extension.platform.PlatformCommandManager;

public class ConsumeBindings extends Bindings
{
    private final PlatformCommandManager manager;
    
    public ConsumeBindings(final WorldEdit worldEdit, final PlatformCommandManager manager) {
        super(worldEdit);
        this.manager = manager;
    }
    
    @Time
    @Binding
    public Long time(final Actor actor, final String argument) {
        return MainUtil.timeToSec(argument) * 1000L;
    }
    
    @Binding
    @Confirm(Confirm.Processor.REGION)
    public int regionMultiple(final Actor actor, final InjectedValueAccess context, @Selection final Region region, final String argument) {
        try {
            final int times = (int)Expression.compile(argument, new String[0]).evaluate(new double[0]);
            return Confirm.Processor.REGION.check(actor, context, times);
        }
        catch (final Throwable t) {
            if (t instanceof StopExecutionException) {
                throw t;
            }
            throw new InputParseException(TextComponent.of(t.getMessage()), t);
        }
    }
    
    @Binding
    @Confirm(Confirm.Processor.RADIUS)
    public Integer radiusInteger(final Actor actor, final InjectedValueAccess context, final String argument) {
        try {
            final int times = (int)Expression.compile(argument, new String[0]).evaluate(new double[0]);
            return Confirm.Processor.RADIUS.check(actor, context, times);
        }
        catch (final Throwable t) {
            if (t instanceof StopExecutionException) {
                throw t;
            }
            throw new InputParseException(TextComponent.of(t.getMessage()), t);
        }
    }
    
    @Binding
    @Confirm(Confirm.Processor.LIMIT)
    public Integer limitInteger(final Actor actor, final InjectedValueAccess context, final String argument) {
        try {
            final int times = (int)Expression.compile(argument, new String[0]).evaluate(new double[0]);
            return Confirm.Processor.LIMIT.check(actor, context, times);
        }
        catch (final Throwable t) {
            if (t instanceof StopExecutionException) {
                throw t;
            }
            throw new InputParseException(TextComponent.of(t.getMessage()), t);
        }
    }
    
    @Binding
    @Confirm(Confirm.Processor.RADIUS)
    public Double radiusDouble(final Actor actor, final InjectedValueAccess context, final String argument) {
        try {
            final double times = Expression.compile(argument, new String[0]).evaluate(new double[0]);
            return Confirm.Processor.RADIUS.check(actor, context, times);
        }
        catch (final Throwable t) {
            if (t instanceof StopExecutionException) {
                throw t;
            }
            throw new InputParseException(TextComponent.of(t.getMessage()), t);
        }
    }
    
    @Binding
    @Confirm(Confirm.Processor.LIMIT)
    public Double limitDouble(final Actor actor, final InjectedValueAccess context, final String argument) {
        try {
            final double times = Expression.compile(argument, new String[0]).evaluate(new double[0]);
            return Confirm.Processor.LIMIT.check(actor, context, times);
        }
        catch (final Throwable t) {
            if (t instanceof StopExecutionException) {
                throw t;
            }
            throw new InputParseException(TextComponent.of(t.getMessage()), t);
        }
    }
    
    @Binding
    @Confirm(Confirm.Processor.RADIUS)
    public BlockVector2 radiusVec2(final Actor actor, final InjectedValueAccess context, final String argument) {
        final BlockVector2 radius = this.manager.parseConverter(argument, context, BlockVector2.class);
        final double length = radius.length();
        Confirm.Processor.RADIUS.check(actor, context, length);
        return radius;
    }
    
    @Binding
    @Confirm(Confirm.Processor.RADIUS)
    public BlockVector3 radiusVec3(final Actor actor, final InjectedValueAccess context, final String argument) {
        final BlockVector3 radius = this.manager.parseConverter(argument, context, BlockVector3.class);
        final double length = radius.length();
        Confirm.Processor.RADIUS.check(actor, context, length);
        return radius;
    }
    
    @Binding
    @Preload(Preload.PreloadCheck.PRELOAD)
    public void checkPreload(final Actor actor, final InjectedValueAccess context) {
        Preload.PreloadCheck.PRELOAD.preload(actor, context);
    }
    
    @Binding
    @Preload(Preload.PreloadCheck.NEVER)
    public void neverPreload(final Actor actor, final InjectedValueAccess context) {
    }
    
    @Binding
    public UUID playerUUID(final Actor actor, final String argument) {
        if (argument.equals("me")) {
            return actor.getUniqueId();
        }
        if (argument.equals("*")) {
            return Identifiable.EVERYONE;
        }
        if (argument.equalsIgnoreCase("console") || argument.equalsIgnoreCase("server")) {
            return Identifiable.CONSOLE;
        }
        UUID uuid;
        if (argument.length() > 16) {
            uuid = UUID.fromString(argument);
        }
        else {
            uuid = Fawe.platform().getUUID(argument);
        }
        if (uuid == null) {
            throw new InputParseException(Caption.of("fawe.error.player.not.found", TextComponent.of(argument)));
        }
        return uuid;
    }
    
    @Binding
    public ProvideBindings.ImageUri getImage(final String argument) {
        return new ProvideBindings.ImageUri(ImageUtil.getImageURI(argument));
    }
    
    @Binding
    public BlockType blockType(final Actor actor, final String argument) {
        return this.blockState(actor, argument).getBlockType();
    }
    
    @Binding
    public BlockStateHolder blockStateHolder(final Actor actor, final String argument) {
        return this.blockState(actor, argument);
    }
    
    @Binding
    public BlockState blockState(final Actor actor, final String argument) {
        return this.baseBlock(actor, argument).toBlockState();
    }
    
    @Binding
    public BaseBlock baseBlock(final Actor actor, final String argument) {
        final ParserContext parserContext = new ParserContext();
        parserContext.setActor(actor);
        if (actor instanceof final Entity entity) {
            final Extent extent = entity.getExtent();
            if (extent instanceof final World world) {
                parserContext.setWorld(world);
            }
        }
        parserContext.setSession(this.getWorldEdit().getSessionManager().get(actor));
        try {
            return this.getWorldEdit().getBlockFactory().parseFromInput(argument, parserContext);
        }
        catch (final NoMatchException e) {
            throw new InputParseException(TextComponent.of(e.getMessage()));
        }
    }
}
