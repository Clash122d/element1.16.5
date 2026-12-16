// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.executor;

import ru.cwcode.cwutils.text.SpacesHider;
import ru.cwcode.cwutils.collections.EnumUtils;
import java.util.Optional;
import ru.cwcode.commands.Argument;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.commands.ArgumentSet;
import ru.cwcode.commands.Command;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.ArgumentParser;

public abstract class AbstractExecutor
{
    protected ArgumentParser parser;
    protected Sender sender;
    protected Command command;
    
    public AbstractExecutor() {
        this.command = null;
    }
    
    public void prepare(Sender sender, final String[] args, final ArgumentSet argumentSet, Command command) {
        this.parser = new ArgumentParser(args, argumentSet);
        this.sender = sender;
        this.command = command;
        try {
            if (sender.isPlayer()) {
                this.executeForPlayer();
            }
            else {
                this.executeForNonPlayer();
            }
        }
        catch (final Exception exception) {
            this.handleError(exception);
        }
        finally {
            this.parser = null;
            sender = null;
            command = null;
        }
    }
    
    public abstract void executeForPlayer();
    
    public void executeForNonPlayer() {
        this.executeForPlayer();
    }
    
    public abstract void handleError(final Exception p0);
    
    protected abstract Audience sender();
    
    public Argument arg(final String tag) {
        return this.parser.get(tag);
    }
    
    protected final Optional<Argument> argO(final int index) {
        if (this.isPresent(index)) {
            return Optional.of(this.arg(index));
        }
        return Optional.empty();
    }
    
    protected final Argument arg(final int index) {
        return this.parser.get(index);
    }
    
    public boolean isPresent(final int index) {
        return this.argumentsAmount() > index;
    }
    
    protected final int argumentsAmount() {
        return this.parser.args.length;
    }
    
    protected double argD(final int index) {
        return this.arg(index).toDouble();
    }
    
    protected int argI(final int index) {
        return this.arg(index).toInt();
    }
    
    protected String argS(final int index) {
        return this.arg(index).toString();
    }
    
    protected boolean argB(final int index) {
        return this.arg(index).toBoolean();
    }
    
    protected <T extends Enum<?>> Optional<T> argE(final int index, final Class<? extends T> enumClass) {
        try {
            return EnumUtils.getEnumInstance(EnumUtils.getEnumValues(enumClass), this.argS(index));
        }
        catch (final IllegalAccessException | NoSuchFieldException e) {
            return Optional.empty();
        }
    }
    
    protected abstract Optional<? extends Audience> argP(final int p0);
    
    protected String argWithSpaces(final int index) {
        return SpacesHider.restore(this.arg(index).toString());
    }
    
    protected Command getCommand() {
        return this.command;
    }
}
