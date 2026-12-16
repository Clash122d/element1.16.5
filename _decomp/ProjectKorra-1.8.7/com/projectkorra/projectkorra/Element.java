// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import org.bukkit.ChatColor;
import org.bukkit.plugin.Plugin;
import java.util.Map;

public class Element
{
    private static final Map<String, Element> ALL_ELEMENTS;
    public static final Element AIR;
    public static final Element WATER;
    public static final Element EARTH;
    public static final Element FIRE;
    public static final Element CHI;
    public static final Element AVATAR;
    public static final SubElement FLIGHT;
    public static final SubElement SPIRITUAL;
    public static final SubElement BLOOD;
    public static final SubElement HEALING;
    public static final SubElement ICE;
    public static final SubElement PLANT;
    public static final SubElement LAVA;
    public static final SubElement METAL;
    public static final SubElement SAND;
    public static final SubElement LIGHTNING;
    public static final SubElement COMBUSTION;
    private static final Element[] ELEMENTS;
    private static final SubElement[] SUB_ELEMENTS;
    private static final Element[] MAIN_ELEMENTS;
    private final String name;
    private final ElementType type;
    private final Plugin plugin;
    protected ChatColor color;
    protected ChatColor subColor;
    
    public Element(final String name) {
        this(name, ElementType.BENDING, (Plugin)ProjectKorra.plugin);
    }
    
    public Element(final String name, final ElementType type) {
        this(name, type, (Plugin)ProjectKorra.plugin);
    }
    
    public Element(final String name, final ElementType type, final Plugin plugin) {
        this.name = name;
        this.type = type;
        this.plugin = plugin;
        Element.ALL_ELEMENTS.put(name.toLowerCase(), this);
    }
    
    public static Element getElement(final String name) {
        if (name == null) {
            return null;
        }
        return Element.ALL_ELEMENTS.get(name.toLowerCase());
    }
    
    public static Element[] getAllElements() {
        final List<Element> ae = new ArrayList<Element>(Arrays.asList(getMainElements()));
        for (final Element e : Element.ALL_ELEMENTS.values()) {
            if (!ae.contains(e) && !(e instanceof SubElement)) {
                ae.add(e);
            }
        }
        return ae.toArray(new Element[0]);
    }
    
    public static Element[] getElements() {
        return Element.ELEMENTS;
    }
    
    public static Element[] getMainElements() {
        return Element.MAIN_ELEMENTS;
    }
    
    public static Element[] getAddonElements() {
        final List<Element> ae = new ArrayList<Element>();
        for (final Element e : getAllElements()) {
            if (!Arrays.asList(getMainElements()).contains(e)) {
                ae.add(e);
            }
        }
        ae.remove(Element.AVATAR);
        return ae.toArray(new Element[0]);
    }
    
    public static SubElement[] getAllSubElements() {
        final List<SubElement> se = new ArrayList<SubElement>(Arrays.asList(getSubElements()));
        for (final Element e : Element.ALL_ELEMENTS.values()) {
            if (e instanceof final SubElement subElement) {
                if (se.contains(subElement)) {
                    continue;
                }
                se.add(subElement);
            }
        }
        return se.toArray(new SubElement[0]);
    }
    
    public static SubElement[] getSubElements() {
        return Element.SUB_ELEMENTS;
    }
    
    public static SubElement[] getSubElements(final Element element) {
        final List<SubElement> se = new ArrayList<SubElement>();
        for (final SubElement sub : getAllSubElements()) {
            if (sub.getParentElement().equals(element)) {
                se.add(sub);
            }
        }
        return se.toArray(new SubElement[0]);
    }
    
    public static SubElement[] getAddonSubElements() {
        final List<SubElement> ae = new ArrayList<SubElement>();
        for (final SubElement e : getAllSubElements()) {
            if (!Arrays.asList(getSubElements()).contains(e)) {
                ae.add(e);
            }
        }
        return ae.toArray(new SubElement[0]);
    }
    
    public static SubElement[] getAddonSubElements(final Element element) {
        final List<SubElement> se = new ArrayList<SubElement>();
        for (final SubElement sub : getAllSubElements()) {
            if (sub.getParentElement().equals(element) && !Arrays.asList(getSubElements()).contains(sub)) {
                se.add(sub);
            }
        }
        return se.toArray(new SubElement[0]);
    }
    
    public static Element fromString(final String element) {
        if (element == null || element.equals("")) {
            return null;
        }
        if (getElement(element) != null) {
            return getElement(element);
        }
        for (final String s : Element.ALL_ELEMENTS.keySet()) {
            if (element.length() <= 1 && getElement(s) instanceof SubElement) {
                continue;
            }
            if (s.length() >= element.length() && s.substring(0, element.length()).equalsIgnoreCase(element)) {
                return getElement(s);
            }
        }
        return null;
    }
    
    public String getPrefix() {
        String name_ = this.name;
        if (this instanceof final SubElement subElement) {
            name_ = subElement.parentElement.name;
        }
        return String.valueOf(this.getColor()) + ChatColor.translateAlternateColorCodes('&', ConfigManager.languageConfig.get().getString("Chat.Prefixes." + name_));
    }
    
    public ChatColor getColor() {
        if (this.color != null) {
            return this.color;
        }
        return this.color = this.findColor();
    }
    
    private ChatColor findColor() {
        final String color = this.plugin.getName().equalsIgnoreCase("ProjectKorra") ? ConfigManager.languageConfig.get().getString("Chat.Colors." + this.name) : this.plugin.getConfig().getString("Chat.Colors." + this.name);
        return (color != null) ? ChatColor.valueOf(color) : ChatColor.WHITE;
    }
    
