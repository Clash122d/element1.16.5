// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface LoadEventListener
{
    public static final LoadType RELOAD = new LoadType("RELOAD").setAllowNulls(false).setAllowProxyCreation(false).setCheckDeleted(true).setNakedEntityReturned(false);
    public static final LoadType GET = new LoadType("GET").setAllowNulls(true).setAllowProxyCreation(false).setCheckDeleted(true).setNakedEntityReturned(false);
    public static final LoadType LOAD = new LoadType("LOAD").setAllowNulls(false).setAllowProxyCreation(true).setCheckDeleted(true).setNakedEntityReturned(false);
    public static final LoadType IMMEDIATE_LOAD = new LoadType("IMMEDIATE_LOAD").setAllowNulls(true).setAllowProxyCreation(false).setCheckDeleted(false).setNakedEntityReturned(true);
    public static final LoadType INTERNAL_LOAD_EAGER = new LoadType("INTERNAL_LOAD_EAGER").setAllowNulls(false).setAllowProxyCreation(false).setCheckDeleted(false).setNakedEntityReturned(false);
    public static final LoadType INTERNAL_LOAD_LAZY = new LoadType("INTERNAL_LOAD_LAZY").setAllowNulls(false).setAllowProxyCreation(true).setCheckDeleted(false).setNakedEntityReturned(false);
    public static final LoadType INTERNAL_LOAD_NULLABLE = new LoadType("INTERNAL_LOAD_NULLABLE").setAllowNulls(true).setAllowProxyCreation(false).setCheckDeleted(false).setNakedEntityReturned(false);
    
    void onLoad(final LoadEvent p0, final LoadType p1) throws HibernateException;
    
    public static final class LoadType
    {
        private final String name;
        private boolean nakedEntityReturned;
        private boolean allowNulls;
        private boolean checkDeleted;
        private boolean allowProxyCreation;
        
        private LoadType(final String name) {
            this.name = name;
        }
        
        public boolean isAllowNulls() {
            return this.allowNulls;
        }
        
        private LoadType setAllowNulls(final boolean allowNulls) {
            this.allowNulls = allowNulls;
            return this;
        }
        
        public boolean isNakedEntityReturned() {
            return this.nakedEntityReturned;
        }
        
        private LoadType setNakedEntityReturned(final boolean immediateLoad) {
            this.nakedEntityReturned = immediateLoad;
            return this;
        }
        
        public boolean isCheckDeleted() {
            return this.checkDeleted;
        }
        
        private LoadType setCheckDeleted(final boolean checkDeleted) {
            this.checkDeleted = checkDeleted;
            return this;
        }
        
        public boolean isAllowProxyCreation() {
            return this.allowProxyCreation;
        }
        
        private LoadType setAllowProxyCreation(final boolean allowProxyCreation) {
            this.allowProxyCreation = allowProxyCreation;
            return this;
        }
        
        public String getName() {
            return this.name;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
    }
}
