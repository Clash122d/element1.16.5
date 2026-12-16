// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public final class GeneratedKeysMode
{
    public static final int NONE = 0;
    public static final int AUTO = 1;
    public static final int COLUMN_NUMBERS = 2;
    public static final int COLUMN_NAMES = 3;
    
    public static int valueOf(final Object o) {
        if (o == null || Boolean.FALSE.equals(o)) {
            return 0;
        }
        if (Boolean.TRUE.equals(o)) {
            return 1;
        }
        if (o instanceof int[]) {
            return (((int[])o).length > 0) ? 2 : 0;
        }
        if (o instanceof String[]) {
            return (((String[])o).length > 0) ? 3 : 0;
        }
        throw DbException.getInternalError();
    }
    
    private GeneratedKeysMode() {
    }
}
