// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import java.util.Collection;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.util.SortedProperties;
import java.util.Iterator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.command.dml.SetTypes;
import ru.elementcraft.commons.__libraries__.h2.security.SHA256;
import ru.elementcraft.commons.__libraries__.h2.store.fs.encrypt.FilePathEncrypt;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.io.File;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.store.fs.rec.FilePathRec;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import java.util.Properties;
import java.util.HashSet;

public class ConnectionInfo implements Cloneable
{
    private static final HashSet<String> KNOWN_SETTINGS;
    private static final HashSet<String> IGNORED_BY_PARSER;
    private Properties prop;
    private String originalURL;
    private String url;
    private String user;
    private byte[] filePasswordHash;
    private byte[] fileEncryptionKey;
    private byte[] userPasswordHash;
    private TimeZoneProvider timeZone;
    private String name;
    private String nameNormalized;
    private boolean remote;
    private boolean ssl;
    private boolean persistent;
    private boolean unnamed;
    private NetworkConnectionInfo networkConnectionInfo;
    
    public ConnectionInfo(final String s) {
        this.prop = new Properties();
        this.name = s;
        this.url = "jdbc:h2:" + s;
        this.parseName();
    }
    
    public ConnectionInfo(String s, final Properties properties, final String value, final Object value2) {
        this.prop = new Properties();
        final String remapURL;
        s = (remapURL = remapURL(s));
        this.url = remapURL;
        this.originalURL = remapURL;
        if (!s.startsWith("jdbc:h2:")) {
            throw this.getFormatException();
        }
        if (properties != null) {
            this.readProperties(properties);
        }
        if (value != null) {
            this.prop.put("USER", value);
        }
        if (value2 != null) {
            this.prop.put("PASSWORD", value2);
        }
        this.readSettingsFromURL();
        final Object remove = this.prop.remove("TIME ZONE");
        if (remove != null) {
            this.timeZone = TimeZoneProvider.ofId(remove.toString());
        }
        this.setUserName(this.removeProperty("USER", ""));
        this.name = this.url.substring("jdbc:h2:".length());
        this.parseName();
        this.convertPasswords();
        final String removeProperty = this.removeProperty("RECOVER_TEST", null);
        if (removeProperty != null) {
            FilePathRec.register();
            try {
                Utils.callStaticMethod("ru.elementcraft.commons.__libraries__.h2.store.RecoverTester.init", removeProperty);
            }
            catch (final Exception ex) {
                throw DbException.convert(ex);
            }
            this.name = "rec:" + this.name;
        }
    }
    
    private static boolean isKnownSetting(final String o) {
        return ConnectionInfo.KNOWN_SETTINGS.contains(o);
    }
    
    public static boolean isIgnoredByParser(final String o) {
        return ConnectionInfo.IGNORED_BY_PARSER.contains(o);
    }
    
    public ConnectionInfo clone() throws CloneNotSupportedException {
        final ConnectionInfo connectionInfo = (ConnectionInfo)super.clone();
        connectionInfo.prop = (Properties)this.prop.clone();
        connectionInfo.filePasswordHash = Utils.cloneByteArray(this.filePasswordHash);
        connectionInfo.fileEncryptionKey = Utils.cloneByteArray(this.fileEncryptionKey);
        connectionInfo.userPasswordHash = Utils.cloneByteArray(this.userPasswordHash);
        return connectionInfo;
    }
    
    private void parseName() {
        if (".".equals(this.name)) {
            this.name = "mem:";
        }
        if (this.name.startsWith("tcp:")) {
            this.remote = true;
            this.name = this.name.substring("tcp:".length());
        }
        else if (this.name.startsWith("ssl:")) {
            this.remote = true;
            this.ssl = true;
            this.name = this.name.substring("ssl:".length());
        }
        else if (this.name.startsWith("mem:")) {
            this.persistent = false;
            if ("mem:".equals(this.name)) {
                this.unnamed = true;
            }
        }
        else if (this.name.startsWith("file:")) {
            this.name = this.name.substring("file:".length());
            this.persistent = true;
        }
        else {
            this.persistent = true;
        }
        if (this.persistent && !this.remote) {
            this.name = IOUtils.nameSeparatorsToNative(this.name);
        }
    }
    
