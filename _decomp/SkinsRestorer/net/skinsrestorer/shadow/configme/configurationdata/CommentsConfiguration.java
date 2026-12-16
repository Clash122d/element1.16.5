// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.configurationdata;

import java.util.Collections;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.List;
import java.util.Map;

public class CommentsConfiguration
{
    @NotNull
    private final Map<String, List<String>> comments;
    @NotNull
    private List<String> footerComments;
    
    public CommentsConfiguration() {
        this.comments = new HashMap<String, List<String>>();
        this.footerComments = new ArrayList<String>();
    }
    
    public CommentsConfiguration(@NotNull final Map<String, List<String>> comments, @NotNull final List<String> footerComments) {
        this.comments = comments;
        this.footerComments = footerComments;
    }
    
    public void setComment(@NotNull final String path, @NotNull final String... commentLines) {
        this.comments.put(path, Collections.unmodifiableList((List<? extends String>)Arrays.asList((T[])commentLines)));
    }
    
    public void setFooter(@NotNull final String... commentLines) {
        this.footerComments = Collections.unmodifiableList((List<? extends String>)Arrays.asList((T[])commentLines));
    }
    
    @NotNull
    public Map<String, List<String>> getAllComments() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends List<String>>)this.comments);
    }
    
    @NotNull
    public List<String> getFooterComments() {
        return Collections.unmodifiableList((List<? extends String>)this.footerComments);
    }
}
