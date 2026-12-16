// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.loader;

import java.util.Arrays;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurateException;

public class ParsingException extends ConfigurateException
{
    public static final int UNKNOWN_POS = -1;
    private static final char POSITION_MARKER = '^';
    private static final long serialVersionUID = 8379206111053602577L;
    private final int line;
    private final int column;
    private final String context;
    
    public static ParsingException wrap(final ConfigurationNode source, final IOException ex) {
        if (ex instanceof ParsingException) {
            return (ParsingException)ex;
        }
        return new ParsingException(source, -1, -1, null, null, ex);
    }
    
    public ParsingException(final ConfigurationNode position, final int line, final int column, final String context, final String message) {
        this(position, line, column, context, message, null);
    }
    
    public ParsingException(final int line, final int column, final String context, final String message, final Throwable cause) {
        super(message, cause);
        this.line = line;
        this.column = column;
        this.context = context;
    }
    
    public ParsingException(final ConfigurationNode position, final int line, final int column, final String context, final String message, final Throwable cause) {
        super(position, message, cause);
        this.line = line;
        this.column = column;
        this.context = context;
    }
    
    public int line() {
        return this.line;
    }
    
    public int column() {
        return this.column;
    }
    
    public String context() {
        return this.context;
    }
    
    @Override
    public String getMessage() {
        if (this.line == -1 || this.column == -1) {
            return super.getMessage();
        }
        final String rawMessage = this.rawMessage();
        final StringBuilder message = new StringBuilder((rawMessage == null) ? 0 : (rawMessage.length() + 20));
        message.append(this.path()).append("@(line ").append(this.line).append(", col ").append(this.column).append("): ").append(rawMessage);
        if (this.context != null) {
            message.append(System.lineSeparator()).append(this.context);
            if (this.column >= 0 && this.column < this.context.length()) {
                message.append(System.lineSeparator());
                if (this.column > 0) {
                    final char[] spaces = new char[this.column - 1];
                    Arrays.fill(spaces, ' ');
                    message.append(spaces);
                }
                message.append('^');
            }
        }
        return message.toString();
    }
}
