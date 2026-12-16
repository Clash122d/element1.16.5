// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;

public enum GraphSemantic
{
    FETCH, 
    LOAD;
    
    public String getJakartaHintName() {
        switch (this) {
            case FETCH: {
                return "ru.elementcraft.commons.__libraries__.jakarta.persistence.fetchgraph";
            }
            case LOAD: {
                return "ru.elementcraft.commons.__libraries__.jakarta.persistence.loadgraph";
            }
            default: {
                throw new AssertionFailure("unknown GraphSemantic");
            }
        }
    }
    
    @Deprecated(since = "6.0")
    public String getJpaHintName() {
        switch (this) {
            case FETCH: {
                return "javax.persistence.fetchgraph";
            }
            case LOAD: {
                return "javax.persistence.loadgraph";
            }
            default: {
                throw new AssertionFailure("unknown GraphSemantic");
            }
        }
    }
    
    public static GraphSemantic fromHintName(final String hintName) {
        switch (hintName) {
            case "ru.elementcraft.commons.__libraries__.jakarta.persistence.fetchgraph":
            case "javax.persistence.fetchgraph": {
                return GraphSemantic.FETCH;
            }
            case "ru.elementcraft.commons.__libraries__.jakarta.persistence.loadgraph":
            case "javax.persistence.loadgraph": {
                return GraphSemantic.LOAD;
            }
            default: {
                throw new IllegalArgumentException(String.format(Locale.ROOT, "Unknown EntityGraph hint name - `%s`.  Expecting `%s` or `%s` (or `%s` and `%s`).", hintName, "ru.elementcraft.commons.__libraries__.jakarta.persistence.fetchgraph", "ru.elementcraft.commons.__libraries__.jakarta.persistence.loadgraph", "javax.persistence.fetchgraph", "javax.persistence.loadgraph"));
            }
        }
    }
    
    @Deprecated(since = "6.0")
    public static GraphSemantic fromJpaHintName(final String hintName) {
        return fromHintName(hintName);
    }
}
