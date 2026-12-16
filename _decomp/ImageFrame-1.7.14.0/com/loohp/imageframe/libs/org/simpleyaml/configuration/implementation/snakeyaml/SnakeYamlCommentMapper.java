// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.snakeyaml;

import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.CollectionNode;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.DumperOptions;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.ScalarNode;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.error.Mark;
import java.util.ArrayList;
import java.util.Iterator;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.MappingNode;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.YamlCommentParser;
import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.comments.CommentLine;
import java.util.List;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.SequenceNode;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.Node;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.CommentFormatterConfiguration;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.CommentType;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.YamlCommentMapper;

public class SnakeYamlCommentMapper extends YamlCommentMapper
{
    protected KeyTree.Node currentNode;
    protected String sideCommentPrefix;
    protected boolean headerParsed;
    
    protected SnakeYamlCommentMapper(final YamlConfigurationOptions options) {
        super(options);
        this.headerParsed = false;
        this.setCommentPrefix(options);
    }
    
    protected void setCommentPrefix(final YamlConfigurationOptions options) {
        final CommentFormatterConfiguration sideFormatterConfiguration = options.commentFormatter().formatterConfiguration(CommentType.SIDE);
        this.sideCommentPrefix = sideFormatterConfiguration.prefixFirst("#");
        if (this.sideCommentPrefix.endsWith(" ")) {
            this.sideCommentPrefix = this.sideCommentPrefix.substring(0, this.sideCommentPrefix.length() - 1);
        }
    }
    
    protected KeyTree.Node track(final KeyTree.Node parent, final String name, final Node key, final Node value) {
        final int indent = key.getStartMark().getColumn();
        final KeyTree.Node commentNode = this.track(parent, indent, name);
        this.trackBlockComment(commentNode, key.getBlockComments());
        this.trackSideComment(commentNode, this.getSideCommentNode(key, value).getInLineComments());
        if (value instanceof SequenceNode) {
            commentNode.isList(((SequenceNode)value).getValue().size());
        }
        return commentNode;
    }
    
    protected KeyTree.Node trackElement(final KeyTree.Node parent, final String name, final Node key, final int elementIndex) {
        final KeyTree.Node commentNode = this.track(parent, name, key, null);
        if (elementIndex >= 0) {
            commentNode.setElementIndex(elementIndex);
        }
        return commentNode;
    }
    
    protected KeyTree.Node track(KeyTree.Node parent, final int indent, final String key) {
        if (parent == null) {
            parent = this.keyTree.findParent(indent);
        }
        return this.currentNode = parent.add(indent, key);
    }
    
    protected void trackBlockComment(final KeyTree.Node node, final List<CommentLine> comments) {
        if (node != null && comments != null && !comments.isEmpty()) {
            final String indent = StringUtils.indentation(node.getIndentation());
            final String commentPrefix = indent + "#";
            String blockComment = this.getComment(comments, commentPrefix, commentPrefix);
            if (blockComment != null) {
                if (!this.headerParsed) {
                    blockComment = YamlCommentParser.removeHeader(blockComment, this.options());
                    this.headerParsed = true;
                }
                this.setRawComment(node, blockComment, CommentType.BLOCK);
            }
        }
    }
    
    protected void trackSideComment(final KeyTree.Node node, final List<CommentLine> comments) {
        if (node != null && comments != null && !comments.isEmpty()) {
            String multilineCommentPrefix = null;
            if (comments.size() > 1) {
                final String indent = StringUtils.indentation(node.getIndentation());
                multilineCommentPrefix = indent + "#";
            }
            final String sideComment = this.getComment(comments, this.sideCommentPrefix, multilineCommentPrefix);
            if (sideComment != null) {
                this.setRawComment(node, sideComment, CommentType.SIDE);
            }
        }
    }
    
    protected void trackFooter(final MappingNode node) {
        if (node != null) {
            final List<CommentLine> comments = node.getEndComments();
            if (comments != null && !comments.isEmpty()) {
                final String commentPrefix = "#";
                final String footerComment = this.getComment(comments, "#", "#");
                if (footerComment != null) {
                    final KeyTree.Node footerNode = this.track(this.getKeyTree().getRoot(), 0, null);
                    if (footerNode != null) {
                        footerNode.setComment(footerComment);
                    }
                }
            }
        }
    }
    
