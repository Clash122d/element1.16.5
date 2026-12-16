// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.lang;

import java.util.Properties;

public final class Platform
{
    final OperatingSystem os;
    final String version;
    final Architecture architecture;
    private static final Platform INSTANCE;
    
    private Platform() {
        this(System.getProperties());
    }
    
    Platform(final Properties properties) {
        this.os = normalizeOperatingSystem(properties.getProperty("os.name"));
        this.version = properties.getProperty("os.version");
        this.architecture = normalizeArchitecture(this.os, properties.getProperty("os.arch"));
    }
    
    static OperatingSystem normalizeOperatingSystem(final String s) {
        if (s == null) {
            throw new IllegalStateException("System property \"os.name\" == null");
        }
        final String lowerCase = s.toLowerCase();
        if (lowerCase.startsWith("windows")) {
            return OperatingSystem.Windows;
        }
        if (lowerCase.startsWith("linux")) {
            return OperatingSystem.Linux;
        }
        if (lowerCase.startsWith("mac os") || lowerCase.startsWith("darwin")) {
            return OperatingSystem.MacOS;
        }
        if (lowerCase.startsWith("solaris") || lowerCase.startsWith("sunos")) {
            return OperatingSystem.Solaris;
        }
        return OperatingSystem.Unknown;
    }
    
    static Architecture normalizeArchitecture(final OperatingSystem operatingSystem, final String s) {
        if (s == null) {
            throw new IllegalStateException("System property \"os.arch\" == null");
        }
        final String lowerCase = s.toLowerCase();
        if (operatingSystem == OperatingSystem.Windows && (lowerCase.startsWith("x86") || lowerCase.startsWith("i386"))) {
            return Architecture.X86;
        }
        if (operatingSystem == OperatingSystem.Linux) {
            if (lowerCase.startsWith("x86") || lowerCase.startsWith("i386")) {
                return Architecture.I386;
            }
            if (lowerCase.startsWith("i686")) {
                return Architecture.I686;
            }
            if (lowerCase.startsWith("power") || lowerCase.startsWith("ppc")) {
                return Architecture.PPC;
            }
        }
        else if (operatingSystem == OperatingSystem.MacOS) {
            if (lowerCase.startsWith("power") || lowerCase.startsWith("ppc")) {
                return Architecture.PPC;
            }
            if (lowerCase.startsWith("x86")) {
                return Architecture.X86;
            }
            if (lowerCase.startsWith("i386")) {
                return Architecture.X86;
            }
        }
        else if (operatingSystem == OperatingSystem.Solaris) {
            if (lowerCase.startsWith("sparc")) {
                return Architecture.SPARC;
            }
            if (lowerCase.startsWith("x86")) {
                return Architecture.X86;
            }
        }
        return Architecture.Unknown;
    }
    
    public static Platform get() {
        return Platform.INSTANCE;
    }
    
    public OperatingSystem getOS() {
        return this.os;
    }
    
    public String getVersion() {
        return this.version;
    }
    
    public Architecture getArchitecture() {
        return this.architecture;
    }
    
    public static OperatingSystem os() {
        return Platform.INSTANCE.os;
    }
    
    public static String version() {
        return Platform.INSTANCE.version;
    }
    
    public static Architecture arch() {
        return Platform.INSTANCE.architecture;
    }
    
    static {
        INSTANCE = new Platform();
    }
    
    public enum Architecture
    {
        X86("x86"), 
        I386("i386"), 
        I686("i686"), 
        PPC("ppc"), 
        SPARC("sparc"), 
        Unknown(System.getProperty("os.arch"));
        
        final String name;
        
        private Architecture(final String name2) {
            this.name = name2;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
    }
    
    public enum OperatingSystem
    {
        Windows("Windows", "win"), 
        Linux("Linux", "lnx"), 
        Solaris("Solaris", "sun"), 
        MacOS("Mac OS", "osx"), 
        Unknown(System.getProperty("os.name"), (String)null);
        
        final String id;
        final String name;
        
        private OperatingSystem(final String name2, final String s) {
            this.name = name2;
            this.id = ((s != null) ? s : name2.toLowerCase());
        }
        
        public String getName() {
            return this.name;
        }
        
        public String id() {
            return this.id;
        }
        
        @Override
        public String toString() {
            return String.format("%s (%s)", this.id, this.name);
        }
    }
}
