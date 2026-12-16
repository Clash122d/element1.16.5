// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.dynamic;

import com.comphenix.net.bytebuddy.description.method.MethodDescription;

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
