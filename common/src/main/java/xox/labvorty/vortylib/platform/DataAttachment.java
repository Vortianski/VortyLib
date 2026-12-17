package xox.labvorty.vortylib.platform;

import net.minecraft.world.entity.Entity;

import java.util.Objects;
import java.util.function.UnaryOperator;

public interface DataAttachment<T> {
    T get(Entity entity);
    void set(Entity entity, T value);
    boolean has(Entity entity);
    void remove(Entity entity);
    default T modify(Entity entity, UnaryOperator<T> operator) {
        T previous = get(entity);
        T updated = operator.apply(previous);
        if (!Objects.equals(previous, updated)) {
            set(entity, updated);
        }

        return updated;
    }
}
