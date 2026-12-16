// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.warphandler;

import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.registry.TagTarget;
import com.sekwah.advancedportals.shadowed.javax.annotation.Nullable;

public interface Tag
{
    TagType[] getTagTypes();
    
    String getName();
    
    @Nullable
    String[] getAliases();
    
    String description();
    
    public enum TagType
    {
        PORTAL, 
        DESTINATION;
    }
    
    public enum Priority
    {
        HIGHEST, 
        HIGH, 
        NORMAL, 
        LOW, 
        LOWEST;
    }
    
    public interface Split extends Tag
    {
        @Nullable
        default String splitString() {
            return ",";
        }
    }
    
    public interface TagStatus extends Tag
    {
        boolean tagAdded(final TagTarget p0, final PlayerContainer p1, final int p2, final String p3);
        
        boolean tagRemoved(final TagTarget p0, final PlayerContainer p1, final int p2, final String p3);
    }
    
    public interface Activation extends Tag
    {
        boolean preActivated(final TagTarget p0, final PlayerContainer p1, final ActivationData p2, final String[] p3);
        
        void postActivated(final TagTarget p0, final PlayerContainer p1, final ActivationData p2, final String[] p3);
        
        boolean activated(final TagTarget p0, final PlayerContainer p1, final ActivationData p2, final String[] p3);
    }
    
    public interface Creation extends Tag
    {
        boolean created(final TagTarget p0, final PlayerContainer p1, final String[] p2);
        
        void destroyed(final TagTarget p0, final PlayerContainer p1, final String[] p2);
    }
    
    public interface AutoComplete extends Tag
    {
        @Nullable
        List<String> autoComplete(final String p0);
    }
    
    public interface DenyBehavior
    {
        Behaviour getDenyBehavior();
        
        public enum Behaviour
        {
            SILENT, 
            KNOCKBACK;
        }
    }
    
    public interface OrderPriority
    {
        Priority getPriority();
    }
}
