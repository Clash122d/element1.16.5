// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd;

import java.security.Security;

public class Jodd
{
    public static final String JODD = "\n          __          __    __\n         / /___  ____/ /___/ /\n    __  / / __ \\/ __  / __  / \n   / /_/ / /_/ / /_/ / /_/ /  \n   \\____/\\____/\\__,_/\\__,_/   \n";
    
    static {
        Security.setProperty("crypto.policy", "unlimited");
    }
}
