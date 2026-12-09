package net.searchies.bauen;

import net.fabricmc.api.ClientModInitializer;
//?if <26.1 {
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.searchies.bauen.init.ModBlocks;
//?}
//? if >=26.4 {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries;
*///?}
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.searchies.bauen.entity.SeatRenderer;
import net.searchies.bauen.init.ModEntities;

public class BauenClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        //? if <26.1 {
        
        BlockRenderLayerMap.putBlocks(ChunkSectionLayer.CUTOUT,
            ModBlocks.GOLD_CHAIN,
            ModBlocks.GOLD_LANTERN,
            ModBlocks.GOLD_TRAPDOOR,
            ModBlocks.GOLD_GRATE,
            ModBlocks.GOLD_BARS,
            ModBlocks.GOLD_DOOR,
            ModBlocks.GOLD_COINS,
            ModBlocks.CARVED_INDUSTRIAL_IRON,
            ModBlocks.INDUSTRIAL_IRON_GRATE,
            ModBlocks.INDUSTRIAL_IRON_TRAPDOOR,
            ModBlocks.INDUSTRIAL_IRON_DOOR,
            ModBlocks.ICE_STAIRS,
            ModBlocks.ICE_SLAB,
            ModBlocks.ICE_WALL,
            ModBlocks.PACKED_ICE_STAIRS,
            ModBlocks.PACKED_ICE_SLAB,
            ModBlocks.PACKED_ICE_WALL,
            ModBlocks.BEETROOT_RESIN_CLUMP,
            ModBlocks.CHORUS_RESIN_CLUMP,
            ModBlocks.LEMON_RESIN_CLUMP,
            ModBlocks.GLACIER_RESIN_CLUMP,
            ModBlocks.CARAMEL_RESIN_CLUMP,
            ModBlocks.TOXIC_RESIN_CLUMP,
            ModBlocks.JADE_RESIN_CLUMP,
            ModBlocks.BUBBLE_RESIN_CLUMP,
            ModBlocks.OCEAN_RESIN_CLUMP,
            ModBlocks.EMERALD_RESIN_CLUMP,
            ModBlocks.DUSK_RESIN_CLUMP,
            ModBlocks.DAYBREAK_RESIN_CLUMP,
            ModBlocks.SILT_RESIN_CLUMP,
            ModBlocks.GRAPHITE_RESIN_CLUMP,
            ModBlocks.OBSIDIAN_RESIN_CLUMP,
            ModBlocks.COCOA_RESIN_CLUMP,
            ModBlocks.SMALL_ABERRANT_AMETHYST_BUD,
            ModBlocks.MEDIUM_ABERRANT_AMETHYST_BUD,
            ModBlocks.LARGE_ABERRANT_AMETHYST_BUD,
            ModBlocks.ABERRANT_AMETHYST_CLUSTER,
            ModBlocks.ABERRANT_COPPER_GRATE,
            ModBlocks.ABERRANT_COPPER_TRAPDOOR,
            ModBlocks.ABERRANT_COPPER_DOOR,
            ModBlocks.EXPOSED_ABERRANT_COPPER_GRATE,
            ModBlocks.EXPOSED_ABERRANT_COPPER_TRAPDOOR,
            ModBlocks.EXPOSED_ABERRANT_COPPER_DOOR,
            ModBlocks.WEATHERED_ABERRANT_COPPER_GRATE,
            ModBlocks.WEATHERED_ABERRANT_COPPER_TRAPDOOR,
            ModBlocks.WEATHERED_ABERRANT_COPPER_DOOR,
            ModBlocks.OXIDIZED_ABERRANT_COPPER_GRATE,
            ModBlocks.OXIDIZED_ABERRANT_COPPER_TRAPDOOR,
            ModBlocks.OXIDIZED_ABERRANT_COPPER_DOOR,
            ModBlocks.WAXED_ABERRANT_COPPER_GRATE,
            ModBlocks.WAXED_ABERRANT_COPPER_TRAPDOOR,
            ModBlocks.WAXED_ABERRANT_COPPER_DOOR,
            ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER_GRATE,
            ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER_TRAPDOOR,
            ModBlocks.WAXED_EXPOSED_ABERRANT_COPPER_DOOR,
            ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER_GRATE,
            ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER_TRAPDOOR,
            ModBlocks.WAXED_WEATHERED_ABERRANT_COPPER_DOOR,
            ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER_GRATE,
            ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER_TRAPDOOR,
            ModBlocks.WAXED_OXIDIZED_ABERRANT_COPPER_DOOR,
            ModBlocks.BRASS_RESIN_CLUMP,
            ModBlocks.DANDELION_RESIN_CLUMP,
            ModBlocks.BOG_RESIN_CLUMP,
            ModBlocks.SCULK_RESIN_CLUMP,
            ModBlocks.RETRO_RESIN_CLUMP,
            ModBlocks.DUST_RESIN_CLUMP,
            ModBlocks.BLOOD_RESIN_CLUMP,
            ModBlocks.RUBY_RESIN_CLUMP,
            ModBlocks.PEARL_RESIN_CLUMP,
            ModBlocks.SNOWY_RESIN_CLUMP,
            ModBlocks.SUBZERO_RESIN_CLUMP,
            ModBlocks.GEM_RESIN_CLUMP,
            ModBlocks.ROTTEN_RESIN_CLUMP,
            ModBlocks.GRAPE_RESIN_CLUMP,
            ModBlocks.REDSTONE_RESIN_CLUMP,
            ModBlocks.COPPER_RESIN_CLUMP,
            ModBlocks.SWEETBERRY_RESIN_CLUMP,
            ModBlocks.KELP_RESIN_CLUMP,
            ModBlocks.GLITTER_RESIN_CLUMP,
            ModBlocks.BLAZE_RESIN_CLUMP,
            ModBlocks.ZAP_RESIN_CLUMP,
            ModBlocks.NIGHTWAY_RESIN_CLUMP,
            ModBlocks.RIPE_RESIN_CLUMP,
            ModBlocks.SLUDGE_RESIN_CLUMP,
            ModBlocks.ARMADILLO_RESIN_CLUMP);

        ModBlocks.ABERRANT_COPPER_CHAINS.forEach(block -> BlockRenderLayerMap.putBlocks(ChunkSectionLayer.CUTOUT, block));
        ModBlocks.ABERRANT_COPPER_LANTERNS.forEach(block -> BlockRenderLayerMap.putBlocks(ChunkSectionLayer.CUTOUT, block));
        ModBlocks.ABERRANT_COPPER_BARS.forEach(block -> BlockRenderLayerMap.putBlocks(ChunkSectionLayer.CUTOUT, block));
        //?}
        //? if <26.4 {
        EntityRenderers.register(ModEntities.SEAT, SeatRenderer::new);
        //?} else {
        /*EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.SEAT, SeatRenderer::new);
        *///?}
    }
}
