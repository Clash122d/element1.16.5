// 
// Decompiled by Procyon v0.6.0
// 

package buscript;

import buscript.util.FileTools;
import org.bukkit.plugin.EventExecutor;
import org.bukkit.plugin.RegisteredListener;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;
import org.bukkit.event.EventPriority;
import java.io.Reader;
import java.io.FileReader;
import org.bukkit.entity.Player;
import java.lang.reflect.InvocationTargetException;
import org.mozilla.javascript.Function;
import java.lang.reflect.Member;
import org.mozilla.javascript.FunctionObject;
import java.lang.reflect.Method;
import org.bukkit.ChatColor;
import java.io.IOException;
import org.bukkit.plugin.RegisteredServiceProvider;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.Listener;
import org.mozilla.javascript.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import net.milkbowl.vault.chat.Chat;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.permission.Permission;
import org.mozilla.javascript.Scriptable;
import org.bukkit.plugin.Plugin;

public class Buscript
{
    public static final String NULL = "!!NULL";
    private String target;
    private Plugin plugin;
    private Scriptable global;
    private Permission permissions;
    private Economy economy;
    private Chat chat;
    private File scriptFolder;
    private File scriptFile;
    private FileConfiguration scriptConfig;
    private Map<String, String> scriptCache;
    private List<Map<String, Object>> delayedReplacements;
    private final List<StringReplacer> stringReplacers;
    private Map<String, Object> metaData;
    boolean runTasks;
    Map<String, List<Map<String, Object>>> delayedScripts;
    
    public Buscript(final Plugin plugin) {
        this(plugin, "plugin");
    }
    
    public Buscript(final Plugin plugin, final String pluginScriptName) {
        this.target = null;
        this.scriptCache = new HashMap<String, String>();
        this.delayedReplacements = null;
        this.stringReplacers = new ArrayList<StringReplacer>();
        this.metaData = new HashMap<String, Object>();
        this.runTasks = true;
        this.delayedScripts = new HashMap<String, List<Map<String, Object>>>();
        this.plugin = plugin;
        this.registerStringReplacer(new TargetReplacer(this, null));
        this.scriptFolder = new File(plugin.getDataFolder(), "scripts");
        if (!this.getScriptFolder().exists()) {
            this.getScriptFolder().mkdirs();
        }
        final Context cx = Context.enter();
        try {
            (this.global = cx.initStandardObjects()).put("server", this.global, plugin.getServer());
            this.global.put(pluginScriptName, this.global, plugin);
            this.global.put("metaData", this.global, this.metaData);
            this.global.put("NULL", this.global, "!!NULL");
        }
        finally {
            Context.exit();
        }
        Context.exit();
        this.addScriptMethods(new DefaultFunctions(this));
        this.setupVault();
        plugin.getServer().getPluginManager().registerEvents((Listener)new VaultListener(this), plugin);
        this.initData();
        final ScriptTask scriptTask = new ScriptTask(this);
        scriptTask.start();
        plugin.getServer().getPluginManager().registerEvents((Listener)new BuscriptListener(this), plugin);
    }
    
    private void initData() {
        this.scriptFile = new File(this.getScriptFolder(), "scripts.bin");
        this.scriptConfig = (FileConfiguration)YamlConfiguration.loadConfiguration(this.scriptFile);
        final ConfigurationSection scripts = this.scriptConfig.getConfigurationSection("scripts");
        if (scripts != null) {
            for (final String player : scripts.getKeys(false)) {
                final List<Map<String, Object>> playerScripts = new ArrayList<Map<String, Object>>();
                this.delayedScripts.put(player, playerScripts);
                for (final Object scriptObj : scripts.getList(player)) {
                    if (scriptObj instanceof Map) {
                        final Map scriptMap = (Map)scriptObj;
                        final Map<String, Object> script = new HashMap<String, Object>(2);
                        for (final Object keyObj : scriptMap.keySet()) {
                            if (keyObj.toString().equals("time")) {
                                try {
                                    script.put(keyObj.toString(), Long.valueOf(scriptMap.get(keyObj).toString()));
                                }
                                catch (final NumberFormatException e) {
                                    this.getPlugin().getLogger().warning("Script data error, time reset");
                                    script.put(keyObj.toString(), 0);
                                }
                            }
                            else {
                                script.put(keyObj.toString(), scriptMap.get(keyObj));
                            }
                        }
                        playerScripts.add(script);
                    }
                }
            }
        }
    }
    
