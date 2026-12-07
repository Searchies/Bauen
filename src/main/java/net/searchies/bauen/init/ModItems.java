package net.searchies.bauen.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;
import net.searchies.bauen.Bauen;
import net.searchies.bauen.item.AberrantPasteItem;
import net.searchies.bauen.item.TrowelItem;

import java.util.function.Function;

public class ModItems {
    public static final Item KAOLIN_CLAY_BALL = registerItem("kaolin_clay_ball", Item::new);
    public static final Item MIDNIGHT_BRICK = registerItem("midnight_brick", Item::new);
    public static final Item TROWEL = registerItem("trowel", settings ->  new TrowelItem(ToolMaterial.IRON, 1.0F, -3.0F, settings));
    public static final Item ABERRANT_PASTE = registerItem("aberrant_paste", AberrantPasteItem::new);

    public static final Item BEETROOT_RESIN_CLUMP = registerBlockItem("beetroot_resin_clump", createBlockItemWithUniqueName(ModBlocks.BEETROOT_RESIN_CLUMP));
    public static final Item BEETROOT_RESIN_BRICK = registerItem("beetroot_resin_brick", Item::new);

    public static final Item CHORUS_RESIN_CLUMP = registerBlockItem("chorus_resin_clump", createBlockItemWithUniqueName(ModBlocks.CHORUS_RESIN_CLUMP));
    public static final Item CHORUS_RESIN_BRICK = registerItem("chorus_resin_brick", Item::new);

    public static final Item LEMON_RESIN_CLUMP = registerBlockItem("lemon_resin_clump", createBlockItemWithUniqueName(ModBlocks.LEMON_RESIN_CLUMP));
    public static final Item LEMON_RESIN_BRICK = registerItem("lemon_resin_brick", Item::new);
    public static final Item GLACIER_RESIN_CLUMP = registerBlockItem("glacier_resin_clump", createBlockItemWithUniqueName(ModBlocks.GLACIER_RESIN_CLUMP));
    public static final Item GLACIER_RESIN_BRICK = registerItem("glacier_resin_brick", Item::new);
    public static final Item CARAMEL_RESIN_CLUMP = registerBlockItem("caramel_resin_clump", createBlockItemWithUniqueName(ModBlocks.CARAMEL_RESIN_CLUMP));
    public static final Item CARAMEL_RESIN_BRICK = registerItem("caramel_resin_brick", Item::new);
    public static final Item TOXIC_RESIN_CLUMP = registerBlockItem("toxic_resin_clump", createBlockItemWithUniqueName(ModBlocks.TOXIC_RESIN_CLUMP));
    public static final Item TOXIC_RESIN_BRICK = registerItem("toxic_resin_brick", Item::new);
    public static final Item JADE_RESIN_CLUMP = registerBlockItem("jade_resin_clump", createBlockItemWithUniqueName(ModBlocks.JADE_RESIN_CLUMP));
    public static final Item JADE_RESIN_BRICK = registerItem("jade_resin_brick", Item::new);
    public static final Item BUBBLE_RESIN_CLUMP = registerBlockItem("bubble_resin_clump", createBlockItemWithUniqueName(ModBlocks.BUBBLE_RESIN_CLUMP));
    public static final Item BUBBLE_RESIN_BRICK = registerItem("bubble_resin_brick", Item::new);
    public static final Item OCEAN_RESIN_CLUMP = registerBlockItem("ocean_resin_clump", createBlockItemWithUniqueName(ModBlocks.OCEAN_RESIN_CLUMP));
    public static final Item OCEAN_RESIN_BRICK = registerItem("ocean_resin_brick", Item::new);
    public static final Item EMERALD_RESIN_CLUMP = registerBlockItem("emerald_resin_clump", createBlockItemWithUniqueName(ModBlocks.EMERALD_RESIN_CLUMP));
    public static final Item EMERALD_RESIN_BRICK = registerItem("emerald_resin_brick", Item::new);
    public static final Item DUSK_RESIN_CLUMP = registerBlockItem("dusk_resin_clump", createBlockItemWithUniqueName(ModBlocks.DUSK_RESIN_CLUMP));
    public static final Item DUSK_RESIN_BRICK = registerItem("dusk_resin_brick", Item::new);
    public static final Item DAYBREAK_RESIN_CLUMP = registerBlockItem("daybreak_resin_clump", createBlockItemWithUniqueName(ModBlocks.DAYBREAK_RESIN_CLUMP));
    public static final Item DAYBREAK_RESIN_BRICK = registerItem("daybreak_resin_brick", Item::new);
    public static final Item SILT_RESIN_CLUMP = registerBlockItem("silt_resin_clump", createBlockItemWithUniqueName(ModBlocks.SILT_RESIN_CLUMP));
    public static final Item SILT_RESIN_BRICK = registerItem("silt_resin_brick", Item::new);
    public static final Item GRAPHITE_RESIN_CLUMP = registerBlockItem("graphite_resin_clump", createBlockItemWithUniqueName(ModBlocks.GRAPHITE_RESIN_CLUMP));
    public static final Item GRAPHITE_RESIN_BRICK = registerItem("graphite_resin_brick", Item::new);
    public static final Item OBSIDIAN_RESIN_CLUMP = registerBlockItem("obsidian_resin_clump", createBlockItemWithUniqueName(ModBlocks.OBSIDIAN_RESIN_CLUMP));
    public static final Item OBSIDIAN_RESIN_BRICK = registerItem("obsidian_resin_brick", Item::new);
    public static final Item COCOA_RESIN_CLUMP = registerBlockItem("cocoa_resin_clump", createBlockItemWithUniqueName(ModBlocks.COCOA_RESIN_CLUMP));
    public static final Item COCOA_RESIN_BRICK = registerItem("cocoa_resin_brick", Item::new);

