// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.server.web;

import java.nio.file.OpenOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.security.SHA256;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.util.List;
import java.util.Map;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.NetUtils;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;
import ru.elementcraft.commons.__libraries__.h2.util.SortedProperties;
import java.time.temporal.TemporalAccessor;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.h2.server.ShutdownHandler;
import java.net.ServerSocket;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.h2.server.Service;

public class WebServer implements Service
{
    static final String[][] LANGUAGES;
    private static final String COMMAND_HISTORY = "commandHistory";
    private static final String DEFAULT_LANGUAGE = "en";
    private static final String[] GENERIC;
    private static int ticker;
    private static final long SESSION_TIMEOUT;
    private int port;
    private boolean allowOthers;
    private String externalNames;
    private boolean isDaemon;
    private final Set<WebThread> running;
    private boolean ssl;
    private byte[] adminPassword;
    private final HashMap<String, ConnectionInfo> connInfoMap;
    private long lastTimeoutCheck;
    private final HashMap<String, WebSession> sessions;
    private final HashSet<String> languages;
    private String startDateTime;
    private ServerSocket serverSocket;
    private String host;
    private String url;
    private ShutdownHandler shutdownHandler;
    private Thread listenerThread;
    private boolean ifExists;
    private String key;
    private boolean allowSecureCreation;
    private boolean trace;
    private TranslateThread translateThread;
    private boolean allowChunked;
    private String serverPropertiesDir;
    private String commandHistoryString;
    
    public WebServer() {
        this.running = Collections.synchronizedSet(new HashSet<WebThread>());
        this.connInfoMap = new HashMap<String, ConnectionInfo>();
        this.sessions = new HashMap<String, WebSession>();
        this.languages = new HashSet<String>();
        this.ifExists = true;
        this.allowChunked = true;
        this.serverPropertiesDir = "~";
    }
    
    byte[] getFile(final String s) throws IOException {
        this.trace("getFile <" + s + ">");
        final byte[] resource = Utils.getResource("/ru/elementcraft/commons/__libraries__/h2/server/web/res/" + s);
        if (resource == null) {
            this.trace(" null");
        }
        else {
            this.trace(" size=" + resource.length);
        }
        return resource;
    }
    
    synchronized void remove(final WebThread webThread) {
        this.running.remove(webThread);
    }
    
    private static String generateSessionId() {
        return StringUtils.convertBytesToHex(MathUtils.secureRandomBytes(16));
    }
    
    WebSession getSession(final String key) {
        final long currentTimeMillis = System.currentTimeMillis();
        if (this.lastTimeoutCheck + WebServer.SESSION_TIMEOUT < currentTimeMillis) {
            for (final String key2 : new ArrayList(this.sessions.keySet())) {
                if (this.sessions.get(key2).lastAccess + WebServer.SESSION_TIMEOUT < currentTimeMillis) {
                    this.trace("timeout for " + key2);
                    this.sessions.remove(key2);
                }
            }
            this.lastTimeoutCheck = currentTimeMillis;
        }
        final WebSession webSession = this.sessions.get(key);
        if (webSession != null) {
            webSession.lastAccess = System.currentTimeMillis();
        }
        return webSession;
    }
    
    WebSession createNewSession(final String s) {
        String generateSessionId;
        do {
            generateSessionId = generateSessionId();
        } while (this.sessions.get(generateSessionId) != null);
        final WebSession value = new WebSession(this);
        value.lastAccess = System.currentTimeMillis();
        value.put("sessionId", generateSessionId);
        value.put("ip", s);
        value.put("language", "en");
        value.put("frame-border", "0");
        value.put("frameset-border", "4");
        this.sessions.put(generateSessionId, value);
        this.readTranslations(value, "en");
        return this.getSession(generateSessionId);
    }
    
    String getStartDateTime() {
        if (this.startDateTime == null) {
            this.startDateTime = DateTimeFormatter.ofPattern("EEE, d MMM yyyy HH:mm:ss z", Locale.ENGLISH).format(ZonedDateTime.now(ZoneId.of("UTC")));
        }
        return this.startDateTime;
    }
    
    String getKey() {
        return this.key;
    }
    
