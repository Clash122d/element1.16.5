// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.net.UnknownHostException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.io.File;

public final class SystemInfo
{
    private static HostInfoLazy hostInfoLazy;
    private final String JAVA_VM_NAME;
    private final String JAVA_VM_VERSION;
    private final String JAVA_VM_VENDOR;
    private final String JAVA_VM_INFO;
    private final String JAVA_VM_SPECIFICATION_NAME;
    private final String JAVA_VM_SPECIFICATION_VERSION;
    private final String JAVA_VM_SPECIFICATION_VENDOR;
    private final String JAVA_VERSION;
    private final int JAVA_VERSION_NUMBER;
    private final String JAVA_VENDOR;
    private final String JAVA_VENDOR_URL;
    private final String JAVA_SPECIFICATION_VERSION;
    private final String JAVA_SPECIFICATION_NAME;
    private final String JAVA_SPECIFICATION_VENDOR;
    private final String[] JRE_PACKAGES;
    private final String OS_VERSION;
    private final String OS_ARCH;
    private final String OS_NAME;
    private final boolean IS_ANDROID;
    private final boolean IS_OS_AIX;
    private final boolean IS_OS_HP_UX;
    private final boolean IS_OS_IRIX;
    private final boolean IS_OS_LINUX;
    private final boolean IS_OS_MAC;
    private final boolean IS_OS_MAC_OSX;
    private final boolean IS_OS_OS2;
    private final boolean IS_OS_SOLARIS;
    private final boolean IS_OS_SUN_OS;
    private final boolean IS_OS_WINDOWS;
    private final boolean IS_OS_WINDOWS_2000;
    private final boolean IS_OS_WINDOWS_95;
    private final boolean IS_OS_WINDOWS_98;
    private final boolean IS_OS_WINDOWS_ME;
    private final boolean IS_OS_WINDOWS_NT;
    private final boolean IS_OS_WINDOWS_XP;
    private final String FILE_SEPARATOR;
    private final String LINE_SEPARATOR;
    private final String PATH_SEPARATOR;
    private final String FILE_ENCODING;
    private final Runtime runtime;
    private final String USER_NAME;
    private final String USER_HOME;
    private final String USER_DIR;
    private final String USER_LANGUAGE;
    private final String USER_COUNTRY;
    private final String JAVA_IO_TMPDIR;
    private final String JAVA_HOME;
    private final String[] SYSTEM_CLASS_PATH;
    
    public SystemInfo() {
        this.JAVA_VM_NAME = SystemUtil.get("java.vm.name");
        this.JAVA_VM_VERSION = SystemUtil.get("java.vm.version");
        this.JAVA_VM_VENDOR = SystemUtil.get("java.vm.vendor");
        this.JAVA_VM_INFO = SystemUtil.get("java.vm.info");
        this.JAVA_VM_SPECIFICATION_NAME = SystemUtil.get("java.vm.specification.name");
        this.JAVA_VM_SPECIFICATION_VERSION = SystemUtil.get("java.vm.specification.version");
        this.JAVA_VM_SPECIFICATION_VENDOR = SystemUtil.get("java.vm.specification.vendor");
        this.JAVA_VERSION = SystemUtil.get("java.version");
        this.JAVA_VERSION_NUMBER = this.detectJavaVersionNumber();
        this.JAVA_VENDOR = SystemUtil.get("java.vendor");
        this.JAVA_VENDOR_URL = SystemUtil.get("java.vendor.url");
        this.JAVA_SPECIFICATION_VERSION = SystemUtil.get("java.specification.version");
        this.JAVA_SPECIFICATION_NAME = SystemUtil.get("java.specification.name");
        this.JAVA_SPECIFICATION_VENDOR = SystemUtil.get("java.specification.vendor");
        this.JRE_PACKAGES = this.buildJrePackages(this.JAVA_VERSION_NUMBER);
        this.OS_VERSION = SystemUtil.get("os.version");
        this.OS_ARCH = SystemUtil.get("os.arch");
        this.OS_NAME = SystemUtil.get("os.name");
        this.IS_ANDROID = isAndroid0();
        this.IS_OS_AIX = this.matchOS("AIX");
        this.IS_OS_HP_UX = this.matchOS("HP-UX");
        this.IS_OS_IRIX = this.matchOS("Irix");
        this.IS_OS_LINUX = (this.matchOS("Linux") || this.matchOS("LINUX"));
        this.IS_OS_MAC = this.matchOS("Mac");
        this.IS_OS_MAC_OSX = this.matchOS("Mac OS X");
        this.IS_OS_OS2 = this.matchOS("OS/2");
        this.IS_OS_SOLARIS = this.matchOS("Solaris");
        this.IS_OS_SUN_OS = this.matchOS("SunOS");
        this.IS_OS_WINDOWS = this.matchOS("Windows");
        this.IS_OS_WINDOWS_2000 = this.matchOS("Windows", "5.0");
        this.IS_OS_WINDOWS_95 = this.matchOS("Windows 9", "4.0");
        this.IS_OS_WINDOWS_98 = this.matchOS("Windows 9", "4.1");
        this.IS_OS_WINDOWS_ME = this.matchOS("Windows", "4.9");
        this.IS_OS_WINDOWS_NT = this.matchOS("Windows NT");
        this.IS_OS_WINDOWS_XP = this.matchOS("Windows", "5.1");
        this.FILE_SEPARATOR = SystemUtil.get("file.separator");
        this.LINE_SEPARATOR = SystemUtil.get("line.separator");
        this.PATH_SEPARATOR = SystemUtil.get("path.separator");
        this.FILE_ENCODING = SystemUtil.get("file.encoding");
        this.runtime = Runtime.getRuntime();
        this.USER_NAME = SystemUtil.get("user.name");
        this.USER_HOME = this.nosep(SystemUtil.get("user.home"));
        this.USER_DIR = this.nosep(SystemUtil.get("user.dir"));
        this.USER_LANGUAGE = SystemUtil.get("user.language");
        this.USER_COUNTRY = ((SystemUtil.get("user.country") == null) ? SystemUtil.get("user.region") : SystemUtil.get("user.country"));
        this.JAVA_IO_TMPDIR = SystemUtil.get("java.io.tmpdir");
        this.JAVA_HOME = this.nosep(SystemUtil.get("java.home"));
        this.SYSTEM_CLASS_PATH = StringUtil.splitc(SystemUtil.get("java.class.path"), File.pathSeparator);
    }
    
