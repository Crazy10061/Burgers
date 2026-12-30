package net.lordjayda.burgers.rei_integration.display;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.display.DisplaySerializer;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import net.lordjayda.burgers.item.CuttableItem;
import net.lordjayda.burgers.rei_integration.REICategoryIdentifiers;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CuttingDisplay implements Display {
    private final EntryIngredient input;
    private final List<EntryIngredient> outputs;

    public CuttingDisplay(CuttableItem cut) {
        this.input = EntryIngredients.of(cut.input);

        List<EntryIngredient> result = new ArrayList<>();
        if (cut.type == 0) {
            result.add(EntryIngredients.of(cut.output));
        } else {
            for (var stack : cut.outputM) {
                result.add(EntryIngredients.of(stack));
            }
        }
        this.outputs = List.copyOf(result);
    }

    @Override
    public List<EntryIngredient> getInputEntries() {
        return List.of(input);
    }

    @Override
    public List<EntryIngredient> getOutputEntries() {
        return outputs;
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return REICategoryIdentifiers.CUTTING;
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