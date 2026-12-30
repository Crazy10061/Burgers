package net.lordjayda.burgers.rei_integration.display;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.display.DisplaySerializer;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import net.lordjayda.burgers.item.ModItems;
import net.lordjayda.burgers.rei_integration.REICategoryIdentifiers;
import net.lordjayda.burgers.tags.ModTags;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class BurgeringDisplay implements Display {
    private final List<EntryIngredient> inputs = List.of(
            EntryIngredients.ofItemTag(ModTags.Items.BOTTOM_BUN),
            EntryIngredients.ofItemTag(ModTags.Items.ASSEMBLER_INGREDIENTS),
            EntryIngredients.ofItemTag(ModTags.Items.ASSEMBLER_INGREDIENTS),
            EntryIngredients.ofItemTag(ModTags.Items.ASSEMBLER_INGREDIENTS),
            EntryIngredients.ofItemTag(ModTags.Items.ASSEMBLER_INGREDIENTS),
            EntryIngredients.ofItemTag(ModTags.Items.ASSEMBLER_INGREDIENTS),
            EntryIngredients.ofItemTag(ModTags.Items.SAUCES),
            EntryIngredients.ofItemTag(ModTags.Items.SAUCES),
            EntryIngredients.ofItemTag(ModTags.Items.TOP_BUN)
    );

    @Override
    public List<EntryIngredient> getInputEntries() {
        return inputs;
    }

    @Override
    public List<EntryIngredient> getOutputEntries() {
        return List.of(EntryIngredients.of(ModItems.BURGER));
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return REICategoryIdentifiers.BURGERING;
    }

    @Override
    public Optional<Identifier> getDisplayLocation() {
        return Optional.empty();
    }

    @Override
    public @Nullable DisplaySerializer<? extends Display> getSerializer() {
        return null;
    }
}