    public void setKey(final String key) {
        if (!this.allowOthers) {
            this.key = key;
        }
    }
    
    public void setAllowSecureCreation(final boolean allowSecureCreation) {
        if (!this.allowOthers) {
            this.allowSecureCreation = allowSecureCreation;
        }
    }
    
    @Override
    public void init(final String... array) {
        for (int n = 0; array != null && n < array.length; ++n) {
            if ("-properties".equals(array[n])) {
                this.serverPropertiesDir = array[++n];
            }
        }
        final Properties loadProperties = this.loadProperties();
        this.port = SortedProperties.getIntProperty(loadProperties, "webPort", 8082);
        this.ssl = SortedProperties.getBooleanProperty(loadProperties, "webSSL", false);
        this.allowOthers = SortedProperties.getBooleanProperty(loadProperties, "webAllowOthers", false);
        this.setExternalNames(SortedProperties.getStringProperty(loadProperties, "webExternalNames", null));
        this.setAdminPassword(SortedProperties.getStringProperty(loadProperties, "webAdminPassword", null));
        this.commandHistoryString = loadProperties.getProperty("commandHistory");
        for (int n2 = 0; array != null && n2 < array.length; ++n2) {
            final String s = array[n2];
            if (Tool.isOption(s, "-webPort")) {
                this.port = Integer.decode(array[++n2]);
            }
            else if (Tool.isOption(s, "-webSSL")) {
                this.ssl = true;
            }
            else if (Tool.isOption(s, "-webAllowOthers")) {
                this.allowOthers = true;
            }
            else if (Tool.isOption(s, "-webExternalNames")) {
                this.setExternalNames(array[++n2]);
            }
            else if (Tool.isOption(s, "-webDaemon")) {
                this.isDaemon = true;
            }
            else if (Tool.isOption(s, "-baseDir")) {
                SysProperties.setBaseDir(array[++n2]);
            }
            else if (Tool.isOption(s, "-ifExists")) {
                this.ifExists = true;
            }
            else if (Tool.isOption(s, "-ifNotExists")) {
                this.ifExists = false;
            }
            else if (Tool.isOption(s, "-webAdminPassword")) {
                this.setAdminPassword(array[++n2]);
            }
            else if (Tool.isOption(s, "-properties")) {
                ++n2;
            }
            else if (Tool.isOption(s, "-trace")) {
                this.trace = true;
            }
        }
        final String[][] languages = WebServer.LANGUAGES;
        for (int length = languages.length, i = 0; i < length; ++i) {
            this.languages.add(languages[i][0]);
        }
        if (this.allowOthers) {
            this.key = null;
        }
        this.updateURL();
    }
    
    @Override
    public String getURL() {
        this.updateURL();
        return this.url;
    }
    
    public String getHost() {
        if (this.host == null) {
            this.updateURL();
        }
        return this.host;
    }
    
    private void updateURL() {
        try {
            this.host = StringUtils.toLowerEnglish(NetUtils.getLocalAddress());
            final StringBuilder append = new StringBuilder(this.ssl ? "https" : "http").append("://").append(this.host).append(':').append(this.port);
            if (this.key != null && this.serverSocket != null) {
                append.append("?key=").append(this.key);
            }
            this.url = append.toString();
        }
        catch (final NoClassDefFoundError noClassDefFoundError) {}
    }
    
    @Override
    public void start() {
        this.serverSocket = NetUtils.createServerSocket(this.port, this.ssl);
        this.port = this.serverSocket.getLocalPort();
        this.updateURL();
    }
    
    @Override
    public void listen() {
        this.listenerThread = Thread.currentThread();
        try {
            while (this.serverSocket != null) {
                final WebThread webThread = new WebThread(this.serverSocket.accept(), this);
                this.running.add(webThread);
                webThread.start();
            }
        }
        catch (final Exception ex) {
            this.trace(ex.toString());
        }
    }
    
    @Override
    public boolean isRunning(final boolean b) {
        if (this.serverSocket == null) {
            return false;
        }
        try {
            NetUtils.createLoopbackSocket(this.port, this.ssl).close();
            return true;
        }
        catch (final Exception ex) {
            if (b) {
                this.traceError(ex);
            }
            return false;
        }
    }
    