    public static final Item ABERRANT_AMETHYST_SHARD = registerItem("aberrant_amethyst_shard", Item::new);
    public static final Item ABERRANT_NETHER_BRICK = registerItem("aberrant_nether_brick", Item::new);

    public static final Item BRASS_RESIN_CLUMP = registerBlockItem("brass_resin_clump", createBlockItemWithUniqueName(ModBlocks.BRASS_RESIN_CLUMP));
    public static final Item BRASS_RESIN_BRICK = registerItem("brass_resin_brick", Item::new);
    public static final Item DANDELION_RESIN_CLUMP = registerBlockItem("dandelion_resin_clump", createBlockItemWithUniqueName(ModBlocks.DANDELION_RESIN_CLUMP));
    public static final Item DANDELION_RESIN_BRICK = registerItem("dandelion_resin_brick", Item::new);
    public static final Item BOG_RESIN_CLUMP = registerBlockItem("bog_resin_clump", createBlockItemWithUniqueName(ModBlocks.BOG_RESIN_CLUMP));
    public static final Item BOG_RESIN_BRICK = registerItem("bog_resin_brick", Item::new);
    public static final Item SCULK_RESIN_CLUMP = registerBlockItem("sculk_resin_clump", createBlockItemWithUniqueName(ModBlocks.SCULK_RESIN_CLUMP));
    public static final Item SCULK_RESIN_BRICK = registerItem("sculk_resin_brick", Item::new);
    public static final Item RETRO_RESIN_CLUMP = registerBlockItem("retro_resin_clump", createBlockItemWithUniqueName(ModBlocks.RETRO_RESIN_CLUMP));
    public static final Item RETRO_RESIN_BRICK = registerItem("retro_resin_brick", Item::new);
    public static final Item DUST_RESIN_CLUMP = registerBlockItem("dust_resin_clump", createBlockItemWithUniqueName(ModBlocks.DUST_RESIN_CLUMP));
    public static final Item DUST_RESIN_BRICK = registerItem("dust_resin_brick", Item::new);
    public static final Item BLOOD_RESIN_CLUMP = registerBlockItem("blood_resin_clump", createBlockItemWithUniqueName(ModBlocks.BLOOD_RESIN_CLUMP));
    public static final Item BLOOD_RESIN_BRICK = registerItem("blood_resin_brick", Item::new);
    public static final Item RUBY_RESIN_CLUMP = registerBlockItem("ruby_resin_clump", createBlockItemWithUniqueName(ModBlocks.RUBY_RESIN_CLUMP));
    public static final Item RUBY_RESIN_BRICK = registerItem("ruby_resin_brick", Item::new);
    public static final Item PEARL_RESIN_CLUMP = registerBlockItem("pearl_resin_clump", createBlockItemWithUniqueName(ModBlocks.PEARL_RESIN_CLUMP));
    public static final Item PEARL_RESIN_BRICK = registerItem("pearl_resin_brick", Item::new);
    public static final Item SNOWY_RESIN_CLUMP = registerBlockItem("snowy_resin_clump", createBlockItemWithUniqueName(ModBlocks.SNOWY_RESIN_CLUMP));
    public static final Item SNOWY_RESIN_BRICK = registerItem("snowy_resin_brick", Item::new);
    public static final Item SUBZERO_RESIN_CLUMP = registerBlockItem("subzero_resin_clump", createBlockItemWithUniqueName(ModBlocks.SUBZERO_RESIN_CLUMP));
    public static final Item SUBZERO_RESIN_BRICK = registerItem("subzero_resin_brick", Item::new);
    public static final Item GEM_RESIN_CLUMP = registerBlockItem("gem_resin_clump", createBlockItemWithUniqueName(ModBlocks.GEM_RESIN_CLUMP));
    public static final Item GEM_RESIN_BRICK = registerItem("gem_resin_brick", Item::new);
    public static final Item ROTTEN_RESIN_CLUMP = registerBlockItem("rotten_resin_clump", createBlockItemWithUniqueName(ModBlocks.ROTTEN_RESIN_CLUMP));
    public static final Item ROTTEN_RESIN_BRICK = registerItem("rotten_resin_brick", Item::new);
    public static final Item GRAPE_RESIN_CLUMP = registerBlockItem("grape_resin_clump", createBlockItemWithUniqueName(ModBlocks.GRAPE_RESIN_CLUMP));
    public static final Item GRAPE_RESIN_BRICK = registerItem("grape_resin_brick", Item::new);
    public static final Item REDSTONE_RESIN_CLUMP = registerBlockItem("redstone_resin_clump", createBlockItemWithUniqueName(ModBlocks.REDSTONE_RESIN_CLUMP));
    public static final Item REDSTONE_RESIN_BRICK = registerItem("redstone_resin_brick", Item::new);
    public static final Item COPPER_RESIN_CLUMP = registerBlockItem("copper_resin_clump", createBlockItemWithUniqueName(ModBlocks.COPPER_RESIN_CLUMP));
    public static final Item COPPER_RESIN_BRICK = registerItem("copper_resin_brick", Item::new);