    void setupVault() {
        if (this.getPlugin().getServer().getPluginManager().getPlugin("Vault") == null) {
            return;
        }
        final RegisteredServiceProvider<Permission> permissionProvider = (RegisteredServiceProvider<Permission>)this.getPlugin().getServer().getServicesManager().getRegistration((Class)Permission.class);
        if (permissionProvider != null) {
            this.permissions = (Permission)permissionProvider.getProvider();
        }
        final RegisteredServiceProvider<Economy> economyProvider = (RegisteredServiceProvider<Economy>)this.getPlugin().getServer().getServicesManager().getRegistration((Class)Economy.class);
        if (economyProvider != null) {
            this.economy = (Economy)economyProvider.getProvider();
        }
        final RegisteredServiceProvider<Chat> chatProvider = (RegisteredServiceProvider<Chat>)this.getPlugin().getServer().getServicesManager().getRegistration((Class)Chat.class);
        if (chatProvider != null) {
            this.chat = (Chat)chatProvider.getProvider();
        }
        this.updateVaultInGlobalScope();
    }
    
    void disableVault() {
        this.permissions = null;
        this.economy = null;
        this.chat = null;
        this.updateVaultInGlobalScope();
    }
    
    private void updateVaultInGlobalScope() {
        Context.enter();
        try {
            this.global.put("permissions", this.global, this.permissions);
            this.global.put("chat", this.global, this.chat);
            this.global.put("economy", this.global, this.economy);
        }
        finally {
            Context.exit();
        }
        Context.exit();
    }
    
    void saveData() {
        this.scriptConfig.set("scripts", (Object)this.delayedScripts);
        try {
            this.scriptConfig.save(this.scriptFile);
        }
        catch (final IOException e) {
            this.plugin.getLogger().warning("Could not save script data: " + e.getMessage());
        }
    }
    
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    public Scriptable getGlobalScope() {
        return this.global;
    }
    
    public Permission getPermissions() {
        return this.permissions;
    }
    
    public Economy getEconomy() {
        return this.economy;
    }
    
    public Chat getChat() {
        return this.chat;
    }
    
    public String getTarget() {
        return this.target;
    }
    
    public File getScriptFolder() {
        return this.scriptFolder;
    }
    
    public void setScriptFolder(final File folder) {
        if (!folder.isDirectory()) {
            throw new IllegalArgumentException("folder must be a directory!");
        }
        this.scriptFolder = folder;
    }
    
    public String stringReplace(final String string) {
        if (string == null) {
            throw new IllegalArgumentException("string must not be null");
        }
        String result = string;
        if (this.delayedReplacements != null) {
            for (final Map<String, Object> replacement : this.delayedReplacements) {
                final Object regex = replacement.get("regex");
                Object replace = replacement.get("replace");
                if (regex != null) {
                    if (replace == null) {
                        replace = "!!NULL";
                    }
                    result = result.replaceAll(regex.toString(), replace.toString());
                }
            }
        }
        else {
            for (final StringReplacer r : this.stringReplacers) {
                final String regex2 = r.getRegexString();
                if (regex2 == null) {
                    continue;
                }
                String replace2 = r.getReplacement();
                if (replace2 == null) {
                    replace2 = "!!NULL";
                }
                result = result.replaceAll(regex2, replace2);
            }
        }
        result = ChatColor.translateAlternateColorCodes('&', result);
        return result;
    }
    