    public boolean isStopped() {
        return this.serverSocket == null;
    }
    
    @Override
    public void stop() {
        if (this.serverSocket != null) {
            try {
                this.serverSocket.close();
            }
            catch (final IOException ex) {
                this.traceError(ex);
            }
            this.serverSocket = null;
        }
        if (this.listenerThread != null) {
            try {
                this.listenerThread.join(1000L);
            }
            catch (final InterruptedException ex2) {
                DbException.traceThrowable(ex2);
            }
        }
        final Iterator iterator = new ArrayList(this.sessions.values()).iterator();
        while (iterator.hasNext()) {
            ((WebSession)iterator.next()).close();
        }
        for (final WebThread webThread : new ArrayList(this.running)) {
            try {
                webThread.stopNow();
                webThread.join(100);
            }
            catch (final Exception ex3) {
                this.traceError(ex3);
            }
        }
    }
    
    void trace(final String x) {
        if (this.trace) {
            System.out.println(x);
        }
    }
    
    void traceError(final Throwable t) {
        if (this.trace) {
            t.printStackTrace();
        }
    }
    
    boolean supportsLanguage(final String o) {
        return this.languages.contains(o);
    }
    
    void readTranslations(final WebSession webSession, final String s) {
        Properties fromLines = new Properties();
        try {
            this.trace("translation: " + s);
            final String str = new String(this.getFile("_text_" + s + ".prop"), StandardCharsets.UTF_8);
            this.trace("  " + str);
            fromLines = SortedProperties.fromLines(str);
            for (final Map.Entry entry : fromLines.entrySet()) {
                final String s2 = (String)entry.getValue();
                if (s2.startsWith("#")) {
                    entry.setValue(s2.substring(1));
                }
            }
        }
        catch (final IOException ex) {
            DbException.traceThrowable(ex);
        }
        webSession.put("text", new HashMap(fromLines));
    }
    
    ArrayList<HashMap<String, Object>> getSessions() {
        final ArrayList list = new ArrayList(this.sessions.size());
        final Iterator<WebSession> iterator = this.sessions.values().iterator();
        while (iterator.hasNext()) {
            list.add(iterator.next().getInfo());
        }
        return list;
    }
    
    @Override
    public String getType() {
        return "Web Console";
    }
    
    @Override
    public String getName() {
        return "H2 Console Server";
    }
    
    void setAllowOthers(final boolean allowOthers) {
        if (allowOthers) {
            this.key = null;
        }
        this.allowOthers = allowOthers;
    }
    
    @Override
    public boolean getAllowOthers() {
        return this.allowOthers;
    }
    
    void setExternalNames(final String s) {
        this.externalNames = ((s != null) ? StringUtils.toLowerEnglish(s) : null);
    }
    
    String getExternalNames() {
        return this.externalNames;
    }
    
    void setSSL(final boolean ssl) {
        this.ssl = ssl;
    }
    
    void setPort(final int port) {
        this.port = port;
    }
    
    boolean getSSL() {
        return this.ssl;
    }
    
    @Override
    public int getPort() {
        return this.port;
    }
    
    public boolean isCommandHistoryAllowed() {
        return this.commandHistoryString != null;
    }
    
    public void setCommandHistoryAllowed(final boolean b) {
        if (b) {
            if (this.commandHistoryString == null) {
                this.commandHistoryString = "";
            }
        }
        else {
            this.commandHistoryString = null;
        }
    }
    
    public ArrayList<String> getCommandHistoryList() {
        final ArrayList list = new ArrayList();
        if (this.commandHistoryString == null) {
            return list;
        }
        final StringBuilder sb = new StringBuilder();
        int index = 0;
        while (true) {
            if (index == this.commandHistoryString.length() || this.commandHistoryString.charAt(index) == ';') {
                if (sb.length() > 0) {
                    list.add(sb.toString());
                    sb.delete(0, sb.length());
                }
                if (index == this.commandHistoryString.length()) {
                    break;
                }
            }
            else if (this.commandHistoryString.charAt(index) == '\\' && index < this.commandHistoryString.length() - 1) {
                sb.append(this.commandHistoryString.charAt(++index));
            }
            else {
                sb.append(this.commandHistoryString.charAt(index));
            }
            ++index;
        }
        return list;
    }
    
