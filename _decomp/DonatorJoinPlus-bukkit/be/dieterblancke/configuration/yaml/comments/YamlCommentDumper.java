// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.yaml.comments;

import java.util.function.Function;
import java.io.IOException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;

public class YamlCommentDumper extends YamlCommentReader
{
    private final YamlCommentMapper yamlCommentMapper;
    private StringBuilder builder;
    
    public YamlCommentDumper(final YamlCommentMapper yamlCommentMapper, final Reader reader) {
        super(reader);
        this.yamlCommentMapper = yamlCommentMapper;
    }
    
    public String dump() throws IOException {
        if (this.yamlCommentMapper == null) {
            return this.reader.lines().collect(Collectors.joining("\n"));
        }
        this.builder = new StringBuilder();
        while (this.nextLine()) {
            if (!this.isComment()) {
                final String path = this.track().getPath();
                final KeyTree.Node node = this.getNode(path);
                this.append(node, KeyTree.Node::getComment);
                this.builder.append(this.currentLine);
                this.builder.append('\n');
            }
        }
        this.append(this.getNode(null), KeyTree.Node::getComment);
        this.reader.close();
        return this.builder.toString();
    }
    
    @Override
    protected KeyTree.Node getNode(final String path) {
        return this.yamlCommentMapper.getNode(path);
    }
    
    private void append(final KeyTree.Node node, final Function<KeyTree.Node, String> getter) {
        if (node != null) {
            final String s = getter.apply(node);
            if (s != null) {
                this.builder.append(s);
            }
        }
    }
}
