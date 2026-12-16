// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

public enum Capability permits Capability$1, Capability$2, Capability$3
{
    GAME_HOOKS {
        @Override
        void initialize(final PlatformManager platformManager, final Platform platform) {
            platform.setGameHooksEnabled(true);
        }
        
        @Override
        void uninitialize(final PlatformManager platformManager, final Platform platform) {
            platform.setGameHooksEnabled(false);
        }
    }, 
    CONFIGURATION, 
    USER_COMMANDS {
        @Override
        void initialize(final PlatformManager platformManager, final Platform platform) {
            platformManager.getPlatformCommandManager().registerCommandsWith(platform);
        }
        
        @Override
        void uninitialize(final PlatformManager platformManager, final Platform platform) {
            platformManager.getPlatformCommandManager().removeCommands();
        }
    }, 
    PERMISSIONS, 
    WORLDEDIT_CUI, 
    WORLD_EDITING {
    };
    
    void initialize(final PlatformManager platformManager, final Platform platform) {
    }
    
    void uninitialize(final PlatformManager platformManager, final Platform platform) {
    }
    
    void ready(final PlatformManager platformManager, final Platform platform) {
    }
    
    void unready(final PlatformManager platformManager, final Platform platform) {
    }
}
