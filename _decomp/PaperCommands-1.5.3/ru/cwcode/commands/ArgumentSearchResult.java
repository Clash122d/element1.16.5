// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands;

import ru.cwcode.commands.arguments.ExactStringArg;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import java.util.List;

public class ArgumentSearchResult
{
    List<ArgumentFitnessResult> notValid;
    @Nullable
    ArgumentSet founded;
    @Nullable
    String errorMessage;
    
    public ArgumentSearchResult() {
        this.notValid = new ArrayList<ArgumentFitnessResult>();
        this.founded = null;
        this.errorMessage = null;
    }
    
    public ArgumentSearchResult founded(final ArgumentSet set) {
        this.founded = set;
        return this;
    }
    
    @Nullable
    public String getErrorMessage() {
        return this.errorMessage;
    }
    
    public void add(final ArgumentFitnessResult fitnessResult) {
        if (fitnessResult.getArgumentSet() == null) {
            return;
        }
        if (fitnessResult.getInvalidArgument() instanceof ExactStringArg) {
            return;
        }
        this.notValid.add(fitnessResult);
    }
    
    public boolean isFounded() {
        return this.getFounded() != null;
    }
    
    public boolean canShowDetailedHelp() {
        return !this.notValid.isEmpty();
    }
    
    public List<ArgumentFitnessResult> getInvalidResults() {
        return this.notValid;
    }
    
    public ArgumentSet getFounded() {
        return this.founded;
    }
    
    public ArgumentSearchResult error(final ArgumentSet set, final String errorMessage) {
        this.founded = set;
        this.errorMessage = errorMessage;
        return this;
    }
}