    public void setBaseDir(String substring) {
        if (this.persistent) {
            final String unwrap = FileUtils.unwrap(FileUtils.toRealPath(substring));
            final boolean absolute = FileUtils.isAbsolute(this.name);
            String substring2 = null;
            if (substring.endsWith(File.separator)) {
                substring = substring.substring(0, substring.length() - 1);
            }
            String s;
            if (absolute) {
                s = this.name;
            }
            else {
                final String unwrap2 = FileUtils.unwrap(this.name);
                substring2 = this.name.substring(0, this.name.length() - unwrap2.length());
                s = substring + File.separatorChar + unwrap2;
            }
            final String unwrap3 = FileUtils.unwrap(FileUtils.toRealPath(s));
            if (unwrap3.equals(unwrap) || !unwrap3.startsWith(unwrap)) {
                throw DbException.get(90028, unwrap3 + " outside " + unwrap);
            }
            if (!unwrap.endsWith("/")) {
                if (!unwrap.endsWith("\\")) {
                    if (unwrap3.charAt(unwrap.length()) != '/') {
                        throw DbException.get(90028, unwrap3 + " outside " + unwrap);
                    }
                }
            }
            if (!absolute) {
                this.name = substring2 + substring + File.separatorChar + FileUtils.unwrap(this.name);
            }
        }
    }
    
    public boolean isRemote() {
        return this.remote;
    }
    
    public boolean isPersistent() {
        return this.persistent;
    }
    
    boolean isUnnamedInMemory() {
        return this.unnamed;
    }
    
    private void readProperties(final Properties properties) {
        final Object[] array = properties.keySet().toArray();
        SettingsBase dbSettings = null;
        for (final Object key : array) {
            final String upperEnglish = StringUtils.toUpperEnglish(key.toString());
            if (this.prop.containsKey(upperEnglish)) {
                throw DbException.get(90066, upperEnglish);
            }
            final Object value = properties.get(key);
            if (isKnownSetting(upperEnglish)) {
                this.prop.put(upperEnglish, value);
            }
            else {
                if (dbSettings == null) {
                    dbSettings = this.getDbSettings();
                }
                if (dbSettings.containsKey(upperEnglish)) {
                    this.prop.put(upperEnglish, value);
                }
            }
        }
    }
    
    private void readSettingsFromURL() {
        final DbSettings default1 = DbSettings.DEFAULT;
        final int index = this.url.indexOf(59);
        if (index >= 0) {
            final String substring = this.url.substring(index + 1);
            this.url = this.url.substring(0, index);
            String s = null;
            for (final String s2 : StringUtils.arraySplit(substring, ';', false)) {
                if (!s2.isEmpty()) {
                    final int index2 = s2.indexOf(61);
                    if (index2 < 0) {
                        throw this.getFormatException();
                    }
                    final String substring2 = s2.substring(index2 + 1);
                    final String upperEnglish = StringUtils.toUpperEnglish(s2.substring(0, index2));
                    if (isKnownSetting(upperEnglish) || default1.containsKey(upperEnglish)) {
                        final String property = this.prop.getProperty(upperEnglish);
                        if (property != null && !property.equals(substring2)) {
                            throw DbException.get(90066, upperEnglish);
                        }
                        this.prop.setProperty(upperEnglish, substring2);
                    }
                    else {
                        s = upperEnglish;
                    }
                }
            }
            if (s != null && !Utils.parseBoolean(this.prop.getProperty("IGNORE_UNKNOWN_SETTINGS"), false, false)) {
                throw DbException.get(90113, s);
            }
        }
    }
    
    private void preservePasswordForAuthentication(final Object o) {
        if ((!this.isRemote() || this.isSSL()) && this.prop.containsKey("AUTHREALM") && o != null) {
            this.prop.put("AUTHZPWD", (o instanceof char[]) ? new String((char[])o) : o);
        }
    }
    
    private char[] removePassword() {
        final Object remove = this.prop.remove("PASSWORD");
        this.preservePasswordForAuthentication(remove);
        if (remove == null) {
            return new char[0];
        }
        if (remove instanceof char[]) {
            return (char[])remove;
        }
        return remove.toString().toCharArray();
    }
    
