// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement;

import javax.script.ScriptException;
import java.util.logging.Level;
import com.extendedclip.deluxemenus.utils.DebugLevel;
import com.extendedclip.deluxemenus.menu.MenuHolder;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.ServicePriority;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.Bukkit;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.NashornScriptEngineFactory;
import javax.script.ScriptEngineManager;
import org.bukkit.plugin.ServicesManager;
import javax.script.ScriptEngineFactory;

public class JavascriptRequirement extends Requirement
{
    private final ScriptEngineFactory factory;
    private final ServicesManager manager;
    private static ScriptEngineManager engine;
    private final String expression;
    
    public JavascriptRequirement(final String expression) {
        this.factory = new NashornScriptEngineFactory();
        this.manager = Bukkit.getServer().getServicesManager();
        this.expression = expression;
        if (JavascriptRequirement.engine == null) {
            if (this.manager.isProvidedFor((Class)ScriptEngineManager.class)) {
                final RegisteredServiceProvider provider = this.manager.getRegistration((Class)ScriptEngineManager.class);
                JavascriptRequirement.engine = (ScriptEngineManager)provider.getProvider();
            }
            else {
                JavascriptRequirement.engine = new ScriptEngineManager();
                this.manager.register((Class)ScriptEngineManager.class, (Object)JavascriptRequirement.engine, (Plugin)DeluxeMenus.getInstance(), ServicePriority.Highest);
            }
            JavascriptRequirement.engine.registerEngineName("JavaScript", this.factory);
            JavascriptRequirement.engine.put("BukkitServer", Bukkit.getServer());
        }
    }
    
    @Override
    public boolean evaluate(final MenuHolder holder) {
        final String exp = holder.setPlaceholders(this.expression);
        try {
            JavascriptRequirement.engine.put("BukkitPlayer", holder.getViewer());
            final Object result = JavascriptRequirement.engine.getEngineByName("JavaScript").eval(exp);
            if (!(result instanceof Boolean)) {
                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Requirement javascript <" + this.expression + "> is invalid and does not return a boolean!");
                return false;
            }
            return (boolean)result;
        }
        catch (final ScriptException | NullPointerException exception) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Error in requirement javascript syntax - " + this.expression);
            DeluxeMenus.printStacktrace("Error in requirement javascript syntax - " + this.expression, (Throwable)exception);
            return false;
        }
    }
}
