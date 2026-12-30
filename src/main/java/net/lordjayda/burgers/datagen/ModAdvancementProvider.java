package net.lordjayda.burgers.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.lordjayda.burgers.Burgers;
import net.lordjayda.burgers.block.ModBlocks;
import net.lordjayda.burgers.item.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.advancements.triggers.ItemUsedOnLocationTrigger;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends FabricAdvancementProvider {
    public ModAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registries, @NonNull Consumer<AdvancementHolder> output) {
        var items = registries.lookupOrThrow(Registries.ITEM);
        var blocks = registries.lookupOrThrow(Registries.BLOCK);
           AdvancementHolder root = Advancement.Builder.advancement().rootDisplay(
                    ModBlocks.CUTTING_BOARD.asItem(),
                    Component.translatable( "advancement.burgers.root.title"),
                    Component.translatable( "advancement.burgers.root.description"),
                    Identifier.withDefaultNamespace("gui/advancements/backgrounds/adventure"),
                    AdvancementType.TASK, true, true, false
            )
                    .addCriterion("has_cutting_board", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of((HolderGetter<Item>) items, ModBlocks.CUTTING_BOARD)))
                   .save(output, Identifier.fromNamespaceAndPath(Burgers.MOD_ID, "burgers/root"));

            AdvancementHolder plantSeed = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                           ModItems.LETTUCE_SEED,
                            Component.translatable("advancements.burgers.plant_custom.title"),
                            Component.translatable("advancements.burgers.plant_custom.description"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .addCriterion("LETTUCE", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock((LootItemCondition.Builder) ModBlocks.lettuce_headcrop))
                    .addCriterion("lettuce", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock((LootItemCondition.Builder) ModBlocks.tomatocrop))
                    .save(output, Identifier.fromNamespaceAndPath(Burgers.MOD_ID, ":burgers/plant_custom"));

            AdvancementHolder harvestcutsomplant = Advancement.Builder.advancement()
                    .parent(plantSeed)
                    .display(
                            ModItems.LETTUCEHEAD,
                            Component.translatable("advancements.burgers.harvestcutsomplant.title"),
                            Component.translatable("advancements.burgers.harvestcutsomplant.description"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .addCriterion("LETTUCE", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PATTY))
                    .save(output, Identifier.fromNamespaceAndPath(Burgers.MOD_ID, ":burgers/harvestcutsomplant"));



            AdvancementHolder cutmeat = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            ModItems.RAW_PATTY,
                            Component.translatable("advancements.burgers.cutmeat.title"),
                            Component.translatable("advancements.burgers.cutmeat.description"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .addCriterion("LETTUCE", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.RAW_PATTY))
                    .save(output, Identifier.fromNamespaceAndPath(Burgers.MOD_ID , ":burgers/cutmeat"));

            AdvancementHolder cookmeat = Advancement.Builder.advancement()
                    .parent(cutmeat)
                    .display(
                            ModItems.PATTY,
                            Component.translatable("advancements.burgers.cookmeat.description"),
                            Component.translatable("advancements.burgers.cookmeat.description"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .addCriterion("LETTUCE", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PATTY))
                    .save(output, Identifier.fromNamespaceAndPath(Burgers.MOD_ID, ":burgers/cookmeat"));

        }
}


