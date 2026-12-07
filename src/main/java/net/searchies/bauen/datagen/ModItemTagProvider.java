package net.searchies.bauen.datagen;

//? if <26.1 {
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
//? } else {
/*import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
*///? }
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.searchies.bauen.init.ModBlocks;
import net.searchies.bauen.init.ModItems;
import net.searchies.bauen.init.ModTags;

import java.util.concurrent.CompletableFuture;

//? if <26.1 {
public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
public ModItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
//?} else {
/*public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
*///?}

        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tagPort(ItemTags.SHOVELS, ModItems.TROWEL);
        tagPort(ModTags.Items.TROWEL_ENCHANTABLE, ModItems.TROWEL);
        tagPort(ConventionalItemTags.CHAINS, ModBlocks.GOLD_CHAIN.asItem());
        ModBlocks.ABERRANT_COPPER_CHAINS.asList().forEach(block -> tagPort(ConventionalItemTags.CHAINS, block.asItem()));

        tagPort(ItemTags.TRIM_MATERIALS, Items.PRISMARINE_SHARD);
    }

    public void tagPort(TagKey<Item> tag, Item item) {
        //? if <26.2 {
        valueLookupBuilder(tag).add(item);
        //?} else {
        /*tag(tag).add(ModItems.getRK(item));
        *///?}
    }
}
