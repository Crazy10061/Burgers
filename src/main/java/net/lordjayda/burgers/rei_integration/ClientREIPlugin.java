package net.lordjayda.burgers.rei_integration;

import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.client.registry.entry.EntryRegistry;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.lordjayda.burgers.block.ModBlocks;
import net.lordjayda.burgers.item.ModItems;
import net.lordjayda.burgers.rei_integration.categories.LordjaydasBurgeringCategory;
import net.lordjayda.burgers.rei_integration.categories.LordjaydasCuttingCategory;
import net.lordjayda.burgers.rei_integration.display.BurgeringDisplay;
import net.lordjayda.burgers.rei_integration.display.CuttingDisplay;

public class ClientREIPlugin implements REIClientPlugin {
    @Override
    public void registerEntries(EntryRegistry registry) {
        REIClientPlugin.super.registerEntries(registry);
        registry.removeEntry(EntryStacks.of(ModBlocks.lettuce_headcrop.asItem()));
        registry.removeEntry(EntryStacks.of(ModBlocks.tomatocrop.asItem()));
    }

    @Override
    public void registerCategories(CategoryRegistry registry) {
      registry.add(new LordjaydasBurgeringCategory());
      registry.addWorkstations(REICategoryIdentifiers.BURGERING, EntryStacks.of(ModBlocks.ASSEMBLER));
      registry.add(new LordjaydasCuttingCategory());
      registry.addWorkstations(REICategoryIdentifiers.CUTTING,EntryStacks.of(ModBlocks.CUTTING_BOARD));
    }

    @Override
    public void registerDisplays(DisplayRegistry registry) {
        registry.add(new BurgeringDisplay());
        for (var cut : ModItems.getCuttableItems()) {
            registry.add(new CuttingDisplay(cut));
        }
    }
}
