// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

public interface VisibilityBridgeStrategy
{
    boolean generateVisibilityBridge(final MethodDescription p0);
    
    public enum Default implements VisibilityBridgeStrategy
    {
        ALWAYS {
            public boolean generateVisibilityBridge(final MethodDescription methodDescription) {
                return true;
            }
        }, 
        ON_NON_GENERIC_METHOD {
            public boolean generateVisibilityBridge(final MethodDescription methodDescription) {
                return !methodDescription.isGenerified();
            }
        }, 
        NEVER {
            public boolean generateVisibilityBridge(final MethodDescription methodDescription) {
                return false;
            }
        };
    }
}
