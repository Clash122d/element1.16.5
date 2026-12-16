// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public interface Cache extends ru.elementcraft.commons.__libraries__.jakarta.persistence.Cache
{
    SessionFactory getSessionFactory();
    
    boolean containsEntity(final Class<?> p0, final Object p1);
    
    boolean containsEntity(final String p0, final Object p1);
    
    void evictEntityData(final Class<?> p0, final Object p1);
    
    void evictEntityData(final String p0, final Object p1);
    
    void evictEntityData(final Class<?> p0);
    
    void evictEntityData(final String p0);
    
    void evictEntityData();
    
    void evictNaturalIdData(final Class<?> p0);
    
    void evictNaturalIdData(final String p0);
    
    void evictNaturalIdData();
    
    boolean containsCollection(final String p0, final Object p1);
    
    void evictCollectionData(final String p0, final Object p1);
    
    void evictCollectionData(final String p0);
    
    void evictCollectionData();
    
    boolean containsQuery(final String p0);
    
    void evictDefaultQueryRegion();
    
    void evictQueryRegion(final String p0);
    
    void evictQueryRegions();
    
    void evictRegion(final String p0);
    
    default void evictAll() {
        this.evictEntityData();
    }
    
    default void evictAllRegions() {
        this.evictEntityData();
        this.evictNaturalIdData();
        this.evictCollectionData();
        this.evictDefaultQueryRegion();
        this.evictQueryRegions();
    }
}
