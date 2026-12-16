// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.experience;

import lombok.NonNull;
import de.Keyle.MyPet.MyPetApi;
import java.util.HashMap;
import java.util.Map;
import de.Keyle.MyPet.api.util.service.Load;
import de.Keyle.MyPet.api.util.service.ServiceName;
import de.Keyle.MyPet.api.util.service.ServiceContainer;

@ServiceName("ExperienceCalculatorManager")
@Load(Load.State.OnEnable)
public class ExperienceCalculatorManager implements ServiceContainer
{
    protected Map<String, Class<? extends ExperienceCalculator>> calculators;
    protected ExperienceCalculator defaultCalculator;
    protected ExperienceCalculator calculator;
    protected ExperienceCache cache;
    
    public ExperienceCalculatorManager() {
        this.calculators = new HashMap<String, Class<? extends ExperienceCalculator>>();
        this.defaultCalculator = new DefaultExperienceCalculator();
        this.calculator = this.defaultCalculator;
    }
    
    @Override
    public boolean onEnable() {
        this.cache = MyPetApi.getServiceManager().getService((Class<? extends ExperienceCache>)ExperienceCache.class).get();
        return true;
    }
    
    public void switchCalculator(@NonNull String calculator) {
        if (calculator == null) {
            throw new NullPointerException("calculator is marked non-null but is null");
        }
        if (calculator == null) {
            calculator = "Default";
        }
        calculator = calculator.toLowerCase();
        if (!this.calculator.getIdentifier().toLowerCase().equals(calculator)) {
            if (this.calculators.containsKey(calculator)) {
                final Class<? extends ExperienceCalculator> calculatorClass = this.calculators.get(calculator);
                try {
                    final ExperienceCalculator newCalculator = (ExperienceCalculator)calculatorClass.newInstance();
                    if (newCalculator.isUsable()) {
                        this.calculator = newCalculator;
                    }
                }
                catch (final Throwable e) {
                    MyPetApi.getLogger().warning("There was an error loading the experience calculator. Please check your setup.");
                    MyPetApi.getLogger().warning("  " + e.getMessage());
                    this.calculator = this.defaultCalculator;
                }
            }
            else {
                this.calculator = this.defaultCalculator;
            }
            MyPetApi.getLogger().info("Exp calculation mode: " + this.calculator.getIdentifier());
        }
        this.cache.checkVersion(this.calculator);
    }
    
    @Override
    public void onDisable() {
        this.calculators.clear();
        this.calculator = null;
        this.cache = null;
    }
    
    public void registerCalculator(@NonNull final String id, @NonNull final Class<? extends ExperienceCalculator> calculatorClass) {
        if (id == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        if (calculatorClass == null) {
            throw new NullPointerException("calculatorClass is marked non-null but is null");
        }
        this.calculators.put(id.toLowerCase(), calculatorClass);
    }
    
    public ExperienceCalculator getDefaultCalculator() {
        return this.defaultCalculator;
    }
    
    public ExperienceCalculator getCalculator() {
        return this.calculator;
    }
}
