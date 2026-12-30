package net.lordjayda.burgers.rei_integration.categories;

import me.shedaniel.math.Point;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.Renderer;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.gui.widgets.Widgets;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.lordjayda.burgers.block.ModBlocks;
import net.lordjayda.burgers.rei_integration.REICategoryIdentifiers;
import net.lordjayda.burgers.rei_integration.display.CuttingDisplay;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public class LordjaydasCuttingCategory implements DisplayCategory<CuttingDisplay> {
    @Override
    public CategoryIdentifier<? extends CuttingDisplay> getCategoryIdentifier() {
        return REICategoryIdentifiers.CUTTING;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("rei.integration.burgers.cutting");
    }

    @Override
    public Renderer getIcon() {
        return EntryStacks.of(ModBlocks.CUTTING_BOARD);
    }

    @Override
    public int getDisplayWidth(CuttingDisplay display) {
        return 112;
    }

    @Override
    public int getDisplayHeight() {
        return 54;
    }

    @Override
    public List<Widget> setupDisplay(CuttingDisplay display, Rectangle bounds) {
        List<Widget> widgets = new ArrayList<>();
        widgets.add(Widgets.createRecipeBase(bounds));

        widgets.add(Widgets.createSlot(new Point(bounds.x + 5, bounds.y + 18))
                .entries(display.getInputEntries().getFirst())
                .markInput());

        widgets.add(Widgets.createArrow(new Point(bounds.x + 35, bounds.y + 18)));

        for (int i = 0; i < display.getOutputEntries().size(); i++) {
            widgets.add(Widgets.createSlot(new Point(bounds.x + 64 + i * 18, bounds.y + 18))
                    .entries(display.getOutputEntries().get(i))
                    .markOutput());
        }

        return widgets;
    }
}