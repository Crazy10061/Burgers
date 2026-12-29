package net.lordjayda.erstemod.rei_integration;

import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.entry.EntryRegistry;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.lordjayda.erstemod.block.ModBlocks;

public class ClientREIPlugin implements REIClientPlugin {
    @Override
    public void registerEntries(EntryRegistry registry) {
        REIClientPlugin.super.registerEntries(registry);
        registry.removeEntry(EntryStacks.of(ModBlocks.lettuce_headcrop.asItem()));
        registry.removeEntry(EntryStacks.of(ModBlocks.tomatocrop.asItem()));
    }
}
