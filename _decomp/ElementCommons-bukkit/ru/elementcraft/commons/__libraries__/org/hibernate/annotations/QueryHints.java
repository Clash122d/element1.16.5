// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

@Deprecated(since = "6.0")
public final class QueryHints
{
    public static final String READ_ONLY = "ru.elementcraft.commons.__libraries__.org.hibernate.readOnly";
    public static final String CACHEABLE = "ru.elementcraft.commons.__libraries__.org.hibernate.cacheable";
    public static final String CACHE_MODE = "ru.elementcraft.commons.__libraries__.org.hibernate.cacheMode";
    public static final String CACHE_REGION = "ru.elementcraft.commons.__libraries__.org.hibernate.cacheRegion";
    public static final String COMMENT = "ru.elementcraft.commons.__libraries__.org.hibernate.comment";
    public static final String FETCH_SIZE = "ru.elementcraft.commons.__libraries__.org.hibernate.fetchSize";
    public static final String FLUSH_MODE = "ru.elementcraft.commons.__libraries__.org.hibernate.flushMode";
    public static final String TIMEOUT_HIBERNATE = "ru.elementcraft.commons.__libraries__.org.hibernate.timeout";
    public static final String TIMEOUT_JAKARTA_JPA = "ru.elementcraft.commons.__libraries__.jakarta.persistence.query.timeout";
    public static final String NATIVE_LOCKMODE = "ru.elementcraft.commons.__libraries__.org.hibernate.lockMode";
    public static final String FOLLOW_ON_LOCKING = "hibernate.query.followOnLocking";
    public static final String NATIVE_SPACES = "ru.elementcraft.commons.__libraries__.org.hibernate.query.native.spaces";
    @Deprecated
    public static final String CALLABLE_FUNCTION = "ru.elementcraft.commons.__libraries__.org.hibernate.callableFunction";
    public static final String TIMEOUT_JPA = "javax.persistence.query.timeout";
    
    private QueryHints() {
    }
}
