// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;

@Deprecated(forRemoval = true)
public class BaselineAttributeInformation
{
    private final boolean lazy;
    private final boolean insertable;
    private final boolean updateable;
    private final boolean nullable;
    private final boolean dirtyCheckable;
    private final boolean versionable;
    private final CascadeStyle cascadeStyle;
    private final FetchMode fetchMode;
    
    public BaselineAttributeInformation(final boolean lazy, final boolean insertable, final boolean updateable, final boolean nullable, final boolean dirtyCheckable, final boolean versionable, final CascadeStyle cascadeStyle, final FetchMode fetchMode) {
        this.lazy = lazy;
        this.insertable = insertable;
        this.updateable = updateable;
        this.nullable = nullable;
        this.dirtyCheckable = dirtyCheckable;
        this.versionable = versionable;
        this.cascadeStyle = cascadeStyle;
        this.fetchMode = fetchMode;
    }
    
    public boolean isLazy() {
        return this.lazy;
    }
    
    public boolean isInsertable() {
        return this.insertable;
    }
    
    public boolean isUpdateable() {
        return this.updateable;
    }
    
    public boolean isNullable() {
        return this.nullable;
    }
    
    public boolean isDirtyCheckable() {
        return this.dirtyCheckable;
    }
    
    public boolean isVersionable() {
        return this.versionable;
    }
    
    public CascadeStyle getCascadeStyle() {
        return this.cascadeStyle;
    }
    
    public FetchMode getFetchMode() {
        return this.fetchMode;
    }
    
    public static class Builder
    {
        private boolean lazy;
        private boolean insertable;
        private boolean updateable;
        private boolean nullable;
        private boolean dirtyCheckable;
        private boolean versionable;
        private CascadeStyle cascadeStyle;
        private FetchMode fetchMode;
        
        public Builder setLazy(final boolean lazy) {
            this.lazy = lazy;
            return this;
        }
        
        public Builder setInsertable(final boolean insertable) {
            this.insertable = insertable;
            return this;
        }
        
        public Builder setUpdateable(final boolean updateable) {
            this.updateable = updateable;
            return this;
        }
        
        public Builder setNullable(final boolean nullable) {
            this.nullable = nullable;
            return this;
        }
        
        public Builder setDirtyCheckable(final boolean dirtyCheckable) {
            this.dirtyCheckable = dirtyCheckable;
            return this;
        }
        
        public Builder setVersionable(final boolean versionable) {
            this.versionable = versionable;
            return this;
        }
        
        public Builder setCascadeStyle(final CascadeStyle cascadeStyle) {
            this.cascadeStyle = cascadeStyle;
            return this;
        }
        
        public Builder setFetchMode(final FetchMode fetchMode) {
            this.fetchMode = fetchMode;
            return this;
        }
        
        public BaselineAttributeInformation createInformation() {
            return new BaselineAttributeInformation(this.lazy, this.insertable, this.updateable, this.nullable, this.dirtyCheckable, this.versionable, this.cascadeStyle, this.fetchMode);
        }
    }
}
