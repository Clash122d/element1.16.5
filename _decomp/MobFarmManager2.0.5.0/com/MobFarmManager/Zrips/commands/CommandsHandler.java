// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.commands;

import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.net.URL;
import java.net.URISyntaxException;
import java.util.Collection;
import java.net.URLClassLoader;
import net.Zrips.CMILib.Container.PageInfo;
import java.util.Iterator;
import org.bukkit.ChatColor;
import java.util.Arrays;
import java.lang.reflect.Method;
import java.lang.annotation.Annotation;
import org.bukkit.Bukkit;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.Messages.CMIMessages;
import net.Zrips.CMILib.Locale.LC;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.ArrayList;
import com.MobFarmManager.Zrips.MFM;
import java.util.Map;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.List;
import org.bukkit.command.CommandExecutor;

public class CommandsHandler implements CommandExecutor
{
    private static final String label = "mfm";
    private static String packagePath;
    private static final List<String> hidenCommands;
    public static int stage;
    public static String msg;
    public HashMap<Player, Boolean> muteList;
    Map<String, Integer> CommandList;
    private List<Class<?>> CommandClasses;
    protected MFM plugin;
    
    static {
        CommandsHandler.packagePath = "";
        hidenCommands = new ArrayList<String>();
        CommandsHandler.stage = 0;
        CommandsHandler.msg = "";
    }
    
    public CommandsHandler(final MFM plugin) {
        this.muteList = new HashMap<Player, Boolean>();
        this.CommandList = new HashMap<String, Integer>();
        this.CommandClasses = new ArrayList<Class<?>>();
        this.plugin = plugin;
        CommandsHandler.packagePath = String.valueOf(this.getClass().getPackage().getName()) + ".list";
        this.fillCommands();
    }
    
    public boolean onCommand(final CommandSender commandSender, final Command command, final String str, final String[] array) {
        if (array.length == 0) {
            return this.help(commandSender, 1);
        }
        if ((array.length == 1 || array.length == 2) && (array[0].equalsIgnoreCase("?") || array[0].equalsIgnoreCase("help"))) {
            int int1 = 1;
            if (array.length == 2) {
                try {
                    int1 = Integer.parseInt(array[1]);
                }
                catch (final NumberFormatException ex) {
                    LC.info_UseInteger.sendMessage((Object)commandSender, new Object[0]);
                    return true;
                }
            }
            if (int1 < 1) {
                int1 = 1;
            }
            return this.help(commandSender, int1);
        }
        final String lowerCase = array[0].toLowerCase();
        final Cmd cmdClass = getCmdClass(lowerCase);
        if (cmdClass == null || CommandsHandler.stage != 0) {
            if (CommandsHandler.stage != 0 && !CommandsHandler.msg.isEmpty()) {
                CMIMessages.consoleMessage(CommandsHandler.msg);
            }
            LC.info_NoCommand.sendMessage((Object)commandSender, new Object[0]);
            return true;
        }
        if (!hasCommandPermission(commandSender, lowerCase)) {
            if (commandSender instanceof Player) {
                final RawMessage rawMessage = new RawMessage();
                rawMessage.addText(LC.info_NoPermission.getLocale(new Object[0])).addHover("&2" + str + ".command." + lowerCase);
                rawMessage.show(commandSender);
                LC.info_NoPermission.sendMessage((Object)Bukkit.getServer().getConsoleSender(), new Object[0]);
            }
            else {
                LC.info_NoPermission.sendMessage((Object)commandSender, new Object[0]);
            }
            return true;
        }
        final String[] reduceArgs = reduceArgs(array);
        if (reduceArgs.length > 0 && reduceArgs[reduceArgs.length - 1].equals("?")) {
            this.sendUsage(commandSender, lowerCase);
            return true;
        }
        Method[] methods;
        for (int length = (methods = cmdClass.getClass().getMethods()).length, i = 0; i < length; ++i) {
            final Method method = methods[i];
            if (method.isAnnotationPresent(CAnnotation.class)) {
                final CAnnotation cAnnotation = method.getAnnotation(CAnnotation.class);
                if (commandSender instanceof Player) {
                    final int[] regVar = cAnnotation.regVar();
                    final ArrayList list = new ArrayList();
                    boolean b = true;
                    int[] array2;
                    for (int length2 = (array2 = regVar).length, j = 0; j < length2; ++j) {
                        final int k = array2[j];
                        if (k < 0) {
                            b = false;
                        }
                        list.add(k);
                    }
                    final int length3 = reduceArgs.length;
                    boolean b2 = true;
                    if (list.contains(666)) {
                        LC.info_FromConsole.sendMessage((Object)commandSender, new Object[0]);
                        return true;
                    }
                    if (list.contains(-length3)) {
                        b2 = false;
                    }
                    if (list.contains(length3)) {
                        b2 = true;
                    }
                    if (list.contains(-100) && length3 == 0) {
                        b2 = false;
                    }
                    if (b && !list.contains(length3)) {
                        b2 = false;
                    }
                    if (!b2) {
                        this.sendUsage(commandSender, cmdClass.getClass().getSimpleName(), false);
                        return true;
                    }
                }
                else {
                    final int[] consoleVar = cAnnotation.consoleVar();
                    final ArrayList list2 = new ArrayList();
                    boolean b3 = true;
                    int[] array3;
                    for (int length4 = (array3 = consoleVar).length, l = 0; l < length4; ++l) {
                        final int m = array3[l];
                        if (m < 0) {
                            b3 = false;
                        }
                        list2.add(m);
                    }
                    final int length5 = reduceArgs.length;
                    boolean b4 = true;
                    if (list2.contains(666)) {
                        LC.info_Ingame.sendMessage((Object)commandSender, new Object[0]);
                        return true;
                    }
                    if (list2.contains(-length5)) {
                        b4 = false;
                    }
                    if (list2.contains(length5)) {
                        b4 = true;
                    }
                    if (list2.contains(-100) && length5 == 0) {
                        b4 = false;
                    }
                    if (b3 && !list2.contains(length5)) {
                        b4 = false;
                    }
                    if (!b4) {
                        this.sendUsage(commandSender, cmdClass.getClass().getSimpleName(), false);
                        return true;
                    }
                }
            }
        }
        if (!cmdClass.perform(this.plugin, commandSender, reduceArgs)) {
            this.sendUsage(commandSender, lowerCase, false);
        }
        return true;
    }
    
