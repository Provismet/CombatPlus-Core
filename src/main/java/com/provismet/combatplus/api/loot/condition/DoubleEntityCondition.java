package com.provismet.combatplus.api.loot.condition;

import com.google.common.collect.ImmutableSet;
import com.provismet.combatplus.api.loot.context.CombatPlusLootContextParameters;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public interface DoubleEntityCondition extends LootItemCondition.ContextUser {
    @NotNull
    default Set<ContextKey<?>> requiredContextParams () {
        return ImmutableSet.of(
            LootContextParams.ORIGIN,
            LootContextParams.ENCHANTMENT_LEVEL,
            LootContextParams.THIS_ENTITY,
            CombatPlusLootContextParameters.TARGET_ENTITY,
            LootContextParams.TOOL
        );
    }

    @FunctionalInterface
    interface Builder extends LootItemCondition.Builder {
        @NotNull
        DoubleEntityCondition build ();
    }

    @Override
    default void validate (ValidationContext context) {

    }
}
