// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.utils;

import java.util.regex.Matcher;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class PathUtil
{
    private static final Pattern pattern;
    private static final Pattern indexPattern;
    
    public static List<PathSegment> splitPath(final String path) {
        final List<PathSegment> list = new ArrayList<PathSegment>();
        Matcher matcher;
        int startIndex;
        for (matcher = PathUtil.pattern.matcher(path), startIndex = 0; matcher.find(startIndex); startIndex = matcher.end()) {
            list.add(new PathSegment(path.substring(startIndex, matcher.end() - 1).replace("\\.", ".")));
        }
        list.add(new PathSegment(path.substring(startIndex).replace("\\.", ".")));
        return list;
    }
    
    static {
        pattern = Pattern.compile("[^\\\\](\\.)");
        indexPattern = Pattern.compile(".*\\[(-?[0-9]+)\\]");
    }
    
    public static class PathSegment
    {
        private final String path;
        private final Integer index;
        
        private PathSegment(final String path) {
            final Matcher matcher = PathUtil.indexPattern.matcher(path);
            if (matcher.find()) {
                this.path = path.substring(0, path.indexOf("["));
                this.index = Integer.parseInt(matcher.group(1));
            }
            else {
                this.path = path;
                this.index = null;
            }
        }
        
        public String getPath() {
            return this.path;
        }
        
        public int getIndex() {
            return this.index;
        }
        
        public boolean hasIndex() {
            return this.index != null;
        }
        
        @Override
        public String toString() {
            return "PathSegment [path=" + this.path + ", index=" + this.index + "]";
        }
    }
}
