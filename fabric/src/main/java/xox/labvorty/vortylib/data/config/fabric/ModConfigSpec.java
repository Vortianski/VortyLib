package xox.labvorty.vortylib.data.config.fabric;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public final class ModConfigSpec {
    private final CommentedFileConfig file;
    private final List<ConfigValue<?>> values;

    private ModConfigSpec(Path path, List<ConfigValue<?>> values) {
        file = CommentedFileConfig.builder(path).sync().autosave().build();
        this.values = List.copyOf(values);
        file.load();
        for (ConfigValue<?> value : values) value.attach(this);
        for (ConfigValue<?> value : values) value.repair();
        file.save();
    }

    public void save() { file.save(); }
    public void close() { file.close(); }

    public static final class Builder {
        private final List<ConfigValue<?>> values = new ArrayList<>();
        private final List<String> sections = new ArrayList<>();
        private String comment;

        public Builder push(String name) { sections.add(name); return this; }
        public Builder pop() { if (sections.isEmpty()) throw new IllegalStateException("No section to pop"); sections.remove(sections.size()-1); return this; }
        public Builder comment(String text) { comment = text; return this; }
        public <T> ConfigValue<T> define(String name, T defaultValue) { return define(name, defaultValue, v -> true); }
        public <T> ConfigValue<T> define(String name, T defaultValue, Predicate<Object> validator) {
            String key = String.join(".", sections) + (sections.isEmpty() ? "" : ".") + name;
            ConfigValue<T> value = new ConfigValue<>(key, defaultValue, validator, comment);
            values.add(value);
            comment = null;
            return value;
        }
        public ConfigValue<Integer> defineInRange(String name, int value, int min, int max) { return define(name, value, v -> v instanceof Number n && n.intValue() >= min && n.intValue() <= max); }
        public ConfigValue<Double> defineInRange(String name, double value, double min, double max) { return define(name, value, v -> v instanceof Number n && n.doubleValue() >= min && n.doubleValue() <= max); }
        public <T> ConfigValue<List<? extends T>> defineList(String name, List<? extends T> defaults, Predicate<Object> validator) {
            return define(name, defaults, v -> v instanceof List<?> list && list.stream().allMatch(validator));
        }
        public ModConfigSpec build(String modId, String filename) {
            if (filename.contains("/") || filename.contains("\\") || filename.contains("..")) throw new IllegalArgumentException("Invalid config filename");
            return new ModConfigSpec(FabricLoader.getInstance().getConfigDir().resolve(filename), values);
        }
        public ModConfigSpec build(String modId) { return build(modId, modId + ".toml"); }
    }

    public static final class ConfigValue<T> {
        private final String key;
        private final T defaultValue;
        private final Predicate<Object> validator;
        private final String comment;
        private ModConfigSpec spec;
        private ConfigValue(String key, T defaultValue, Predicate<Object> validator, String comment) {
            this.key = key; this.defaultValue = defaultValue; this.validator = validator; this.comment = comment;
        }
        private void attach(ModConfigSpec spec) { this.spec = spec; }
        private void repair() {
            Object existing = spec.file.get(key);
            if (existing == null || !validator.test(existing)) spec.file.set(key, defaultValue);
            if (comment != null) spec.file.setComment(key, comment);
        }
        @SuppressWarnings("unchecked")
        public T get() {
            if (spec == null) return defaultValue;
            Object raw = spec.file.get(key);
            if (raw == null || !validator.test(raw)) return defaultValue;
            if (defaultValue instanceof Integer && raw instanceof Number n) return (T) Integer.valueOf(n.intValue());
            if (defaultValue instanceof Double && raw instanceof Number n) return (T) Double.valueOf(n.doubleValue());
            return (T) raw;
        }
        public void set(T value) {
            Objects.requireNonNull(spec, "Config not built");
            if (!validator.test(value)) throw new IllegalArgumentException("Invalid value for " + key);
            spec.file.set(key, value);
        }
        public void save() { if (spec != null) spec.save(); }
    }
}