    public static final Item SWEETBERRY_RESIN_CLUMP = registerBlockItem("sweetberry_resin_clump", createBlockItemWithUniqueName(ModBlocks.SWEETBERRY_RESIN_CLUMP));
    public static final Item SWEETBERRY_RESIN_BRICK = registerItem("sweetberry_resin_brick", Item::new);
    public static final Item KELP_RESIN_CLUMP = registerBlockItem("kelp_resin_clump", createBlockItemWithUniqueName(ModBlocks.KELP_RESIN_CLUMP));
    public static final Item KELP_RESIN_BRICK = registerItem("kelp_resin_brick", Item::new);
    public static final Item GLITTER_RESIN_CLUMP = registerBlockItem("glitter_resin_clump", createBlockItemWithUniqueName(ModBlocks.GLITTER_RESIN_CLUMP));
    public static final Item GLITTER_RESIN_BRICK = registerItem("glitter_resin_brick", Item::new);
    public static final Item BLAZE_RESIN_CLUMP = registerBlockItem("blaze_resin_clump", createBlockItemWithUniqueName(ModBlocks.BLAZE_RESIN_CLUMP));
    public static final Item BLAZE_RESIN_BRICK = registerItem("blaze_resin_brick", Item::new);
    public static final Item ZAP_RESIN_CLUMP = registerBlockItem("zap_resin_clump", createBlockItemWithUniqueName(ModBlocks.ZAP_RESIN_CLUMP));
    public static final Item ZAP_RESIN_BRICK = registerItem("zap_resin_brick", Item::new);
    public static final Item NIGHTWAY_RESIN_CLUMP = registerBlockItem("nightway_resin_clump", createBlockItemWithUniqueName(ModBlocks.NIGHTWAY_RESIN_CLUMP));
    public static final Item NIGHTWAY_RESIN_BRICK = registerItem("nightway_resin_brick", Item::new);
    public static final Item RIPE_RESIN_CLUMP = registerBlockItem("ripe_resin_clump", createBlockItemWithUniqueName(ModBlocks.RIPE_RESIN_CLUMP));
    public static final Item RIPE_RESIN_BRICK = registerItem("ripe_resin_brick", Item::new);
    public static final Item SLUDGE_RESIN_CLUMP = registerBlockItem("sludge_resin_clump", createBlockItemWithUniqueName(ModBlocks.SLUDGE_RESIN_CLUMP));
    public static final Item SLUDGE_RESIN_BRICK = registerItem("sludge_resin_brick", Item::new);
    public static final Item ARMADILLO_RESIN_CLUMP = registerBlockItem("armadillo_resin_clump", createBlockItemWithUniqueName(ModBlocks.ARMADILLO_RESIN_CLUMP));
    public static final Item ARMADILLO_RESIN_BRICK = registerItem("armadillo_resin_brick", Item::new);

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Bauen.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Bauen.MOD_ID, name)))));
    }

    public static void registerModItems() {
        Bauen.LOGGER.info(Bauen.MOD_ID + " || Registering ModItems");
    }

    public static Item registerBlockItem(String name, Function<Item.Properties, Item> function) {
        Item item = function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Bauen.MOD_ID, name))));
        if (item instanceof BlockItem blockItem) {
            blockItem.registerBlocks(Item.BY_BLOCK, item);
        }

        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Bauen.MOD_ID, name), item);
    }

    // Line 1636 in Items.java
    private static Function<Item.Properties, Item> createBlockItemWithUniqueName(Block block) {
        return settings -> new BlockItem(block, settings.useItemDescriptionPrefix());
    }

    //? if >=26.2 {
    /*public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }
    *///?}

}

