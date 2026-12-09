package com.provismet.combatplus.api.loot.condition;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

public interface SingleEntityCondition extends LootItemCondition.ContextUser {
    @NotNull
    default Set<ContextKey<?>> requiredContextParams () {
        return ImmutableSet.of(
            LootContextParams.ORIGIN,
            LootContextParams.THIS_ENTITY,
            LootContextParams.ENCHANTMENT_LEVEL
        );
    }

    @Override
    default void validate (ValidationContext context) {

    }

    static Set<ContextKey<?>> getExtendedRequiredParameters () {
        return ImmutableSet.of(
            LootContextParams.ORIGIN,
            LootContextParams.THIS_ENTITY,
            LootContextParams.ENCHANTMENT_LEVEL,
            LootContextParams.TOOL
        );
    }

    @FunctionalInterface
    interface Builder extends LootItemCondition.Builder {
        @NotNull
        SingleEntityCondition build ();
    }
}
