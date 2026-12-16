// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.server.web;

import java.io.IOException;
import java.util.Map;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import java.util.Properties;
import jakarta.servlet.http.HttpServletResponse;
import java.net.UnknownHostException;
import java.net.InetAddress;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Enumeration;
import jakarta.servlet.ServletConfig;
import java.util.ArrayList;
import jakarta.servlet.http.HttpServlet;

public class JakartaWebServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;
    private transient WebServer server;
    
    public void init() {
        final ServletConfig servletConfig = this.getServletConfig();
        final Enumeration initParameterNames = servletConfig.getInitParameterNames();
        final ArrayList list = new ArrayList();
        while (initParameterNames.hasMoreElements()) {
            String s = initParameterNames.nextElement().toString();
            final String initParameter = servletConfig.getInitParameter(s);
            if (!s.startsWith("-")) {
                s = "-" + s;
            }
            list.add(s);
            if (initParameter.length() > 0) {
                list.add(initParameter);
            }
        }
        final String[] array = list.toArray(new String[0]);
        (this.server = new WebServer()).setAllowChunked(false);
        this.server.init(array);
    }
    
    public void destroy() {
        this.server.stop();
    }
    
    private boolean allow(final HttpServletRequest httpServletRequest) {
        if (this.server.getAllowOthers()) {
            return true;
        }
        final String remoteAddr = httpServletRequest.getRemoteAddr();
        try {
            return InetAddress.getByName(remoteAddr).isLoopbackAddress();
        }
        catch (final UnknownHostException | NoClassDefFoundError unknownHostException | NoClassDefFoundError) {
            return false;
        }
    }
    
    private String getAllowedFile(final HttpServletRequest httpServletRequest, final String s) {
        if (!this.allow(httpServletRequest)) {
            return "notAllowed.jsp";
        }
        if (s.length() == 0) {
            return "index.do";
        }
        return s;
    }
    
    public void doGet(final HttpServletRequest httpServletRequest, final HttpServletResponse httpServletResponse) throws IOException {
        httpServletRequest.setCharacterEncoding("utf-8");
        String s = httpServletRequest.getPathInfo();
        if (s == null) {
            httpServletResponse.sendRedirect(httpServletRequest.getRequestURI() + "/");
            return;
        }
        if (s.startsWith("/")) {
            s = s.substring(1);
        }
        final String allowedFile = this.getAllowedFile(httpServletRequest, s);
        final Properties properties = new Properties();
        final Enumeration attributeNames = httpServletRequest.getAttributeNames();
        while (attributeNames.hasMoreElements()) {
            final String string = attributeNames.nextElement().toString();
            properties.put(string, httpServletRequest.getAttribute(string).toString());
        }
        final Enumeration parameterNames = httpServletRequest.getParameterNames();
        while (parameterNames.hasMoreElements()) {
            final String string2 = parameterNames.nextElement().toString();
            properties.put(string2, httpServletRequest.getParameter(string2));
        }
        WebSession session = null;
        final String property = properties.getProperty("jsessionid");
        if (property != null) {
            session = this.server.getSession(property);
        }
        final WebApp webApp = new WebApp(this.server);
        webApp.setSession(session, properties);
        final String header = httpServletRequest.getHeader("if-modified-since");
        final String scheme = httpServletRequest.getScheme();
        final StringBuilder append = new StringBuilder(scheme).append("://").append(httpServletRequest.getServerName());
        final int serverPort = httpServletRequest.getServerPort();
        if ((serverPort != 80 || !scheme.equals("http")) && (serverPort != 443 || !scheme.equals("https"))) {
            append.append(':').append(serverPort);
        }
        final String processRequest = webApp.processRequest(allowedFile, new NetworkConnectionInfo(append.append(httpServletRequest.getContextPath()).toString(), httpServletRequest.getRemoteAddr(), httpServletRequest.getRemotePort()));
        final WebSession session2 = webApp.getSession();
        final String mimeType = webApp.getMimeType();
        final boolean cache = webApp.getCache();
        if (cache && this.server.getStartDateTime().equals(header)) {
            httpServletResponse.setStatus(304);
            return;
        }
        byte[] bytes = this.server.getFile(processRequest);
        if (bytes == null) {
            httpServletResponse.sendError(404);
            bytes = ("File not found: " + processRequest).getBytes(StandardCharsets.UTF_8);
        }
        else {
            if (session2 != null && processRequest.endsWith(".jsp")) {
                bytes = PageParser.parse(new String(bytes, StandardCharsets.UTF_8), session2.map).getBytes(StandardCharsets.UTF_8);
            }
            httpServletResponse.setContentType(mimeType);
            if (!cache) {
                httpServletResponse.setHeader("Cache-Control", "no-cache");
            }
            else {
                httpServletResponse.setHeader("Cache-Control", "max-age=10");
                httpServletResponse.setHeader("Last-Modified", this.server.getStartDateTime());
            }
        }
        if (bytes != null) {
            httpServletResponse.getOutputStream().write(bytes);
        }
    }
    
    public void doPost(final HttpServletRequest httpServletRequest, final HttpServletResponse httpServletResponse) throws IOException {
        this.doGet(httpServletRequest, httpServletResponse);
    }
}
