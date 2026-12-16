// 
// Decompiled by Procyon v0.6.0
// 

package javax.xml.stream;

public class FactoryConfigurationError extends Error
{
    private static final long serialVersionUID = -2994412584589975744L;
    private Exception nested;
    
    public FactoryConfigurationError() {
    }
    
    public FactoryConfigurationError(final Exception nested) {
        this.nested = nested;
    }
    
    public FactoryConfigurationError(final Exception nested, final String message) {
        super(message);
        this.nested = nested;
    }
    
    public FactoryConfigurationError(final String message) {
        super(message);
    }
    
    public FactoryConfigurationError(final String message, final Exception nested) {
        super(message);
        this.nested = nested;
    }
    
    public Exception getException() {
        return this.nested;
    }
    
    public String getMessage() {
        String s = super.getMessage();
        if (s != null) {
            return s;
        }
        if (this.nested != null) {
            s = this.nested.getMessage();
            if (s == null) {
                s = this.nested.getClass().toString();
            }
        }
        return s;
    }
}
