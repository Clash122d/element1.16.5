// 
// Decompiled by Procyon v0.6.0
// 

package javax.xml.stream;

public class XMLStreamException extends Exception
{
    private static final long serialVersionUID = 2018819321811497362L;
    protected Throwable nested;
    protected Location location;
    
    public XMLStreamException() {
    }
    
    public XMLStreamException(final String message) {
        super(message);
    }
    
    public XMLStreamException(final Throwable nested) {
        this.nested = nested;
    }
    
    public XMLStreamException(final String message, final Throwable nested) {
        super(message);
        this.nested = nested;
    }
    
    public XMLStreamException(final String message, final Location location, final Throwable nested) {
        super(message);
        this.location = location;
        this.nested = nested;
    }
    
    public XMLStreamException(final String message, final Location location) {
        super(message);
        this.location = location;
    }
    
    public Throwable getNestedException() {
        return this.nested;
    }
    
    public Location getLocation() {
        return this.location;
    }
}