    public void saveCommandHistoryList(final ArrayList<String> list) {
        final StringBuilder sb = new StringBuilder();
        for (final String s : list) {
            if (sb.length() > 0) {
                sb.append(';');
            }
            sb.append(s.replace("\\", "\\\\").replace(";", "\\;"));
        }
        this.commandHistoryString = sb.toString();
        this.saveProperties(null);
    }
    
    ConnectionInfo getSetting(final String key) {
        return this.connInfoMap.get(key);
    }
    
    void updateSetting(final ConnectionInfo value) {
        this.connInfoMap.put(value.name, value);
        value.lastAccess = WebServer.ticker++;
    }
    
    void removeSetting(final String key) {
        this.connInfoMap.remove(key);
    }
    
    private Properties loadProperties() {
        try {
            if ("null".equals(this.serverPropertiesDir)) {
                return new Properties();
            }
            return SortedProperties.loadProperties(this.serverPropertiesDir + "/" + ".h2.server.properties");
        }
        catch (final Exception ex) {
            DbException.traceThrowable(ex);
            return new Properties();
        }
    }
    
    String[] getSettingNames() {
        final ArrayList<ConnectionInfo> settings = this.getSettings();
        final String[] array = new String[settings.size()];
        for (int i = 0; i < settings.size(); ++i) {
            array[i] = ((ConnectionInfo)settings.get(i)).name;
        }
        return array;
    }
    
    synchronized ArrayList<ConnectionInfo> getSettings() {
        final ArrayList list = new ArrayList();
        if (this.connInfoMap.size() == 0) {
            final Properties loadProperties = this.loadProperties();
            if (loadProperties.size() == 0) {
                final String[] generic = WebServer.GENERIC;
                for (int length = generic.length, i = 0; i < length; ++i) {
                    final ConnectionInfo e = new ConnectionInfo(generic[i]);
                    list.add(e);
                    this.updateSetting(e);
                }
            }
            else {
                int j = 0;
                while (true) {
                    final String property = loadProperties.getProperty(Integer.toString(j));
                    if (property == null) {
                        break;
                    }
                    final ConnectionInfo e2 = new ConnectionInfo(property);
                    list.add(e2);
                    this.updateSetting(e2);
                    ++j;
                }
            }
        }
        else {
            list.addAll(this.connInfoMap.values());
        }
        Collections.sort((List<Comparable>)list);
        return list;
    }
    
    synchronized void saveProperties(Properties properties) {
        try {
            if (properties == null) {
                final Properties loadProperties = this.loadProperties();
                properties = new SortedProperties();
                properties.setProperty("webPort", Integer.toString(SortedProperties.getIntProperty(loadProperties, "webPort", this.port)));
                properties.setProperty("webAllowOthers", Boolean.toString(SortedProperties.getBooleanProperty(loadProperties, "webAllowOthers", this.allowOthers)));
                if (this.externalNames != null) {
                    properties.setProperty("webExternalNames", this.externalNames);
                }
                properties.setProperty("webSSL", Boolean.toString(SortedProperties.getBooleanProperty(loadProperties, "webSSL", this.ssl)));
                if (this.adminPassword != null) {
                    properties.setProperty("webAdminPassword", StringUtils.convertBytesToHex(this.adminPassword));
                }
                if (this.commandHistoryString != null) {
                    properties.setProperty("commandHistory", this.commandHistoryString);
                }
            }
            final ArrayList<ConnectionInfo> settings = this.getSettings();
            for (int size = settings.size(), i = 0; i < size; ++i) {
                final ConnectionInfo connectionInfo = settings.get(i);
                if (connectionInfo != null) {
                    properties.setProperty(Integer.toString(size - i - 1), connectionInfo.getString());
                }
            }
            if (!"null".equals(this.serverPropertiesDir)) {
                final OutputStream outputStream = FileUtils.newOutputStream(this.serverPropertiesDir + "/" + ".h2.server.properties", false);
                properties.store(outputStream, "H2 Server Properties");
                outputStream.close();
            }
        }
        catch (final Exception ex) {
            DbException.traceThrowable(ex);
        }
    }
    
