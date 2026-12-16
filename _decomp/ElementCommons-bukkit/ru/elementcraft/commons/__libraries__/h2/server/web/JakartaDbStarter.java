// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.server.web;

import java.sql.Statement;
import jakarta.servlet.ServletContext;
import java.sql.DriverManager;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.Driver;
import jakarta.servlet.ServletContextEvent;
import ru.elementcraft.commons.__libraries__.h2.tools.Server;
import java.sql.Connection;
import jakarta.servlet.ServletContextListener;

public class JakartaDbStarter implements ServletContextListener
{
    private Connection conn;
    private Server server;
    
    public void contextInitialized(final ServletContextEvent servletContextEvent) {
        try {
            Driver.load();
            final ServletContext servletContext = servletContextEvent.getServletContext();
            final String parameter = getParameter(servletContext, "db.url", "jdbc:h2:~/test");
            final String parameter2 = getParameter(servletContext, "db.user", "sa");
            final String parameter3 = getParameter(servletContext, "db.password", "sa");
            final String parameter4 = getParameter(servletContext, "db.tcpServer", null);
            if (parameter4 != null) {
                (this.server = Server.createTcpServer(StringUtils.arraySplit(parameter4, ' ', true))).start();
            }
            servletContext.setAttribute("connection", (Object)(this.conn = DriverManager.getConnection(parameter, parameter2, parameter3)));
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    private static String getParameter(final ServletContext servletContext, final String s, final String s2) {
        final String initParameter = servletContext.getInitParameter(s);
        return (initParameter == null) ? s2 : initParameter;
    }
    
    public Connection getConnection() {
        return this.conn;
    }
    
    public void contextDestroyed(final ServletContextEvent servletContextEvent) {
        try {
            final Statement statement = this.conn.createStatement();
            statement.execute("SHUTDOWN");
            statement.close();
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        try {
            this.conn.close();
        }
        catch (final Exception ex2) {
            ex2.printStackTrace();
        }
        if (this.server != null) {
            this.server.stop();
            this.server = null;
        }
    }
}
