// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import java.util.Objects;
import java.util.function.Supplier;
import java.io.IOException;

public class ConfigurateException extends IOException
{
    private static final long serialVersionUID = 1635526451813128733L;
    private Supplier<NodePath> path;
    
    public static ConfigurateException wrap(final ConfigurationNode source, final IOException ex) {
        if (ex instanceof ConfigurateException) {
            return (ConfigurateException)ex;
        }
        return new ConfigurateException(source, ex);
    }
    
    public ConfigurateException() {
    }
    
    public ConfigurateException(final String message) {
        super(message);
    }
    
    public ConfigurateException(final Throwable cause) {
        super(cause);
    }
    
    public ConfigurateException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public ConfigurateException(final ConfigurationNode pos, final String message) {
        super(message);
        Objects.requireNonNull(pos);
        this.path = pos::path;
    }
    
    public ConfigurateException(final ConfigurationNode pos, final Throwable cause) {
        super(cause);
        Objects.requireNonNull(pos);
        this.path = pos::path;
    }
    
    public ConfigurateException(final ConfigurationNode pos, final String message, final Throwable cause) {
        super(message, cause);
        Objects.requireNonNull(pos);
        this.path = pos::path;
    }
    
    public ConfigurateException(final NodePath path, final String message, final Throwable cause) {
        super(message, cause);
        this.path = (() -> path);
    }
    
    public NodePath path() {
        final Supplier<NodePath> path = this.path;
        return (path == null) ? NodePath.path() : path.get();
    }
    
    public void initPath(final Supplier<NodePath> path) {
        if (this.path == null) {
            this.path = path;
        }
    }
    
    public String rawMessage() {
        return super.getMessage();
    }
    
    @Override
    public String getMessage() {
        return this.path().toString() + ": " + super.getMessage();
    }
}