    public void registerStringReplacer(final StringReplacer replacer) {
        final Iterator<StringReplacer> it = this.stringReplacers.iterator();
        while (it.hasNext()) {
            final StringReplacer r = it.next();
            if (r.getRegexString().equals(replacer.getRegexString())) {
                it.remove();
            }
        }
        this.stringReplacers.add(replacer);
    }
    
    public void addScriptMethod(final String name, final Method method, final Scriptable obj) {
        final FunctionObject scriptMethod = new FunctionObject(name, method, obj);
        this.global.put(name, this.global, scriptMethod);
    }
    
    public void addScriptMethods(final String[] names, final Scriptable obj) {
        Method[] declaredMethods;
        for (int length = (declaredMethods = obj.getClass().getDeclaredMethods()).length, i = 0; i < length; ++i) {
            final Method method = declaredMethods[i];
            for (final String name : names) {
                if (method.getName().equals(name)) {
                    this.addScriptMethod(name, method, obj);
                }
            }
        }
    }
    
    public void addScriptMethods(final Scriptable obj) {
        Method[] declaredMethods;
        for (int length = (declaredMethods = obj.getClass().getDeclaredMethods()).length, i = 0; i < length; ++i) {
            final Method method = declaredMethods[i];
            if (!method.getName().equals("getClassName")) {
                this.addScriptMethod(method.getName(), method, obj);
            }
        }
    }
    
    public void setScriptVariable(final String name, final Object object) {
        Context.enter();
        try {
            this.getGlobalScope().put(name, this.getGlobalScope(), object);
        }
        finally {
            Context.exit();
        }
        Context.exit();
    }
    
    public Object getScriptVariable(final String name) {
        Context.enter();
        try {
            return this.getGlobalScope().get(name, this.getGlobalScope());
        }
        finally {
            Context.exit();
        }
    }
    
    public <T> T getScriptVariable(final String name, final Class<T> type) {
        try {
            return type.cast(this.getScriptVariable(name));
        }
        catch (final ClassCastException e) {
            return null;
        }
        catch (final NullPointerException e2) {
            return null;
        }
    }
    
    public Object runScriptFunction(final Scriptable obj, final String functionName, final Object... args) throws InvocationTargetException, FunctionNotFoundException {
        final Object o = this.getScriptVariable(functionName);
        if (o.equals(Scriptable.NOT_FOUND)) {
            throw new FunctionNotFoundException("Variable '" + functionName + "' not found!");
        }
        if (o.equals(Context.getUndefinedValue())) {
            throw new FunctionNotFoundException("Variable '" + functionName + "' is undefined!");
        }
        if (o instanceof Function) {
            final Function f = (Function)o;
            final Context cx = Context.enter();
            try {
                return f.call(cx, this.getGlobalScope(), obj, args);
            }
            catch (final Exception e) {
                throw new InvocationTargetException(e);
            }
            finally {
                Context.exit();
            }
        }
        throw new FunctionNotFoundException("'" + functionName + "' is not a valid function!");
    }
    
    void executeDelayedScript(final File scriptFile, final List<Map<String, Object>> replacements, final Map<String, Object> data) {
        if (data != null) {
            this.metaData = data;
        }
        this.delayedReplacements = replacements;
        this.executeScript(scriptFile, null, null);
        this.delayedReplacements = null;
    }
    
    public void executeScript(final File scriptFile) {
        this.executeScript(scriptFile, null, null);
    }
    
    public void executeScript(final File scriptFile, final Player executor) {
        this.executeScript(scriptFile, null, executor);
    }
    
    public void executeScript(final File scriptFile, final String target) {
        this.executeScript(scriptFile, target, null);
    }
    
    public void executeScript(final File scriptFile, final String target, final Player executor) {
        this.target = target;
        this.runScript(scriptFile, executor);
        this.target = null;
        this.metaData.clear();
    }
    