    private static String[] reduceArgs(final String[] original) {
        if (original.length <= 1) {
            return new String[0];
        }
        return Arrays.copyOfRange(original, 1, original.length);
    }
    
    private static boolean hasCommandPermission(final CommandSender commandSender, final String str) {
        return !(commandSender instanceof Player) || commandSender.hasPermission("mfm.command.*") || commandSender.hasPermission("mfm.command." + str);
    }
    
    private String getUsage(final String s) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.plugin.getLM().getMessage("command.help.output.CommandColor", new Object[0]));
        sb.append('/').append("mfm").append(' ');
        sb.append(s);
        sb.append(this.plugin.getLM().getMessage("command.help.output.VariableColor", new Object[0]));
        final String string = "command." + s + ".help.args";
        if (this.plugin.getLM().containsKey(string)) {
            sb.append(' ');
            sb.append(this.plugin.getLM().getMessage(string, new Object[0]));
        }
        return sb.toString();
    }
    
    public void sendUsage(final CommandSender commandSender, final String s) {
        this.sendUsage(commandSender, s, true);
    }
    
    public void sendUsage(final CommandSender commandSender, final String str, final boolean b) {
        this.plugin.sendMessage(commandSender, (ChatColor.YELLOW + this.plugin.getLM().getMessage("command.help.output.usage", new Object[0])).replace("%usage%", this.getUsage(str)));
        this.plugin.sendMessage(commandSender, ChatColor.YELLOW + "* " + this.plugin.getLM().getMessage("command." + str + ".help.info", new Object[0]));
        if (b && this.plugin.getLM().containsKey("command." + str + ".help.explanation")) {
            if (this.plugin.getLM().isString("command." + str + ".help.explanation")) {
                this.plugin.sendMessage(commandSender, ChatColor.YELLOW + " * " + this.plugin.getLM().getMessage("command." + str + ".help.explanation", new Object[0]));
            }
            else {
                final Iterator<String> iterator = this.plugin.getLM().getMessageList("command." + str + ".help.explanation", new Object[0]).iterator();
                while (iterator.hasNext()) {
                    this.plugin.sendMessage(commandSender, ChatColor.YELLOW + " * " + iterator.next());
                }
            }
        }
    }
    
    protected boolean help(final CommandSender commandSender, final int i) {
        final Map<String, Integer> getCommands = this.GetCommands(commandSender);
        if (getCommands.size() == 0) {
            LC.info_NoPermission.sendMessage((Object)commandSender, new Object[0]);
            return true;
        }
        this.plugin.sendMessage(commandSender, this.plugin.getLM().getMessage("command.help.output.title", new Object[0]));
        final Map<String, Integer> sort = sort(getCommands);
        final PageInfo pageInfo = new PageInfo(7, sort.size(), i) {
            public Boolean pageChange(final int n) {
                return CommandsHandler.this.help(commandSender, n);
            }
        };
        this.plugin.sendMessage(commandSender, this.plugin.getLM().getMessage("command.help.output.page", "[1]", i, "[2]", pageInfo.getTotalPages()));
        int n = -1;
        for (final Map.Entry entry : sort.entrySet()) {
            if (++n > pageInfo.getEnd()) {
                break;
            }
            if (!pageInfo.isInRange(n)) {
                continue;
            }
            this.plugin.sendMessage(commandSender, String.valueOf(this.getUsage((String)entry.getKey())) + " - " + this.plugin.getLM().getMessage("command." + (String)entry.getKey() + ".help.info", new Object[0]));
        }
        pageInfo.autoPagination(commandSender, "/mfm ?", (String)null);
        return true;
    }
    
    public static List<String> getClassesFromPackage(final String obj) {
        final ArrayList list = new ArrayList();
        try {
            URL[] urLs;
            for (int length = (urLs = ((URLClassLoader)MFM.class.getClassLoader()).getURLs()).length, i = 0; i < length; ++i) {
                final URL url = urLs[i];
                try {
                    list.addAll(getClassesInSamePackageFromJar(obj, url.toURI().getPath()));
                }
                catch (final URISyntaxException ex) {}
            }
        }
        catch (final NullPointerException ex2) {
            throw new ClassNotFoundException(String.valueOf(obj) + " does not appear to be a valid package (Null pointer exception)");
        }
        return list;
    }
    
    private static List<String> getClassesInSamePackageFromJar(String replace, final String name) {
        JarFile jarFile = null;
        final ArrayList list = new ArrayList();
        try {
            jarFile = new JarFile(name);
            final Enumeration<JarEntry> entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                final String name2 = entries.nextElement().getName();
                replace = replace.replace(".", "/");
                if (name2 != null && name2.endsWith(".class") && name2.startsWith(replace)) {
                    String replace2 = name2.replace(replace, "").replace(".class", "").replace("/", "");
                    if (replace2.contains("$")) {
                        replace2 = replace2.split("\\$")[0];
                    }
                    list.add(replace2);
                }
            }
        }
        catch (final Exception ex) {}
        finally {
            if (jarFile != null) {
                try {
                    jarFile.close();
                }
                catch (final Exception ex2) {}
            }
        }
        if (jarFile != null) {
            try {
                jarFile.close();
            }
            catch (final Exception ex3) {}
        }
        return list;
    }
    
    public Map<String, Integer> GetCommands(final CommandSender commandSender) {
        final HashMap hashMap = new HashMap();
        for (final Map.Entry entry : this.CommandList.entrySet()) {
            if (commandSender != null && !hasCommandPermission(commandSender, (String)entry.getKey())) {
                continue;
            }
            hashMap.put(entry.getKey(), entry.getValue());
        }
        return hashMap;
    }
    
    public Map<String, Integer> fillCommands() {
        List<String> classesFromPackage = new ArrayList<String>();
        final HashMap hashMap = new HashMap();
        try {
            classesFromPackage = getClassesFromPackage(CommandsHandler.packagePath);
        }
        catch (final ClassNotFoundException ex) {
            ex.printStackTrace();
        }
        for (final String key : classesFromPackage) {
            final Class<?> class1 = getClass(key);
            if (class1 != null) {
                hashMap.put(key, class1);
            }
        }
        for (final Map.Entry entry : hashMap.entrySet()) {
            Method[] methods;
            for (int length = (methods = ((Class)entry.getValue()).getMethods()).length, i = 0; i < length; ++i) {
                final Method method = methods[i];
                if (method.isAnnotationPresent(CAnnotation.class)) {
                    this.CommandClasses.add((Class<?>)entry.getValue());
                }
                if (method.isAnnotationPresent(CAnnotation.class)) {
                    final String s = (String)entry.getKey();
                    if (!CommandsHandler.hidenCommands.contains(s.toLowerCase())) {
                        this.CommandList.put(s, method.getAnnotation(CAnnotation.class).priority());
                        break;
                    }
                }
            }
        }
        return this.CommandList;
    }
    
    private static Class<?> getClass(final String s) {
        Class<?> forName = null;
        try {
            forName = Class.forName(String.valueOf(CommandsHandler.packagePath) + "." + s.toLowerCase());
        }
        catch (final Throwable t) {}
        return forName;
    }
    
    private static Cmd getCmdClass(final String s) {
        Cmd cmd = null;
        try {
            final Class<?> forName = Class.forName(String.valueOf(CommandsHandler.packagePath) + "." + s.toLowerCase());
            if (Cmd.class.isAssignableFrom(forName)) {
                cmd = (Cmd)forName.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
        }
        catch (final Throwable t) {}
        return cmd;
    }
    
    private static Map<String, Integer> sort(final Map<String, Integer> map) {
        final LinkedList list = new LinkedList((Collection<? extends E>)map.entrySet());
        Collections.sort((List<Object>)list, (Comparator<? super Object>)new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(final Map.Entry<String, Integer> entry, final Map.Entry<String, Integer> entry2) {
                return entry.getValue().compareTo(entry2.getValue());
            }
        });
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (final Map.Entry entry : list) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }
    
    public List<Class<?>> getCommandClasses() {
        return this.CommandClasses;
    }
    
    public String getLabel() {
        return "mfm";
    }
}
