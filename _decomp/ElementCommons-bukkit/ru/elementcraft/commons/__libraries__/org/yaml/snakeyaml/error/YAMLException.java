// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error;

public class YAMLException extends RuntimeException
{
    private static final long serialVersionUID = -4738336175050337570L;
    
    public YAMLException(final String message) {
        super(message);
    }
    
    public YAMLException(final Throwable cause) {
        super(cause);
    }
    
    public YAMLException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