    private void convertPasswords() {
        char[] removePassword = this.removePassword();
        final boolean removeProperty = this.removeProperty("PASSWORD_HASH", false);
        if (this.getProperty("CIPHER", null) != null) {
            int newLength = -1;
            for (int i = 0; i < removePassword.length; ++i) {
                if (removePassword[i] == ' ') {
                    newLength = i;
                    break;
                }
            }
            if (newLength < 0) {
                throw DbException.get(90050);
            }
            final char[] copyOfRange = Arrays.copyOfRange(removePassword, newLength + 1, removePassword.length);
            final char[] copy = Arrays.copyOf(removePassword, newLength);
            Arrays.fill(removePassword, '\0');
            removePassword = copyOfRange;
            this.fileEncryptionKey = FilePathEncrypt.getPasswordBytes(copy);
            this.filePasswordHash = hashPassword(removeProperty, "file", copy);
        }
        this.userPasswordHash = hashPassword(removeProperty, this.user, removePassword);
    }
    
    private static byte[] hashPassword(final boolean b, final String s, final char[] value) {
        if (b) {
            return StringUtils.convertHexToBytes(new String(value));
        }
        if (s.isEmpty() && value.length == 0) {
            return new byte[0];
        }
        return SHA256.getKeyPasswordHash(s, value);
    }
    
    public boolean getProperty(final String s, final boolean b) {
        return Utils.parseBoolean(this.getProperty(s, null), b, false);
    }
    
    public boolean removeProperty(final String s, final boolean b) {
        return Utils.parseBoolean(this.removeProperty(s, null), b, false);
    }
    
    String removeProperty(final String key, final String s) {
        if (SysProperties.CHECK && !isKnownSetting(key)) {
            throw DbException.getInternalError(key);
        }
        final Object remove = this.prop.remove(key);
        return (remove == null) ? s : remove.toString();
    }
    
    public String getName() {
        if (!this.persistent) {
            return this.name;
        }
        if (this.nameNormalized == null) {
            if (!FileUtils.isAbsolute(this.name) && !this.name.contains("./") && !this.name.contains(".\\") && !this.name.contains(":/") && !this.name.contains(":\\")) {
                throw DbException.get(90011, this.originalURL);
            }
            final String str = ".mv.db";
            final String realPath = FileUtils.toRealPath(this.name + str);
            if (FileUtils.getName(realPath).length() < str.length() + 1) {
                throw DbException.get(90138, this.name);
            }
            this.nameNormalized = realPath.substring(0, realPath.length() - str.length());
        }
        return this.nameNormalized;
    }
    
    public byte[] getFilePasswordHash() {
        return this.filePasswordHash;
    }
    
    byte[] getFileEncryptionKey() {
        return this.fileEncryptionKey;
    }
    
    public String getUserName() {
        return this.user;
    }
    
    byte[] getUserPasswordHash() {
        return this.userPasswordHash;
    }
    
    String[] getKeys() {
        return this.prop.keySet().toArray(new String[this.prop.size()]);
    }
    
    String getProperty(final String key) {
        final Object value = this.prop.get(key);
        if (!(value instanceof String)) {
            return null;
        }
        return value.toString();
    }
    
    int getProperty(final String s, final int n) {
        if (SysProperties.CHECK && !isKnownSetting(s)) {
            throw DbException.getInternalError(s);
        }
        final String property = this.getProperty(s);
        return (property == null) ? n : Integer.parseInt(property);
    }
    
    public String getProperty(final String s, final String s2) {
        if (SysProperties.CHECK && !isKnownSetting(s)) {
            throw DbException.getInternalError(s);
        }
        final String property = this.getProperty(s);
        return (property == null) ? s2 : property;
    }
    
    String getProperty(final int n, final String s) {
        final String property = this.getProperty(SetTypes.getTypeName(n));
        return (property == null) ? s : property;
    }
    
    int getIntProperty(final int n, final int n2) {
        final String property = this.getProperty(SetTypes.getTypeName(n), null);
        try {
            return (property == null) ? n2 : Integer.decode(property);
        }
        catch (final NumberFormatException ex) {
            return n2;
        }
    }
    
    boolean isSSL() {
        return this.ssl;
    }
    
    public void setUserName(final String s) {
        this.user = StringUtils.toUpperEnglish(s);
    }
    
    public void setUserPasswordHash(final byte[] userPasswordHash) {
        this.userPasswordHash = userPasswordHash;
    }
    
    public void setFilePasswordHash(final byte[] filePasswordHash) {
        this.filePasswordHash = filePasswordHash;
    }
    
    public void setFileEncryptionKey(final byte[] fileEncryptionKey) {
        this.fileEncryptionKey = fileEncryptionKey;
    }
    
