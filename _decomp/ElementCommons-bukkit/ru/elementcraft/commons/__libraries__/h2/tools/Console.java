// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.server.ShutdownHandler;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class Console extends Tool implements ShutdownHandler
{
    Server web;
    private Server tcp;
    private Server pg;
    boolean isWindows;
    
    public static void main(final String... array) throws SQLException {
        Console console;
        try {
            console = (Console)Utils.newInstance("ru.elementcraft.commons.__libraries__.h2.tools.GUIConsole", new Object[0]);
        }
        catch (final Exception | NoClassDefFoundError exception | NoClassDefFoundError) {
            console = new Console();
        }
        console.runTool(array);
    }
    
    @Override
    public void runTool(final String... array) throws SQLException {
        this.isWindows = Utils.getProperty("os.name", "").startsWith("Windows");
        boolean b = false;
        boolean b2 = false;
        boolean b3 = false;
        boolean b4 = false;
        boolean b5 = false;
        boolean b6 = true;
        final boolean b7 = array != null && array.length > 0;
        String s = null;
        String s2 = null;
        String s3 = null;
        String s4 = null;
        boolean b8 = false;
        boolean b9 = false;
        String s5 = "";
        String str = "";
        boolean b10 = false;
        boolean b11 = false;
        for (int n = 0; array != null && n < array.length; ++n) {
            final String s6 = array[n];
            if (s6 != null) {
                if ("-?".equals(s6) || "-help".equals(s6)) {
                    this.showUsage();
                    return;
                }
                if ("-url".equals(s6)) {
                    b6 = false;
                    s2 = array[++n];
                }
                else if ("-driver".equals(s6)) {
                    s = array[++n];
                }
                else if ("-user".equals(s6)) {
                    s3 = array[++n];
                }
                else if ("-password".equals(s6)) {
                    s4 = array[++n];
                }
                else if (s6.startsWith("-web")) {
                    if ("-web".equals(s6)) {
                        b6 = false;
                        b3 = true;
                    }
                    else if ("-webAllowOthers".equals(s6)) {
                        b11 = true;
                    }
                    else if ("-webExternalNames".equals(s6)) {
                        ++n;
                    }
                    else if (!"-webDaemon".equals(s6)) {
                        if (!"-webSSL".equals(s6)) {
                            if ("-webPort".equals(s6)) {
                                ++n;
                            }
                            else {
                                this.showUsageAndThrowUnsupportedOption(s6);
                            }
                        }
                    }
                }
                else if ("-tool".equals(s6)) {
                    b6 = false;
                    b3 = true;
                    b4 = true;
                }
                else if ("-browser".equals(s6)) {
                    b6 = false;
                    b3 = true;
                    b5 = true;
                }
                else if (s6.startsWith("-tcp")) {
                    if ("-tcp".equals(s6)) {
                        b6 = false;
                        b = true;
                    }
                    else if (!"-tcpAllowOthers".equals(s6)) {
                        if (!"-tcpDaemon".equals(s6)) {
                            if (!"-tcpSSL".equals(s6)) {
                                if ("-tcpPort".equals(s6)) {
                                    ++n;
                                }
                                else if ("-tcpPassword".equals(s6)) {
                                    s5 = array[++n];
                                }
                                else if ("-tcpShutdown".equals(s6)) {
                                    b6 = false;
                                    b8 = true;
                                    str = array[++n];
                                }
                                else if ("-tcpShutdownForce".equals(s6)) {
                                    b9 = true;
                                }
                                else {
                                    this.showUsageAndThrowUnsupportedOption(s6);
                                }
                            }
                        }
                    }
                }
                else if (s6.startsWith("-pg")) {
                    if ("-pg".equals(s6)) {
                        b6 = false;
                        b2 = true;
                    }
                    else if (!"-pgAllowOthers".equals(s6)) {
                        if (!"-pgDaemon".equals(s6)) {
                            if ("-pgPort".equals(s6)) {
                                ++n;
                            }
                            else {
                                this.showUsageAndThrowUnsupportedOption(s6);
                            }
                        }
                    }
                }
                else if ("-properties".equals(s6)) {
                    ++n;
                }
                else if (!"-trace".equals(s6)) {
                    if ("-ifExists".equals(s6)) {
                        b10 = true;
                    }
                    else if ("-baseDir".equals(s6)) {
                        ++n;
                    }
                    else {
                        this.showUsageAndThrowUnsupportedOption(s6);
                    }
                }
            }
        }
        if (b6) {
            b3 = true;
            b4 = true;
            b5 = true;
            b = true;
            b2 = true;
        }
        if (b8) {
            this.out.println("Shutting down TCP Server at " + str);
            Server.shutdownTcpServer(str, s5, b9, false);
        }
        SQLException ex = null;
        boolean b12 = false;
        if (s2 != null) {
            Server.startWebServer(JdbcUtils.getConnection(s, s2, s3, s4));
        }
        if (b3) {
            try {
                (this.web = Server.createWebServer(array, b11 ? null : StringUtils.convertBytesToHex(MathUtils.secureRandomBytes(32)), !b10)).setShutdownHandler(this);
                this.web.start();
                if (b7) {
                    this.out.println(this.web.getStatus());
                }
                b12 = true;
            }
            catch (final SQLException ex2) {
                this.printProblem(ex2, this.web);
                ex = ex2;
            }
        }
        if (b4 && b12) {
            this.show();
        }
        if (b5 && this.web != null) {
            this.openBrowser(this.web.getURL());
        }
        if (b) {
            try {
                (this.tcp = Server.createTcpServer(array)).start();
                if (b7) {
                    this.out.println(this.tcp.getStatus());
                }
                this.tcp.setShutdownHandler(this);
            }
            catch (final SQLException ex3) {
                this.printProblem(ex3, this.tcp);
                if (ex == null) {
                    ex = ex3;
                }
            }
        }
        if (b2) {
            try {
                (this.pg = Server.createPgServer(array)).start();
                if (b7) {
                    this.out.println(this.pg.getStatus());
                }
            }
            catch (final SQLException ex4) {
                this.printProblem(ex4, this.pg);
                if (ex == null) {
                    ex = ex4;
                }
            }
        }
        if (ex != null) {
            this.shutdown();
            throw ex;
        }
    }
    
    void show() {
    }
    
    private void printProblem(final Exception ex, final Server server) {
        if (server == null) {
            ex.printStackTrace();
        }
        else {
            this.out.println(server.getStatus());
            this.out.println("Root cause: " + ex.getMessage());
        }
    }
    
    @Override
    public void shutdown() {
        if (this.web != null && this.web.isRunning(false)) {
            this.web.stop();
            this.web = null;
        }
        if (this.tcp != null && this.tcp.isRunning(false)) {
            this.tcp.stop();
            this.tcp = null;
        }
        if (this.pg != null && this.pg.isRunning(false)) {
            this.pg.stop();
            this.pg = null;
        }
    }
    
    void openBrowser(final String s) {
        try {
            Server.openBrowser(s);
        }
        catch (final Exception ex) {
            this.out.println(ex.getMessage());
        }
    }
}
