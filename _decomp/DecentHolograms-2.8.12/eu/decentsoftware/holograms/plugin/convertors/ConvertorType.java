// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.convertors;

import lombok.Generated;
import eu.decentsoftware.holograms.plugin.convertors.impl.HologramsConvertor;
import eu.decentsoftware.holograms.plugin.convertors.impl.HolographicDisplaysConvertor;
import eu.decentsoftware.holograms.plugin.convertors.impl.GHoloConverter;
import eu.decentsoftware.holograms.plugin.convertors.impl.FutureHologramsConverter;
import eu.decentsoftware.holograms.plugin.convertors.impl.CMIConverter;
import eu.decentsoftware.holograms.api.convertor.IConvertor;
import java.util.Arrays;
import java.util.Collections;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Locale;
import java.util.List;

public enum ConvertorType
{
    CMI(true, "CMI", new String[0]), 
    FUTURE_HOLOGRAMS(true, "FutureHolograms", new String[] { "fh", "fholograms" }), 
    GHOLO(false, "GHolo", new String[] { "gh" }), 
    HOLOGRAPHIC_DISPLAYS(false, "HolographicDisplays", new String[] { "hd" }), 
    HOLOGRAMS(true, "Holograms", new String[0]);
    
    private final String name;
    private final List<String> aliases;
    private final boolean limited;
    
    @Nullable
    public static ConvertorType fromString(final String alias) {
        for (final ConvertorType convertorType : values()) {
            if (convertorType.getName().equalsIgnoreCase(alias) || convertorType.getAliases().contains(alias.toLowerCase(Locale.ROOT))) {
                return convertorType;
            }
        }
        return null;
    }
    
    private ConvertorType(final boolean limited, final String name, final String[] aliases) {
        this.limited = limited;
        this.name = name;
        this.aliases = ((aliases == null) ? Collections.emptyList() : Arrays.asList(aliases));
    }
    
    @Nullable
    public IConvertor getConvertor() {
        switch (this.ordinal()) {
            case 0: {
                return new CMIConverter();
            }
            case 1: {
                return new FutureHologramsConverter();
            }
            case 2: {
                return new GHoloConverter();
            }
            case 3: {
                return new HolographicDisplaysConvertor();
            }
            case 4: {
                return new HologramsConvertor();
            }
            default: {
                return null;
            }
        }
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public List<String> getAliases() {
        return this.aliases;
    }
    
    @Generated
    public boolean isLimited() {
        return this.limited;
    }
}
