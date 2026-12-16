// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;

public class MappingContextImpl implements MappingContext
{
    private final String path;
    private final TypeInformation typeInformation;
    private final ConvertErrorRecorder errorRecorder;
    
    protected MappingContextImpl(@NotNull final String path, @NotNull final TypeInformation typeInformation, @NotNull final ConvertErrorRecorder errorRecorder) {
        this.path = path;
        this.typeInformation = typeInformation;
        this.errorRecorder = errorRecorder;
    }
    
    @NotNull
    public static MappingContextImpl createRoot(@NotNull final TypeInformation typeInformation, @NotNull final ConvertErrorRecorder errorRecorder) {
        return new MappingContextImpl("", typeInformation, errorRecorder);
    }
    
    @NotNull
    @Override
    public MappingContext createChild(@NotNull final String subPath, @NotNull final TypeInformation typeInformation) {
        if (this.path.isEmpty()) {
            return new MappingContextImpl(subPath, typeInformation, this.errorRecorder);
        }
        return new MappingContextImpl(this.path + "." + subPath, typeInformation, this.errorRecorder);
    }
    
    @NotNull
    @Override
    public TypeInformation getTypeInformation() {
        return this.typeInformation;
    }
    
    @NotNull
    @Override
    public String createDescription() {
        return "Path: '" + this.path + "', type: '" + this.typeInformation.getType() + "'";
    }
    
    @Override
    public void registerError(@NotNull final String reason) {
        this.errorRecorder.setHasError("At path '" + this.path + "': " + reason);
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "[" + this.createDescription() + "]";
    }
}
