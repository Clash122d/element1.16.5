// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.List;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.input.InputParseException;
import org.enginehub.piston.converter.FailedConversion;
import org.enginehub.piston.converter.SuccessfulConversion;
import java.util.function.Supplier;
import com.fastasyncworldedit.core.extent.SupplyingExtent;
import java.util.Objects;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Locatable;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.converter.ConversionResult;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.EmptyClipboardException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.transform.BlockTransformExtent;
import java.lang.annotation.Annotation;
import com.sk89q.worldedit.internal.annotation.ClipboardMask;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.function.mask.Mask;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.function.pattern.Pattern;
import org.enginehub.piston.CommandManager;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.function.Consumer;
import com.sk89q.worldedit.internal.registry.AbstractFactory;
import java.util.function.Function;
import com.sk89q.worldedit.WorldEdit;
import org.enginehub.piston.converter.ArgumentConverter;

public class FactoryConverter<T> implements ArgumentConverter<T>
{
    private final WorldEdit worldEdit;
    private final Function<WorldEdit, AbstractFactory<T>> factoryExtractor;
    private final String description;
    @Nullable
    private final Consumer<ParserContext> contextTweaker;
    
    private FactoryConverter(final WorldEdit worldEdit, final Function<WorldEdit, AbstractFactory<T>> factoryExtractor, final String description, @Nullable final Consumer<ParserContext> contextTweaker) {
        this.worldEdit = worldEdit;
        this.factoryExtractor = factoryExtractor;
        this.description = description;
        this.contextTweaker = contextTweaker;
    }
    
    public static void register(final WorldEdit worldEdit, final CommandManager commandManager) {
        commandManager.registerConverter((Key<Object>)Key.of(Pattern.class), new FactoryConverter<Object>(worldEdit, (Function<WorldEdit, AbstractFactory<Object>>)WorldEdit::getPatternFactory, "pattern", null));
        commandManager.registerConverter((Key<Object>)Key.of(Mask.class), new FactoryConverter<Object>(worldEdit, (Function<WorldEdit, AbstractFactory<Object>>)WorldEdit::getMaskFactory, "mask", null));
        commandManager.registerConverter((Key<Object>)Key.of(BaseItem.class), new FactoryConverter<Object>(worldEdit, (Function<WorldEdit, AbstractFactory<Object>>)WorldEdit::getItemFactory, "item", null));
        commandManager.registerConverter((Key<Object>)Key.of(ResettableExtent.class), new FactoryConverter<Object>(worldEdit, (Function<WorldEdit, AbstractFactory<Object>>)WorldEdit::getTransformFactory, "transform", null));
        commandManager.registerConverter((Key<Object>)Key.of(Mask.class, ClipboardMask.class), new FactoryConverter<Object>(worldEdit, (Function<WorldEdit, AbstractFactory<Object>>)WorldEdit::getMaskFactory, "mask", context -> {
            try {
                final ClipboardHolder holder = context.getSession().getClipboard();
                final Transform transform = holder.getTransform();
                Extent target;
                if (transform.isIdentity()) {
                    target = holder.getClipboard();
                }
                else {
                    target = new BlockTransformExtent(holder.getClipboard(), transform);
                }
                context.setExtent(target);
            }
            catch (final EmptyClipboardException e) {
                throw new IllegalStateException(e);
            }
        }));
    }
    
    @Override
    public ConversionResult<T> convert(final String argument, final InjectedValueAccess context) {
        final Actor actor = context.injectedValue((Key<Actor>)Key.of((Class<T>)Actor.class)).orElseThrow(() -> new IllegalStateException("No actor"));
        final LocalSession session = WorldEdit.getInstance().getSessionManager().get(actor);
        final ParserContext parserContext = new ParserContext();
        parserContext.setActor(actor);
        if (actor instanceof final Locatable locatable) {
            final Extent extent = locatable.getExtent();
            if (extent instanceof final World world) {
                parserContext.setWorld(world);
            }
            final ParserContext parserContext2 = parserContext;
            final Locatable obj = (Locatable)actor;
            Objects.requireNonNull(obj);
            parserContext2.setExtent(new SupplyingExtent(obj::getExtent));
        }
        else if (session.hasWorldOverride()) {
            parserContext.setWorld(session.getWorldOverride());
            final ParserContext parserContext3 = parserContext;
            final LocalSession obj2 = session;
            Objects.requireNonNull(obj2);
            parserContext3.setExtent(new SupplyingExtent((Supplier<Extent>)obj2::getWorldOverride));
        }
        parserContext.setSession(session);
        parserContext.setRestricted(true);
        parserContext.setInjected(context);
        if (this.contextTweaker != null) {
            this.contextTweaker.accept(parserContext);
        }
        try {
            return (ConversionResult<T>)SuccessfulConversion.fromSingle(this.factoryExtractor.apply(this.worldEdit).parseFromInput(argument, parserContext));
        }
        catch (final InputParseException e) {
            return (ConversionResult<T>)FailedConversion.from(e);
        }
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        return this.factoryExtractor.apply(this.worldEdit).getSuggestions(input);
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return TextComponent.of("any " + this.description);
    }
}