    protected String getComment(final List<CommentLine> commentLines, final String firstCommentPrefix, final String multilineCommentPrefix) {
        final StringBuilder commentBuilder = new StringBuilder();
        final Iterator<CommentLine> it = commentLines.iterator();
        boolean hasNext = it.hasNext();
        if (hasNext) {
            CommentLine commentLine = it.next();
            hasNext = it.hasNext();
            boolean last = !hasNext;
            this.appendLine(commentBuilder, firstCommentPrefix, commentLine, last);
            while (hasNext) {
                commentLine = it.next();
                hasNext = it.hasNext();
                last = !hasNext;
                this.appendLine(commentBuilder, multilineCommentPrefix, commentLine, last);
            }
        }
        return commentBuilder.toString();
    }
    
    protected void appendLine(final StringBuilder commentBuilder, final String commentPrefix, final CommentLine commentLine, final boolean last) {
        if (commentLine.getCommentType() != com.loohp.imageframe.libs.org.yaml.snakeyaml.comments.CommentType.BLANK_LINE) {
            commentBuilder.append(commentPrefix).append(commentLine.getValue());
        }
        if (!last) {
            commentBuilder.append('\n');
        }
    }
    
    protected List<CommentLine> getCommentLines(final String comment, final com.loohp.imageframe.libs.org.yaml.snakeyaml.comments.CommentType commentType) {
        if (comment == null) {
            return null;
        }
        final List<CommentLine> commentLines = new ArrayList<CommentLine>();
        final String[] lines = StringUtils.lines(comment, false);
        for (int i = 0; i < lines.length; ++i) {
            String line = StringUtils.stripIndentation(lines[i]);
            final boolean isBlank = line.isEmpty();
            if (line.startsWith("#")) {
                line = line.substring(1);
            }
            else if (isBlank) {
                if (i == 0 && commentType == com.loohp.imageframe.libs.org.yaml.snakeyaml.comments.CommentType.IN_LINE) {
                    continue;
                }
                line = "\n";
            }
            com.loohp.imageframe.libs.org.yaml.snakeyaml.comments.CommentType lineCommentType = commentType;
            if (isBlank) {
                lineCommentType = com.loohp.imageframe.libs.org.yaml.snakeyaml.comments.CommentType.BLANK_LINE;
            }
            else if (i > 0 && commentType == com.loohp.imageframe.libs.org.yaml.snakeyaml.comments.CommentType.IN_LINE) {
                lineCommentType = com.loohp.imageframe.libs.org.yaml.snakeyaml.comments.CommentType.BLOCK;
            }
            commentLines.add(new CommentLine(null, null, line, lineCommentType));
        }
        return commentLines;
    }
    
    protected void setComments(final KeyTree.Node node, final Node key, final Node value) {
        if (node != null) {
            key.setBlockComments(this.getCommentLines(node.getComment(), com.loohp.imageframe.libs.org.yaml.snakeyaml.comments.CommentType.BLOCK));
            this.getSideCommentNode(key, value).setInLineComments(this.getCommentLines(node.getSideComment(), com.loohp.imageframe.libs.org.yaml.snakeyaml.comments.CommentType.IN_LINE));
        }
    }
    
    protected void setFooter(final MappingNode node) {
        if (node != null) {
            final KeyTree.Node footerNode = this.getNode(null);
            if (footerNode != null) {
                node.setEndComments(this.getCommentLines(footerNode.getComment(), com.loohp.imageframe.libs.org.yaml.snakeyaml.comments.CommentType.BLOCK));
            }
        }
    }
    
    protected Node getSideCommentNode(final Node key, final Node value) {
        Node sideCommentNode = key;
        if (value instanceof ScalarNode) {
            final DumperOptions.ScalarStyle scalarStyle = ((ScalarNode)value).getScalarStyle();
            if (scalarStyle != DumperOptions.ScalarStyle.LITERAL && scalarStyle != DumperOptions.ScalarStyle.FOLDED) {
                sideCommentNode = value;
            }
        }
        else if (value != null && !(value instanceof CollectionNode)) {
            sideCommentNode = value;
        }
        return sideCommentNode;
    }
    
    protected void clearCurrentNodeIfNoComments() {
        super.clearNodeIfNoComments(this.currentNode);
        this.currentNode = null;
    }
    
    @Override
    protected KeyTree.Node getPriorityNode(final String path) {
        return super.getPriorityNode(path);
    }
}
