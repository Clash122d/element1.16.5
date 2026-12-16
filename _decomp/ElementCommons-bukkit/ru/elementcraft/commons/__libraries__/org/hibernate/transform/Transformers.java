// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.transform;

@Deprecated
public final class Transformers
{
    public static final AliasToEntityMapResultTransformer ALIAS_TO_ENTITY_MAP;
    public static final ToListResultTransformer TO_LIST;
    
    private Transformers() {
    }
    
    public static <T> ResultTransformer<T> aliasToBean(final Class<T> target) {
        return new AliasToBeanResultTransformer<T>(target);
    }
    
    static {
        ALIAS_TO_ENTITY_MAP = AliasToEntityMapResultTransformer.INSTANCE;
        TO_LIST = ToListResultTransformer.INSTANCE;
    }
}