    public ChatColor getSubColor() {
        if (this.subColor != null) {
            return this.subColor;
        }
        return this.subColor = this.findSubColor();
    }
    
    private ChatColor findSubColor() {
        final String color = this.plugin.getName().equalsIgnoreCase("ProjectKorra") ? ConfigManager.languageConfig.get().getString("Chat.Colors." + this.name + "Sub") : this.plugin.getConfig().getString("Chat.Colors." + this.name + "Sub");
        return (color != null) ? ChatColor.valueOf(color) : ChatColor.WHITE;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    public ElementType getType() {
        if (this.type == null) {
            return ElementType.NO_SUFFIX;
        }
        return this.type;
    }
    
    public boolean canAccessWithoutElement(final Player player) {
        return player != null && player.hasPermission("bending." + this.name + ".bypass");
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.getColor()) + this.getName();
    }
    
    static {
        ALL_ELEMENTS = (Map)FastMap.newMap();
        AIR = new Element("Air");
        WATER = new Element("Water");
        EARTH = new Element("Earth");
        FIRE = new Element("Fire");
        CHI = new Element("Chi", ElementType.BLOCKING);
        AVATAR = new Element("Avatar", null);
        FLIGHT = new SubElement("Flight", Element.AIR, ElementType.NO_SUFFIX);
        SPIRITUAL = new SubElement("Spiritual", Element.AIR, ElementType.NO_SUFFIX);
        BLOOD = new SubElement("Blood", Element.WATER, false);
        HEALING = new SubElement("Healing", Element.WATER, ElementType.NO_SUFFIX);
        ICE = new SubElement("Ice", Element.WATER);
        PLANT = new SubElement("Plant", Element.WATER);
        LAVA = new SubElement("Lava", Element.EARTH, false);
        METAL = new SubElement("Metal", Element.EARTH);
        SAND = new SubElement("Sand", Element.EARTH);
        LIGHTNING = new SubElement("Lightning", Element.FIRE);
        COMBUSTION = new SubElement("Combustion", Element.FIRE);
        ELEMENTS = new Element[] { Element.AIR, Element.WATER, Element.EARTH, Element.FIRE, Element.CHI, Element.FLIGHT, Element.SPIRITUAL, Element.BLOOD, Element.HEALING, Element.ICE, Element.PLANT, Element.LAVA, Element.METAL, Element.SAND, Element.LIGHTNING, Element.COMBUSTION };
        SUB_ELEMENTS = new SubElement[] { Element.FLIGHT, Element.SPIRITUAL, Element.BLOOD, Element.HEALING, Element.ICE, Element.PLANT, Element.LAVA, Element.METAL, Element.SAND, Element.LIGHTNING, Element.COMBUSTION };
        MAIN_ELEMENTS = new Element[] { Element.AIR, Element.WATER, Element.EARTH, Element.FIRE, Element.CHI };
    }
    
    public enum ElementType
    {
        BENDING("bending", "bender", "bend"), 
        BLOCKING("blocking", "blocker", "block"), 
        NO_SUFFIX("", "", "");
        
        private final String bending;
        private final String bender;
        private final String bend;
        
        @Generated
        public String getBending() {
            return this.bending;
        }
        
        @Generated
        public String getBender() {
            return this.bender;
        }
        
        @Generated
        public String getBend() {
            return this.bend;
        }
        
        @Generated
        private ElementType(final String bending, final String bender, final String bend) {
            this.bending = bending;
            this.bender = bender;
            this.bend = bend;
        }
    }
    
    public static class SubElement extends Element
    {
        private final Element parentElement;
        private final boolean defaultElement;
        
        public SubElement(final String name, final Element parentElement) {
            this(name, parentElement, ElementType.BENDING, (Plugin)ProjectKorra.plugin);
        }
        
        public SubElement(final String name, final Element parentElement, final boolean defaultElement) {
            this(name, parentElement, ElementType.BENDING, (Plugin)ProjectKorra.plugin, defaultElement);
        }
        
        public SubElement(final String name, final Element parentElement, final ElementType type) {
            this(name, parentElement, type, (Plugin)ProjectKorra.plugin);
        }
        
        public SubElement(final String name, final Element parentElement, final ElementType type, final Plugin plugin) {
            super(name, type, plugin);
            this.parentElement = parentElement;
            this.defaultElement = true;
        }
        
        public SubElement(final String name, final Element parentElement, final ElementType type, final Plugin plugin, final boolean defaultElement) {
            super(name, type, plugin);
            this.parentElement = parentElement;
            this.defaultElement = defaultElement;
        }
        
        @Override
        public ChatColor getColor() {
            if (this.color != null) {
                return this.color;
            }
            return this.color = this.findOtherSubColor();
        }
        
        private ChatColor findOtherSubColor() {
            final String color = this.getPlugin().getName().equalsIgnoreCase("ProjectKorra") ? ConfigManager.languageConfig.get().getString("Chat.Colors." + this.parentElement.name + "Sub") : this.getPlugin().getConfig().getString("Chat.Colors." + this.parentElement.name + "Sub");
            return (color != null) ? ChatColor.valueOf(color) : ChatColor.WHITE;
        }
        
        public Element getParentElement(final Player player) {
            return this.parentElement;
        }
        
        @Generated
        public Element getParentElement() {
            return this.parentElement;
        }
        
        @Generated
        public boolean isDefaultElement() {
            return this.defaultElement;
        }
    }
}