    public void executeScript(final String script, final String source) {
        this.executeScript(script, source, null, null);
    }
    
    public void executeScript(final String script, final String source, final Player executor) {
        this.executeScript(script, source, null, executor);
    }
    
    public void executeScript(final String script, final String source, final String target) {
        this.executeScript(script, source, target, null);
    }
    
    public void executeScript(final String script, final String source, final String target, final Player executor) {
        this.target = target;
        this.runScript(script, source, executor);
        this.target = null;
        this.metaData.clear();
    }
    
    public void scheduleScript(final File scriptFile, final long delay) {
        this.scheduleScript(scriptFile, null, delay);
    }
    
    public void scheduleScript(final File scriptFile, String target, final long delay) {
        if (target == null) {
            target = "!!NULL";
        }
        List<Map<String, Object>> playerScripts = this.delayedScripts.get(target);
        if (playerScripts == null) {
            playerScripts = new ArrayList<Map<String, Object>>();
            this.delayedScripts.put(target, playerScripts);
        }
        final Map<String, Object> script = new HashMap<String, Object>(2);
        script.put("time", System.currentTimeMillis() + delay);
        script.put("file", scriptFile.toString());
        final List<Map<String, Object>> replacements = new ArrayList<Map<String, Object>>(this.stringReplacers.size());
        for (final StringReplacer r : this.stringReplacers) {
            final Map<String, Object> replacement = new HashMap<String, Object>(2);
            final String regex = r.getRegexString();
            if (regex != null) {
                replacement.put("regex", regex);
            }
            final String replace = r.getReplacement();
            if (replace != null) {
                replacement.put("replace", replace);
            }
            final String var = r.getGlobalVarName();
            if (var != null) {
                replacement.put("var", var);
            }
            replacements.add(replacement);
        }
        script.put("replacements", replacements);
        script.put("metaData", new HashMap(this.metaData));
        playerScripts.add(script);
        this.saveData();
    }
    
    void runScript(final String script, final String source, final Player executor) {
        this.setup();
        final Context cx = Context.enter();
        try {
            cx.evaluateString(this.getGlobalScope(), script, source, 1, null);
        }
        catch (final Exception e) {
            this.getPlugin().getLogger().warning("Error running script: " + e.getMessage());
            if (executor != null) {
                executor.sendMessage("Error running script: " + e.getMessage());
            }
        }
        finally {
            Context.exit();
        }
        Context.exit();
    }
    
    void runScript(final File script, final Player executor) {
        this.setup();
        final Context cx = Context.enter();
        try {
            Reader reader = null;
            try {
                reader = new FileReader(script);
                cx.evaluateReader(this.getGlobalScope(), reader, script.toString(), 1, null);
            }
            catch (final Exception e) {
                this.getPlugin().getLogger().warning("Error running script: " + e.getMessage());
                if (executor != null) {
                    executor.sendMessage("Error running script: " + e.getMessage());
                }
            }
            finally {
                if (reader != null) {
                    try {
                        reader.close();
                    }
                    catch (final IOException ex) {}
                }
            }
            if (reader != null) {
                try {
                    reader.close();
                }
                catch (final IOException ex2) {}
            }
        }
        finally {
            Context.exit();
        }
        Context.exit();
    }
    
    private void setup() {
        final Context cx = Context.enter();
        try {
            if (this.delayedReplacements != null) {
                for (final Map<String, Object> replacement : this.delayedReplacements) {
                    final Object var = replacement.get("var");
                    Object replace = replacement.get("replace");
                    if (var != null) {
                        if (replace == null) {
                            replace = "!!NULL";
                        }
                        this.global.put(var.toString(), this.global, replace);
                    }
                }
            }
            else {
                for (final StringReplacer r : this.stringReplacers) {
                    final String var2 = r.getGlobalVarName();
                    String replace2 = r.getReplacement();
                    if (var2 != null) {
                        if (replace2 == null) {
                            replace2 = "!!NULL";
                        }
                        this.global.put(var2, this.global, replace2);
                    }
                }
            }
            this.global.put("metaData", this.global, this.metaData);
        }
        finally {
            Context.exit();
        }
        Context.exit();
    }
    
