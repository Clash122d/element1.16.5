// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.api.player;

import eu.nononitas.plhidepro.api.group.GroupMode;
import eu.nononitas.plhidepro.api.group.Group;

public interface PlHidePlayer
{
     <P> P getHandle();
    
    Group getGroup();
    
    void updateGroup();
    
    GroupMode getGroupModeCommands();
    
    GroupMode getGroupModeTabcomplete();
    
    boolean unblockPluginNamedCommandsExecution();
    
    boolean unblockPluginNamedCommandsTabcomplete();
}
