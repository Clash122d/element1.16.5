// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CascadePoint;

public enum ForeignKeyDirection
{
    TO_PARENT {
        @Override
        public boolean cascadeNow(final CascadePoint cascadePoint) {
            return cascadePoint != CascadePoint.BEFORE_INSERT_AFTER_DELETE;
        }
    }, 
    FROM_PARENT {
        @Override
        public boolean cascadeNow(final CascadePoint cascadePoint) {
            return cascadePoint != CascadePoint.AFTER_INSERT_BEFORE_DELETE;
        }
    };
    
    public abstract boolean cascadeNow(final CascadePoint p0);
}