    public void clearScheduledScripts(final String target) {
        this.delayedScripts.remove(target);
        this.saveData();
    }
    
    public void registerEventScript(final String eventClassName, final String priorityString, final File scriptFile) {
        final EventPriority priority = EventPriority.valueOf(priorityString.toUpperCase());
        if (priority == null) {
            this.getPlugin().getLogger().warning(String.valueOf(priorityString) + " is not a valid EventPriority!");
            return;
        }
        Class eventClass;
        try {
            eventClass = Class.forName(eventClassName);
        }
        catch (final ClassNotFoundException e) {
            this.getPlugin().getLogger().warning(e.getMessage());
            return;
        }
        if (!Event.class.isAssignableFrom(eventClass)) {
            this.getPlugin().getLogger().warning("Class must extend " + Event.class);
            return;
        }
        Method method;
        try {
            method = eventClass.getDeclaredMethod("getHandlerList", (Class[])new Class[0]);
        }
        catch (final NoSuchMethodException ignore) {
            this.getPlugin().getLogger().warning(String.valueOf(eventClass.getName()) + " cannot be listened for!");
            return;
        }
        if (method == null) {
            this.getPlugin().getLogger().warning(String.valueOf(eventClass.getName()) + " cannot be listened for!");
            return;
        }
        HandlerList handlerList = null;
        try {
            method.setAccessible(true);
            final Object handlerListObj = method.invoke(null, new Object[0]);
            if (handlerListObj == null || !(handlerListObj instanceof HandlerList)) {
                this.getPlugin().getLogger().warning(String.valueOf(eventClass.getName()) + " cannot be listened for!");
                return;
            }
            handlerList = (HandlerList)handlerListObj;
        }
        catch (final IllegalAccessException ignore2) {
            this.getPlugin().getLogger().warning(String.valueOf(eventClass.getName()) + " cannot be listened for!");
            return;
        }
        catch (final InvocationTargetException ignore3) {
            this.getPlugin().getLogger().warning(String.valueOf(eventClass.getName()) + " cannot be listened for!");
            return;
        }
        final Listener listener = (Listener)new DefaultListener();
        final EventExecutor eventExecutor = (EventExecutor)new DefaultEventExecutor(this, scriptFile.toString());
        final RegisteredListener registeredListener = new RegisteredListener(listener, eventExecutor, priority, this.getPlugin(), false);
        handlerList.register(registeredListener);
    }
    
    void cacheScript(final String fileName) {
        final File file = new File(fileName);
        if (!file.exists()) {
            try {
                file.createNewFile();
            }
            catch (final IOException e) {
                this.getPlugin().getLogger().warning(e.getMessage());
                return;
            }
        }
        this.scriptCache.put(fileName, FileTools.readFileAsString(file, this.plugin.getLogger()));
    }
    
    String getCachedScript(final String fileName) {
        String cached = this.scriptCache.get(fileName);
        if (cached == null) {
            this.cacheScript(fileName);
            cached = this.scriptCache.get(fileName);
        }
        return (cached != null) ? cached : "";
    }
    
    public void clearScriptCache() {
        this.scriptCache.clear();
    }
    
    private static class TargetReplacer implements StringReplacer
    {
        private Buscript buscript;
        
        private TargetReplacer(final Buscript buscript) {
            this.buscript = buscript;
        }
        
        @Override
        public String getRegexString() {
            return "%target%";
        }
        
        @Override
        public String getReplacement() {
            return this.buscript.getTarget();
        }
        
        @Override
        public String getGlobalVarName() {
            return "target";
        }
    }
}
