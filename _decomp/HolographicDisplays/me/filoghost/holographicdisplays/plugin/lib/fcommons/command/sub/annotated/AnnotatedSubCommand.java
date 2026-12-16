// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.annotated;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommand;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.ConfigurableCommandProperties;

public abstract class AnnotatedSubCommand extends ConfigurableCommandProperties implements SubCommand
{
    private int displayPriority;
    private String description;
    
    protected AnnotatedElement getAnnotatedElement() {
        return null;
    }
    
    public <T extends Annotation> T getAnnotation(final Class<T> annotationClass) {
        final AnnotatedElement annotatedElement = this.getAnnotatedElement();
        if (annotatedElement == null) {
            return null;
        }
        return annotatedElement.getAnnotation(annotationClass);
    }
    
    protected void readPropertiesFromAnnotations() {
        final AnnotatedElement annotatedElement = this.getAnnotatedElement();
        if (annotatedElement == null) {
            return;
        }
        final Name name = annotatedElement.getAnnotation(Name.class);
        if (name != null) {
            this.setName(name.value());
        }
        final Permission permission = annotatedElement.getAnnotation(Permission.class);
        if (permission != null) {
            this.setPermission(permission.value());
        }
        final PermissionMessage permissionMessage = annotatedElement.getAnnotation(PermissionMessage.class);
        if (permissionMessage != null) {
            this.setPermissionMessage(permissionMessage.value());
        }
        final UsageArgs usage = annotatedElement.getAnnotation(UsageArgs.class);
        if (usage != null) {
            this.setUsageArgs(usage.value());
        }
        final MinArgs minArgs = annotatedElement.getAnnotation(MinArgs.class);
        if (minArgs != null) {
            this.setMinArgs(minArgs.value());
        }
        final DisplayPriority displayPriority = annotatedElement.getAnnotation(DisplayPriority.class);
        if (displayPriority != null) {
            this.setDisplayPriority(displayPriority.value());
        }
        final Description description = annotatedElement.getAnnotation(Description.class);
        if (description != null) {
            this.setDescription(description.value());
        }
    }
    
    public int getDisplayPriority() {
        return this.displayPriority;
    }
    
    public void setDisplayPriority(final int displayPriority) {
        this.displayPriority = displayPriority;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String description) {
        this.description = description;
    }
}