    Connection getConnection(String trim, String trim2, final String s, final String s2, final String anObject, final NetworkConnectionInfo networkConnectionInfo) throws SQLException {
        trim = trim.trim();
        trim2 = trim2.trim();
        return JdbcUtils.getConnection(trim, trim2, s.trim(), s2, networkConnectionInfo, this.ifExists && (!this.allowSecureCreation || this.key == null || !this.key.equals(anObject)));
    }
    
    void shutdown() {
        if (this.shutdownHandler != null) {
            this.shutdownHandler.shutdown();
        }
    }
    
    public void setShutdownHandler(final ShutdownHandler shutdownHandler) {
        this.shutdownHandler = shutdownHandler;
    }
    
    public String addSession(final Connection connection) throws SQLException {
        final WebSession newSession = this.createNewSession("local");
        newSession.setShutdownServerOnDisconnect();
        newSession.setConnection(connection);
        newSession.put("url", connection.getMetaData().getURL());
        return this.url + "/frame.jsp?jsessionid=" + (String)newSession.get("sessionId");
    }
    
    String startTranslate(final Map<Object, Object> map) {
        if (this.translateThread != null) {
            this.translateThread.stopNow();
        }
        (this.translateThread = new TranslateThread(map)).setDaemon(true);
        this.translateThread.start();
        return this.translateThread.getFileName();
    }
    
    @Override
    public boolean isDaemon() {
        return this.isDaemon;
    }
    
    void setAllowChunked(final boolean allowChunked) {
        this.allowChunked = allowChunked;
    }
    
    boolean getAllowChunked() {
        return this.allowChunked;
    }
    
    byte[] getAdminPassword() {
        return this.adminPassword;
    }
    
    void setAdminPassword(final String s) {
        if (s == null || s.isEmpty()) {
            this.adminPassword = null;
            return;
        }
        if (s.length() == 128) {
            try {
                this.adminPassword = StringUtils.convertHexToBytes(s);
                return;
            }
            catch (final Exception ex) {}
        }
        final byte[] secureRandomBytes = MathUtils.secureRandomBytes(32);
        final byte[] hashWithSalt = SHA256.getHashWithSalt(s.getBytes(StandardCharsets.UTF_8), secureRandomBytes);
        final byte[] copy = Arrays.copyOf(secureRandomBytes, 64);
        System.arraycopy(hashWithSalt, 0, copy, 32, 32);
        this.adminPassword = copy;
    }
    
    boolean checkAdminPassword(final String s) {
        if (this.adminPassword == null) {
            return false;
        }
        final byte[] copy = Arrays.copyOf(this.adminPassword, 32);
        final byte[] array = new byte[32];
        System.arraycopy(this.adminPassword, 32, array, 0, 32);
        return Utils.compareSecure(array, SHA256.getHashWithSalt(s.getBytes(StandardCharsets.UTF_8), copy));
    }
    
