// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dependencyChecker;

public class UnsatisfiedDependencyException extends RuntimeException
{
    PluginRequirement requirement;
    
    public UnsatisfiedDependencyException(final PluginRequirement requirement) {
        this.requirement = requirement;
    }
    
    @Override
    public String getMessage() {
        return "Requirement " + this.requirement + " not satisfied, current version: " + this.requirement.getProvidedVersion();
    }
}
