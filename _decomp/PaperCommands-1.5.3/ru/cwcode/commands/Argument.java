// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands;

import org.jetbrains.annotations.ApiStatus;
import ru.cwcode.cwutils.messages.MessageReturn;
import ru.cwcode.cwutils.messages.Message;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.Collection;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.event.HoverEvent;
import ru.cwcode.commands.arguments.ExactStringArg;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import ru.cwcode.commands.color.ColorGenerationStrategy;

public abstract class Argument
{
    protected String raw;
    private String tag;
    private boolean optional;
    
    protected Argument(final String raw) {
        this.tag = "";
        this.raw = raw;
    }
    
    public Argument() {
        this.tag = "";
    }
    
    @NotNull
    public TextComponent toComponent(final ColorGenerationStrategy color, final boolean canPerformedBy) {
        if (this.isOptional()) {
            return Component.text("[" + this.argumentName(), color.optional(canPerformedBy));
        }
        if (this instanceof ExactStringArg) {
            return Component.text(this.argumentName(), color.subcommand(canPerformedBy));
        }
        final TextComponent component = Component.text("<" + this.argumentName(), color.argument(canPerformedBy));
        if (this.hint().isEmpty()) {
            return component;
        }
        return (TextComponent)component.hoverEvent((HoverEventSource<?>)HoverEvent.showText(Component.text(this.hint(), color.accent(canPerformedBy))));
    }
    
    public String toReadableString() {
        if (this.isOptional()) {
            return "[" + this.argumentName();
        }
        if (this instanceof ExactStringArg) {
            return this.argumentName();
        }
        final String args = "<" + this.argumentName();
        if (this.hint().isEmpty()) {
            return args;
        }
        return args;
    }
    
    public abstract boolean valid(final String p0);
    
    public boolean valid(final Sender sender, final String raw, final List<String> arguments) {
        return this.valid(raw);
    }
    
    public abstract Collection<String> completions(final Sender p0);
    
    public Collection<String> completions(final Sender sender, final List<String> written) {
        return this.completions(sender);
    }
    
    public Argument optional() {
        this.optional = true;
        return this;
    }
    
    public Argument optional(final String defaultValue) {
        this.optional = true;
        this.raw = defaultValue;
        return this;
    }
    
    public abstract String argumentName();
    
    public boolean notNull() {
        return this.raw != null;
    }
    
    public Integer toInt() {
        try {
            if (this.notNull()) {
                return Integer.parseInt(this.raw);
            }
        }
        catch (final Exception exception) {
            CommandsAPI.getPlatform().getLogger().warn(CommandsAPI.l10n.get("argument.cast.integer.error", this.raw, this.argumentName()));
        }
        return null;
    }
    
    public Float toFloat() {
        try {
            if (this.notNull()) {
                return Float.parseFloat(this.raw);
            }
        }
        catch (final Exception exception) {
            CommandsAPI.getPlatform().getLogger().warn(CommandsAPI.l10n.get("argument.cast.float.error", this.raw, this.argumentName()));
        }
        return null;
    }
    
    @Override
    public String toString() {
        if (this.notNull()) {
            return this.raw;
        }
        CommandsAPI.getPlatform().getLogger().warn(CommandsAPI.l10n.get("argument.cast.string.error", (this.raw != null) ? this.raw : "~null~", this.argumentName()));
        return null;
    }
    
    public Double toDouble() {
        try {
            if (this.notNull()) {
                return Double.parseDouble(this.raw);
            }
        }
        catch (final Exception exception) {
            CommandsAPI.getPlatform().getLogger().warn(CommandsAPI.l10n.get("argument.cast.double.error", this.raw, this.argumentName()));
        }
        return null;
    }
    
    public Boolean toBoolean() {
        try {
            if (this.notNull()) {
                return Boolean.parseBoolean(this.raw);
            }
        }
        catch (final Exception exception) {
            CommandsAPI.getPlatform().getLogger().warn(CommandsAPI.l10n.get("argument.cast.boolean.error", this.raw, this.argumentName()));
        }
        return null;
    }
    
    public boolean isOptional() {
        return this.optional;
    }
    
    protected String hint() {
        return "";
    }
    
    public Argument newInstance() throws MessageReturn {
        try {
            return (Argument)this.getClass().getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Exception ignored) {
            throw new MessageReturn(Message.from(CommandsAPI.l10n.get("argument.newInstance.error", this.argumentName())));
        }
    }
    
    public Argument tag(final String tag) {
        this.tag = tag;
        return this;
    }
    
    public String getTag() {
        return this.tag.isEmpty() ? this.argumentName() : this.tag;
    }
    
    public Component invalidMessage(final Command command, final Sender sender, final String written) {
        final ColorGenerationStrategy colorScheme = command.getColorScheme();
        return Component.text(written, colorScheme.accent(true)).append(Component.text(" " + CommandsAPI.l10n.get("argument.invalid.error", new Object[0]), colorScheme.main())).append(Component.text(this.argumentName(), colorScheme.accent(true)));
    }
    
    @ApiStatus.OverrideOnly
    public Object map() {
        return this.raw;
    }
}