    public final String getHostName() {
        if (SystemInfo.hostInfoLazy == null) {
            SystemInfo.hostInfoLazy = new HostInfoLazy();
        }
        return SystemInfo.hostInfoLazy.HOST_NAME;
    }
    
    public final String getHostAddress() {
        if (SystemInfo.hostInfoLazy == null) {
            SystemInfo.hostInfoLazy = new HostInfoLazy();
        }
        return SystemInfo.hostInfoLazy.HOST_ADDRESS;
    }
    
    public final String getJvmName() {
        return this.JAVA_VM_NAME;
    }
    
    public final String getJvmVersion() {
        return this.JAVA_VM_VERSION;
    }
    
    public final String getJvmVendor() {
        return this.JAVA_VM_VENDOR;
    }
    
    public final String getJvmInfo() {
        return this.JAVA_VM_INFO;
    }
    
    public final String getJvmSpecificationName() {
        return this.JAVA_VM_SPECIFICATION_NAME;
    }
    
    public final String getJvmSpecificationVersion() {
        return this.JAVA_VM_SPECIFICATION_VERSION;
    }
    
    public final String getJvmSpecificationVendor() {
        return this.JAVA_VM_SPECIFICATION_VENDOR;
    }
    
    public String getJavaVersion() {
        return this.JAVA_VERSION;
    }
    
    public int getJavaVersionNumber() {
        return this.JAVA_VERSION_NUMBER;
    }
    
    public String getJavaVendor() {
        return this.JAVA_VENDOR;
    }
    
    public String getJavaVendorURL() {
        return this.JAVA_VENDOR_URL;
    }
    
    public String getJavaSpecificationVersion() {
        return this.JAVA_SPECIFICATION_VERSION;
    }
    
    public final String getJavaSpecificationName() {
        return this.JAVA_SPECIFICATION_NAME;
    }
    
    public final String getJavaSpecificationVendor() {
        return this.JAVA_SPECIFICATION_VENDOR;
    }
    
    public String[] getJrePackages() {
        return this.JRE_PACKAGES;
    }
    
