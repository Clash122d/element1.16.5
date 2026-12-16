// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands;

public class ArgumentFitnessResult
{
    public static ArgumentFitnessResult SUCCESS;
    public static ArgumentFitnessResult NOT_FIT;
    private ArgumentSet argumentSet;
    private Argument invalidArgument;
    private String invalidStringArgument;
    
    public ArgumentFitnessResult(final ArgumentSet argumentSet, final Argument invalidArgument, final String invalidStringArgument) {
        this.argumentSet = null;
        this.invalidArgument = null;
        this.invalidStringArgument = null;
        this.invalidArgument = invalidArgument;
        this.invalidStringArgument = invalidStringArgument;
        this.argumentSet = argumentSet;
    }
    
    public ArgumentFitnessResult() {
        this.argumentSet = null;
        this.invalidArgument = null;
        this.invalidStringArgument = null;
    }
    
    public boolean success() {
        return this.equals(ArgumentFitnessResult.SUCCESS);
    }
    
    public ArgumentSet getArgumentSet() {
        return this.argumentSet;
    }
    
    public Argument getInvalidArgument() {
        return this.invalidArgument;
    }
    
    public String getInvalidStringArgument() {
        return this.invalidStringArgument;
    }
    
    static {
        ArgumentFitnessResult.SUCCESS = new ArgumentFitnessResult();
        ArgumentFitnessResult.NOT_FIT = new ArgumentFitnessResult();
    }
}
