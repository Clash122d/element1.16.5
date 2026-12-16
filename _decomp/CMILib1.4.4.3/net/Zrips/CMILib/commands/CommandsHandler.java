// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.commands;

import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.lang.reflect.InvocationTargetException;
import net.Zrips.CMILib.Version.Version;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.net.URL;
import java.net.URISyntaxException;
import java.util.Collection;
import java.net.URLClassLoader;
import net.Zrips.CMILib.Container.PageInfo;
import java.util.Iterator;
import net.Zrips.CMILib.Colors.CMIChatColor;
import java.lang.reflect.Method;
import org.bukkit.command.ConsoleCommandSender;
import java.util.List;
import java.util.ArrayList;
import java.lang.annotation.Annotation;
import net.Zrips.CMILib.Container.CMIArray;
import net.Zrips.CMILib.Locale.Snd;
import net.Zrips.CMILib.Messages.CMIMessages;
import net.Zrips.CMILib.Locale.LC;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.CMILibConfig;
import net.Zrips.CMILib.Permissions.CMILPerm;
import org.bukkit.entity.Entity;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import net.Zrips.CMILib.Container.CMICommandSender;
import org.bukkit.command.CommandSender;
import net.Zrips.CMILib.CMILib;
import java.util.Map;
import org.bukkit.command.CommandExecutor;

public class CommandsHandler implements CommandExecutor
{
    public static final String label = "cmil";
    private static String packagePath;
    private static Map<String, CMICommand> commands;
    public static boolean enabledDebug;
    protected CMILib plugin;
    
    public CommandsHandler(final CMILib plugin) {
        this.plugin = plugin;
        CommandsHandler.packagePath = this.getClass().getPackage().getName() + ".list";
    }
    
    public Boolean performCMICommand(final CommandSender sender, final Class<?> command, final String... args) {
        final CMICommand cmd = getCommands().get(command.getSimpleName().toLowerCase());
        if (cmd == null) {
            return false;
        }
        return this.performCMICommand(sender, cmd, args);
    }
    
    public Boolean performCMICommand(final CommandSender sender, final CMICommand cmd, final String[] args) {
        if (cmd == null) {
            return false;
        }
        return cmd.getCmdClass().perform(this.plugin, new CMICommandSender(sender), args);
    }
    
    public Boolean performCMICommand(final CommandSender sender, final Class<?> command, final String args) {
        final CMICommand cmd = getCommands().get(command.getSimpleName().toLowerCase());
        if (cmd == null) {
            return false;
        }
        return this.performCMICommand(sender, cmd, args);
    }
    