    private String[] buildJrePackages(final int javaVersionNumber) {
        final ArrayList<String> packages = new ArrayList<String>();
        switch (javaVersionNumber) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9: {
                packages.add("com.sun.org.apache");
            }
            case 4: {
                if (javaVersionNumber == 4) {
                    packages.add("org.apache.crimson");
                    packages.add("org.apache.xalan");
                    packages.add("org.apache.xml");
                    packages.add("org.apache.xpath");
                }
                packages.add("org.ietf.jgss");
                packages.add("org.w3c.dom");
                packages.add("org.xml.sax");
            }
            case 3: {
                packages.add("org.omg");
                packages.add("com.sun.corba");
                packages.add("com.sun.jndi");
                packages.add("com.sun.media");
                packages.add("com.sun.naming");
                packages.add("com.sun.org.omg");
                packages.add("com.sun.rmi");
                packages.add("sunw.io");
                packages.add("sunw.util");
            }
            case 2: {
                packages.add("com.sun.java");
                packages.add("com.sun.image");
                break;
            }
        }
        packages.add("sun");
        packages.add("java");
        packages.add("javax");
        return packages.toArray(new String[0]);
    }
    
    private int detectJavaVersionNumber() {
        String javaVersion = this.JAVA_VERSION;
        final int lastDashNdx = javaVersion.lastIndexOf(45);
        if (lastDashNdx != -1) {
            javaVersion = javaVersion.substring(0, lastDashNdx);
        }
        if (javaVersion.startsWith("1.")) {
            final int index = javaVersion.indexOf(46, 2);
            return Integer.parseInt(javaVersion.substring(2, index));
        }
        final int index = javaVersion.indexOf(46);
        return Integer.parseInt((index == -1) ? javaVersion : javaVersion.substring(0, index));
    }
    
    public boolean isAtLeastJavaVersion(final int version) {
        return this.JAVA_VERSION_NUMBER >= version;
    }
    
    public boolean isJavaVersion(final int version) {
        return this.JAVA_VERSION_NUMBER == version;
    }
    
    public final String getOsArchitecture() {
        return this.OS_ARCH;
    }
    
    public final String getOsName() {
        return this.OS_NAME;
    }
    
    public final String getOsVersion() {
        return this.OS_VERSION;
    }
    
    public boolean isAndroid() {
        return this.IS_ANDROID;
    }
    
    private static boolean isAndroid0() {
        try {
            Class.forName("android.app.Application", false, ClassLoaderUtil.getSystemClassLoader());
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public final boolean isAix() {
        return this.IS_OS_AIX;
    }
    
    public final boolean isHpUx() {
        return this.IS_OS_HP_UX;
    }
    
    public final boolean isIrix() {
        return this.IS_OS_IRIX;
    }
    
    public final boolean isLinux() {
        return this.IS_OS_LINUX;
    }
    
    public final boolean isMac() {
        return this.IS_OS_MAC;
    }
    
    public final boolean isMacOsX() {
        return this.IS_OS_MAC_OSX;
    }
    
    public final boolean isOs2() {
        return this.IS_OS_OS2;
    }
    
    public final boolean isSolaris() {
        return this.IS_OS_SOLARIS;
    }
    
    public final boolean isSunOS() {
        return this.IS_OS_SUN_OS;
    }
    
    public final boolean isWindows() {
        return this.IS_OS_WINDOWS;
    }
    
    public final boolean isWindows2000() {
        return this.IS_OS_WINDOWS_2000;
    }
    
    public final boolean isWindows95() {
        return this.IS_OS_WINDOWS_95;
    }
    
    public final boolean isWindows98() {
        return this.IS_OS_WINDOWS_98;
    }
    
    public final boolean isWindowsME() {
        return this.IS_OS_WINDOWS_ME;
    }
    
    public final boolean isWindowsNT() {
        return this.IS_OS_WINDOWS_NT;
    }
    
    public final boolean isWindowsXP() {
        return this.IS_OS_WINDOWS_XP;
    }
    
    public final String getFileSeparator() {
        return this.FILE_SEPARATOR;
    }
    
    public final String getLineSeparator() {
        return this.LINE_SEPARATOR;
    }
    
    public final String getPathSeparator() {
        return this.PATH_SEPARATOR;
    }
    
    public final String getFileEncoding() {
        return this.FILE_ENCODING;
    }
    
    private boolean matchOS(final String osNamePrefix) {
        return this.OS_NAME != null && this.OS_NAME.startsWith(osNamePrefix);
    }
    
    private boolean matchOS(final String osNamePrefix, final String osVersionPrefix) {
        return this.OS_NAME != null && this.OS_VERSION != null && this.OS_NAME.startsWith(osNamePrefix) && this.OS_VERSION.startsWith(osVersionPrefix);
    }
    
    public final long getMaxMemory() {
        return this.runtime.maxMemory();
    }
    
    public final long getTotalMemory() {
        return this.runtime.totalMemory();
    }
    
    public final long getFreeMemory() {
        return this.runtime.freeMemory();
    }
    
    public final long getAvailableMemory() {
        return this.runtime.maxMemory() - this.runtime.totalMemory() + this.runtime.freeMemory();
    }
    
    public final long getUsedMemory() {
        return this.runtime.totalMemory() - this.runtime.freeMemory();
    }
    
    public final long getCPUs() {
        return this.runtime.availableProcessors();
    }
    
    public final String getUserName() {
        return this.USER_NAME;
    }
    
    public final String getHomeDir() {
        return this.USER_HOME;
    }
    
    public final String getWorkingDir() {
        return this.USER_DIR;
    }
    
    public final String getTempDir() {
        return this.JAVA_IO_TMPDIR;
    }
    
    public final String getUserLanguage() {
        return this.USER_LANGUAGE;
    }
    
    public final String getUserCountry() {
        return this.USER_COUNTRY;
    }
    
    public String getJavaHomeDir() {
        return this.JAVA_HOME;
    }
    
    public String[] getSystemClasspath() {
        return this.SYSTEM_CLASS_PATH;
    }
    
    protected String nosep(final String in) {
        if (in.endsWith(File.separator)) {
            return in.substring(0, in.length() - 1);
        }
        return in;
    }
    
    private static class HostInfoLazy
    {
        private final String HOST_NAME;
        private final String HOST_ADDRESS;
        
        public HostInfoLazy() {
            String hostName;
            String hostAddress;
            try {
                final InetAddress localhost = InetAddress.getLocalHost();
                hostName = localhost.getHostName();
                hostAddress = localhost.getHostAddress();
            }
            catch (final UnknownHostException uhex) {
                hostName = "localhost";
                hostAddress = "127.0.0.1";
            }
            this.HOST_NAME = hostName;
            this.HOST_ADDRESS = hostAddress;
        }
    }
}
