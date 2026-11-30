package ruiseki.integrateddynamics.core.block;

import java.util.Collection;
import java.util.Locale;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;

import ruiseki.okcore.block.state.BlockStateContainer;
import ruiseki.okcore.block.state.property.listed.AbstractListedProperty;

/**
 * A block that is not visible to the player.
 * Just used for providing models, until a better way for doing this comes around.
 *
 * @author rubensworks
 */
public class IgnoredBlockStatus extends IgnoredBlock {

    public static final PropertyStatus STATUS = PropertyStatus.create("status", Status.class);

    /**
     * Make a new blockState instance.
     */
    public IgnoredBlockStatus() {
        super();
    }

    @Override
    public void createBlockStateDefinition(BlockStateContainer.Builder builder) {
        super.createBlockStateDefinition(builder);
        builder.add(STATUS);
    }

    public static class PropertyStatus extends AbstractListedProperty<Status> {

        protected PropertyStatus(String name, Collection<Status> values) {
            super(
                name,
                Status.class,
                ImmutableSet.copyOf(values),
                value -> value.name()
                    .toLowerCase(Locale.ROOT));
        }

        @Override
        public Status getDefaultValue() {
            return Status.INACTIVE;
        }

        /**
         * Create a new PropertyStatus with all Enum constants of the given class.
         *
         * @param name  The property name.
         * @param clazz The property class.
         * @return The property
         */
        public static PropertyStatus create(String name, Class<Status> clazz) {
            return create(name, clazz, Predicates.<Status>alwaysTrue());
        }

        /**
         * Create a new PropertyStatus with all Enum constants of the given class.
         *
         * @param name   The property name.
         * @param clazz  The property class.
         * @param filter The filter for checking property values.
         * @return The property
         */
        public static PropertyStatus create(String name, Class<Status> clazz, Predicate<Status> filter) {
            return create(name, clazz, Collections2.filter(Lists.newArrayList(clazz.getEnumConstants()), filter));
        }

        /**
         * Create a new PropertyStatus with all Enum constants of the given class.
         *
         * @param name   The property name.
         * @param clazz  The property class.
         * @param values The possible property values.
         * @return The property
         */
        public static PropertyStatus create(String name, Class<Status> clazz, Collection<Status> values) {
            return new PropertyStatus(name, values);
        }
    }

    public enum Status {
        ACTIVE,
        INACTIVE,
        ERROR
    }
}
