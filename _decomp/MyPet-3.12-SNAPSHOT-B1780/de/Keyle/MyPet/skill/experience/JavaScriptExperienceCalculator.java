// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skill.experience;

import org.mozilla.javascript.ScriptableObject;
import java.io.IOException;
import org.mozilla.javascript.ImporterTopLevel;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import de.Keyle.MyPet.api.Util;
import org.mozilla.javascript.EvaluatorException;
import de.Keyle.MyPet.api.exceptions.MyPetExperienceCalculatorInitException;
import org.mozilla.javascript.Context;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.MyPetApi;
import java.io.File;
import de.Keyle.MyPet.api.skill.experience.ExperienceCalculator;

public class JavaScriptExperienceCalculator implements ExperienceCalculator
{
    protected JavaScriptExperience jsExp;
    protected boolean isUsable;
    protected File scriptFile;
    
    public JavaScriptExperienceCalculator() {
        this.jsExp = null;
        this.isUsable = false;
        this.scriptFile = new File(MyPetApi.getPlugin().getDataFolder().getPath(), "exp.js");
        if (!new File(MyPetApi.getPlugin().getDataFolder(), "rhino.jar").exists() && !new File(MyPetApi.getPlugin().getDataFolder(), "rhino-1.7.9.jar").exists() && !new File(MyPetApi.getPlugin().getDataFolder(), "rhino-1.7.10.jar").exists() && !new File(MyPetApi.getPlugin().getDataFolder(), "rhino-1.7.15.jar").exists()) {
            MyPetApi.getLogger().warning("rhino.jar is missing. Please download it here (https://github.com/mozilla/rhino/releases) and put it into the MyPet folder.");
            return;
        }
        if (!new File(MyPetApi.getPlugin().getDataFolder(), "exp.js").exists()) {
            MyPetApi.getLogger().warning("exp.js file is missing.");
            return;
        }
        this.initScriptEngine();
    }
    
    @Override
    public boolean isUsable() {
        return this.isUsable;
    }
    
    @Override
    public double getExpByLevel(final MyPet myPet, final int level) {
        if (level <= 1) {
            return 0.0;
        }
        try {
            return this.jsExp.getExpByLevel(level, myPet.getPetType().name(), myPet.getWorldGroup());
        }
        catch (final Exception e) {
            MyPetApi.getLogger().warning("This error appeared because your Levelscript (exp.js) caused an error.");
            MyPetApi.getLogger().warning("   " + e.getLocalizedMessage());
            e.printStackTrace();
            this.isUsable = false;
            return 0.0;
        }
    }
    
    private void initScriptEngine() {
        try {
            final Context cx = Context.enter();
            this.jsExp = new JavaScriptExperience(cx);
            if (!(this.isUsable = this.jsExp.init())) {
                Context.exit();
            }
        }
        catch (final EvaluatorException e) {
            throw new MyPetExperienceCalculatorInitException(e.getMessage());
        }
    }
    
    @Override
    public long getVersion() {
        return Util.getSha256FromFile(this.scriptFile);
    }
    
    @Override
    public String getIdentifier() {
        return "JavaScript";
    }
    
    class JavaScriptExperience
    {
        Context cx;
        Scriptable scope;
        private Function getExpByLevel;
        
        public JavaScriptExperience(final Context cx) {
            this.getExpByLevel = null;
            final ScriptableObject scriptable = (ScriptableObject)new ImporterTopLevel(cx);
            final Scriptable scope = cx.initStandardObjects(scriptable);
            try {
                String content = Util.readFileAsString(JavaScriptExperienceCalculator.this.scriptFile.getAbsolutePath());
                content = "function print(msg) {\n  java.lang.System.out.println('[MyPet][JS] ' + msg);\n}\n\n" + content;
                cx.evaluateString(scope, content, "exp.js", 0, (Object)null);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
            this.cx = cx;
            this.scope = scope;
        }
        
        public boolean init() {
            if (!this.scope.has("getExpByLevel", this.scope)) {
                MyPetApi.getLogger().warning("Your levelscript (exp.js) lacks the \"getExpByLevel(level, info)\" function.");
                return false;
            }
            this.getExpByLevel = (Function)this.scope.get("getExpByLevel", this.scope);
            return true;
        }
        
        public double getExpByLevel(final int level, final String name, final String worldgroup) {
            return ((Number)this.getExpByLevel.call(this.cx, this.scope, this.scope, new Object[] { level, name, worldgroup })).doubleValue();
        }
    }
}
