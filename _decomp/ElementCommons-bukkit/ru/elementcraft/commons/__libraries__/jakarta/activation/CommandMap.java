// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

import java.util.WeakHashMap;
import java.util.Map;

public abstract class CommandMap
{
    private static CommandMap defaultCommandMap;
    private static Map<ClassLoader, CommandMap> map;
    
    protected CommandMap() {
    }
    
    public static synchronized CommandMap getDefaultCommandMap() {
        if (CommandMap.defaultCommandMap != null) {
            return CommandMap.defaultCommandMap;
        }
        final ClassLoader tccl = SecuritySupport.getContextClassLoader();
        CommandMap def = CommandMap.map.get(tccl);
        if (def == null) {
            def = new MailcapCommandMap();
            CommandMap.map.put(tccl, def);
        }
        return def;
    }
    
    public static synchronized void setDefaultCommandMap(final CommandMap commandMap) {
        final SecurityManager security = System.getSecurityManager();
        if (security != null) {
            try {
                security.checkSetFactory();
            }
            catch (final SecurityException ex) {
                final ClassLoader cl = CommandMap.class.getClassLoader();
                if (cl == null || cl.getParent() == null || cl != commandMap.getClass().getClassLoader()) {
                    throw ex;
                }
            }
        }
        CommandMap.map.remove(SecuritySupport.getContextClassLoader());
        CommandMap.defaultCommandMap = commandMap;
    }
    
    public abstract CommandInfo[] getPreferredCommands(final String p0);
    
    public CommandInfo[] getPreferredCommands(final String mimeType, final DataSource ds) {
        return this.getPreferredCommands(mimeType);
    }
    
    public abstract CommandInfo[] getAllCommands(final String p0);
    
    public CommandInfo[] getAllCommands(final String mimeType, final DataSource ds) {
        return this.getAllCommands(mimeType);
    }
    
    public abstract CommandInfo getCommand(final String p0, final String p1);
    
    public CommandInfo getCommand(final String mimeType, final String cmdName, final DataSource ds) {
        return this.getCommand(mimeType, cmdName);
    }
    
    public abstract DataContentHandler createDataContentHandler(final String p0);
    
    public DataContentHandler createDataContentHandler(final String mimeType, final DataSource ds) {
        return this.createDataContentHandler(mimeType);
    }
    
    public String[] getMimeTypes() {
        return null;
    }
    
    static {
        CommandMap.defaultCommandMap = null;
        CommandMap.map = new WeakHashMap<ClassLoader, CommandMap>();
    }
}
