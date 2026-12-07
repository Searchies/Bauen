package net.searchies.bauen.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.AdvancementType;
//? if <26.2 {
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.advancements.criterion.ItemPredicate;
//? } else {
/*import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
*///? }
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
//? if <26.3 {
import net.minecraft.data.advancements.AdvancementProvider;
import net.minecraft.data.PackOutput;
//? } else {
/*import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
*///?}
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.searchies.bauen.Bauen;
import net.searchies.bauen.init.ModBlocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementsProvider extends
        //? if <26.3 {
        AdvancementProvider
        //?} else {
        /*FabricAdvancementProvider
        *///?}
{
    public ModAdvancementsProvider(
            //?if <26.3 {
            PackOutput output,
            //?} else {
            /*FabricPackOutput output,
            *///?}
            CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture
                //? if <26.3 {
                , List.of(new BauenAdvancements())
                //?}
                );
    }

    //? if <26.3 {
    public static class BauenAdvancements implements AdvancementSubProvider { 
    //?}

        @Override
        //? if <26.3 {
        public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> exporter) {
        //?} else {
        /*public void generateAdvancement(HolderLookup.Provider registries, Consumer<AdvancementHolder> exporter) {
        *///?}

            var items = registries.lookupOrThrow(Registries.ITEM);
            AdvancementHolder root = Advancement.Builder.advancement()
                    //? if <26.3 {
                    .display(ModBlocks.TREATED_BRICKS,
                    //?} else {
                    /*.rootDisplay(ModBlocks.TREATED_BRICKS.asItem(),
                    *///?}
                            Component.translatable("advancements.bauen.root.title"),
                            Component.translatable("advancements.bauen.root.description"),
                            Identifier.withDefaultNamespace("gui/advancements/backgrounds/nether"),
                            AdvancementType.TASK,
                            false,
                            false,
                            false)
                    .addCriterion("has_dirt", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.DIRT))
                    //? if <26.3 {
                    .save(exporter, Bauen.MOD_ID + ":bauen/root");
                    //?} else {
                    /*.save(exporter, Bauen.id("bauen/root"));
                    *///?}

            Advancement.Builder.advancement()
                    .parent(root)
                    //? if <26.3 {
                    .display(ModBlocks.NETHERITE_FENCE,
                    //?} else {
                    /*.display(ModBlocks.NETHERITE_FENCE.asItem(),
                    *///?}
                            Component.translatable("advancements.bauen.netherite_fence.title"),
                            Component.translatable("advancements.bauen.netherite_fence.description"),
                            //? if <26.3 {
                            null,
                            //?}
                            AdvancementType.CHALLENGE,
                            true,
                            true,
                            false)
                    .rewards(AdvancementRewards.Builder.experience(500))
                    .addCriterion("has_netherite_fence", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.NETHERITE_FENCE))
                    //? if <26.3 {
                    .save(exporter, Bauen.MOD_ID + ":bauen/obtain_netherite_fence");
                    //?} else {
                    /*.save(exporter, Bauen.id("bauen/obtain_netherite_fence"));
                    *///?}
        }
    //? if <26.3 {
    }
    //?}
}
