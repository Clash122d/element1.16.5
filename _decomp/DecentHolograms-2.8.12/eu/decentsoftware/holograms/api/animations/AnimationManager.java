// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.animations;

import java.util.Iterator;
import java.util.List;
import eu.decentsoftware.holograms.api.animations.custom.CustomTextAnimation;
import eu.decentsoftware.holograms.api.utils.Log;
import eu.decentsoftware.holograms.api.utils.file.FileUtils;
import java.io.File;
import java.util.regex.Matcher;
import lombok.NonNull;
import eu.decentsoftware.holograms.api.utils.scheduler.S;
import eu.decentsoftware.holograms.api.animations.text.ColorsAnimation;
import eu.decentsoftware.holograms.api.animations.text.ScrollAnimation;
import eu.decentsoftware.holograms.api.animations.text.BurnAnimation;
import eu.decentsoftware.holograms.api.animations.text.WaveAnimation;
import eu.decentsoftware.holograms.api.animations.text.TypewriterAnimation;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Map;
import eu.decentsoftware.holograms.api.DecentHolograms;
import java.util.regex.Pattern;
import eu.decentsoftware.holograms.api.utils.tick.Ticked;

public class AnimationManager extends Ticked
{
    private static final Pattern ANIMATION_PATTERN;
    private final DecentHolograms decentHolograms;
    private final Map<String, TextAnimation> animationMap;
    private final AtomicLong step;
    
    public AnimationManager(final DecentHolograms decentHolograms) {
        super(1L);
        this.animationMap = new HashMap<String, TextAnimation>();
        this.decentHolograms = decentHolograms;
        this.step = new AtomicLong(0L);
        this.reload();
    }
    
    @Override
    public void tick() {
        this.step.incrementAndGet();
    }
    
    public synchronized void destroy() {
        this.unregister();
        this.animationMap.clear();
    }
    
    public synchronized void reload() {
        this.animationMap.clear();
        this.registerAnimation(new TypewriterAnimation());
        this.registerAnimation(new WaveAnimation());
        this.registerAnimation(new BurnAnimation());
        this.registerAnimation(new ScrollAnimation());
        this.registerAnimation(new ColorsAnimation());
        this.step.set(0L);
        this.register();
        S.async(this::loadCustomAnimations);
    }
    
    public long getStep() {
        return this.step.get();
    }
    
    @NonNull
    public String parseTextAnimations(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("string is marked non-null but is null");
        }
        final Matcher matcher = AnimationManager.ANIMATION_PATTERN.matcher(string);
        while (matcher.find()) {
            final String animationName = matcher.group(1);
            final String args = matcher.group(2);
            final String text = matcher.group(3);
            final TextAnimation animation = this.getAnimation(animationName);
            if (animation != null) {
                string = string.replace(matcher.group(), animation.animate(text, this.getStep(), (String[])((args == null) ? null : args.substring(1).split(","))));
            }
        }
        if (string.contains("&u")) {
            final TextAnimation animation2 = this.getAnimation("colors");
            if (animation2 != null) {
                string = string.replace("&u", animation2.animate("", this.getStep(), new String[0]));
            }
        }
        return string;
    }
    
    public boolean containsAnimations(@NonNull final String string) {
        if (string == null) {
            throw new NullPointerException("string is marked non-null but is null");
        }
        final Matcher matcher = AnimationManager.ANIMATION_PATTERN.matcher(string);
        return matcher.find() || string.contains("&u");
    }
    
    public TextAnimation registerAnimation(@NonNull final String name, @NonNull final TextAnimation animation) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (animation == null) {
            throw new NullPointerException("animation is marked non-null but is null");
        }
        return this.animationMap.put(name, animation);
    }
    
    public TextAnimation registerAnimation(@NonNull final TextAnimation animation) {
        if (animation == null) {
            throw new NullPointerException("animation is marked non-null but is null");
        }
        return this.animationMap.put(animation.getName(), animation);
    }
    
    public TextAnimation unregisterAnimation(@NonNull final String name) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        return this.animationMap.remove(name);
    }
    
    public TextAnimation getAnimation(@NonNull final String name) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        return this.animationMap.get(name);
    }
    
    private void loadCustomAnimations() {
        final File folder = new File(this.decentHolograms.getDataFolder(), "animations");
        final List<File> files = FileUtils.getFilesFromTree(folder, "[a-zA-Z0-9_-]+\\.yml", true);
        if (files.isEmpty()) {
            return;
        }
        int counter = 0;
        Log.info("Loading animations...");
        for (final File file : files) {
            final String fileName = FileUtils.getRelativePath(file, folder);
            try {
                final TextAnimation animation = CustomTextAnimation.fromFile(fileName);
                this.registerAnimation(animation);
                ++counter;
            }
            catch (final Exception e) {
                Log.warn("Failed to load animation from file '%s'!", e, fileName);
            }
        }
        Log.info("Loaded %d animations!", counter);
    }
    
    static {
        ANIMATION_PATTERN = Pattern.compile("[<{]#?ANIM:(\\w+)(:\\S+)?[}>](.*?)[<{]/#?ANIM[}>]");
    }
}
