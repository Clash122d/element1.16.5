// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.items;

import eu.decentsoftware.holograms.api.utils.reflect.ReflectionUtil;
import java.util.HashMap;
import lombok.Generated;
import eu.decentsoftware.holograms.api.utils.reflect.Version;
import java.util.Optional;
import java.util.function.Function;
import eu.decentsoftware.holograms.libs.xseries.XMaterial;
import eu.decentsoftware.holograms.api.utils.Common;
import org.bukkit.Material;
import eu.decentsoftware.holograms.api.utils.reflect.ReflectMethod;
import java.util.Map;

public final class DecentMaterial
{
    private static final Map<String, String> MATERIAL_ALIASES;
    private static final ReflectMethod MATERIAL_IS_ITEM_METHOD;
    
    public static Material parseMaterial(final String materialName) {
        final Material materialFromAliases = Material.getMaterial((String)DecentMaterial.MATERIAL_ALIASES.get(Common.removeSpacingChars(materialName).toLowerCase()));
        if (materialFromAliases != null) {
            return materialFromAliases;
        }
        final Optional<XMaterial> xMaterialOptional = XMaterial.matchXMaterial(materialName);
        return xMaterialOptional.map((Function<? super XMaterial, ? extends Material>)XMaterial::parseMaterial).orElse(null);
    }
    
    public static boolean isItem(final Material material) {
        if (Version.afterOrEqual(13)) {
            return DecentMaterial.MATERIAL_IS_ITEM_METHOD.invoke(material, new Object[0]);
        }
        return DecentMaterial.MATERIAL_IS_ITEM_METHOD.invokeStatic(material.getId()) != null;
    }
    
    @Generated
    private DecentMaterial() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        MATERIAL_ALIASES = new HashMap<String, String>();
        for (final Material material : Material.values()) {
            DecentMaterial.MATERIAL_ALIASES.put(Common.removeSpacingChars(material.name()).toLowerCase(), material.name());
        }
        if (Version.before(13)) {
            MATERIAL_IS_ITEM_METHOD = new ReflectMethod(ReflectionUtil.getNMSClass("Item"), "getById", (Class<?>[])new Class[] { Integer.TYPE });
        }
        else {
            MATERIAL_IS_ITEM_METHOD = new ReflectMethod(Material.class, "isItem", (Class<?>[])new Class[0]);
        }
    }
}
