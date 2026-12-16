// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.HintsCollector;
import java.util.Set;

@Deprecated(since = "6.0")
public final class QueryHints
{
    public static final String JAKARTA_SPEC_HINT_TIMEOUT = "ru.elementcraft.commons.__libraries__.jakarta.persistence.query.timeout";
    public static final String HINT_COMMENT = "ru.elementcraft.commons.__libraries__.org.hibernate.comment";
    public static final String HINT_FETCH_SIZE = "ru.elementcraft.commons.__libraries__.org.hibernate.fetchSize";
    public static final String HINT_CACHEABLE = "ru.elementcraft.commons.__libraries__.org.hibernate.cacheable";
    public static final String HINT_CACHE_REGION = "ru.elementcraft.commons.__libraries__.org.hibernate.cacheRegion";
    public static final String HINT_CACHE_MODE = "ru.elementcraft.commons.__libraries__.org.hibernate.cacheMode";
    public static final String HINT_READONLY = "ru.elementcraft.commons.__libraries__.org.hibernate.readOnly";
    public static final String HINT_FLUSH_MODE = "ru.elementcraft.commons.__libraries__.org.hibernate.flushMode";
    public static final String HINT_NATIVE_LOCKMODE = "ru.elementcraft.commons.__libraries__.org.hibernate.lockMode";
    public static final String JAKARTA_HINT_FETCH_GRAPH = "ru.elementcraft.commons.__libraries__.jakarta.persistence.fetchgraph";
    public static final String JAKARTA_HINT_FETCHGRAPH = "ru.elementcraft.commons.__libraries__.jakarta.persistence.fetchgraph";
    public static final String JAKARTA_HINT_LOAD_GRAPH = "ru.elementcraft.commons.__libraries__.jakarta.persistence.loadgraph";
    public static final String JAKARTA_HINT_LOADGRAPH = "ru.elementcraft.commons.__libraries__.jakarta.persistence.loadgraph";
    public static final String HINT_FOLLOW_ON_LOCKING = "hibernate.query.followOnLocking";
    public static final String HINT_NATIVE_SPACES = "ru.elementcraft.commons.__libraries__.org.hibernate.query.native.spaces";
    public static final String HINT_FETCHGRAPH = "javax.persistence.fetchgraph";
    public static final String HINT_LOADGRAPH = "javax.persistence.loadgraph";
    public static final String HINT_TIMEOUT = "ru.elementcraft.commons.__libraries__.org.hibernate.timeout";
    public static final String SPEC_HINT_TIMEOUT = "javax.persistence.query.timeout";
    
    public static Set<String> getDefinedHints() {
        return HintsCollector.getDefinedHints();
    }
    
    private QueryHints() {
    }
}