    static {
        LANGUAGES = new String[][] { { "cs", "\u010ce\u0161tina" }, { "de", "Deutsch" }, { "en", "English" }, { "es", "Espa\u00f1ol" }, { "fr", "Fran\u00e7ais" }, { "hi", "Hindi \u0939\u093f\u0902\u0926\u0940" }, { "hu", "Magyar" }, { "ko", "\ud55c\uad6d\uc5b4" }, { "in", "Indonesia" }, { "it", "Italiano" }, { "ja", "\u65e5\u672c\u8a9e" }, { "nl", "Nederlands" }, { "pl", "Polski" }, { "pt_BR", "Portugu\u00eas (Brasil)" }, { "pt_PT", "Portugu\u00eas (Europeu)" }, { "ru", "\u0440\u0443\u0441\u0441\u043a\u0438\u0439" }, { "sk", "Slovensky" }, { "tr", "T\u00fcrk\u00e7e" }, { "uk", "\u0423\u043a\u0440\u0430\u0457\u043d\u0441\u044c\u043a\u0430" }, { "zh_CN", "\u4e2d\u6587 (\u7b80\u4f53)" }, { "zh_TW", "\u4e2d\u6587 (\u7e41\u9ad4)" } };
        GENERIC = new String[] { "Generic JNDI Data Source|javax.naming.InitialContext|java:comp/env/jdbc/Test|sa", "Generic Teradata|com.teradata.jdbc.TeraDriver|jdbc:teradata://whomooz/|", "Generic Snowflake|com.snowflake.client.jdbc.SnowflakeDriver|jdbc:snowflake://accountName.snowflakecomputing.com|", "Generic Redshift|com.amazon.redshift.jdbc42.Driver|jdbc:redshift://endpoint:5439/database|", "Generic Impala|org.cloudera.impala.jdbc41.Driver|jdbc:impala://clustername:21050/default|", "Generic Hive 2|org.apache.hive.jdbc.HiveDriver|jdbc:hive2://clustername:10000/default|", "Generic Hive|org.apache.hadoop.hive.jdbc.HiveDriver|jdbc:hive://clustername:10000/default|", "Generic Azure SQL|com.microsoft.sqlserver.jdbc.SQLServerDriver|jdbc:sqlserver://name.database.windows.net:1433|", "Generic Firebird Server|org.firebirdsql.jdbc.FBDriver|jdbc:firebirdsql:localhost:c:/temp/firebird/test|sysdba", "Generic SQLite|org.sqlite.JDBC|jdbc:sqlite:test|sa", "Generic DB2|com.ibm.db2.jcc.DB2Driver|jdbc:db2://localhost/test|", "Generic Oracle|oracle.jdbc.driver.OracleDriver|jdbc:oracle:thin:@localhost:1521:XE|sa", "Generic MS SQL Server 2000|com.microsoft.jdbc.sqlserver.SQLServerDriver|jdbc:microsoft:sqlserver://localhost:1433;DatabaseName=sqlexpress|sa", "Generic MS SQL Server 2005|com.microsoft.sqlserver.jdbc.SQLServerDriver|jdbc:sqlserver://localhost;DatabaseName=test|sa", "Generic PostgreSQL|org.postgresql.Driver|jdbc:postgresql:test|", "Generic MySQL|com.mysql.cj.jdbc.Driver|jdbc:mysql://localhost:3306/test|", "Generic MariaDB|org.mariadb.jdbc.Driver|jdbc:mariadb://localhost:3306/test|", "Generic HSQLDB|org.hsqldb.jdbcDriver|jdbc:hsqldb:test;hsqldb.default_table_type=cached|sa", "Generic Derby (Server)|org.apache.derby.client.ClientAutoloadedDriver|jdbc:derby://localhost:1527/test;create=true|sa", "Generic Derby (Embedded)|org.apache.derby.iapi.jdbc.AutoloadedDriver|jdbc:derby:test;create=true|sa", "Generic H2 (Server)|org.h2.Driver|jdbc:h2:tcp://localhost/~/test|sa", "Generic H2 (Embedded)|org.h2.Driver|jdbc:h2:~/test|sa" };
        SESSION_TIMEOUT = SysProperties.CONSOLE_TIMEOUT;
    }
    
    private class TranslateThread extends Thread
    {
        private final Path file;
        private final Map<Object, Object> translation;
        private volatile boolean stopNow;
        
        TranslateThread(final Map<Object, Object> translation) {
            this.file = Paths.get("translation.properties", new String[0]);
            this.translation = translation;
        }
        
        public String getFileName() {
            return this.file.toAbsolutePath().toString();
        }
        
        public void stopNow() {
            this.stopNow = true;
            try {
                this.join();
            }
            catch (final InterruptedException ex) {}
        }
        
        @Override
        public void run() {
            while (!this.stopNow) {
                try {
                    final SortedProperties sortedProperties = new SortedProperties();
                    if (Files.exists(this.file, new LinkOption[0])) {
                        sortedProperties.load(Files.newInputStream(this.file, new OpenOption[0]));
                        this.translation.putAll(sortedProperties);
                    }
                    else {
                        final OutputStream outputStream = Files.newOutputStream(this.file, new OpenOption[0]);
                        sortedProperties.putAll(this.translation);
                        sortedProperties.store(outputStream, "Translation");
                    }
                    Thread.sleep(1000L);
                }
                catch (final Exception ex) {
                    WebServer.this.traceError(ex);
                }
            }
        }
    }
}
