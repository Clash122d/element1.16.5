// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.serverlib;

import java.util.ArrayList;
import java.util.Iterator;
import com.fastasyncworldedit.serverlib.util.JavaVersionCheck;
import com.fastasyncworldedit.serverlib.hybrids.Forge;
import com.fastasyncworldedit.serverlib.hybrids.Fabric;
import com.fastasyncworldedit.serverlib.forks.Sugarcane;
import com.fastasyncworldedit.serverlib.forks.Yatopia;
import com.fastasyncworldedit.serverlib.forks.KibblePatcher;
import com.fastasyncworldedit.serverlib.forks.Akarin;
import java.util.Collection;

public final class ServerLib
{
    private final Collection<Check> checks;
    
    private ServerLib(final Collection<Check> checks) {
        this.checks = checks;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static void checkUnsafeForks() {
        final ServerLib serverLib = builder().withCheck(new Akarin()).withCheck(new KibblePatcher()).withCheck(new Yatopia()).withCheck(new Sugarcane()).withCheck(new Fabric()).withCheck(new Forge()).build();
        serverLib.runChecks();
    }
    
    @Deprecated
    public static void checkJavaLTS() {
        JavaVersionCheck.checkJavaSixteen();
    }
    
    public static void isJavaSixteen() {
        JavaVersionCheck.checkJavaSixteen();
    }
    
    @Deprecated
    public static void checkJavaMinor() {
        JavaVersionCheck.checkJavaFifteen();
    }
    
    public static void isJavaFifteen() {
        JavaVersionCheck.checkJavaFifteen();
    }
    
    public void runChecks() {
        for (final Check check : this.checks) {
            if (check.shouldFlag()) {
                check.printExplanation();
            }
        }
    }
    
    public static final class Builder
    {
        private final Collection<Check> checks;
        
        private Builder(final Collection<Check> checks) {
            (this.checks = new ArrayList<Check>()).addAll(checks);
        }
        
        private Builder() {
            this.checks = new ArrayList<Check>();
        }
        
        public Builder withCheck(final Check check) {
            final Collection<Check> checks = new ArrayList<Check>(this.checks);
            checks.add(check);
            return new Builder(checks);
        }
        
        public ServerLib build() {
            return new ServerLib(this.checks, null);
        }
    }
}