    public Boolean performCMICommand(final CommandSender sender, final CMICommand cmd, final String args) {
        if (cmd == null) {
            return false;
        }
        final String[] ar = args.split(" ");
        return cmd.getCmdClass().perform(this.plugin, new CMICommandSender(sender), ar);
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String l, final String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("rmc")) {
            return false;
        }
        final CMICommandSender cmiSender = new CMICommandSender(sender);
        if (cmiSender.isCommandBlock()) {
            try {
                for (int i = 0; i < args.length; ++i) {
                    final String one = args[i];
                    final List<Entity> ent = Bukkit.selectEntities(sender, one.toLowerCase());
                    if (!ent.isEmpty()) {
                        if (one.equalsIgnoreCase("@p") || one.equalsIgnoreCase("@r")) {
                            args[i] = ent.get(0).getName();
                        }
                    }
                }
            }
            catch (final Throwable t) {}
        }
        if (!CMILPerm.command.hasPermission(cmiSender, false, 5000L)) {
            if (cmiSender.isPlayer()) {
                final boolean showPerm = CMILibConfig.permisionOnError || CMILPerm.permisiononerror.hasPermission(sender, false, 5000L);
                final RawMessage rm = new RawMessage();
                rm.addText(CMIMessages.getMsg(LC.info_NoPermission, new Object[0])).addHover(showPerm ? ("&2" + CMILPerm.command.getPermission()) : null);
                rm.show(sender);
            }
            final ConsoleCommandSender console = Bukkit.getServer().getConsoleSender();
            final Snd snd = new Snd().setSender(console).setTarget(sender);
            CMIMessages.sendMessage(console, CMIMessages.getMsg(LC.info_NoPlayerPermission, snd, "[permission]", CMILPerm.command.getPermission()), false);
            return false;
        }
        if (args.length == 0) {
            return this.help(cmiSender, 1);
        }
        if ((args.length == 1 || args.length == 2) && (args[0].equalsIgnoreCase("?") || args[0].equalsIgnoreCase("help"))) {
            if (!CMILibConfig.showMainHelpPage) {
                CMIMessages.sendMessage(cmiSender, LC.info_NoCommand, new Object[0]);
                return false;
            }
            int page = 1;
            if (args.length == 2) {
                try {
                    page = Integer.parseInt(args[1]);
                }
                catch (final NumberFormatException e) {
                    CMIMessages.sendMessage(cmiSender, CMIMessages.getMsg(LC.info_UseInteger, new Object[0]), false);
                    return true;
                }
            }
            if (page < 1) {
                page = 1;
            }
            return this.help(cmiSender, page);
        }
        else {
            String cmd = args[0].toLowerCase();
            Cmd cmdClass = this.getCmdClass(cmd);
            if (cmdClass == null) {
                cmdClass = this.getBestCmdmatch(cmd);
                if (cmdClass != null) {
                    String suffix = CMIArray.toString(args, 1);
                    if (!suffix.isEmpty()) {
                        suffix = " " + suffix;
                    }
                }
            }
            if (cmdClass == null) {
                CMIMessages.sendMessage(cmiSender, LC.info_NoCommand, new Object[0]);
                return false;
            }
            cmd = cmdClass.getClass().getSimpleName();
            if (!cmd.equalsIgnoreCase(args[0])) {
                final RawMessage rm2 = new RawMessage();
                final StringBuilder s = new StringBuilder();
                for (int j = 1; j < args.length; ++j) {
                    if (!s.toString().isEmpty()) {
                        s.append(" ");
                    }
                    s.append(args[j]);
                }
                rm2.addText(CMIMessages.getMsg(LC.info_cantFindCommand, "[%1]", args[0], "[%2]", cmd)).addHover(CMIMessages.getMsg(LC.info_Click, new Object[0])).addCommand(getLabel() + " " + cmd + " " + (Object)s);
                rm2.show(sender);
                if (CMILibConfig.isSimilarCommandPrevention) {
                    return false;
                }
            }
            if (!hasCommandPermission(cmiSender, cmd, 50L)) {
                if (cmiSender.isPlayer()) {
                    final CMICommand cm = getCommands().get(cmdClass.getClass().getSimpleName());
                    if (cm != null && !cm.getAnottation().redirectClass().equals(Void.class)) {
                        final Class<? extends Cmd> redirectClass = cm.getAnottation().redirectClass();
                        if (hasCommandPermission(cmiSender, redirectClass.getSimpleName(), 50L)) {
                            cmiSender.performCommand(getLabel() + " " + redirectClass.getSimpleName() + " " + CMIArray.toString(CMIArray.removeFirst(args)));
                            return true;
                        }
                    }
                    final boolean showPerm2 = CMILibConfig.permisionOnError || CMILPerm.permisiononerror.hasPermission(sender, false, 5000L);
                    final RawMessage rm3 = new RawMessage();
                    rm3.addText(CMIMessages.getMsg(LC.info_NoPermission, new Object[0])).addHover(showPerm2 ? ("&2cmil.command." + cmd) : null);
                    rm3.show(sender);
                    final ConsoleCommandSender console2 = Bukkit.getServer().getConsoleSender();
                    final Snd snd2 = new Snd().setSender(console2).setTarget(sender);
                    CMIMessages.sendMessage(console2, CMIMessages.getMsg(LC.info_NoPlayerPermission, snd2, "[permission]", "cmil.command." + cmd), false);
                }
                else {
                    CMIMessages.sendMessage(sender, CMIMessages.getMsg(LC.info_NoPermission, new Object[0]), false);
                }
                return false;
            }
            final String[] myArgs = CMIArray.removeFirst(args);
            if (myArgs.length > 0 && myArgs[myArgs.length - 1].equals("?")) {
                final CMICommand cm2 = getCommands().get(cmdClass.getClass().getSimpleName());
                if (cm2 == null || !cm2.getAnottation().ignoreHelpPage()) {
                    this.sendUsage(cmiSender, cmd);
                    return false;
                }
            }
            for (final Method met : cmdClass.getClass().getMethods()) {
                if (met.isAnnotationPresent(CAnnotation.class)) {
                    final CAnnotation cs = met.getAnnotation(CAnnotation.class);
                    if (cmiSender.isPlayer()) {
                        final int[] regVar = cs.regVar();
                        final List<Integer> list = new ArrayList<Integer>();
                        boolean more = true;
                        for (final int one2 : regVar) {
                            if (one2 < 0) {
                                more = false;
                            }
                            list.add(one2);
                        }
                        final int size = myArgs.length;
                        boolean good = true;
                        if (list.contains(666)) {
                            CMIMessages.sendMessage(sender, LC.info_FromConsole, false);
                            return false;
                        }
                        if (list.contains(-size)) {
                            good = false;
                        }
                        if (list.contains(size)) {
                            good = true;
                        }
                        if (list.contains(-100) && size == 0) {
                            good = false;
                        }
                        if (more && !list.contains(size)) {
                            good = false;
                        }
                        if (!good) {
                            this.sendUsage(cmiSender, cmdClass.getClass().getSimpleName(), false);
                            return false;
                        }
                    }
                    else {
                        final int[] consoleVar = cs.consoleVar();
                        final List<Integer> list = new ArrayList<Integer>();
                        boolean more = true;
                        for (final int one2 : consoleVar) {
                            if (one2 < 0) {
                                more = false;
                            }
                            list.add(one2);
                        }
                        final int size = myArgs.length;
                        boolean good = true;
                        if (list.contains(666)) {
                            CMIMessages.sendMessage(sender, LC.info_Ingame, false);
                            return false;
                        }
                        if (list.contains(-size)) {
                            good = false;
                        }
                        if (list.contains(size)) {
                            good = true;
                        }
                        if (list.contains(-100) && size == 0) {
                            good = false;
                        }
                        if (more && !list.contains(size)) {
                            good = false;
                        }
                        if (!good) {
                            this.sendUsage(cmiSender, cmdClass.getClass().getSimpleName(), false);
                            return false;
                        }
                    }
                }
            }
            if (myArgs.length > 0) {
                myArgs[myArgs.length - 1] = myArgs[myArgs.length - 1].replace("<>-<>", "");
            }
            String ar = CMIArray.toString(myArgs, " ");
            ar = (ar.isEmpty() ? "" : (" " + ar));
            final Boolean back = cmdClass.perform(this.plugin, cmiSender, myArgs);
            if (back != null && !back) {
                this.sendUsage(cmiSender, cmd, false);
            }
            return back != null && back;
        }
    }
    
    public static boolean hasCommandPermission(final CMICommandSender sender, final String cmd, final Long delay) {
        return !sender.isPlayer() || CMILPerm.command_$1.hasPermission(sender, false, true, delay, "*") || CMILPerm.command_$1.hasPermission(sender, false, true, delay, cmd);
    }
    
    private String getUsage(final String cmd) {
        final String baseCmd = "cmil " + cmd;
        String cmdString = this.plugin.getLM().getMessage("command.help.output.cmdFormat", "[command]", baseCmd);
        final String key = "command." + cmd + ".help.args";
        if (this.plugin.getLM().containsKey(key) && !this.plugin.getLM().getMessage(key, new Object[0]).isEmpty()) {
            cmdString = cmdString.replace("[arguments]", " " + this.plugin.getLM().getMessage(key, new Object[0]));
        }
        else {
            cmdString = cmdString.replace("[arguments]", "");
        }
        return cmdString;
    }
    
    public void sendUsage(final CMICommandSender sender, final String cmd) {
        this.sendUsage(sender, cmd, true);
    }
    
    public void sendUsage(final CMICommandSender sender, final String cmd, final boolean explanation) {
        String message = CMIChatColor.YELLOW + this.plugin.getLM().getMessage("command.help.output.usage", new Object[0]);
        message = message.replace("%usage%", this.getUsage(cmd));
        CMIMessages.sendMessage(sender, message, false);
        CMIMessages.sendMessage(sender, this.plugin.getLM().getMessage("command.help.output.helpPageDescription", "[description]", this.plugin.getLM().getMessage("command." + cmd + ".help.info", new Object[0])), false);
        if (explanation && this.plugin.getLM().containsKey("command." + cmd + ".help.explanation")) {
            if (this.plugin.getLM().isString("command." + cmd + ".help.explanation")) {
                CMIMessages.sendMessage(sender, this.plugin.getLM().getMessage("command.help.output.explanation", "[explanation]", this.plugin.getLM().getMessage("command." + cmd + ".help.explanation", new Object[0])), false);
            }
            else {
                for (final String one : this.plugin.getLM().getMessageList("command." + cmd + ".help.explanation", new Object[0])) {
                    CMIMessages.sendMessage(sender, this.plugin.getLM().getMessage("command.help.output.explanation", "[explanation]", one), false);
                }
            }
        }
    }
    
    protected boolean help(final CMICommandSender sender, final int page) {
        Map<String, Integer> commands = getCommands(sender);
        if (commands.size() == 0) {
            CMIMessages.sendMessage(sender, LC.info_NoPermission.getLocale(new Object[0]), false);
            return true;
        }
        if (!CMILibConfig.CommandSorting) {
            commands = sort(commands);
        }
        final PageInfo pi = new PageInfo(7, commands.size(), page);
        CMIMessages.sendMessage(sender, this.plugin.getLM().getMessage("command.help.output.title", new Object[0]), false);
        int i = -1;
        for (final Map.Entry<String, Integer> one : commands.entrySet()) {
            if (++i > pi.getEnd()) {
                break;
            }
            if (!pi.isInRange(i)) {
                continue;
            }
            String message = this.plugin.getLM().getMessage("command.help.output.cmdInfoFormat", new Object[0]);
            message = message.replace("[command]", this.getUsage(one.getKey()));
            message = message.replace("[description]", this.plugin.getLM().getMessage("command." + one.getKey() + ".help.info", new Object[0]));
            CMIMessages.sendMessage(sender, message, false);
        }
        pi.ShowPagination(sender, "/cmil ?");
        return true;
    }
    
    public static List<String> getClassesFromPackage(final String pckgname) throws ClassNotFoundException {
        final List<String> result = new ArrayList<String>();
        try {
            for (final URL jarURL : ((URLClassLoader)CMILib.class.getClassLoader()).getURLs()) {
                try {
                    result.addAll(getClassesInSamePackageFromJar(pckgname, jarURL.toURI().getPath()));
                }
                catch (final URISyntaxException ex) {}
            }
        }
        catch (final NullPointerException x) {
            throw new ClassNotFoundException(pckgname + " does not appear to be a valid package (Null pointer exception)");
        }
        return result;
    }
    
    private static List<String> getClassesInSamePackageFromJar(String packageName, final String jarPath) {
        JarFile jarFile = null;
        final List<String> listOfCommands = new ArrayList<String>();
        try {
            jarFile = new JarFile(jarPath);
            final Enumeration<JarEntry> en = jarFile.entries();
            while (en.hasMoreElements()) {
                final JarEntry entry = en.nextElement();
                final String entryName = entry.getName();
                packageName = packageName.replace(".", "/");
                if (entryName != null && entryName.endsWith(".class") && entryName.startsWith(packageName)) {
                    String name = entryName.replace(packageName, "").replace(".class", "").replace("/", "");
                    if (name.contains("$")) {
                        name = name.split("\\$")[0];
                    }
                    listOfCommands.add(name);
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
        return listOfCommands;
    }
    
    public static Map<String, Integer> getCommands(final CMICommandSender sender) {
        final Map<String, Integer> temp = new TreeMap<String, Integer>();
        for (final Map.Entry<String, CMICommand> cmd : CommandsHandler.commands.entrySet()) {
            if (cmd.getValue().getAnottation().hidden()) {
                continue;
            }
            if (cmd.getValue().getAnottation().test()) {
                continue;
            }
            if (cmd.getValue().getEnabled() != null && !cmd.getValue().getEnabled()) {
                continue;
            }
            if (cmd.getValue().getEnabled() == null) {
                cmd.getValue().setEnabled(true);
            }
            if (sender != null && !hasCommandPermission(sender, cmd.getKey(), 5000L)) {
                continue;
            }
            temp.put(cmd.getKey(), cmd.getValue().getAnottation().priority());
        }
        return temp;
    }
    
    public void fillCommands() {
        List<String> lm = new ArrayList<String>();
        final HashMap<String, Class<?>> classes = new HashMap<String, Class<?>>();
        try {
            lm = getClassesFromPackage(CommandsHandler.packagePath);
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
        }
        for (final String one : lm) {
            final Class<?> newclass = getClass(one);
            if (newclass != null) {
                classes.put(one, newclass);
            }
        }
        for (final Map.Entry<String, Class<?>> OneClass : classes.entrySet()) {
            for (final Method met : OneClass.getValue().getMethods()) {
                Label_0326: {
                    if (met.isAnnotationPresent(CAnnotation.class)) {
                        final String cmd = OneClass.getKey();
                        try {
                            if (Cmd.class.isAssignableFrom(OneClass.getValue())) {
                                final Cmd cmdClass = OneClass.getValue().getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                                final CMICommand cmiCommand = new CMICommand(cmdClass, cmd, met.getAnnotation(CAnnotation.class));
                                if (cmiCommand.getAnottation().test() && !Version.isTestServer()) {
                                    break Label_0326;
                                }
                                CommandsHandler.commands.put(cmd.toLowerCase(), cmiCommand);
                            }
                        }
                        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e2) {
                            Bukkit.getConsoleSender().sendMessage("!!! " + cmd);
                            e2.printStackTrace();
                        }
                        break;
                    }
                }
            }
        }
    }
    
    private static Class<?> getClass(final String cmd) {
        Class<?> nmsClass = null;
        if (cmd.toLowerCase().contains("notfinished")) {
            return null;
        }
        try {
            nmsClass = Class.forName(CommandsHandler.packagePath + "." + cmd.toLowerCase());
        }
        catch (final Exception e) {
            CMIMessages.consoleMessage("&cFailed to load " + cmd.toLowerCase() + " command!");
            e.printStackTrace();
        }
        return nmsClass;
    }
    
    private Cmd getCmdClass(final String cmdName) {
        final CMICommand cmd = CommandsHandler.commands.get(cmdName.toLowerCase());
        Cmd cmdClass = null;
        if (cmd != null) {
            if (cmd.getAnottation().test() && !Version.isTestServer()) {
                return null;
            }
            if (cmd.getEnabled() != null && !cmd.getEnabled()) {
                CMIMessages.consoleMessage("&5Someone tried to use command for disabled module (" + cmd.getName() + ")");
                return null;
            }
            if (cmd.getEnabled() == null) {
                cmd.setEnabled(true);
            }
            cmdClass = cmd.getCmdClass();
        }
        return cmdClass;
    }
    
    private Cmd getBestCmdmatch(final String cmdName) {
        if (CMILibConfig.SimilarCommandChecker > 0) {
            Cmd bestMatch = null;
            int value = cmdName.length() * 2;
            for (final Map.Entry<String, CMICommand> one : CommandsHandler.commands.entrySet()) {
                final int d = distance(one.getKey(), cmdName);
                if (d > value) {
                    continue;
                }
                value = d;
                bestMatch = one.getValue().getCmdClass();
                if (value == 1) {
                    break;
                }
            }
            if (bestMatch != null) {
                final double matchPercentage = 100.0 - value * 100.0 / bestMatch.getClass().getSimpleName().length();
                if (CMILibConfig.SimilarCommandChecker <= matchPercentage) {
                    return bestMatch;
                }
            }
        }
        return null;
    }
    
    public static int distance(String a, String b) {
        a = a.toLowerCase();
        b = b.toLowerCase();
        final int[] costs = new int[b.length() + 1];
        for (int j = 0; j < costs.length; ++j) {
            costs[j] = j;
        }
        for (int i = 1; i <= a.length(); ++i) {
            costs[0] = i;
            int nw = i - 1;
            for (int k = 1; k <= b.length(); ++k) {
                final int cj = Math.min(1 + Math.min(costs[k], costs[k - 1]), (a.charAt(i - 1) == b.charAt(k - 1)) ? nw : (nw + 1));
                nw = costs[k];
                costs[k] = cj;
            }
        }
        return costs[b.length()];
    }
    
    private static Map<String, Integer> sort(final Map<String, Integer> unsortMap) {
        final List<Map.Entry<String, Integer>> list = new LinkedList<Map.Entry<String, Integer>>(unsortMap.entrySet());
        Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(final Map.Entry<String, Integer> o1, final Map.Entry<String, Integer> o2) {
                return o1.getValue().compareTo(o2.getValue());
            }
        });
        final Map<String, Integer> sortedMap = new LinkedHashMap<String, Integer>();
        for (final Map.Entry<String, Integer> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }
    
    public static Map<String, CMICommand> getCommands() {
        return CommandsHandler.commands;
    }
    
    public static String getLabel() {
        return "cmil";
    }
    
    public static String getCommandPrefix(String command) {
        if (command.startsWith("/")) {
            command = command.substring(1);
        }
        if (command.startsWith(getLabel() + " ")) {
            command = command.substring(getLabel().length() + 1);
        }
        return getLabel() + " " + command;
    }
    
    static {
        CommandsHandler.packagePath = "";
        CommandsHandler.commands = new TreeMap<String, CMICommand>();
        CommandsHandler.enabledDebug = true;
    }
}
