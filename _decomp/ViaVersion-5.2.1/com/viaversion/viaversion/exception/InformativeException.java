// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.exception;

import java.util.Iterator;
import com.viaversion.viaversion.api.Via;
import java.util.ArrayList;
import java.util.List;

public class InformativeException extends RuntimeException
{
    private static final int MAX_MESSAGE_LENGTH = 5000;
    private final List<DataEntry> dataEntries;
    private boolean shouldBePrinted;
    private int sources;
    
    public InformativeException(final Throwable cause) {
        super(cause);
        this.dataEntries = new ArrayList<DataEntry>();
        this.shouldBePrinted = true;
    }
    
    public InformativeException set(final String key, final Object value) {
        this.dataEntries.add(new DataEntry(key, value));
        return this;
    }
    
    public InformativeException addSource(final Class<?> sourceClazz) {
        return this.set("Source " + this.sources++, (Object)this.getSource(sourceClazz));
    }
    
    private String getSource(final Class<?> sourceClazz) {
        return sourceClazz.isAnonymousClass() ? (sourceClazz.getName() + " (Anonymous)") : sourceClazz.getName();
    }
    
    public boolean shouldBePrinted() {
        return this.shouldBePrinted;
    }
    
    public void setShouldBePrinted(final boolean shouldBePrinted) {
        this.shouldBePrinted = shouldBePrinted;
    }
    
    @Override
    public String getMessage() {
        final StringBuilder builder = new StringBuilder("Please report this on the Via support Discord or open an issue on the relevant GitHub repository\n");
        boolean first = true;
        for (DataEntry entry : this.dataEntries) {
            if (!first) {
                builder.append(", ");
            }
            else {
                first = false;
            }
            builder.append(entry.name()).append(": ");
            String s = String.valueOf(entry.value());
            if (!Via.getManager().isDebug() && s.length() > 10 && builder.length() + s.length() > 5000) {
                s = s.substring(0, 5000 - builder.length()) + "...";
            }
            builder.append(s.replaceAll("\\s", ""));
        }
        return builder.toString();
    }
    
    @Override
    public Throwable fillInStackTrace() {
        return this;
    }
    
    record DataEntry(String name, Object value) {}
}