    public void setProperty(final String key, final String value) {
        if (value != null) {
            this.prop.setProperty(key, value);
        }
    }
    
    public String getURL() {
        return this.url;
    }
    
    public String getOriginalURL() {
        return this.originalURL;
    }
    
    public void setOriginalURL(final String originalURL) {
        this.originalURL = originalURL;
    }
    
    public TimeZoneProvider getTimeZone() {
        return this.timeZone;
    }
    
    DbException getFormatException() {
        return DbException.get(90046, "jdbc:h2:{ {.|mem:}[name] | [file:]fileName | {tcp|ssl}:[//]server[:port][,server2[:port]]/name }[;key=value...]", this.url);
    }
    
    public void setServerKey(final String name) {
        this.remote = true;
        this.persistent = false;
        this.name = name;
    }
    
    public NetworkConnectionInfo getNetworkConnectionInfo() {
        return this.networkConnectionInfo;
    }
    
    public void setNetworkConnectionInfo(final NetworkConnectionInfo networkConnectionInfo) {
        this.networkConnectionInfo = networkConnectionInfo;
    }
    
    public DbSettings getDbSettings() {
        final DbSettings default1 = DbSettings.DEFAULT;
        final HashMap hashMap = new HashMap(64);
        final Iterator<Object> iterator = this.prop.keySet().iterator();
        while (iterator.hasNext()) {
            final String string = iterator.next().toString();
            if (!isKnownSetting(string) && default1.containsKey(string)) {
                hashMap.put(string, this.prop.getProperty(string));
            }
        }
        return DbSettings.getInstance(hashMap);
    }
    
    private static String remapURL(final String s) {
        final String url_MAP = SysProperties.URL_MAP;
        if (url_MAP != null && !url_MAP.isEmpty()) {
            try {
                final SortedProperties loadProperties = SortedProperties.loadProperties(url_MAP);
                final String property = loadProperties.getProperty(s);
                if (property == null) {
                    loadProperties.put(s, "");
                    loadProperties.store(url_MAP);
                }
                else {
                    final String trim = property.trim();
                    if (!trim.isEmpty()) {
                        return trim;
                    }
                }
            }
            catch (final IOException ex) {
                throw DbException.convert(ex);
            }
        }
        return s;
    }
    
    public void cleanAuthenticationInfo() {
        this.removeProperty("AUTHREALM", false);
        this.removeProperty("AUTHZPWD", false);
    }
    
    static {
        final String[] array = { "ACCESS_MODE_DATA", "AUTO_RECONNECT", "AUTO_SERVER", "AUTO_SERVER_PORT", "CACHE_TYPE", "FILE_LOCK", "JMX", "NETWORK_TIMEOUT", "OLD_INFORMATION_SCHEMA", "OPEN_NEW", "PAGE_SIZE", "RECOVER" };
        final String[] array2 = { "AUTHREALM", "AUTHZPWD", "AUTOCOMMIT", "CIPHER", "CREATE", "FORBID_CREATION", "IGNORE_UNKNOWN_SETTINGS", "IFEXISTS", "INIT", "NO_UPGRADE", "PASSWORD", "PASSWORD_HASH", "RECOVER_TEST", "USER" };
        final HashSet known_SETTINGS = new HashSet(128);
        known_SETTINGS.addAll(SetTypes.getTypes());
        for (final String e : array) {
            if (!known_SETTINGS.add(e)) {
                throw DbException.getInternalError(e);
            }
        }
        for (final String e2 : array2) {
            if (!known_SETTINGS.add(e2)) {
                throw DbException.getInternalError(e2);
            }
        }
        KNOWN_SETTINGS = known_SETTINGS;
        final String[] array5 = { "ASSERT", "BINARY_COLLATION", "DB_CLOSE_ON_EXIT", "PAGE_STORE", "UUID_COLLATION" };
        final HashSet<String> ignored_BY_PARSER = new HashSet<String>(32);
        final String[] array6 = array;
        for (int length3 = array6.length, k = 0; k < length3; ++k) {
            ignored_BY_PARSER.add(array6[k]);
        }
        final String[] array7 = array5;
        for (int length4 = array7.length, l = 0; l < length4; ++l) {
            ignored_BY_PARSER.add(array7[l]);
        }
        IGNORED_BY_PARSER = ignored_BY_PARSER;
    }
}
