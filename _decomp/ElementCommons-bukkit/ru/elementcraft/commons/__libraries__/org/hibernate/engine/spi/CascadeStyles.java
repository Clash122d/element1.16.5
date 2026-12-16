// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public final class CascadeStyles
{
    private static final Logger log;
    public static final CascadeStyle ALL_DELETE_ORPHAN;
    public static final CascadeStyle ALL;
    public static final CascadeStyle UPDATE;
    public static final CascadeStyle LOCK;
    public static final CascadeStyle REFRESH;
    public static final CascadeStyle EVICT;
    public static final CascadeStyle REPLICATE;
    public static final CascadeStyle MERGE;
    public static final CascadeStyle PERSIST;
    public static final CascadeStyle DELETE;
    public static final CascadeStyle DELETE_ORPHAN;
    public static final CascadeStyle NONE;
    private static final Map<String, CascadeStyle> STYLES;
    
    private CascadeStyles() {
    }
    
    private static Map<String, CascadeStyle> buildBaseCascadeStyleMap() {
        final HashMap<String, CascadeStyle> base = new HashMap<String, CascadeStyle>();
        base.put("all", CascadeStyles.ALL);
        base.put("all-delete-orphan", CascadeStyles.ALL_DELETE_ORPHAN);
        base.put("save-update", CascadeStyles.UPDATE);
        base.put("persist", CascadeStyles.PERSIST);
        base.put("merge", CascadeStyles.MERGE);
        base.put("lock", CascadeStyles.LOCK);
        base.put("refresh", CascadeStyles.REFRESH);
        base.put("replicate", CascadeStyles.REPLICATE);
        base.put("evict", CascadeStyles.EVICT);
        base.put("delete", CascadeStyles.DELETE);
        base.put("remove", CascadeStyles.DELETE);
        base.put("delete-orphan", CascadeStyles.DELETE_ORPHAN);
        base.put("none", CascadeStyles.NONE);
        return base;
    }
    
    public static CascadeStyle getCascadeStyle(final String cascade) {
        final CascadeStyle style = CascadeStyles.STYLES.get(cascade);
        if (style == null) {
            throw new MappingException("Unsupported cascade style: " + cascade);
        }
        return style;
    }
    
    public static void registerCascadeStyle(final String name, final BaseCascadeStyle cascadeStyle) {
        CascadeStyles.log.tracef("Registering external cascade style [%s : %s]", name, cascadeStyle);
        final CascadeStyle old = CascadeStyles.STYLES.put(name, cascadeStyle);
        if (old != null) {
            CascadeStyles.log.debugf("External cascade style registration [%s : %s] overrode base registration [%s]", name, cascadeStyle, old);
        }
    }
    
    static {
        log = Logger.getLogger(CascadeStyles.class);
        ALL_DELETE_ORPHAN = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action != CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public boolean hasOrphanDelete() {
                return true;
            }
            
            @Override
            public String toString() {
                return "STYLE_ALL_DELETE_ORPHAN";
            }
        };
        ALL = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action != CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public String toString() {
                return "STYLE_ALL";
            }
        };
        UPDATE = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action == CascadingActions.SAVE_UPDATE || action == CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public String toString() {
                return "STYLE_SAVE_UPDATE";
            }
        };
        LOCK = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action == CascadingActions.LOCK || action == CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public String toString() {
                return "STYLE_LOCK";
            }
        };
        REFRESH = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action == CascadingActions.REFRESH || action == CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public String toString() {
                return "STYLE_REFRESH";
            }
        };
        EVICT = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action == CascadingActions.EVICT || action == CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public String toString() {
                return "STYLE_EVICT";
            }
        };
        REPLICATE = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action == CascadingActions.REPLICATE || action == CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public String toString() {
                return "STYLE_REPLICATE";
            }
        };
        MERGE = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action == CascadingActions.MERGE || action == CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public String toString() {
                return "STYLE_MERGE";
            }
        };
        PERSIST = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action == CascadingActions.PERSIST || action == CascadingActions.PERSIST_ON_FLUSH;
            }
            
            @Override
            public String toString() {
                return "STYLE_PERSIST";
            }
        };
        DELETE = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action == CascadingActions.REMOVE || action == CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public String toString() {
                return "STYLE_DELETE";
            }
        };
        DELETE_ORPHAN = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action == CascadingActions.REMOVE || action == CascadingActions.SAVE_UPDATE || action == CascadingActions.PERSIST_ON_FLUSH || action == CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public boolean reallyDoCascade(final CascadingAction action) {
                return action == CascadingActions.REMOVE || action == CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public boolean hasOrphanDelete() {
                return true;
            }
            
            @Override
            public String toString() {
                return "STYLE_DELETE_ORPHAN";
            }
        };
        NONE = new BaseCascadeStyle() {
            @Override
            public boolean doCascade(final CascadingAction action) {
                return action == CascadingActions.CHECK_ON_FLUSH;
            }
            
            @Override
            public String toString() {
                return "STYLE_NONE";
            }
        };
        STYLES = buildBaseCascadeStyleMap();
    }
    
    public abstract static class BaseCascadeStyle implements CascadeStyle
    {
        @Override
        public boolean reallyDoCascade(final CascadingAction action) {
            return this.doCascade(action);
        }
        
        @Override
        public boolean hasOrphanDelete() {
            return false;
        }
    }
    
    public static final class MultipleCascadeStyle extends BaseCascadeStyle
    {
        private final CascadeStyle[] styles;
        
        public MultipleCascadeStyle(final CascadeStyle[] styles) {
            this.styles = styles;
        }
        
        @Override
        public boolean doCascade(final CascadingAction action) {
            if (action == CascadingActions.CHECK_ON_FLUSH) {
                return !this.reallyDoCascade(CascadingActions.PERSIST_ON_FLUSH);
            }
            for (final CascadeStyle style : this.styles) {
                if (style.doCascade(action)) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public boolean reallyDoCascade(final CascadingAction action) {
            for (final CascadeStyle style : this.styles) {
                if (style.reallyDoCascade(action)) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public boolean hasOrphanDelete() {
            for (final CascadeStyle style : this.styles) {
                if (style.hasOrphanDelete()) {
                    return true;
                }
            }
            return false;
        }
        
        @SideEffectFree
        @Override
        public String toString() {
            return ArrayHelper.toString(this.styles);
        }
    }
}
