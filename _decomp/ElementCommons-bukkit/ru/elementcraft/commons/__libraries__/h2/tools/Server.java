// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.sql.Connection;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.server.pg.PgServer;
import ru.elementcraft.commons.__libraries__.h2.server.web.WebServer;
import ru.elementcraft.commons.__libraries__.h2.server.TcpServer;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.server.Service;
import ru.elementcraft.commons.__libraries__.h2.server.ShutdownHandler;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class Server extends Tool implements Runnable, ShutdownHandler
{
    private final Service service;
    private Server web;
    private Server tcp;
    private Server pg;
    private ShutdownHandler shutdownHandler;
    private boolean started;
    
    public Server() {
        this.service = null;
    }
    
    public Server(final Service service, final String... array) throws SQLException {
        this.verifyArgs(array);
        this.service = service;
        try {
            service.init(array);
        }
        catch (final Exception ex) {
            throw DbException.toSQLException(ex);
        }
    }
    
    public static void main(final String... array) throws SQLException {
        new Server().runTool(array);
    }
    
    private void verifyArgs(final String... array) throws SQLException {
        for (int n = 0; array != null && n < array.length; ++n) {
            final String anObject = array[n];
            if (anObject != null) {
                if (!"-?".equals(anObject)) {
                    if (!"-help".equals(anObject)) {
                        if (anObject.startsWith("-web")) {
                            if (!"-web".equals(anObject)) {
                                if (!"-webAllowOthers".equals(anObject)) {
                                    if ("-webExternalNames".equals(anObject)) {
                                        ++n;
                                    }
                                    else if (!"-webDaemon".equals(anObject)) {
                                        if (!"-webSSL".equals(anObject)) {
                                            if ("-webPort".equals(anObject)) {
                                                ++n;
                                            }
                                            else if ("-webAdminPassword".equals(anObject)) {
                                                ++n;
                                            }
                                            else {
                                                this.throwUnsupportedOption(anObject);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        else if (!"-browser".equals(anObject)) {
                            if (anObject.startsWith("-tcp")) {
                                if (!"-tcp".equals(anObject)) {
                                    if (!"-tcpAllowOthers".equals(anObject)) {
                                        if (!"-tcpDaemon".equals(anObject)) {
                                            if (!"-tcpSSL".equals(anObject)) {
                                                if ("-tcpPort".equals(anObject)) {
                                                    ++n;
                                                }
                                                else if ("-tcpPassword".equals(anObject)) {
                                                    ++n;
                                                }
                                                else if ("-tcpShutdown".equals(anObject)) {
                                                    ++n;
                                                }
                                                else if (!"-tcpShutdownForce".equals(anObject)) {
                                                    this.throwUnsupportedOption(anObject);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            else if (anObject.startsWith("-pg")) {
                                if (!"-pg".equals(anObject)) {
                                    if (!"-pgAllowOthers".equals(anObject)) {
                                        if (!"-pgDaemon".equals(anObject)) {
                                            if ("-pgPort".equals(anObject)) {
                                                ++n;
                                            }
                                            else {
                                                this.throwUnsupportedOption(anObject);
                                            }
                                        }
                                    }
                                }
                            }
                            else if (anObject.startsWith("-ftp")) {
                                if ("-ftpPort".equals(anObject)) {
                                    ++n;
                                }
                                else if ("-ftpDir".equals(anObject)) {
                                    ++n;
                                }
                                else if ("-ftpRead".equals(anObject)) {
                                    ++n;
                                }
                                else if ("-ftpWrite".equals(anObject)) {
                                    ++n;
                                }
                                else if ("-ftpWritePassword".equals(anObject)) {
                                    ++n;
                                }
                                else if (!"-ftpTask".equals(anObject)) {
                                    this.throwUnsupportedOption(anObject);
                                }
                            }
                            else if ("-properties".equals(anObject)) {
                                ++n;
                            }
                            else if (!"-trace".equals(anObject)) {
                                if (!"-ifExists".equals(anObject)) {
                                    if (!"-ifNotExists".equals(anObject)) {
                                        if ("-baseDir".equals(anObject)) {
                                            ++n;
                                        }
                                        else if ("-key".equals(anObject)) {
                                            n += 2;
                                        }
                                        else if (!"-tool".equals(anObject)) {
                                            this.throwUnsupportedOption(anObject);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void runTool(final String... array) throws SQLException {
        boolean b = false;
        boolean b2 = false;
        boolean b3 = false;
        boolean b4 = false;
        boolean b5 = false;
        boolean b6 = false;
        String s = "";
        String str = "";
        boolean b7 = true;
        for (int n = 0; array != null && n < array.length; ++n) {
            final String anObject = array[n];
            if (anObject != null) {
                if ("-?".equals(anObject) || "-help".equals(anObject)) {
                    this.showUsage();
                    return;
                }
                if (anObject.startsWith("-web")) {
                    if ("-web".equals(anObject)) {
                        b7 = false;
                        b3 = true;
                    }
                    else if (!"-webAllowOthers".equals(anObject)) {
                        if (!"-webDaemon".equals(anObject)) {
                            if (!"-webSSL".equals(anObject)) {
                                if ("-webPort".equals(anObject)) {
                                    ++n;
                                }
                                else if ("-webAdminPassword".equals(anObject)) {
                                    ++n;
                                }
                                else {
                                    this.showUsageAndThrowUnsupportedOption(anObject);
                                }
                            }
                        }
                    }
                }
                else if ("-browser".equals(anObject)) {
                    b7 = false;
                    b4 = true;
                }
                else if (anObject.startsWith("-tcp")) {
                    if ("-tcp".equals(anObject)) {
                        b7 = false;
                        b = true;
                    }
                    else if (!"-tcpAllowOthers".equals(anObject)) {
                        if (!"-tcpDaemon".equals(anObject)) {
                            if (!"-tcpSSL".equals(anObject)) {
                                if ("-tcpPort".equals(anObject)) {
                                    ++n;
                                }
                                else if ("-tcpPassword".equals(anObject)) {
                                    s = array[++n];
                                }
                                else if ("-tcpShutdown".equals(anObject)) {
                                    b7 = false;
                                    b5 = true;
                                    str = array[++n];
                                }
                                else if ("-tcpShutdownForce".equals(anObject)) {
                                    b6 = true;
                                }
                                else {
                                    this.showUsageAndThrowUnsupportedOption(anObject);
                                }
                            }
                        }
                    }
                }
                else if (anObject.startsWith("-pg")) {
                    if ("-pg".equals(anObject)) {
                        b7 = false;
                        b2 = true;
                    }
                    else if (!"-pgAllowOthers".equals(anObject)) {
                        if (!"-pgDaemon".equals(anObject)) {
                            if ("-pgPort".equals(anObject)) {
                                ++n;
                            }
                            else {
                                this.showUsageAndThrowUnsupportedOption(anObject);
                            }
                        }
                    }
                }
                else if ("-properties".equals(anObject)) {
                    ++n;
                }
                else if (!"-trace".equals(anObject)) {
                    if (!"-ifExists".equals(anObject)) {
                        if (!"-ifNotExists".equals(anObject)) {
                            if ("-baseDir".equals(anObject)) {
                                ++n;
                            }
                            else if ("-key".equals(anObject)) {
                                n += 2;
                            }
                            else {
                                this.showUsageAndThrowUnsupportedOption(anObject);
                            }
                        }
                    }
                }
            }
        }
        this.verifyArgs(array);
        if (b7) {
            b = true;
            b2 = true;
            b3 = true;
            b4 = true;
        }
        if (b5) {
            this.out.println("Shutting down TCP Server at " + str);
            shutdownTcpServer(str, s, b6, false);
        }
        try {
            if (b) {
                (this.tcp = createTcpServer(array)).start();
                this.out.println(this.tcp.getStatus());
                this.tcp.setShutdownHandler(this);
            }
            if (b2) {
                (this.pg = createPgServer(array)).start();
                this.out.println(this.pg.getStatus());
            }
            if (b3) {
                (this.web = createWebServer(array)).setShutdownHandler(this);
                SQLException sqlException = null;
                try {
                    this.web.start();
                }
                catch (final Exception ex) {
                    sqlException = DbException.toSQLException(ex);
                }
                this.out.println(this.web.getStatus());
                if (b4) {
                    try {
                        openBrowser(this.web.getURL());
                    }
                    catch (final Exception ex2) {
                        this.out.println(ex2.getMessage());
                    }
                }
                if (sqlException != null) {
                    throw sqlException;
                }
            }
            else if (b4) {
                this.out.println("The browser can only start if a web server is started (-web)");
            }
        }
        catch (final SQLException ex3) {
            this.stopAll();
            throw ex3;
        }
    }
    
    public static void shutdownTcpServer(final String s, final String s2, final boolean b, final boolean b2) throws SQLException {
        TcpServer.shutdown(s, s2, b, b2);
    }
    
    public String getStatus() {
        final StringBuilder sb = new StringBuilder();
        if (!this.started) {
            sb.append("Not started");
        }
        else if (this.isRunning(false)) {
            sb.append(this.service.getType()).append(" server running at ").append(this.service.getURL()).append(" (");
            if (this.service.getAllowOthers()) {
                sb.append("others can connect");
            }
            else {
                sb.append("only local connections");
            }
            sb.append(')');
        }
        else {
            sb.append("The ").append(this.service.getType()).append(" server could not be started. Possible cause: another server is already running at ").append(this.service.getURL());
        }
        return sb.toString();
    }
    
    public static Server createWebServer(final String... array) throws SQLException {
        return createWebServer(array, null, false);
    }
    
    static Server createWebServer(final String[] array, final String key, final boolean allowSecureCreation) throws SQLException {
        final WebServer webServer = new WebServer();
        webServer.setKey(key);
        webServer.setAllowSecureCreation(allowSecureCreation);
        final Server shutdownHandler = new Server(webServer, array);
        webServer.setShutdownHandler(shutdownHandler);
        return shutdownHandler;
    }
    
    public static Server createTcpServer(final String... array) throws SQLException {
        final TcpServer tcpServer = new TcpServer();
        final Server shutdownHandler = new Server(tcpServer, array);
        tcpServer.setShutdownHandler(shutdownHandler);
        return shutdownHandler;
    }
    
    public static Server createPgServer(final String... array) throws SQLException {
        return new Server(new PgServer(), array);
    }
    
    public Server start() throws SQLException {
        try {
            this.started = true;
            this.service.start();
            String str = this.service.getURL();
            final int index = str.indexOf(63);
            if (index >= 0) {
                str = str.substring(0, index);
            }
            final String string = this.service.getName() + " (" + str + ')';
            final Thread thread = new Thread(this, string);
            thread.setDaemon(this.service.isDaemon());
            thread.start();
            for (int i = 1; i < 64; i += i) {
                wait(i);
                if (this.isRunning(false)) {
                    return this;
                }
            }
            if (this.isRunning(true)) {
                return this;
            }
            throw DbException.get(90061, string, "timeout; please check your network configuration, specially the file /etc/hosts");
        }
        catch (final DbException ex) {
            throw DbException.toSQLException(ex);
        }
    }
    
    private static void wait(final int n) {
        try {
            Thread.sleep(n * (long)n);
        }
        catch (final InterruptedException ex) {}
    }
    
    private void stopAll() {
        final Server web = this.web;
        if (web != null && web.isRunning(false)) {
            web.stop();
            this.web = null;
        }
        final Server tcp = this.tcp;
        if (tcp != null && tcp.isRunning(false)) {
            tcp.stop();
            this.tcp = null;
        }
        final Server pg = this.pg;
        if (pg != null && pg.isRunning(false)) {
            pg.stop();
            this.pg = null;
        }
    }
    
    public boolean isRunning(final boolean b) {
        return this.service.isRunning(b);
    }
    
    public void stop() {
        this.started = false;
        if (this.service != null) {
            this.service.stop();
        }
    }
    
    public String getURL() {
        return this.service.getURL();
    }
    
    public int getPort() {
        return this.service.getPort();
    }
    
    @Override
    public void run() {
        try {
            this.service.listen();
        }
        catch (final Exception ex) {
            DbException.traceThrowable(ex);
        }
    }
    
    public void setShutdownHandler(final ShutdownHandler shutdownHandler) {
        this.shutdownHandler = shutdownHandler;
    }
    
    @Override
    public void shutdown() {
        if (this.shutdownHandler != null) {
            this.shutdownHandler.shutdown();
        }
        else {
            this.stopAll();
        }
    }
    
    public Service getService() {
        return this.service;
    }
    
    public static void openBrowser(final String s) throws Exception {
        try {
            final String lowerEnglish = StringUtils.toLowerEnglish(Utils.getProperty("os.name", "linux"));
            final Runtime runtime = Runtime.getRuntime();
            String s2 = Utils.getProperty("h2.browser", null);
            if (s2 == null) {
                try {
                    s2 = System.getenv("BROWSER");
                }
                catch (final SecurityException ex) {}
            }
            if (s2 != null) {
                if (s2.startsWith("call:")) {
                    Utils.callStaticMethod(s2.substring("call:".length()), s);
                }
                else if (s2.contains("%url")) {
                    final String[] arraySplit = StringUtils.arraySplit(s2, ',', false);
                    for (int i = 0; i < arraySplit.length; ++i) {
                        arraySplit[i] = StringUtils.replaceAll(arraySplit[i], "%url", s);
                    }
                    runtime.exec(arraySplit);
                }
                else if (lowerEnglish.contains("windows")) {
                    runtime.exec(new String[] { "cmd.exe", "/C", s2, s });
                }
                else {
                    runtime.exec(new String[] { s2, s });
                }
                return;
            }
            try {
                final Class<?> forName = Class.forName("java.awt.Desktop");
                final Boolean b = (Boolean)forName.getMethod("isDesktopSupported", (Class[])new Class[0]).invoke(null, new Object[0]);
                final URI uri = new URI(s);
                if (b) {
                    forName.getMethod("browse", URI.class).invoke(forName.getMethod("getDesktop", (Class[])new Class[0]).invoke(null, new Object[0]), uri);
                    return;
                }
            }
            catch (final Exception ex2) {}
            if (lowerEnglish.contains("windows")) {
                runtime.exec(new String[] { "rundll32", "url.dll,FileProtocolHandler", s });
            }
            else if (lowerEnglish.contains("mac") || lowerEnglish.contains("darwin")) {
                Runtime.getRuntime().exec(new String[] { "open", s });
            }
            else {
                final String[] array = { "xdg-open", "chromium", "google-chrome", "firefox", "mozilla-firefox", "mozilla", "konqueror", "netscape", "opera", "midori" };
                boolean b2 = false;
                final String[] array2 = array;
                final int length = array2.length;
                int j = 0;
                while (j < length) {
                    final String s3 = array2[j];
                    try {
                        runtime.exec(new String[] { s3, s });
                        b2 = true;
                    }
                    catch (final Exception ex3) {
                        ++j;
                        continue;
                    }
                    break;
                }
                if (!b2) {
                    throw new Exception("Browser detection failed, and java property 'h2.browser' and environment variable BROWSER are not set to a browser executable.");
                }
            }
        }
        catch (final Exception ex4) {
            throw new Exception("Failed to start a browser to open the URL " + s + ": " + ex4.getMessage());
        }
    }
    
    public static void startWebServer(final Connection connection) throws SQLException {
        startWebServer(connection, false);
    }
    
    public static void startWebServer(final Connection connection, final boolean b) throws SQLException {
        final WebServer webServer = new WebServer();
        String[] array;
        if (b) {
            array = new String[] { "-webPort", "0", "-properties", "null" };
        }
        else {
            array = new String[] { "-webPort", "0" };
        }
        final Server web = new Server(webServer, array);
        web.start();
        final Server shutdownHandler = new Server();
        shutdownHandler.web = web;
        webServer.setShutdownHandler(shutdownHandler);
        final String addSession = webServer.addSession(connection);
        try {
            openBrowser(addSession);
            while (!webServer.isStopped()) {
                Thread.sleep(1000L);
            }
        }
        catch (final Exception ex) {}
    }
}
