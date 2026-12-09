package net.searchies.bauen.init;

//? if <26.1 {
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
//? } else {
/*import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
*///? }
import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
//? if >= 26.2 {
/*import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
*///? }
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
//? if >= 26.4 {
/*import net.minecraft.world.level.block.sounds.BlockSoundSets;
*///?}
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.searchies.bauen.Bauen;
import net.searchies.bauen.block.BuddingAberrantAmethystBlock;
import net.searchies.bauen.block.GoldHoardBlock;
import net.searchies.bauen.block.SeatBlock;

import java.util.Map;
import java.util.function.Function;

public class ModBlocks {

    private static final BlockBehaviour.Properties ABS_COPPER = BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(3.0F, 6.0F).instrument(NoteBlockInstrument.BASEDRUM).noOcclusion();
    //? if <26.2 {
    private static final BlockBehaviour.Properties ABS_COPPER_BLOCK = BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK);
    private static final BlockBehaviour.Properties ABS_CHAIN = BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_CHAIN.unaffected());
    //?} else {
    
    /*private static final BlockBehaviour.Properties ABS_COPPER_BLOCK = BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK.weathering().unaffected());
    private static final BlockBehaviour.Properties ABS_CHAIN = BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_CHAIN.weathering().unaffected());
    *///?}
    private static final BlockBehaviour.Properties ABS_BRICKS = BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS);
    private static final BlockBehaviour.Properties ABS_COBBLE = BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE).strength(3.0F);
    private static final BlockBehaviour.Properties ABS_DOOR = BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR);
    private static final BlockBehaviour.Properties ABS_TRAPDOOR = BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(3.0F, 6.0F).noOcclusion().isValidSpawn(Blocks::never);
    private static final BlockBehaviour.Properties ABS_MUD = BlockBehaviour.Properties.ofFullCopy(Blocks.MUD);
    private static final BlockBehaviour.Properties ABS_TUFF = BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF);
    private static final BlockBehaviour.Properties ABS_CALCITE = BlockBehaviour.Properties.ofFullCopy(Blocks.CALCITE);
    private static final BlockBehaviour.Properties ABS_DRIPSTONE = BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK);
    private static final BlockBehaviour.Properties ABS_ICE = BlockBehaviour.Properties.ofFullCopy(Blocks.ICE);
    private static final BlockBehaviour.Properties ABS_PACKED_ICE = BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_ICE);
    private static final BlockBehaviour.Properties ABS_SEA_LANTERN = BlockBehaviour.Properties.ofFullCopy(Blocks.SEA_LANTERN);
    private static final BlockBehaviour.Properties ABS_PRISMARINE = BlockBehaviour.Properties.ofFullCopy(Blocks.PRISMARINE);
    private static final BlockBehaviour.Properties ABS_SANDSTONE = BlockBehaviour.Properties.ofFullCopy(Blocks.SANDSTONE);
    private static final BlockBehaviour.Properties ABS_SOUL_SAND = BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_SAND);
    private static final BlockBehaviour.Properties ABS_SOUL_SOIL = BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_SOIL);
    private static final BlockBehaviour.Properties ABS_TERRACOTA = BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA);
    //? if <26.2 {
    private static final BlockBehaviour.Properties ABS_WOOL = BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL);
    private static final BlockBehaviour.Properties ABS_CONCRETE = BlockBehaviour.Properties.ofFullCopy(Blocks.RED_CONCRETE);
    //?} else {
    
    /*private static final BlockBehaviour.Properties ABS_WOOL = BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.red());
    private static final BlockBehaviour.Properties ABS_CONCRETE = BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.red());
    *///?}
    private static final BlockBehaviour.Properties ABS_RESIN_BLOCK = BlockBehaviour.Properties.ofFullCopy(Blocks.RESIN_BLOCK);
    private static final BlockBehaviour.Properties ABS_CLUMPS = BlockBehaviour.Properties.ofFullCopy(Blocks.RESIN_CLUMP);
    private static final BlockBehaviour.Properties ABS_AMETHYST = BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK);
    private static final BlockBehaviour.Properties ABS_BUDDING_AMETHYST = BlockBehaviour.Properties.ofFullCopy(Blocks.BUDDING_AMETHYST);
    private static final BlockBehaviour.Properties ABS_AMETHYST_CLUSTER = BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_CLUSTER);
    private static final BlockBehaviour.Properties ABS_LARGE_AMETHYST_BUD = BlockBehaviour.Properties.ofFullCopy(Blocks.LARGE_AMETHYST_BUD);
    private static final BlockBehaviour.Properties ABS_MEDIUM_AMETHYST_BUD = BlockBehaviour.Properties.ofFullCopy(Blocks.MEDIUM_AMETHYST_BUD);
    private static final BlockBehaviour.Properties ABS_SMALL_AMETHYST_BUD = BlockBehaviour.Properties.ofFullCopy(Blocks.SMALL_AMETHYST_BUD);
    private static final BlockBehaviour.Properties ABS_NETHER_BRICKS = BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICKS);
    private static final BlockBehaviour.Properties ABS_RED_NETHER_BRICKS = BlockBehaviour.Properties.ofFullCopy(Blocks.RED_NETHER_BRICKS);

    public static final Block MOSSY_BRICKS = registerBlock("mossy_bricks", ABS_BRICKS);
    public static final Block MOSSY_BRICKS_STAIRS = registerCustomBlock("mossy_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_BRICKS_SLAB = registerCustomBlock("mossy_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_BRICKS_WALL = registerCustomBlock("mossy_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CRACKED_BRICKS = registerBlock("cracked_bricks", ABS_BRICKS);
    public static final Block CRACKED_BRICKS_STAIRS = registerCustomBlock("cracked_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_BRICKS_SLAB = registerCustomBlock("cracked_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_BRICKS_WALL = registerCustomBlock("cracked_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CHISELED_BRICKS = registerBlock("chiseled_bricks", ABS_BRICKS);
    public static final Block CHISELED_BRICKS_STAIRS = registerCustomBlock("chiseled_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CHISELED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CHISELED_BRICKS_SLAB = registerCustomBlock("chiseled_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CHISELED_BRICKS_WALL = registerCustomBlock("chiseled_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MOSSY_CHISELED_BRICKS = registerBlock("mossy_chiseled_bricks", ABS_BRICKS);
    public static final Block MOSSY_CHISELED_BRICKS_STAIRS = registerCustomBlock("mossy_chiseled_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_CHISELED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_CHISELED_BRICKS_SLAB = registerCustomBlock("mossy_chiseled_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_CHISELED_BRICKS_WALL = registerCustomBlock("mossy_chiseled_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CRACKED_CHISELED_BRICKS = registerBlock("cracked_chiseled_bricks", ABS_BRICKS);
    public static final Block CRACKED_CHISELED_BRICKS_STAIRS = registerCustomBlock("cracked_chiseled_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_CHISELED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_CHISELED_BRICKS_SLAB = registerCustomBlock("cracked_chiseled_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_CHISELED_BRICKS_WALL = registerCustomBlock("cracked_chiseled_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CUT_GOLD = registerBlock("cut_gold", ABS_COPPER);
    public static final Block CUT_GOLD_STAIRS = registerCustomBlock("cut_gold_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CUT_GOLD.defaultBlockState(), ABS_COPPER), ABS_COPPER);
    public static final Block CUT_GOLD_SLAB = registerCustomBlock("cut_gold_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_COPPER), ABS_COPPER);
    public static final Block CUT_GOLD_WALL = registerCustomBlock("cut_gold_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_COPPER), ABS_COPPER);

    public static final Block CHISELED_GOLD = registerBlock("chiseled_gold", ABS_COPPER);
    public static final Block GOLD_GRATE = registerBlock("gold_grate", ABS_COPPER);
    public static final Block GOLD_CHAIN = registerCustomBlock("gold_chain", ChainBlock::new, ABS_CHAIN);
    public static final Block GOLD_LANTERN = registerCustomBlock("gold_lantern", LanternBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).strength(3.0F, 6.0F));
    public static final Block GOLD_BARS = registerCustomBlock("gold_bars", IronBarsBlock::new, ABS_COPPER);
    public static final Block GOLD_TRAPDOOR = registerCustomBlock("gold_trapdoor", settings -> new TrapDoorBlock(BlockSetType.COPPER, settings), ABS_TRAPDOOR);
    public static final Block GOLD_DOOR = registerCustomBlock("gold_door", settings -> new DoorBlock(BlockSetType.COPPER, settings), ABS_DOOR);
    public static final Block GOLD_COINS = registerCustomBlock("gold_coins", LeafLitterBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).replaceable().noCollision().sound(
                    //? if <26.4 {
                    SoundType.CHAIN
                    //?} else {
                    /*BlockSoundSets.CHAIN
                    *///?}
            ).pushReaction(
                    //? if <26.3 {
                    PushReaction.DESTROY
                    //? } else {
                    /*PushReaction.POPPED
                    *///?}
            ));

    public static final Block GOLD_HOARD = registerCustomBlock("gold_hoard", GoldHoardBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).replaceable().forceSolidOff().randomTicks().strength(2.0f,4.0f).requiresCorrectToolForDrops().sound(
                    //? if <26.4 {
                    SoundType.CHAIN
                     //?} else {
                    /*BlockSoundSets.CHAIN
                    *///?}
            ).isViewBlocking(
                    //? if <26.3 {
                    (state, world, pos) 
                    //?} else {
                    /*(state, world, pos, s)
                    *///?}
                    -> state.getValue(GoldHoardBlock.LAYERS) >= 8).pushReaction(
                    //? if <26.3 {
                    PushReaction.DESTROY
                    //? } else {
                    /*PushReaction.POPPED
                    *///?}
            ));
    public static final Block GOLD_HOARD_BLOCK = registerBlock("gold_hoard_block",
            BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).requiresCorrectToolForDrops().strength(3.0f,6.0f).sound(
                    //? if <26.4 {
                    SoundType.CHAIN
                     //?} else {
                    /*BlockSoundSets.CHAIN
                    *///?}
            ));

    public static final Block MIXED_COBBLESTONE = registerBlock("mixed_cobblestone", ABS_COBBLE);
    public static final Block MIXED_COBBLESTONE_STAIRS = registerCustomBlock("mixed_cobblestone_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MIXED_COBBLESTONE.defaultBlockState(), ABS_COBBLE), ABS_COBBLE);
    public static final Block MIXED_COBBLESTONE_SLAB = registerCustomBlock("mixed_cobblestone_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_COBBLE), ABS_COBBLE);
    public static final Block MIXED_COBBLESTONE_WALL = registerCustomBlock("mixed_cobblestone_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_COBBLE), ABS_COBBLE);

    public static final Block INDUSTRIAL_IRON_BLOCK = registerBlock("industrial_iron_block", ABS_COPPER);
    public static final Block INDUSTRIAL_IRON_STAIRS = registerCustomBlock("industrial_iron_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.INDUSTRIAL_IRON_BLOCK.defaultBlockState(), ABS_COPPER), ABS_COPPER);
    public static final Block INDUSTRIAL_IRON_SLAB = registerCustomBlock("industrial_iron_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_COPPER), ABS_COPPER);
    public static final Block INDUSTRIAL_IRON_WALL = registerCustomBlock("industrial_iron_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_COPPER), ABS_COPPER);

    public static final Block CUT_INDUSTRIAL_IRON = registerBlock("cut_industrial_iron", ABS_COPPER);
    public static final Block CUT_INDUSTRIAL_IRON_STAIRS = registerCustomBlock("cut_industrial_iron_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CUT_INDUSTRIAL_IRON.defaultBlockState(), ABS_COPPER), ABS_COPPER);
    public static final Block CUT_INDUSTRIAL_IRON_SLAB = registerCustomBlock("cut_industrial_iron_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_COPPER), ABS_COPPER);
    public static final Block CUT_INDUSTRIAL_IRON_WALL = registerCustomBlock("cut_industrial_iron_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_COPPER), ABS_COPPER);

    public static final Block CARVED_INDUSTRIAL_IRON = registerBlock("carved_industrial_iron", ABS_COPPER);
    public static final Block INDUSTRIAL_IRON_GRATE = registerBlock("industrial_iron_grate", ABS_COPPER);
    public static final Block INDUSTRIAL_IRON_TRAPDOOR = registerCustomBlock("industrial_iron_trapdoor", settings -> new TrapDoorBlock(BlockSetType.COPPER, settings), ABS_TRAPDOOR);
    public static final Block INDUSTRIAL_IRON_DOOR = registerCustomBlock("industrial_iron_door", settings -> new DoorBlock(BlockSetType.COPPER, settings), ABS_DOOR);

    public static final Block ICE_STAIRS = registerCustomBlock("ice_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(Blocks.ICE.defaultBlockState(), ABS_ICE), ABS_ICE);
    public static final Block ICE_SLAB = registerCustomBlock("ice_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_ICE), ABS_ICE);
    public static final Block ICE_WALL = registerCustomBlock("ice_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_ICE), ABS_ICE);

    public static final Block PACKED_ICE_STAIRS = registerCustomBlock("packed_ice_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(Blocks.PACKED_ICE.defaultBlockState(), ABS_PACKED_ICE), ABS_PACKED_ICE);
    public static final Block PACKED_ICE_SLAB = registerCustomBlock("packed_ice_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_PACKED_ICE), ABS_PACKED_ICE);
    public static final Block PACKED_ICE_WALL = registerCustomBlock("packed_ice_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_PACKED_ICE), ABS_PACKED_ICE);

    public static final Block MUD_STAIRS = registerCustomBlock("mud_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(Blocks.MUD.defaultBlockState(), ABS_MUD), ABS_MUD);
    public static final Block MUD_SLAB = registerCustomBlock("mud_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_MUD), ABS_MUD);
    public static final Block MUD_WALL = registerCustomBlock("mud_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_MUD), ABS_MUD);

    public static final Block MOSSY_PACKED_MUD = registerBlock("mossy_packed_mud", ABS_MUD);
    public static final Block MOSSY_PACKED_MUD_STAIRS = registerCustomBlock("mossy_packed_mud_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_PACKED_MUD.defaultBlockState(), ABS_MUD), ABS_MUD);
    public static final Block MOSSY_PACKED_MUD_SLAB = registerCustomBlock("mossy_packed_mud_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_MUD), ABS_MUD);
    public static final Block MOSSY_PACKED_MUD_WALL = registerCustomBlock("mossy_packed_mud_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_MUD), ABS_MUD);

    public static final Block MOSSY_MUD_BRICKS = registerBlock("mossy_mud_bricks", ABS_BRICKS);
    public static final Block MOSSY_MUD_BRICKS_STAIRS = registerCustomBlock("mossy_mud_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_MUD_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_MUD_BRICKS_SLAB = registerCustomBlock("mossy_mud_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_MUD_BRICKS_WALL = registerCustomBlock("mossy_mud_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MOSSY_TUFF_BRICKS = registerBlock("mossy_tuff_bricks", ABS_TUFF);
    public static final Block MOSSY_TUFF_BRICKS_STAIRS = registerCustomBlock("mossy_tuff_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_TUFF_BRICKS.defaultBlockState(), ABS_TUFF), ABS_TUFF);
    public static final Block MOSSY_TUFF_BRICKS_SLAB = registerCustomBlock("mossy_tuff_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TUFF), ABS_TUFF);
    public static final Block MOSSY_TUFF_BRICKS_WALL = registerCustomBlock("mossy_tuff_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TUFF), ABS_TUFF);

    public static final Block CRACKED_TUFF_BRICKS = registerBlock("cracked_tuff_bricks", ABS_TUFF);
    public static final Block CRACKED_TUFF_BRICKS_STAIRS = registerCustomBlock("cracked_tuff_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_TUFF_BRICKS.defaultBlockState(), ABS_TUFF), ABS_TUFF);
    public static final Block CRACKED_TUFF_BRICKS_SLAB = registerCustomBlock("cracked_tuff_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TUFF), ABS_TUFF);
    public static final Block CRACKED_TUFF_BRICKS_WALL = registerCustomBlock("cracked_tuff_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TUFF), ABS_TUFF);

    public static final Block SCULKED_DEEPSLATE_BRICKS = registerBlock("sculked_deepslate_bricks", ABS_BRICKS);
    public static final Block SCULKED_DEEPSLATE_BRICKS_STAIRS = registerCustomBlock("sculked_deepslate_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SCULKED_DEEPSLATE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block SCULKED_DEEPSLATE_BRICKS_SLAB = registerCustomBlock("sculked_deepslate_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SCULKED_DEEPSLATE_BRICKS_WALL = registerCustomBlock("sculked_deepslate_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MIDNIGHT_BRICKS = registerBlock("midnight_bricks", ABS_BRICKS);
    public static final Block MIDNIGHT_BRICKS_STAIRS = registerCustomBlock("midnight_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MIDNIGHT_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MIDNIGHT_BRICKS_SLAB = registerCustomBlock("midnight_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MIDNIGHT_BRICKS_WALL = registerCustomBlock("midnight_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MOSSY_MIDNIGHT_BRICKS = registerBlock("mossy_midnight_bricks", ABS_BRICKS);
    public static final Block MOSSY_MIDNIGHT_BRICKS_STAIRS = registerCustomBlock("mossy_midnight_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_MIDNIGHT_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_MIDNIGHT_BRICKS_SLAB = registerCustomBlock("mossy_midnight_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_MIDNIGHT_BRICKS_WALL = registerCustomBlock("mossy_midnight_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CRACKED_MIDNIGHT_BRICKS = registerBlock("cracked_midnight_bricks", ABS_BRICKS);
    public static final Block CRACKED_MIDNIGHT_BRICKS_STAIRS = registerCustomBlock("cracked_midnight_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_MIDNIGHT_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_MIDNIGHT_BRICKS_SLAB = registerCustomBlock("cracked_midnight_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_MIDNIGHT_BRICKS_WALL = registerCustomBlock("cracked_midnight_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CHISELED_MIDNIGHT_BRICKS = registerBlock("chiseled_midnight_bricks", ABS_BRICKS);
    public static final Block CHISELED_MIDNIGHT_BRICKS_STAIRS = registerCustomBlock("chiseled_midnight_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CHISELED_MIDNIGHT_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CHISELED_MIDNIGHT_BRICKS_SLAB = registerCustomBlock("chiseled_midnight_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CHISELED_MIDNIGHT_BRICKS_WALL = registerCustomBlock("chiseled_midnight_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MOSSY_CHISELED_MIDNIGHT_BRICKS = registerBlock("mossy_chiseled_midnight_bricks", ABS_BRICKS);
    public static final Block MOSSY_CHISELED_MIDNIGHT_BRICKS_STAIRS = registerCustomBlock("mossy_chiseled_midnight_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_CHISELED_MIDNIGHT_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_CHISELED_MIDNIGHT_BRICKS_SLAB = registerCustomBlock("mossy_chiseled_midnight_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_CHISELED_MIDNIGHT_BRICKS_WALL = registerCustomBlock("mossy_chiseled_midnight_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CRACKED_CHISELED_MIDNIGHT_BRICKS = registerBlock("cracked_chiseled_midnight_bricks", ABS_BRICKS);
    public static final Block CRACKED_CHISELED_MIDNIGHT_BRICKS_STAIRS = registerCustomBlock("cracked_chiseled_midnight_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_CHISELED_MIDNIGHT_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_CHISELED_MIDNIGHT_BRICKS_SLAB = registerCustomBlock("cracked_chiseled_midnight_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_CHISELED_MIDNIGHT_BRICKS_WALL = registerCustomBlock("cracked_chiseled_midnight_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block KAOLIN_CLAY = registerBlock("kaolin_clay", BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY));

    public static final Block TREATED_BRICKS = registerBlock("treated_bricks", ABS_BRICKS);
    public static final Block TREATED_BRICKS_STAIRS = registerCustomBlock("treated_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.TREATED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block TREATED_BRICKS_SLAB = registerCustomBlock("treated_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block TREATED_BRICKS_WALL = registerCustomBlock("treated_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MOSSY_TREATED_BRICKS = registerBlock("mossy_treated_bricks", ABS_BRICKS);
    public static final Block MOSSY_TREATED_BRICKS_STAIRS = registerCustomBlock("mossy_treated_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_TREATED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_TREATED_BRICKS_SLAB = registerCustomBlock("mossy_treated_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_TREATED_BRICKS_WALL = registerCustomBlock("mossy_treated_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CRACKED_TREATED_BRICKS = registerBlock("cracked_treated_bricks", ABS_BRICKS);
    public static final Block CRACKED_TREATED_BRICKS_STAIRS = registerCustomBlock("cracked_treated_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_TREATED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_TREATED_BRICKS_SLAB = registerCustomBlock("cracked_treated_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_TREATED_BRICKS_WALL = registerCustomBlock("cracked_treated_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CHISELED_TREATED_BRICKS = registerBlock("chiseled_treated_bricks", ABS_BRICKS);
    public static final Block CHISELED_TREATED_BRICKS_STAIRS = registerCustomBlock("chiseled_treated_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_TREATED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CHISELED_TREATED_BRICKS_SLAB = registerCustomBlock("chiseled_treated_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CHISELED_TREATED_BRICKS_WALL = registerCustomBlock("chiseled_treated_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MOSSY_CHISELED_TREATED_BRICKS = registerBlock("mossy_chiseled_treated_bricks", ABS_BRICKS);
    public static final Block MOSSY_CHISELED_TREATED_BRICKS_STAIRS = registerCustomBlock("mossy_chiseled_treated_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_CHISELED_TREATED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_CHISELED_TREATED_BRICKS_SLAB = registerCustomBlock("mossy_chiseled_treated_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_CHISELED_TREATED_BRICKS_WALL = registerCustomBlock("mossy_chiseled_treated_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CRACKED_CHISELED_TREATED_BRICKS = registerBlock("cracked_chiseled_treated_bricks", ABS_BRICKS);
    public static final Block CRACKED_CHISELED_TREATED_BRICKS_STAIRS = registerCustomBlock("cracked_chiseled_treated_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_CHISELED_TREATED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_CHISELED_TREATED_BRICKS_SLAB = registerCustomBlock("cracked_chiseled_treated_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_CHISELED_TREATED_BRICKS_WALL = registerCustomBlock("cracked_chiseled_treated_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MIXED_BRICKS = registerBlock("mixed_bricks", ABS_BRICKS);
    public static final Block MIXED_BRICKS_STAIRS = registerCustomBlock("mixed_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MIXED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MIXED_BRICKS_SLAB = registerCustomBlock("mixed_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MIXED_BRICKS_WALL = registerCustomBlock("mixed_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MOSSY_MIXED_BRICKS = registerBlock("mossy_mixed_bricks", ABS_BRICKS);
    public static final Block MOSSY_MIXED_BRICKS_STAIRS = registerCustomBlock("mossy_mixed_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_MIXED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_MIXED_BRICKS_SLAB = registerCustomBlock("mossy_mixed_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_MIXED_BRICKS_WALL = registerCustomBlock("mossy_mixed_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CRACKED_MIXED_BRICKS = registerBlock("cracked_mixed_bricks", ABS_BRICKS);
    public static final Block CRACKED_MIXED_BRICKS_STAIRS = registerCustomBlock("cracked_mixed_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_MIXED_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_MIXED_BRICKS_SLAB = registerCustomBlock("cracked_mixed_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_MIXED_BRICKS_WALL = registerCustomBlock("cracked_mixed_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block POLISHED_CALCITE = registerBlock("polished_calcite", ABS_CALCITE);
    public static final Block POLISHED_CALCITE_STAIRS = registerCustomBlock("polished_calcite_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.POLISHED_CALCITE.defaultBlockState(), ABS_CALCITE), ABS_CALCITE);
    public static final Block POLISHED_CALCITE_SLAB = registerCustomBlock("polished_calcite_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CALCITE), ABS_CALCITE);
    public static final Block POLISHED_CALCITE_WALL = registerCustomBlock("polished_calcite_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CALCITE), ABS_CALCITE);

    public static final Block POLISHED_CALCITE_BRICKS = registerBlock("polished_calcite_bricks", ABS_CALCITE);
    public static final Block POLISHED_CALCITE_BRICKS_STAIRS = registerCustomBlock("polished_calcite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.POLISHED_CALCITE_BRICKS.defaultBlockState(), ABS_CALCITE), ABS_CALCITE);
    public static final Block POLISHED_CALCITE_BRICKS_SLAB = registerCustomBlock("polished_calcite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CALCITE), ABS_CALCITE);
    public static final Block POLISHED_CALCITE_BRICKS_WALL = registerCustomBlock("polished_calcite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CALCITE), ABS_CALCITE);

    public static final Block CALCITE_BRICKS = registerBlock("calcite_bricks", ABS_CALCITE);
    public static final Block CALCITE_BRICKS_STAIRS = registerCustomBlock("calcite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CALCITE_BRICKS.defaultBlockState(), ABS_CALCITE), ABS_CALCITE);
    public static final Block CALCITE_BRICKS_SLAB = registerCustomBlock("calcite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CALCITE), ABS_CALCITE);
    public static final Block CALCITE_BRICKS_WALL = registerCustomBlock("calcite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CALCITE), ABS_CALCITE);

    public static final Block MOSSY_CALCITE_BRICKS = registerBlock("mossy_calcite_bricks", ABS_CALCITE);
    public static final Block MOSSY_CALCITE_BRICKS_STAIRS = registerCustomBlock("mossy_calcite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_CALCITE_BRICKS.defaultBlockState(), ABS_CALCITE), ABS_CALCITE);
    public static final Block MOSSY_CALCITE_BRICKS_SLAB = registerCustomBlock("mossy_calcite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CALCITE), ABS_CALCITE);
    public static final Block MOSSY_CALCITE_BRICKS_WALL = registerCustomBlock("mossy_calcite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CALCITE), ABS_CALCITE);

    public static final Block CRACKED_CALCITE_BRICKS = registerBlock("cracked_calcite_bricks", ABS_CALCITE);
    public static final Block CRACKED_CALCITE_BRICKS_STAIRS = registerCustomBlock("cracked_calcite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_CALCITE_BRICKS.defaultBlockState(), ABS_CALCITE), ABS_CALCITE);
    public static final Block CRACKED_CALCITE_BRICKS_SLAB = registerCustomBlock("cracked_calcite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CALCITE), ABS_CALCITE);
    public static final Block CRACKED_CALCITE_BRICKS_WALL = registerCustomBlock("cracked_calcite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CALCITE), ABS_CALCITE);

    public static final Block POLISHED_ANDESITE_BRICKS = registerBlock("polished_andesite_bricks", ABS_BRICKS);
    public static final Block POLISHED_ANDESITE_BRICKS_STAIRS = registerCustomBlock("polished_andesite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.POLISHED_ANDESITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block POLISHED_ANDESITE_BRICKS_SLAB = registerCustomBlock("polished_andesite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block POLISHED_ANDESITE_BRICKS_WALL = registerCustomBlock("polished_andesite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block ANDESITE_BRICKS = registerBlock("andesite_bricks", ABS_BRICKS);
    public static final Block ANDESITE_BRICKS_STAIRS = registerCustomBlock("andesite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ANDESITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block ANDESITE_BRICKS_SLAB = registerCustomBlock("andesite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block ANDESITE_BRICKS_WALL = registerCustomBlock("andesite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MOSSY_ANDESITE_BRICKS = registerBlock("mossy_andesite_bricks", ABS_BRICKS);
    public static final Block MOSSY_ANDESITE_BRICKS_STAIRS = registerCustomBlock("mossy_andesite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_ANDESITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_ANDESITE_BRICKS_SLAB = registerCustomBlock("mossy_andesite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_ANDESITE_BRICKS_WALL = registerCustomBlock("mossy_andesite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CRACKED_ANDESITE_BRICKS = registerBlock("cracked_andesite_bricks", ABS_BRICKS);
    public static final Block CRACKED_ANDESITE_BRICKS_STAIRS = registerCustomBlock("cracked_andesite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_ANDESITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_ANDESITE_BRICKS_SLAB = registerCustomBlock("cracked_andesite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_ANDESITE_BRICKS_WALL = registerCustomBlock("cracked_andesite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block POLISHED_DIORITE_BRICKS = registerBlock("polished_diorite_bricks", ABS_BRICKS);
    public static final Block POLISHED_DIORITE_BRICKS_STAIRS = registerCustomBlock("polished_diorite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.POLISHED_DIORITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block POLISHED_DIORITE_BRICKS_SLAB = registerCustomBlock("polished_diorite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block POLISHED_DIORITE_BRICKS_WALL = registerCustomBlock("polished_diorite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block DIORITE_BRICKS = registerBlock("diorite_bricks", ABS_BRICKS);
    public static final Block DIORITE_BRICKS_STAIRS = registerCustomBlock("diorite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DIORITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block DIORITE_BRICKS_SLAB = registerCustomBlock("diorite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block DIORITE_BRICKS_WALL = registerCustomBlock("diorite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MOSSY_DIORITE_BRICKS = registerBlock("mossy_diorite_bricks", ABS_BRICKS);
    public static final Block MOSSY_DIORITE_BRICKS_STAIRS = registerCustomBlock("mossy_diorite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_DIORITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_DIORITE_BRICKS_SLAB = registerCustomBlock("mossy_diorite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_DIORITE_BRICKS_WALL = registerCustomBlock("mossy_diorite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CRACKED_DIORITE_BRICKS = registerBlock("cracked_diorite_bricks", ABS_BRICKS);
    public static final Block CRACKED_DIORITE_BRICKS_STAIRS = registerCustomBlock("cracked_diorite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_DIORITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_DIORITE_BRICKS_SLAB = registerCustomBlock("cracked_diorite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_DIORITE_BRICKS_WALL = registerCustomBlock("cracked_diorite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block POLISHED_DRIPSTONE = registerBlock("polished_dripstone", ABS_DRIPSTONE);
    public static final Block POLISHED_DRIPSTONE_STAIRS = registerCustomBlock("polished_dripstone_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.POLISHED_DRIPSTONE.defaultBlockState(), ABS_DRIPSTONE), ABS_DRIPSTONE);
    public static final Block POLISHED_DRIPSTONE_SLAB = registerCustomBlock("polished_dripstone_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_DRIPSTONE), ABS_DRIPSTONE);
    public static final Block POLISHED_DRIPSTONE_WALL = registerCustomBlock("polished_dripstone_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_DRIPSTONE), ABS_DRIPSTONE);

    public static final Block DRIPSTONE_BRICKS = registerBlock("dripstone_bricks", ABS_DRIPSTONE);
    public static final Block DRIPSTONE_BRICKS_STAIRS = registerCustomBlock("dripstone_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DRIPSTONE_BRICKS.defaultBlockState(), ABS_DRIPSTONE), ABS_DRIPSTONE);
    public static final Block DRIPSTONE_BRICKS_SLAB = registerCustomBlock("dripstone_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_DRIPSTONE), ABS_DRIPSTONE);
    public static final Block DRIPSTONE_BRICKS_WALL = registerCustomBlock("dripstone_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_DRIPSTONE), ABS_DRIPSTONE);

    public static final Block POLISHED_DRIPSTONE_BRICKS = registerBlock("polished_dripstone_bricks", ABS_DRIPSTONE);
    public static final Block POLISHED_DRIPSTONE_BRICKS_STAIRS = registerCustomBlock("polished_dripstone_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.POLISHED_DRIPSTONE_BRICKS.defaultBlockState(), ABS_DRIPSTONE), ABS_DRIPSTONE);
    public static final Block POLISHED_DRIPSTONE_BRICKS_SLAB = registerCustomBlock("polished_dripstone_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_DRIPSTONE), ABS_DRIPSTONE);
    public static final Block POLISHED_DRIPSTONE_BRICKS_WALL = registerCustomBlock("polished_dripstone_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_DRIPSTONE), ABS_DRIPSTONE);

    public static final Block MOSSY_DRIPSTONE_BRICKS = registerBlock("mossy_dripstone_bricks", ABS_DRIPSTONE);
    public static final Block MOSSY_DRIPSTONE_BRICKS_STAIRS = registerCustomBlock("mossy_dripstone_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_DRIPSTONE_BRICKS.defaultBlockState(), ABS_DRIPSTONE), ABS_DRIPSTONE);
    public static final Block MOSSY_DRIPSTONE_BRICKS_SLAB = registerCustomBlock("mossy_dripstone_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_DRIPSTONE), ABS_DRIPSTONE);
    public static final Block MOSSY_DRIPSTONE_BRICKS_WALL = registerCustomBlock("mossy_dripstone_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_DRIPSTONE), ABS_DRIPSTONE);

    public static final Block CRACKED_DRIPSTONE_BRICKS = registerBlock("cracked_dripstone_bricks", ABS_DRIPSTONE);
    public static final Block CRACKED_DRIPSTONE_BRICKS_STAIRS = registerCustomBlock("cracked_dripstone_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_DRIPSTONE_BRICKS.defaultBlockState(), ABS_DRIPSTONE), ABS_DRIPSTONE);
    public static final Block CRACKED_DRIPSTONE_BRICKS_SLAB = registerCustomBlock("cracked_dripstone_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_DRIPSTONE), ABS_DRIPSTONE);
    public static final Block CRACKED_DRIPSTONE_BRICKS_WALL = registerCustomBlock("cracked_dripstone_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_DRIPSTONE), ABS_DRIPSTONE);

    public static final Block POLISHED_GRANITE_BRICKS = registerBlock("polished_granite_bricks", ABS_BRICKS);
    public static final Block POLISHED_GRANITE_BRICKS_STAIRS = registerCustomBlock("polished_granite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.POLISHED_GRANITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block POLISHED_GRANITE_BRICKS_SLAB = registerCustomBlock("polished_granite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block POLISHED_GRANITE_BRICKS_WALL = registerCustomBlock("polished_granite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block GRANITE_BRICKS = registerBlock("granite_bricks", ABS_BRICKS);
    public static final Block GRANITE_BRICKS_STAIRS = registerCustomBlock("granite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GRANITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block GRANITE_BRICKS_SLAB = registerCustomBlock("granite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block GRANITE_BRICKS_WALL = registerCustomBlock("granite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block MOSSY_GRANITE_BRICKS = registerBlock("mossy_granite_bricks", ABS_BRICKS);
    public static final Block MOSSY_GRANITE_BRICKS_STAIRS = registerCustomBlock("mossy_granite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.MOSSY_GRANITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_GRANITE_BRICKS_SLAB = registerCustomBlock("mossy_granite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block MOSSY_GRANITE_BRICKS_WALL = registerCustomBlock("mossy_granite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CRACKED_GRANITE_BRICKS = registerBlock("cracked_granite_bricks", ABS_BRICKS);
    public static final Block CRACKED_GRANITE_BRICKS_STAIRS = registerCustomBlock("cracked_granite_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_GRANITE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_GRANITE_BRICKS_SLAB = registerCustomBlock("cracked_granite_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_GRANITE_BRICKS_WALL = registerCustomBlock("cracked_granite_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block OCEANSLATE = registerBlock("oceanslate", ABS_BRICKS);
    public static final Block OCEANSLATE_STAIRS = registerCustomBlock("oceanslate_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.OCEANSLATE.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block OCEANSLATE_SLAB = registerCustomBlock("oceanslate_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block OCEANSLATE_WALL = registerCustomBlock("oceanslate_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block OCEANSLATE_BRICKS = registerBlock("oceanslate_bricks", ABS_BRICKS);
    public static final Block OCEANSLATE_BRICKS_STAIRS = registerCustomBlock("oceanslate_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.OCEANSLATE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block OCEANSLATE_BRICKS_SLAB = registerCustomBlock("oceanslate_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block OCEANSLATE_BRICKS_WALL = registerCustomBlock("oceanslate_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block OCEANSLATE_TILES = registerBlock("oceanslate_tiles", ABS_BRICKS);
    public static final Block OCEANSLATE_TILES_STAIRS = registerCustomBlock("oceanslate_tiles_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.OCEANSLATE_TILES.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block OCEANSLATE_TILES_SLAB = registerCustomBlock("oceanslate_tiles_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block OCEANSLATE_TILES_WALL = registerCustomBlock("oceanslate_tiles_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block POLISHED_OCEANSLATE = registerBlock("polished_oceanslate", ABS_BRICKS);
    public static final Block POLISHED_OCEANSLATE_STAIRS = registerCustomBlock("polished_oceanslate_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.POLISHED_OCEANSLATE.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block POLISHED_OCEANSLATE_SLAB = registerCustomBlock("polished_oceanslate_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block POLISHED_OCEANSLATE_WALL = registerCustomBlock("polished_oceanslate_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block CRACKED_OCEANSLATE_BRICKS = registerBlock("cracked_oceanslate_bricks", ABS_BRICKS);
    public static final Block CRACKED_OCEANSLATE_BRICKS_STAIRS = registerCustomBlock("cracked_oceanslate_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_OCEANSLATE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_OCEANSLATE_BRICKS_SLAB = registerCustomBlock("cracked_oceanslate_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CRACKED_OCEANSLATE_BRICKS_WALL = registerCustomBlock("cracked_oceanslate_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block KELPY_OCEANSLATE_BRICKS = registerBlock("kelpy_oceanslate_bricks", ABS_BRICKS);
    public static final Block KELPY_OCEANSLATE_BRICKS_STAIRS = registerCustomBlock("kelpy_oceanslate_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.KELPY_OCEANSLATE_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block KELPY_OCEANSLATE_BRICKS_SLAB = registerCustomBlock("kelpy_oceanslate_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block KELPY_OCEANSLATE_BRICKS_WALL = registerCustomBlock("kelpy_oceanslate_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);

    public static final Block RED_SEAT = registerCustomBlock("red_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.RED_WOOL
            //?} else {
            
            /*Blocks.WOOL.red()
             
            *///?}
    ).strength(0.4f));
    public static final Block ORANGE_SEAT = registerCustomBlock("orange_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.ORANGE_WOOL
            //?} else {
            
            /*Blocks.WOOL.orange()
             
            *///?}
    ).strength(0.4f));
    public static final Block YELLOW_SEAT = registerCustomBlock("yellow_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.YELLOW_WOOL
            //?} else {
            
            /*Blocks.WOOL.yellow()
             
            *///?}
    ).strength(0.4f));
    public static final Block LIME_SEAT = registerCustomBlock("lime_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIME_WOOL
            //?} else {
            
            /*Blocks.WOOL.lime()
             
            *///?}
    ).strength(0.4f));
    public static final Block GREEN_SEAT = registerCustomBlock("green_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GREEN_WOOL
            //?} else {
            
            /*Blocks.WOOL.green()
             
            *///?}
    ).strength(0.4f));
    public static final Block CYAN_SEAT = registerCustomBlock("cyan_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.CYAN_WOOL
            //?} else {
            
            /*Blocks.WOOL.cyan()
             
            *///?}
    ).strength(0.4f));
    public static final Block LIGHT_BLUE_SEAT = registerCustomBlock("light_blue_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_BLUE_WOOL
            //?} else {
            
            /*Blocks.WOOL.lightBlue()
             
            *///?}
    ).strength(0.4f));
    public static final Block BLUE_SEAT = registerCustomBlock("blue_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLUE_WOOL
            //?} else {
            
            /*Blocks.WOOL.blue()
             
            *///?}
    ).strength(0.4f));
    public static final Block PINK_SEAT = registerCustomBlock("pink_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PINK_WOOL
            //?} else {
            
            /*Blocks.WOOL.pink()
             
            *///?}
    ).strength(0.4f));
    public static final Block MAGENTA_SEAT = registerCustomBlock("magenta_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.MAGENTA_WOOL
            //?} else {
            
            /*Blocks.WOOL.magenta()
             
            *///?}
    ).strength(0.4f));
    public static final Block PURPLE_SEAT = registerCustomBlock("purple_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PURPLE_WOOL
            //?} else {
            
            /*Blocks.WOOL.purple()
             
            *///?}
    ).strength(0.4f));
    public static final Block BROWN_SEAT = registerCustomBlock("brown_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BROWN_WOOL
            //?} else {
            
            /*Blocks.WOOL.brown()
             
            *///?}
    ).strength(0.4f));
    public static final Block LIGHT_GRAY_SEAT = registerCustomBlock("light_gray_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_GRAY_WOOL
            //?} else {
            
            /*Blocks.WOOL.lightGray()
             
            *///?}
    ).strength(0.4f));
    public static final Block GRAY_SEAT = registerCustomBlock("gray_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GRAY_WOOL
            //?} else {
            
            /*Blocks.WOOL.gray()
             
            *///?}
    ).strength(0.4f));
    public static final Block BLACK_SEAT = registerCustomBlock("black_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLACK_WOOL
            //?} else {
            
            /*Blocks.WOOL.black()
             
            *///?}
    ).strength(0.4f));
    public static final Block WHITE_SEAT = registerCustomBlock("white_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.WHITE_WOOL
            //?} else {
            
            /*Blocks.WOOL.white()
             
            *///?}
    ).strength(0.4f));

    public static final Block ABERRANT = registerBlock("aberrant",  ABS_BRICKS);
    public static final Block ABERRANT_SEA_LANTERN = registerBlock("aberrant_sea_lantern",  ABS_SEA_LANTERN);
    public static final Block ABERRANT_DARK_PRISMARINE = registerBlock("aberrant_dark_prismarine",  ABS_PRISMARINE);
    public static final Block ABERRANT_DARK_PRISMARINE_STAIRS = registerCustomBlock("aberrant_dark_prismarine_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_DARK_PRISMARINE.defaultBlockState(), ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_DARK_PRISMARINE_SLAB = registerCustomBlock("aberrant_dark_prismarine_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_DARK_PRISMARINE_WALL = registerCustomBlock("aberrant_dark_prismarine_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_PRISMARINE = registerBlock("aberrant_prismarine",  ABS_PRISMARINE);
    public static final Block ABERRANT_PRISMARINE_STAIRS = registerCustomBlock("aberrant_prismarine_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_PRISMARINE.defaultBlockState(), ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_PRISMARINE_SLAB = registerCustomBlock("aberrant_prismarine_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_PRISMARINE_WALL = registerCustomBlock("aberrant_prismarine_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_PRISMARINE_BRICKS = registerBlock("aberrant_prismarine_bricks",  ABS_PRISMARINE);
    public static final Block ABERRANT_PRISMARINE_BRICKS_STAIRS = registerCustomBlock("aberrant_prismarine_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_PRISMARINE_BRICKS.defaultBlockState(), ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_PRISMARINE_BRICKS_SLAB = registerCustomBlock("aberrant_prismarine_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_OCEANSLATE = registerBlock("aberrant_oceanslate",  ABS_BRICKS);
    public static final Block ABERRANT_OCEANSLATE_STAIRS = registerCustomBlock("aberrant_oceanslate_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_OCEANSLATE.defaultBlockState(), ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_OCEANSLATE_SLAB = registerCustomBlock("aberrant_oceanslate_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_OCEANSLATE_WALL = registerCustomBlock("aberrant_oceanslate_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_POLISHED_OCEANSLATE = registerBlock("aberrant_polished_oceanslate",  ABS_BRICKS);
    public static final Block ABERRANT_POLISHED_OCEANSLATE_STAIRS = registerCustomBlock("aberrant_polished_oceanslate_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_POLISHED_OCEANSLATE.defaultBlockState(), ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_POLISHED_OCEANSLATE_SLAB = registerCustomBlock("aberrant_polished_oceanslate_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_POLISHED_OCEANSLATE_WALL = registerCustomBlock("aberrant_polished_oceanslate_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_OCEANSLATE_TILES = registerBlock("aberrant_oceanslate_tiles",  ABS_BRICKS);
    public static final Block ABERRANT_OCEANSLATE_TILES_STAIRS = registerCustomBlock("aberrant_oceanslate_tiles_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_OCEANSLATE_TILES.defaultBlockState(), ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_OCEANSLATE_TILES_SLAB = registerCustomBlock("aberrant_oceanslate_tiles_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_OCEANSLATE_TILES_WALL = registerCustomBlock("aberrant_oceanslate_tiles_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_OCEANSLATE_BRICKS = registerBlock("aberrant_oceanslate_bricks",  ABS_BRICKS);
    public static final Block ABERRANT_OCEANSLATE_BRICKS_STAIRS = registerCustomBlock("aberrant_oceanslate_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_OCEANSLATE_BRICKS.defaultBlockState(), ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_OCEANSLATE_BRICKS_SLAB = registerCustomBlock("aberrant_oceanslate_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block ABERRANT_OCEANSLATE_BRICKS_WALL = registerCustomBlock("aberrant_oceanslate_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block CRACKED_ABERRANT_OCEANSLATE_BRICKS = registerBlock("cracked_aberrant_oceanslate_bricks",  ABS_BRICKS);
    public static final Block CRACKED_ABERRANT_OCEANSLATE_BRICKS_STAIRS = registerCustomBlock("cracked_aberrant_oceanslate_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_ABERRANT_OCEANSLATE_BRICKS.defaultBlockState(), ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block CRACKED_ABERRANT_OCEANSLATE_BRICKS_SLAB = registerCustomBlock("cracked_aberrant_oceanslate_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block CRACKED_ABERRANT_OCEANSLATE_BRICKS_WALL = registerCustomBlock("cracked_aberrant_oceanslate_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block KELPY_ABERRANT_OCEANSLATE_BRICKS = registerBlock("kelpy_aberrant_oceanslate_bricks",  ABS_BRICKS);
    public static final Block KELPY_ABERRANT_OCEANSLATE_BRICKS_STAIRS = registerCustomBlock("kelpy_aberrant_oceanslate_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.KELPY_ABERRANT_OCEANSLATE_BRICKS.defaultBlockState(), ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block KELPY_ABERRANT_OCEANSLATE_BRICKS_SLAB = registerCustomBlock("kelpy_aberrant_oceanslate_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_PRISMARINE), ABS_PRISMARINE);
    public static final Block KELPY_ABERRANT_OCEANSLATE_BRICKS_WALL = registerCustomBlock("kelpy_aberrant_oceanslate_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_PRISMARINE), ABS_PRISMARINE);

    public static final Block SOUL_SANDSTONE = registerBlock("soul_sandstone",  ABS_SANDSTONE);
    public static final Block SOUL_SANDSTONE_STAIRS = registerCustomBlock("soul_sandstone_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SOUL_SANDSTONE.defaultBlockState(), ABS_SANDSTONE), ABS_SANDSTONE);
    public static final Block SOUL_SANDSTONE_SLAB = registerCustomBlock("soul_sandstone_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_SANDSTONE), ABS_SANDSTONE);
    public static final Block SOUL_SANDSTONE_WALL = registerCustomBlock("soul_sandstone_wall",  (BlockBehaviour.Properties settings) -> new WallBlock(ABS_SANDSTONE), ABS_SANDSTONE);
    public static final Block CUT_SOUL_SANDSTONE = registerBlock("cut_soul_sandstone",  ABS_SANDSTONE);
    public static final Block CHISELED_SOUL_SANDSTONE = registerBlock("chiseled_soul_sandstone",  ABS_SANDSTONE);
    public static final Block SMOOTH_SOUL_SANDSTONE = registerBlock("smooth_soul_sandstone",  ABS_SANDSTONE);
    public static final Block SMOOTH_SOUL_SANDSTONE_STAIRS = registerCustomBlock("smooth_soul_sandstone_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SMOOTH_SOUL_SANDSTONE.defaultBlockState(), ABS_SANDSTONE), ABS_SANDSTONE);
    public static final Block SMOOTH_SOUL_SANDSTONE_SLAB = registerCustomBlock("smooth_soul_sandstone_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_SANDSTONE), ABS_SANDSTONE);
    public static final Block SMOOTH_SOUL_SANDSTONE_WALL = registerCustomBlock("smooth_soul_sandstone_wall",  (BlockBehaviour.Properties settings) -> new WallBlock(ABS_SANDSTONE), ABS_SANDSTONE);

    public static final Block ABERRANT_TERRACOTTA = registerBlock("aberrant_terracotta", ABS_TERRACOTA);

    public static final Block ABERRANT_RED_WOOL = registerCustomBlock("aberrant_red_wool", Block::new, ABS_WOOL);
    public static final Block ABERRANT_RED_WOOL_STAIRS = registerCustomBlock("aberrant_red_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_RED_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_RED_WOOL_SLAB = registerCustomBlock("aberrant_red_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_RED_SEAT = registerCustomBlock("aberrant_red_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_RED_WOOL).strength(0.4f));
    public static final Block ABERRANT_RED_CONCRETE = registerCustomBlock("aberrant_red_concrete", Block::new, ABS_CONCRETE);
    public static final Block ABERRANT_RED_CONCRETE_STAIRS = registerCustomBlock("aberrant_red_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_RED_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_RED_CONCRETE_SLAB = registerCustomBlock("aberrant_red_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_RED_CONCRETE_WALL = registerCustomBlock("aberrant_red_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_RED_CONCRETE_POWER = registerCustomBlock("aberrant_red_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_RED_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.RED_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.red()
             
            *///?}
    ));
    public static final Block ABERRANT_RED_TERRACOTTA = registerBlock("aberrant_red_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_RED_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_red_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_RED_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_RED_TERRACOTTA_SLAB = registerCustomBlock("aberrant_red_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_RED_TERRACOTTA_WALL = registerCustomBlock("aberrant_red_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_RED_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_red_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.RED_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.red()
             
            *///?}
    ));

    public static final Block ABERRANT_ORANGE_WOOL = registerCustomBlock("aberrant_orange_wool", Block::new, ABS_WOOL);
    public static final Block ABERRANT_ORANGE_WOOL_STAIRS = registerCustomBlock("aberrant_orange_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_ORANGE_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_ORANGE_WOOL_SLAB = registerCustomBlock("aberrant_orange_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_ORANGE_SEAT = registerCustomBlock("aberrant_orange_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_ORANGE_WOOL).strength(0.4f));
    public static final Block ABERRANT_ORANGE_CONCRETE = registerCustomBlock("aberrant_orange_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.ORANGE_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.orange()
             
            *///?}
    ));
    public static final Block ABERRANT_ORANGE_CONCRETE_STAIRS = registerCustomBlock("aberrant_orange_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_ORANGE_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_ORANGE_CONCRETE_SLAB = registerCustomBlock("aberrant_orange_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_ORANGE_CONCRETE_WALL = registerCustomBlock("aberrant_orange_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_ORANGE_CONCRETE_POWER = registerCustomBlock("aberrant_orange_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_ORANGE_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.ORANGE_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.orange()
             
            *///?}
    ));
    public static final Block ABERRANT_ORANGE_TERRACOTTA = registerBlock("aberrant_orange_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_ORANGE_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_orange_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_ORANGE_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_ORANGE_TERRACOTTA_SLAB = registerCustomBlock("aberrant_orange_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_ORANGE_TERRACOTTA_WALL = registerCustomBlock("aberrant_orange_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_ORANGE_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_orange_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.ORANGE_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.orange()
             
            *///?}
    ));

    public static final Block ABERRANT_YELLOW_WOOL = registerCustomBlock("aberrant_yellow_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.YELLOW_WOOL
            //?} else {
            
            /*Blocks.WOOL.yellow()
             
            *///?}
    ));
    public static final Block ABERRANT_YELLOW_SEAT = registerCustomBlock("aberrant_yellow_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_YELLOW_WOOL).strength(0.4f));
    public static final Block ABERRANT_YELLOW_CONCRETE = registerCustomBlock("aberrant_yellow_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.YELLOW_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.yellow()
             
            *///?}
    ));
    public static final Block ABERRANT_YELLOW_CONCRETE_POWER = registerCustomBlock("aberrant_yellow_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_YELLOW_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.YELLOW_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.yellow()
             
            *///?}
    ));
    public static final Block ABERRANT_YELLOW_TERRACOTTA = registerBlock("aberrant_yellow_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_YELLOW_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_yellow_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.YELLOW_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.yellow()
             
            *///?}
    ));
    public static final Block ABERRANT_YELLOW_WOOL_STAIRS = registerCustomBlock("aberrant_yellow_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_YELLOW_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_YELLOW_WOOL_SLAB = registerCustomBlock("aberrant_yellow_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_YELLOW_CONCRETE_STAIRS = registerCustomBlock("aberrant_yellow_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_YELLOW_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_YELLOW_CONCRETE_SLAB = registerCustomBlock("aberrant_yellow_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_YELLOW_CONCRETE_WALL = registerCustomBlock("aberrant_yellow_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_YELLOW_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_yellow_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_YELLOW_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_YELLOW_TERRACOTTA_SLAB = registerCustomBlock("aberrant_yellow_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_YELLOW_TERRACOTTA_WALL = registerCustomBlock("aberrant_yellow_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_LIME_WOOL = registerCustomBlock("aberrant_lime_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIME_WOOL
            //?} else {
            
            /*Blocks.WOOL.lime()
             
            *///?}
    ));
    public static final Block ABERRANT_LIME_SEAT = registerCustomBlock("aberrant_lime_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_LIME_WOOL).strength(0.4f));
    public static final Block ABERRANT_LIME_CONCRETE = registerCustomBlock("aberrant_lime_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIME_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.lime()
             
            *///?}
    ));
    public static final Block ABERRANT_LIME_CONCRETE_POWER = registerCustomBlock("aberrant_lime_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_LIME_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIME_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.lime()
             
            *///?}
    ));
    public static final Block ABERRANT_LIME_TERRACOTTA = registerBlock("aberrant_lime_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_LIME_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_lime_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIME_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.lime()
             
            *///?}
    ));
    public static final Block ABERRANT_LIME_WOOL_STAIRS = registerCustomBlock("aberrant_lime_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_LIME_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_LIME_WOOL_SLAB = registerCustomBlock("aberrant_lime_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_LIME_CONCRETE_STAIRS = registerCustomBlock("aberrant_lime_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_LIME_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_LIME_CONCRETE_SLAB = registerCustomBlock("aberrant_lime_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_LIME_CONCRETE_WALL = registerCustomBlock("aberrant_lime_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_LIME_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_lime_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_LIME_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_LIME_TERRACOTTA_SLAB = registerCustomBlock("aberrant_lime_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_LIME_TERRACOTTA_WALL = registerCustomBlock("aberrant_lime_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_GREEN_WOOL = registerCustomBlock("aberrant_green_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GREEN_WOOL
            //?} else {
            
            /*Blocks.WOOL.green()
             
            *///?}
    ));
    public static final Block ABERRANT_GREEN_SEAT = registerCustomBlock("aberrant_green_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_GREEN_WOOL).strength(0.4f));
    public static final Block ABERRANT_GREEN_CONCRETE = registerCustomBlock("aberrant_green_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GREEN_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.green()
             
            *///?}
    ));
    public static final Block ABERRANT_GREEN_CONCRETE_POWER = registerCustomBlock("aberrant_green_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_GREEN_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GREEN_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.green()
             
            *///?}
    ));
    public static final Block ABERRANT_GREEN_TERRACOTTA = registerBlock("aberrant_green_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_GREEN_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_green_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GREEN_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.green()
             
            *///?}
    ));
    public static final Block ABERRANT_GREEN_WOOL_STAIRS = registerCustomBlock("aberrant_green_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_GREEN_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_GREEN_WOOL_SLAB = registerCustomBlock("aberrant_green_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_GREEN_CONCRETE_STAIRS = registerCustomBlock("aberrant_green_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_GREEN_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_GREEN_CONCRETE_SLAB = registerCustomBlock("aberrant_green_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_GREEN_CONCRETE_WALL = registerCustomBlock("aberrant_green_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_GREEN_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_green_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_GREEN_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_GREEN_TERRACOTTA_SLAB = registerCustomBlock("aberrant_green_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_GREEN_TERRACOTTA_WALL = registerCustomBlock("aberrant_green_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_CYAN_WOOL = registerCustomBlock("aberrant_cyan_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GREEN_WOOL
            //?} else {
            
            /*Blocks.WOOL.green()
             
            *///?}
    ));
    public static final Block ABERRANT_CYAN_SEAT = registerCustomBlock("aberrant_cyan_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_CYAN_WOOL).strength(0.4f));
    public static final Block ABERRANT_CYAN_CONCRETE = registerCustomBlock("aberrant_cyan_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.CYAN_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.cyan()
             
            *///?}
    ));
    public static final Block ABERRANT_CYAN_CONCRETE_POWER = registerCustomBlock("aberrant_cyan_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_CYAN_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.CYAN_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.cyan()
             
            *///?}
    ));
    public static final Block ABERRANT_CYAN_TERRACOTTA = registerBlock("aberrant_cyan_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_CYAN_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_cyan_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.CYAN_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.cyan()
             
            *///?}
    ));
    public static final Block ABERRANT_CYAN_WOOL_STAIRS = registerCustomBlock("aberrant_cyan_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_CYAN_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_CYAN_WOOL_SLAB = registerCustomBlock("aberrant_cyan_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_CYAN_CONCRETE_STAIRS = registerCustomBlock("aberrant_cyan_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_CYAN_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_CYAN_CONCRETE_SLAB = registerCustomBlock("aberrant_cyan_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_CYAN_CONCRETE_WALL = registerCustomBlock("aberrant_cyan_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_CYAN_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_cyan_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_CYAN_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_CYAN_TERRACOTTA_SLAB = registerCustomBlock("aberrant_cyan_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_CYAN_TERRACOTTA_WALL = registerCustomBlock("aberrant_cyan_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_LIGHT_BLUE_WOOL = registerCustomBlock("aberrant_light_blue_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_BLUE_WOOL
            //?} else {
            
            /*Blocks.WOOL.lightBlue()
             
            *///?}
    ));
    public static final Block ABERRANT_LIGHT_BLUE_SEAT = registerCustomBlock("aberrant_light_blue_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_LIGHT_BLUE_WOOL).strength(0.4f));
    public static final Block ABERRANT_LIGHT_BLUE_CONCRETE = registerCustomBlock("aberrant_light_blue_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_BLUE_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.lightBlue()
             
            *///?}
    ));
    public static final Block ABERRANT_LIGHT_BLUE_CONCRETE_POWER = registerCustomBlock("aberrant_light_blue_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_LIGHT_BLUE_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_BLUE_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.lightBlue()
             
            *///?}
    ));
    public static final Block ABERRANT_LIGHT_BLUE_TERRACOTTA = registerBlock("aberrant_light_blue_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_LIGHT_BLUE_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_light_blue_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_BLUE_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.lightBlue()
             
            *///?}
    ));
    public static final Block ABERRANT_LIGHT_BLUE_WOOL_STAIRS = registerCustomBlock("aberrant_light_blue_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_LIGHT_BLUE_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_LIGHT_BLUE_WOOL_SLAB = registerCustomBlock("aberrant_light_blue_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_LIGHT_BLUE_CONCRETE_STAIRS = registerCustomBlock("aberrant_light_blue_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_LIGHT_BLUE_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_LIGHT_BLUE_CONCRETE_SLAB = registerCustomBlock("aberrant_light_blue_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_LIGHT_BLUE_CONCRETE_WALL = registerCustomBlock("aberrant_light_blue_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_LIGHT_BLUE_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_light_blue_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_LIGHT_BLUE_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_LIGHT_BLUE_TERRACOTTA_SLAB = registerCustomBlock("aberrant_light_blue_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_LIGHT_BLUE_TERRACOTTA_WALL = registerCustomBlock("aberrant_light_blue_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_BLUE_WOOL = registerCustomBlock("aberrant_blue_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLUE_WOOL
            //?} else {
            
            /*Blocks.WOOL.blue()
             
            *///?}
    ));
    public static final Block ABERRANT_BLUE_SEAT = registerCustomBlock("aberrant_blue_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_BLUE_WOOL).strength(0.4f));
    public static final Block ABERRANT_BLUE_CONCRETE = registerCustomBlock("aberrant_blue_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLUE_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.blue()
             
            *///?}
    ));
    public static final Block ABERRANT_BLUE_CONCRETE_POWER = registerCustomBlock("aberrant_blue_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_BLUE_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLUE_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.blue()
             
            *///?}
    ));
    public static final Block ABERRANT_BLUE_TERRACOTTA = registerBlock("aberrant_blue_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_BLUE_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_blue_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLUE_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.blue()
             
            *///?}
    ));
    public static final Block ABERRANT_BLUE_WOOL_STAIRS = registerCustomBlock("aberrant_blue_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_BLUE_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_BLUE_WOOL_SLAB = registerCustomBlock("aberrant_blue_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_BLUE_CONCRETE_STAIRS = registerCustomBlock("aberrant_blue_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_BLUE_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_BLUE_CONCRETE_SLAB = registerCustomBlock("aberrant_blue_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_BLUE_CONCRETE_WALL = registerCustomBlock("aberrant_blue_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_BLUE_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_blue_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_BLUE_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_BLUE_TERRACOTTA_SLAB = registerCustomBlock("aberrant_blue_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_BLUE_TERRACOTTA_WALL = registerCustomBlock("aberrant_blue_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_PINK_WOOL = registerCustomBlock("aberrant_pink_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PINK_WOOL
            //?} else {
            
            /*Blocks.WOOL.pink()
             
            *///?}
    ));
    public static final Block ABERRANT_PINK_SEAT = registerCustomBlock("aberrant_pink_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_PINK_WOOL).strength(0.4f));
    public static final Block ABERRANT_PINK_CONCRETE = registerCustomBlock("aberrant_pink_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PINK_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.pink()
             
            *///?}
    ));
    public static final Block ABERRANT_PINK_CONCRETE_POWER = registerCustomBlock("aberrant_pink_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_PINK_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PINK_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.pink()
             
            *///?}
    ));
    public static final Block ABERRANT_PINK_TERRACOTTA = registerBlock("aberrant_pink_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_PINK_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_pink_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PINK_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.pink()
             
            *///?}
    ));
    public static final Block ABERRANT_PINK_WOOL_STAIRS = registerCustomBlock("aberrant_pink_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_PINK_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_PINK_WOOL_SLAB = registerCustomBlock("aberrant_pink_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_PINK_CONCRETE_STAIRS = registerCustomBlock("aberrant_pink_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_PINK_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_PINK_CONCRETE_SLAB = registerCustomBlock("aberrant_pink_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_PINK_CONCRETE_WALL = registerCustomBlock("aberrant_pink_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_PINK_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_pink_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_PINK_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_PINK_TERRACOTTA_SLAB = registerCustomBlock("aberrant_pink_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_PINK_TERRACOTTA_WALL = registerCustomBlock("aberrant_pink_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_MAGENTA_WOOL = registerCustomBlock("aberrant_magenta_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.MAGENTA_WOOL
            //?} else {
            
            /*Blocks.WOOL.magenta()
             
            *///?}
    ));
    public static final Block ABERRANT_MAGENTA_SEAT = registerCustomBlock("aberrant_magenta_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_MAGENTA_WOOL).strength(0.4f));
    public static final Block ABERRANT_MAGENTA_CONCRETE = registerCustomBlock("aberrant_magenta_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.MAGENTA_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.magenta()
             
            *///?}
    ));
    public static final Block ABERRANT_MAGENTA_CONCRETE_POWER = registerCustomBlock("aberrant_magenta_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_MAGENTA_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.MAGENTA_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.magenta()
             
            *///?}
    ));
    public static final Block ABERRANT_MAGENTA_TERRACOTTA = registerBlock("aberrant_magenta_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_MAGENTA_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_magenta_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.MAGENTA_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.magenta()
             
            *///?}
    ));
    public static final Block ABERRANT_MAGENTA_WOOL_STAIRS = registerCustomBlock("aberrant_magenta_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_MAGENTA_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_MAGENTA_WOOL_SLAB = registerCustomBlock("aberrant_magenta_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_MAGENTA_CONCRETE_STAIRS = registerCustomBlock("aberrant_magenta_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_MAGENTA_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_MAGENTA_CONCRETE_SLAB = registerCustomBlock("aberrant_magenta_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_MAGENTA_CONCRETE_WALL = registerCustomBlock("aberrant_magenta_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_MAGENTA_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_magenta_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_MAGENTA_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_MAGENTA_TERRACOTTA_SLAB = registerCustomBlock("aberrant_magenta_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_MAGENTA_TERRACOTTA_WALL = registerCustomBlock("aberrant_magenta_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_PURPLE_WOOL = registerCustomBlock("aberrant_purple_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PURPLE_WOOL
            //?} else {
            
            /*Blocks.WOOL.purple()
             
            *///?}
    ));
    public static final Block ABERRANT_PURPLE_SEAT = registerCustomBlock("aberrant_purple_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_PURPLE_WOOL).strength(0.4f));
    public static final Block ABERRANT_PURPLE_CONCRETE = registerCustomBlock("aberrant_purple_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PURPLE_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.purple()
             
            *///?}
    ));
    public static final Block ABERRANT_PURPLE_CONCRETE_POWER = registerCustomBlock("aberrant_purple_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_PURPLE_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PURPLE_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.purple()
             
            *///?}
    ));
    public static final Block ABERRANT_PURPLE_TERRACOTTA = registerBlock("aberrant_purple_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_PURPLE_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_purple_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PURPLE_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.purple()
             
            *///?}
    ));
    public static final Block ABERRANT_PURPLE_WOOL_STAIRS = registerCustomBlock("aberrant_purple_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_PURPLE_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_PURPLE_WOOL_SLAB = registerCustomBlock("aberrant_purple_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_PURPLE_CONCRETE_STAIRS = registerCustomBlock("aberrant_purple_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_PURPLE_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_PURPLE_CONCRETE_SLAB = registerCustomBlock("aberrant_purple_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_PURPLE_CONCRETE_WALL = registerCustomBlock("aberrant_purple_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_PURPLE_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_purple_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_PURPLE_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_PURPLE_TERRACOTTA_SLAB = registerCustomBlock("aberrant_purple_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_PURPLE_TERRACOTTA_WALL = registerCustomBlock("aberrant_purple_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_BROWN_WOOL = registerCustomBlock("aberrant_brown_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BROWN_WOOL
            //?} else {
            
            /*Blocks.WOOL.brown()
             
            *///?}
    ));
    public static final Block ABERRANT_BROWN_SEAT = registerCustomBlock("aberrant_brown_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_BROWN_WOOL).strength(0.4f));
    public static final Block ABERRANT_BROWN_CONCRETE = registerCustomBlock("aberrant_brown_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BROWN_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.brown()
             
            *///?}
    ));
    public static final Block ABERRANT_BROWN_CONCRETE_POWER = registerCustomBlock("aberrant_brown_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_BROWN_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BROWN_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.brown()
             
            *///?}
    ));
    public static final Block ABERRANT_BROWN_TERRACOTTA = registerBlock("aberrant_brown_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_BROWN_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_brown_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BROWN_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.brown()
             
            *///?}
    ));
    public static final Block ABERRANT_BROWN_WOOL_STAIRS = registerCustomBlock("aberrant_brown_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_BROWN_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_BROWN_WOOL_SLAB = registerCustomBlock("aberrant_brown_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_BROWN_CONCRETE_STAIRS = registerCustomBlock("aberrant_brown_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_BROWN_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_BROWN_CONCRETE_SLAB = registerCustomBlock("aberrant_brown_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_BROWN_CONCRETE_WALL = registerCustomBlock("aberrant_brown_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_BROWN_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_brown_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_BROWN_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_BROWN_TERRACOTTA_SLAB = registerCustomBlock("aberrant_brown_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_BROWN_TERRACOTTA_WALL = registerCustomBlock("aberrant_brown_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_BLACK_WOOL = registerCustomBlock("aberrant_black_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLACK_WOOL
            //?} else {
            
            /*Blocks.WOOL.black()
             
            *///?}
    ));
    public static final Block ABERRANT_BLACK_SEAT = registerCustomBlock("aberrant_black_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_BLACK_WOOL).strength(0.4f));
    public static final Block ABERRANT_BLACK_CONCRETE = registerCustomBlock("aberrant_black_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLACK_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.black()
             
            *///?}
    ));
    public static final Block ABERRANT_BLACK_CONCRETE_POWER = registerCustomBlock("aberrant_black_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_BLACK_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLACK_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.black()
             
            *///?}
    ));
    public static final Block ABERRANT_BLACK_TERRACOTTA = registerBlock("aberrant_black_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_BLACK_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_black_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLACK_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.black()
             
            *///?}
    ));
    public static final Block ABERRANT_BLACK_WOOL_STAIRS = registerCustomBlock("aberrant_black_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_BLACK_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_BLACK_WOOL_SLAB = registerCustomBlock("aberrant_black_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_BLACK_CONCRETE_STAIRS = registerCustomBlock("aberrant_black_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_BLACK_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_BLACK_CONCRETE_SLAB = registerCustomBlock("aberrant_black_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_BLACK_CONCRETE_WALL = registerCustomBlock("aberrant_black_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_BLACK_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_black_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_BLACK_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_BLACK_TERRACOTTA_SLAB = registerCustomBlock("aberrant_black_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_BLACK_TERRACOTTA_WALL = registerCustomBlock("aberrant_black_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_GRAY_WOOL = registerCustomBlock("aberrant_gray_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GRAY_WOOL
            //?} else {
            
            /*Blocks.WOOL.gray()
             
            *///?}
    ));
    public static final Block ABERRANT_GRAY_SEAT = registerCustomBlock("aberrant_gray_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_GRAY_WOOL).strength(0.4f));
    public static final Block ABERRANT_GRAY_CONCRETE = registerCustomBlock("aberrant_gray_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GRAY_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.gray()
             
            *///?}
    ));
    public static final Block ABERRANT_GRAY_CONCRETE_POWER = registerCustomBlock("aberrant_gray_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_GRAY_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GRAY_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.gray()
             
            *///?}
    ));
    public static final Block ABERRANT_GRAY_TERRACOTTA = registerBlock("aberrant_gray_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_GRAY_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_gray_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GRAY_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.gray()
             
            *///?}
    ));
    public static final Block ABERRANT_GRAY_WOOL_STAIRS = registerCustomBlock("aberrant_gray_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_GRAY_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_GRAY_WOOL_SLAB = registerCustomBlock("aberrant_gray_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_GRAY_CONCRETE_STAIRS = registerCustomBlock("aberrant_gray_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_GRAY_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_GRAY_CONCRETE_SLAB = registerCustomBlock("aberrant_gray_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_GRAY_CONCRETE_WALL = registerCustomBlock("aberrant_gray_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_GRAY_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_gray_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_GRAY_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_GRAY_TERRACOTTA_SLAB = registerCustomBlock("aberrant_gray_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_GRAY_TERRACOTTA_WALL = registerCustomBlock("aberrant_gray_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_LIGHT_GRAY_WOOL = registerCustomBlock("aberrant_light_gray_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_GRAY_WOOL
            //?} else {
            
            /*Blocks.WOOL.lightGray()
             
            *///?}
    ));
    public static final Block ABERRANT_LIGHT_GRAY_SEAT = registerCustomBlock("aberrant_light_gray_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_LIGHT_GRAY_WOOL).strength(0.4f));
    public static final Block ABERRANT_LIGHT_GRAY_CONCRETE = registerCustomBlock("aberrant_light_gray_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_GRAY_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.lightGray()
             
            *///?}
    ));
    public static final Block ABERRANT_LIGHT_GRAY_CONCRETE_POWER = registerCustomBlock("aberrant_light_gray_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_LIGHT_GRAY_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_GRAY_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.lightGray()
             
            *///?}
    ));
    public static final Block ABERRANT_LIGHT_GRAY_TERRACOTTA = registerBlock("aberrant_light_gray_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_LIGHT_GRAY_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_light_gray_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_GRAY_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.lightGray()
             
            *///?}
    ));
    public static final Block ABERRANT_LIGHT_GRAY_WOOL_STAIRS = registerCustomBlock("aberrant_light_gray_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_LIGHT_GRAY_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_LIGHT_GRAY_WOOL_SLAB = registerCustomBlock("aberrant_light_gray_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_LIGHT_GRAY_CONCRETE_STAIRS = registerCustomBlock("aberrant_light_gray_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_LIGHT_GRAY_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_LIGHT_GRAY_CONCRETE_SLAB = registerCustomBlock("aberrant_light_gray_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_LIGHT_GRAY_CONCRETE_WALL = registerCustomBlock("aberrant_light_gray_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_LIGHT_GRAY_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_light_gray_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_LIGHT_GRAY_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_LIGHT_GRAY_TERRACOTTA_SLAB = registerCustomBlock("aberrant_light_gray_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_LIGHT_GRAY_TERRACOTTA_WALL = registerCustomBlock("aberrant_light_gray_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_WHITE_WOOL = registerCustomBlock("aberrant_white_wool", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.WHITE_WOOL
            //?} else {
            
            /*Blocks.WOOL.white()
             
            *///?}
    ));
    public static final Block ABERRANT_WHITE_SEAT = registerCustomBlock("aberrant_white_seat", settings -> new SeatBlock(settings.noOcclusion()), BlockBehaviour.Properties.ofFullCopy(ModBlocks.ABERRANT_WHITE_WOOL).strength(0.4f));
    public static final Block ABERRANT_WHITE_CONCRETE = registerCustomBlock("aberrant_white_concrete", Block::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.WHITE_CONCRETE
            //?} else {
            
            /*Blocks.CONCRETE.white()
             
            *///?}
    ));
    public static final Block ABERRANT_WHITE_CONCRETE_POWER = registerCustomBlock("aberrant_white_concrete_powder", settings -> new ConcretePowderBlock(ModBlocks.ABERRANT_WHITE_CONCRETE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.WHITE_CONCRETE_POWDER
            //?} else {
            
            /*Blocks.CONCRETE_POWDER.white()
             
            *///?}
    ));
    public static final Block ABERRANT_WHITE_TERRACOTTA = registerBlock("aberrant_white_terracotta", ABS_TERRACOTA);
    public static final Block ABERRANT_WHITE_GLAZED_TERRACOTTA = registerCustomBlock("aberrant_white_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.WHITE_GLAZED_TERRACOTTA
            //?} else {
            
            /*Blocks.GLAZED_TERRACOTTA.white()
             
            *///?}
    ));
    public static final Block ABERRANT_WHITE_WOOL_STAIRS = registerCustomBlock("aberrant_white_wool_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_WHITE_WOOL.defaultBlockState(), ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_WHITE_WOOL_SLAB = registerCustomBlock("aberrant_white_wool_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_WOOL), ABS_WOOL);
    public static final Block ABERRANT_WHITE_CONCRETE_STAIRS = registerCustomBlock("aberrant_white_concrete_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_WHITE_CONCRETE.defaultBlockState(), ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_WHITE_CONCRETE_SLAB = registerCustomBlock("aberrant_white_concrete_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_WHITE_CONCRETE_WALL = registerCustomBlock("aberrant_white_concrete_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_CONCRETE), ABS_CONCRETE);
    public static final Block ABERRANT_WHITE_TERRACOTTA_STAIRS = registerCustomBlock("aberrant_white_terracotta_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_WHITE_TERRACOTTA.defaultBlockState(), ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_WHITE_TERRACOTTA_SLAB = registerCustomBlock("aberrant_white_terracotta_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_TERRACOTA), ABS_TERRACOTA);
    public static final Block ABERRANT_WHITE_TERRACOTTA_WALL = registerCustomBlock("aberrant_white_terracotta_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_TERRACOTA), ABS_TERRACOTA);

    public static final Block ABERRANT_RED_CARPET = registerCustomBlock("aberrant_red_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.RED, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.RED_CARPET
            //?} else {
            
            /*Blocks.CARPET.red()
             
            *///?}
    ));
    public static final Block ABERRANT_ORANGE_CARPET = registerCustomBlock("aberrant_orange_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.ORANGE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.ORANGE_CARPET
            //?} else {
            
            /*Blocks.CARPET.orange()
             
            *///?}
    ));
    public static final Block ABERRANT_YELLOW_CARPET = registerCustomBlock("aberrant_yellow_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.YELLOW, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.YELLOW_CARPET
            //?} else {
            
            /*Blocks.CARPET.yellow()
             
            *///?}
    ));
    public static final Block ABERRANT_LIME_CARPET = registerCustomBlock("aberrant_lime_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.LIME, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIME_CARPET
            //?} else {
            
            /*Blocks.CARPET.lime()
             
            *///?}
    ));
    public static final Block ABERRANT_GREEN_CARPET = registerCustomBlock("aberrant_green_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.GREEN, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GREEN_CARPET
            //?} else {
            
            /*Blocks.CARPET.green()
             
            *///?}
    ));
    public static final Block ABERRANT_CYAN_CARPET = registerCustomBlock("aberrant_cyan_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.CYAN, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.CYAN_CARPET
            //?} else {
            
            /*Blocks.CARPET.cyan()
             
            *///?}
    ));
    public static final Block ABERRANT_LIGHT_BLUE_CARPET = registerCustomBlock("aberrant_light_blue_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.LIGHT_BLUE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_BLUE_CARPET
            //?} else {
            
            /*Blocks.CARPET.lightBlue()
             
            *///?}
    ));
    public static final Block ABERRANT_BLUE_CARPET = registerCustomBlock("aberrant_blue_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.BLUE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLUE_CARPET
            //?} else {
            
            /*Blocks.CARPET.blue()
             
            *///?}
    ));
    public static final Block ABERRANT_PINK_CARPET = registerCustomBlock("aberrant_pink_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.PINK, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PINK_CARPET
            //?} else {
            
            /*Blocks.CARPET.pink()
             
            *///?}
    ));
    public static final Block ABERRANT_MAGENTA_CARPET = registerCustomBlock("aberrant_magenta_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.MAGENTA, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.MAGENTA_CARPET
            //?} else {
            
            /*Blocks.CARPET.magenta()
             
            *///?}
    ));
    public static final Block ABERRANT_PURPLE_CARPET = registerCustomBlock("aberrant_purple_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.PURPLE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.PURPLE_CARPET
            //?} else {
            
            /*Blocks.CARPET.purple()
             
            *///?}
    ));
    public static final Block ABERRANT_BROWN_CARPET = registerCustomBlock("aberrant_brown_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.BROWN, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BROWN_CARPET
            //?} else {
            
            /*Blocks.CARPET.brown()
             
            *///?}
    ));
    public static final Block ABERRANT_BLACK_CARPET = registerCustomBlock("aberrant_black_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.BLACK, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.BLACK_CARPET
            //?} else {
            
            /*Blocks.CARPET.black()
             
            *///?}
    ));
    public static final Block ABERRANT_GRAY_CARPET = registerCustomBlock("aberrant_gray_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.GRAY, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.GRAY_CARPET
            //?} else {
            
            /*Blocks.CARPET.gray()
             
            *///?}
    ));
    public static final Block ABERRANT_LIGHT_GRAY_CARPET = registerCustomBlock("aberrant_light_gray_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.LIGHT_GRAY, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.LIGHT_GRAY_CARPET
            //?} else {
            
            /*Blocks.CARPET.lightGray()
             
            *///?}
    ));
    public static final Block ABERRANT_WHITE_CARPET = registerCustomBlock("aberrant_white_carpet", (BlockBehaviour.Properties settings) -> new WoolCarpetBlock(DyeColor.WHITE, settings), BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.WHITE_CARPET
            //?} else {
            
            /*Blocks.CARPET.white()
             
            *///?}
    ));

    public static final Block BEETROOT_RESIN_BRICKS = registerBlock("beetroot_resin_bricks", ABS_BRICKS);
    public static final Block BEETROOT_RESIN_BRICKS_STAIRS = registerCustomBlock("beetroot_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BEETROOT_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block BEETROOT_RESIN_BRICKS_SLAB = registerCustomBlock("beetroot_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BEETROOT_RESIN_BRICKS_WALL = registerCustomBlock("beetroot_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BEETROOT_RESIN_BLOCK = registerBlock("beetroot_resin_block", ABS_RESIN_BLOCK);
    public static final Block BEETROOT_RESIN_BLOCK_STAIRS = registerCustomBlock("beetroot_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BEETROOT_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BEETROOT_RESIN_BLOCK_SLAB = registerCustomBlock("beetroot_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BEETROOT_RESIN_BLOCK_WALL = registerCustomBlock("beetroot_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_BEETROOT_RESIN_BRICKS = registerBlock("chiseled_beetroot_resin_bricks", ABS_BRICKS);
    public static final Block BEETROOT_RESIN_CLUMP = registerCustomBlockNotItem("beetroot_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block CHORUS_RESIN_BRICKS = registerBlock("chorus_resin_bricks", ABS_BRICKS);
    public static final Block CHORUS_RESIN_BRICKS_STAIRS = registerCustomBlock("chorus_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CHORUS_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CHORUS_RESIN_BRICKS_SLAB = registerCustomBlock("chorus_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CHORUS_RESIN_BRICKS_WALL = registerCustomBlock("chorus_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CHORUS_RESIN_BLOCK = registerBlock("chorus_resin_block", ABS_RESIN_BLOCK);
    public static final Block CHORUS_RESIN_BLOCK_STAIRS = registerCustomBlock("chorus_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CHORUS_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHORUS_RESIN_BLOCK_SLAB = registerCustomBlock("chorus_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHORUS_RESIN_BLOCK_WALL = registerCustomBlock("chorus_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_CHORUS_RESIN_BRICKS = registerBlock("chiseled_chorus_resin_bricks", ABS_BRICKS);
    public static final Block CHORUS_RESIN_CLUMP = registerCustomBlockNotItem("chorus_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block LEMON_RESIN_BRICKS = registerBlock("lemon_resin_bricks", ABS_BRICKS);
    public static final Block LEMON_RESIN_BRICKS_STAIRS = registerCustomBlock("lemon_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.LEMON_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block LEMON_RESIN_BRICKS_SLAB = registerCustomBlock("lemon_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block LEMON_RESIN_BRICKS_WALL = registerCustomBlock("lemon_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block LEMON_RESIN_BLOCK = registerBlock("lemon_resin_block", ABS_RESIN_BLOCK);
    public static final Block LEMON_RESIN_BLOCK_STAIRS = registerCustomBlock("lemon_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.LEMON_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block LEMON_RESIN_BLOCK_SLAB = registerCustomBlock("lemon_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block LEMON_RESIN_BLOCK_WALL = registerCustomBlock("lemon_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_LEMON_RESIN_BRICKS = registerBlock("chiseled_lemon_resin_bricks", ABS_BRICKS);
    public static final Block LEMON_RESIN_CLUMP = registerCustomBlockNotItem("lemon_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block GLACIER_RESIN_BRICKS = registerBlock("glacier_resin_bricks", ABS_BRICKS);
    public static final Block GLACIER_RESIN_BRICKS_STAIRS = registerCustomBlock("glacier_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GLACIER_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block GLACIER_RESIN_BRICKS_SLAB = registerCustomBlock("glacier_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block GLACIER_RESIN_BRICKS_WALL = registerCustomBlock("glacier_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block GLACIER_RESIN_BLOCK = registerBlock("glacier_resin_block", ABS_RESIN_BLOCK);
    public static final Block GLACIER_RESIN_BLOCK_STAIRS = registerCustomBlock("glacier_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GLACIER_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GLACIER_RESIN_BLOCK_SLAB = registerCustomBlock("glacier_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GLACIER_RESIN_BLOCK_WALL = registerCustomBlock("glacier_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_GLACIER_RESIN_BRICKS = registerBlock("chiseled_glacier_resin_bricks", ABS_BRICKS);
    public static final Block GLACIER_RESIN_CLUMP = registerCustomBlockNotItem("glacier_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block CARAMEL_RESIN_BRICKS = registerBlock("caramel_resin_bricks", ABS_BRICKS);
    public static final Block CARAMEL_RESIN_BRICKS_STAIRS = registerCustomBlock("caramel_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CARAMEL_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block CARAMEL_RESIN_BRICKS_SLAB = registerCustomBlock("caramel_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CARAMEL_RESIN_BRICKS_WALL = registerCustomBlock("caramel_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block CARAMEL_RESIN_BLOCK = registerBlock("caramel_resin_block", ABS_RESIN_BLOCK);
    public static final Block CARAMEL_RESIN_BLOCK_STAIRS = registerCustomBlock("caramel_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CARAMEL_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CARAMEL_RESIN_BLOCK_SLAB = registerCustomBlock("caramel_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CARAMEL_RESIN_BLOCK_WALL = registerCustomBlock("caramel_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_CARAMEL_RESIN_BRICKS = registerBlock("chiseled_caramel_resin_bricks", ABS_BRICKS);
    public static final Block CARAMEL_RESIN_CLUMP = registerCustomBlockNotItem("caramel_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block TOXIC_RESIN_BRICKS = registerBlock("toxic_resin_bricks", ABS_BRICKS);
    public static final Block TOXIC_RESIN_BRICKS_STAIRS = registerCustomBlock("toxic_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.TOXIC_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block TOXIC_RESIN_BRICKS_SLAB = registerCustomBlock("toxic_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block TOXIC_RESIN_BRICKS_WALL = registerCustomBlock("toxic_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block TOXIC_RESIN_BLOCK = registerBlock("toxic_resin_block", ABS_RESIN_BLOCK);
    public static final Block TOXIC_RESIN_BLOCK_STAIRS = registerCustomBlock("toxic_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.TOXIC_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block TOXIC_RESIN_BLOCK_SLAB = registerCustomBlock("toxic_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block TOXIC_RESIN_BLOCK_WALL = registerCustomBlock("toxic_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_TOXIC_RESIN_BRICKS = registerBlock("chiseled_toxic_resin_bricks", ABS_BRICKS);
    public static final Block TOXIC_RESIN_CLUMP = registerCustomBlockNotItem("toxic_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block JADE_RESIN_BRICKS = registerBlock("jade_resin_bricks", ABS_BRICKS);
    public static final Block JADE_RESIN_BRICKS_STAIRS = registerCustomBlock("jade_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.JADE_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block JADE_RESIN_BRICKS_SLAB = registerCustomBlock("jade_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block JADE_RESIN_BRICKS_WALL = registerCustomBlock("jade_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block JADE_RESIN_BLOCK = registerBlock("jade_resin_block", ABS_RESIN_BLOCK);
    public static final Block JADE_RESIN_BLOCK_STAIRS = registerCustomBlock("jade_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.JADE_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block JADE_RESIN_BLOCK_SLAB = registerCustomBlock("jade_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block JADE_RESIN_BLOCK_WALL = registerCustomBlock("jade_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_JADE_RESIN_BRICKS = registerBlock("chiseled_jade_resin_bricks", ABS_BRICKS);
    public static final Block JADE_RESIN_CLUMP = registerCustomBlockNotItem("jade_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block BUBBLE_RESIN_BRICKS = registerBlock("bubble_resin_bricks", ABS_BRICKS);
    public static final Block BUBBLE_RESIN_BRICKS_STAIRS = registerCustomBlock("bubble_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BUBBLE_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block BUBBLE_RESIN_BRICKS_SLAB = registerCustomBlock("bubble_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BUBBLE_RESIN_BRICKS_WALL = registerCustomBlock("bubble_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BUBBLE_RESIN_BLOCK = registerBlock("bubble_resin_block", ABS_RESIN_BLOCK);
    public static final Block BUBBLE_RESIN_BLOCK_STAIRS = registerCustomBlock("bubble_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BUBBLE_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BUBBLE_RESIN_BLOCK_SLAB = registerCustomBlock("bubble_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BUBBLE_RESIN_BLOCK_WALL = registerCustomBlock("bubble_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_BUBBLE_RESIN_BRICKS = registerBlock("chiseled_bubble_resin_bricks", ABS_BRICKS);
    public static final Block BUBBLE_RESIN_CLUMP = registerCustomBlockNotItem("bubble_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block OCEAN_RESIN_BRICKS = registerBlock("ocean_resin_bricks", ABS_BRICKS);
    public static final Block OCEAN_RESIN_BRICKS_STAIRS = registerCustomBlock("ocean_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.OCEAN_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block OCEAN_RESIN_BRICKS_SLAB = registerCustomBlock("ocean_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block OCEAN_RESIN_BRICKS_WALL = registerCustomBlock("ocean_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block OCEAN_RESIN_BLOCK = registerBlock("ocean_resin_block", ABS_RESIN_BLOCK);
    public static final Block OCEAN_RESIN_BLOCK_STAIRS = registerCustomBlock("ocean_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.OCEAN_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block OCEAN_RESIN_BLOCK_SLAB = registerCustomBlock("ocean_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block OCEAN_RESIN_BLOCK_WALL = registerCustomBlock("ocean_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_OCEAN_RESIN_BRICKS = registerBlock("chiseled_ocean_resin_bricks", ABS_BRICKS);
    public static final Block OCEAN_RESIN_CLUMP = registerCustomBlockNotItem("ocean_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block EMERALD_RESIN_BRICKS = registerBlock("emerald_resin_bricks", ABS_BRICKS);
    public static final Block EMERALD_RESIN_BRICKS_STAIRS = registerCustomBlock("emerald_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.EMERALD_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block EMERALD_RESIN_BRICKS_SLAB = registerCustomBlock("emerald_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block EMERALD_RESIN_BRICKS_WALL = registerCustomBlock("emerald_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block EMERALD_RESIN_BLOCK = registerBlock("emerald_resin_block", ABS_RESIN_BLOCK);
    public static final Block EMERALD_RESIN_BLOCK_STAIRS = registerCustomBlock("emerald_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.EMERALD_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block EMERALD_RESIN_BLOCK_SLAB = registerCustomBlock("emerald_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block EMERALD_RESIN_BLOCK_WALL = registerCustomBlock("emerald_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_EMERALD_RESIN_BRICKS = registerBlock("chiseled_emerald_resin_bricks", ABS_BRICKS);
    public static final Block EMERALD_RESIN_CLUMP = registerCustomBlockNotItem("emerald_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block DUSK_RESIN_BRICKS = registerBlock("dusk_resin_bricks", ABS_BRICKS);
    public static final Block DUSK_RESIN_BRICKS_STAIRS = registerCustomBlock("dusk_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DUSK_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block DUSK_RESIN_BRICKS_SLAB = registerCustomBlock("dusk_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block DUSK_RESIN_BRICKS_WALL = registerCustomBlock("dusk_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block DUSK_RESIN_BLOCK = registerBlock("dusk_resin_block", ABS_RESIN_BLOCK);
    public static final Block DUSK_RESIN_BLOCK_STAIRS = registerCustomBlock("dusk_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DUSK_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DUSK_RESIN_BLOCK_SLAB = registerCustomBlock("dusk_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DUSK_RESIN_BLOCK_WALL = registerCustomBlock("dusk_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_DUSK_RESIN_BRICKS = registerBlock("chiseled_dusk_resin_bricks", ABS_BRICKS);
    public static final Block DUSK_RESIN_CLUMP = registerCustomBlockNotItem("dusk_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block DAYBREAK_RESIN_BRICKS = registerBlock("daybreak_resin_bricks", ABS_BRICKS);
    public static final Block DAYBREAK_RESIN_BRICKS_STAIRS = registerCustomBlock("daybreak_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DAYBREAK_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block DAYBREAK_RESIN_BRICKS_SLAB = registerCustomBlock("daybreak_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block DAYBREAK_RESIN_BRICKS_WALL = registerCustomBlock("daybreak_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block DAYBREAK_RESIN_BLOCK = registerBlock("daybreak_resin_block", ABS_RESIN_BLOCK);
    public static final Block DAYBREAK_RESIN_BLOCK_STAIRS = registerCustomBlock("daybreak_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DAYBREAK_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DAYBREAK_RESIN_BLOCK_SLAB = registerCustomBlock("daybreak_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DAYBREAK_RESIN_BLOCK_WALL = registerCustomBlock("daybreak_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_DAYBREAK_RESIN_BRICKS = registerBlock("chiseled_daybreak_resin_bricks", ABS_BRICKS);
    public static final Block DAYBREAK_RESIN_CLUMP = registerCustomBlockNotItem("daybreak_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block SILT_RESIN_BRICKS = registerBlock("silt_resin_bricks", ABS_BRICKS);
    public static final Block SILT_RESIN_BRICKS_STAIRS = registerCustomBlock("silt_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SILT_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block SILT_RESIN_BRICKS_SLAB = registerCustomBlock("silt_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SILT_RESIN_BRICKS_WALL = registerCustomBlock("silt_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SILT_RESIN_BLOCK = registerBlock("silt_resin_block", ABS_RESIN_BLOCK);
    public static final Block SILT_RESIN_BLOCK_STAIRS = registerCustomBlock("silt_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SILT_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SILT_RESIN_BLOCK_SLAB = registerCustomBlock("silt_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SILT_RESIN_BLOCK_WALL = registerCustomBlock("silt_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_SILT_RESIN_BRICKS = registerBlock("chiseled_silt_resin_bricks", ABS_BRICKS);
    public static final Block SILT_RESIN_CLUMP = registerCustomBlockNotItem("silt_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block GRAPHITE_RESIN_BRICKS = registerBlock("graphite_resin_bricks", ABS_BRICKS);
    public static final Block GRAPHITE_RESIN_BRICKS_STAIRS = registerCustomBlock("graphite_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GRAPHITE_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block GRAPHITE_RESIN_BRICKS_SLAB = registerCustomBlock("graphite_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block GRAPHITE_RESIN_BRICKS_WALL = registerCustomBlock("graphite_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block GRAPHITE_RESIN_BLOCK = registerBlock("graphite_resin_block", ABS_RESIN_BLOCK);
    public static final Block GRAPHITE_RESIN_BLOCK_STAIRS = registerCustomBlock("graphite_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GRAPHITE_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GRAPHITE_RESIN_BLOCK_SLAB = registerCustomBlock("graphite_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GRAPHITE_RESIN_BLOCK_WALL = registerCustomBlock("graphite_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_GRAPHITE_RESIN_BRICKS = registerBlock("chiseled_graphite_resin_bricks", ABS_BRICKS);
    public static final Block GRAPHITE_RESIN_CLUMP = registerCustomBlockNotItem("graphite_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block OBSIDIAN_RESIN_BRICKS = registerBlock("obsidian_resin_bricks", ABS_BRICKS);
    public static final Block OBSIDIAN_RESIN_BRICKS_STAIRS = registerCustomBlock("obsidian_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.OBSIDIAN_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block OBSIDIAN_RESIN_BRICKS_SLAB = registerCustomBlock("obsidian_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block OBSIDIAN_RESIN_BRICKS_WALL = registerCustomBlock("obsidian_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block OBSIDIAN_RESIN_BLOCK = registerBlock("obsidian_resin_block", ABS_RESIN_BLOCK);
    public static final Block OBSIDIAN_RESIN_BLOCK_STAIRS = registerCustomBlock("obsidian_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.OBSIDIAN_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block OBSIDIAN_RESIN_BLOCK_SLAB = registerCustomBlock("obsidian_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block OBSIDIAN_RESIN_BLOCK_WALL = registerCustomBlock("obsidian_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_OBSIDIAN_RESIN_BRICKS = registerBlock("chiseled_obsidian_resin_bricks", ABS_BRICKS);
    public static final Block OBSIDIAN_RESIN_CLUMP = registerCustomBlockNotItem("obsidian_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block COCOA_RESIN_BRICKS = registerBlock("cocoa_resin_bricks", ABS_BRICKS);
    public static final Block COCOA_RESIN_BRICKS_STAIRS = registerCustomBlock("cocoa_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.COCOA_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block COCOA_RESIN_BRICKS_SLAB = registerCustomBlock("cocoa_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block COCOA_RESIN_BRICKS_WALL = registerCustomBlock("cocoa_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block COCOA_RESIN_BLOCK = registerBlock("cocoa_resin_block", ABS_RESIN_BLOCK);
    public static final Block COCOA_RESIN_BLOCK_STAIRS = registerCustomBlock("cocoa_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.COCOA_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block COCOA_RESIN_BLOCK_SLAB = registerCustomBlock("cocoa_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block COCOA_RESIN_BLOCK_WALL = registerCustomBlock("cocoa_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_COCOA_RESIN_BRICKS = registerBlock("chiseled_cocoa_resin_bricks", ABS_BRICKS);
    public static final Block COCOA_RESIN_CLUMP = registerCustomBlockNotItem("cocoa_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block POLISHED_RESIN = registerBlock("polished_resin", ABS_RESIN_BLOCK);
    public static final Block POLISHED_RESIN_STAIRS = registerCustomBlock("polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block POLISHED_RESIN_SLAB = registerCustomBlock("polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block POLISHED_RESIN_WALL = registerCustomBlock("polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block BEETROOT_POLISHED_RESIN = registerBlock("beetroot_polished_resin", ABS_RESIN_BLOCK);
    public static final Block BEETROOT_POLISHED_RESIN_STAIRS = registerCustomBlock("beetroot_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BEETROOT_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BEETROOT_POLISHED_RESIN_SLAB = registerCustomBlock("beetroot_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BEETROOT_POLISHED_RESIN_WALL = registerCustomBlock("beetroot_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block CARAMEL_POLISHED_RESIN = registerBlock("caramel_polished_resin", ABS_RESIN_BLOCK);
    public static final Block CARAMEL_POLISHED_RESIN_STAIRS = registerCustomBlock("caramel_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CARAMEL_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CARAMEL_POLISHED_RESIN_SLAB = registerCustomBlock("caramel_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CARAMEL_POLISHED_RESIN_WALL = registerCustomBlock("caramel_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block LEMON_POLISHED_RESIN = registerBlock("lemon_polished_resin", ABS_RESIN_BLOCK);
    public static final Block LEMON_POLISHED_RESIN_STAIRS = registerCustomBlock("lemon_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.LEMON_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block LEMON_POLISHED_RESIN_SLAB = registerCustomBlock("lemon_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block LEMON_POLISHED_RESIN_WALL = registerCustomBlock("lemon_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block TOXIC_POLISHED_RESIN = registerBlock("toxic_polished_resin", ABS_RESIN_BLOCK);
    public static final Block TOXIC_POLISHED_RESIN_STAIRS = registerCustomBlock("toxic_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.TOXIC_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block TOXIC_POLISHED_RESIN_SLAB = registerCustomBlock("toxic_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block TOXIC_POLISHED_RESIN_WALL = registerCustomBlock("toxic_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block EMERALD_POLISHED_RESIN = registerBlock("emerald_polished_resin", ABS_RESIN_BLOCK);
    public static final Block EMERALD_POLISHED_RESIN_STAIRS = registerCustomBlock("emerald_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.EMERALD_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block EMERALD_POLISHED_RESIN_SLAB = registerCustomBlock("emerald_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block EMERALD_POLISHED_RESIN_WALL = registerCustomBlock("emerald_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block JADE_POLISHED_RESIN = registerBlock("jade_polished_resin", ABS_RESIN_BLOCK);
    public static final Block JADE_POLISHED_RESIN_STAIRS = registerCustomBlock("jade_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.JADE_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block JADE_POLISHED_RESIN_SLAB = registerCustomBlock("jade_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block JADE_POLISHED_RESIN_WALL = registerCustomBlock("jade_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block OCEAN_POLISHED_RESIN = registerBlock("ocean_polished_resin", ABS_RESIN_BLOCK);
    public static final Block OCEAN_POLISHED_RESIN_STAIRS = registerCustomBlock("ocean_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.OCEAN_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block OCEAN_POLISHED_RESIN_SLAB = registerCustomBlock("ocean_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block OCEAN_POLISHED_RESIN_WALL = registerCustomBlock("ocean_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block GLACIER_POLISHED_RESIN = registerBlock("glacier_polished_resin", ABS_RESIN_BLOCK);
    public static final Block GLACIER_POLISHED_RESIN_STAIRS = registerCustomBlock("glacier_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GLACIER_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GLACIER_POLISHED_RESIN_SLAB = registerCustomBlock("glacier_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GLACIER_POLISHED_RESIN_WALL = registerCustomBlock("glacier_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block BUBBLE_POLISHED_RESIN = registerBlock("bubble_polished_resin", ABS_RESIN_BLOCK);
    public static final Block BUBBLE_POLISHED_RESIN_STAIRS = registerCustomBlock("bubble_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BUBBLE_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BUBBLE_POLISHED_RESIN_SLAB = registerCustomBlock("bubble_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BUBBLE_POLISHED_RESIN_WALL = registerCustomBlock("bubble_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block DUSK_POLISHED_RESIN = registerBlock("dusk_polished_resin", ABS_RESIN_BLOCK);
    public static final Block DUSK_POLISHED_RESIN_STAIRS = registerCustomBlock("dusk_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DUSK_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DUSK_POLISHED_RESIN_SLAB = registerCustomBlock("dusk_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DUSK_POLISHED_RESIN_WALL = registerCustomBlock("dusk_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block CHORUS_POLISHED_RESIN = registerBlock("chorus_polished_resin", ABS_RESIN_BLOCK);
    public static final Block CHORUS_POLISHED_RESIN_STAIRS = registerCustomBlock("chorus_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CHORUS_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHORUS_POLISHED_RESIN_SLAB = registerCustomBlock("chorus_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHORUS_POLISHED_RESIN_WALL = registerCustomBlock("chorus_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block DAYBREAK_POLISHED_RESIN = registerBlock("daybreak_polished_resin", ABS_RESIN_BLOCK);
    public static final Block DAYBREAK_POLISHED_RESIN_STAIRS = registerCustomBlock("daybreak_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DAYBREAK_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DAYBREAK_POLISHED_RESIN_SLAB = registerCustomBlock("daybreak_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DAYBREAK_POLISHED_RESIN_WALL = registerCustomBlock("daybreak_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block SILT_POLISHED_RESIN = registerBlock("silt_polished_resin", ABS_RESIN_BLOCK);
    public static final Block SILT_POLISHED_RESIN_STAIRS = registerCustomBlock("silt_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SILT_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SILT_POLISHED_RESIN_SLAB = registerCustomBlock("silt_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SILT_POLISHED_RESIN_WALL = registerCustomBlock("silt_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block GRAPHITE_POLISHED_RESIN = registerBlock("graphite_polished_resin", ABS_RESIN_BLOCK);
    public static final Block GRAPHITE_POLISHED_RESIN_STAIRS = registerCustomBlock("graphite_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GRAPHITE_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GRAPHITE_POLISHED_RESIN_SLAB = registerCustomBlock("graphite_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GRAPHITE_POLISHED_RESIN_WALL = registerCustomBlock("graphite_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block OBSIDIAN_POLISHED_RESIN = registerBlock("obsidian_polished_resin", ABS_RESIN_BLOCK);
    public static final Block OBSIDIAN_POLISHED_RESIN_STAIRS = registerCustomBlock("obsidian_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.OBSIDIAN_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block OBSIDIAN_POLISHED_RESIN_SLAB = registerCustomBlock("obsidian_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block OBSIDIAN_POLISHED_RESIN_WALL = registerCustomBlock("obsidian_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block COCOA_POLISHED_RESIN = registerBlock("cocoa_polished_resin", ABS_RESIN_BLOCK);
    public static final Block COCOA_POLISHED_RESIN_STAIRS = registerCustomBlock("cocoa_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.COCOA_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block COCOA_POLISHED_RESIN_SLAB = registerCustomBlock("cocoa_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block COCOA_POLISHED_RESIN_WALL = registerCustomBlock("cocoa_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);

    public static final Block AMETHYST_TILES = registerBlock("amethyst_tiles", ABS_AMETHYST);
    public static final Block AMETHYST_TILES_STAIRS = registerCustomBlock("amethyst_tiles_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.AMETHYST_TILES.defaultBlockState(), ABS_AMETHYST), ABS_AMETHYST);
    public static final Block AMETHYST_TILES_SLAB = registerCustomBlock("amethyst_tiles_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_AMETHYST), ABS_AMETHYST);
    public static final Block AMETHYST_TILES_WALL = registerCustomBlock("amethyst_tiles_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_AMETHYST), ABS_AMETHYST);

    public static final Block AMETHYST_BRICKS = registerBlock("amethyst_bricks", ABS_AMETHYST);
    public static final Block AMETHYST_BRICKS_STAIRS = registerCustomBlock("amethyst_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.AMETHYST_BRICKS.defaultBlockState(), ABS_AMETHYST), ABS_AMETHYST);
    public static final Block AMETHYST_BRICKS_SLAB = registerCustomBlock("amethyst_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_AMETHYST), ABS_AMETHYST);
    public static final Block AMETHYST_BRICKS_WALL = registerCustomBlock("amethyst_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_AMETHYST), ABS_AMETHYST);

    public static final Block ABERRANT_AMETHYST_BLOCK = registerBlock("aberrant_amethyst_block", ABS_AMETHYST);
    public static final Block BUDDING_ABERRANT_AMETHYST = registerCustomBlock("budding_aberrant_amethyst", (BlockBehaviour.Properties settings) -> new BuddingAberrantAmethystBlock(ABS_BUDDING_AMETHYST), ABS_BUDDING_AMETHYST);
    public static final Block SMALL_ABERRANT_AMETHYST_BUD = registerCustomBlock("small_aberrant_amethyst_bud", (BlockBehaviour.Properties settings) -> new AmethystClusterBlock(3.0f, 8.0f, ABS_SMALL_AMETHYST_BUD), ABS_SMALL_AMETHYST_BUD);
    public static final Block MEDIUM_ABERRANT_AMETHYST_BUD = registerCustomBlock("medium_aberrant_amethyst_bud", (BlockBehaviour.Properties settings) -> new AmethystClusterBlock(4.0f, 10.0f, ABS_MEDIUM_AMETHYST_BUD), ABS_MEDIUM_AMETHYST_BUD);
    public static final Block LARGE_ABERRANT_AMETHYST_BUD = registerCustomBlock("large_aberrant_amethyst_bud", (BlockBehaviour.Properties settings) -> new AmethystClusterBlock(5.0f, 10.0f, ABS_LARGE_AMETHYST_BUD), ABS_LARGE_AMETHYST_BUD);
    public static final Block ABERRANT_AMETHYST_CLUSTER = registerCustomBlock("aberrant_amethyst_cluster", (BlockBehaviour.Properties settings) -> new AmethystClusterBlock(7.0f, 10.0f, ABS_AMETHYST_CLUSTER), ABS_AMETHYST_CLUSTER);

    public static final Block ABERRANT_AMETHYST_TILES = registerBlock("aberrant_amethyst_tiles", ABS_AMETHYST);
    public static final Block ABERRANT_AMETHYST_TILES_STAIRS = registerCustomBlock("aberrant_amethyst_tiles_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_AMETHYST_TILES.defaultBlockState(), ABS_AMETHYST), ABS_AMETHYST);
    public static final Block ABERRANT_AMETHYST_TILES_SLAB = registerCustomBlock("aberrant_amethyst_tiles_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_AMETHYST), ABS_AMETHYST);
    public static final Block ABERRANT_AMETHYST_TILES_WALL = registerCustomBlock("aberrant_amethyst_tiles_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_AMETHYST), ABS_AMETHYST);

    public static final Block ABERRANT_AMETHYST_BRICKS = registerBlock("aberrant_amethyst_bricks", ABS_AMETHYST);
    public static final Block ABERRANT_AMETHYST_BRICKS_STAIRS = registerCustomBlock("aberrant_amethyst_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_AMETHYST_BRICKS.defaultBlockState(), ABS_AMETHYST), ABS_AMETHYST);
    public static final Block ABERRANT_AMETHYST_BRICKS_SLAB = registerCustomBlock("aberrant_amethyst_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_AMETHYST), ABS_AMETHYST);
    public static final Block ABERRANT_AMETHYST_BRICKS_WALL = registerCustomBlock("aberrant_amethyst_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_AMETHYST), ABS_AMETHYST);

    public static final Block ABERRANT_SOUL_SOIL = registerBlock("aberrant_soul_soil",  ABS_SOUL_SOIL);
    public static final Block ABERRANT_SOUL_SAND = registerCustomBlock("aberrant_soul_sand", (BlockBehaviour.Properties settings) -> new SoulSandBlock(ABS_SOUL_SAND), ABS_SOUL_SAND);
    public static final Block ABERRANT_SOUL_SANDSTONE = registerBlock("aberrant_soul_sandstone",  ABS_SANDSTONE);
    public static final Block ABERRANT_SOUL_SANDSTONE_STAIRS = registerCustomBlock("aberrant_soul_sandstone_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_SOUL_SANDSTONE.defaultBlockState(), ABS_SANDSTONE), ABS_SANDSTONE);
    public static final Block ABERRANT_SOUL_SANDSTONE_SLAB = registerCustomBlock("aberrant_soul_sandstone_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_SANDSTONE), ABS_SANDSTONE);
    public static final Block ABERRANT_SOUL_SANDSTONE_WALL = registerCustomBlock("aberrant_soul_sandstone_wall",  (BlockBehaviour.Properties settings) -> new WallBlock(ABS_SANDSTONE), ABS_SANDSTONE);
    public static final Block ABERRANT_CUT_SOUL_SANDSTONE = registerBlock("aberrant_cut_soul_sandstone",  ABS_SANDSTONE);
    public static final Block ABERRANT_CHISELED_SOUL_SANDSTONE = registerBlock("aberrant_chiseled_soul_sandstone",  ABS_SANDSTONE);
    public static final Block ABERRANT_SMOOTH_SOUL_SANDSTONE = registerBlock("aberrant_smooth_soul_sandstone",  ABS_SANDSTONE);
    public static final Block ABERRANT_SMOOTH_SOUL_SANDSTONE_STAIRS = registerCustomBlock("aberrant_smooth_soul_sandstone_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_SMOOTH_SOUL_SANDSTONE.defaultBlockState(), ABS_SANDSTONE), ABS_SANDSTONE);
    public static final Block ABERRANT_SMOOTH_SOUL_SANDSTONE_SLAB = registerCustomBlock("aberrant_smooth_soul_sandstone_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_SANDSTONE), ABS_SANDSTONE);
    public static final Block ABERRANT_SMOOTH_SOUL_SANDSTONE_WALL = registerCustomBlock("aberrant_smooth_soul_sandstone_wall",  (BlockBehaviour.Properties settings) -> new WallBlock(ABS_SANDSTONE), ABS_SANDSTONE);

    public static final Block ABERRANT_PUMPKIN = registerCustomBlock("aberrant_pumpkin", PumpkinBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.PUMPKIN));
    public static final Block ABERRANT_CARVED_PUMPKIN = registerCustomBlock("aberrant_carved_pumpkin", CarvedPumpkinBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARVED_PUMPKIN));
    public static final Block ABERRANT_JACK_O_LANTERN = registerCustomBlock("aberrant_jack_o_lantern", CarvedPumpkinBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.JACK_O_LANTERN));

    public static final Block ABERRANT_OBSIDIAN = registerBlock("aberrant_obsidian", BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN));
    public static final Block ABERRANT_CRYING_OBSIDIAN = registerCustomBlock("aberrant_crying_obsidian", CryingObsidianBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CRYING_OBSIDIAN));

    public static final Block ABERRANT_NETHERRACK = registerBlock("aberrant_netherrack", BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERRACK));

    public static final Block ABERRANT_NETHER_BRICKS = registerBlock("aberrant_nether_bricks", ABS_NETHER_BRICKS);
    public static final Block ABERRANT_NETHER_BRICKS_STAIRS = registerCustomBlock("aberrant_nether_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_NETHER_BRICKS.defaultBlockState(), ABS_NETHER_BRICKS), ABS_NETHER_BRICKS);
    public static final Block ABERRANT_NETHER_BRICKS_SLAB = registerCustomBlock("aberrant_nether_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_NETHER_BRICKS), ABS_NETHER_BRICKS);
    public static final Block ABERRANT_NETHER_BRICKS_WALL = registerCustomBlock("aberrant_nether_bricks_wall",  (BlockBehaviour.Properties settings) -> new WallBlock(ABS_NETHER_BRICKS), ABS_NETHER_BRICKS);

    public static final Block CRACKED_ABERRANT_NETHER_BRICKS = registerBlock("cracked_aberrant_nether_bricks", ABS_NETHER_BRICKS);
    public static final Block CRACKED_ABERRANT_NETHER_BRICKS_STAIRS = registerCustomBlock("cracked_aberrant_nether_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CRACKED_ABERRANT_NETHER_BRICKS.defaultBlockState(), ABS_NETHER_BRICKS), ABS_NETHER_BRICKS);
    public static final Block CRACKED_ABERRANT_NETHER_BRICKS_SLAB = registerCustomBlock("cracked_aberrant_nether_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_NETHER_BRICKS), ABS_NETHER_BRICKS);
    public static final Block CRACKED_ABERRANT_NETHER_BRICKS_WALL = registerCustomBlock("cracked_aberrant_nether_bricks_wall",  (BlockBehaviour.Properties settings) -> new WallBlock(ABS_NETHER_BRICKS), ABS_NETHER_BRICKS);

    public static final Block CHISELED_ABERRANT_NETHER_BRICKS = registerBlock("chiseled_aberrant_nether_bricks", ABS_NETHER_BRICKS);
    public static final Block CHISELED_ABERRANT_NETHER_BRICKS_STAIRS = registerCustomBlock("chiseled_aberrant_nether_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.CHISELED_ABERRANT_NETHER_BRICKS.defaultBlockState(), ABS_NETHER_BRICKS), ABS_NETHER_BRICKS);
    public static final Block CHISELED_ABERRANT_NETHER_BRICKS_SLAB = registerCustomBlock("chiseled_aberrant_nether_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_NETHER_BRICKS), ABS_NETHER_BRICKS);
    public static final Block CHISELED_ABERRANT_NETHER_BRICKS_WALL = registerCustomBlock("chiseled_aberrant_nether_bricks_wall",  (BlockBehaviour.Properties settings) -> new WallBlock(ABS_NETHER_BRICKS), ABS_NETHER_BRICKS);

    public static final Block ABERRANT_RED_NETHER_BRICKS = registerBlock("aberrant_red_nether_bricks", ABS_RED_NETHER_BRICKS);
    public static final Block ABERRANT_RED_NETHER_BRICKS_STAIRS = registerCustomBlock("aberrant_red_nether_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ABERRANT_RED_NETHER_BRICKS.defaultBlockState(), ABS_RED_NETHER_BRICKS), ABS_RED_NETHER_BRICKS);
    public static final Block ABERRANT_RED_NETHER_BRICKS_SLAB = registerCustomBlock("aberrant_red_nether_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RED_NETHER_BRICKS), ABS_RED_NETHER_BRICKS);
    public static final Block ABERRANT_RED_NETHER_BRICKS_WALL = registerCustomBlock("aberrant_red_nether_bricks_wall",  (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RED_NETHER_BRICKS), ABS_RED_NETHER_BRICKS);

    public static final Block ABERRANT_GLOWSTONE = registerBlock("aberrant_glowstone", BlockBehaviour.Properties.ofFullCopy(Blocks.GLOWSTONE));

    public static final Block ABERRANT_REDSTONE_LAMP = registerCustomBlock("aberrant_redstone_lamp", RedstoneLampBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_LAMP));
    public static final Block ABERRANT_OCHRE_FROGLIGHT = registerCustomBlock("aberrant_ochre_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OCHRE_FROGLIGHT));
    public static final Block ABERRANT_VERDANT_FROGLIGHT = registerCustomBlock("aberrant_verdant_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.VERDANT_FROGLIGHT));
    public static final Block ABERRANT_PEARLESCENT_FROGLIGHT = registerCustomBlock("aberrant_pearlescent_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.PEARLESCENT_FROGLIGHT));

    public static final Block NETHERITE_FENCE = registerCustomBlock("netherite_fence", FenceBlock::new,BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERITE_BLOCK));

    public static final BlockBehaviour.Properties ABS_COPPER_BARS = BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0f, 6.0f).sound(
            //? if <26.4 {
            SoundType.COPPER
             //?} else {
            /*BlockSoundSets.COPPER
            *///?}
    ).noOcclusion();
    public static final BlockBehaviour.Properties ABS_COPPER_TRAPDOOR = BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.COPPER_TRAPDOOR);
            //?} else {
            
            /*Blocks.COPPER_TRAPDOOR.weathering().unaffected());
             
            *///?}
    public static final BlockBehaviour.Properties ABS_COPPER_GRATE = BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.COPPER_GRATE);
            //?} else {
            
            /*Blocks.COPPER_GRATE.weathering().unaffected());
             
            *///?}
    public static final BlockBehaviour.Properties ABS_COPPER_DOOR = BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.COPPER_DOOR);
            //?} else {
            
            /*Blocks.COPPER_DOOR.weathering().unaffected());
             
            *///?}
    public static final BlockBehaviour.Properties ABS_COPPER_CHAINS = BlockBehaviour.Properties.of().forceSolidOn().requiresCorrectToolForDrops().strength(5.0f, 6.0f).sound(
                    //? if <26.4 {
                    SoundType.CHAIN
                     //?} else {
                    /*BlockSoundSets.CHAIN
                    *///?}
            ).noOcclusion();
    public static final BlockBehaviour.Properties ABS_COPPER_LANTERNS = BlockBehaviour.Properties.of().mapColor(MapColor.METAL).forceSolidOn().strength(3.5f).sound(
            //? if <26.4 {
            SoundType.LANTERN
             //?} else {
            /*BlockSoundSets.LANTERN
            *///?}
    ).lightLevel(state -> 15).noOcclusion().pushReaction(
            //? if <26.3 {
            PushReaction.DESTROY
            //? } else {
            /*PushReaction.POPPED
            *///?}
    );
    public static final BlockBehaviour.Properties ABS_COPPER_BULB = BlockBehaviour.Properties.ofFullCopy(
            //? if <26.2 {
            Blocks.COPPER_BULB);
            //?} else {
            
            /*Blocks.COPPER_BULB.weathering().unaffected());
             
            *///?}

    public static final Block ABERRANT_CUT_COPPER = registerCustomBlock("aberrant_cut_copper", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.UNAFFECTED, settings), ABS_COPPER_BLOCK);
    public static final Block ABERRANT_CUT_COPPER_STAIRS = registerCustomBlock("aberrant_cut_copper_stairs", (BlockBehaviour.Properties settings) -> new WeatheringCopperStairBlock(WeatheringCopper.WeatherState.UNAFFECTED, ABERRANT_CUT_COPPER.defaultBlockState(), settings), ABS_COPPER_BLOCK);
    public static final Block ABERRANT_CUT_COPPER_SLAB = registerCustomBlock("aberrant_cut_copper_slab", (BlockBehaviour.Properties settings) -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.UNAFFECTED, settings), ABS_COPPER_BLOCK);
    public static final Block ABERRANT_CHISELED_COPPER = registerCustomBlock("aberrant_chiseled_copper", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.UNAFFECTED, settings), ABS_COPPER_BLOCK);
    public static final Block ABERRANT_COPPER_BLOCK = registerCustomBlock("aberrant_copper_block", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.UNAFFECTED, settings), ABS_COPPER_BLOCK);
    public static final Block ABERRANT_COPPER_TRAPDOOR = registerCustomBlock("aberrant_copper_trapdoor", (BlockBehaviour.Properties settings) -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.UNAFFECTED, settings), ABS_COPPER_TRAPDOOR);
    public static final Block ABERRANT_COPPER_GRATE = registerCustomBlock("aberrant_copper_grate", (BlockBehaviour.Properties settings) -> new WeatheringCopperGrateBlock(WeatheringCopper.WeatherState.UNAFFECTED, settings), ABS_COPPER_GRATE);
    public static final Block ABERRANT_COPPER_DOOR = registerCustomBlock("aberrant_copper_door", (BlockBehaviour.Properties settings) -> new WeatheringCopperDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.UNAFFECTED, settings), ABS_COPPER_DOOR);
    public static final Block ABERRANT_COPPER_BULB = registerCustomBlock("aberrant_copper_bulb", (BlockBehaviour.Properties settings) -> new WeatheringCopperBulbBlock(WeatheringCopper.WeatherState.UNAFFECTED, settings), ABS_COPPER_BULB);
    //? if <26.2 {
    public static final WeatheringCopperBlocks ABERRANT_COPPER_BARS = WeatheringCopperBlocks.create("aberrant_copper_bars", ModBlocks::registerCustomBlock, IronBarsBlock::new, WeatheringCopperBarsBlock::new, oxidationLevel -> ABS_COPPER_BARS);
    public static final WeatheringCopperBlocks ABERRANT_COPPER_CHAINS = WeatheringCopperBlocks.create("aberrant_copper_chain", ModBlocks::registerCustomBlock, ChainBlock::new, WeatheringCopperChainBlock::new, oxidationLevel -> ABS_COPPER_CHAINS);
    public static final WeatheringCopperBlocks ABERRANT_COPPER_LANTERNS = WeatheringCopperBlocks.create("aberrant_copper_lantern", ModBlocks::registerCustomBlock, LanternBlock::new, WeatheringLanternBlock::new, oxidationLevel -> ABS_COPPER_LANTERNS);
    //? } else {
    /*private static WeatheringCopperCollection<BlockItemId> createSimpleCopper(String baseName) {
        return WeatheringCopperCollection.prefixWithState(WeatheringCopperCollection.create(baseName))
                .map(BlockItemId::create);
    }
    public static final WeatheringCopperCollection<Block> ABERRANT_COPPER_BARS = WeatheringCopperCollection.registerBlocks(createSimpleCopper("aberrant_copper_bars"), (a, b, c) -> registerCustomBlock(a.block().identifier().getPath(), b, c), (s, p) -> new IronBarsBlock(p), WeatheringCopperBarsBlock::new, oxidationLevel -> ABS_COPPER_BARS);
    public static final WeatheringCopperCollection<Block> ABERRANT_COPPER_CHAINS = WeatheringCopperCollection.registerBlocks(createSimpleCopper("aberrant_copper_chain"), (a, b, c) -> registerCustomBlock(a.block().identifier().getPath(), b, c), (s, p) -> new ChainBlock(p), WeatheringCopperChainBlock::new, oxidationLevel -> ABS_COPPER_CHAINS);
    public static final WeatheringCopperCollection<Block> ABERRANT_COPPER_LANTERNS = WeatheringCopperCollection.registerBlocks(createSimpleCopper("aberrant_copper_lantern"), (a, b, c) -> registerCustomBlock(a.block().identifier().getPath(), b, c), (s, p) -> new LanternBlock(p), WeatheringLanternBlock::new, oxidationLevel -> ABS_COPPER_LANTERNS);
    *///?}

    public static final Block EXPOSED_ABERRANT_CUT_COPPER = registerCustomBlock("exposed_aberrant_cut_copper", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.EXPOSED, settings), ABS_COPPER_BLOCK);
    public static final Block EXPOSED_ABERRANT_CUT_COPPER_STAIRS = registerCustomBlock("exposed_aberrant_cut_copper_stairs", (BlockBehaviour.Properties settings) -> new WeatheringCopperStairBlock(WeatheringCopper.WeatherState.EXPOSED, ABERRANT_CUT_COPPER.defaultBlockState(), settings), ABS_COPPER_BLOCK);
    public static final Block EXPOSED_ABERRANT_CUT_COPPER_SLAB = registerCustomBlock("exposed_aberrant_cut_copper_slab", (BlockBehaviour.Properties settings) -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.EXPOSED, settings), ABS_COPPER_BLOCK);
    public static final Block EXPOSED_ABERRANT_CHISELED_COPPER = registerCustomBlock("exposed_aberrant_chiseled_copper", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.EXPOSED, settings), ABS_COPPER_BLOCK);
    public static final Block EXPOSED_ABERRANT_COPPER = registerCustomBlock("exposed_aberrant_copper", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.EXPOSED, settings), ABS_COPPER_BLOCK);
    public static final Block EXPOSED_ABERRANT_COPPER_TRAPDOOR = registerCustomBlock("exposed_aberrant_copper_trapdoor", (BlockBehaviour.Properties settings) -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.EXPOSED, settings), ABS_COPPER_TRAPDOOR);
    public static final Block EXPOSED_ABERRANT_COPPER_GRATE = registerCustomBlock("exposed_aberrant_copper_grate", (BlockBehaviour.Properties settings) -> new WeatheringCopperGrateBlock(WeatheringCopper.WeatherState.EXPOSED, settings), ABS_COPPER_GRATE);
    public static final Block EXPOSED_ABERRANT_COPPER_DOOR = registerCustomBlock("exposed_aberrant_copper_door", (BlockBehaviour.Properties settings) -> new WeatheringCopperDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.EXPOSED, settings), ABS_COPPER_DOOR);
    public static final Block EXPOSED_ABERRANT_COPPER_BULB = registerCustomBlock("exposed_aberrant_copper_bulb", (BlockBehaviour.Properties settings) -> new WeatheringCopperBulbBlock(WeatheringCopper.WeatherState.EXPOSED, settings), ABS_COPPER_BULB);

    public static final Block WEATHERED_ABERRANT_CUT_COPPER = registerCustomBlock("weathered_aberrant_cut_copper", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_BLOCK);
    public static final Block WEATHERED_ABERRANT_CUT_COPPER_STAIRS = registerCustomBlock("weathered_aberrant_cut_copper_stairs", (BlockBehaviour.Properties settings) -> new WeatheringCopperStairBlock(WeatheringCopper.WeatherState.WEATHERED, ABERRANT_CUT_COPPER.defaultBlockState(), settings), ABS_COPPER_BLOCK);
    public static final Block WEATHERED_ABERRANT_CUT_COPPER_SLAB = registerCustomBlock("weathered_aberrant_cut_copper_slab", (BlockBehaviour.Properties settings) -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_BLOCK);
    public static final Block WEATHERED_ABERRANT_CHISELED_COPPER = registerCustomBlock("weathered_aberrant_chiseled_copper", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_BLOCK);
    public static final Block WEATHERED_ABERRANT_COPPER = registerCustomBlock("weathered_aberrant_copper", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_BLOCK);
    public static final Block WEATHERED_ABERRANT_COPPER_TRAPDOOR = registerCustomBlock("weathered_aberrant_copper_trapdoor", (BlockBehaviour.Properties settings) -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_TRAPDOOR);
    public static final Block WEATHERED_ABERRANT_COPPER_GRATE = registerCustomBlock("weathered_aberrant_copper_grate", (BlockBehaviour.Properties settings) -> new WeatheringCopperGrateBlock(WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_GRATE);
    public static final Block WEATHERED_ABERRANT_COPPER_DOOR = registerCustomBlock("weathered_aberrant_copper_door", (BlockBehaviour.Properties settings) -> new WeatheringCopperDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_DOOR);
    public static final Block WEATHERED_ABERRANT_COPPER_BULB = registerCustomBlock("weathered_aberrant_copper_bulb", (BlockBehaviour.Properties settings) -> new WeatheringCopperBulbBlock(WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_BULB);

    public static final Block OXIDIZED_ABERRANT_CUT_COPPER = registerCustomBlock("oxidized_aberrant_cut_copper", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_BLOCK);
    public static final Block OXIDIZED_ABERRANT_CUT_COPPER_STAIRS = registerCustomBlock("oxidized_aberrant_cut_copper_stairs", (BlockBehaviour.Properties settings) -> new WeatheringCopperStairBlock(WeatheringCopper.WeatherState.WEATHERED, ABERRANT_CUT_COPPER.defaultBlockState(), settings), ABS_COPPER_BLOCK);
    public static final Block OXIDIZED_ABERRANT_CUT_COPPER_SLAB = registerCustomBlock("oxidized_aberrant_cut_copper_slab", (BlockBehaviour.Properties settings) -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_BLOCK);
    public static final Block OXIDIZED_ABERRANT_CHISELED_COPPER = registerCustomBlock("oxidized_aberrant_chiseled_copper", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_BLOCK);
    public static final Block OXIDIZED_ABERRANT_COPPER = registerCustomBlock("oxidized_aberrant_copper", (BlockBehaviour.Properties settings) -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.OXIDIZED, settings), ABS_COPPER_BLOCK);
    public static final Block OXIDIZED_ABERRANT_COPPER_TRAPDOOR = registerCustomBlock("oxidized_aberrant_copper_trapdoor", (BlockBehaviour.Properties settings) -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_TRAPDOOR);
    public static final Block OXIDIZED_ABERRANT_COPPER_GRATE = registerCustomBlock("oxidized_aberrant_copper_grate", (BlockBehaviour.Properties settings) -> new WeatheringCopperGrateBlock(WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_GRATE);
    public static final Block OXIDIZED_ABERRANT_COPPER_DOOR = registerCustomBlock("oxidized_aberrant_copper_door", (BlockBehaviour.Properties settings) -> new WeatheringCopperDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_DOOR);
    public static final Block OXIDIZED_ABERRANT_COPPER_BULB = registerCustomBlock("oxidized_aberrant_copper_bulb", (BlockBehaviour.Properties settings) -> new WeatheringCopperBulbBlock(WeatheringCopper.WeatherState.WEATHERED, settings), ABS_COPPER_BULB);

    public static final Block WAXED_ABERRANT_CUT_COPPER = registerBlock("waxed_aberrant_cut_copper", ABS_COPPER_BLOCK);
    public static final Block WAXED_ABERRANT_CUT_COPPER_STAIRS = registerCustomBlock("waxed_aberrant_cut_copper_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(WAXED_ABERRANT_CUT_COPPER.defaultBlockState(), settings), ABS_COPPER_BLOCK);
    public static final Block WAXED_ABERRANT_CUT_COPPER_SLAB = registerCustomBlock("waxed_aberrant_cut_copper_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_COPPER_BLOCK), ABS_COPPER_BLOCK);
    public static final Block WAXED_ABERRANT_CHISELED_COPPER = registerBlock("waxed_aberrant_chiseled_copper", ABS_COPPER_BLOCK);
    public static final Block WAXED_ABERRANT_COPPER_BLOCK = registerBlock("waxed_aberrant_copper_block", ABS_COPPER_BLOCK);
    public static final Block WAXED_ABERRANT_COPPER_TRAPDOOR = registerCustomBlock("waxed_aberrant_copper_trapdoor", (BlockBehaviour.Properties settings) -> new TrapDoorBlock(BlockSetType.COPPER, settings), ABS_COPPER_TRAPDOOR);
    public static final Block WAXED_ABERRANT_COPPER_GRATE = registerCustomBlock("waxed_aberrant_copper_grate", (BlockBehaviour.Properties settings) -> new WaterloggedTransparentBlock(ABS_COPPER_GRATE), ABS_COPPER_GRATE);
    public static final Block WAXED_ABERRANT_COPPER_DOOR = registerCustomBlock("waxed_aberrant_copper_door", (BlockBehaviour.Properties settings) -> new DoorBlock(BlockSetType.COPPER, ABS_COPPER_DOOR), ABS_COPPER_DOOR);
    public static final Block WAXED_ABERRANT_COPPER_BULB = registerCustomBlock("waxed_aberrant_copper_bulb", (BlockBehaviour.Properties settings) -> new CopperBulbBlock(ABS_COPPER_BULB), ABS_COPPER_BULB);
    public static final Block WAXED_EXPOSED_ABERRANT_CUT_COPPER = registerBlock("waxed_exposed_aberrant_cut_copper", ABS_COPPER_BLOCK);
    public static final Block WAXED_EXPOSED_ABERRANT_CUT_COPPER_STAIRS = registerCustomBlock("waxed_exposed_aberrant_cut_copper_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(WAXED_EXPOSED_ABERRANT_CUT_COPPER.defaultBlockState(), ABS_COPPER_BLOCK), ABS_COPPER_BLOCK);
    public static final Block WAXED_EXPOSED_ABERRANT_CUT_COPPER_SLAB = registerCustomBlock("waxed_exposed_aberrant_cut_copper_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_COPPER_BLOCK), ABS_COPPER_BLOCK);
    public static final Block WAXED_EXPOSED_ABERRANT_CHISELED_COPPER = registerBlock("waxed_exposed_aberrant_chiseled_copper", ABS_COPPER_BLOCK);
    public static final Block WAXED_EXPOSED_ABERRANT_COPPER = registerBlock("waxed_exposed_aberrant_copper", ABS_COPPER_BLOCK);
    public static final Block WAXED_EXPOSED_ABERRANT_COPPER_TRAPDOOR = registerCustomBlock("waxed_exposed_aberrant_copper_trapdoor", (BlockBehaviour.Properties settings) -> new TrapDoorBlock(BlockSetType.COPPER, ABS_COPPER_TRAPDOOR), ABS_COPPER_TRAPDOOR);
    public static final Block WAXED_EXPOSED_ABERRANT_COPPER_GRATE = registerCustomBlock("waxed_exposed_aberrant_copper_grate", (BlockBehaviour.Properties settings) -> new WaterloggedTransparentBlock(ABS_COPPER_GRATE), ABS_COPPER_GRATE);
    public static final Block WAXED_EXPOSED_ABERRANT_COPPER_DOOR = registerCustomBlock("waxed_exposed_aberrant_copper_door", (BlockBehaviour.Properties settings) -> new DoorBlock(BlockSetType.COPPER,  ABS_COPPER_DOOR), ABS_COPPER_DOOR);
    public static final Block WAXED_EXPOSED_ABERRANT_COPPER_BULB = registerCustomBlock("waxed_exposed_aberrant_copper_bulb", (BlockBehaviour.Properties settings) -> new CopperBulbBlock(ABS_COPPER_BULB), ABS_COPPER_BULB);
    public static final Block WAXED_WEATHERED_ABERRANT_CUT_COPPER = registerBlock("waxed_weathered_aberrant_cut_copper", ABS_COPPER_BLOCK);
    public static final Block WAXED_WEATHERED_ABERRANT_CUT_COPPER_STAIRS = registerCustomBlock("waxed_weathered_aberrant_cut_copper_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(WAXED_WEATHERED_ABERRANT_CUT_COPPER.defaultBlockState(), settings), ABS_COPPER_BLOCK);
    public static final Block WAXED_WEATHERED_ABERRANT_CUT_COPPER_SLAB = registerCustomBlock("waxed_weathered_aberrant_cut_copper_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_COPPER_BLOCK), ABS_COPPER_BLOCK);
    public static final Block WAXED_WEATHERED_ABERRANT_CHISELED_COPPER = registerBlock("waxed_weathered_aberrant_chiseled_copper", ABS_COPPER_BLOCK);
    public static final Block WAXED_WEATHERED_ABERRANT_COPPER = registerBlock("waxed_weathered_aberrant_copper", ABS_COPPER_BLOCK);
    public static final Block WAXED_WEATHERED_ABERRANT_COPPER_TRAPDOOR = registerCustomBlock("waxed_weathered_aberrant_copper_trapdoor", (BlockBehaviour.Properties settings) -> new TrapDoorBlock(BlockSetType.COPPER, ABS_COPPER_TRAPDOOR), ABS_COPPER_TRAPDOOR);
    public static final Block WAXED_WEATHERED_ABERRANT_COPPER_GRATE = registerCustomBlock("waxed_weathered_aberrant_copper_grate", (BlockBehaviour.Properties settings) -> new WaterloggedTransparentBlock(ABS_COPPER_GRATE), ABS_COPPER_GRATE);
    public static final Block WAXED_WEATHERED_ABERRANT_COPPER_DOOR = registerCustomBlock("waxed_weathered_aberrant_copper_door", (BlockBehaviour.Properties settings) -> new DoorBlock(BlockSetType.COPPER, ABS_COPPER_DOOR), ABS_COPPER_DOOR);
    public static final Block WAXED_WEATHERED_ABERRANT_COPPER_BULB = registerCustomBlock("waxed_weathered_aberrant_copper_bulb", (BlockBehaviour.Properties settings) -> new CopperBulbBlock(ABS_COPPER_BULB), ABS_COPPER_BULB);
    public static final Block WAXED_OXIDIZED_ABERRANT_CUT_COPPER = registerBlock("waxed_oxidized_aberrant_cut_copper", ABS_COPPER_BLOCK);
    public static final Block WAXED_OXIDIZED_ABERRANT_CUT_COPPER_STAIRS = registerCustomBlock("waxed_oxidized_aberrant_cut_copper_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(WAXED_OXIDIZED_ABERRANT_CUT_COPPER.defaultBlockState(), ABS_COPPER_BLOCK), ABS_COPPER_BLOCK);
    public static final Block WAXED_OXIDIZED_ABERRANT_CUT_COPPER_SLAB = registerCustomBlock("waxed_oxidized_aberrant_cut_copper_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_COPPER_BLOCK), ABS_COPPER_BLOCK);
    public static final Block WAXED_OXIDIZED_ABERRANT_CHISELED_COPPER = registerBlock("waxed_oxidized_aberrant_chiseled_copper", ABS_COPPER_BLOCK);
    public static final Block WAXED_OXIDIZED_ABERRANT_COPPER = registerBlock("waxed_oxidized_aberrant_copper", ABS_COPPER_BLOCK);
    public static final Block WAXED_OXIDIZED_ABERRANT_COPPER_TRAPDOOR = registerCustomBlock("waxed_oxidized_aberrant_copper_trapdoor", (BlockBehaviour.Properties settings) -> new TrapDoorBlock(BlockSetType.COPPER, ABS_COPPER_TRAPDOOR), ABS_COPPER_TRAPDOOR);
    public static final Block WAXED_OXIDIZED_ABERRANT_COPPER_GRATE = registerCustomBlock("waxed_oxidized_aberrant_copper_grate", (BlockBehaviour.Properties settings) -> new WaterloggedTransparentBlock(ABS_COPPER_GRATE), ABS_COPPER_GRATE);
    public static final Block WAXED_OXIDIZED_ABERRANT_COPPER_DOOR = registerCustomBlock("waxed_oxidized_aberrant_copper_door", (BlockBehaviour.Properties settings) -> new DoorBlock(BlockSetType.COPPER, ABS_COPPER_DOOR), ABS_COPPER_DOOR);
    public static final Block WAXED_OXIDIZED_ABERRANT_COPPER_BULB = registerCustomBlock("waxed_oxidized_aberrant_copper_bulb", (BlockBehaviour.Properties settings) -> new CopperBulbBlock(ABS_COPPER_BULB), ABS_COPPER_BULB);

    // More Resin Blocks //

    public static final Block BRASS_POLISHED_RESIN = registerBlock("brass_polished_resin", ABS_RESIN_BLOCK);
    public static final Block BRASS_POLISHED_RESIN_STAIRS = registerCustomBlock("brass_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BRASS_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BRASS_POLISHED_RESIN_SLAB = registerCustomBlock("brass_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BRASS_POLISHED_RESIN_WALL = registerCustomBlock("brass_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BRASS_RESIN_BRICKS = registerBlock("brass_resin_bricks", ABS_BRICKS);
    public static final Block BRASS_RESIN_BRICKS_STAIRS = registerCustomBlock("brass_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BRASS_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block BRASS_RESIN_BRICKS_SLAB = registerCustomBlock("brass_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BRASS_RESIN_BRICKS_WALL = registerCustomBlock("brass_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BRASS_RESIN_BLOCK = registerBlock("brass_resin_block", ABS_RESIN_BLOCK);
    public static final Block BRASS_RESIN_BLOCK_STAIRS = registerCustomBlock("brass_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BRASS_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BRASS_RESIN_BLOCK_SLAB = registerCustomBlock("brass_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BRASS_RESIN_BLOCK_WALL = registerCustomBlock("brass_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_BRASS_RESIN_BRICKS = registerBlock("chiseled_brass_resin_bricks", ABS_BRICKS);
    public static final Block BRASS_RESIN_CLUMP = registerCustomBlockNotItem("brass_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block DANDELION_POLISHED_RESIN = registerBlock("dandelion_polished_resin", ABS_RESIN_BLOCK);
    public static final Block DANDELION_POLISHED_RESIN_STAIRS = registerCustomBlock("dandelion_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DANDELION_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DANDELION_POLISHED_RESIN_SLAB = registerCustomBlock("dandelion_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DANDELION_POLISHED_RESIN_WALL = registerCustomBlock("dandelion_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DANDELION_RESIN_BRICKS = registerBlock("dandelion_resin_bricks", ABS_BRICKS);
    public static final Block DANDELION_RESIN_BRICKS_STAIRS = registerCustomBlock("dandelion_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DANDELION_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block DANDELION_RESIN_BRICKS_SLAB = registerCustomBlock("dandelion_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block DANDELION_RESIN_BRICKS_WALL = registerCustomBlock("dandelion_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block DANDELION_RESIN_BLOCK = registerBlock("dandelion_resin_block", ABS_RESIN_BLOCK);
    public static final Block DANDELION_RESIN_BLOCK_STAIRS = registerCustomBlock("dandelion_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DANDELION_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DANDELION_RESIN_BLOCK_SLAB = registerCustomBlock("dandelion_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DANDELION_RESIN_BLOCK_WALL = registerCustomBlock("dandelion_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_DANDELION_RESIN_BRICKS = registerBlock("chiseled_dandelion_resin_bricks", ABS_BRICKS);
    public static final Block DANDELION_RESIN_CLUMP = registerCustomBlockNotItem("dandelion_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block BOG_POLISHED_RESIN = registerBlock("bog_polished_resin", ABS_RESIN_BLOCK);
    public static final Block BOG_POLISHED_RESIN_STAIRS = registerCustomBlock("bog_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BOG_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BOG_POLISHED_RESIN_SLAB = registerCustomBlock("bog_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BOG_POLISHED_RESIN_WALL = registerCustomBlock("bog_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BOG_RESIN_BRICKS = registerBlock("bog_resin_bricks", ABS_BRICKS);
    public static final Block BOG_RESIN_BRICKS_STAIRS = registerCustomBlock("bog_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BOG_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block BOG_RESIN_BRICKS_SLAB = registerCustomBlock("bog_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BOG_RESIN_BRICKS_WALL = registerCustomBlock("bog_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BOG_RESIN_BLOCK = registerBlock("bog_resin_block", ABS_RESIN_BLOCK);
    public static final Block BOG_RESIN_BLOCK_STAIRS = registerCustomBlock("bog_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BOG_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BOG_RESIN_BLOCK_SLAB = registerCustomBlock("bog_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BOG_RESIN_BLOCK_WALL = registerCustomBlock("bog_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_BOG_RESIN_BRICKS = registerBlock("chiseled_bog_resin_bricks", ABS_BRICKS);
    public static final Block BOG_RESIN_CLUMP = registerCustomBlockNotItem("bog_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block SCULK_POLISHED_RESIN = registerBlock("sculk_polished_resin", ABS_RESIN_BLOCK);
    public static final Block SCULK_POLISHED_RESIN_STAIRS = registerCustomBlock("sculk_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SCULK_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SCULK_POLISHED_RESIN_SLAB = registerCustomBlock("sculk_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SCULK_POLISHED_RESIN_WALL = registerCustomBlock("sculk_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SCULK_RESIN_BRICKS = registerBlock("sculk_resin_bricks", ABS_BRICKS);
    public static final Block SCULK_RESIN_BRICKS_STAIRS = registerCustomBlock("sculk_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SCULK_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block SCULK_RESIN_BRICKS_SLAB = registerCustomBlock("sculk_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SCULK_RESIN_BRICKS_WALL = registerCustomBlock("sculk_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SCULK_RESIN_BLOCK = registerBlock("sculk_resin_block", ABS_RESIN_BLOCK);
    public static final Block SCULK_RESIN_BLOCK_STAIRS = registerCustomBlock("sculk_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SCULK_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SCULK_RESIN_BLOCK_SLAB = registerCustomBlock("sculk_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SCULK_RESIN_BLOCK_WALL = registerCustomBlock("sculk_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_SCULK_RESIN_BRICKS = registerBlock("chiseled_sculk_resin_bricks", ABS_BRICKS);
    public static final Block SCULK_RESIN_CLUMP = registerCustomBlockNotItem("sculk_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block RETRO_POLISHED_RESIN = registerBlock("retro_polished_resin", ABS_RESIN_BLOCK);
    public static final Block RETRO_POLISHED_RESIN_STAIRS = registerCustomBlock("retro_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.RETRO_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RETRO_POLISHED_RESIN_SLAB = registerCustomBlock("retro_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RETRO_POLISHED_RESIN_WALL = registerCustomBlock("retro_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RETRO_RESIN_BRICKS = registerBlock("retro_resin_bricks", ABS_BRICKS);
    public static final Block RETRO_RESIN_BRICKS_STAIRS = registerCustomBlock("retro_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.RETRO_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block RETRO_RESIN_BRICKS_SLAB = registerCustomBlock("retro_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block RETRO_RESIN_BRICKS_WALL = registerCustomBlock("retro_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block RETRO_RESIN_BLOCK = registerBlock("retro_resin_block", ABS_RESIN_BLOCK);
    public static final Block RETRO_RESIN_BLOCK_STAIRS = registerCustomBlock("retro_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.RETRO_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RETRO_RESIN_BLOCK_SLAB = registerCustomBlock("retro_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RETRO_RESIN_BLOCK_WALL = registerCustomBlock("retro_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_RETRO_RESIN_BRICKS = registerBlock("chiseled_retro_resin_bricks", ABS_BRICKS);
    public static final Block RETRO_RESIN_CLUMP = registerCustomBlockNotItem("retro_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block DUST_POLISHED_RESIN = registerBlock("dust_polished_resin", ABS_RESIN_BLOCK);
    public static final Block DUST_POLISHED_RESIN_STAIRS = registerCustomBlock("dust_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DUST_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DUST_POLISHED_RESIN_SLAB = registerCustomBlock("dust_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DUST_POLISHED_RESIN_WALL = registerCustomBlock("dust_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DUST_RESIN_BRICKS = registerBlock("dust_resin_bricks", ABS_BRICKS);
    public static final Block DUST_RESIN_BRICKS_STAIRS = registerCustomBlock("dust_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DUST_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block DUST_RESIN_BRICKS_SLAB = registerCustomBlock("dust_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block DUST_RESIN_BRICKS_WALL = registerCustomBlock("dust_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block DUST_RESIN_BLOCK = registerBlock("dust_resin_block", ABS_RESIN_BLOCK);
    public static final Block DUST_RESIN_BLOCK_STAIRS = registerCustomBlock("dust_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.DUST_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DUST_RESIN_BLOCK_SLAB = registerCustomBlock("dust_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block DUST_RESIN_BLOCK_WALL = registerCustomBlock("dust_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_DUST_RESIN_BRICKS = registerBlock("chiseled_dust_resin_bricks", ABS_BRICKS);
    public static final Block DUST_RESIN_CLUMP = registerCustomBlockNotItem("dust_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block BLOOD_POLISHED_RESIN = registerBlock("blood_polished_resin", ABS_RESIN_BLOCK);
    public static final Block BLOOD_POLISHED_RESIN_STAIRS = registerCustomBlock("blood_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BLOOD_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BLOOD_POLISHED_RESIN_SLAB = registerCustomBlock("blood_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BLOOD_POLISHED_RESIN_WALL = registerCustomBlock("blood_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BLOOD_RESIN_BRICKS = registerBlock("blood_resin_bricks", ABS_BRICKS);
    public static final Block BLOOD_RESIN_BRICKS_STAIRS = registerCustomBlock("blood_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BLOOD_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block BLOOD_RESIN_BRICKS_SLAB = registerCustomBlock("blood_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BLOOD_RESIN_BRICKS_WALL = registerCustomBlock("blood_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BLOOD_RESIN_BLOCK = registerBlock("blood_resin_block", ABS_RESIN_BLOCK);
    public static final Block BLOOD_RESIN_BLOCK_STAIRS = registerCustomBlock("blood_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BLOOD_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BLOOD_RESIN_BLOCK_SLAB = registerCustomBlock("blood_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BLOOD_RESIN_BLOCK_WALL = registerCustomBlock("blood_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_BLOOD_RESIN_BRICKS = registerBlock("chiseled_blood_resin_bricks", ABS_BRICKS);
    public static final Block BLOOD_RESIN_CLUMP = registerCustomBlockNotItem("blood_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block RUBY_POLISHED_RESIN = registerBlock("ruby_polished_resin", ABS_RESIN_BLOCK);
    public static final Block RUBY_POLISHED_RESIN_STAIRS = registerCustomBlock("ruby_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.RUBY_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RUBY_POLISHED_RESIN_SLAB = registerCustomBlock("ruby_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RUBY_POLISHED_RESIN_WALL = registerCustomBlock("ruby_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RUBY_RESIN_BRICKS = registerBlock("ruby_resin_bricks", ABS_BRICKS);
    public static final Block RUBY_RESIN_BRICKS_STAIRS = registerCustomBlock("ruby_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.RUBY_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block RUBY_RESIN_BRICKS_SLAB = registerCustomBlock("ruby_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block RUBY_RESIN_BRICKS_WALL = registerCustomBlock("ruby_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block RUBY_RESIN_BLOCK = registerBlock("ruby_resin_block", ABS_RESIN_BLOCK);
    public static final Block RUBY_RESIN_BLOCK_STAIRS = registerCustomBlock("ruby_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.RUBY_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RUBY_RESIN_BLOCK_SLAB = registerCustomBlock("ruby_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RUBY_RESIN_BLOCK_WALL = registerCustomBlock("ruby_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_RUBY_RESIN_BRICKS = registerBlock("chiseled_ruby_resin_bricks", ABS_BRICKS);
    public static final Block RUBY_RESIN_CLUMP = registerCustomBlockNotItem("ruby_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block PEARL_POLISHED_RESIN = registerBlock("pearl_polished_resin", ABS_RESIN_BLOCK);
    public static final Block PEARL_POLISHED_RESIN_STAIRS = registerCustomBlock("pearl_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.PEARL_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block PEARL_POLISHED_RESIN_SLAB = registerCustomBlock("pearl_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block PEARL_POLISHED_RESIN_WALL = registerCustomBlock("pearl_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block PEARL_RESIN_BRICKS = registerBlock("pearl_resin_bricks", ABS_BRICKS);
    public static final Block PEARL_RESIN_BRICKS_STAIRS = registerCustomBlock("pearl_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.PEARL_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block PEARL_RESIN_BRICKS_SLAB = registerCustomBlock("pearl_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block PEARL_RESIN_BRICKS_WALL = registerCustomBlock("pearl_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block PEARL_RESIN_BLOCK = registerBlock("pearl_resin_block", ABS_RESIN_BLOCK);
    public static final Block PEARL_RESIN_BLOCK_STAIRS = registerCustomBlock("pearl_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.PEARL_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block PEARL_RESIN_BLOCK_SLAB = registerCustomBlock("pearl_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block PEARL_RESIN_BLOCK_WALL = registerCustomBlock("pearl_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_PEARL_RESIN_BRICKS = registerBlock("chiseled_pearl_resin_bricks", ABS_BRICKS);
    public static final Block PEARL_RESIN_CLUMP = registerCustomBlockNotItem("pearl_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block SNOWY_POLISHED_RESIN = registerBlock("snowy_polished_resin", ABS_RESIN_BLOCK);
    public static final Block SNOWY_POLISHED_RESIN_STAIRS = registerCustomBlock("snowy_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SNOWY_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SNOWY_POLISHED_RESIN_SLAB = registerCustomBlock("snowy_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SNOWY_POLISHED_RESIN_WALL = registerCustomBlock("snowy_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SNOWY_RESIN_BRICKS = registerBlock("snowy_resin_bricks", ABS_BRICKS);
    public static final Block SNOWY_RESIN_BRICKS_STAIRS = registerCustomBlock("snowy_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SNOWY_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block SNOWY_RESIN_BRICKS_SLAB = registerCustomBlock("snowy_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SNOWY_RESIN_BRICKS_WALL = registerCustomBlock("snowy_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SNOWY_RESIN_BLOCK = registerBlock("snowy_resin_block", ABS_RESIN_BLOCK);
    public static final Block SNOWY_RESIN_BLOCK_STAIRS = registerCustomBlock("snowy_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SNOWY_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SNOWY_RESIN_BLOCK_SLAB = registerCustomBlock("snowy_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SNOWY_RESIN_BLOCK_WALL = registerCustomBlock("snowy_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_SNOWY_RESIN_BRICKS = registerBlock("chiseled_snowy_resin_bricks", ABS_BRICKS);
    public static final Block SNOWY_RESIN_CLUMP = registerCustomBlockNotItem("snowy_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block SUBZERO_POLISHED_RESIN = registerBlock("subzero_polished_resin", ABS_RESIN_BLOCK);
    public static final Block SUBZERO_POLISHED_RESIN_STAIRS = registerCustomBlock("subzero_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SUBZERO_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SUBZERO_POLISHED_RESIN_SLAB = registerCustomBlock("subzero_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SUBZERO_POLISHED_RESIN_WALL = registerCustomBlock("subzero_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SUBZERO_RESIN_BRICKS = registerBlock("subzero_resin_bricks", ABS_BRICKS);
    public static final Block SUBZERO_RESIN_BRICKS_STAIRS = registerCustomBlock("subzero_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SUBZERO_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block SUBZERO_RESIN_BRICKS_SLAB = registerCustomBlock("subzero_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SUBZERO_RESIN_BRICKS_WALL = registerCustomBlock("subzero_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SUBZERO_RESIN_BLOCK = registerBlock("subzero_resin_block", ABS_RESIN_BLOCK);
    public static final Block SUBZERO_RESIN_BLOCK_STAIRS = registerCustomBlock("subzero_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SUBZERO_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SUBZERO_RESIN_BLOCK_SLAB = registerCustomBlock("subzero_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SUBZERO_RESIN_BLOCK_WALL = registerCustomBlock("subzero_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_SUBZERO_RESIN_BRICKS = registerBlock("chiseled_subzero_resin_bricks", ABS_BRICKS);
    public static final Block SUBZERO_RESIN_CLUMP = registerCustomBlockNotItem("subzero_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block GEM_POLISHED_RESIN = registerBlock("gem_polished_resin", ABS_RESIN_BLOCK);
    public static final Block GEM_POLISHED_RESIN_STAIRS = registerCustomBlock("gem_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GEM_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GEM_POLISHED_RESIN_SLAB = registerCustomBlock("gem_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GEM_POLISHED_RESIN_WALL = registerCustomBlock("gem_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GEM_RESIN_BRICKS = registerBlock("gem_resin_bricks", ABS_BRICKS);
    public static final Block GEM_RESIN_BRICKS_STAIRS = registerCustomBlock("gem_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GEM_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block GEM_RESIN_BRICKS_SLAB = registerCustomBlock("gem_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block GEM_RESIN_BRICKS_WALL = registerCustomBlock("gem_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block GEM_RESIN_BLOCK = registerBlock("gem_resin_block", ABS_RESIN_BLOCK);
    public static final Block GEM_RESIN_BLOCK_STAIRS = registerCustomBlock("gem_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GEM_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GEM_RESIN_BLOCK_SLAB = registerCustomBlock("gem_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GEM_RESIN_BLOCK_WALL = registerCustomBlock("gem_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_GEM_RESIN_BRICKS = registerBlock("chiseled_gem_resin_bricks", ABS_BRICKS);
    public static final Block GEM_RESIN_CLUMP = registerCustomBlockNotItem("gem_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block ROTTEN_POLISHED_RESIN = registerBlock("rotten_polished_resin", ABS_RESIN_BLOCK);
    public static final Block ROTTEN_POLISHED_RESIN_STAIRS = registerCustomBlock("rotten_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ROTTEN_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ROTTEN_POLISHED_RESIN_SLAB = registerCustomBlock("rotten_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ROTTEN_POLISHED_RESIN_WALL = registerCustomBlock("rotten_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ROTTEN_RESIN_BRICKS = registerBlock("rotten_resin_bricks", ABS_BRICKS);
    public static final Block ROTTEN_RESIN_BRICKS_STAIRS = registerCustomBlock("rotten_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ROTTEN_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block ROTTEN_RESIN_BRICKS_SLAB = registerCustomBlock("rotten_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block ROTTEN_RESIN_BRICKS_WALL = registerCustomBlock("rotten_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block ROTTEN_RESIN_BLOCK = registerBlock("rotten_resin_block", ABS_RESIN_BLOCK);
    public static final Block ROTTEN_RESIN_BLOCK_STAIRS = registerCustomBlock("rotten_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ROTTEN_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ROTTEN_RESIN_BLOCK_SLAB = registerCustomBlock("rotten_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ROTTEN_RESIN_BLOCK_WALL = registerCustomBlock("rotten_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_ROTTEN_RESIN_BRICKS = registerBlock("chiseled_rotten_resin_bricks", ABS_BRICKS);
    public static final Block ROTTEN_RESIN_CLUMP = registerCustomBlockNotItem("rotten_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block GRAPE_POLISHED_RESIN = registerBlock("grape_polished_resin", ABS_RESIN_BLOCK);
    public static final Block GRAPE_POLISHED_RESIN_STAIRS = registerCustomBlock("grape_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GRAPE_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GRAPE_POLISHED_RESIN_SLAB = registerCustomBlock("grape_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GRAPE_POLISHED_RESIN_WALL = registerCustomBlock("grape_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GRAPE_RESIN_BRICKS = registerBlock("grape_resin_bricks", ABS_BRICKS);
    public static final Block GRAPE_RESIN_BRICKS_STAIRS = registerCustomBlock("grape_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GRAPE_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block GRAPE_RESIN_BRICKS_SLAB = registerCustomBlock("grape_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block GRAPE_RESIN_BRICKS_WALL = registerCustomBlock("grape_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block GRAPE_RESIN_BLOCK = registerBlock("grape_resin_block", ABS_RESIN_BLOCK);
    public static final Block GRAPE_RESIN_BLOCK_STAIRS = registerCustomBlock("grape_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GRAPE_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GRAPE_RESIN_BLOCK_SLAB = registerCustomBlock("grape_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GRAPE_RESIN_BLOCK_WALL = registerCustomBlock("grape_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_GRAPE_RESIN_BRICKS = registerBlock("chiseled_grape_resin_bricks", ABS_BRICKS);
    public static final Block GRAPE_RESIN_CLUMP = registerCustomBlockNotItem("grape_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block REDSTONE_POLISHED_RESIN = registerBlock("redstone_polished_resin", ABS_RESIN_BLOCK);
    public static final Block REDSTONE_POLISHED_RESIN_STAIRS = registerCustomBlock("redstone_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.REDSTONE_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block REDSTONE_POLISHED_RESIN_SLAB = registerCustomBlock("redstone_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block REDSTONE_POLISHED_RESIN_WALL = registerCustomBlock("redstone_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block REDSTONE_RESIN_BRICKS = registerBlock("redstone_resin_bricks", ABS_BRICKS);
    public static final Block REDSTONE_RESIN_BRICKS_STAIRS = registerCustomBlock("redstone_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.REDSTONE_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block REDSTONE_RESIN_BRICKS_SLAB = registerCustomBlock("redstone_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block REDSTONE_RESIN_BRICKS_WALL = registerCustomBlock("redstone_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block REDSTONE_RESIN_BLOCK = registerBlock("redstone_resin_block", ABS_RESIN_BLOCK);
    public static final Block REDSTONE_RESIN_BLOCK_STAIRS = registerCustomBlock("redstone_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.REDSTONE_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block REDSTONE_RESIN_BLOCK_SLAB = registerCustomBlock("redstone_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block REDSTONE_RESIN_BLOCK_WALL = registerCustomBlock("redstone_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_REDSTONE_RESIN_BRICKS = registerBlock("chiseled_redstone_resin_bricks", ABS_BRICKS);
    public static final Block REDSTONE_RESIN_CLUMP = registerCustomBlockNotItem("redstone_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block COPPER_POLISHED_RESIN = registerBlock("copper_polished_resin", ABS_RESIN_BLOCK);
    public static final Block COPPER_POLISHED_RESIN_STAIRS = registerCustomBlock("copper_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.COPPER_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block COPPER_POLISHED_RESIN_SLAB = registerCustomBlock("copper_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block COPPER_POLISHED_RESIN_WALL = registerCustomBlock("copper_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block COPPER_RESIN_BRICKS = registerBlock("copper_resin_bricks", ABS_BRICKS);
    public static final Block COPPER_RESIN_BRICKS_STAIRS = registerCustomBlock("copper_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.COPPER_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block COPPER_RESIN_BRICKS_SLAB = registerCustomBlock("copper_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block COPPER_RESIN_BRICKS_WALL = registerCustomBlock("copper_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block COPPER_RESIN_BLOCK = registerBlock("copper_resin_block", ABS_RESIN_BLOCK);
    public static final Block COPPER_RESIN_BLOCK_STAIRS = registerCustomBlock("copper_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.COPPER_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block COPPER_RESIN_BLOCK_SLAB = registerCustomBlock("copper_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block COPPER_RESIN_BLOCK_WALL = registerCustomBlock("copper_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_COPPER_RESIN_BRICKS = registerBlock("chiseled_copper_resin_bricks", ABS_BRICKS);
    public static final Block COPPER_RESIN_CLUMP = registerCustomBlockNotItem("copper_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block SWEETBERRY_POLISHED_RESIN = registerBlock("sweetberry_polished_resin", ABS_RESIN_BLOCK);
    public static final Block SWEETBERRY_POLISHED_RESIN_STAIRS = registerCustomBlock("sweetberry_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SWEETBERRY_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SWEETBERRY_POLISHED_RESIN_SLAB = registerCustomBlock("sweetberry_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SWEETBERRY_POLISHED_RESIN_WALL = registerCustomBlock("sweetberry_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SWEETBERRY_RESIN_BRICKS = registerBlock("sweetberry_resin_bricks", ABS_BRICKS);
    public static final Block SWEETBERRY_RESIN_BRICKS_STAIRS = registerCustomBlock("sweetberry_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SWEETBERRY_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block SWEETBERRY_RESIN_BRICKS_SLAB = registerCustomBlock("sweetberry_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SWEETBERRY_RESIN_BRICKS_WALL = registerCustomBlock("sweetberry_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SWEETBERRY_RESIN_BLOCK = registerBlock("sweetberry_resin_block", ABS_RESIN_BLOCK);
    public static final Block SWEETBERRY_RESIN_BLOCK_STAIRS = registerCustomBlock("sweetberry_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SWEETBERRY_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SWEETBERRY_RESIN_BLOCK_SLAB = registerCustomBlock("sweetberry_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SWEETBERRY_RESIN_BLOCK_WALL = registerCustomBlock("sweetberry_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_SWEETBERRY_RESIN_BRICKS = registerBlock("chiseled_sweetberry_resin_bricks", ABS_BRICKS);
    public static final Block SWEETBERRY_RESIN_CLUMP = registerCustomBlockNotItem("sweetberry_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block KELP_POLISHED_RESIN = registerBlock("kelp_polished_resin", ABS_RESIN_BLOCK);
    public static final Block KELP_POLISHED_RESIN_STAIRS = registerCustomBlock("kelp_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.KELP_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block KELP_POLISHED_RESIN_SLAB = registerCustomBlock("kelp_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block KELP_POLISHED_RESIN_WALL = registerCustomBlock("kelp_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block KELP_RESIN_BRICKS = registerBlock("kelp_resin_bricks", ABS_BRICKS);
    public static final Block KELP_RESIN_BRICKS_STAIRS = registerCustomBlock("kelp_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.KELP_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block KELP_RESIN_BRICKS_SLAB = registerCustomBlock("kelp_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block KELP_RESIN_BRICKS_WALL = registerCustomBlock("kelp_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block KELP_RESIN_BLOCK = registerBlock("kelp_resin_block", ABS_RESIN_BLOCK);
    public static final Block KELP_RESIN_BLOCK_STAIRS = registerCustomBlock("kelp_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.KELP_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block KELP_RESIN_BLOCK_SLAB = registerCustomBlock("kelp_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block KELP_RESIN_BLOCK_WALL = registerCustomBlock("kelp_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_KELP_RESIN_BRICKS = registerBlock("chiseled_kelp_resin_bricks", ABS_BRICKS);
    public static final Block KELP_RESIN_CLUMP = registerCustomBlockNotItem("kelp_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block GLITTER_POLISHED_RESIN = registerBlock("glitter_polished_resin", ABS_RESIN_BLOCK);
    public static final Block GLITTER_POLISHED_RESIN_STAIRS = registerCustomBlock("glitter_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GLITTER_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GLITTER_POLISHED_RESIN_SLAB = registerCustomBlock("glitter_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GLITTER_POLISHED_RESIN_WALL = registerCustomBlock("glitter_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GLITTER_RESIN_BRICKS = registerBlock("glitter_resin_bricks", ABS_BRICKS);
    public static final Block GLITTER_RESIN_BRICKS_STAIRS = registerCustomBlock("glitter_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GLITTER_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block GLITTER_RESIN_BRICKS_SLAB = registerCustomBlock("glitter_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block GLITTER_RESIN_BRICKS_WALL = registerCustomBlock("glitter_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block GLITTER_RESIN_BLOCK = registerBlock("glitter_resin_block", ABS_RESIN_BLOCK);
    public static final Block GLITTER_RESIN_BLOCK_STAIRS = registerCustomBlock("glitter_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.GLITTER_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GLITTER_RESIN_BLOCK_SLAB = registerCustomBlock("glitter_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block GLITTER_RESIN_BLOCK_WALL = registerCustomBlock("glitter_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_GLITTER_RESIN_BRICKS = registerBlock("chiseled_glitter_resin_bricks", ABS_BRICKS);
    public static final Block GLITTER_RESIN_CLUMP = registerCustomBlockNotItem("glitter_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block BLAZE_POLISHED_RESIN = registerBlock("blaze_polished_resin", ABS_RESIN_BLOCK);
    public static final Block BLAZE_POLISHED_RESIN_STAIRS = registerCustomBlock("blaze_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BLAZE_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BLAZE_POLISHED_RESIN_SLAB = registerCustomBlock("blaze_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BLAZE_POLISHED_RESIN_WALL = registerCustomBlock("blaze_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BLAZE_RESIN_BRICKS = registerBlock("blaze_resin_bricks", ABS_BRICKS);
    public static final Block BLAZE_RESIN_BRICKS_STAIRS = registerCustomBlock("blaze_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BLAZE_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block BLAZE_RESIN_BRICKS_SLAB = registerCustomBlock("blaze_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BLAZE_RESIN_BRICKS_WALL = registerCustomBlock("blaze_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block BLAZE_RESIN_BLOCK = registerBlock("blaze_resin_block", ABS_RESIN_BLOCK);
    public static final Block BLAZE_RESIN_BLOCK_STAIRS = registerCustomBlock("blaze_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.BLAZE_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BLAZE_RESIN_BLOCK_SLAB = registerCustomBlock("blaze_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block BLAZE_RESIN_BLOCK_WALL = registerCustomBlock("blaze_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_BLAZE_RESIN_BRICKS = registerBlock("chiseled_blaze_resin_bricks", ABS_BRICKS);
    public static final Block BLAZE_RESIN_CLUMP = registerCustomBlockNotItem("blaze_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block ZAP_POLISHED_RESIN = registerBlock("zap_polished_resin", ABS_RESIN_BLOCK);
    public static final Block ZAP_POLISHED_RESIN_STAIRS = registerCustomBlock("zap_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ZAP_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ZAP_POLISHED_RESIN_SLAB = registerCustomBlock("zap_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ZAP_POLISHED_RESIN_WALL = registerCustomBlock("zap_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ZAP_RESIN_BRICKS = registerBlock("zap_resin_bricks", ABS_BRICKS);
    public static final Block ZAP_RESIN_BRICKS_STAIRS = registerCustomBlock("zap_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ZAP_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block ZAP_RESIN_BRICKS_SLAB = registerCustomBlock("zap_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block ZAP_RESIN_BRICKS_WALL = registerCustomBlock("zap_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block ZAP_RESIN_BLOCK = registerBlock("zap_resin_block", ABS_RESIN_BLOCK);
    public static final Block ZAP_RESIN_BLOCK_STAIRS = registerCustomBlock("zap_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ZAP_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ZAP_RESIN_BLOCK_SLAB = registerCustomBlock("zap_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ZAP_RESIN_BLOCK_WALL = registerCustomBlock("zap_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_ZAP_RESIN_BRICKS = registerBlock("chiseled_zap_resin_bricks", ABS_BRICKS);
    public static final Block ZAP_RESIN_CLUMP = registerCustomBlockNotItem("zap_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block NIGHTWAY_POLISHED_RESIN = registerBlock("nightway_polished_resin", ABS_RESIN_BLOCK);
    public static final Block NIGHTWAY_POLISHED_RESIN_STAIRS = registerCustomBlock("nightway_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.NIGHTWAY_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block NIGHTWAY_POLISHED_RESIN_SLAB = registerCustomBlock("nightway_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block NIGHTWAY_POLISHED_RESIN_WALL = registerCustomBlock("nightway_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block NIGHTWAY_RESIN_BRICKS = registerBlock("nightway_resin_bricks", ABS_BRICKS);
    public static final Block NIGHTWAY_RESIN_BRICKS_STAIRS = registerCustomBlock("nightway_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.NIGHTWAY_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block NIGHTWAY_RESIN_BRICKS_SLAB = registerCustomBlock("nightway_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block NIGHTWAY_RESIN_BRICKS_WALL = registerCustomBlock("nightway_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block NIGHTWAY_RESIN_BLOCK = registerBlock("nightway_resin_block", ABS_RESIN_BLOCK);
    public static final Block NIGHTWAY_RESIN_BLOCK_STAIRS = registerCustomBlock("nightway_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.NIGHTWAY_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block NIGHTWAY_RESIN_BLOCK_SLAB = registerCustomBlock("nightway_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block NIGHTWAY_RESIN_BLOCK_WALL = registerCustomBlock("nightway_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_NIGHTWAY_RESIN_BRICKS = registerBlock("chiseled_nightway_resin_bricks", ABS_BRICKS);
    public static final Block NIGHTWAY_RESIN_CLUMP = registerCustomBlockNotItem("nightway_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block RIPE_POLISHED_RESIN = registerBlock("ripe_polished_resin", ABS_RESIN_BLOCK);
    public static final Block RIPE_POLISHED_RESIN_STAIRS = registerCustomBlock("ripe_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.RIPE_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RIPE_POLISHED_RESIN_SLAB = registerCustomBlock("ripe_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RIPE_POLISHED_RESIN_WALL = registerCustomBlock("ripe_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RIPE_RESIN_BRICKS = registerBlock("ripe_resin_bricks", ABS_BRICKS);
    public static final Block RIPE_RESIN_BRICKS_STAIRS = registerCustomBlock("ripe_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.RIPE_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block RIPE_RESIN_BRICKS_SLAB = registerCustomBlock("ripe_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block RIPE_RESIN_BRICKS_WALL = registerCustomBlock("ripe_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block RIPE_RESIN_BLOCK = registerBlock("ripe_resin_block", ABS_RESIN_BLOCK);
    public static final Block RIPE_RESIN_BLOCK_STAIRS = registerCustomBlock("ripe_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.RIPE_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RIPE_RESIN_BLOCK_SLAB = registerCustomBlock("ripe_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block RIPE_RESIN_BLOCK_WALL = registerCustomBlock("ripe_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_RIPE_RESIN_BRICKS = registerBlock("chiseled_ripe_resin_bricks", ABS_BRICKS);
    public static final Block RIPE_RESIN_CLUMP = registerCustomBlockNotItem("ripe_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block SLUDGE_POLISHED_RESIN = registerBlock("sludge_polished_resin", ABS_RESIN_BLOCK);
    public static final Block SLUDGE_POLISHED_RESIN_STAIRS = registerCustomBlock("sludge_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SLUDGE_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SLUDGE_POLISHED_RESIN_SLAB = registerCustomBlock("sludge_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SLUDGE_POLISHED_RESIN_WALL = registerCustomBlock("sludge_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SLUDGE_RESIN_BRICKS = registerBlock("sludge_resin_bricks", ABS_BRICKS);
    public static final Block SLUDGE_RESIN_BRICKS_STAIRS = registerCustomBlock("sludge_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SLUDGE_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block SLUDGE_RESIN_BRICKS_SLAB = registerCustomBlock("sludge_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SLUDGE_RESIN_BRICKS_WALL = registerCustomBlock("sludge_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block SLUDGE_RESIN_BLOCK = registerBlock("sludge_resin_block", ABS_RESIN_BLOCK);
    public static final Block SLUDGE_RESIN_BLOCK_STAIRS = registerCustomBlock("sludge_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.SLUDGE_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SLUDGE_RESIN_BLOCK_SLAB = registerCustomBlock("sludge_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block SLUDGE_RESIN_BLOCK_WALL = registerCustomBlock("sludge_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_SLUDGE_RESIN_BRICKS = registerBlock("chiseled_sludge_resin_bricks", ABS_BRICKS);
    public static final Block SLUDGE_RESIN_CLUMP = registerCustomBlockNotItem("sludge_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    public static final Block ARMADILLO_POLISHED_RESIN = registerBlock("armadillo_polished_resin", ABS_RESIN_BLOCK);
    public static final Block ARMADILLO_POLISHED_RESIN_STAIRS = registerCustomBlock("armadillo_polished_resin_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ARMADILLO_POLISHED_RESIN.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ARMADILLO_POLISHED_RESIN_SLAB = registerCustomBlock("armadillo_polished_resin_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ARMADILLO_POLISHED_RESIN_WALL = registerCustomBlock("armadillo_polished_resin_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ARMADILLO_RESIN_BRICKS = registerBlock("armadillo_resin_bricks", ABS_BRICKS);
    public static final Block ARMADILLO_RESIN_BRICKS_STAIRS = registerCustomBlock("armadillo_resin_bricks_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ARMADILLO_RESIN_BRICKS.defaultBlockState(), ABS_BRICKS), ABS_BRICKS);
    public static final Block ARMADILLO_RESIN_BRICKS_SLAB = registerCustomBlock("armadillo_resin_bricks_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block ARMADILLO_RESIN_BRICKS_WALL = registerCustomBlock("armadillo_resin_bricks_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_BRICKS), ABS_BRICKS);
    public static final Block ARMADILLO_RESIN_BLOCK = registerBlock("armadillo_resin_block", ABS_RESIN_BLOCK);
    public static final Block ARMADILLO_RESIN_BLOCK_STAIRS = registerCustomBlock("armadillo_resin_block_stairs", (BlockBehaviour.Properties settings) -> new StairBlock(ModBlocks.ARMADILLO_RESIN_BLOCK.defaultBlockState(), ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ARMADILLO_RESIN_BLOCK_SLAB = registerCustomBlock("armadillo_resin_block_slab", (BlockBehaviour.Properties settings) -> new SlabBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block ARMADILLO_RESIN_BLOCK_WALL = registerCustomBlock("armadillo_resin_block_wall", (BlockBehaviour.Properties settings) -> new WallBlock(ABS_RESIN_BLOCK), ABS_RESIN_BLOCK);
    public static final Block CHISELED_ARMADILLO_RESIN_BRICKS = registerBlock("chiseled_armadillo_resin_bricks", ABS_BRICKS);
    public static final Block ARMADILLO_RESIN_CLUMP = registerCustomBlockNotItem("armadillo_resin_clump", MultifaceBlock::new, ABS_CLUMPS);

    private static Block registerBlock(String name, BlockBehaviour.Properties blockSettings) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Bauen.MOD_ID, name));
        Block block = new Block(blockSettings.setId(key));
        registerBlockItem(name, block);
        return Registry.register(BuiltInRegistries.BLOCK, key, block);
    }

    private static Block registerCustomBlock(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties blockSettings) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Bauen.MOD_ID, name));
        Block block = factory.apply(blockSettings.setId(key));
        registerBlockItem(name, block);
        return Registry.register(BuiltInRegistries.BLOCK, key, block);
    }

    private static Block registerCustomBlockNotItem(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties blockSettings) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Bauen.MOD_ID, name));
        Block block = factory.apply(blockSettings.setId(key));
        return Registry.register(BuiltInRegistries.BLOCK, key, block);
    }

    private static void registerBlockItem(String name, Block block) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Bauen.MOD_ID, name));
        BlockItem item = new BlockItem(block, new Item.Properties().setId(key));
        Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    // making copper oxidize and able to be waxed
    private static void registerCopperBlocks() {
        Map<Block, Block> oxidize = Map.ofEntries(
                Map.entry(ModBlocks.ABERRANT_COPPER_BLOCK, ModBlocks.EXPOSED_ABERRANT_COPPER),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_COPPER, ModBlocks.WEATHERED_ABERRANT_COPPER),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_COPPER, ModBlocks.OXIDIZED_ABERRANT_COPPER),
                Map.entry(ModBlocks.ABERRANT_CUT_COPPER, ModBlocks.EXPOSED_ABERRANT_CUT_COPPER),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_CUT_COPPER, ModBlocks.WEATHERED_ABERRANT_CUT_COPPER),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_CUT_COPPER, ModBlocks.OXIDIZED_ABERRANT_CUT_COPPER),
                Map.entry(ModBlocks.ABERRANT_CHISELED_COPPER, ModBlocks.EXPOSED_ABERRANT_CHISELED_COPPER),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_CHISELED_COPPER, ModBlocks.WEATHERED_ABERRANT_CHISELED_COPPER),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_CHISELED_COPPER, ModBlocks.OXIDIZED_ABERRANT_CHISELED_COPPER),
                Map.entry(ModBlocks.ABERRANT_CUT_COPPER_SLAB, ModBlocks.EXPOSED_ABERRANT_CUT_COPPER_SLAB),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_CUT_COPPER_SLAB, ModBlocks.WEATHERED_ABERRANT_CUT_COPPER_SLAB),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_CUT_COPPER_SLAB, ModBlocks.OXIDIZED_ABERRANT_CUT_COPPER_SLAB),
                Map.entry(ModBlocks.ABERRANT_CUT_COPPER_STAIRS, ModBlocks.EXPOSED_ABERRANT_CUT_COPPER_STAIRS),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_CUT_COPPER_STAIRS, ModBlocks.WEATHERED_ABERRANT_CUT_COPPER_STAIRS),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_CUT_COPPER_STAIRS, ModBlocks.OXIDIZED_ABERRANT_CUT_COPPER_STAIRS),
                Map.entry(ModBlocks.ABERRANT_COPPER_DOOR, ModBlocks.EXPOSED_ABERRANT_COPPER_DOOR),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_COPPER_DOOR, ModBlocks.WEATHERED_ABERRANT_COPPER_DOOR),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_COPPER_DOOR, ModBlocks.OXIDIZED_ABERRANT_COPPER_DOOR),
                Map.entry(ModBlocks.ABERRANT_COPPER_TRAPDOOR, ModBlocks.EXPOSED_ABERRANT_COPPER_TRAPDOOR),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_COPPER_TRAPDOOR, ModBlocks.WEATHERED_ABERRANT_COPPER_TRAPDOOR),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_COPPER_TRAPDOOR, ModBlocks.OXIDIZED_ABERRANT_COPPER_TRAPDOOR),
                Map.entry(ModBlocks.ABERRANT_COPPER_GRATE, ModBlocks.EXPOSED_ABERRANT_COPPER_GRATE),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_COPPER_GRATE, ModBlocks.WEATHERED_ABERRANT_COPPER_GRATE),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_COPPER_GRATE, ModBlocks.OXIDIZED_ABERRANT_COPPER_GRATE),
                Map.entry(ModBlocks.ABERRANT_COPPER_BULB, ModBlocks.EXPOSED_ABERRANT_COPPER_BULB),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_COPPER_BULB, ModBlocks.WEATHERED_ABERRANT_COPPER_BULB),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_COPPER_BULB, ModBlocks.OXIDIZED_ABERRANT_COPPER_BULB)
        );

        Map<Block, Block> waxable = Map.ofEntries(
                Map.entry(ModBlocks.ABERRANT_CUT_COPPER, ModBlocks.WAXED_ABERRANT_CUT_COPPER),
                Map.entry(ModBlocks.ABERRANT_CUT_COPPER_STAIRS, ModBlocks.WAXED_ABERRANT_CUT_COPPER_STAIRS),
                Map.entry(ModBlocks.ABERRANT_CUT_COPPER_SLAB, ModBlocks.WAXED_ABERRANT_CUT_COPPER_SLAB),
                Map.entry(ModBlocks.ABERRANT_CHISELED_COPPER, ModBlocks.WAXED_ABERRANT_CHISELED_COPPER),
                Map.entry(ModBlocks.ABERRANT_COPPER_BLOCK, ModBlocks.WAXED_ABERRANT_COPPER_BLOCK),
                Map.entry(ModBlocks.ABERRANT_COPPER_TRAPDOOR, ModBlocks.WAXED_ABERRANT_COPPER_TRAPDOOR),
                Map.entry(ModBlocks.ABERRANT_COPPER_GRATE, ModBlocks.WAXED_ABERRANT_COPPER_GRATE),
                Map.entry(ModBlocks.ABERRANT_COPPER_DOOR, ModBlocks.WAXED_ABERRANT_COPPER_DOOR),
                Map.entry(ModBlocks.ABERRANT_COPPER_BULB, ModBlocks.WAXED_ABERRANT_COPPER_BULB),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_CUT_COPPER, ModBlocks.WAXED_EXPOSED_ABERRANT_CUT_COPPER),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_CUT_COPPER_STAIRS, ModBlocks.WAXED_EXPOSED_ABERRANT_CUT_COPPER_STAIRS),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_CUT_COPPER_SLAB, ModBlocks.WAXED_EXPOSED_ABERRANT_CUT_COPPER_SLAB),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_CHISELED_COPPER, ModBlocks.WAXED_EXPOSED_ABERRANT_CHISELED_COPPER),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_COPPER, ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_COPPER_TRAPDOOR, ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER_TRAPDOOR),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_COPPER_GRATE, ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER_GRATE),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_COPPER_DOOR, ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER_DOOR),
                Map.entry(ModBlocks.EXPOSED_ABERRANT_COPPER_BULB, ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER_BULB),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_CUT_COPPER, ModBlocks.WAXED_WEATHERED_ABERRANT_CUT_COPPER),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_CUT_COPPER_STAIRS, ModBlocks.WAXED_WEATHERED_ABERRANT_CUT_COPPER_STAIRS),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_CUT_COPPER_SLAB, ModBlocks.WAXED_WEATHERED_ABERRANT_CUT_COPPER_SLAB),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_CHISELED_COPPER, ModBlocks.WAXED_WEATHERED_ABERRANT_CHISELED_COPPER),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_COPPER, ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_COPPER_TRAPDOOR, ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER_TRAPDOOR),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_COPPER_GRATE, ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER_GRATE),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_COPPER_DOOR, ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER_DOOR),
                Map.entry(ModBlocks.WEATHERED_ABERRANT_COPPER_BULB, ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER_BULB),
                Map.entry(ModBlocks.OXIDIZED_ABERRANT_CUT_COPPER, ModBlocks.WAXED_OXIDIZED_ABERRANT_CUT_COPPER),
                Map.entry(ModBlocks.OXIDIZED_ABERRANT_CUT_COPPER_STAIRS, ModBlocks.WAXED_OXIDIZED_ABERRANT_CUT_COPPER_STAIRS),
                Map.entry(ModBlocks.OXIDIZED_ABERRANT_CUT_COPPER_SLAB, ModBlocks.WAXED_OXIDIZED_ABERRANT_CUT_COPPER_SLAB),
                Map.entry(ModBlocks.OXIDIZED_ABERRANT_CHISELED_COPPER, ModBlocks.WAXED_OXIDIZED_ABERRANT_CHISELED_COPPER),
                Map.entry(ModBlocks.OXIDIZED_ABERRANT_COPPER, ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER),
                Map.entry(ModBlocks.OXIDIZED_ABERRANT_COPPER_TRAPDOOR, ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER_TRAPDOOR),
                Map.entry(ModBlocks.OXIDIZED_ABERRANT_COPPER_GRATE, ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER_GRATE),
                Map.entry(ModBlocks.OXIDIZED_ABERRANT_COPPER_DOOR, ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER_DOOR),
                Map.entry(ModBlocks.OXIDIZED_ABERRANT_COPPER_BULB, ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER_BULB)
        );

        //? if <26.1 {
        OxidizableBlocksRegistry.registerCopperBlockSet(ModBlocks.ABERRANT_COPPER_CHAINS);
        OxidizableBlocksRegistry.registerCopperBlockSet(ModBlocks.ABERRANT_COPPER_LANTERNS);
        OxidizableBlocksRegistry.registerCopperBlockSet(ModBlocks.ABERRANT_COPPER_BARS);
        waxable.forEach(OxidizableBlocksRegistry::registerWaxableBlockPair);
        oxidize.forEach(OxidizableBlocksRegistry::registerOxidizableBlockPair);
         //? } else {
        /*OxidizableBlocksRegistry.registerWeatheringCopperBlocks(ModBlocks.ABERRANT_COPPER_CHAINS);
        OxidizableBlocksRegistry.registerWeatheringCopperBlocks(ModBlocks.ABERRANT_COPPER_LANTERNS);
        OxidizableBlocksRegistry.registerWeatheringCopperBlocks(ModBlocks.ABERRANT_COPPER_BARS);
        waxable.forEach(OxidizableBlocksRegistry::registerWaxable);
        oxidize.forEach(OxidizableBlocksRegistry::registerNextStage);
        *///? }
    }

    public static void registerModBlocks() {
        Bauen.LOGGER.info(Bauen.MOD_ID + " || Registering ModBlocks");

        registerCopperBlocks();

        //? if <26.1 {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
         //? } else {
        /*CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
        *///? }
            entries.accept(ModBlocks.MOSSY_BRICKS);
            entries.accept(ModBlocks.MOSSY_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_BRICKS);
            entries.accept(ModBlocks.CRACKED_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_BRICKS_WALL);
            entries.accept(ModBlocks.CHISELED_BRICKS);
            entries.accept(ModBlocks.CHISELED_BRICKS_STAIRS);
            entries.accept(ModBlocks.CHISELED_BRICKS_SLAB);
            entries.accept(ModBlocks.CHISELED_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_CHISELED_BRICKS);
            entries.accept(ModBlocks.MOSSY_CHISELED_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_CHISELED_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_CHISELED_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_CHISELED_BRICKS);
            entries.accept(ModBlocks.CRACKED_CHISELED_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_CHISELED_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_CHISELED_BRICKS_WALL);

            entries.accept(ModBlocks.GOLD_CHAIN);
            entries.accept(ModBlocks.GOLD_LANTERN);
            entries.accept(ModBlocks.GOLD_BARS);
            entries.accept(ModBlocks.CUT_GOLD);
            entries.accept(ModBlocks.CUT_GOLD_STAIRS);
            entries.accept(ModBlocks.CUT_GOLD_SLAB);
            entries.accept(ModBlocks.CUT_GOLD_WALL);
            entries.accept(ModBlocks.CHISELED_GOLD);
            entries.accept(ModBlocks.GOLD_GRATE);
            entries.accept(ModBlocks.GOLD_TRAPDOOR);
            entries.accept(ModBlocks.GOLD_DOOR);
            entries.accept(ModBlocks.GOLD_COINS);
            entries.accept(ModBlocks.GOLD_HOARD);
            entries.accept(ModBlocks.GOLD_HOARD_BLOCK);

            entries.accept(ModBlocks.MIXED_COBBLESTONE);
            entries.accept(ModBlocks.MIXED_COBBLESTONE_STAIRS);
            entries.accept(ModBlocks.MIXED_COBBLESTONE_SLAB);
            entries.accept(ModBlocks.MIXED_COBBLESTONE_WALL);

            entries.accept(ModBlocks.INDUSTRIAL_IRON_BLOCK);
            entries.accept(ModBlocks.INDUSTRIAL_IRON_STAIRS);
            entries.accept(ModBlocks.INDUSTRIAL_IRON_SLAB);
            entries.accept(ModBlocks.INDUSTRIAL_IRON_WALL);
            entries.accept(ModBlocks.CUT_INDUSTRIAL_IRON);
            entries.accept(ModBlocks.CUT_INDUSTRIAL_IRON_STAIRS);
            entries.accept(ModBlocks.CUT_INDUSTRIAL_IRON_SLAB);
            entries.accept(ModBlocks.CUT_INDUSTRIAL_IRON_WALL);
            entries.accept(ModBlocks.CARVED_INDUSTRIAL_IRON);
            entries.accept(ModBlocks.INDUSTRIAL_IRON_GRATE);
            entries.accept(ModBlocks.INDUSTRIAL_IRON_TRAPDOOR);
            entries.accept(ModBlocks.INDUSTRIAL_IRON_DOOR);

            entries.accept(ModBlocks.ICE_STAIRS);
            entries.accept(ModBlocks.ICE_SLAB);
            entries.accept(ModBlocks.ICE_WALL);
            entries.accept(ModBlocks.PACKED_ICE_STAIRS);
            entries.accept(ModBlocks.PACKED_ICE_SLAB);
            entries.accept(ModBlocks.PACKED_ICE_WALL);
            entries.accept(ModBlocks.MUD_STAIRS);
            entries.accept(ModBlocks.MUD_SLAB);
            entries.accept(ModBlocks.MUD_WALL);
            entries.accept(ModBlocks.MOSSY_PACKED_MUD);
            entries.accept(ModBlocks.MOSSY_PACKED_MUD_STAIRS);
            entries.accept(ModBlocks.MOSSY_PACKED_MUD_SLAB);
            entries.accept(ModBlocks.MOSSY_PACKED_MUD_WALL);
            entries.accept(ModBlocks.MOSSY_MUD_BRICKS);
            entries.accept(ModBlocks.MOSSY_MUD_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_MUD_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_MUD_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_TUFF_BRICKS);
            entries.accept(ModBlocks.MOSSY_TUFF_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_TUFF_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_TUFF_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_TUFF_BRICKS);
            entries.accept(ModBlocks.CRACKED_TUFF_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_TUFF_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_TUFF_BRICKS_WALL);
            entries.accept(ModBlocks.SCULKED_DEEPSLATE_BRICKS);
            entries.accept(ModBlocks.SCULKED_DEEPSLATE_BRICKS_STAIRS);
            entries.accept(ModBlocks.SCULKED_DEEPSLATE_BRICKS_SLAB);
            entries.accept(ModBlocks.SCULKED_DEEPSLATE_BRICKS_WALL);

            entries.accept(ModBlocks.MIDNIGHT_BRICKS);
            entries.accept(ModBlocks.MIDNIGHT_BRICKS_STAIRS);
            entries.accept(ModBlocks.MIDNIGHT_BRICKS_SLAB);
            entries.accept(ModBlocks.MIDNIGHT_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_MIDNIGHT_BRICKS);
            entries.accept(ModBlocks.MOSSY_MIDNIGHT_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_MIDNIGHT_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_MIDNIGHT_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_MIDNIGHT_BRICKS);
            entries.accept(ModBlocks.CRACKED_MIDNIGHT_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_MIDNIGHT_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_MIDNIGHT_BRICKS_WALL);
            entries.accept(ModBlocks.CHISELED_MIDNIGHT_BRICKS);
            entries.accept(ModBlocks.CHISELED_MIDNIGHT_BRICKS_STAIRS);
            entries.accept(ModBlocks.CHISELED_MIDNIGHT_BRICKS_SLAB);
            entries.accept(ModBlocks.CHISELED_MIDNIGHT_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_CHISELED_MIDNIGHT_BRICKS);
            entries.accept(ModBlocks.MOSSY_CHISELED_MIDNIGHT_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_CHISELED_MIDNIGHT_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_CHISELED_MIDNIGHT_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_CHISELED_MIDNIGHT_BRICKS);
            entries.accept(ModBlocks.CRACKED_CHISELED_MIDNIGHT_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_CHISELED_MIDNIGHT_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_CHISELED_MIDNIGHT_BRICKS_WALL);

            entries.accept(ModBlocks.KAOLIN_CLAY);

            entries.accept(ModBlocks.TREATED_BRICKS);
            entries.accept(ModBlocks.TREATED_BRICKS_STAIRS);
            entries.accept(ModBlocks.TREATED_BRICKS_SLAB);
            entries.accept(ModBlocks.TREATED_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_TREATED_BRICKS);
            entries.accept(ModBlocks.MOSSY_TREATED_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_TREATED_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_TREATED_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_TREATED_BRICKS);
            entries.accept(ModBlocks.CRACKED_TREATED_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_TREATED_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_TREATED_BRICKS_WALL);
            entries.accept(ModBlocks.CHISELED_TREATED_BRICKS);
            entries.accept(ModBlocks.CHISELED_TREATED_BRICKS_STAIRS);
            entries.accept(ModBlocks.CHISELED_TREATED_BRICKS_SLAB);
            entries.accept(ModBlocks.CHISELED_TREATED_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_CHISELED_TREATED_BRICKS);
            entries.accept(ModBlocks.MOSSY_CHISELED_TREATED_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_CHISELED_TREATED_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_CHISELED_TREATED_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_CHISELED_TREATED_BRICKS);
            entries.accept(ModBlocks.CRACKED_CHISELED_TREATED_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_CHISELED_TREATED_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_CHISELED_TREATED_BRICKS_WALL);
            entries.accept(ModBlocks.MIXED_BRICKS);
            entries.accept(ModBlocks.MIXED_BRICKS_STAIRS);
            entries.accept(ModBlocks.MIXED_BRICKS_SLAB);
            entries.accept(ModBlocks.MIXED_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_MIXED_BRICKS);
            entries.accept(ModBlocks.MOSSY_MIXED_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_MIXED_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_MIXED_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_MIXED_BRICKS);
            entries.accept(ModBlocks.CRACKED_MIXED_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_MIXED_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_MIXED_BRICKS_WALL);

            entries.accept(ModBlocks.POLISHED_CALCITE);
            entries.accept(ModBlocks.POLISHED_CALCITE_STAIRS);
            entries.accept(ModBlocks.POLISHED_CALCITE_SLAB);
            entries.accept(ModBlocks.POLISHED_CALCITE_WALL);
            entries.accept(ModBlocks.CALCITE_BRICKS);
            entries.accept(ModBlocks.CALCITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.CALCITE_BRICKS_SLAB);
            entries.accept(ModBlocks.CALCITE_BRICKS_WALL);
            entries.accept(ModBlocks.POLISHED_CALCITE_BRICKS);
            entries.accept(ModBlocks.POLISHED_CALCITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.POLISHED_CALCITE_BRICKS_SLAB);
            entries.accept(ModBlocks.POLISHED_CALCITE_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_CALCITE_BRICKS);
            entries.accept(ModBlocks.MOSSY_CALCITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_CALCITE_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_CALCITE_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_CALCITE_BRICKS);
            entries.accept(ModBlocks.CRACKED_CALCITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_CALCITE_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_CALCITE_BRICKS_WALL);

            entries.accept(ModBlocks.ANDESITE_BRICKS);
            entries.accept(ModBlocks.ANDESITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.ANDESITE_BRICKS_SLAB);
            entries.accept(ModBlocks.ANDESITE_BRICKS_WALL);
            entries.accept(ModBlocks.POLISHED_ANDESITE_BRICKS);
            entries.accept(ModBlocks.POLISHED_ANDESITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.POLISHED_ANDESITE_BRICKS_SLAB);
            entries.accept(ModBlocks.POLISHED_ANDESITE_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_ANDESITE_BRICKS);
            entries.accept(ModBlocks.MOSSY_ANDESITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_ANDESITE_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_ANDESITE_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_ANDESITE_BRICKS);
            entries.accept(ModBlocks.CRACKED_ANDESITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_ANDESITE_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_ANDESITE_BRICKS_WALL);

            entries.accept(ModBlocks.DIORITE_BRICKS);
            entries.accept(ModBlocks.DIORITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.DIORITE_BRICKS_SLAB);
            entries.accept(ModBlocks.DIORITE_BRICKS_WALL);
            entries.accept(ModBlocks.POLISHED_DIORITE_BRICKS);
            entries.accept(ModBlocks.POLISHED_DIORITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.POLISHED_DIORITE_BRICKS_SLAB);
            entries.accept(ModBlocks.POLISHED_DIORITE_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_DIORITE_BRICKS);
            entries.accept(ModBlocks.MOSSY_DIORITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_DIORITE_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_DIORITE_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_DIORITE_BRICKS);
            entries.accept(ModBlocks.CRACKED_DIORITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_DIORITE_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_DIORITE_BRICKS_WALL);

            entries.accept(ModBlocks.POLISHED_DRIPSTONE);
            entries.accept(ModBlocks.POLISHED_DRIPSTONE_STAIRS);
            entries.accept(ModBlocks.POLISHED_DRIPSTONE_SLAB);
            entries.accept(ModBlocks.POLISHED_DRIPSTONE_WALL);
            entries.accept(ModBlocks.DRIPSTONE_BRICKS);
            entries.accept(ModBlocks.DRIPSTONE_BRICKS_STAIRS);
            entries.accept(ModBlocks.DRIPSTONE_BRICKS_SLAB);
            entries.accept(ModBlocks.DRIPSTONE_BRICKS_WALL);
            entries.accept(ModBlocks.POLISHED_DRIPSTONE_BRICKS);
            entries.accept(ModBlocks.POLISHED_DRIPSTONE_BRICKS_STAIRS);
            entries.accept(ModBlocks.POLISHED_DRIPSTONE_BRICKS_SLAB);
            entries.accept(ModBlocks.POLISHED_DRIPSTONE_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_DRIPSTONE_BRICKS);
            entries.accept(ModBlocks.MOSSY_DRIPSTONE_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_DRIPSTONE_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_DRIPSTONE_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_DRIPSTONE_BRICKS);
            entries.accept(ModBlocks.CRACKED_DRIPSTONE_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_DRIPSTONE_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_DRIPSTONE_BRICKS_WALL);

            entries.accept(ModBlocks.GRANITE_BRICKS);
            entries.accept(ModBlocks.GRANITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.GRANITE_BRICKS_SLAB);
            entries.accept(ModBlocks.GRANITE_BRICKS_WALL);
            entries.accept(ModBlocks.POLISHED_GRANITE_BRICKS);
            entries.accept(ModBlocks.POLISHED_GRANITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.POLISHED_GRANITE_BRICKS_SLAB);
            entries.accept(ModBlocks.POLISHED_GRANITE_BRICKS_WALL);
            entries.accept(ModBlocks.MOSSY_GRANITE_BRICKS);
            entries.accept(ModBlocks.MOSSY_GRANITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.MOSSY_GRANITE_BRICKS_SLAB);
            entries.accept(ModBlocks.MOSSY_GRANITE_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_GRANITE_BRICKS);
            entries.accept(ModBlocks.CRACKED_GRANITE_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_GRANITE_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_GRANITE_BRICKS_WALL);

            entries.accept(ModBlocks.OCEANSLATE);
            entries.accept(ModBlocks.OCEANSLATE_STAIRS);
            entries.accept(ModBlocks.OCEANSLATE_SLAB);
            entries.accept(ModBlocks.OCEANSLATE_WALL);
            entries.accept(ModBlocks.OCEANSLATE_BRICKS);
            entries.accept(ModBlocks.OCEANSLATE_BRICKS_STAIRS);
            entries.accept(ModBlocks.OCEANSLATE_BRICKS_SLAB);
            entries.accept(ModBlocks.OCEANSLATE_BRICKS_WALL);
            entries.accept(ModBlocks.OCEANSLATE_TILES);
            entries.accept(ModBlocks.OCEANSLATE_TILES_STAIRS);
            entries.accept(ModBlocks.OCEANSLATE_TILES_SLAB);
            entries.accept(ModBlocks.OCEANSLATE_TILES_WALL);
            entries.accept(ModBlocks.POLISHED_OCEANSLATE);
            entries.accept(ModBlocks.POLISHED_OCEANSLATE_STAIRS);
            entries.accept(ModBlocks.POLISHED_OCEANSLATE_SLAB);
            entries.accept(ModBlocks.POLISHED_OCEANSLATE_WALL);
            entries.accept(ModBlocks.CRACKED_OCEANSLATE_BRICKS);
            entries.accept(ModBlocks.CRACKED_OCEANSLATE_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_OCEANSLATE_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_OCEANSLATE_BRICKS_WALL);
            entries.accept(ModBlocks.KELPY_OCEANSLATE_BRICKS);
            entries.accept(ModBlocks.KELPY_OCEANSLATE_BRICKS_STAIRS);
            entries.accept(ModBlocks.KELPY_OCEANSLATE_BRICKS_SLAB);
            entries.accept(ModBlocks.KELPY_OCEANSLATE_BRICKS_WALL);

            entries.accept(ModBlocks.RED_SEAT);
            entries.accept(ModBlocks.ORANGE_SEAT);
            entries.accept(ModBlocks.YELLOW_SEAT);
            entries.accept(ModBlocks.LIME_SEAT);
            entries.accept(ModBlocks.GREEN_SEAT);
            entries.accept(ModBlocks.CYAN_SEAT);
            entries.accept(ModBlocks.LIGHT_BLUE_SEAT);
            entries.accept(ModBlocks.BLUE_SEAT);
            entries.accept(ModBlocks.PINK_SEAT);
            entries.accept(ModBlocks.MAGENTA_SEAT);
            entries.accept(ModBlocks.PURPLE_SEAT);
            entries.accept(ModBlocks.BROWN_SEAT);
            entries.accept(ModBlocks.LIGHT_GRAY_SEAT);
            entries.accept(ModBlocks.GRAY_SEAT);
            entries.accept(ModBlocks.BLACK_SEAT);
            entries.accept(ModBlocks.WHITE_SEAT);

            entries.accept(ModBlocks.ABERRANT);
            entries.accept(ModBlocks.ABERRANT_SEA_LANTERN);
            entries.accept(ModBlocks.ABERRANT_DARK_PRISMARINE);
            entries.accept(ModBlocks.ABERRANT_DARK_PRISMARINE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_DARK_PRISMARINE_SLAB);
            entries.accept(ModBlocks.ABERRANT_DARK_PRISMARINE_WALL);
            entries.accept(ModBlocks.ABERRANT_PRISMARINE);
            entries.accept(ModBlocks.ABERRANT_PRISMARINE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_PRISMARINE_SLAB);
            entries.accept(ModBlocks.ABERRANT_PRISMARINE_WALL);
            entries.accept(ModBlocks.ABERRANT_PRISMARINE_BRICKS);
            entries.accept(ModBlocks.ABERRANT_PRISMARINE_BRICKS_STAIRS);
            entries.accept(ModBlocks.ABERRANT_PRISMARINE_BRICKS_SLAB);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE_SLAB);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE_WALL);
            entries.accept(ModBlocks.ABERRANT_POLISHED_OCEANSLATE);
            entries.accept(ModBlocks.ABERRANT_POLISHED_OCEANSLATE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_POLISHED_OCEANSLATE_SLAB);
            entries.accept(ModBlocks.ABERRANT_POLISHED_OCEANSLATE_WALL);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE_TILES);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE_TILES_STAIRS);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE_TILES_SLAB);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE_TILES_WALL);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE_BRICKS);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE_BRICKS_STAIRS);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE_BRICKS_SLAB);
            entries.accept(ModBlocks.ABERRANT_OCEANSLATE_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_ABERRANT_OCEANSLATE_BRICKS);
            entries.accept(ModBlocks.CRACKED_ABERRANT_OCEANSLATE_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_ABERRANT_OCEANSLATE_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_ABERRANT_OCEANSLATE_BRICKS_WALL);
            entries.accept(ModBlocks.KELPY_ABERRANT_OCEANSLATE_BRICKS);
            entries.accept(ModBlocks.KELPY_ABERRANT_OCEANSLATE_BRICKS_STAIRS);
            entries.accept(ModBlocks.KELPY_ABERRANT_OCEANSLATE_BRICKS_SLAB);
            entries.accept(ModBlocks.KELPY_ABERRANT_OCEANSLATE_BRICKS_WALL);

            entries.accept(ModBlocks.SOUL_SANDSTONE);
            entries.accept(ModBlocks.SOUL_SANDSTONE_STAIRS);
            entries.accept(ModBlocks.SOUL_SANDSTONE_SLAB);
            entries.accept(ModBlocks.SOUL_SANDSTONE_WALL);
            entries.accept(ModBlocks.CUT_SOUL_SANDSTONE);
            entries.accept(ModBlocks.CHISELED_SOUL_SANDSTONE);
            entries.accept(ModBlocks.SMOOTH_SOUL_SANDSTONE);
            entries.accept(ModBlocks.SMOOTH_SOUL_SANDSTONE_STAIRS);
            entries.accept(ModBlocks.SMOOTH_SOUL_SANDSTONE_SLAB);
            entries.accept(ModBlocks.SMOOTH_SOUL_SANDSTONE_WALL);

            entries.accept(ModBlocks.ABERRANT_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_RED_WOOL);
            entries.accept(ModBlocks.ABERRANT_RED_SEAT);
            entries.accept(ModBlocks.ABERRANT_RED_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_RED_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_RED_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_RED_GLAZED_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_RED_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_RED_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_RED_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_RED_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_RED_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_RED_CONCRETE_SLAB);

            entries.accept(ModBlocks.ABERRANT_ORANGE_WOOL);
            entries.accept(ModBlocks.ABERRANT_ORANGE_SEAT);
            entries.accept(ModBlocks.ABERRANT_ORANGE_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_ORANGE_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_ORANGE_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_ORANGE_GLAZED_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_ORANGE_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_ORANGE_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_ORANGE_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_ORANGE_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_ORANGE_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_ORANGE_TERRACOTTA_SLAB);

            entries.accept(ModBlocks.ABERRANT_YELLOW_WOOL);
            entries.accept(ModBlocks.ABERRANT_YELLOW_SEAT);
            entries.accept(ModBlocks.ABERRANT_YELLOW_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_YELLOW_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_YELLOW_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_YELLOW_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_LIME_WOOL);
            entries.accept(ModBlocks.ABERRANT_LIME_SEAT);
            entries.accept(ModBlocks.ABERRANT_LIME_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_LIME_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_LIME_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_LIME_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_GREEN_WOOL);
            entries.accept(ModBlocks.ABERRANT_GREEN_SEAT);
            entries.accept(ModBlocks.ABERRANT_GREEN_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_GREEN_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_GREEN_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_GREEN_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_CYAN_WOOL);
            entries.accept(ModBlocks.ABERRANT_CYAN_SEAT);
            entries.accept(ModBlocks.ABERRANT_CYAN_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_CYAN_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_CYAN_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_CYAN_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_WOOL);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_SEAT);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_BLUE_WOOL);
            entries.accept(ModBlocks.ABERRANT_BLUE_SEAT);
            entries.accept(ModBlocks.ABERRANT_BLUE_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_BLUE_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_BLUE_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_BLUE_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_PINK_WOOL);
            entries.accept(ModBlocks.ABERRANT_PINK_SEAT);
            entries.accept(ModBlocks.ABERRANT_PINK_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_PINK_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_PINK_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_PINK_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_MAGENTA_WOOL);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_SEAT);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_PURPLE_WOOL);
            entries.accept(ModBlocks.ABERRANT_PURPLE_SEAT);
            entries.accept(ModBlocks.ABERRANT_PURPLE_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_PURPLE_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_PURPLE_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_PURPLE_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_BROWN_WOOL);
            entries.accept(ModBlocks.ABERRANT_BROWN_SEAT);
            entries.accept(ModBlocks.ABERRANT_BROWN_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_BROWN_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_BROWN_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_BROWN_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_BLACK_WOOL);
            entries.accept(ModBlocks.ABERRANT_BLACK_SEAT);
            entries.accept(ModBlocks.ABERRANT_BLACK_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_BLACK_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_BLACK_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_BLACK_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_GRAY_WOOL);
            entries.accept(ModBlocks.ABERRANT_GRAY_SEAT);
            entries.accept(ModBlocks.ABERRANT_GRAY_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_GRAY_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_GRAY_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_GRAY_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_WOOL);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_SEAT);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_WHITE_WOOL);
            entries.accept(ModBlocks.ABERRANT_WHITE_SEAT);
            entries.accept(ModBlocks.ABERRANT_WHITE_CONCRETE);
            entries.accept(ModBlocks.ABERRANT_WHITE_CONCRETE_POWER);
            entries.accept(ModBlocks.ABERRANT_WHITE_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_WHITE_GLAZED_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_YELLOW_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_YELLOW_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_YELLOW_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_YELLOW_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_YELLOW_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_YELLOW_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_LIME_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_LIME_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_LIME_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_LIME_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_LIME_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_LIME_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_GREEN_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_GREEN_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_GREEN_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_GREEN_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_GREEN_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_GREEN_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_CYAN_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_CYAN_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_CYAN_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_CYAN_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_CYAN_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_CYAN_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_BLUE_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_BLUE_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_BLUE_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_BLUE_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_BLUE_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_BLUE_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_PINK_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_PINK_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_PINK_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_PINK_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_PINK_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_PINK_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_PURPLE_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_PURPLE_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_PURPLE_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_PURPLE_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_PURPLE_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_PURPLE_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_BROWN_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_BROWN_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_BROWN_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_BROWN_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_BROWN_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_BROWN_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_BLACK_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_BLACK_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_BLACK_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_BLACK_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_BLACK_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_BLACK_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_GRAY_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_GRAY_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_GRAY_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_GRAY_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_GRAY_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_GRAY_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_TERRACOTTA_SLAB);
            entries.accept(ModBlocks.ABERRANT_WHITE_WOOL_STAIRS);
            entries.accept(ModBlocks.ABERRANT_WHITE_WOOL_SLAB);
            entries.accept(ModBlocks.ABERRANT_WHITE_CONCRETE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_WHITE_CONCRETE_SLAB);
            entries.accept(ModBlocks.ABERRANT_WHITE_TERRACOTTA_STAIRS);
            entries.accept(ModBlocks.ABERRANT_WHITE_TERRACOTTA_SLAB);

            entries.accept(ModBlocks.ABERRANT_RED_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_RED_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_ORANGE_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_ORANGE_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_YELLOW_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_YELLOW_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_LIME_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_LIME_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_GREEN_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_GREEN_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_CYAN_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_CYAN_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_BLUE_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_BLUE_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_PINK_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_PINK_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_PURPLE_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_PURPLE_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_BROWN_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_BROWN_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_BLACK_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_BLACK_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_GRAY_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_GRAY_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_TERRACOTTA);
            entries.accept(ModBlocks.ABERRANT_WHITE_CONCRETE_WALL);
            entries.accept(ModBlocks.ABERRANT_WHITE_TERRACOTTA);

            entries.accept(ModBlocks.ABERRANT_RED_CARPET);
            entries.accept(ModBlocks.ABERRANT_ORANGE_CARPET);
            entries.accept(ModBlocks.ABERRANT_YELLOW_CARPET);
            entries.accept(ModBlocks.ABERRANT_LIME_CARPET);
            entries.accept(ModBlocks.ABERRANT_GREEN_CARPET);
            entries.accept(ModBlocks.ABERRANT_CYAN_CARPET);
            entries.accept(ModBlocks.ABERRANT_LIGHT_BLUE_CARPET);
            entries.accept(ModBlocks.ABERRANT_BLUE_CARPET);
            entries.accept(ModBlocks.ABERRANT_PINK_CARPET);
            entries.accept(ModBlocks.ABERRANT_MAGENTA_CARPET);
            entries.accept(ModBlocks.ABERRANT_PURPLE_CARPET);
            entries.accept(ModBlocks.ABERRANT_BROWN_CARPET);
            entries.accept(ModBlocks.ABERRANT_BLACK_CARPET);
            entries.accept(ModBlocks.ABERRANT_GRAY_CARPET);
            entries.accept(ModBlocks.ABERRANT_LIGHT_GRAY_CARPET);
            entries.accept(ModBlocks.ABERRANT_WHITE_CARPET);

            entries.accept(ModBlocks.BEETROOT_RESIN_BRICKS);
            entries.accept(ModBlocks.BEETROOT_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.BEETROOT_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.BEETROOT_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.BEETROOT_RESIN_BLOCK);
            entries.accept(ModBlocks.BEETROOT_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.BEETROOT_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.BEETROOT_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_BEETROOT_RESIN_BRICKS);

            entries.accept(ModBlocks.CHORUS_RESIN_BRICKS);
            entries.accept(ModBlocks.CHORUS_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.CHORUS_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.CHORUS_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.CHORUS_RESIN_BLOCK);
            entries.accept(ModBlocks.CHORUS_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.CHORUS_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.CHORUS_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_CHORUS_RESIN_BRICKS);

            entries.accept(ModBlocks.LEMON_RESIN_BRICKS);
            entries.accept(ModBlocks.LEMON_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.LEMON_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.LEMON_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.LEMON_RESIN_BLOCK);
            entries.accept(ModBlocks.LEMON_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.LEMON_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.LEMON_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_LEMON_RESIN_BRICKS);

            entries.accept(ModBlocks.GLACIER_RESIN_BRICKS);
            entries.accept(ModBlocks.GLACIER_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.GLACIER_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.GLACIER_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.GLACIER_RESIN_BLOCK);
            entries.accept(ModBlocks.GLACIER_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.GLACIER_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.GLACIER_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_GLACIER_RESIN_BRICKS);

            entries.accept(ModBlocks.CARAMEL_RESIN_BRICKS);
            entries.accept(ModBlocks.CARAMEL_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.CARAMEL_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.CARAMEL_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.CARAMEL_RESIN_BLOCK);
            entries.accept(ModBlocks.CARAMEL_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.CARAMEL_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.CARAMEL_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_CARAMEL_RESIN_BRICKS);

            entries.accept(ModBlocks.TOXIC_RESIN_BRICKS);
            entries.accept(ModBlocks.TOXIC_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.TOXIC_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.TOXIC_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.TOXIC_RESIN_BLOCK);
            entries.accept(ModBlocks.TOXIC_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.TOXIC_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.TOXIC_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_TOXIC_RESIN_BRICKS);

            entries.accept(ModBlocks.JADE_RESIN_BRICKS);
            entries.accept(ModBlocks.JADE_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.JADE_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.JADE_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.JADE_RESIN_BLOCK);
            entries.accept(ModBlocks.JADE_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.JADE_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.JADE_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_JADE_RESIN_BRICKS);

            entries.accept(ModBlocks.BUBBLE_RESIN_BRICKS);
            entries.accept(ModBlocks.BUBBLE_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.BUBBLE_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.BUBBLE_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.BUBBLE_RESIN_BLOCK);
            entries.accept(ModBlocks.BUBBLE_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.BUBBLE_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.BUBBLE_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_BUBBLE_RESIN_BRICKS);

            entries.accept(ModBlocks.OCEAN_RESIN_BRICKS);
            entries.accept(ModBlocks.OCEAN_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.OCEAN_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.OCEAN_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.OCEAN_RESIN_BLOCK);
            entries.accept(ModBlocks.OCEAN_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.OCEAN_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.OCEAN_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_OCEAN_RESIN_BRICKS);

            entries.accept(ModBlocks.EMERALD_RESIN_BRICKS);
            entries.accept(ModBlocks.EMERALD_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.EMERALD_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.EMERALD_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.EMERALD_RESIN_BLOCK);
            entries.accept(ModBlocks.EMERALD_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.EMERALD_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.EMERALD_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_EMERALD_RESIN_BRICKS);

            entries.accept(ModBlocks.DUSK_RESIN_BRICKS);
            entries.accept(ModBlocks.DUSK_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.DUSK_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.DUSK_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.DUSK_RESIN_BLOCK);
            entries.accept(ModBlocks.DUSK_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.DUSK_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.DUSK_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_DUSK_RESIN_BRICKS);

            entries.accept(ModBlocks.DAYBREAK_RESIN_BRICKS);
            entries.accept(ModBlocks.DAYBREAK_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.DAYBREAK_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.DAYBREAK_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.DAYBREAK_RESIN_BLOCK);
            entries.accept(ModBlocks.DAYBREAK_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.DAYBREAK_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.DAYBREAK_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_DAYBREAK_RESIN_BRICKS);

            entries.accept(ModBlocks.SILT_RESIN_BRICKS);
            entries.accept(ModBlocks.SILT_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.SILT_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.SILT_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.SILT_RESIN_BLOCK);
            entries.accept(ModBlocks.SILT_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.SILT_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.SILT_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_SILT_RESIN_BRICKS);

            entries.accept(ModBlocks.GRAPHITE_RESIN_BRICKS);
            entries.accept(ModBlocks.GRAPHITE_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.GRAPHITE_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.GRAPHITE_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.GRAPHITE_RESIN_BLOCK);
            entries.accept(ModBlocks.GRAPHITE_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.GRAPHITE_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.GRAPHITE_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_GRAPHITE_RESIN_BRICKS);

            entries.accept(ModBlocks.OBSIDIAN_RESIN_BRICKS);
            entries.accept(ModBlocks.OBSIDIAN_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.OBSIDIAN_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.OBSIDIAN_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.OBSIDIAN_RESIN_BLOCK);
            entries.accept(ModBlocks.OBSIDIAN_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.OBSIDIAN_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.OBSIDIAN_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_OBSIDIAN_RESIN_BRICKS);

            entries.accept(ModBlocks.COCOA_RESIN_BRICKS);
            entries.accept(ModBlocks.COCOA_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.COCOA_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.COCOA_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.COCOA_RESIN_BLOCK);
            entries.accept(ModBlocks.COCOA_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.COCOA_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.COCOA_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_COCOA_RESIN_BRICKS);

            entries.accept(ModBlocks.POLISHED_RESIN);
            entries.accept(ModBlocks.POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.BEETROOT_POLISHED_RESIN);
            entries.accept(ModBlocks.BEETROOT_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.BEETROOT_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.BEETROOT_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.CARAMEL_POLISHED_RESIN);
            entries.accept(ModBlocks.CARAMEL_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.CARAMEL_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.CARAMEL_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.LEMON_POLISHED_RESIN);
            entries.accept(ModBlocks.LEMON_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.LEMON_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.LEMON_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.TOXIC_POLISHED_RESIN);
            entries.accept(ModBlocks.TOXIC_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.TOXIC_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.TOXIC_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.EMERALD_POLISHED_RESIN);
            entries.accept(ModBlocks.EMERALD_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.EMERALD_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.EMERALD_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.JADE_POLISHED_RESIN);
            entries.accept(ModBlocks.JADE_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.JADE_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.JADE_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.OCEAN_POLISHED_RESIN);
            entries.accept(ModBlocks.OCEAN_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.OCEAN_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.OCEAN_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.GLACIER_POLISHED_RESIN);
            entries.accept(ModBlocks.GLACIER_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.GLACIER_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.GLACIER_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.BUBBLE_POLISHED_RESIN);
            entries.accept(ModBlocks.BUBBLE_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.BUBBLE_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.BUBBLE_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.DUSK_POLISHED_RESIN);
            entries.accept(ModBlocks.DUSK_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.DUSK_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.DUSK_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.CHORUS_POLISHED_RESIN);
            entries.accept(ModBlocks.CHORUS_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.CHORUS_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.CHORUS_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.DAYBREAK_POLISHED_RESIN);
            entries.accept(ModBlocks.DAYBREAK_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.DAYBREAK_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.DAYBREAK_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.SILT_POLISHED_RESIN);
            entries.accept(ModBlocks.SILT_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.SILT_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.SILT_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.GRAPHITE_POLISHED_RESIN);
            entries.accept(ModBlocks.GRAPHITE_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.GRAPHITE_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.GRAPHITE_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.OBSIDIAN_POLISHED_RESIN);
            entries.accept(ModBlocks.OBSIDIAN_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.OBSIDIAN_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.OBSIDIAN_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.COCOA_POLISHED_RESIN);
            entries.accept(ModBlocks.COCOA_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.COCOA_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.COCOA_POLISHED_RESIN_WALL);

            entries.accept(ModBlocks.AMETHYST_TILES);
            entries.accept(ModBlocks.AMETHYST_BRICKS);

            entries.accept(ModBlocks.ABERRANT_AMETHYST_BLOCK);
            entries.accept(ModBlocks.BUDDING_ABERRANT_AMETHYST);
            entries.accept(ModBlocks.SMALL_ABERRANT_AMETHYST_BUD);
            entries.accept(ModBlocks.MEDIUM_ABERRANT_AMETHYST_BUD);
            entries.accept(ModBlocks.LARGE_ABERRANT_AMETHYST_BUD);
            entries.accept(ModBlocks.ABERRANT_AMETHYST_CLUSTER);
            entries.accept(ModBlocks.ABERRANT_AMETHYST_TILES);
            entries.accept(ModBlocks.ABERRANT_AMETHYST_BRICKS);
            entries.accept(ModBlocks.AMETHYST_TILES_STAIRS);
            entries.accept(ModBlocks.AMETHYST_TILES_SLAB);
            entries.accept(ModBlocks.AMETHYST_TILES_WALL);
            entries.accept(ModBlocks.AMETHYST_BRICKS_STAIRS);
            entries.accept(ModBlocks.AMETHYST_BRICKS_SLAB);
            entries.accept(ModBlocks.AMETHYST_BRICKS_WALL);
            entries.accept(ModBlocks.ABERRANT_AMETHYST_TILES_STAIRS);
            entries.accept(ModBlocks.ABERRANT_AMETHYST_TILES_SLAB);
            entries.accept(ModBlocks.ABERRANT_AMETHYST_TILES_WALL);
            entries.accept(ModBlocks.ABERRANT_AMETHYST_BRICKS_STAIRS);
            entries.accept(ModBlocks.ABERRANT_AMETHYST_BRICKS_SLAB);
            entries.accept(ModBlocks.ABERRANT_AMETHYST_BRICKS_WALL);

            entries.accept(ModBlocks.ABERRANT_SOUL_SOIL);
            entries.accept(ModBlocks.ABERRANT_SOUL_SAND);
            entries.accept(ModBlocks.ABERRANT_SOUL_SANDSTONE);
            entries.accept(ModBlocks.ABERRANT_SOUL_SANDSTONE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_SOUL_SANDSTONE_SLAB);
            entries.accept(ModBlocks.ABERRANT_SOUL_SANDSTONE_WALL);
            entries.accept(ModBlocks.ABERRANT_CUT_SOUL_SANDSTONE);
            entries.accept(ModBlocks.ABERRANT_CHISELED_SOUL_SANDSTONE);
            entries.accept(ModBlocks.ABERRANT_SMOOTH_SOUL_SANDSTONE);
            entries.accept(ModBlocks.ABERRANT_SMOOTH_SOUL_SANDSTONE_STAIRS);
            entries.accept(ModBlocks.ABERRANT_SMOOTH_SOUL_SANDSTONE_SLAB);
            entries.accept(ModBlocks.ABERRANT_SMOOTH_SOUL_SANDSTONE_WALL);

            entries.accept(ModBlocks.ABERRANT_PUMPKIN);
            entries.accept(ModBlocks.ABERRANT_CARVED_PUMPKIN);
            entries.accept(ModBlocks.ABERRANT_JACK_O_LANTERN);

            entries.accept(ModBlocks.ABERRANT_OBSIDIAN);
            entries.accept(ModBlocks.ABERRANT_CRYING_OBSIDIAN);

            entries.accept(ModBlocks.ABERRANT_NETHERRACK);
            entries.accept(ModBlocks.ABERRANT_NETHER_BRICKS);
            entries.accept(ModBlocks.ABERRANT_NETHER_BRICKS_STAIRS);
            entries.accept(ModBlocks.ABERRANT_NETHER_BRICKS_SLAB);
            entries.accept(ModBlocks.ABERRANT_NETHER_BRICKS_WALL);
            entries.accept(ModBlocks.CRACKED_ABERRANT_NETHER_BRICKS);
            entries.accept(ModBlocks.CRACKED_ABERRANT_NETHER_BRICKS_STAIRS);
            entries.accept(ModBlocks.CRACKED_ABERRANT_NETHER_BRICKS_SLAB);
            entries.accept(ModBlocks.CRACKED_ABERRANT_NETHER_BRICKS_WALL);
            entries.accept(ModBlocks.CHISELED_ABERRANT_NETHER_BRICKS);
            entries.accept(ModBlocks.CHISELED_ABERRANT_NETHER_BRICKS_STAIRS);
            entries.accept(ModBlocks.CHISELED_ABERRANT_NETHER_BRICKS_SLAB);
            entries.accept(ModBlocks.CHISELED_ABERRANT_NETHER_BRICKS_WALL);
            entries.accept(ModBlocks.ABERRANT_RED_NETHER_BRICKS);
            entries.accept(ModBlocks.ABERRANT_RED_NETHER_BRICKS_STAIRS);
            entries.accept(ModBlocks.ABERRANT_RED_NETHER_BRICKS_SLAB);
            entries.accept(ModBlocks.ABERRANT_RED_NETHER_BRICKS_WALL);
            entries.accept(ModBlocks.ABERRANT_GLOWSTONE);

            entries.accept(ModBlocks.ABERRANT_REDSTONE_LAMP);
            entries.accept(ModBlocks.ABERRANT_OCHRE_FROGLIGHT);
            entries.accept(ModBlocks.ABERRANT_VERDANT_FROGLIGHT);
            entries.accept(ModBlocks.ABERRANT_PEARLESCENT_FROGLIGHT);

            entries.accept(ModBlocks.NETHERITE_FENCE);

            entries.accept(ModBlocks.ABERRANT_CUT_COPPER);
            entries.accept(ModBlocks.ABERRANT_CUT_COPPER_STAIRS);
            entries.accept(ModBlocks.ABERRANT_CUT_COPPER_SLAB);
            entries.accept(ModBlocks.ABERRANT_CHISELED_COPPER);
            entries.accept(ModBlocks.ABERRANT_COPPER_BLOCK);
            entries.accept(ModBlocks.ABERRANT_COPPER_TRAPDOOR);
            entries.accept(ModBlocks.ABERRANT_COPPER_GRATE);
            entries.accept(ModBlocks.ABERRANT_COPPER_DOOR);
            entries.accept(ModBlocks.ABERRANT_COPPER_BULB);
            entries.accept(ModBlocks.EXPOSED_ABERRANT_CUT_COPPER);
            entries.accept(ModBlocks.EXPOSED_ABERRANT_CUT_COPPER_STAIRS);
            entries.accept(ModBlocks.EXPOSED_ABERRANT_CUT_COPPER_SLAB);
            entries.accept(ModBlocks.EXPOSED_ABERRANT_CHISELED_COPPER);
            entries.accept(ModBlocks.EXPOSED_ABERRANT_COPPER);
            entries.accept(ModBlocks.EXPOSED_ABERRANT_COPPER_TRAPDOOR);
            entries.accept(ModBlocks.EXPOSED_ABERRANT_COPPER_GRATE);
            entries.accept(ModBlocks.EXPOSED_ABERRANT_COPPER_DOOR);
            entries.accept(ModBlocks.EXPOSED_ABERRANT_COPPER_BULB);
            entries.accept(ModBlocks.WEATHERED_ABERRANT_CUT_COPPER);
            entries.accept(ModBlocks.WEATHERED_ABERRANT_CUT_COPPER_STAIRS);
            entries.accept(ModBlocks.WEATHERED_ABERRANT_CUT_COPPER_SLAB);
            entries.accept(ModBlocks.WEATHERED_ABERRANT_CHISELED_COPPER);
            entries.accept(ModBlocks.WEATHERED_ABERRANT_COPPER);
            entries.accept(ModBlocks.WEATHERED_ABERRANT_COPPER_TRAPDOOR);
            entries.accept(ModBlocks.WEATHERED_ABERRANT_COPPER_GRATE);
            entries.accept(ModBlocks.WEATHERED_ABERRANT_COPPER_DOOR);
            entries.accept(ModBlocks.WEATHERED_ABERRANT_COPPER_BULB);
            entries.accept(ModBlocks.OXIDIZED_ABERRANT_CUT_COPPER);
            entries.accept(ModBlocks.OXIDIZED_ABERRANT_CUT_COPPER_STAIRS);
            entries.accept(ModBlocks.OXIDIZED_ABERRANT_CUT_COPPER_SLAB);
            entries.accept(ModBlocks.OXIDIZED_ABERRANT_CHISELED_COPPER);
            entries.accept(ModBlocks.OXIDIZED_ABERRANT_COPPER);
            entries.accept(ModBlocks.OXIDIZED_ABERRANT_COPPER_TRAPDOOR);
            entries.accept(ModBlocks.OXIDIZED_ABERRANT_COPPER_GRATE);
            entries.accept(ModBlocks.OXIDIZED_ABERRANT_COPPER_DOOR);
            entries.accept(ModBlocks.OXIDIZED_ABERRANT_COPPER_BULB);

            entries.accept(ModBlocks.WAXED_ABERRANT_CUT_COPPER);
            entries.accept(ModBlocks.WAXED_ABERRANT_CUT_COPPER_STAIRS);
            entries.accept(ModBlocks.WAXED_ABERRANT_CUT_COPPER_SLAB);
            entries.accept(ModBlocks.WAXED_ABERRANT_CHISELED_COPPER);
            entries.accept(ModBlocks.WAXED_ABERRANT_COPPER_BLOCK);
            entries.accept(ModBlocks.WAXED_ABERRANT_COPPER_TRAPDOOR);
            entries.accept(ModBlocks.WAXED_ABERRANT_COPPER_GRATE);
            entries.accept(ModBlocks.WAXED_ABERRANT_COPPER_DOOR);
            entries.accept(ModBlocks.WAXED_ABERRANT_COPPER_BULB);
            entries.accept(ModBlocks.WAXED_EXPOSED_ABERRANT_CUT_COPPER);
            entries.accept(ModBlocks.WAXED_EXPOSED_ABERRANT_CUT_COPPER_STAIRS);
            entries.accept(ModBlocks.WAXED_EXPOSED_ABERRANT_CUT_COPPER_SLAB);
            entries.accept(ModBlocks.WAXED_EXPOSED_ABERRANT_CHISELED_COPPER);
            entries.accept(ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER);
            entries.accept(ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER_TRAPDOOR);
            entries.accept(ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER_GRATE);
            entries.accept(ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER_DOOR);
            entries.accept(ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER_BULB);
            entries.accept(ModBlocks.WAXED_WEATHERED_ABERRANT_CUT_COPPER);
            entries.accept(ModBlocks.WAXED_WEATHERED_ABERRANT_CUT_COPPER_STAIRS);
            entries.accept(ModBlocks.WAXED_WEATHERED_ABERRANT_CUT_COPPER_SLAB);
            entries.accept(ModBlocks.WAXED_WEATHERED_ABERRANT_CHISELED_COPPER);
            entries.accept(ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER);
            entries.accept(ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER_TRAPDOOR);
            entries.accept(ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER_GRATE);
            entries.accept(ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER_DOOR);
            entries.accept(ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER_BULB);
            entries.accept(ModBlocks.WAXED_OXIDIZED_ABERRANT_CUT_COPPER);
            entries.accept(ModBlocks.WAXED_OXIDIZED_ABERRANT_CUT_COPPER_STAIRS);
            entries.accept(ModBlocks.WAXED_OXIDIZED_ABERRANT_CUT_COPPER_SLAB);
            entries.accept(ModBlocks.WAXED_OXIDIZED_ABERRANT_CHISELED_COPPER);
            entries.accept(ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER);
            entries.accept(ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER_TRAPDOOR);
            entries.accept(ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER_GRATE);
            entries.accept(ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER_DOOR);
            entries.accept(ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER_BULB);

            entries.accept(ModBlocks.BRASS_POLISHED_RESIN);
            entries.accept(ModBlocks.BRASS_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.BRASS_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.BRASS_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.BRASS_RESIN_BRICKS);
            entries.accept(ModBlocks.BRASS_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.BRASS_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.BRASS_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.BRASS_RESIN_BLOCK);
            entries.accept(ModBlocks.BRASS_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.BRASS_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.BRASS_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_BRASS_RESIN_BRICKS);
            entries.accept(ModBlocks.BRASS_RESIN_CLUMP);
            entries.accept(ModBlocks.DANDELION_POLISHED_RESIN);
            entries.accept(ModBlocks.DANDELION_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.DANDELION_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.DANDELION_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.DANDELION_RESIN_BRICKS);
            entries.accept(ModBlocks.DANDELION_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.DANDELION_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.DANDELION_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.DANDELION_RESIN_BLOCK);
            entries.accept(ModBlocks.DANDELION_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.DANDELION_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.DANDELION_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_DANDELION_RESIN_BRICKS);
            entries.accept(ModBlocks.DANDELION_RESIN_CLUMP);
            entries.accept(ModBlocks.BOG_POLISHED_RESIN);
            entries.accept(ModBlocks.BOG_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.BOG_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.BOG_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.BOG_RESIN_BRICKS);
            entries.accept(ModBlocks.BOG_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.BOG_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.BOG_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.BOG_RESIN_BLOCK);
            entries.accept(ModBlocks.BOG_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.BOG_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.BOG_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_BOG_RESIN_BRICKS);
            entries.accept(ModBlocks.BOG_RESIN_CLUMP);
            entries.accept(ModBlocks.SCULK_POLISHED_RESIN);
            entries.accept(ModBlocks.SCULK_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.SCULK_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.SCULK_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.SCULK_RESIN_BRICKS);
            entries.accept(ModBlocks.SCULK_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.SCULK_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.SCULK_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.SCULK_RESIN_BLOCK);
            entries.accept(ModBlocks.SCULK_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.SCULK_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.SCULK_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_SCULK_RESIN_BRICKS);
            entries.accept(ModBlocks.SCULK_RESIN_CLUMP);
            entries.accept(ModBlocks.RETRO_POLISHED_RESIN);
            entries.accept(ModBlocks.RETRO_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.RETRO_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.RETRO_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.RETRO_RESIN_BRICKS);
            entries.accept(ModBlocks.RETRO_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.RETRO_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.RETRO_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.RETRO_RESIN_BLOCK);
            entries.accept(ModBlocks.RETRO_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.RETRO_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.RETRO_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_RETRO_RESIN_BRICKS);
            entries.accept(ModBlocks.RETRO_RESIN_CLUMP);
            entries.accept(ModBlocks.DUST_POLISHED_RESIN);
            entries.accept(ModBlocks.DUST_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.DUST_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.DUST_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.DUST_RESIN_BRICKS);
            entries.accept(ModBlocks.DUST_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.DUST_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.DUST_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.DUST_RESIN_BLOCK);
            entries.accept(ModBlocks.DUST_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.DUST_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.DUST_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_DUST_RESIN_BRICKS);
            entries.accept(ModBlocks.DUST_RESIN_CLUMP);
            entries.accept(ModBlocks.BLOOD_POLISHED_RESIN);
            entries.accept(ModBlocks.BLOOD_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.BLOOD_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.BLOOD_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.BLOOD_RESIN_BRICKS);
            entries.accept(ModBlocks.BLOOD_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.BLOOD_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.BLOOD_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.BLOOD_RESIN_BLOCK);
            entries.accept(ModBlocks.BLOOD_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.BLOOD_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.BLOOD_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_BLOOD_RESIN_BRICKS);
            entries.accept(ModBlocks.BLOOD_RESIN_CLUMP);
            entries.accept(ModBlocks.RUBY_POLISHED_RESIN);
            entries.accept(ModBlocks.RUBY_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.RUBY_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.RUBY_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.RUBY_RESIN_BRICKS);
            entries.accept(ModBlocks.RUBY_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.RUBY_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.RUBY_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.RUBY_RESIN_BLOCK);
            entries.accept(ModBlocks.RUBY_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.RUBY_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.RUBY_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_RUBY_RESIN_BRICKS);
            entries.accept(ModBlocks.RUBY_RESIN_CLUMP);
            entries.accept(ModBlocks.PEARL_POLISHED_RESIN);
            entries.accept(ModBlocks.PEARL_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.PEARL_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.PEARL_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.PEARL_RESIN_BRICKS);
            entries.accept(ModBlocks.PEARL_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.PEARL_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.PEARL_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.PEARL_RESIN_BLOCK);
            entries.accept(ModBlocks.PEARL_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.PEARL_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.PEARL_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_PEARL_RESIN_BRICKS);
            entries.accept(ModBlocks.PEARL_RESIN_CLUMP);
            entries.accept(ModBlocks.SNOWY_POLISHED_RESIN);
            entries.accept(ModBlocks.SNOWY_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.SNOWY_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.SNOWY_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.SNOWY_RESIN_BRICKS);
            entries.accept(ModBlocks.SNOWY_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.SNOWY_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.SNOWY_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.SNOWY_RESIN_BLOCK);
            entries.accept(ModBlocks.SNOWY_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.SNOWY_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.SNOWY_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_SNOWY_RESIN_BRICKS);
            entries.accept(ModBlocks.SNOWY_RESIN_CLUMP);
            entries.accept(ModBlocks.SUBZERO_POLISHED_RESIN);
            entries.accept(ModBlocks.SUBZERO_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.SUBZERO_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.SUBZERO_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.SUBZERO_RESIN_BRICKS);
            entries.accept(ModBlocks.SUBZERO_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.SUBZERO_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.SUBZERO_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.SUBZERO_RESIN_BLOCK);
            entries.accept(ModBlocks.SUBZERO_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.SUBZERO_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.SUBZERO_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_SUBZERO_RESIN_BRICKS);
            entries.accept(ModBlocks.SUBZERO_RESIN_CLUMP);
            entries.accept(ModBlocks.GEM_POLISHED_RESIN);
            entries.accept(ModBlocks.GEM_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.GEM_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.GEM_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.GEM_RESIN_BRICKS);
            entries.accept(ModBlocks.GEM_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.GEM_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.GEM_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.GEM_RESIN_BLOCK);
            entries.accept(ModBlocks.GEM_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.GEM_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.GEM_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_GEM_RESIN_BRICKS);
            entries.accept(ModBlocks.GEM_RESIN_CLUMP);
            entries.accept(ModBlocks.ROTTEN_POLISHED_RESIN);
            entries.accept(ModBlocks.ROTTEN_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.ROTTEN_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.ROTTEN_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.ROTTEN_RESIN_BRICKS);
            entries.accept(ModBlocks.ROTTEN_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.ROTTEN_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.ROTTEN_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.ROTTEN_RESIN_BLOCK);
            entries.accept(ModBlocks.ROTTEN_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.ROTTEN_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.ROTTEN_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_ROTTEN_RESIN_BRICKS);
            entries.accept(ModBlocks.ROTTEN_RESIN_CLUMP);
            entries.accept(ModBlocks.GRAPE_POLISHED_RESIN);
            entries.accept(ModBlocks.GRAPE_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.GRAPE_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.GRAPE_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.GRAPE_RESIN_BRICKS);
            entries.accept(ModBlocks.GRAPE_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.GRAPE_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.GRAPE_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.GRAPE_RESIN_BLOCK);
            entries.accept(ModBlocks.GRAPE_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.GRAPE_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.GRAPE_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_GRAPE_RESIN_BRICKS);
            entries.accept(ModBlocks.GRAPE_RESIN_CLUMP);
            entries.accept(ModBlocks.REDSTONE_POLISHED_RESIN);
            entries.accept(ModBlocks.REDSTONE_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.REDSTONE_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.REDSTONE_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.REDSTONE_RESIN_BRICKS);
            entries.accept(ModBlocks.REDSTONE_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.REDSTONE_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.REDSTONE_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.REDSTONE_RESIN_BLOCK);
            entries.accept(ModBlocks.REDSTONE_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.REDSTONE_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.REDSTONE_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_REDSTONE_RESIN_BRICKS);
            entries.accept(ModBlocks.REDSTONE_RESIN_CLUMP);
            entries.accept(ModBlocks.COPPER_POLISHED_RESIN);
            entries.accept(ModBlocks.COPPER_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.COPPER_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.COPPER_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.COPPER_RESIN_BRICKS);
            entries.accept(ModBlocks.COPPER_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.COPPER_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.COPPER_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.COPPER_RESIN_BLOCK);
            entries.accept(ModBlocks.COPPER_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.COPPER_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.COPPER_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_COPPER_RESIN_BRICKS);
            entries.accept(ModBlocks.COPPER_RESIN_CLUMP);

            entries.accept(ModBlocks.SWEETBERRY_POLISHED_RESIN);
            entries.accept(ModBlocks.SWEETBERRY_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.SWEETBERRY_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.SWEETBERRY_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.SWEETBERRY_RESIN_BRICKS);
            entries.accept(ModBlocks.SWEETBERRY_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.SWEETBERRY_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.SWEETBERRY_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.SWEETBERRY_RESIN_BLOCK);
            entries.accept(ModBlocks.SWEETBERRY_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.SWEETBERRY_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.SWEETBERRY_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_SWEETBERRY_RESIN_BRICKS);
            entries.accept(ModBlocks.SWEETBERRY_RESIN_CLUMP);
            entries.accept(ModBlocks.KELP_POLISHED_RESIN);
            entries.accept(ModBlocks.KELP_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.KELP_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.KELP_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.KELP_RESIN_BRICKS);
            entries.accept(ModBlocks.KELP_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.KELP_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.KELP_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.KELP_RESIN_BLOCK);
            entries.accept(ModBlocks.KELP_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.KELP_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.KELP_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_KELP_RESIN_BRICKS);
            entries.accept(ModBlocks.KELP_RESIN_CLUMP);
            entries.accept(ModBlocks.GLITTER_POLISHED_RESIN);
            entries.accept(ModBlocks.GLITTER_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.GLITTER_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.GLITTER_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.GLITTER_RESIN_BRICKS);
            entries.accept(ModBlocks.GLITTER_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.GLITTER_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.GLITTER_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.GLITTER_RESIN_BLOCK);
            entries.accept(ModBlocks.GLITTER_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.GLITTER_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.GLITTER_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_GLITTER_RESIN_BRICKS);
            entries.accept(ModBlocks.GLITTER_RESIN_CLUMP);
            entries.accept(ModBlocks.BLAZE_POLISHED_RESIN);
            entries.accept(ModBlocks.BLAZE_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.BLAZE_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.BLAZE_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.BLAZE_RESIN_BRICKS);
            entries.accept(ModBlocks.BLAZE_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.BLAZE_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.BLAZE_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.BLAZE_RESIN_BLOCK);
            entries.accept(ModBlocks.BLAZE_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.BLAZE_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.BLAZE_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_BLAZE_RESIN_BRICKS);
            entries.accept(ModBlocks.BLAZE_RESIN_CLUMP);
            entries.accept(ModBlocks.ZAP_POLISHED_RESIN);
            entries.accept(ModBlocks.ZAP_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.ZAP_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.ZAP_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.ZAP_RESIN_BRICKS);
            entries.accept(ModBlocks.ZAP_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.ZAP_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.ZAP_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.ZAP_RESIN_BLOCK);
            entries.accept(ModBlocks.ZAP_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.ZAP_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.ZAP_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_ZAP_RESIN_BRICKS);
            entries.accept(ModBlocks.ZAP_RESIN_CLUMP);
            entries.accept(ModBlocks.NIGHTWAY_POLISHED_RESIN);
            entries.accept(ModBlocks.NIGHTWAY_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.NIGHTWAY_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.NIGHTWAY_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.NIGHTWAY_RESIN_BRICKS);
            entries.accept(ModBlocks.NIGHTWAY_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.NIGHTWAY_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.NIGHTWAY_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.NIGHTWAY_RESIN_BLOCK);
            entries.accept(ModBlocks.NIGHTWAY_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.NIGHTWAY_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.NIGHTWAY_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_NIGHTWAY_RESIN_BRICKS);
            entries.accept(ModBlocks.NIGHTWAY_RESIN_CLUMP);
            entries.accept(ModBlocks.RIPE_POLISHED_RESIN);
            entries.accept(ModBlocks.RIPE_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.RIPE_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.RIPE_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.RIPE_RESIN_BRICKS);
            entries.accept(ModBlocks.RIPE_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.RIPE_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.RIPE_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.RIPE_RESIN_BLOCK);
            entries.accept(ModBlocks.RIPE_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.RIPE_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.RIPE_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_RIPE_RESIN_BRICKS);
            entries.accept(ModBlocks.RIPE_RESIN_CLUMP);
            entries.accept(ModBlocks.SLUDGE_POLISHED_RESIN);
            entries.accept(ModBlocks.SLUDGE_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.SLUDGE_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.SLUDGE_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.SLUDGE_RESIN_BRICKS);
            entries.accept(ModBlocks.SLUDGE_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.SLUDGE_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.SLUDGE_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.SLUDGE_RESIN_BLOCK);
            entries.accept(ModBlocks.SLUDGE_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.SLUDGE_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.SLUDGE_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_SLUDGE_RESIN_BRICKS);
            entries.accept(ModBlocks.SLUDGE_RESIN_CLUMP);
            entries.accept(ModBlocks.ARMADILLO_POLISHED_RESIN);
            entries.accept(ModBlocks.ARMADILLO_POLISHED_RESIN_STAIRS);
            entries.accept(ModBlocks.ARMADILLO_POLISHED_RESIN_SLAB);
            entries.accept(ModBlocks.ARMADILLO_POLISHED_RESIN_WALL);
            entries.accept(ModBlocks.ARMADILLO_RESIN_BRICKS);
            entries.accept(ModBlocks.ARMADILLO_RESIN_BRICKS_STAIRS);
            entries.accept(ModBlocks.ARMADILLO_RESIN_BRICKS_SLAB);
            entries.accept(ModBlocks.ARMADILLO_RESIN_BRICKS_WALL);
            entries.accept(ModBlocks.ARMADILLO_RESIN_BLOCK);
            entries.accept(ModBlocks.ARMADILLO_RESIN_BLOCK_STAIRS);
            entries.accept(ModBlocks.ARMADILLO_RESIN_BLOCK_SLAB);
            entries.accept(ModBlocks.ARMADILLO_RESIN_BLOCK_WALL);
            entries.accept(ModBlocks.CHISELED_ARMADILLO_RESIN_BRICKS);
            entries.accept(ModBlocks.ARMADILLO_RESIN_CLUMP);
        });
    }
}
